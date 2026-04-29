package com.huawei.secure.android.common;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class HiPkgSignManager {
    @Deprecated
    public static boolean doCheckArchiveApk(Context context, String str, String str2, String str3) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.doCheckArchiveApk(context, str, str2, str3);
    }

    @Deprecated
    public static boolean doCheckInstalled(Context context, String str, String str2) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.doCheckInstalled(context, str, str2);
    }

    @Deprecated
    public static byte[] getInstalledAPPSignature(Context context, String str) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getInstalledAPPSignature(context, str);
    }

    @Deprecated
    public static String getInstalledAppHash(Context context, String str) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getInstalledAppHash(context, str);
    }

    @Deprecated
    public static byte[] getUnInstalledAPPSignature(Context context, String str) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getUnInstalledAPPSignature(context, str);
    }

    @Deprecated
    public static String getUnInstalledAppHash(Context context, String str) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getUnInstalledAppHash(context, str);
    }
}
