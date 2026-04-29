package com.baidu.sec.privacy.p198e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.baidu.sec.privacy.p197d.C5325a;
import com.baidu.sec.privacy.p200f.C5333c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5329c {

    /* renamed from: a */
    public static volatile C5329c f15393a;

    /* renamed from: b */
    public static Context f15394b;

    /* renamed from: a */
    public static C5329c m16850a(Context context) {
        if (f15393a == null) {
            synchronized (C5329c.class) {
                f15393a = new C5329c(context);
            }
        }
        return f15393a;
    }

    public C5329c(Context context) {
        f15394b = context;
    }

    /* renamed from: a */
    public PackageInfo m16851a(String str, int i11) throws PackageManager.NameNotFoundException {
        try {
            if (C5325a.m16803b(19)) {
                return f15394b.getPackageManager().getPackageInfo(str, i11);
            }
            return null;
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return null;
        }
    }
}
