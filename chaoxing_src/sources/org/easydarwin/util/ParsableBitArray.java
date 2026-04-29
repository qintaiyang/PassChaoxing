package org.easydarwin.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ParsableBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    public byte[] data;

    public ParsableBitArray() {
    }

    public boolean readBit() {
        return readBits(1) == 1;
    }

    public int readBits(int numBits) {
        int i11;
        int i12;
        if (numBits == 0) {
            return 0;
        }
        int i13 = numBits / 8;
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            int i16 = this.bitOffset;
            if (i16 != 0) {
                byte[] bArr = this.data;
                int i17 = this.byteOffset;
                i12 = ((bArr[i17 + 1] & 255) >>> (8 - i16)) | ((bArr[i17] & 255) << i16);
            } else {
                i12 = this.data[this.byteOffset];
            }
            numBits -= 8;
            i14 |= (255 & i12) << numBits;
            this.byteOffset++;
        }
        if (numBits > 0) {
            int i18 = this.bitOffset + numBits;
            byte b11 = (byte) (255 >> (8 - numBits));
            if (i18 > 8) {
                byte[] bArr2 = this.data;
                int i19 = this.byteOffset;
                i11 = (b11 & (((255 & bArr2[i19 + 1]) >> (16 - i18)) | ((bArr2[i19] & 255) << (i18 - 8)))) | i14;
                this.byteOffset = i19 + 1;
            } else {
                byte[] bArr3 = this.data;
                int i21 = this.byteOffset;
                i11 = (b11 & ((255 & bArr3[i21]) >> (8 - i18))) | i14;
                if (i18 == 8) {
                    this.byteOffset = i21 + 1;
                }
            }
            i14 = i11;
            this.bitOffset = i18 % 8;
        }
        assertValidOffset();
        return i14;
    }

    public void reset(byte[] data) {
        reset(data, data.length);
    }

    public ParsableBitArray(byte[] data) {
        this(data, data.length);
    }

    public int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public void reset(byte[] data, int limit) {
        this.data = data;
        this.byteOffset = 0;
        this.bitOffset = 0;
        this.byteLimit = limit;
    }

    public void setPosition(int position) {
        int i11 = position / 8;
        this.byteOffset = i11;
        this.bitOffset = position - (i11 * 8);
        assertValidOffset();
    }

    public void skipBits(int n11) {
        int i11 = this.byteOffset + (n11 / 8);
        this.byteOffset = i11;
        int i12 = this.bitOffset + (n11 % 8);
        this.bitOffset = i12;
        if (i12 > 7) {
            this.byteOffset = i11 + 1;
            this.bitOffset = i12 - 8;
        }
        assertValidOffset();
    }

    public ParsableBitArray(byte[] data, int limit) {
        this.data = data;
        this.byteLimit = limit;
    }

    private void assertValidOffset() {
    }
}
