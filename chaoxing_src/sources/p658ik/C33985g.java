package p658ik;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ik.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33985g {

    /* renamed from: e */
    public static final int f129480e = 0;

    /* renamed from: f */
    public static final int f129481f = 1;

    /* renamed from: g */
    public static final int f129482g = 2;

    /* renamed from: a */
    public int f129483a;

    /* renamed from: b */
    public String f129484b;

    /* renamed from: c */
    public boolean f129485c;

    /* renamed from: d */
    public int f129486d;

    /* renamed from: a */
    public int m137270a() {
        return this.f129486d;
    }

    /* renamed from: b */
    public int m137271b() {
        return this.f129483a;
    }

    /* renamed from: c */
    public String m137272c() {
        return this.f129484b;
    }

    /* renamed from: d */
    public boolean m137273d() {
        return this.f129485c;
    }

    /* renamed from: e */
    public void m137274e(int count) {
        this.f129486d = count;
    }

    /* renamed from: f */
    public void m137275f(boolean first) {
        this.f129485c = first;
    }

    /* renamed from: g */
    public void m137276g(int status) {
        this.f129483a = status;
    }

    /* renamed from: h */
    public void m137277h(String type) {
        this.f129484b = type;
    }

    public String toString() {
        return "NoticeSyncEvent{status=" + this.f129483a + ", type='" + this.f129484b + "', first=" + this.f129485c + ", count=" + this.f129486d + '}';
    }

    public C33985g(int status, String type, boolean first, int count) {
        this.f129483a = status;
        this.f129484b = type;
        this.f129485c = first;
        this.f129486d = count;
    }
}
