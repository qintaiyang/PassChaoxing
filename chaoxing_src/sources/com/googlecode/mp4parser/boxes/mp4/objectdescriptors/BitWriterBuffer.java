package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BitWriterBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ByteBuffer buffer;
    int initialPos;
    int position = 0;

    public void writeBits(int i11, int i12) {
        int i13 = this.position;
        int i14 = 8 - (i13 % 8);
        if (i12 <= i14) {
            int i15 = this.buffer.get(this.initialPos + (i13 / 8));
            if (i15 < 0) {
                i15 += 256;
            }
            int i16 = i15 + (i11 << (i14 - i12));
            ByteBuffer byteBuffer = this.buffer;
            int i17 = this.initialPos + (this.position / 8);
            if (i16 > 127) {
                i16 -= 256;
            }
            byteBuffer.put(i17, (byte) i16);
            this.position += i12;
        } else {
            int i18 = i12 - i14;
            writeBits(i11 >> i18, i14);
            writeBits(i11 & ((1 << i18) - 1), i18);
        }
        ByteBuffer byteBuffer2 = this.buffer;
        int i19 = this.initialPos;
        int i21 = this.position;
        byteBuffer2.position(i19 + (i21 / 8) + (i21 % 8 <= 0 ? 0 : 1));
    }

    public BitWriterBuffer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        this.initialPos = byteBuffer.position();
    }
}
