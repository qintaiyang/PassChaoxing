package com.umeng.commonsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Calendar;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30964c {

    /* renamed from: b */
    private static final String f119391b = "lastReqTime";

    /* renamed from: c */
    private static final int f119392c = 48;

    /* renamed from: d */
    private static final int f119393d = 1;

    /* renamed from: e */
    private static final int f119394e = 720;

    /* renamed from: f */
    private static final String f119395f = "iss";

    /* renamed from: g */
    private static final String f119396g = "sinr";

    /* renamed from: h */
    private static final String f119397h = "clean";

    /* renamed from: i */
    private static boolean f119398i;

    /* renamed from: j */
    private static int f119399j;

    /* renamed from: a */
    private static final String f119390a = C30761bd.m125244b().m125247b(C30761bd.f117887z);

    /* renamed from: k */
    private static Object f119400k = new Object();

    /* renamed from: a */
    private static int m126496a(int i11) {
        if (i11 > 720) {
            return 720;
        }
        if (i11 < 1) {
            return 1;
        }
        return i11;
    }

    /* renamed from: a */
    public static boolean m126499a() {
        boolean z11;
        synchronized (f119400k) {
            z11 = f119398i;
        }
        return z11;
    }

    static {
        f119398i = false;
        f119399j = 720;
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(appContext, f119395f, "");
            if (!TextUtils.isEmpty(strImprintProperty) && "1".equals(strImprintProperty)) {
                synchronized (f119400k) {
                    f119398i = true;
                }
                String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(appContext, f119396g, "");
                if (!TextUtils.isEmpty(strImprintProperty)) {
                    try {
                        f119399j = m126496a(Integer.parseInt(strImprintProperty2));
                        return;
                    } catch (Throwable unused) {
                        f119399j = 48;
                        return;
                    }
                }
                f119399j = 48;
            }
        }
    }

    /* renamed from: b */
    public static long m126501b(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f119390a, 0);
        if (sharedPreferences == null) {
            return 0L;
        }
        return sharedPreferences.getLong(f119391b, 0L);
    }

    /* renamed from: c */
    public static void m126502c(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f119390a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(f119397h, true).commit();
        }
    }

    /* renamed from: d */
    public static void m126503d(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f119390a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(f119397h, false).commit();
        }
    }

    /* renamed from: e */
    public static boolean m126504e(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f119390a, 0);
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.getBoolean(f119397h, false);
    }

    /* renamed from: a */
    public static int m126497a(Context context) {
        int i11;
        synchronized (f119400k) {
            i11 = f119399j;
        }
        return i11;
    }

    /* renamed from: a */
    public static boolean m126500a(long j11, long j12, int i11) {
        Date date = new Date(j12);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j11));
        calendar.add(10, i11);
        return date.after(calendar.getTime());
    }

    /* renamed from: a */
    public static void m126498a(Context context, long j11) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f119390a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong(f119391b, j11).commit();
        }
    }
}
