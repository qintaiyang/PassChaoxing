package com.meizu.p367t;

import com.meizu.p367t.C29021c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29029k {

    /* renamed from: a */
    private final C29027i f109330a;

    /* renamed from: b */
    private final int f109331b;

    /* renamed from: c */
    private final String f109332c;

    /* renamed from: d */
    private final C29021c f109333d;

    /* renamed from: e */
    private final AbstractC29030l f109334e;

    /* renamed from: f */
    private final C29029k f109335f;

    /* renamed from: g */
    private final C29029k f109336g;

    /* renamed from: h */
    private final C29029k f109337h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.k$b */
    public static class b {

        /* renamed from: a */
        private C29027i f109338a;

        /* renamed from: c */
        private String f109340c;

        /* renamed from: e */
        private AbstractC29030l f109342e;

        /* renamed from: f */
        private C29029k f109343f;

        /* renamed from: g */
        private C29029k f109344g;

        /* renamed from: h */
        private C29029k f109345h;

        /* renamed from: b */
        private int f109339b = -1;

        /* renamed from: d */
        private C29021c.b f109341d = new C29021c.b();

        /* renamed from: a */
        public b m116394a(int i11) {
            this.f109339b = i11;
            return this;
        }

        /* renamed from: a */
        public b m116395a(C29021c c29021c) {
            this.f109341d = c29021c.m116284b();
            return this;
        }

        /* renamed from: a */
        public b m116396a(C29027i c29027i) {
            this.f109338a = c29027i;
            return this;
        }

        /* renamed from: a */
        public b m116397a(AbstractC29030l abstractC29030l) {
            this.f109342e = abstractC29030l;
            return this;
        }

        /* renamed from: a */
        public b m116398a(String str) {
            this.f109340c = str;
            return this;
        }

        /* renamed from: a */
        public C29029k m116399a() {
            if (this.f109338a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f109339b >= 0) {
                return new C29029k(this);
            }
            throw new IllegalStateException("code < 0: " + this.f109339b);
        }
    }

    private C29029k(b bVar) {
        this.f109330a = bVar.f109338a;
        this.f109331b = bVar.f109339b;
        this.f109332c = bVar.f109340c;
        this.f109333d = bVar.f109341d.m116290a();
        this.f109334e = bVar.f109342e;
        this.f109335f = bVar.f109343f;
        this.f109336g = bVar.f109344g;
        this.f109337h = bVar.f109345h;
    }

    /* renamed from: a */
    public AbstractC29030l m116384a() {
        return this.f109334e;
    }

    /* renamed from: b */
    public int m116385b() {
        return this.f109331b;
    }

    public String toString() {
        return "Response{protocol=, code=" + this.f109331b + ", message=" + this.f109332c + ", url=" + this.f109330a.m116362e() + '}';
    }
}
