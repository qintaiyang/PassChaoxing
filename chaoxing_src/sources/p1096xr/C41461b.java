package p1096xr;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xr.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final /* synthetic */ class C41461b {
    /* renamed from: a */
    public static /* synthetic */ String m167830a(String str, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("count is negative: " + i11);
        }
        int length = str.length();
        if (i11 == 0 || length == 0) {
            return "";
        }
        if (i11 == 1) {
            return str;
        }
        if (str.length() <= Integer.MAX_VALUE / i11) {
            StringBuilder sb2 = new StringBuilder(length * i11);
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append(str);
            }
            return sb2.toString();
        }
        throw new OutOfMemoryError("Repeating " + str.length() + " bytes String " + i11 + " times will produce a String exceeding maximum size.");
    }
}
