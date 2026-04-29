package f20;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32952a {

    /* renamed from: c */
    public static final C32952a f126957c;

    /* renamed from: d */
    public static final C32952a f126958d;

    /* renamed from: e */
    public static final C32952a f126959e;

    /* renamed from: f */
    public static final C32952a f126960f;

    /* renamed from: g */
    public static final C32952a f126961g;

    /* renamed from: h */
    public static final C32952a f126962h;

    /* renamed from: i */
    public static final C32952a f126963i;

    /* renamed from: j */
    public static final C32952a f126964j;

    /* renamed from: k */
    public static final C32952a f126965k;

    /* renamed from: l */
    public static final C32952a f126966l;

    /* renamed from: m */
    public static final C32952a f126967m;

    /* renamed from: n */
    public static final C32952a f126968n;

    /* renamed from: o */
    public static final C32952a[] f126969o;

    /* renamed from: a */
    public final int f126970a;

    /* renamed from: b */
    public final boolean f126971b;

    static {
        C32952a c32952a = new C32952a(0, false);
        f126957c = c32952a;
        C32952a c32952a2 = new C32952a(1, true);
        f126958d = c32952a2;
        C32952a c32952a3 = new C32952a(2, false);
        f126959e = c32952a3;
        C32952a c32952a4 = new C32952a(3, true);
        f126960f = c32952a4;
        C32952a c32952a5 = new C32952a(4, false);
        f126961g = c32952a5;
        C32952a c32952a6 = new C32952a(5, true);
        f126962h = c32952a6;
        C32952a c32952a7 = new C32952a(6, false);
        f126963i = c32952a7;
        C32952a c32952a8 = new C32952a(7, true);
        f126964j = c32952a8;
        C32952a c32952a9 = new C32952a(8, false);
        f126965k = c32952a9;
        C32952a c32952a10 = new C32952a(9, true);
        f126966l = c32952a10;
        C32952a c32952a11 = new C32952a(10, false);
        f126967m = c32952a11;
        C32952a c32952a12 = new C32952a(10, true);
        f126968n = c32952a12;
        f126969o = new C32952a[]{c32952a, c32952a2, c32952a3, c32952a4, c32952a5, c32952a6, c32952a7, c32952a8, c32952a9, c32952a10, c32952a11, c32952a12};
    }

    /* renamed from: a */
    public boolean m133995a(C32952a c32952a) {
        int i11 = this.f126970a;
        int i12 = c32952a.f126970a;
        if (i11 >= i12) {
            return (!this.f126971b || f126966l == this) && i11 == i12;
        }
        return true;
    }

    /* renamed from: b */
    public C32952a m133996b() {
        return !this.f126971b ? f126969o[this.f126970a + 1] : this;
    }

    /* renamed from: c */
    public C32952a m133997c() {
        if (!this.f126971b) {
            return this;
        }
        C32952a c32952a = f126969o[this.f126970a - 1];
        return !c32952a.f126971b ? c32952a : f126957c;
    }

    public C32952a(int i11, boolean z11) {
        this.f126970a = i11;
        this.f126971b = z11;
    }
}
