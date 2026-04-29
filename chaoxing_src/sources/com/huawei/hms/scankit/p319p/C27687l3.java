package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.l3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27687l3 {

    /* renamed from: c */
    private static final int[][] f104412c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: a */
    private final EnumC27587b3 f104413a;

    /* renamed from: b */
    private final byte f104414b;

    /* renamed from: a */
    public static C27687l3 m111620a(int i11, int i12) {
        C27687l3 c27687l3M111621b = m111621b(i11, i12);
        return c27687l3M111621b != null ? c27687l3M111621b : m111621b(i11 ^ 21522, i12 ^ 21522);
    }

    /* renamed from: b */
    private static C27687l3 m111621b(int i11, int i12) {
        int iM111622c;
        int i13 = Integer.MAX_VALUE;
        int i14 = 0;
        for (int[] iArr : f104412c) {
            int i15 = iArr[0];
            if (i15 == i11 || i15 == i12) {
                return new C27687l3(iArr[1]);
            }
            int iM111622c2 = m111622c(i11, i15);
            if (iM111622c2 < i13) {
                i14 = iArr[1];
                i13 = iM111622c2;
            }
            if (i11 != i12 && (iM111622c = m111622c(i12, i15)) < i13) {
                i14 = iArr[1];
                i13 = iM111622c;
            }
        }
        if (i13 <= 3) {
            return new C27687l3(i14);
        }
        return null;
    }

    /* renamed from: c */
    public static int m111622c(int i11, int i12) {
        return Integer.bitCount(i11 ^ i12);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C27687l3)) {
            return false;
        }
        C27687l3 c27687l3 = (C27687l3) obj;
        return this.f104413a == c27687l3.f104413a && this.f104414b == c27687l3.f104414b;
    }

    public int hashCode() {
        return (this.f104413a.ordinal() << 3) | this.f104414b;
    }

    private C27687l3(int i11) {
        this.f104413a = EnumC27587b3.m111082a((i11 >> 3) & 3);
        this.f104414b = (byte) (i11 & 7);
    }

    /* renamed from: a */
    public byte m111623a() {
        return this.f104414b;
    }

    /* renamed from: b */
    public EnumC27587b3 m111624b() {
        return this.f104413a;
    }
}
