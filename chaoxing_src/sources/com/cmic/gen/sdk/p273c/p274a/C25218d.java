package com.cmic.gen.sdk.p273c.p274a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p273c.p276c.C25232c;
import com.cmic.gen.sdk.p273c.p277d.C25235a;
import com.cmic.gen.sdk.p273c.p277d.C25236b;
import com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25256o;
import com.cmic.gen.sdk.p279e.C25260s;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25218d implements InterfaceC25216b {

    /* renamed from: a */
    private InterfaceC25216b f95781a;

    @Override // com.cmic.gen.sdk.p273c.p274a.InterfaceC25216b
    /* renamed from: a */
    public void mo103027a(final C25232c c25232c, final InterfaceC25237c interfaceC25237c, final C25198a c25198a) {
        if (!c25232c.m103120b()) {
            m103034b(c25232c, interfaceC25237c, c25198a);
        } else {
            final C25260s c25260sM103270a = C25260s.m103270a((Context) null);
            c25260sM103270a.m103272a(new C25260s.a() { // from class: com.cmic.gen.sdk.c.a.d.1

                /* renamed from: f */
                private final AtomicBoolean f95787f = new AtomicBoolean(false);

                @Override // com.cmic.gen.sdk.p279e.C25260s.a
                /* renamed from: a */
                public void mo103035a(final Network network, final ConnectivityManager.NetworkCallback networkCallback) {
                    if (this.f95787f.getAndSet(true)) {
                        return;
                    }
                    C25256o.m103256a(new C25256o.a(null, c25198a) { // from class: com.cmic.gen.sdk.c.a.d.1.1
                        @Override // com.cmic.gen.sdk.p279e.C25256o.a
                        /* renamed from: a */
                        public void mo102968a() {
                            if (network != null) {
                                C25244c.m103188b("WifiChangeInterceptor", "onAvailable");
                                c25232c.m103117a(network);
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C25218d.this.m103034b(c25232c, interfaceC25237c, c25198a);
                            } else {
                                interfaceC25237c.mo103031a(C25235a.m103130a(102508));
                            }
                            c25260sM103270a.m103271a(networkCallback);
                        }
                    });
                }
            });
        }
    }

    /* renamed from: b */
    public void m103034b(C25232c c25232c, final InterfaceC25237c interfaceC25237c, C25198a c25198a) {
        InterfaceC25216b interfaceC25216b = this.f95781a;
        if (interfaceC25216b != null) {
            interfaceC25216b.mo103027a(c25232c, new InterfaceC25237c() { // from class: com.cmic.gen.sdk.c.a.d.2
                @Override // com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c
                /* renamed from: a */
                public void mo103032a(C25236b c25236b) {
                    interfaceC25237c.mo103032a(c25236b);
                }

                @Override // com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c
                /* renamed from: a */
                public void mo103031a(C25235a c25235a) {
                    interfaceC25237c.mo103031a(c25235a);
                }
            }, c25198a);
        }
    }

    /* renamed from: a */
    public void m103033a(InterfaceC25216b interfaceC25216b) {
        this.f95781a = interfaceC25216b;
    }
}
