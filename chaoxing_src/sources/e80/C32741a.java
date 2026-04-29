package e80;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32741a {
    /* renamed from: a */
    public static boolean m133140a(byte b11, int i11) {
        return ((1 << i11) & ((long) b11)) != 0;
    }

    /* renamed from: b */
    public static byte m133141b(byte b11, int i11) {
        return (byte) (b11 | (1 << i11));
    }

    /* renamed from: c */
    public static byte m133142c(byte b11, int i11) {
        return (byte) (b11 & (~(1 << i11)));
    }
}
