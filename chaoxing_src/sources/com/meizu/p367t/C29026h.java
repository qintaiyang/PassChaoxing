package com.meizu.p367t;

import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.meizu.p371x.C29039b;
import com.meizu.p371x.C29042e;
import com.meizu.p371x.InterfaceC29040c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C29026h extends AbstractC29028j {

    /* renamed from: f */
    public static final C29025g f109296f = C29025g.m116346a("multipart/mixed");

    /* renamed from: g */
    public static final C29025g f109297g = C29025g.m116346a("multipart/alternative");

    /* renamed from: h */
    public static final C29025g f109298h = C29025g.m116346a("multipart/digest");

    /* renamed from: i */
    public static final C29025g f109299i = C29025g.m116346a("multipart/parallel");

    /* renamed from: j */
    public static final C29025g f109300j = C29025g.m116346a("multipart/form-data");

    /* renamed from: k */
    private static final byte[] f109301k = {58, ISO7816.INS_VERIFY_20};

    /* renamed from: l */
    private static final byte[] f109302l = {13, 10};

    /* renamed from: m */
    private static final byte[] f109303m = {45, 45};

    /* renamed from: a */
    private final C29042e f109304a;

    /* renamed from: b */
    private final C29025g f109305b;

    /* renamed from: c */
    private final C29025g f109306c;

    /* renamed from: d */
    private final List<b> f109307d;

    /* renamed from: e */
    private long f109308e = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.h$a */
    public static final class a {

        /* renamed from: a */
        private final C29042e f109309a;

        /* renamed from: b */
        private C29025g f109310b;

        /* renamed from: c */
        private final List<b> f109311c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        /* renamed from: a */
        public a m116350a(C29021c c29021c, AbstractC29028j abstractC29028j) {
            return m116352a(b.m116355a(c29021c, abstractC29028j));
        }

        public a(String str) {
            this.f109310b = C29026h.f109296f;
            this.f109311c = new ArrayList();
            this.f109309a = C29042e.m116454b(str);
        }

        /* renamed from: a */
        public a m116351a(C29025g c29025g) {
            if (c29025g == null) {
                throw new NullPointerException("type == null");
            }
            if ("multipart".equals(c29025g.m116348b())) {
                this.f109310b = c29025g;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + c29025g);
        }

        /* renamed from: a */
        public a m116352a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("part == null");
            }
            this.f109311c.add(bVar);
            return this;
        }

        /* renamed from: a */
        public C29026h m116353a() {
            if (this.f109311c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new C29026h(this.f109309a, this.f109310b, this.f109311c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.h$b */
    public static final class b {

        /* renamed from: a */
        private final C29021c f109312a;

        /* renamed from: b */
        private final AbstractC29028j f109313b;

        /* renamed from: a */
        public static b m116355a(C29021c c29021c, AbstractC29028j abstractC29028j) {
            if (abstractC29028j == null) {
                throw new NullPointerException("body == null");
            }
            if (c29021c != null && c29021c.m116282a("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (c29021c == null || c29021c.m116282a("Content-Length") == null) {
                return new b(c29021c, abstractC29028j);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }

        private b(C29021c c29021c, AbstractC29028j abstractC29028j) {
            this.f109312a = c29021c;
            this.f109313b = abstractC29028j;
        }
    }

    @Override // com.meizu.p367t.AbstractC29028j
    /* renamed from: a */
    public long mo116273a() throws IOException {
        long j11 = this.f109308e;
        if (j11 != -1) {
            return j11;
        }
        long jM116349a = m116349a((InterfaceC29040c) null, true);
        this.f109308e = jM116349a;
        return jM116349a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private long m116349a(InterfaceC29040c interfaceC29040c, boolean z11) throws IOException {
        C29039b c29039b;
        if (z11) {
            interfaceC29040c = new C29039b();
            c29039b = interfaceC29040c;
        } else {
            c29039b = 0;
        }
        int size = this.f109307d.size();
        long j11 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f109307d.get(i11);
            C29021c c29021c = bVar.f109312a;
            AbstractC29028j abstractC29028j = bVar.f109313b;
            interfaceC29040c.write(f109303m);
            interfaceC29040c.mo116427a(this.f109304a);
            interfaceC29040c.write(f109302l);
            if (c29021c != null) {
                int iM116286c = c29021c.m116286c();
                for (int i12 = 0; i12 < iM116286c; i12++) {
                    interfaceC29040c.mo116428a(c29021c.m116281a(i12)).write(f109301k).mo116428a(c29021c.m116285b(i12)).write(f109302l);
                }
            }
            C29025g c29025gMo116275b = abstractC29028j.mo116275b();
            if (c29025gMo116275b != null) {
                interfaceC29040c.mo116428a("Content-Type: ").mo116428a(c29025gMo116275b.toString()).write(f109302l);
            }
            long jMo116273a = abstractC29028j.mo116273a();
            if (jMo116273a != -1) {
                interfaceC29040c.mo116428a("Content-Length: ").mo116426a(jMo116273a).write(f109302l);
            } else if (z11) {
                c29039b.m116445e();
                return -1L;
            }
            byte[] bArr = f109302l;
            interfaceC29040c.write(bArr);
            if (z11) {
                j11 += jMo116273a;
            } else {
                abstractC29028j.mo116274a(interfaceC29040c);
            }
            interfaceC29040c.write(bArr);
        }
        byte[] bArr2 = f109303m;
        interfaceC29040c.write(bArr2);
        interfaceC29040c.mo116427a(this.f109304a);
        interfaceC29040c.write(bArr2);
        interfaceC29040c.write(f109302l);
        if (!z11) {
            return j11;
        }
        long size2 = j11 + c29039b.size();
        c29039b.m116445e();
        return size2;
    }

    @Override // com.meizu.p367t.AbstractC29028j
    /* renamed from: b */
    public C29025g mo116275b() {
        return this.f109306c;
    }

    public C29026h(C29042e c29042e, C29025g c29025g, List<b> list) {
        this.f109304a = c29042e;
        this.f109305b = c29025g;
        this.f109306c = C29025g.m116346a(c29025g + "; boundary=" + c29042e.m116462d());
        this.f109307d = C29031m.m116404a(list);
    }

    @Override // com.meizu.p367t.AbstractC29028j
    /* renamed from: a */
    public void mo116274a(InterfaceC29040c interfaceC29040c) throws IOException {
        m116349a(interfaceC29040c, false);
    }
}
