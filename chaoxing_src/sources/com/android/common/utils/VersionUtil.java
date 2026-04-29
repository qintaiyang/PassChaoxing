package com.android.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class VersionUtil {
    public static String getAppVersionName(Context context) {
        Exception e11;
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e12) {
            e11 = e12;
            str = "";
        }
        try {
            return TextUtils.isEmpty(str) ? "" : str;
        } catch (Exception e13) {
            e11 = e13;
            C6335d.m22919d().mo22955z("VersionUtil getAppVersionName Exception", e11);
            return str;
        }
    }
}
