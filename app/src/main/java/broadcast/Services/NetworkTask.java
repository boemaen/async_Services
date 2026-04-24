package broadcast.Services;

import android.os.AsyncTask;
import android.util.Log;
import android.view.View;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;

public class NetworkTask extends AsyncTask<Void, byte[], Boolean> {
    String address;
    Integer port;
    public NetworkTask (String address, Integer port) {
        this.address = address;
        this.port = port;
    }
    Socket nsocket = new Socket(); //Network Socket
    Boolean hasError = false;
    InputStream nis; //Network Input Stream
    OutputStream nos; //Network Output Stream

    @Override
    protected void onPreExecute() {
        Log.i("NetworkTask", "onPreExecute");
    }

    @Override
    protected Boolean doInBackground(Void... params) { //This runs on a different thread
        boolean result = false;
        try {
            //Log.i("NetworkTask", "doInBackground: Creating socket");
            SocketAddress sockaddr = new InetSocketAddress(this.address, this.port);
            nsocket.connect(sockaddr, 5000); //10 second connection timeout
            if (nsocket.isConnected()) {
                nis = nsocket.getInputStream();
                nos = nsocket.getOutputStream();
                //Log.i("NetworkTask", "doInBackground: Socket created, streams assigned");
                //Log.i("NetworkTask", "doInBackground: Waiting for inital data...");
                byte[] buffer = new byte[4096];
                int read = nis.read(buffer, 0, 4096); //This is blocking
                while(read != -1){
                    byte[] tempdata = new byte[read];
                    System.arraycopy(buffer, 0, tempdata, 0, read);
                    publishProgress(tempdata);
                    //Log.i("AsyncTask", "doInBackground: Got some data");
                    read = nis.read(buffer, 0, 4096); //This is blocking
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            //Log.i("NetworkTask", "doInBackground: IOException");
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
            //Log.i("NetworkTask", "doInBackground: Exception");
            result = true;
        } finally {
            try {
                nis.close();
                nos.close();
                nsocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (Exception e) {
                e.printStackTrace();
            }
            //Log.i("NetworkTask", "doInBackground: Finished");
        }
        hasError = result;
        return result;
    }

    public Boolean SendDataToNetwork(String cmd) { //You run this from the main thread.
        try {
            if (nsocket.isConnected()) {
                //Log.i("NetworkTask", "SendDataToNetwork: Writing received message to socket");
                nos.write(cmd.getBytes());
                return true;
            } else {
                //Log.i("NetworkTask", "SendDataToNetwork: Cannot send message. Socket is closed");
                return false;
            }
        } catch (Exception e) {
            //Log.i("NetworkTask", "SendDataToNetwork: Message send failed. Caught an exception");
            return false;
        }
    }

    @Override
    protected void onProgressUpdate(byte[]... values) {
        if (values.length > 0) {
            //Log.i("NetworkTask", "onProgressUpdate: " + values[0].length + " bytes received.");
            //Log.i("NetworkTask", "onProgressUpdate: " + new String(values[0]));

        }
    }
    @Override
    protected void onCancelled() {
        Log.i("NetworkTask", "Cancelled. Restart necessary");
    }
    @Override
    protected void onPostExecute(Boolean result) {
        if (result) {
            //Log.i("NetworkTask", "onPostExecute: Completed with an Error.");
        } else {
            //Log.i("NetworkTask", "onPostExecute: Completed. Restart necessary");
        }
    }
}
