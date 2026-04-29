package com.google.zxing.qrcode.decoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum Mode {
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

    private final int bits;
    private final int[] characterCountBitsForVersions;

    public static Mode forBits(int i11) {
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

    public int getBits() {
        return this.bits;
    }

    Mode(int[] iArr, int i11) {
        this.characterCountBitsForVersions = iArr;
        this.bits = i11;
    }

    public int getCharacterCountBits(C27061g c27061g) {
        char c11;
        int iM108900j = c27061g.m108900j();
        if (iM108900j <= 9) {
            c11 = 0;
        } else if (iM108900j <= 26) {
            c11 = 1;
        } else {
            c11 = 2;
        }
        return this.characterCountBitsForVersions[c11];
    }
}
