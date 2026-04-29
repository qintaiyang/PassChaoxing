package p287n5;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n5.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6291b {

    /* renamed from: a */
    public static final String[] f19414a = {"在", "我来了"};

    /* renamed from: b */
    public static final String[] f19415b = {"好的，再见", "下次见"};

    /* renamed from: c */
    public static final String f19416c = "好的";

    /* renamed from: d */
    public static final String f19417d = "你要找的是这个吗";

    /* renamed from: b */
    public static String m20995b() {
        return f19416c;
    }

    /* renamed from: c */
    public static String m20996c() {
        return f19417d;
    }

    /* renamed from: a */
    public static String m20994a() {
        int iRandom = (int) (Math.random() * 10.0d);
        String[] strArr = f19415b;
        return strArr[iRandom % strArr.length];
    }

    /* renamed from: d */
    public static String m20997d() {
        int iRandom = (int) (Math.random() * 10.0d);
        String[] strArr = f19414a;
        return strArr[iRandom % strArr.length];
    }
}
