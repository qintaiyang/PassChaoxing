package f10;

import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f10.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32941a {

    /* renamed from: a */
    public final String f126934a;

    /* renamed from: b */
    public final String f126935b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C32941a)) {
            return false;
        }
        C32941a c32941a = (C32941a) obj;
        return C35645f0.m144267g(this.f126934a, c32941a.f126934a) && C35645f0.m144267g(this.f126935b, c32941a.f126935b);
    }

    /* renamed from: a */
    public final String m133974a() {
        return this.f126935b;
    }

    /* renamed from: b */
    public final String m133975b() {
        return this.f126934a;
    }

    public int hashCode() {
        return (this.f126934a.hashCode() * 31) + this.f126935b.hashCode();
    }

    public String toString() {
        return "AudioDevice(type=" + this.f126934a + ", name=" + this.f126935b + ")";
    }

    public C32941a(String type, String name) {
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(name, "name");
        this.f126934a = type;
        this.f126935b = name;
    }
}
