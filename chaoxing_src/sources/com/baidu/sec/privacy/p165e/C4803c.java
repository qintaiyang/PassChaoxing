package com.baidu.sec.privacy.p165e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.baidu.sec.privacy.p164d.C4799a;
import com.baidu.sec.privacy.p167f.C4807c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4803c {

    /* renamed from: a */
    public static volatile C4803c f13666a;

    /* renamed from: b */
    public static Context f13667b;

    /* renamed from: a */
    public static C4803c m13569a(Context context) {
        if (f13666a == null) {
            synchronized (C4803c.class) {
                f13666a = new C4803c(context);
            }
        }
        return f13666a;
    }

    public C4803c(Context context) {
        f13667b = context;
    }

    /* renamed from: a */
    public PackageInfo m13570a(String str, int i9) throws PackageManager.NameNotFoundException {
        try {
            if (C4799a.m13522b(19)) {
                return f13667b.getPackageManager().getPackageInfo(str, i9);
            }
            return null;
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return null;
        }
    }
}
