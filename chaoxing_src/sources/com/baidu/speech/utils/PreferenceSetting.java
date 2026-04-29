package com.baidu.speech.utils;

import android.content.Context;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class PreferenceSetting {
    private static final String FILE_NAME = "bdvrsetting";
    private static final String FILE_NAME_MD5 = Util.toMd5(FILE_NAME.getBytes(), false);
    private static final String VTLN_KEY = "vtln";
    private static final int VTLN_LIMIT = 255;
    private static final String VTLN_SECRET_KEY = "BDVRVtln*!Secret";

    public static boolean setVtlnWithCheckSum(Context context, int i11) {
        if (i11 < 0 || i11 > 255) {
            return false;
        }
        setString(context, VTLN_KEY, i11 + "||" + Util.toMd5((i11 + VTLN_SECRET_KEY).getBytes(), false));
        return true;
    }

    public static boolean getBoolean(Context context, String str, boolean z11) {
        return context.getSharedPreferences(FILE_NAME_MD5, 0).getBoolean(str, z11);
    }

    public static String getString(Context context, String str, String str2) {
        return context.getSharedPreferences(FILE_NAME_MD5, 0).getString(str, str2);
    }

    public static int getVtlnWithCheckSum(Context context) {
        String string = getString(context, VTLN_KEY, "");
        if (string.indexOf("||") != -1) {
            String[] strArrSplit = string.split("\\|\\|");
            if (strArrSplit.length >= 2) {
                String str = strArrSplit[1];
                String str2 = strArrSplit[0];
                if (Util.toMd5((str2 + VTLN_SECRET_KEY).getBytes(), false).equals(str)) {
                    return Integer.parseInt(str2);
                }
            }
        }
        return -1;
    }

    public static void removeString(Context context, String str) {
        context.getSharedPreferences(FILE_NAME_MD5, 0).edit().remove(str).commit();
    }

    public static void setBoolean(Context context, String str, boolean z11) {
        context.getSharedPreferences(FILE_NAME_MD5, 0).edit().putBoolean(str, z11).commit();
    }

    public static void setString(Context context, String str, String str2) {
        context.getSharedPreferences(FILE_NAME_MD5, 0).edit().putString(str, str2).commit();
    }

    private PreferenceSetting() {
    }
}
