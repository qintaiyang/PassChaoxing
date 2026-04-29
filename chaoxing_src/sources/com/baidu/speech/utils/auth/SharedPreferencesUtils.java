package com.baidu.speech.utils.auth;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharedPreferencesUtils {
    public static String PREFERENCE_NAME = "Android";

    public static boolean getBoolean(Context context, String str) {
        return getBoolean(context, str, false);
    }

    public static float getFloat(Context context, String str) {
        return getFloat(context, str, -1.0f);
    }

    public static int getInt(Context context, String str) {
        return getInt(context, str, -1);
    }

    public static long getLong(Context context, String str) {
        return getLong(context, str, -1L);
    }

    public static String getString(Context context, String str) {
        return getString(context, str, null);
    }

    public static boolean getBoolean(Context context, String str, boolean z11) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getBoolean(str, z11);
    }

    public static float getFloat(Context context, String str, float f11) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getFloat(str, f11);
    }

    public static int getInt(Context context, String str, int i11) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getInt(str, i11);
    }

    public static long getLong(Context context, String str, long j11) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getLong(str, j11);
    }

    public static String getString(Context context, String str, String str2) {
        return context.getSharedPreferences(PREFERENCE_NAME, 0).getString(str, str2);
    }

    public static boolean putBoolean(Context context, String str, boolean z11) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putBoolean(str, z11);
        return editorEdit.commit();
    }

    public static boolean putFloat(Context context, String str, float f11) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putFloat(str, f11);
        return editorEdit.commit();
    }

    public static boolean putInt(Context context, String str, int i11) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putInt(str, i11);
        return editorEdit.commit();
    }

    public static boolean putLong(Context context, String str, long j11) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putLong(str, j11);
        return editorEdit.commit();
    }

    public static boolean putString(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFERENCE_NAME, 0).edit();
        editorEdit.putString(str, str2);
        return editorEdit.commit();
    }

    private SharedPreferencesUtils() {
        throw new AssertionError();
    }
}
