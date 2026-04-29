package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.c3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum EnumC27597c3 {
    L(1),
    M(0),
    Q(3),
    H(2);


    /* renamed from: f */
    private static final EnumC27597c3[] f103972f;

    /* renamed from: a */
    private final int f103974a;

    static {
        EnumC27597c3 enumC27597c3 = L;
        EnumC27597c3 enumC27597c32 = M;
        EnumC27597c3 enumC27597c33 = Q;
        f103972f = new EnumC27597c3[]{enumC27597c32, enumC27597c3, H, enumC27597c33};
    }

    /* renamed from: a */
    public static EnumC27597c3 m111174a(int i11) {
        if (i11 >= 0) {
            EnumC27597c3[] enumC27597c3Arr = f103972f;
            if (i11 < enumC27597c3Arr.length) {
                return enumC27597c3Arr[i11];
            }
        }
        throw new IllegalArgumentException();
    }

    EnumC27597c3(int i11) {
        this.f103974a = i11;
    }
}
