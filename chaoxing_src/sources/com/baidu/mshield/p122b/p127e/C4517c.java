package com.baidu.mshield.p122b.p127e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.sec.privacy.p165e.C4803c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4517c {
    /* renamed from: a */
    public static PackageInfo m12042a(Context context, String str, int i9) {
        try {
            C4510a.m12008a("---privacy getPackageInfo---" + System.currentTimeMillis());
            return C4803c.m13569a(context).m13570a(str, i9);
        } catch (PackageManager.NameNotFoundException e10) {
            C4510a.m12009a(e10);
            return null;
        }
    }
}
