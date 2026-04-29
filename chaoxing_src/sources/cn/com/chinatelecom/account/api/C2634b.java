package cn.com.chinatelecom.account.api;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p023d.C2650a;

/* renamed from: cn.com.chinatelecom.account.api.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2634b {

    /* renamed from: a */
    public static int f2096a = 0;

    /* renamed from: b */
    public static int f2097b = 1;

    /* renamed from: c */
    public static int f2098c = 2;

    /* renamed from: d */
    public static int f2099d = 3;

    /* renamed from: e */
    private static boolean f2100e;

    /* renamed from: a */
    public static String m2093a(Context context, String str) {
        return Helper.gscret(context, str);
    }

    /* renamed from: a */
    public static String m2094a(String str) {
        return Helper.sgwret(str);
    }

    /* renamed from: b */
    public static String m2097b() {
        return C2629a.f2078a;
    }

    /* renamed from: c */
    public static String m2098c() {
        return C2629a.f2079b;
    }

    /* renamed from: a */
    public static void m2095a() {
        ClientUtils.setSdkType(1);
    }

    /* renamed from: a */
    public static boolean m2096a(Context context) {
        String strM2181b = C2650a.m2181b(context);
        return !TextUtils.isEmpty(strM2181b) && strM2181b.equals("1");
    }
}
