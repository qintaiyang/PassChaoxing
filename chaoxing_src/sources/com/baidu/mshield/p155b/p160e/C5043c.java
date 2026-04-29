package com.baidu.mshield.p155b.p160e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.sec.privacy.p198e.C5329c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5043c {
    /* renamed from: a */
    public static PackageInfo m15323a(Context context, String str, int i11) {
        try {
            C5036a.m15289a("---privacy getPackageInfo---" + System.currentTimeMillis());
            return C5329c.m16850a(context).m16851a(str, i11);
        } catch (PackageManager.NameNotFoundException e11) {
            C5036a.m15290a(e11);
            return null;
        }
    }
}
