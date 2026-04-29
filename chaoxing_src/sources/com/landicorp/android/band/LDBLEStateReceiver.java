package com.landicorp.android.band;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDBLEStateReceiver extends BroadcastReceiver {
    private final String TAG = getClass().getSimpleName();
    private LDBLEStateListener mLDBLEStateListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface LDBLEStateListener {
        void onDisconnect();
    }

    public LDBLEStateListener getLDBLEStateListener() {
        return this.mLDBLEStateListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("deviceState");
        Log.e(this.TAG, "DeviceState:" + stringExtra);
        LDBLEStateListener lDBLEStateListener = this.mLDBLEStateListener;
        if (lDBLEStateListener != null) {
            lDBLEStateListener.onDisconnect();
        }
    }

    public void setLDBLEStateListener(LDBLEStateListener lDBLEStateListener) {
        this.mLDBLEStateListener = lDBLEStateListener;
    }
}
