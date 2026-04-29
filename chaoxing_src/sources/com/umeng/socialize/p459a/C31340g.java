package com.umeng.socialize.p459a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31340g {

    /* renamed from: a */
    final String f120552a;

    /* renamed from: b */
    final String f120553b;

    /* renamed from: c */
    final String f120554c;

    /* renamed from: d */
    final long f120555d;

    /* renamed from: e */
    final int f120556e;

    /* renamed from: a */
    private int m127006a(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null) {
            return -1;
        }
        int i11 = applicationInfo.flags;
        return ((i11 & 1) == 0 && (i11 & 128) == 0) ? 1 : 0;
    }

    public C31340g(Object obj, Object obj2) {
        String strValueOf;
        PackageManager packageManager = (PackageManager) obj;
        PackageInfo packageInfo = (PackageInfo) obj2;
        this.f120552a = packageInfo.packageName;
        this.f120554c = packageInfo.versionName;
        this.f120555d = packageInfo.lastUpdateTime;
        this.f120556e = m127006a(packageInfo);
        try {
            strValueOf = String.valueOf(packageManager.getApplicationLabel(packageInfo.applicationInfo));
        } catch (Throwable unused) {
            strValueOf = "";
        }
        this.f120553b = strValueOf;
    }
}
