package com.landicorp.robert.comm.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HeadsetPlugReceiver extends BroadcastReceiver {
    private static final String DEBUG_TAG = "HeadsetPlugReceiver";
    private static HeadsetPlugReceiver headsetPlugReceiver;
    public boolean detected = false;
    private OnHeadsetDetechedChangeListener listener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnHeadsetDetechedChangeListener {
        void onHeadsetDetechedChanged(boolean z11);
    }

    public void setListener(OnHeadsetDetechedChangeListener onHeadsetDetechedChangeListener) {
        this.detected = false;
        this.listener = onHeadsetDetechedChangeListener;
        Log.i(DEBUG_TAG, "set headsetDetechedChangeListener");
    }

    public static final HeadsetPlugReceiver getInstance() {
        if (headsetPlugReceiver == null) {
            headsetPlugReceiver = new HeadsetPlugReceiver();
        }
        return headsetPlugReceiver;
    }

    public boolean isDetected() {
        return this.detected;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("microphone", -1);
        int intExtra2 = intent.getIntExtra("state", -1);
        Log.d(DEBUG_TAG, "STATE:" + intExtra2 + " microphone:" + intExtra);
        if (intExtra2 == 1 && intExtra == 1) {
            Log.d(DEBUG_TAG, "Plug!");
            setDetected(true);
        } else if (intExtra2 == 0 && intExtra == 1) {
            Log.d(DEBUG_TAG, "UnPlug!");
            setDetected(false);
        } else {
            Log.d(DEBUG_TAG, "Not Mic!");
            setDetected(false);
        }
    }

    public void setDetected(boolean z11) {
        Log.i(DEBUG_TAG, "HeadsetPlugReceiver status change,detected:" + z11 + "  ,this.detected:" + this.detected);
        if (this.detected != z11) {
            this.detected = z11;
            if (this.listener != null) {
                Log.i(DEBUG_TAG, "HeadsetPlugReceiver onHeadsetDetectedChangeListener");
                this.listener.onHeadsetDetechedChanged(z11);
            }
        }
    }

    private HeadsetPlugReceiver() {
    }
}
