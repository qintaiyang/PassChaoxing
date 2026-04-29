package com.googlecode.mp4parser.h264.write;

import com.googlecode.mp4parser.h264.Debug;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BitstreamWriter {
    private int curBit;
    private int[] curByte = new int[8];

    /* renamed from: os */
    private final OutputStream f101982os;

    public void writeNBit(long j11, int i11) throws IOException {
        for (int i12 = 0; i12 < i11; i12++) {
            write1Bit(((int) (j11 >> ((i11 - i12) - 1))) & 1);
        }
    }

    private void writeCurByte() throws IOException {
        int[] iArr = this.curByte;
        this.f101982os.write(iArr[7] | (iArr[0] << 7) | (iArr[1] << 6) | (iArr[2] << 5) | (iArr[3] << 4) | (iArr[4] << 3) | (iArr[5] << 2) | (iArr[6] << 1));
    }

    public void flush() throws IOException {
        for (int i11 = this.curBit; i11 < 8; i11++) {
            this.curByte[i11] = 0;
        }
        this.curBit = 0;
        writeCurByte();
    }

    public void writeByte(int i11) throws IOException {
        this.f101982os.write(i11);
    }

    public void writeRemainingZero() throws IOException {
        writeNBit(0L, 8 - this.curBit);
    }

    public BitstreamWriter(OutputStream outputStream) {
        this.f101982os = outputStream;
    }

    public void write1Bit(int i11) throws IOException {
        Debug.print(i11);
        if (this.curBit == 8) {
            this.curBit = 0;
            writeCurByte();
        }
        int[] iArr = this.curByte;
        int i12 = this.curBit;
        this.curBit = i12 + 1;
        iArr[i12] = i11;
    }
}
