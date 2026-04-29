package com.googlecode.mp4parser.h264.read;

import com.googlecode.mp4parser.h264.CharCache;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BitstreamReader {
    protected static int bitsRead;
    private int curByte;
    protected CharCache debugBits = new CharCache(50);

    /* renamed from: is */
    private InputStream f101981is;
    int nBit;
    private int nextByte;

    private void advance() throws IOException {
        this.curByte = this.nextByte;
        this.nextByte = this.f101981is.read();
        this.nBit = 0;
    }

    public long getBitPosition() {
        return (bitsRead * 8) + (this.nBit % 8);
    }

    public int getCurBit() {
        return this.nBit;
    }

    public boolean isByteAligned() {
        return this.nBit % 8 == 0;
    }

    public boolean moreRBSPData() throws IOException {
        if (this.nBit == 8) {
            advance();
        }
        int i11 = 1 << (7 - this.nBit);
        int i12 = this.curByte;
        return (i12 == -1 || (this.nextByte == -1 && ((((i11 << 1) - 1) & i12) == i11))) ? false : true;
    }

    public int peakNextBits(int i11) throws IOException {
        if (i11 > 8) {
            throw new IllegalArgumentException("N should be less then 8");
        }
        if (this.nBit == 8) {
            advance();
            if (this.curByte == -1) {
                return -1;
            }
        }
        int i12 = this.nBit;
        int[] iArr = new int[16 - i12];
        int i13 = 0;
        while (i12 < 8) {
            iArr[i13] = (this.curByte >> (7 - i12)) & 1;
            i12++;
            i13++;
        }
        int i14 = 0;
        while (i14 < 8) {
            iArr[i13] = (this.nextByte >> (7 - i14)) & 1;
            i14++;
            i13++;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < i11; i16++) {
            i15 = (i15 << 1) | iArr[i16];
        }
        return i15;
    }

    public int read1Bit() throws IOException {
        if (this.nBit == 8) {
            advance();
            if (this.curByte == -1) {
                return -1;
            }
        }
        int i11 = this.curByte;
        int i12 = this.nBit;
        int i13 = (i11 >> (7 - i12)) & 1;
        this.nBit = i12 + 1;
        this.debugBits.append(i13 == 0 ? '0' : '1');
        bitsRead++;
        return i13;
    }

    public int readByte() throws IOException {
        if (this.nBit > 0) {
            advance();
        }
        int i11 = this.curByte;
        advance();
        return i11;
    }

    public long readNBit(int i11) throws IOException {
        if (i11 > 64) {
            throw new IllegalArgumentException("Can not readByte more then 64 bit");
        }
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            j11 = (j11 << 1) | read1Bit();
        }
        return j11;
    }

    public long readRemainingByte() throws IOException {
        return readNBit(8 - this.nBit);
    }

    public BitstreamReader(InputStream inputStream) throws IOException {
        this.f101981is = inputStream;
        this.curByte = inputStream.read();
        this.nextByte = inputStream.read();
    }

    public boolean readBool() throws IOException {
        if (read1Bit() == 1) {
            return true;
        }
        return false;
    }

    public void close() throws IOException {
    }
}
