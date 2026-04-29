package p933rx.internal.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39916i {

    /* renamed from: a */
    public static final int f145558a = 0;

    /* renamed from: b */
    public static final int f145559b;

    /* renamed from: c */
    public static final boolean f145560c;

    /* renamed from: a */
    public static int m162209a() {
        return f145559b;
    }

    /* renamed from: b */
    public static boolean m162210b() {
        return f145560c;
    }

    /* renamed from: c */
    public static int m162211c() {
        try {
            return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    static {
        boolean z11;
        int iM162211c = m162211c();
        f145559b = iM162211c;
        if (iM162211c != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        f145560c = z11;
    }

    public C39916i() {
        throw new IllegalStateException("No instances!");
    }
}
