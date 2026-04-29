package org.apache.commons.codec.binary;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BaseNCodecInputStream extends FilterInputStream {
    private final BaseNCodec baseNCodec;
    private final boolean doEncode;
    private final byte[] singleByte;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i11 = read(this.singleByte, 0, 1);
        while (i11 == 0) {
            i11 = read(this.singleByte, 0, 1);
        }
        if (i11 <= 0) {
            return -1;
        }
        byte b11 = this.singleByte[0];
        return b11 < 0 ? b11 + 256 : b11;
    }

    public BaseNCodecInputStream(InputStream inputStream, BaseNCodec baseNCodec, boolean z11) {
        super(inputStream);
        this.singleByte = new byte[1];
        this.doEncode = z11;
        this.baseNCodec = baseNCodec;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        bArr.getClass();
        if (i11 >= 0 && i12 >= 0) {
            if (i11 > bArr.length || i11 + i12 > bArr.length) {
                throw new IndexOutOfBoundsException();
            }
            if (i12 == 0) {
                return 0;
            }
            int results = 0;
            while (results == 0) {
                if (!this.baseNCodec.hasData()) {
                    byte[] bArr2 = new byte[this.doEncode ? 4096 : 8192];
                    int i13 = ((FilterInputStream) this).in.read(bArr2);
                    if (this.doEncode) {
                        this.baseNCodec.encode(bArr2, 0, i13);
                    } else {
                        this.baseNCodec.decode(bArr2, 0, i13);
                    }
                }
                results = this.baseNCodec.readResults(bArr, i11, i12);
            }
            return results;
        }
        throw new IndexOutOfBoundsException();
    }
}
