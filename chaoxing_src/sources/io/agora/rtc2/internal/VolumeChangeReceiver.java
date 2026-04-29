package io.agora.rtc2.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.text.TextUtils;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VolumeChangeReceiver extends BroadcastReceiver {
    static final String ACTION_VOLUME_CHANGED = "android.media.VOLUME_CHANGED_ACTION";
    private static final String TAG = "VolumeChangeReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!TextUtils.equals(intent.getAction(), ACTION_VOLUME_CHANGED)) {
            Logging.m137362w(TAG, "not volume change action");
            return;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        int mode = audioManager.getMode();
        String str = TAG;
        Logging.m137354d(str, "current audio mode is: " + mode);
        int i11 = 3;
        if (mode == 3) {
            i11 = 0;
        } else if (mode != 0) {
            Logging.m137362w(str, "invalid audio mode");
            return;
        }
        int streamVolume = audioManager.getStreamVolume(i11);
        Logging.m137354d(str, "current volume is: " + streamVolume);
        HardwareEarMonitorController.getInstance().setHardwareEarMonitorVolume((streamVolume * 100) / 15);
    }
}
