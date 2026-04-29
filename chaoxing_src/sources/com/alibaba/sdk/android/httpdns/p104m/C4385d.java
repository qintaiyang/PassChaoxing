package com.alibaba.sdk.android.httpdns.p104m;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4385d {

    /* renamed from: a */
    private final C4326b f9382a;

    /* renamed from: a */
    private final b f9384a;

    /* renamed from: a */
    private final C4384c f9383a = new C4384c();

    /* renamed from: a */
    private final C4387f f9385a = new C4387f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.m.d$a */
    public class a implements InterfaceC4358i<C4388g> {

        /* renamed from: a */
        final /* synthetic */ String f9387a;

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo11501a(C4388g c4388g) {
            if (!c4388g.m11694a()) {
                HttpDnsLog.m11669c("disable service by server response " + c4388g.toString());
                C4385d.this.f9382a.m11437c(false);
                return;
            }
            if (!C4385d.this.f9382a.m11438c()) {
                C4385d.this.f9382a.m11437c(true);
            }
            if (c4388g.m11696a() != null) {
                C4385d.this.m11687a(this.f9387a, c4388g.m11696a(), c4388g.m11697b(), c4388g.m11698b(), c4388g.m11695a());
                C4385d.this.f9383a.m11678a(this.f9387a, c4388g.m11696a(), c4388g.m11697b(), c4388g.m11698b(), c4388g.m11695a());
            }
            if (C4385d.this.f9382a.m11417a().m11475b(c4388g.m11693a())) {
                C4385d.this.f9382a.m11420a();
            }
            C4385d.this.f9385a.m11690a(this.f9387a);
        }

        public a(String str) {
            this.f9387a = str;
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a */
        public void mo11502a(Throwable th2) {
            HttpDnsLog.m11668b("update server ips fail", th2);
            C4385d.this.f9385a.m11690a(this.f9387a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.m.d$b */
    public interface b {
        /* renamed from: a */
        void mo11454a(boolean z11);
    }

    public C4385d(C4326b c4326b, b bVar) {
        this.f9382a = c4326b;
        this.f9384a = bVar;
    }

    /* renamed from: a */
    public void m11688a(int i11) {
        m11689a(this.f9382a.m11439d(), i11);
    }

    /* renamed from: a */
    public void m11689a(String str, int i11) {
        String[] strArrM11680a = this.f9383a.m11680a(str);
        int[] iArrM11679a = this.f9383a.m11679a(str);
        String[] strArrM11682b = this.f9383a.m11682b(str);
        int[] iArrM11681b = this.f9383a.m11681b(str);
        if (strArrM11680a != null || strArrM11682b != null) {
            m11687a(str, strArrM11680a, iArrM11679a, strArrM11682b, iArrM11681b);
        } else if (this.f9385a.m11691a(str)) {
            C4389h.m11699a(this.f9382a, str, i11, new a(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11687a(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        b bVar;
        boolean z11 = !CommonUtil.regionEquals(this.f9382a.m11416a().m11359a(), str);
        if (!this.f9382a.m11416a().m11380b(str, strArr, iArr, strArr2, iArr2) || (bVar = this.f9384a) == null) {
            return;
        }
        bVar.mo11454a(z11);
    }
}
