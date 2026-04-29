package com.meizu.p367t;

import anet.channel.request.Request;
import com.android.volley.toolbox.HttpClientStack;
import com.meizu.p367t.C29021c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.t.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29027i {

    /* renamed from: a */
    private final C29024f f109314a;

    /* renamed from: b */
    private final String f109315b;

    /* renamed from: c */
    private final C29021c f109316c;

    /* renamed from: d */
    private final AbstractC29028j f109317d;

    /* renamed from: e */
    private final Object f109318e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.t.i$b */
    public static class b {

        /* renamed from: a */
        private C29024f f109319a;

        /* renamed from: b */
        private String f109320b = "GET";

        /* renamed from: c */
        private C29021c.b f109321c = new C29021c.b();

        /* renamed from: d */
        private AbstractC29028j f109322d;

        /* renamed from: e */
        private Object f109323e;

        /* renamed from: b */
        public b m116375b() {
            return m116372a("GET", (AbstractC29028j) null);
        }

        /* renamed from: d */
        public b m116379d(AbstractC29028j abstractC29028j) {
            return m116372a(Request.Method.PUT, abstractC29028j);
        }

        /* renamed from: a */
        public b m116368a(C29021c c29021c) {
            this.f109321c = c29021c.m116284b();
            return this;
        }

        /* renamed from: b */
        public b m116376b(AbstractC29028j abstractC29028j) {
            return m116372a(HttpClientStack.HttpPatch.METHOD_NAME, abstractC29028j);
        }

        /* renamed from: c */
        public b m116377c() {
            return m116372a("HEAD", (AbstractC29028j) null);
        }

        /* renamed from: a */
        public b m116369a(C29024f c29024f) {
            if (c29024f == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.f109319a = c29024f;
            return this;
        }

        /* renamed from: c */
        public b m116378c(AbstractC29028j abstractC29028j) {
            return m116372a("POST", abstractC29028j);
        }

        /* renamed from: a */
        public b m116370a(AbstractC29028j abstractC29028j) {
            return m116372a(Request.Method.DELETE, abstractC29028j);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public b m116371a(String str) {
            String string;
            StringBuilder sb2;
            int i11;
            C29024f c29024fM116315b;
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                sb2 = new StringBuilder();
                sb2.append("http:");
                i11 = 3;
            } else {
                if (!str.regionMatches(true, 0, "wss:", 0, 4)) {
                    string = str;
                    c29024fM116315b = C29024f.m116315b(string);
                    if (c29024fM116315b == null) {
                        return m116369a(c29024fM116315b);
                    }
                    throw new IllegalArgumentException("unexpected url: " + string);
                }
                sb2 = new StringBuilder();
                sb2.append("https:");
                i11 = 4;
            }
            sb2.append(str.substring(i11));
            string = sb2.toString();
            c29024fM116315b = C29024f.m116315b(string);
            if (c29024fM116315b == null) {
            }
        }

        /* renamed from: a */
        public b m116372a(String str, AbstractC29028j abstractC29028j) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            if (abstractC29028j != null && !C29022d.m116292a(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (abstractC29028j != null || !C29022d.m116293b(str)) {
                this.f109320b = str;
                this.f109322d = abstractC29028j;
                return this;
            }
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }

        /* renamed from: a */
        public b m116373a(String str, String str2) {
            this.f109321c.m116289a(str, str2);
            return this;
        }

        /* renamed from: a */
        public C29027i m116374a() {
            if (this.f109319a != null) {
                return new C29027i(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    private C29027i(b bVar) {
        this.f109314a = bVar.f109319a;
        this.f109315b = bVar.f109320b;
        this.f109316c = bVar.f109321c.m116290a();
        this.f109317d = bVar.f109322d;
        this.f109318e = bVar.f109323e != null ? bVar.f109323e : this;
    }

    /* renamed from: a */
    public AbstractC29028j m116357a() {
        return this.f109317d;
    }

    /* renamed from: a */
    public String m116358a(String str) {
        return this.f109316c.m116282a(str);
    }

    /* renamed from: c */
    public C29021c m116360c() {
        return this.f109316c;
    }

    /* renamed from: d */
    public String m116361d() {
        return this.f109315b;
    }

    /* renamed from: e */
    public C29024f m116362e() {
        return this.f109314a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request{method=");
        sb2.append(this.f109315b);
        sb2.append(", url=");
        sb2.append(this.f109314a);
        sb2.append(", tag=");
        Object obj = this.f109318e;
        if (obj == this) {
            obj = null;
        }
        sb2.append(obj);
        sb2.append('}');
        return sb2.toString();
    }

    /* renamed from: b */
    public int m116359b() {
        if ("POST".equals(m116361d())) {
            return 1;
        }
        if (Request.Method.PUT.equals(m116361d())) {
            return 2;
        }
        if (Request.Method.DELETE.equals(m116361d())) {
            return 3;
        }
        if ("HEAD".equals(m116361d())) {
            return 4;
        }
        if (HttpClientStack.HttpPatch.METHOD_NAME.equals(m116361d())) {
            return 5;
        }
        return 0;
    }
}
