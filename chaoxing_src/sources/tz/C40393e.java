package tz;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40393e implements InterfaceC40404p {
    @Override // tz.InterfaceC40404p
    public Object evaluate(float f11, Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        int i11 = iIntValue >> 24;
        int i12 = (iIntValue >> 16) & 255;
        int i13 = (iIntValue >> 8) & 255;
        int i14 = iIntValue & 255;
        int iIntValue2 = ((Integer) obj2).intValue();
        return Integer.valueOf(((i11 + ((int) (((iIntValue2 >> 24) - i11) * f11))) << 24) | ((i12 + ((int) ((((iIntValue2 >> 16) & 255) - i12) * f11))) << 16) | ((i13 + ((int) ((((iIntValue2 >> 8) & 255) - i13) * f11))) << 8) | (i14 + ((int) (f11 * ((iIntValue2 & 255) - i14)))));
    }
}
