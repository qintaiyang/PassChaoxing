package p1135yv;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yv.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41778e {

    /* renamed from: d */
    public static final int f151555d = 9;

    /* renamed from: e */
    public static final String f151556e = "x";

    /* renamed from: a */
    public final int f151557a;

    /* renamed from: b */
    public final int f151558b;

    /* renamed from: c */
    public final int f151559c;

    public C41778e(int width, int height) {
        this.f151557a = width;
        this.f151558b = height;
        this.f151559c = 0;
    }

    /* renamed from: a */
    public int m169032a() {
        return this.f151558b;
    }

    /* renamed from: b */
    public int m169033b() {
        return this.f151559c;
    }

    /* renamed from: c */
    public int m169034c() {
        return this.f151557a;
    }

    /* renamed from: d */
    public C41778e m169035d(float scale) {
        return new C41778e((int) (this.f151557a * scale), (int) (this.f151558b * scale));
    }

    /* renamed from: e */
    public C41778e m169036e(int sampleSize) {
        return new C41778e(this.f151557a / sampleSize, this.f151558b / sampleSize);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(9);
        sb2.append(this.f151557a);
        sb2.append("x");
        sb2.append(this.f151558b);
        return sb2.toString();
    }

    public C41778e(int width, int height, int rotation) {
        this.f151559c = rotation;
        if (rotation % 180 == 0) {
            this.f151557a = width;
            this.f151558b = height;
        } else {
            this.f151557a = height;
            this.f151558b = width;
        }
    }
}
