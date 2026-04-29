package p949sq;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sq.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40086e<T> {

    /* renamed from: a */
    public final int f146092a;

    /* renamed from: b */
    public final String f146093b;

    /* renamed from: c */
    public final T f146094c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sq.e$a */
    public static class a {

        /* renamed from: a */
        public static final int f146095a = 0;

        /* renamed from: b */
        public static final int f146096b = 1;

        /* renamed from: c */
        public static final int f146097c = 2;

        /* renamed from: d */
        public static final int f146098d = 3;

        /* renamed from: e */
        public static final int f146099e = 4;

        /* renamed from: f */
        public static final int f146100f = 5;
    }

    /* renamed from: a */
    public static <T> C40086e<T> m162955a(T data) {
        return new C40086e<>(5, null, data);
    }

    /* renamed from: b */
    public static <T> C40086e<T> m162956b(T data) {
        return new C40086e<>(3, null, data);
    }

    /* renamed from: c */
    public static <T> C40086e<T> m162957c(String errorMessage) {
        return new C40086e<>(3, errorMessage, null);
    }

    /* renamed from: d */
    public static <T> C40086e<T> m162958d(T data) {
        return new C40086e<>(0, null, data);
    }

    /* renamed from: e */
    public static <T> C40086e<T> m162959e(T data) {
        return new C40086e<>(1, null, data);
    }

    /* renamed from: f */
    public static <T> C40086e<T> m162960f(T data) {
        return new C40086e<>(2, null, data);
    }

    /* renamed from: g */
    public static <T> C40086e<T> m162961g(T data) {
        return new C40086e<>(4, null, data);
    }

    /* renamed from: h */
    public T m162962h() {
        return this.f146094c;
    }

    /* renamed from: i */
    public String m162963i() {
        return this.f146093b;
    }

    /* renamed from: j */
    public int m162964j() {
        return this.f146092a;
    }

    /* renamed from: k */
    public boolean m162965k() {
        return this.f146092a == 5;
    }

    /* renamed from: l */
    public boolean m162966l() {
        return this.f146092a == 3;
    }

    /* renamed from: m */
    public boolean m162967m() {
        return this.f146092a == 0;
    }

    /* renamed from: n */
    public boolean m162968n() {
        return this.f146092a == 1;
    }

    /* renamed from: o */
    public boolean m162969o() {
        return this.f146092a == 2;
    }

    /* renamed from: p */
    public boolean m162970p() {
        return this.f146092a == 4;
    }

    public C40086e(int status, String message, T data) {
        this.f146092a = status;
        this.f146093b = message;
        this.f146094c = data;
    }
}
