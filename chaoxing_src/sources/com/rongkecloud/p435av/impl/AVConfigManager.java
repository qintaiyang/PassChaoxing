package com.rongkecloud.p435av.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class AVConfigManager {
    private static final String CONFIG_FILE_PREFIX = "rkcloud_avsdk_";
    private static final String PLAY_INCALL_RING = "play_incall_ring";
    private static final String PLAY_OUTCALL_RING = "play_outcall_ring";
    private SharedPreferences mSp;

    private boolean put(String str, boolean z11) {
        return this.mSp.edit().putBoolean(str, z11).commit();
    }

    private void clear() {
        this.mSp.edit().clear().commit();
    }

    private boolean getBoolean(String str, boolean z11) {
        return this.mSp.getBoolean(str, z11);
    }

    private float getFloat(String str, float f11) {
        return this.mSp.getFloat(str, f11);
    }

    private int getInt(String str, int i11) {
        return this.mSp.getInt(str, i11);
    }

    private long getLong(String str, long j11) {
        return this.mSp.getLong(str, j11);
    }

    private String getString(String str, String str2) {
        return this.mSp.getString(str, str2);
    }

    private boolean put(String str, int i11) {
        return this.mSp.edit().putInt(str, i11).commit();
    }

    private void remove(String str) {
        this.mSp.edit().remove(str).commit();
    }

    private void removeAll() {
        Iterator<String> it = this.mSp.getAll().keySet().iterator();
        while (it.hasNext()) {
            this.mSp.edit().remove(it.next()).commit();
        }
    }

    public String getInCallRing() {
        return getString(PLAY_INCALL_RING, null);
    }

    public String getOutCallRing() {
        return this.mSp.getString(PLAY_OUTCALL_RING, null);
    }

    public AVConfigManager(Context context, String str) {
        this.mSp = null;
        this.mSp = context.getSharedPreferences(String.format(Locale.US, "%s%s", CONFIG_FILE_PREFIX, str), 0);
    }

    private boolean put(String str, long j11) {
        return this.mSp.edit().putLong(str, j11).commit();
    }

    public void setInCallRing(String str) {
        if (TextUtils.isEmpty(str)) {
            remove(PLAY_INCALL_RING);
        } else {
            put(PLAY_INCALL_RING, str);
        }
    }

    public void setOutCallRing(String str) {
        if (TextUtils.isEmpty(str)) {
            remove(PLAY_OUTCALL_RING);
        } else {
            put(PLAY_OUTCALL_RING, str);
        }
    }

    private boolean put(String str, float f11) {
        return this.mSp.edit().putFloat(str, f11).commit();
    }

    private boolean put(String str, String str2) {
        return this.mSp.edit().putString(str, str2).commit();
    }
}
