package er;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: er.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32879a {

    /* renamed from: a */
    public String f126709a;

    /* renamed from: b */
    public String f126710b;

    /* renamed from: c */
    public Map<String, String> f126711c;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C32879a)) {
            return false;
        }
        C32879a c32879a = (C32879a) obj;
        return this.f126709a.equals(c32879a.m133681c()) && this.f126710b.equals(c32879a.m133680b());
    }

    /* renamed from: a */
    public Map<String, String> m133679a() {
        return this.f126711c;
    }

    /* renamed from: b */
    public String m133680b() {
        return this.f126710b;
    }

    /* renamed from: c */
    public String m133681c() {
        return this.f126709a;
    }

    /* renamed from: d */
    public void m133682d(Map<String, String> headers) {
        this.f126711c = headers;
    }

    /* renamed from: e */
    public void m133683e(String name) {
        this.f126710b = name;
    }

    /* renamed from: f */
    public void m133684f(String url) {
        this.f126709a = url;
    }

    public String toString() {
        return "download task: name" + this.f126710b + " url:" + this.f126709a;
    }

    public C32879a(String url, String name, Map<String, String> headers) {
        this.f126709a = url;
        this.f126710b = name;
        this.f126711c = headers;
    }
}
