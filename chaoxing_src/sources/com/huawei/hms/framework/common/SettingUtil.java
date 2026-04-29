package com.huawei.hms.framework.common;

import android.content.ContentResolver;
import android.provider.Settings;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SettingUtil {
    private static final String TAG = "SettingUtil";

    public static int getSecureInt(ContentResolver contentResolver, String str, int i11) {
        try {
            return Settings.Secure.getInt(contentResolver, str, i11);
        } catch (RuntimeException e11) {
            Logger.m109876e(TAG, "Settings Secure getInt throwFromSystemServer:", e11);
            return i11;
        }
    }

    public static int getSystemInt(ContentResolver contentResolver, String str, int i11) {
        try {
            return Settings.System.getInt(contentResolver, str, i11);
        } catch (RuntimeException e11) {
            Logger.m109876e(TAG, "Settings System getInt throwFromSystemServer:", e11);
            return i11;
        }
    }
}
