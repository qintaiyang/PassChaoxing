package com.vivo.push.restructure.request;

import android.content.Intent;
import android.os.Bundle;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.request.p492a.C31755c;
import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.request.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31749a<I extends InterfaceC31752b, O extends InterfaceC31752b> {

    /* renamed from: a */
    private int f121568a = 2020;

    /* renamed from: b */
    private I f121569b;

    /* renamed from: a */
    public final Intent m127979a(int i11) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("client_pkgname", C31723a.m127910a().m127912b().getPackageName());
        bundle.putBoolean("support_rf", true);
        C31755c c31755c = new C31755c(this.f121568a, i11);
        C31751a c31751a = new C31751a();
        c31755c.mo127771a(c31751a);
        bundle.putString("cf_content", c31751a.m127991d());
        C31751a c31751a2 = new C31751a();
        this.f121569b.mo127771a(c31751a2);
        bundle.putString("content", c31751a2.m127991d());
        intent.putExtras(bundle);
        return intent;
    }

    /* renamed from: a */
    public abstract O mo127769a(C31751a c31751a);

    public AbstractC31749a(I i11) {
        this.f121569b = i11;
    }
}
