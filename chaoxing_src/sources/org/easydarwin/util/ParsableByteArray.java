package org.easydarwin.util;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ParsableByteArray {
    public byte[] data;
    private int limit;
    private int position;

    public ParsableByteArray() {
    }

    public void readBytes(ParsableBitArray bitArray, int length) {
        readBytes(bitArray.data, 0, length);
        bitArray.setPosition(0);
    }

    public String readString(int length) {
        return readString(length, Charset.defaultCharset());
    }

    public void reset(int limit) {
        reset(capacity() < limit ? new byte[limit] : this.data, limit);
    }

    public ParsableByteArray(int limit) {
        this.data = new byte[limit];
        this.limit = limit;
    }

    public int bytesLeft() {
        return this.limit - this.position;
    }

    public int capacity() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public int getPosition() {
        return this.position;
    }

    public int limit() {
        return this.limit;
    }

    public int peekUnsignedByte() {
        return this.data[this.position] & 255;
    }

    public int readInt() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = (bArr[i11] & 255) << 24;
        int i14 = i11 + 2;
        this.position = i14;
        int i15 = ((bArr[i12] & 255) << 16) | i13;
        int i16 = i11 + 3;
        this.position = i16;
        int i17 = i15 | ((bArr[i14] & 255) << 8);
        this.position = i11 + 4;
        return (bArr[i16] & 255) | i17;
    }

    public int readLittleEndianInt() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = bArr[i11] & 255;
        int i14 = i11 + 2;
        this.position = i14;
        int i15 = ((bArr[i12] & 255) << 8) | i13;
        int i16 = i11 + 3;
        this.position = i16;
        int i17 = i15 | ((bArr[i14] & 255) << 16);
        this.position = i11 + 4;
        return ((bArr[i16] & 255) << 24) | i17;
    }

    public int readLittleEndianInt24() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = bArr[i11] & 255;
        int i14 = i11 + 2;
        this.position = i14;
        int i15 = ((bArr[i12] & 255) << 8) | i13;
        this.position = i11 + 3;
        return ((bArr[i14] & 255) << 16) | i15;
    }

    public long readLittleEndianLong() {
        byte[] bArr = this.data;
        int i11 = this.position;
        this.position = i11 + 1;
        this.position = i11 + 2;
        this.position = i11 + 3;
        long j11 = (bArr[i11] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.position = i11 + 4;
        long j12 = j11 | ((bArr[r8] & 255) << 24);
        this.position = i11 + 5;
        long j13 = j12 | ((bArr[r7] & 255) << 32);
        this.position = i11 + 6;
        long j14 = j13 | ((bArr[r8] & 255) << 40);
        this.position = i11 + 7;
        long j15 = j14 | ((bArr[r7] & 255) << 48);
        this.position = i11 + 8;
        return ((bArr[r8] & 255) << 56) | j15;
    }

    public short readLittleEndianShort() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = bArr[i11] & 255;
        this.position = i11 + 2;
        return (short) (((bArr[i12] & 255) << 8) | i13);
    }

    public long readLittleEndianUnsignedInt() {
        byte[] bArr = this.data;
        int i11 = this.position;
        this.position = i11 + 1;
        this.position = i11 + 2;
        long j11 = (bArr[i11] & 255) | ((bArr[r2] & 255) << 8);
        this.position = i11 + 3;
        long j12 = j11 | ((bArr[r7] & 255) << 16);
        this.position = i11 + 4;
        return ((bArr[r2] & 255) << 24) | j12;
    }

    public int readLittleEndianUnsignedInt24() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = bArr[i11] & 255;
        int i14 = i11 + 2;
        this.position = i14;
        int i15 = ((bArr[i12] & 255) << 8) | i13;
        this.position = i11 + 3;
        return ((bArr[i14] & 255) << 16) | i15;
    }

    public int readLittleEndianUnsignedShort() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = bArr[i11] & 255;
        this.position = i11 + 2;
        return ((bArr[i12] & 255) << 8) | i13;
    }

    public long readLong() {
        byte[] bArr = this.data;
        int i11 = this.position;
        this.position = i11 + 1;
        this.position = i11 + 2;
        long j11 = ((bArr[i11] & 255) << 56) | ((bArr[r2] & 255) << 48);
        this.position = i11 + 3;
        long j12 = j11 | ((bArr[r7] & 255) << 40);
        this.position = i11 + 4;
        long j13 = j12 | ((bArr[r2] & 255) << 32);
        this.position = i11 + 5;
        long j14 = j13 | ((bArr[r7] & 255) << 24);
        this.position = i11 + 6;
        long j15 = j14 | ((bArr[r2] & 255) << 16);
        this.position = i11 + 7;
        long j16 = j15 | ((bArr[r7] & 255) << 8);
        this.position = i11 + 8;
        return (bArr[r2] & 255) | j16;
    }

    public short readShort() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = (bArr[i11] & 255) << 8;
        this.position = i11 + 2;
        return (short) ((bArr[i12] & 255) | i13);
    }

    public String readString(int length, Charset charset) {
        String str = new String(this.data, this.position, length, charset);
        this.position += length;
        return str;
    }

    public int readUnsignedByte() {
        byte[] bArr = this.data;
        int i11 = this.position;
        this.position = i11 + 1;
        return bArr[i11] & 255;
    }

    public int readUnsignedFixedPoint1616() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = (bArr[i11] & 255) << 8;
        this.position = i11 + 2;
        int i14 = (bArr[i12] & 255) | i13;
        this.position = i11 + 4;
        return i14;
    }

    public long readUnsignedInt() {
        byte[] bArr = this.data;
        int i11 = this.position;
        this.position = i11 + 1;
        this.position = i11 + 2;
        long j11 = ((bArr[i11] & 255) << 24) | ((bArr[r2] & 255) << 16);
        this.position = i11 + 3;
        long j12 = j11 | ((bArr[r7] & 255) << 8);
        this.position = i11 + 4;
        return (bArr[r2] & 255) | j12;
    }

    public int readUnsignedInt24() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = (bArr[i11] & 255) << 16;
        int i14 = i11 + 2;
        this.position = i14;
        int i15 = ((bArr[i12] & 255) << 8) | i13;
        this.position = i11 + 3;
        return (bArr[i14] & 255) | i15;
    }

    public int readUnsignedShort() {
        byte[] bArr = this.data;
        int i11 = this.position;
        int i12 = i11 + 1;
        this.position = i12;
        int i13 = (bArr[i11] & 255) << 8;
        this.position = i11 + 2;
        return (bArr[i12] & 255) | i13;
    }

    public long readUtf8EncodedLong() {
        int i11;
        int i12;
        long j11 = this.data[this.position];
        int i13 = 7;
        while (true) {
            if (i13 < 0) {
                break;
            }
            if (((1 << i13) & j11) != 0) {
                i13--;
            } else if (i13 < 6) {
                j11 &= r6 - 1;
                i12 = 7 - i13;
            } else if (i13 == 7) {
                i12 = 1;
            }
        }
        i12 = 0;
        if (i12 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j11);
        }
        for (i11 = 1; i11 < i12; i11++) {
            if ((this.data[this.position + i11] & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j11);
            }
            j11 = (j11 << 6) | (r3 & 63);
        }
        this.position += i12;
        return j11;
    }

    public void reset(byte[] data, int limit) {
        this.data = data;
        this.limit = limit;
        this.position = 0;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void skipBytes(int bytes) {
        setPosition(this.position + bytes);
    }

    public void readBytes(byte[] buffer, int offset, int length) {
        System.arraycopy(this.data, this.position, buffer, offset, length);
        this.position += length;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String readLine() {
        byte b11;
        if (bytesLeft() == 0) {
            return null;
        }
        int i11 = this.position;
        while (i11 < this.limit && (b11 = this.data[i11]) != 10 && b11 != 13) {
            i11++;
        }
        int i12 = this.position;
        if (i11 - i12 >= 3) {
            byte[] bArr = this.data;
            if (bArr[i12] == -17 && bArr[i12 + 1] == -69 && bArr[i12 + 2] == -65) {
                this.position = i12 + 3;
            }
        }
        byte[] bArr2 = this.data;
        int i13 = this.position;
        String str = new String(bArr2, i13, i11 - i13);
        this.position = i11;
        int i14 = this.limit;
        if (i11 != i14) {
            byte[] bArr3 = this.data;
            if (bArr3[i11] == 13) {
                int i15 = i11 + 1;
                this.position = i15;
                if (i15 != i14) {
                    int i16 = this.position;
                    if (bArr3[i16] == 10) {
                        this.position = i16 + 1;
                    }
                }
            }
        }
        return str;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int littleEndianInt = readLittleEndianInt();
        if (littleEndianInt >= 0) {
            return littleEndianInt;
        }
        throw new IllegalStateException("Top bit not zero: " + littleEndianInt);
    }

    public int readSynchSafeInt() {
        return (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7) | readUnsignedByte();
    }

    public int readUnsignedIntToInt() {
        int i11 = readInt();
        if (i11 >= 0) {
            return i11;
        }
        throw new IllegalStateException("Top bit not zero: " + i11);
    }

    public long readUnsignedLongToLong() {
        long j11 = readLong();
        if (j11 >= 0) {
            return j11;
        }
        throw new IllegalStateException("Top bit not zero: " + j11);
    }

    public ParsableByteArray(byte[] data) {
        this.data = data;
        this.limit = data.length;
    }

    public void readBytes(ByteBuffer buffer, int length) {
        buffer.put(this.data, this.position, length);
        this.position += length;
    }

    public void reset() {
        this.position = 0;
        this.limit = 0;
    }

    public ParsableByteArray(byte[] data, int limit) {
        this.data = data;
        this.limit = limit;
    }
}
