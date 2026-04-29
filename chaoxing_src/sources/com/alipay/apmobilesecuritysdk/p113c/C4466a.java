package com.alipay.apmobilesecuritysdk.p113c;

import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import p975u2.C40417a;
import p975u2.C40420d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4466a {
    /* renamed from: a */
    public static synchronized void m11881a(Context context, String str, String str2, String str3) {
        C40417a c40417aM11884b = m11884b(context, str, str2, str3);
        C40420d.m164295b(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", c40417aM11884b.toString());
    }

    /* renamed from: a */
    public static synchronized void m11882a(String str) {
        C40420d.m164294a(str);
    }

    /* renamed from: a */
    public static synchronized void m11883a(Throwable th2) {
        C40420d.m164296c(th2);
    }

    /* renamed from: b */
    public static C40417a m11884b(Context context, String str, String str2, String str3) {
        String packageName;
        try {
            packageName = context.getPackageName();
        } catch (Throwable unused) {
            packageName = "";
        }
        return new C40417a(Build.MODEL, packageName, "APPSecuritySDK-ALIPAYSDK", "3.4.0.201910161639", str, str2, str3);
    }
}
