package com.chaoxing.reader.epub;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23638g {

    /* renamed from: a */
    public final int f88023a;

    /* renamed from: b */
    public final String f88024b;

    /* renamed from: c */
    public float f88025c;

    /* renamed from: e */
    public static C23638g m95493e() {
        return new C23638g(-1, null);
    }

    /* renamed from: a */
    public int m95494a() {
        return this.f88023a;
    }

    /* renamed from: b */
    public String m95495b() {
        return this.f88024b;
    }

    /* renamed from: c */
    public float m95496c() {
        return this.f88025c;
    }

    /* renamed from: d */
    public boolean m95497d() {
        return this.f88023a == 3;
    }

    /* renamed from: f */
    public void m95498f(float percent) {
        this.f88025c = percent;
    }

    public String toString() {
        return "CalcEvent{event=" + this.f88023a + ", message='" + this.f88024b + "', percent=" + this.f88025c + '}';
    }

    public C23638g(int event, String message) {
        this.f88023a = event;
        this.f88024b = message;
    }
}
