package de.wallpanel.cam;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/**
 * Transparent launcher entry for the wall panel. Starts the camera service, then hands the screen to Home Assistant
 * after a short moment. It has no UI of its own and never stays in the recents list.
 */
public final class BootActivity extends Activity {
    private static final String TAG = "WallpanelCam";
    private static final long HANDOFF_DELAY_MS = 2000;
    private static final String HA_PACKAGE = "io.homeassistant.companion.android";

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable handoff = this::launchHomeAssistant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        startForegroundService(new Intent(this, CamService.class));
        handler.postDelayed(handoff, HANDOFF_DELAY_MS);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(handoff);
        super.onDestroy();
    }

    private void launchHomeAssistant() {
        Intent launch = getPackageManager().getLaunchIntentForPackage(HA_PACKAGE);
        if (launch == null) {
            Log.w(TAG, "Home Assistant nicht installiert");
            finish();
            return;
        }
        launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);
        try {
            startActivity(launch);
        } catch (Exception e) {
            Log.w(TAG, "Home Assistant Start fehlgeschlagen: " + e.getMessage());
        }
        finish();
        overridePendingTransition(0, 0);
    }
}
