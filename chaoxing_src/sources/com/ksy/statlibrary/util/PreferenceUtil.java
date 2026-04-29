package com.ksy.statlibrary.util;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PreferenceUtil {
    public static final String INTERVAL = "interval";
    private static final String INTERVAL_KEY = "interval_key";
    private static final String LAST_INTERVAL_KEY = "last_interval_time";
    private static SharedPreferences.Editor mEditor;
    private static SharedPreferences mSharedPreferences;

    public static void commitBoolean(String str, boolean z11) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        mEditor = editorEdit;
        editorEdit.putBoolean(str, z11);
        mEditor.commit();
    }

    public static void commitInt(String str, int i11) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        mEditor = editorEdit;
        editorEdit.putInt(str, i11);
        mEditor.commit();
    }

    public static void commitLong(String str, long j11) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        mEditor = editorEdit;
        editorEdit.putLong(str, j11);
        mEditor.commit();
    }

    public static void commitString(String str, String str2) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        mEditor = editorEdit;
        editorEdit.putString(str, str2);
        mEditor.commit();
    }

    public static Boolean getBoolean(String str, boolean z11) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        return sharedPreferences == null ? Boolean.FALSE : Boolean.valueOf(sharedPreferences.getBoolean(str, z11));
    }

    public static int getInt(String str, int i11) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        return sharedPreferences == null ? i11 : sharedPreferences.getInt(str, i11);
    }

    public static int getIntervalTime() {
        return getInt(INTERVAL_KEY, 9999);
    }

    public static long getLastIntervalTime() {
        return getLong(LAST_INTERVAL_KEY, 0L);
    }

    public static long getLong(String str, long j11) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        return sharedPreferences == null ? j11 : sharedPreferences.getLong(str, j11);
    }

    public static String getString(String str, String str2) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        return sharedPreferences == null ? str2 : sharedPreferences.getString(str, str2);
    }

    public static void init(Context context) {
        if (mSharedPreferences != null || context == null) {
            return;
        }
        mSharedPreferences = context.getSharedPreferences("interval", 0);
    }

    public static void removeAll() {
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        mEditor = editorEdit;
        editorEdit.clear();
        mEditor.commit();
    }

    public static void removeKey(String str) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        mEditor = editorEdit;
        editorEdit.remove(str);
        mEditor.commit();
    }

    public static void saveInterval(int i11) {
        commitInt(INTERVAL_KEY, i11);
    }

    public static void saveLastIntervalTime(long j11) {
        commitLong(LAST_INTERVAL_KEY, j11);
    }

    public static boolean isAfterTwoWeek(long j11) {
        if (getLastIntervalTime() == 0 || j11 - getLastIntervalTime() >= 1209600000) {
            return true;
        }
        return false;
    }
}
