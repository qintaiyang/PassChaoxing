package com.landicorp.android.band.services;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDBlueToothStateReceiver extends BroadcastReceiver {
    private OnBlueToothStateChangeListener onBlueToothStateChangeListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnBlueToothStateChangeListener {
        void onStateOff();

        void onStateOn();

        void onTurnOff();

        void onTurnOn();
    }

    public void setOnBlueToothStateChangeListener(OnBlueToothStateChangeListener onBlueToothStateChangeListener) {
        this.onBlueToothStateChangeListener = onBlueToothStateChangeListener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equalsIgnoreCase("android.bluetooth.adapter.action.STATE_CHANGED")) {
            switch (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 0)) {
                case 10:
                    OnBlueToothStateChangeListener onBlueToothStateChangeListener = this.onBlueToothStateChangeListener;
                    if (onBlueToothStateChangeListener != null) {
                        onBlueToothStateChangeListener.onStateOff();
                    }
                    Log.e("TAG", "STATE_OFF");
                    break;
                case 11:
                    OnBlueToothStateChangeListener onBlueToothStateChangeListener2 = this.onBlueToothStateChangeListener;
                    if (onBlueToothStateChangeListener2 != null) {
                        onBlueToothStateChangeListener2.onTurnOn();
                    }
                    Log.e("TAG", "TURNING_ON");
                    break;
                case 12:
                    OnBlueToothStateChangeListener onBlueToothStateChangeListener3 = this.onBlueToothStateChangeListener;
                    if (onBlueToothStateChangeListener3 != null) {
                        onBlueToothStateChangeListener3.onStateOn();
                    }
                    Log.e("TAG", "STATE_ON");
                    break;
                case 13:
                    OnBlueToothStateChangeListener onBlueToothStateChangeListener4 = this.onBlueToothStateChangeListener;
                    if (onBlueToothStateChangeListener4 != null) {
                        onBlueToothStateChangeListener4.onTurnOff();
                    }
                    Log.e("TAG", "STATE_TURNING_OFF");
                    break;
            }
        }
    }
}
