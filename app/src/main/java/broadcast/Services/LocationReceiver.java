package broadcast.Services;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.util.Log;

public class LocationReceiver implements LocationListener {
    Context context;

    public LocationReceiver(Context context) {
        this.context = context;
    }
    @Override
    public void onLocationChanged(Location location) {
        Log.i("LocationReceiver","onLocationChanged.");
        Intent userPresentIntend = new Intent(this.context,  user_PresentService.class);
        userPresentIntend.putExtra("Sender", "LocationChanged");

        userPresentIntend.putExtra("Lat", Double.toString(location.getLatitude()));
        userPresentIntend.putExtra("Lon", Double.toString(location.getLongitude()));
        this.context.startService(userPresentIntend);
    }

    @Override
    public void onStatusChanged(String s, int i, Bundle bundle) {
        Log.i("LocationReceiver","onStatusChanged.");
    }

    @Override
    public void onProviderEnabled(String s) {
        Log.i("LocationReceiver","onProviderEnabled.");
    }

    @Override
    public void onProviderDisabled(String s) {
        Log.i("LocationReceiver","onProviderDisabled.");
    }
}
