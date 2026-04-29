package android.media;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class AmrInputStream extends InputStream {
    private static final int SAMPLES_PER_FRAME = 160;
    private static final String TAG = "AmrInputStream";
    private int mGae;
    private InputStream mInputStream;
    private byte[] mBuf = new byte[320];
    private int mBufIn = 0;
    private int mBufOut = 0;
    private byte[] mOneByte = new byte[1];

    private static native void GsmAmrEncoderCleanup(int i11);

    private static native void GsmAmrEncoderDelete(int i11);

    private static native int GsmAmrEncoderEncode(int i11, byte[] bArr, int i12, byte[] bArr2, int i13) throws IOException;

    private static native void GsmAmrEncoderInitialize(int i11);

    private static native int GsmAmrEncoderNew();

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            InputStream inputStream = this.mInputStream;
            if (inputStream != null) {
                inputStream.close();
            }
            this.mInputStream = null;
            try {
                int i11 = this.mGae;
                if (i11 != 0) {
                    GsmAmrEncoderCleanup(i11);
                }
                try {
                    int i12 = this.mGae;
                    if (i12 != 0) {
                        GsmAmrEncoderDelete(i12);
                    }
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    int i13 = this.mGae;
                    if (i13 != 0) {
                        GsmAmrEncoderDelete(i13);
                    }
                    throw th2;
                } finally {
                }
            }
        } catch (Throwable th3) {
            this.mInputStream = null;
            try {
                int i14 = this.mGae;
                if (i14 != 0) {
                    GsmAmrEncoderCleanup(i14);
                }
                try {
                    int i15 = this.mGae;
                    if (i15 != 0) {
                        GsmAmrEncoderDelete(i15);
                    }
                    throw th3;
                } finally {
                }
            } catch (Throwable th4) {
                try {
                    int i16 = this.mGae;
                    if (i16 != 0) {
                        GsmAmrEncoderDelete(i16);
                    }
                    throw th4;
                } finally {
                }
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.mOneByte, 0, 1) == 1) {
            return this.mOneByte[0] & 255;
        }
        return -1;
    }

    static {
        System.loadLibrary("media_jni");
    }

    public void finalize() throws Throwable {
        if (this.mGae == 0) {
            return;
        }
        close();
        throw new IllegalStateException("someone forgot to close AmrInputStream");
    }

    public AmrInputStream(InputStream inputStream) {
        this.mInputStream = inputStream;
        int iGsmAmrEncoderNew = GsmAmrEncoderNew();
        this.mGae = iGsmAmrEncoderNew;
        GsmAmrEncoderInitialize(iGsmAmrEncoderNew);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (this.mGae != 0) {
            if (this.mBufOut >= this.mBufIn) {
                this.mBufOut = 0;
                this.mBufIn = 0;
                int i13 = 0;
                while (i13 < 320) {
                    int i14 = this.mInputStream.read(this.mBuf, i13, 320 - i13);
                    if (i14 == -1) {
                        return -1;
                    }
                    i13 += i14;
                }
                int i15 = this.mGae;
                byte[] bArr2 = this.mBuf;
                this.mBufIn = GsmAmrEncoderEncode(i15, bArr2, 0, bArr2, 0);
            }
            int i16 = this.mBufIn;
            int i17 = this.mBufOut;
            if (i12 > i16 - i17) {
                i12 = i16 - i17;
            }
            System.arraycopy(this.mBuf, i17, bArr, i11, i12);
            this.mBufOut += i12;
            return i12;
        }
        throw new IllegalStateException("not open");
    }
}
