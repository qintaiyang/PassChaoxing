package com.googlecode.mp4parser.h264.read;

import com.googlecode.mp4parser.h264.BTree;
import com.googlecode.mp4parser.h264.Debug;
import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CAVLCReader extends BitstreamReader {
    private int readUE() throws IOException {
        int i11 = 0;
        while (read1Bit() == 0) {
            i11++;
        }
        if (i11 <= 0) {
            return 0;
        }
        return (int) (((1 << i11) - 1) + readNBit(i11));
    }

    public int readTE(int i11) throws IOException {
        return i11 > 1 ? readUE() : (~read1Bit()) & 1;
    }

    public int readZeroBitCount(String str) throws IOException {
        int i11 = 0;
        while (read1Bit() == 0) {
            i11++;
        }
        trace(str, String.valueOf(i11));
        return i11;
    }

    private void trace(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        String strValueOf = String.valueOf(BitstreamReader.bitsRead - this.debugBits.length());
        int length = 8 - strValueOf.length();
        sb2.append("@" + strValueOf);
        for (int i11 = 0; i11 < length; i11++) {
            sb2.append(C34207e.f129636e);
        }
        sb2.append(str);
        int length2 = (100 - sb2.length()) - this.debugBits.length();
        for (int i12 = 0; i12 < length2; i12++) {
            sb2.append(C34207e.f129636e);
        }
        sb2.append(this.debugBits);
        sb2.append(" (" + str2 + ")");
        this.debugBits.clear();
        Debug.println(sb2.toString());
    }

    public byte[] read(int i11) throws IOException {
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) readByte();
        }
        return bArr;
    }

    public boolean readAE() {
        throw new UnsupportedOperationException("Stan");
    }

    public int readAEI() {
        throw new UnsupportedOperationException("Stan");
    }

    public CAVLCReader(InputStream inputStream) throws IOException {
        super(inputStream);
    }

    public boolean readBool(String str) throws IOException {
        boolean z11;
        String str2;
        if (read1Bit() == 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        trace(str, str2);
        return z11;
    }

    public Object readCE(BTree bTree, String str) throws IOException {
        Object value;
        do {
            bTree = bTree.down(read1Bit());
            if (bTree != null) {
                value = bTree.getValue();
            } else {
                throw new RuntimeException("Illegal code");
            }
        } while (value == null);
        trace(str, value.toString());
        return value;
    }

    public int readME(String str) throws IOException {
        return readUE(str);
    }

    public long readNBit(int i11, String str) throws IOException {
        long nBit = readNBit(i11);
        trace(str, String.valueOf(nBit));
        return nBit;
    }

    public int readSE(String str) throws IOException {
        int ue2 = readUE();
        int i11 = ((ue2 >> 1) + (ue2 & 1)) * ((r1 << 1) - 1);
        trace(str, String.valueOf(i11));
        return i11;
    }

    public void readTrailingBits() throws IOException {
        read1Bit();
        readRemainingByte();
    }

    public int readU(int i11, String str) throws IOException {
        return (int) readNBit(i11, str);
    }

    public int readUE(String str) throws IOException {
        int ue2 = readUE();
        trace(str, String.valueOf(ue2));
        return ue2;
    }
}
