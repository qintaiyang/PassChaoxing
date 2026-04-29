package cn.com.chinatelecom.account.api;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p038d.C2733a;

/* renamed from: cn.com.chinatelecom.account.api.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2717b {

    /* renamed from: a */
    public static int f2338a = 0;

    /* renamed from: b */
    public static int f2339b = 1;

    /* renamed from: c */
    public static int f2340c = 2;

    /* renamed from: d */
    public static int f2341d = 3;

    /* renamed from: e */
    private static boolean f2342e;

    /* renamed from: a */
    public static String m2398a(Context context, String str) {
        return Helper.gscret(context, str);
    }

    /* renamed from: a */
    public static String m2399a(String str) {
        return Helper.sgwret(str);
    }

    /* renamed from: b */
    public static String m2402b() {
        return C2712a.f2320a;
    }

    /* renamed from: c */
    public static String m2403c() {
        return C2712a.f2321b;
    }

    /* renamed from: a */
    public static void m2400a() {
        ClientUtils.setSdkType(1);
    }

    /* renamed from: a */
    public static boolean m2401a(Context context) {
        String strM2486b = C2733a.m2486b(context);
        return !TextUtils.isEmpty(strM2486b) && strM2486b.equals("1");
    }
}
