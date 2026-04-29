package am;

import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: am.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0163c {

    /* renamed from: f */
    public static final int f659f = 1;

    /* renamed from: g */
    public static final int f660g = 2;

    /* renamed from: h */
    public static final int f661h = 3;

    /* renamed from: a */
    public String f662a;

    /* renamed from: b */
    public long f663b;

    /* renamed from: c */
    public int f664c;

    /* renamed from: d */
    public int f665d;

    /* renamed from: e */
    public String f666e;

    /* renamed from: a */
    public int m915a() {
        return this.f664c;
    }

    /* renamed from: b */
    public String m916b() {
        return this.f662a;
    }

    /* renamed from: c */
    public String m917c() {
        return this.f666e;
    }

    /* renamed from: d */
    public long m918d() {
        return this.f663b;
    }

    /* renamed from: e */
    public int m919e() {
        return this.f665d;
    }

    public boolean equals(Object o11) {
        if (o11 instanceof C0163c) {
            C0163c c0163c = (C0163c) o11;
            if (this.f662a != null && c0163c.m916b() != null && this.f662a.equals(c0163c.m916b()) && C26117w.m106852d(this.f666e, c0163c.m917c())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m920f(int count) {
        this.f664c = count;
    }

    /* renamed from: g */
    public void m921g(String keyword) {
        this.f662a = keyword;
    }

    /* renamed from: h */
    public void m922h(String puid) {
        this.f666e = puid;
    }

    /* renamed from: i */
    public void m923i(long searchTime) {
        this.f663b = searchTime;
    }

    /* renamed from: j */
    public void m924j(int type) {
        this.f665d = type;
    }
}
