package com.huawei.hms.scankit.p319p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
abstract class EnumC27635g1 {

    /* renamed from: a */
    public static final EnumC27635g1 f104193a;

    /* renamed from: b */
    public static final EnumC27635g1 f104194b;

    /* renamed from: c */
    public static final EnumC27635g1 f104195c;

    /* renamed from: d */
    public static final EnumC27635g1 f104196d;

    /* renamed from: e */
    public static final EnumC27635g1 f104197e;

    /* renamed from: f */
    public static final EnumC27635g1 f104198f;

    /* renamed from: g */
    public static final EnumC27635g1 f104199g;

    /* renamed from: h */
    public static final EnumC27635g1 f104200h;

    /* renamed from: i */
    private static final /* synthetic */ EnumC27635g1[] f104201i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.g1$a */
    public enum a extends EnumC27635g1 {
        public a(String str, int i11) {
            super(str, i11, null);
        }

        @Override // com.huawei.hms.scankit.p319p.EnumC27635g1
        /* renamed from: a */
        public boolean mo111348a(int i11, int i12) {
            return ((i11 + i12) & 1) == 0;
        }
    }

    private EnumC27635g1(String str, int i11) {
    }

    /* renamed from: a */
    public final void m111347a(C27751s c27751s, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i11; i13++) {
                if (mo111348a(i12, i13)) {
                    c27751s.m111976a(i13, i12);
                }
            }
        }
    }

    /* renamed from: a */
    public abstract boolean mo111348a(int i11, int i12);

    static {
        a aVar = new a("DATA_MASK_000", 0);
        f104193a = aVar;
        EnumC27635g1 enumC27635g1 = new EnumC27635g1("DATA_MASK_001", 1) { // from class: com.huawei.hms.scankit.p.g1.b
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27635g1
            /* renamed from: a */
            public boolean mo111348a(int i11, int i12) {
                return (i11 & 1) == 0;
            }
        };
        f104194b = enumC27635g1;
        EnumC27635g1 enumC27635g12 = new EnumC27635g1("DATA_MASK_010", 2) { // from class: com.huawei.hms.scankit.p.g1.c
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27635g1
            /* renamed from: a */
            public boolean mo111348a(int i11, int i12) {
                return i12 % 3 == 0;
            }
        };
        f104195c = enumC27635g12;
        EnumC27635g1 enumC27635g13 = new EnumC27635g1("DATA_MASK_011", 3) { // from class: com.huawei.hms.scankit.p.g1.d
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27635g1
            /* renamed from: a */
            public boolean mo111348a(int i11, int i12) {
                return (i11 + i12) % 3 == 0;
            }
        };
        f104196d = enumC27635g13;
        EnumC27635g1 enumC27635g14 = new EnumC27635g1("DATA_MASK_100", 4) { // from class: com.huawei.hms.scankit.p.g1.e
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27635g1
            /* renamed from: a */
            public boolean mo111348a(int i11, int i12) {
                return (((i11 / 2) + (i12 / 3)) & 1) == 0;
            }
        };
        f104197e = enumC27635g14;
        EnumC27635g1 enumC27635g15 = new EnumC27635g1("DATA_MASK_101", 5) { // from class: com.huawei.hms.scankit.p.g1.f
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27635g1
            /* renamed from: a */
            public boolean mo111348a(int i11, int i12) {
                return (i11 * i12) % 6 == 0;
            }
        };
        f104198f = enumC27635g15;
        EnumC27635g1 enumC27635g16 = new EnumC27635g1("DATA_MASK_110", 6) { // from class: com.huawei.hms.scankit.p.g1.g
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27635g1
            /* renamed from: a */
            public boolean mo111348a(int i11, int i12) {
                return (i11 * i12) % 6 < 3;
            }
        };
        f104199g = enumC27635g16;
        EnumC27635g1 enumC27635g17 = new EnumC27635g1("DATA_MASK_111", 7) { // from class: com.huawei.hms.scankit.p.g1.h
            {
                a aVar2 = null;
            }

            @Override // com.huawei.hms.scankit.p319p.EnumC27635g1
            /* renamed from: a */
            public boolean mo111348a(int i11, int i12) {
                return (((i11 + i12) + ((i11 * i12) % 3)) & 1) == 0;
            }
        };
        f104200h = enumC27635g17;
        f104201i = new EnumC27635g1[]{aVar, enumC27635g1, enumC27635g12, enumC27635g13, enumC27635g14, enumC27635g15, enumC27635g16, enumC27635g17};
    }

    public /* synthetic */ EnumC27635g1(String str, int i11, a aVar) {
        this(str, i11);
    }

    public static EnumC27635g1 valueOf(String str) {
        return (EnumC27635g1) Enum.valueOf(EnumC27635g1.class, str);
    }

    public static EnumC27635g1[] values() {
        return (EnumC27635g1[]) f104201i.clone();
    }
}
