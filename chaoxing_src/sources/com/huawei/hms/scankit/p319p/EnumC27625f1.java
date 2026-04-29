package com.huawei.hms.scankit.p319p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.f1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
abstract class EnumC27625f1 {

    /* renamed from: a */
    public static final EnumC27625f1 f104141a;

    /* renamed from: b */
    public static final EnumC27625f1 f104142b;

    /* renamed from: c */
    public static final EnumC27625f1 f104143c;

    /* renamed from: d */
    public static final EnumC27625f1 f104144d;

    /* renamed from: e */
    public static final EnumC27625f1 f104145e;

    /* renamed from: f */
    public static final EnumC27625f1 f104146f;

    /* renamed from: g */
    public static final EnumC27625f1 f104147g;

    /* renamed from: h */
    public static final EnumC27625f1 f104148h;

    /* renamed from: i */
    private static final /* synthetic */ EnumC27625f1[] f104149i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.f1$a */
    public enum a extends EnumC27625f1 {
        public a(String str, int i11) {
            super(str, i11, null);
        }

        @Override // com.huawei.hms.scankit.p319p.EnumC27625f1
        /* renamed from: a */
        public boolean mo111324a(int i11, int i12) {
            return ((i11 + i12) & 1) == 0;
        }
    }

    private EnumC27625f1(String str, int i11) {
    }

    /* renamed from: a */
    public final void m111323a(C27751s c27751s, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i11; i13++) {
                if (mo111324a(i12, i13)) {
                    c27751s.m111976a(i13, i12);
                }
            }
        }
    }

    /* renamed from: a */
    public abstract boolean mo111324a(int i11, int i12);

    static {
        a aVar = new a("DATA_MASK_000", 0);
        f104141a = aVar;
        EnumC27625f1 enumC27625f1 = new EnumC27625f1("DATA_MASK_001", 1) { // from class: com.huawei.hms.scankit.p.f1.b
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27625f1
            /* renamed from: a */
            public boolean mo111324a(int i11, int i12) {
                return (i11 & 1) == 0;
            }
        };
        f104142b = enumC27625f1;
        EnumC27625f1 enumC27625f12 = new EnumC27625f1("DATA_MASK_010", 2) { // from class: com.huawei.hms.scankit.p.f1.c
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27625f1
            /* renamed from: a */
            public boolean mo111324a(int i11, int i12) {
                return i12 % 3 == 0;
            }
        };
        f104143c = enumC27625f12;
        EnumC27625f1 enumC27625f13 = new EnumC27625f1("DATA_MASK_011", 3) { // from class: com.huawei.hms.scankit.p.f1.d
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27625f1
            /* renamed from: a */
            public boolean mo111324a(int i11, int i12) {
                return (i11 + i12) % 3 == 0;
            }
        };
        f104144d = enumC27625f13;
        EnumC27625f1 enumC27625f14 = new EnumC27625f1("DATA_MASK_100", 4) { // from class: com.huawei.hms.scankit.p.f1.e
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27625f1
            /* renamed from: a */
            public boolean mo111324a(int i11, int i12) {
                return (((i11 / 2) + (i12 / 3)) & 1) == 0;
            }
        };
        f104145e = enumC27625f14;
        EnumC27625f1 enumC27625f15 = new EnumC27625f1("DATA_MASK_101", 5) { // from class: com.huawei.hms.scankit.p.f1.f
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27625f1
            /* renamed from: a */
            public boolean mo111324a(int i11, int i12) {
                return (i11 * i12) % 6 == 0;
            }
        };
        f104146f = enumC27625f15;
        EnumC27625f1 enumC27625f16 = new EnumC27625f1("DATA_MASK_110", 6) { // from class: com.huawei.hms.scankit.p.f1.g
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27625f1
            /* renamed from: a */
            public boolean mo111324a(int i11, int i12) {
                return (i11 * i12) % 6 < 3;
            }
        };
        f104147g = enumC27625f16;
        EnumC27625f1 enumC27625f17 = new EnumC27625f1("DATA_MASK_111", 7) { // from class: com.huawei.hms.scankit.p.f1.h
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27625f1
            /* renamed from: a */
            public boolean mo111324a(int i11, int i12) {
                return (((i11 + i12) + ((i11 * i12) % 3)) & 1) == 0;
            }
        };
        f104148h = enumC27625f17;
        f104149i = new EnumC27625f1[]{aVar, enumC27625f1, enumC27625f12, enumC27625f13, enumC27625f14, enumC27625f15, enumC27625f16, enumC27625f17};
    }

    public /* synthetic */ EnumC27625f1(String str, int i11, a aVar) {
        this(str, i11);
    }

    public static EnumC27625f1 valueOf(String str) {
        return (EnumC27625f1) Enum.valueOf(EnumC27625f1.class, str);
    }

    public static EnumC27625f1[] values() {
        return (EnumC27625f1[]) f104149i.clone();
    }
}
