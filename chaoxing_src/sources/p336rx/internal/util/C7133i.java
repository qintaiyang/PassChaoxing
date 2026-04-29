package p336rx.internal.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7133i {

    /* renamed from: a */
    public static final int f22334a = 0;

    /* renamed from: b */
    public static final int f22335b;

    /* renamed from: c */
    public static final boolean f22336c;

    /* renamed from: a */
    public static int m23763a() {
        return f22335b;
    }

    /* renamed from: b */
    public static boolean m23764b() {
        return f22336c;
    }

    /* renamed from: c */
    public static int m23765c() {
        try {
            return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    static {
        boolean z9;
        int iM23765c = m23765c();
        f22335b = iM23765c;
        if (iM23765c != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        f22336c = z9;
    }

    public C7133i() {
        throw new IllegalStateException("No instances!");
    }
}
