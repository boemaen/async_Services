package broadcast.Services;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ScreenReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(final Context context, final Intent intent) {

        if (intent.getAction().equals(Intent.ACTION_SCREEN_OFF)) {
            // do whatever you need to do here
            //Log.i("ScreenReceiver","SCREEN_OFF");
            Intent userPresentIntend = new Intent(context,  user_PresentService.class);
            userPresentIntend.putExtra("Sender", "SCREEN_OFF");
            context.startService(userPresentIntend);
        } else if (intent.getAction().equals(Intent.ACTION_SCREEN_ON)) {
            // and do whatever you need to do here
            //Log.i("ScreenReceiver","SCREEN_ON");
            //Log.i("ScreenReceiver","SCREEN_OFF");
            Intent userPresentIntend = new Intent(context,  user_PresentService.class);
            userPresentIntend.putExtra("Sender", "SCREEN_ON");
            context.startService(userPresentIntend);
        }
    }

}