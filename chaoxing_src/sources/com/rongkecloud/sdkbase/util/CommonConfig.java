package com.rongkecloud.sdkbase.util;

import android.content.Context;
import android.content.SharedPreferences;
import com.rongkecloud.foundation.common.util.RKCloudLog;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CommonConfig {
    static final String CONFIG_FILE = "rkcloud_common_config";
    public static final String KEY_LOGOUT_REQUEST = "key.logout.request";
    private static String TAG = "CommonConfig";
    private SharedPreferences mSp;

    public boolean put(String str, boolean z11) {
        return this.mSp.edit().putBoolean(str, z11).commit();
    }

    public void clear() {
        this.mSp.edit().clear().commit();
    }

    public boolean getBoolean(String str, boolean z11) {
        return this.mSp.getBoolean(str, z11);
    }

    public float getFloat(String str, float f11) {
        return this.mSp.getFloat(str, f11);
    }

    public int getInt(String str, int i11) {
        return this.mSp.getInt(str, i11);
    }

    public long getLong(String str, long j11) {
        return this.mSp.getLong(str, j11);
    }

    public String getString(String str, String str2) {
        return this.mSp.getString(str, str2);
    }

    public boolean put(String str, int i11) {
        return this.mSp.edit().putInt(str, i11).commit();
    }

    public void remove(String str) {
        this.mSp.edit().remove(str).commit();
    }

    public void removeAll() {
        Iterator<String> it = this.mSp.getAll().keySet().iterator();
        while (it.hasNext()) {
            this.mSp.edit().remove(it.next()).commit();
        }
    }

    public CommonConfig(Context context) {
        this.mSp = null;
        if (context == null) {
            RKCloudLog.m121529w(TAG, "CommonConfig init was called, but context was null");
        } else {
            this.mSp = context.getSharedPreferences(CONFIG_FILE, 0);
        }
    }

    public boolean put(String str, long j11) {
        return this.mSp.edit().putLong(str, j11).commit();
    }

    public boolean put(String str, float f11) {
        return this.mSp.edit().putFloat(str, f11).commit();
    }

    public boolean put(String str, String str2) {
        return this.mSp.edit().putString(str, str2).commit();
    }
}
