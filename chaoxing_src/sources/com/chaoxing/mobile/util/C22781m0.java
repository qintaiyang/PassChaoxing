package com.chaoxing.mobile.util;

import android.content.Context;
import android.os.StatFs;
import java.text.NumberFormat;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22781m0 {

    /* renamed from: a */
    public static final int f84157a = -1;

    /* renamed from: a */
    public static String m91388a(long fileSize) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(1);
        double d11 = (fileSize / 1024.0d) / 1024.0d;
        if (d11 >= 1024.0d) {
            return numberFormat.format(d11 / 1024.0d) + "G ";
        }
        return numberFormat.format(d11) + "M ";
    }

    /* renamed from: b */
    public static long m91389b(Context context) {
        StatFs statFs = new StatFs(C39258a.m159706h(context).getDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    /* renamed from: c */
    public static long m91390c(Context context) {
        StatFs statFs = new StatFs(C39258a.m159706h(context).getDirectory().getPath());
        return statFs.getBlockCount() * statFs.getBlockSize();
    }
}
