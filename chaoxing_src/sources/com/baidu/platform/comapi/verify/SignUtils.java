package com.baidu.platform.comapi.verify;

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SignUtils {

    /* renamed from: a */
    private static int f15262a = 621133959;

    /* renamed from: a */
    private static int m16575a(Context context) {
        try {
            return (Build.VERSION.SDK_INT >= 28 ? context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 134217728).signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 134217728).signingInfo.getSigningCertificateHistory() : context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 64).signatures)[0].hashCode();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    private static boolean m16576b(Context context) {
        if (m16575a(context) == f15262a) {
            return true;
        }
        return false;
    }

    public static boolean verifySign(Context context) {
        return m16576b(context);
    }
}
