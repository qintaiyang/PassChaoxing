package com.googlecode.mp4parser.h264.write;

import com.googlecode.mp4parser.h264.Debug;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CAVLCWriter extends BitstreamWriter {
    public void writeTrailingBits() throws IOException {
        write1Bit(1);
        writeRemainingZero();
        flush();
    }

    public void writeU(int i11, int i12, String str) throws IOException {
        Debug.print(String.valueOf(str) + "\t");
        writeNBit((long) i11, i12);
        Debug.println("\t" + i11);
    }

    public void writeUE(int i11) throws IOException {
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i13 >= 15) {
                break;
            }
            int i15 = (1 << i13) + i14;
            if (i11 < i15) {
                i12 = i13;
                break;
            } else {
                i13++;
                i14 = i15;
            }
        }
        writeNBit(0L, i12);
        write1Bit(1);
        writeNBit(i11 - i14, i12);
    }

    public void writeBool(boolean z11, String str) throws IOException {
        Debug.print(String.valueOf(str) + "\t");
        write1Bit(z11 ? 1 : 0);
        Debug.println("\t" + z11);
    }

    public void writeNBit(long j11, int i11, String str) throws IOException {
        Debug.print(String.valueOf(str) + "\t");
        for (int i12 = 0; i12 < i11; i12++) {
            write1Bit(((int) (j11 >> ((i11 - i12) - 1))) & 1);
        }
        Debug.println("\t" + j11);
    }

    public void writeSE(int i11, String str) throws IOException {
        Debug.print(String.valueOf(str) + "\t");
        writeUE(((i11 << 1) * (i11 < 0 ? -1 : 1)) + (i11 <= 0 ? 0 : 1));
        Debug.println("\t" + i11);
    }

    public void writeSliceTrailingBits() {
        throw new IllegalStateException("todo");
    }

    public CAVLCWriter(OutputStream outputStream) {
        super(outputStream);
    }

    public void writeU(int i11, int i12) throws IOException {
        writeNBit(i11, i12);
    }

    public void writeUE(int i11, String str) throws IOException {
        Debug.print(String.valueOf(str) + "\t");
        writeUE(i11);
        Debug.println("\t" + i11);
    }
}
