package cn.com.chinatelecom.account.api;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p071d.C3246a;

/* renamed from: cn.com.chinatelecom.account.api.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3230b {

    /* renamed from: a */
    public static int f4039a = 0;

    /* renamed from: b */
    public static int f4040b = 1;

    /* renamed from: c */
    public static int f4041c = 2;

    /* renamed from: d */
    public static int f4042d = 3;

    /* renamed from: e */
    private static boolean f4043e;

    /* renamed from: a */
    public static String m5689a(Context context, String str) {
        return Helper.gscret(context, str);
    }

    /* renamed from: a */
    public static String m5690a(String str) {
        return Helper.sgwret(str);
    }

    /* renamed from: b */
    public static String m5693b() {
        return C3225a.f4021a;
    }

    /* renamed from: c */
    public static String m5694c() {
        return C3225a.f4022b;
    }

    /* renamed from: a */
    public static void m5691a() {
        ClientUtils.setSdkType(1);
    }

    /* renamed from: a */
    public static boolean m5692a(Context context) {
        String strM5777b = C3246a.m5777b(context);
        return !TextUtils.isEmpty(strM5777b) && strM5777b.equals("1");
    }
}
