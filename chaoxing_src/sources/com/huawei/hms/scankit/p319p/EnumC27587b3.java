package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.b3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum EnumC27587b3 {
    L(1),
    M(0),
    Q(3),
    H(2);


    /* renamed from: f */
    private static final EnumC27587b3[] f103911f;

    /* renamed from: a */
    private final int f103913a;

    /* renamed from: a */
    public int m111083a() {
        return this.f103913a;
    }

    static {
        EnumC27587b3 enumC27587b3 = L;
        EnumC27587b3 enumC27587b32 = M;
        EnumC27587b3 enumC27587b33 = Q;
        f103911f = new EnumC27587b3[]{enumC27587b32, enumC27587b3, H, enumC27587b33};
    }

    /* renamed from: a */
    public static EnumC27587b3 m111082a(int i11) {
        if (i11 >= 0) {
            EnumC27587b3[] enumC27587b3Arr = f103911f;
            if (i11 < enumC27587b3Arr.length) {
                return enumC27587b3Arr[i11];
            }
        }
        throw new IllegalArgumentException();
    }

    EnumC27587b3(int i11) {
        this.f103913a = i11;
    }
}
