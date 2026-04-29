package com.cmic.gen.sdk.p273c.p274a;

import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p273c.C25219b;
import com.cmic.gen.sdk.p273c.p276c.C25232c;
import com.cmic.gen.sdk.p273c.p277d.C25235a;
import com.cmic.gen.sdk.p273c.p277d.C25236b;
import com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c;
import com.cmic.gen.sdk.p279e.C25244c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25217c implements InterfaceC25216b {

    /* renamed from: a */
    private InterfaceC25216b f95774a;

    /* renamed from: b */
    private InterfaceC25237c f95775b;

    /* renamed from: c */
    private final C25219b f95776c = new C25219b();

    @Override // com.cmic.gen.sdk.p273c.p274a.InterfaceC25216b
    /* renamed from: a */
    public void mo103027a(C25232c c25232c, InterfaceC25237c interfaceC25237c, C25198a c25198a) {
        m103030b(c25232c, interfaceC25237c, c25198a);
    }

    /* renamed from: b */
    public void m103030b(final C25232c c25232c, final InterfaceC25237c interfaceC25237c, final C25198a c25198a) {
        if (this.f95774a != null) {
            this.f95775b = new InterfaceC25237c() { // from class: com.cmic.gen.sdk.c.a.c.1
                @Override // com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c
                /* renamed from: a */
                public void mo103032a(C25236b c25236b) {
                    if (c25236b.m103136d()) {
                        C25217c.this.m103030b(C25217c.this.f95776c.m103037a(c25232c, c25236b, c25198a), interfaceC25237c, c25198a);
                    } else if (TextUtils.isEmpty(C25217c.this.f95776c.m103038a())) {
                        interfaceC25237c.mo103032a(c25236b);
                    } else {
                        C25217c.this.m103030b(C25217c.this.f95776c.m103039b(c25232c, c25236b, c25198a), interfaceC25237c, c25198a);
                    }
                }

                @Override // com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c
                /* renamed from: a */
                public void mo103031a(C25235a c25235a) {
                    if (c25232c.m103128j()) {
                        C25244c.m103186a("RetryAndRedirectInterceptor", "retry: " + c25232c.m103115a());
                        C25217c.this.m103030b(c25232c, interfaceC25237c, c25198a);
                        return;
                    }
                    interfaceC25237c.mo103031a(c25235a);
                }
            };
            if (c25232c.m103125g()) {
                this.f95774a.mo103027a(c25232c, this.f95775b, c25198a);
            } else {
                interfaceC25237c.mo103031a(C25235a.m103130a(200025));
            }
        }
    }

    /* renamed from: a */
    public void m103029a(InterfaceC25216b interfaceC25216b) {
        this.f95774a = interfaceC25216b;
    }
}
