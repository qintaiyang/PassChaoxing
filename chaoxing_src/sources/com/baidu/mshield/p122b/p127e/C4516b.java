package com.baidu.mshield.p122b.p127e;

import android.content.Context;
import android.net.NetworkInfo;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.sec.privacy.p165e.C4802b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4516b {
    /* renamed from: a */
    public static NetworkInfo m12041a(Context context) {
        C4510a.m12008a("---privacy getActiveNetworkInfo---" + System.currentTimeMillis());
        return C4802b.m13567a(context).m13568a();
    }
}
