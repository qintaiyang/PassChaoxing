package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.Application;
import android.content.SharedPreferences;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.taobao.accs.common.Constants;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25662h {

    /* renamed from: a */
    private static SharedPreferences f98157a;

    /* renamed from: b */
    private static String f98158b;

    /* renamed from: a */
    public static void m104979a(Application application) {
        f98157a = application.getSharedPreferences("u_monitor", 0);
        f98158b = UMUtils.getAppVersionName(UMonitor.getContext()) + "_";
    }

    /* renamed from: b */
    public static void m104980b() {
        SharedPreferences sharedPreferences = f98157a;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putInt(f98158b + Constants.KEY_TIMES, sharedPreferences.getInt(f98158b + Constants.KEY_TIMES, 0) + 1).apply();
    }

    /* renamed from: c */
    public static long m104981c() {
        SharedPreferences sharedPreferences = f98157a;
        if (sharedPreferences == null) {
            return 0L;
        }
        long j11 = sharedPreferences.getLong(f98158b + "first_analysis_time", 0L);
        if (j11 != 0) {
            return j11;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m104978a(jCurrentTimeMillis);
        return jCurrentTimeMillis;
    }

    /* renamed from: a */
    public static int m104977a() {
        SharedPreferences sharedPreferences = f98157a;
        if (sharedPreferences == null) {
            return 0;
        }
        return sharedPreferences.getInt(f98158b + Constants.KEY_TIMES, 0);
    }

    /* renamed from: a */
    public static void m104978a(long j11) {
        SharedPreferences sharedPreferences = f98157a;
        if (sharedPreferences == null) {
            return;
        }
        if (sharedPreferences.contains(f98158b + "first_analysis_time")) {
            return;
        }
        sharedPreferences.edit().putLong(f98158b + "first_analysis_time", j11).apply();
    }
}
