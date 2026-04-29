package a10;

import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a10.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C0054c {

    /* renamed from: a */
    public final String f124a;

    /* renamed from: b */
    public final int f125b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0054c)) {
            return false;
        }
        C0054c c0054c = (C0054c) obj;
        return C35645f0.m144267g(this.f124a, c0054c.f124a) && this.f125b == c0054c.f125b;
    }

    public C0054c(String name, int i11) {
        C35645f0.m144276p(name, "name");
        this.f124a = name;
        this.f125b = i11;
    }

    /* renamed from: d */
    public static /* synthetic */ C0054c m151d(C0054c c0054c, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = c0054c.f124a;
        }
        if ((i12 & 2) != 0) {
            i11 = c0054c.f125b;
        }
        return c0054c.m154c(str, i11);
    }

    /* renamed from: a */
    public final String m152a() {
        return this.f124a;
    }

    /* renamed from: b */
    public final int m153b() {
        return this.f125b;
    }

    /* renamed from: c */
    public final C0054c m154c(String name, int i11) {
        C35645f0.m144276p(name, "name");
        return new C0054c(name, i11);
    }

    /* renamed from: e */
    public final String m155e() {
        return this.f124a;
    }

    /* renamed from: f */
    public final int m156f() {
        return this.f125b;
    }

    public int hashCode() {
        return (this.f124a.hashCode() * 31) + this.f125b;
    }

    public String toString() {
        return "VolumeEntity(name=" + this.f124a + ", volume=" + this.f125b + ")";
    }
}
