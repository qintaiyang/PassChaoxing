package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BitReaderBuffer {
    private ByteBuffer buffer;
    int initialPos;
    int position;

    public boolean readBool() {
        return readBits(1) == 1;
    }

    public int byteSync() {
        int i11 = 8 - (this.position % 8);
        if (i11 == 8) {
            i11 = 0;
        }
        readBits(i11);
        return i11;
    }

    public int getPosition() {
        return this.position;
    }

    public int readBits(int i11) {
        int bits;
        int i12 = this.buffer.get(this.initialPos + (this.position / 8));
        if (i12 < 0) {
            i12 += 256;
        }
        int i13 = this.position;
        int i14 = 8 - (i13 % 8);
        if (i11 <= i14) {
            bits = ((i12 << (i13 % 8)) & 255) >> ((i13 % 8) + (i14 - i11));
            this.position = i13 + i11;
        } else {
            int i15 = i11 - i14;
            bits = (readBits(i14) << i15) + readBits(i15);
        }
        this.buffer.position(this.initialPos + ((int) Math.ceil(this.position / 8.0d)));
        return bits;
    }

    public int remainingBits() {
        return (this.buffer.limit() * 8) - this.position;
    }

    public BitReaderBuffer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        this.initialPos = byteBuffer.position();
    }
}
