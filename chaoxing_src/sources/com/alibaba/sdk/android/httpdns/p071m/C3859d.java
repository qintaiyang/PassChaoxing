package com.alibaba.sdk.android.httpdns.p071m;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.m.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3859d {

    /* renamed from: a */
    private final C3800b f7655a;

    /* renamed from: a */
    private final b f7657a;

    /* renamed from: a */
    private final C3858c f7656a = new C3858c();

    /* renamed from: a */
    private final C3861f f7658a = new C3861f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.m.d$a */
    public class a implements InterfaceC3832i<C3862g> {

        /* renamed from: a */
        final /* synthetic */ String f7660a;

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo8219a(C3862g c3862g) {
            if (!c3862g.m8412a()) {
                HttpDnsLog.m8387c("disable service by server response " + c3862g.toString());
                C3859d.this.f7655a.m8155c(false);
                return;
            }
            if (!C3859d.this.f7655a.m8156c()) {
                C3859d.this.f7655a.m8155c(true);
            }
            if (c3862g.m8414a() != null) {
                C3859d.this.m8405a(this.f7660a, c3862g.m8414a(), c3862g.m8415b(), c3862g.m8416b(), c3862g.m8413a());
                C3859d.this.f7656a.m8396a(this.f7660a, c3862g.m8414a(), c3862g.m8415b(), c3862g.m8416b(), c3862g.m8413a());
            }
            if (C3859d.this.f7655a.m8135a().m8193b(c3862g.m8411a())) {
                C3859d.this.f7655a.m8138a();
            }
            C3859d.this.f7658a.m8408a(this.f7660a);
        }

        public a(String str) {
            this.f7660a = str;
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a */
        public void mo8220a(Throwable th) {
            HttpDnsLog.m8386b("update server ips fail", th);
            C3859d.this.f7658a.m8408a(this.f7660a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.m.d$b */
    public interface b {
        /* renamed from: a */
        void mo8172a(boolean z9);
    }

    public C3859d(C3800b c3800b, b bVar) {
        this.f7655a = c3800b;
        this.f7657a = bVar;
    }

    /* renamed from: a */
    public void m8406a(int i9) {
        m8407a(this.f7655a.m8157d(), i9);
    }

    /* renamed from: a */
    public void m8407a(String str, int i9) {
        String[] strArrM8398a = this.f7656a.m8398a(str);
        int[] iArrM8397a = this.f7656a.m8397a(str);
        String[] strArrM8400b = this.f7656a.m8400b(str);
        int[] iArrM8399b = this.f7656a.m8399b(str);
        if (strArrM8398a != null || strArrM8400b != null) {
            m8405a(str, strArrM8398a, iArrM8397a, strArrM8400b, iArrM8399b);
        } else if (this.f7658a.m8409a(str)) {
            C3863h.m8417a(this.f7655a, str, i9, new a(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8405a(String str, String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        b bVar;
        boolean z9 = !CommonUtil.regionEquals(this.f7655a.m8134a().m8077a(), str);
        if (!this.f7655a.m8134a().m8098b(str, strArr, iArr, strArr2, iArr2) || (bVar = this.f7657a) == null) {
            return;
        }
        bVar.mo8172a(z9);
    }
}
