package p388x0;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson2.util.C3755z;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7723c {

    /* renamed from: a */
    public static final Charset f23726a = StandardCharsets.UTF_8;

    /* renamed from: b */
    public static final char[] f23727b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: c */
    public static final boolean[] f23728c = new boolean[256];

    /* renamed from: d */
    public static final boolean[] f23729d = new boolean[256];

    /* renamed from: e */
    public static final byte[] f23730e = new byte[161];

    /* renamed from: f */
    public static final byte[] f23731f = new byte[161];

    /* renamed from: g */
    public static final boolean[] f23732g = new boolean[161];

    /* renamed from: h */
    public static final boolean[] f23733h = new boolean[161];

    /* renamed from: i */
    public static final char[] f23734i = new char[93];

    /* renamed from: j */
    public static final char[] f23735j = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

    /* renamed from: k */
    public static final int[] f23736k = new int[256];

    /* renamed from: b */
    public static void m25277b(CharsetDecoder charsetDecoder, ByteBuffer byteBuffer, CharBuffer charBuffer) throws CharacterCodingException {
        try {
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, true);
            if (!coderResultDecode.isUnderflow()) {
                coderResultDecode.throwException();
            }
            CoderResult coderResultFlush = charsetDecoder.flush(charBuffer);
            if (coderResultFlush.isUnderflow()) {
                return;
            }
            coderResultFlush.throwException();
        } catch (CharacterCodingException e10) {
            throw new JSONException("utf8 decode error, " + e10.getMessage(), e10);
        }
    }

    static {
        char c10 = 0;
        while (true) {
            boolean[] zArr = f23728c;
            if (c10 >= zArr.length) {
                break;
            }
            if (c10 >= 'A' && c10 <= 'Z') {
                zArr[c10] = true;
            } else if (c10 >= 'a' && c10 <= 'z') {
                zArr[c10] = true;
            } else if (c10 == '_' || c10 == '$') {
                zArr[c10] = true;
            }
            c10 = (char) (c10 + 1);
        }
        char c11 = 0;
        while (true) {
            boolean[] zArr2 = f23729d;
            if (c11 >= zArr2.length) {
                break;
            }
            if (c11 >= 'A' && c11 <= 'Z') {
                zArr2[c11] = true;
            } else if (c11 >= 'a' && c11 <= 'z') {
                zArr2[c11] = true;
            } else if (c11 == '_') {
                zArr2[c11] = true;
            } else if (c11 >= '0' && c11 <= '9') {
                zArr2[c11] = true;
            }
            c11 = (char) (c11 + 1);
        }
        byte[] bArr = f23730e;
        bArr[0] = 4;
        bArr[1] = 4;
        bArr[2] = 4;
        bArr[3] = 4;
        bArr[4] = 4;
        bArr[5] = 4;
        bArr[6] = 4;
        bArr[7] = 4;
        bArr[8] = 1;
        bArr[9] = 1;
        bArr[10] = 1;
        bArr[11] = 4;
        bArr[12] = 1;
        bArr[13] = 1;
        bArr[34] = 1;
        bArr[92] = 1;
        byte[] bArr2 = f23731f;
        bArr2[0] = 4;
        bArr2[1] = 4;
        bArr2[2] = 4;
        bArr2[3] = 4;
        bArr2[4] = 4;
        bArr2[5] = 4;
        bArr2[6] = 4;
        bArr2[7] = 4;
        bArr2[8] = 1;
        bArr2[9] = 1;
        bArr2[10] = 1;
        bArr2[11] = 4;
        bArr2[12] = 1;
        bArr2[13] = 1;
        bArr2[92] = 1;
        bArr2[39] = 1;
        for (int i9 = 14; i9 <= 31; i9++) {
            f23730e[i9] = 4;
            f23731f[i9] = 4;
        }
        for (int i10 = 127; i10 < 160; i10++) {
            f23730e[i10] = 4;
            f23731f[i10] = 4;
        }
        for (int i11 = 0; i11 < 161; i11++) {
            f23732g[i11] = f23730e[i11] != 0;
            f23733h[i11] = f23731f[i11] != 0;
        }
        char[] cArr = f23734i;
        cArr[0] = '0';
        cArr[1] = '1';
        cArr[2] = '2';
        cArr[3] = '3';
        cArr[4] = '4';
        cArr[5] = '5';
        cArr[6] = '6';
        cArr[7] = '7';
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[11] = 'v';
        cArr[12] = 'f';
        cArr[13] = 'r';
        cArr[34] = '\"';
        cArr[39] = '\'';
        cArr[47] = '/';
        cArr[92] = '\\';
        Arrays.fill(f23736k, -1);
        int length = f23735j.length;
        for (int i12 = 0; i12 < length; i12++) {
            f23736k[f23735j[i12]] = i12;
        }
        f23736k[61] = 0;
    }

    /* renamed from: a */
    public static void m25276a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static byte[] m25278c(String str) {
        int i9;
        int length = str.length();
        if (length == 0) {
            return new byte[0];
        }
        int i10 = length - 1;
        int i11 = 0;
        while (i11 < i10 && f23736k[str.charAt(i11) & 255] < 0) {
            i11++;
        }
        while (i10 > 0 && f23736k[str.charAt(i10) & 255] < 0) {
            i10--;
        }
        int i12 = str.charAt(i10) == '=' ? str.charAt(i10 + (-1)) == '=' ? 2 : 1 : 0;
        int i13 = (i10 - i11) + 1;
        if (length > 76) {
            i9 = (str.charAt(76) == '\r' ? i13 / 78 : 0) << 1;
        } else {
            i9 = 0;
        }
        int i14 = (((i13 - i9) * 6) >> 3) - i12;
        byte[] bArr = new byte[i14];
        int i15 = (i14 / 3) * 3;
        int i16 = 0;
        int i17 = 0;
        while (i16 < i15) {
            int[] iArr = f23736k;
            int i18 = i11 + 4;
            int i19 = iArr[str.charAt(i11 + 3)] | (iArr[str.charAt(i11 + 1)] << 12) | (iArr[str.charAt(i11)] << 18) | (iArr[str.charAt(i11 + 2)] << 6);
            bArr[i16] = (byte) (i19 >> 16);
            int i20 = i16 + 2;
            bArr[i16 + 1] = (byte) (i19 >> 8);
            i16 += 3;
            bArr[i20] = (byte) i19;
            if (i9 <= 0 || (i17 = i17 + 1) != 19) {
                i11 = i18;
            } else {
                i11 += 6;
                i17 = 0;
            }
        }
        if (i16 < i14) {
            int i21 = 0;
            int i22 = 0;
            while (i11 <= i10 - i12) {
                i21 |= f23736k[str.charAt(i11)] << (18 - (i22 * 6));
                i22++;
                i11++;
            }
            int i23 = 16;
            while (i16 < i14) {
                bArr[i16] = (byte) (i21 >> i23);
                i23 -= 8;
                i16++;
            }
        }
        return bArr;
    }

    /* renamed from: d */
    public static int m25279d(byte[] bArr, int i9, int i10, char[] cArr) {
        return C3755z.m7975c(bArr, i9, i10, cArr);
    }

    /* renamed from: e */
    public static void m25280e(byte b2, int i9, char[] cArr) {
        C3755z.m7979g(b2, i9, cArr);
    }

    /* renamed from: f */
    public static void m25281f(int i9, int i10, char[] cArr) {
        C3755z.m7979g(i9, i10, cArr);
    }

    /* renamed from: g */
    public static void m25282g(long j9, int i9, char[] cArr) {
        C3755z.m7981i(j9, i9, cArr);
    }

    /* renamed from: h */
    public static int m25283h(int i9) {
        return C3755z.m7984l(i9);
    }

    /* renamed from: i */
    public static int m25284i(long j9) {
        return C3755z.m7985m(j9);
    }
}
