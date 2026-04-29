package com.umeng.message.proguard;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.j6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31138j6 {

    /* renamed from: a */
    public final String f120004a;

    /* renamed from: b */
    public final String f120005b;

    /* renamed from: c */
    public final String f120006c;

    /* renamed from: d */
    public final long f120007d;

    /* renamed from: e */
    public final int f120008e;

    public C31138j6(Object obj, PackageInfo packageInfo) {
        int i11;
        String strValueOf;
        PackageManager packageManager = (PackageManager) obj;
        this.f120004a = packageInfo.packageName;
        this.f120006c = packageInfo.versionName;
        this.f120007d = packageInfo.lastUpdateTime;
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null) {
            i11 = -1;
        } else {
            int i12 = applicationInfo.flags;
            if ((i12 & 1) != 0 || (i12 & 128) != 0) {
                i11 = 0;
            } else {
                i11 = 1;
            }
        }
        this.f120008e = i11;
        try {
            strValueOf = String.valueOf(packageManager.getApplicationLabel(applicationInfo));
        } catch (Throwable unused) {
            strValueOf = "";
        }
        this.f120005b = strValueOf;
    }
}
