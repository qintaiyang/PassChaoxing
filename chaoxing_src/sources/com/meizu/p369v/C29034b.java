package com.meizu.p369v;

import com.meizu.p367t.AbstractC29028j;
import com.meizu.p367t.C29025g;
import com.meizu.p368u.InterfaceC29032a;
import com.meizu.p370w.C29037a;
import com.meizu.p371x.AbstractC29043f;
import com.meizu.p371x.C29039b;
import com.meizu.p371x.C29044g;
import com.meizu.p371x.InterfaceC29040c;
import com.meizu.p371x.InterfaceC29049l;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.v.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29034b extends AbstractC29028j {

    /* renamed from: a */
    private final AbstractC29028j f109352a;

    /* renamed from: b */
    private InterfaceC29040c f109353b;

    /* renamed from: c */
    private HandlerC29036d f109354c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.v.b$a */
    public class a extends AbstractC29043f {

        /* renamed from: b */
        long f109355b;

        /* renamed from: c */
        long f109356c;

        public a(InterfaceC29049l interfaceC29049l) {
            super(interfaceC29049l);
            this.f109355b = 0L;
            this.f109356c = 0L;
        }

        @Override // com.meizu.p371x.AbstractC29043f, com.meizu.p371x.InterfaceC29049l
        /* renamed from: a */
        public void mo116416a(C29039b c29039b, long j11) throws IOException {
            super.mo116416a(c29039b, j11);
            if (this.f109356c == 0) {
                this.f109356c = C29034b.this.mo116273a();
            }
            this.f109355b += j11;
            if (C29034b.this.f109354c != null) {
                C29034b.this.f109354c.obtainMessage(1, new C29037a(this.f109355b, this.f109356c)).sendToTarget();
            }
        }
    }

    @Override // com.meizu.p367t.AbstractC29028j
    /* renamed from: a */
    public long mo116273a() throws IOException {
        return this.f109352a.mo116273a();
    }

    @Override // com.meizu.p367t.AbstractC29028j
    /* renamed from: b */
    public C29025g mo116275b() {
        return this.f109352a.mo116275b();
    }

    public C29034b(AbstractC29028j abstractC29028j, InterfaceC29032a interfaceC29032a) {
        this.f109352a = abstractC29028j;
        if (interfaceC29032a != null) {
            this.f109354c = new HandlerC29036d(interfaceC29032a);
        }
    }

    /* renamed from: a */
    private InterfaceC29049l m116415a(InterfaceC29049l interfaceC29049l) {
        return new a(interfaceC29049l);
    }

    @Override // com.meizu.p367t.AbstractC29028j
    /* renamed from: a */
    public void mo116274a(InterfaceC29040c interfaceC29040c) throws IOException {
        if (this.f109353b == null) {
            this.f109353b = C29044g.m116463a(m116415a((InterfaceC29049l) interfaceC29040c));
        }
        this.f109352a.mo116274a(this.f109353b);
        this.f109353b.flush();
    }
}
