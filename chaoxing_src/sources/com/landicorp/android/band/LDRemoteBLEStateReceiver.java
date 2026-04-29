package com.landicorp.android.band;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.landicorp.android.band.services.bean.LDDeviceBLEResultState;
import com.landicorp.android.band.services.bean.LDDeviceOperatorMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDRemoteBLEStateReceiver extends BroadcastReceiver {

    /* renamed from: $SWITCH_TABLE$com$landicorp$android$band$services$bean$LDDeviceBLEResultState */
    private static /* synthetic */ int[] f108331x6a6f0393;

    /* renamed from: $SWITCH_TABLE$com$landicorp$android$band$services$bean$LDDeviceBLEResultState */
    public static /* synthetic */ int[] m114689x6a6f0393() {
        int[] iArr = f108331x6a6f0393;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[LDDeviceBLEResultState.valuesCustom().length];
        try {
            iArr2[LDDeviceBLEResultState.BLE_RESULT_STATE_CONNECT_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr2[LDDeviceBLEResultState.BLE_RESULT_STATE_CONNECT_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[LDDeviceBLEResultState.BLE_RESULT_STATE_CONNECT_TIME_OUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[LDDeviceBLEResultState.BLE_RESULT_STATE_DISCONNECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_CONNECT_FAILED.ordinal()] = 8;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_CONNECT_SUCCESS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_CONNECT_TIME_OUT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[LDDeviceBLEResultState.BLE_RESULT_STATE_RECONNECT_DISCONNECT.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        f108331x6a6f0393 = iArr2;
        return iArr2;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        LDDeviceBLEResultState lDDeviceBLEResultState = (LDDeviceBLEResultState) intent.getSerializableExtra(LDDeviceOperatorMessage.REMOTE_DEVICE_BLE_STATE_KEY);
        Log.e("LDBLEStateReceiver", "LDDeviceBLEResultState:" + lDDeviceBLEResultState);
        if (LDBandControllerProxy.mBluetoothConnectListener != null) {
            switch (m114689x6a6f0393()[lDDeviceBLEResultState.ordinal()]) {
                case 1:
                    LDBandControllerProxy.mBluetoothConnectListener.onBandDisconnect();
                    break;
                case 2:
                    LDBandControllerProxy.mBluetoothConnectListener.onConnectBandSucc();
                    break;
                case 3:
                    LDBandControllerProxy.mBluetoothConnectListener.onConnectBandFail();
                    break;
                case 4:
                    LDBandControllerProxy.mBluetoothConnectListener.onConnectBandFail();
                    break;
                case 5:
                    LDBandControllerProxy.mBluetoothConnectListener.onBandDisconnect();
                    break;
                case 6:
                    LDBandControllerProxy.mBluetoothConnectListener.onBandReconnectSucc();
                    break;
                case 7:
                    LDBandControllerProxy.mBluetoothConnectListener.onBandReconnectFail();
                    break;
                case 8:
                    LDBandControllerProxy.mBluetoothConnectListener.onBandReconnectFail();
                    break;
                default:
                    LDBandControllerProxy.mBluetoothConnectListener.onConnectBandFail();
                    break;
            }
        }
    }
}
