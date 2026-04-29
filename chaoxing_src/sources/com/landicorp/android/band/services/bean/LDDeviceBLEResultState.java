package com.landicorp.android.band.services.bean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum LDDeviceBLEResultState {
    BLE_RESULT_STATE_DISCONNECT,
    BLE_RESULT_STATE_CONNECT_SUCCESS,
    BLE_RESULT_STATE_CONNECT_TIME_OUT,
    BLE_RESULT_STATE_CONNECT_FAILED,
    BLE_RESULT_STATE_RECONNECT_DISCONNECT,
    BLE_RESULT_STATE_RECONNECT_CONNECT_SUCCESS,
    BLE_RESULT_STATE_RECONNECT_CONNECT_TIME_OUT,
    BLE_RESULT_STATE_RECONNECT_CONNECT_FAILED;

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static LDDeviceBLEResultState[] valuesCustom() {
        LDDeviceBLEResultState[] lDDeviceBLEResultStateArrValuesCustom = values();
        int length = lDDeviceBLEResultStateArrValuesCustom.length;
        LDDeviceBLEResultState[] lDDeviceBLEResultStateArr = new LDDeviceBLEResultState[length];
        System.arraycopy(lDDeviceBLEResultStateArrValuesCustom, 0, lDDeviceBLEResultStateArr, 0, length);
        return lDDeviceBLEResultStateArr;
    }
}
