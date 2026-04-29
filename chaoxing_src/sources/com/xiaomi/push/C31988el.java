package com.xiaomi.push;

import com.xiaomi.push.C31989em;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.XMPushService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.el */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31988el implements C32159am.b.a {

    /* renamed from: a */
    private int f122598a;

    /* renamed from: a */
    private AbstractC32004fa f122599a;

    /* renamed from: a */
    private XMPushService f122600a;

    /* renamed from: a */
    private C32159am.b f122601a;

    /* renamed from: a */
    private boolean f122603a = false;

    /* renamed from: a */
    private C32159am.c f122602a = C32159am.c.binding;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.el$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f122605a;

        static {
            int[] iArr = new int[C32159am.c.values().length];
            f122605a = iArr;
            try {
                iArr[C32159am.c.unbind.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122605a[C32159am.c.binding.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122605a[C32159am.c.binded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: b */
    private void m129520b() {
        this.f122601a.m130862b(this);
    }

    /* renamed from: a */
    public void m129522a() {
        this.f122601a.m130860a(this);
        this.f122599a = this.f122600a.m130672a();
    }

    public C31988el(XMPushService xMPushService, C32159am.b bVar) {
        this.f122600a = xMPushService;
        this.f122601a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m129521c() {
        m129520b();
        if (this.f122603a && this.f122598a != 11) {
            C31986ej c31986ejM129540a = C31991eo.m129538a().m129540a();
            int i11 = AnonymousClass2.f122605a[this.f122602a.ordinal()];
            if (i11 != 1) {
                if (i11 == 3) {
                    c31986ejM129540a.f122581a = EnumC31985ei.BIND_SUCCESS.m129481a();
                }
            } else {
                int i12 = this.f122598a;
                if (i12 == 17) {
                    c31986ejM129540a.f122581a = EnumC31985ei.BIND_TCP_READ_TIMEOUT.m129481a();
                } else if (i12 == 21) {
                    c31986ejM129540a.f122581a = EnumC31985ei.BIND_TIMEOUT.m129481a();
                } else {
                    try {
                        C31989em.a aVarM129529c = C31989em.m129529c(C31991eo.m129537a().m129533a());
                        c31986ejM129540a.f122581a = aVarM129529c.f122606a.m129481a();
                        c31986ejM129540a.m129497c(aVarM129529c.f122607a);
                    } catch (NullPointerException unused) {
                        c31986ejM129540a = null;
                    }
                }
            }
            if (c31986ejM129540a != null) {
                c31986ejM129540a.m129492b(this.f122599a.mo129643a());
                c31986ejM129540a.m129501d(this.f122601a.f123980b);
                c31986ejM129540a.f122584b = 1;
                try {
                    c31986ejM129540a.m129483a((byte) Integer.parseInt(this.f122601a.f123986g));
                } catch (NumberFormatException unused2) {
                }
                C31991eo.m129538a().m129543a(c31986ejM129540a);
            }
        }
    }

    @Override // com.xiaomi.push.service.C32159am.b.a
    /* renamed from: a */
    public void mo129523a(C32159am.c cVar, C32159am.c cVar2, int i11) {
        if (!this.f122603a && cVar == C32159am.c.binding) {
            this.f122602a = cVar2;
            this.f122598a = i11;
            this.f122603a = true;
        }
        this.f122600a.m130678a(new XMPushService.AbstractC32134j(4) { // from class: com.xiaomi.push.el.1
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                C31988el.this.m129521c();
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "Handling bind stats";
            }
        });
    }
}
