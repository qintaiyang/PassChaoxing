package com.landicorp.android.band.services;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(9)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDReconnectConfig {
    private static Object mLock = new Object();
    private static LDReconnectConfig mReconnectConfig;
    private final String BLE_DEVICE_ADDRESS_KEY;
    private final String FILE_NAME;
    private final String TAG;
    private Context mContext;
    private final int mPreferencesModel;

    public static LDReconnectConfig createInstance(Context context) {
        synchronized (mLock) {
            try {
                LDReconnectConfig lDReconnectConfig = mReconnectConfig;
                if (lDReconnectConfig != null) {
                    return lDReconnectConfig;
                }
                LDReconnectConfig lDReconnectConfig2 = new LDReconnectConfig(context);
                mReconnectConfig = lDReconnectConfig2;
                return lDReconnectConfig2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static LDReconnectConfig getInstance() {
        LDReconnectConfig lDReconnectConfig;
        synchronized (mLock) {
            lDReconnectConfig = mReconnectConfig;
        }
        return lDReconnectConfig;
    }

    public String readBLEDeviceAddress() {
        return this.mContext.getSharedPreferences(this.FILE_NAME, 0).getString("BLE_DEVICE_ADDRESS_KEY", null);
    }

    public void removeBLEDeviceAddress() {
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences(this.FILE_NAME, 0).edit();
        editorEdit.remove("BLE_DEVICE_ADDRESS_KEY");
        editorEdit.apply();
    }

    public void writeBLEDeviceAddress(String str) {
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences(this.FILE_NAME, 0).edit();
        editorEdit.putString("BLE_DEVICE_ADDRESS_KEY", str);
        editorEdit.apply();
    }

    private LDReconnectConfig(Context context) {
        String simpleName = getClass().getSimpleName();
        this.TAG = simpleName;
        this.FILE_NAME = simpleName;
        this.mPreferencesModel = 0;
        this.BLE_DEVICE_ADDRESS_KEY = "BLE_DEVICE_ADDRESS_KEY";
        this.mContext = context;
    }
}
