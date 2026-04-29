package ly;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ly.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C37569a {
    /* renamed from: a */
    public static int[] m154482a(int i11, int i12, int i13, int i14) {
        int[] iArr = new int[2];
        if (i11 <= i13 && i12 <= i14) {
            iArr[0] = i11;
            iArr[1] = i12;
            return iArr;
        }
        if (i12 >= i14 && i11 <= i13) {
            iArr[0] = (int) ((i11 / i12) * i14);
            iArr[1] = i14;
            return iArr;
        }
        if (i11 >= i13 && i12 <= i14) {
            iArr[0] = i13;
            iArr[1] = (int) (i13 / (i11 / i12));
            return iArr;
        }
        if (i11 >= i13 && i12 >= i14) {
            if (i12 > i14) {
                iArr[0] = (int) ((i11 / i12) * i14);
                iArr[1] = i14;
                return iArr;
            }
            iArr[0] = i13;
            iArr[1] = (int) (i13 / (i11 / i12));
        }
        return iArr;
    }
}
