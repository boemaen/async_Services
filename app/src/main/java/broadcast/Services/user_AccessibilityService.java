package broadcast.Services;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toast;

public class user_AccessibilityService extends AccessibilityService {

    private String tempText = "";
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.i("AccessibilityService","onStartCommand");
        return START_STICKY;
    }

    @Override
    protected void onServiceConnected() {
        Log.i("AccessibilityService","onServiceConnected");
        AccessibilityServiceInfo info = new AccessibilityServiceInfo();
        // Set the type of events that this service wants to listen to.  Others
        // won't be passed to this service.
        info.eventTypes = AccessibilityEvent.TYPES_ALL_MASK;

        // If you only want this service to work with specific applications, set their
        // package names here.  Otherwise, when the service is activated, it will listen
        // to events from all applications.
        //info.packageNames = new String[]
        //        {"com.whatsapp"};

        // Set the type of feedback your service will provide.
        info.feedbackType = AccessibilityServiceInfo.FEEDBACK_SPOKEN;

        // Default services are invoked only if no package-specific ones are present
        // for the type of AccessibilityEvent generated.  This service *is*
        // application-specific, so the flag isn't necessary.  If this was a
        // general-purpose service, it would be worth considering setting the
        // DEFAULT flag.

        // info.flags = AccessibilityServiceInfo.DEFAULT;

        info.notificationTimeout = 100;

        this.setServiceInfo(info);



    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        final int eventType = event.getEventType();
        String temp;
        if (event.getPackageName() != null) {
            temp = event.getPackageName().toString();
            if (temp.equals("com.whatsapp")) {
                temp = event.getText().toString();
                if (temp.equals("[]") != true) {
                    if (temp.equals("[WhatsApp]") == false && temp.equals("[Nachricht]") == false) {
                        //Log.i("AccessibilityService", temp);
                        Context context = getApplicationContext();
                        Intent userPresentIntend = new Intent(context, user_PresentService.class);
                        userPresentIntend.putExtra("Sender", "WhatsApp_CacheMessage");
                        userPresentIntend.putExtra("Msg", temp);
                        context.startService(userPresentIntend);
                    } else if (temp.equals("[Nachricht]")) {
                        //Log.i("AccessibilityService","Text:" + temp);
                        Context context = getApplicationContext();
                        Intent userPresentIntend = new Intent(context, user_PresentService.class);
                        userPresentIntend.putExtra("Sender", "WhatsApp_SendMessage");
                        context.startService(userPresentIntend);
                    }
                }
            }
        }
    }

    @Override
    public void onInterrupt() {
        //Log.i("AccessibilityService","onInterrupt");
    }

}
