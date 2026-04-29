package e80;

import com.chaoxing.ocr.p261ui.camera.C23470c;
import d80.AbstractC32448b;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.util.Calendar;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.CompressionMethod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e80.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32760j0 {

    /* renamed from: a */
    public static final long f126366a = 2162688;

    /* renamed from: b */
    public static final int f126367b = 15;

    /* renamed from: b */
    public static byte[] m133212b(char[] cArr) {
        byte[] bArr = new byte[cArr.length];
        for (int i11 = 0; i11 < cArr.length; i11++) {
            bArr[i11] = (byte) cArr[i11];
        }
        return bArr;
    }

    /* renamed from: e */
    public static long m133215e(long j11) {
        int i11 = (int) ((j11 >> 5) & 63);
        int i12 = (int) ((j11 >> 11) & 31);
        int i13 = (int) ((j11 >> 16) & 31);
        int i14 = (int) (((j11 >> 21) & 15) - 1);
        Calendar calendar = Calendar.getInstance();
        calendar.set((int) (((j11 >> 25) & 127) + 1980), i14, i13, i12, i11, (int) ((j11 << 1) & 62));
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    /* renamed from: a */
    public static byte[] m133211a(char[] cArr, boolean z11) {
        return z11 ? m133213c(cArr) : m133212b(cArr);
    }

    /* renamed from: c */
    public static byte[] m133213c(char[] cArr) {
        try {
            ByteBuffer byteBufferEncode = C32752f0.f126359w.encode(CharBuffer.wrap(cArr));
            byte[] bArr = new byte[byteBufferEncode.limit()];
            byteBufferEncode.get(bArr);
            return bArr;
        } catch (Exception unused) {
            return m133212b(cArr);
        }
    }

    /* renamed from: d */
    public static boolean m133214d(File file) throws ZipException {
        if (file == null) {
            throw new ZipException("output path is null");
        }
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
            throw new ZipException("output directory is not valid");
        }
        if (file.mkdirs()) {
            return true;
        }
        throw new ZipException("Cannot create output directories");
    }

    /* renamed from: h */
    public static long m133218h(long j11) {
        if (j11 < 0) {
            return f126366a;
        }
        long jM133217g = m133217g(j11);
        return jM133217g != f126366a ? jM133217g + ((j11 % C23470c.f86893b) << 32) : f126366a;
    }

    /* renamed from: j */
    public static boolean m133220j(String str) {
        return str != null && str.trim().length() > 0;
    }

    /* renamed from: k */
    public static boolean m133221k(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: m */
    public static int m133223m(InputStream inputStream, byte[] bArr, int i11, int i12) throws IOException {
        if (i11 < 0) {
            throw new IllegalArgumentException("Negative offset");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        int i13 = 0;
        if (i12 == 0) {
            return 0;
        }
        if (i11 + i12 > bArr.length) {
            throw new IllegalArgumentException("Length greater than buffer size");
        }
        while (true) {
            if (i13 == i12) {
                break;
            }
            int i14 = inputStream.read(bArr, i11 + i13, i12 - i13);
            if (i14 != -1) {
                i13 += i14;
            } else if (i13 == 0) {
                return -1;
            }
        }
        return i13;
    }

    /* renamed from: n */
    public static int m133224n(InputStream inputStream, byte[] bArr, int i11) throws IOException {
        if (i11 < 0) {
            throw new IOException("Invalid readLength");
        }
        int i12 = 0;
        if (i11 == 0) {
            return 0;
        }
        int length = bArr.length - i11;
        for (int i13 = 1; i11 < bArr.length && i12 != -1 && i13 < 15; i13++) {
            i12 = inputStream.read(bArr, i11, length);
            if (i12 > 0) {
                i11 += i12;
                length -= i12;
            }
        }
        return i11;
    }

    /* renamed from: f */
    public static long m133216f(long j11) {
        return m133215e(j11) + (j11 >> 32);
    }

    /* renamed from: g */
    public static long m133217g(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        if (calendar.get(1) < 1980) {
            return f126366a;
        }
        return (calendar.get(13) >> 1) | ((r5 - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5);
    }

    /* renamed from: i */
    public static CompressionMethod m133219i(AbstractC32448b abstractC32448b) throws ZipException {
        if (abstractC32448b.m132124e() != CompressionMethod.AES_INTERNAL_ONLY) {
            return abstractC32448b.m132124e();
        }
        if (abstractC32448b.m132122c() != null) {
            return abstractC32448b.m132122c().m132101e();
        }
        throw new ZipException("AesExtraDataRecord not present in local header for aes encrypted data");
    }

    /* renamed from: l */
    public static int m133222l(InputStream inputStream, byte[] bArr) throws IOException {
        int i11 = inputStream.read(bArr);
        if (i11 != -1) {
            if (i11 != bArr.length) {
                int iM133224n = m133224n(inputStream, bArr, i11);
                if (iM133224n == bArr.length) {
                    return iM133224n;
                }
                throw new IOException("Cannot read fully into byte buffer");
            }
            return i11;
        }
        throw new IOException("Unexpected EOF reached when trying to read stream");
    }
}
