package com.vivo.push.restructure.p488a.p489a;

import android.text.TextUtils;
import com.vivo.push.p481b.C31627h;
import com.vivo.push.restructure.p488a.InterfaceC31724a;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a.a.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31737m {

    /* renamed from: a */
    private String f121549a;

    /* renamed from: b */
    private String f121550b;

    /* renamed from: a */
    public final C31627h m127947a() {
        if (!TextUtils.isEmpty(this.f121549a) && !TextUtils.isEmpty(this.f121550b)) {
            return new C31627h(this.f121549a, this.f121550b);
        }
        C31802u.m128140a("convertOffLineMsg() error, mMessageID = " + this.f121549a + ", mNodeArrayInfo = " + this.f121550b);
        return null;
    }

    public C31737m(InterfaceC31724a interfaceC31724a, String str) {
        if (interfaceC31724a != null) {
            this.f121549a = interfaceC31724a.mo127919a();
        }
        this.f121550b = str;
    }
}
