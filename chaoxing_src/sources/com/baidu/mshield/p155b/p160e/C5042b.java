package com.baidu.mshield.p155b.p160e;

import android.content.Context;
import android.net.NetworkInfo;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.sec.privacy.p198e.C5328b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5042b {
    /* renamed from: a */
    public static NetworkInfo m15322a(Context context) {
        C5036a.m15289a("---privacy getActiveNetworkInfo---" + System.currentTimeMillis());
        return C5328b.m16848a(context).m16849a();
    }
}
