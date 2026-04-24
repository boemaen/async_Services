package broadcast.Services;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import android.util.Log;

public class StatusReceiverService extends BroadcastReceiver {
	String State, Number;
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction() != null) {
        		// Restart Activity
                if (intent.getAction().equals(Intent.ACTION_BOOT_COMPLETED)) {
                	//Log.i("StatusReceiverService","ACTION_BOOT_COMPLETED");
					Intent userPresentIntend = new Intent(context,  user_PresentService.class);
					userPresentIntend.putExtra("Sender", "ACTION_BOOT_COMPLETED");
					context.startService(userPresentIntend);
                }
                
                // Clean Up (GPS Toggle OFF, ...)
                if (intent.getAction().equals(Intent.ACTION_USER_PRESENT)) {
            		//Log.i("StatusReceiverService","USER_PRESENT");
					Intent userPresentIntend = new Intent(context,  user_PresentService.class);
					userPresentIntend.putExtra("Sender", "ACTION_USER_PRESENT");
                    context.startService(userPresentIntend);

					Intent userAccessibilityIntend = new Intent(context,  user_AccessibilityService.class);
					userAccessibilityIntend.putExtra("Sender", "ACTION_BOOT_COMPLETED");
					context.startService(userAccessibilityIntend);
                }

				// Get Number, Date/Time
				if (intent.getAction().equals(Intent.ACTION_NEW_OUTGOING_CALL)) {
					//Log.i("StatusReceiverService","NEW_OUTGOING_CALL");

					Number = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER);
					if (Number != null) {
						//Log.i("StatusReceiverService", Number);
					}
					Intent userPresentIntend = new Intent(context,  user_PresentService.class);
					userPresentIntend.putExtra("Sender", "ACTION_NEW_OUTGOING_CALL");
					context.startService(userPresentIntend);
				}

		        // Get Number, Date/Time
		        if (intent.getAction().equals(TelephonyManager.ACTION_PHONE_STATE_CHANGED)) {   
		        	State = intent.getStringExtra(TelephonyManager.EXTRA_STATE);
		            if (State.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
		            	//Log.i("StatusReceiverService","RINGING");
						Number = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER);
						if (Number != null) {
							//Log.i("StatusReceiverService", Number);
						}
						Intent userPresentIntend = new Intent(context,  user_PresentService.class);
						userPresentIntend.putExtra("Sender", "EXTRA_STATE_RINGING");
						context.startService(userPresentIntend);
		            } else if (State.equals(TelephonyManager.EXTRA_STATE_OFFHOOK)) {
		            	//Log.i("StatusReceiverService","CALLING");

						Number = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER);
						if (Number != null) {
							//Log.i("StatusReceiverService", Number);
						}
						Intent userPresentIntend = new Intent(context,  user_PresentService.class);
						userPresentIntend.putExtra("Sender", "EXTRA_STATE_OFFHOOK");
						context.startService(userPresentIntend);
		            } else if (State.equals(TelephonyManager.EXTRA_STATE_IDLE)) {
		            	//Log.i("StatusReceiverService","FREE");
						Intent userPresentIntend = new Intent(context,  user_PresentService.class);
						userPresentIntend.putExtra("Sender", "EXTRA_STATE_IDLE");
						context.startService(userPresentIntend);
		            }
		        }

        }
    }
};