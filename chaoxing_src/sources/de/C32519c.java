package de;

import ee.InterfaceC32806a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: de.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32519c {

    /* renamed from: a */
    public final boolean f125857a;

    /* renamed from: b */
    public final String f125858b;

    /* renamed from: c */
    public final String f125859c;

    /* renamed from: d */
    public final AbstractC32521e f125860d;

    /* renamed from: e */
    public final InterfaceC32806a f125861e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: de.c$b */
    public static final class b {

        /* renamed from: a */
        public boolean f125862a;

        /* renamed from: b */
        public String f125863b;

        /* renamed from: c */
        public String f125864c;

        /* renamed from: d */
        public AbstractC32521e f125865d;

        /* renamed from: e */
        public InterfaceC32806a f125866e;

        public b() {
        }

        public b(C32519c configuration) {
            if (configuration != null) {
                this.f125862a = configuration.f125857a;
                this.f125863b = configuration.f125858b;
                this.f125864c = configuration.f125859c;
                this.f125865d = configuration.f125860d;
                this.f125866e = configuration.f125861e;
            }
        }

        /* renamed from: a */
        public C32519c m132388a() {
            return new C32519c(this);
        }

        /* renamed from: b */
        public b m132389b(String acceptLanguage) {
            this.f125864c = acceptLanguage;
            return this;
        }

        /* renamed from: c */
        public b m132390c(InterfaceC32806a cookieHandler) {
            this.f125866e = cookieHandler;
            return this;
        }

        /* renamed from: d */
        public b m132391d(AbstractC32521e headerInterceptorFactory) {
            this.f125865d = headerInterceptorFactory;
            return this;
        }

        /* renamed from: e */
        public b m132392e(boolean trustServerCertificate) {
            this.f125862a = trustServerCertificate;
            return this;
        }

        /* renamed from: f */
        public b m132393f(String userAgent) {
            this.f125863b = userAgent;
            return this;
        }
    }

    public C32519c(b builder) {
        this.f125857a = builder.f125862a;
        this.f125858b = builder.f125863b;
        this.f125859c = builder.f125864c;
        this.f125860d = builder.f125865d;
        this.f125861e = builder.f125866e;
    }

    /* renamed from: f */
    public String m132382f() {
        return this.f125859c;
    }

    /* renamed from: g */
    public InterfaceC32806a m132383g() {
        return this.f125861e;
    }

    /* renamed from: h */
    public AbstractC32521e m132384h() {
        return this.f125860d;
    }

    /* renamed from: i */
    public String m132385i() {
        return this.f125858b;
    }

    /* renamed from: j */
    public boolean m132386j() {
        return this.f125857a;
    }

    /* renamed from: k */
    public b m132387k() {
        return new b(this);
    }
}
