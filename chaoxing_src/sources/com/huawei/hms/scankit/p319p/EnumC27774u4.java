package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.u4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum EnumC27774u4 {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);


    /* renamed from: a */
    private final int[] f104775a;

    /* renamed from: b */
    private final int f104776b;

    /* renamed from: a */
    public static EnumC27774u4 m112144a(int i11) {
        if (i11 == 0) {
            return TERMINATOR;
        }
        if (i11 == 1) {
            return NUMERIC;
        }
        if (i11 == 2) {
            return ALPHANUMERIC;
        }
        if (i11 == 3) {
            return STRUCTURED_APPEND;
        }
        if (i11 == 4) {
            return BYTE;
        }
        if (i11 == 5) {
            return FNC1_FIRST_POSITION;
        }
        if (i11 == 7) {
            return ECI;
        }
        if (i11 == 8) {
            return KANJI;
        }
        if (i11 == 9) {
            return FNC1_SECOND_POSITION;
        }
        if (i11 == 13) {
            return HANZI;
        }
        throw new IllegalArgumentException();
    }

    EnumC27774u4(int[] iArr, int i11) {
        this.f104775a = iArr;
        this.f104776b = i11;
    }

    /* renamed from: a */
    public int m112146a(C27592b8 c27592b8) {
        int iM111126f = c27592b8.m111126f();
        return this.f104775a[iM111126f <= 9 ? (char) 0 : iM111126f <= 26 ? (char) 1 : (char) 2];
    }

    /* renamed from: a */
    public int m112145a() {
        return this.f104776b;
    }
}
