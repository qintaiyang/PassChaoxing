package p002a1;

import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a1.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0042q {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a1.q$a */
    public static class a implements InterfaceC0041p {

        /* renamed from: a */
        public final String[] f106a;

        /* renamed from: b */
        public final String[] f107b;

        @Override // p002a1.InterfaceC0041p
        /* renamed from: d */
        public boolean mo128d(String str) {
            String[] strArr = this.f107b;
            if (strArr != null) {
                return Arrays.binarySearch(strArr, str) < 0;
            }
            String[] strArr2 = this.f106a;
            return strArr2 != null && Arrays.binarySearch(strArr2, str) >= 0;
        }

        public a(String[] strArr, String[] strArr2) {
            if (strArr != null) {
                String[] strArr3 = new String[strArr.length];
                this.f106a = strArr3;
                System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
                Arrays.sort(strArr3);
            } else {
                this.f106a = null;
            }
            if (strArr2 != null) {
                String[] strArr4 = new String[strArr2.length];
                this.f107b = strArr4;
                System.arraycopy(strArr2, 0, strArr4, 0, strArr2.length);
                Arrays.sort(strArr4);
                return;
            }
            this.f107b = null;
        }
    }

    /* renamed from: a */
    public static InterfaceC0041p m129a(String... strArr) {
        return new a(null, strArr);
    }

    /* renamed from: b */
    public static InterfaceC0041p m130b(String... strArr) {
        return new a(strArr, null);
    }
}
