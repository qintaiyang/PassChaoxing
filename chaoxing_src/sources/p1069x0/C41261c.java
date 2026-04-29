package p1069x0;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson2.util.C4281z;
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
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41261c {

    /* renamed from: a */
    public static final Charset f149935a = StandardCharsets.UTF_8;

    /* renamed from: b */
    public static final char[] f149936b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: c */
    public static final boolean[] f149937c = new boolean[256];

    /* renamed from: d */
    public static final boolean[] f149938d = new boolean[256];

    /* renamed from: e */
    public static final byte[] f149939e = new byte[161];

    /* renamed from: f */
    public static final byte[] f149940f = new byte[161];

    /* renamed from: g */
    public static final boolean[] f149941g = new boolean[161];

    /* renamed from: h */
    public static final boolean[] f149942h = new boolean[161];

    /* renamed from: i */
    public static final char[] f149943i = new char[93];

    /* renamed from: j */
    public static final char[] f149944j = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

    /* renamed from: k */
    public static final int[] f149945k = new int[256];

    /* renamed from: b */
    public static void m166973b(CharsetDecoder charsetDecoder, ByteBuffer byteBuffer, CharBuffer charBuffer) throws CharacterCodingException {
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
        } catch (CharacterCodingException e11) {
            throw new JSONException("utf8 decode error, " + e11.getMessage(), e11);
        }
    }

    static {
        char c11 = 0;
        while (true) {
            boolean[] zArr = f149937c;
            if (c11 >= zArr.length) {
                break;
            }
            if (c11 >= 'A' && c11 <= 'Z') {
                zArr[c11] = true;
            } else if (c11 >= 'a' && c11 <= 'z') {
                zArr[c11] = true;
            } else if (c11 == '_' || c11 == '$') {
                zArr[c11] = true;
            }
            c11 = (char) (c11 + 1);
        }
        char c12 = 0;
        while (true) {
            boolean[] zArr2 = f149938d;
            if (c12 >= zArr2.length) {
                break;
            }
            if (c12 >= 'A' && c12 <= 'Z') {
                zArr2[c12] = true;
            } else if (c12 >= 'a' && c12 <= 'z') {
                zArr2[c12] = true;
            } else if (c12 == '_') {
                zArr2[c12] = true;
            } else if (c12 >= '0' && c12 <= '9') {
                zArr2[c12] = true;
            }
            c12 = (char) (c12 + 1);
        }
        byte[] bArr = f149939e;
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
        byte[] bArr2 = f149940f;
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
        for (int i11 = 14; i11 <= 31; i11++) {
            f149939e[i11] = 4;
            f149940f[i11] = 4;
        }
        for (int i12 = 127; i12 < 160; i12++) {
            f149939e[i12] = 4;
            f149940f[i12] = 4;
        }
        for (int i13 = 0; i13 < 161; i13++) {
            f149941g[i13] = f149939e[i13] != 0;
            f149942h[i13] = f149940f[i13] != 0;
        }
        char[] cArr = f149943i;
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
        cArr[34] = C36700v0.f136558b;
        cArr[39] = '\'';
        cArr[47] = '/';
        cArr[92] = '\\';
        Arrays.fill(f149945k, -1);
        int length = f149944j.length;
        for (int i14 = 0; i14 < length; i14++) {
            f149945k[f149944j[i14]] = i14;
        }
        f149945k[61] = 0;
    }

    /* renamed from: a */
    public static void m166972a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static byte[] m166974c(String str) {
        int i11;
        int length = str.length();
        if (length == 0) {
            return new byte[0];
        }
        int i12 = length - 1;
        int i13 = 0;
        while (i13 < i12 && f149945k[str.charAt(i13) & 255] < 0) {
            i13++;
        }
        while (i12 > 0 && f149945k[str.charAt(i12) & 255] < 0) {
            i12--;
        }
        int i14 = str.charAt(i12) == '=' ? str.charAt(i12 + (-1)) == '=' ? 2 : 1 : 0;
        int i15 = (i12 - i13) + 1;
        if (length > 76) {
            i11 = (str.charAt(76) == '\r' ? i15 / 78 : 0) << 1;
        } else {
            i11 = 0;
        }
        int i16 = (((i15 - i11) * 6) >> 3) - i14;
        byte[] bArr = new byte[i16];
        int i17 = (i16 / 3) * 3;
        int i18 = 0;
        int i19 = 0;
        while (i18 < i17) {
            int[] iArr = f149945k;
            int i21 = i13 + 4;
            int i22 = iArr[str.charAt(i13 + 3)] | (iArr[str.charAt(i13 + 1)] << 12) | (iArr[str.charAt(i13)] << 18) | (iArr[str.charAt(i13 + 2)] << 6);
            bArr[i18] = (byte) (i22 >> 16);
            int i23 = i18 + 2;
            bArr[i18 + 1] = (byte) (i22 >> 8);
            i18 += 3;
            bArr[i23] = (byte) i22;
            if (i11 <= 0 || (i19 = i19 + 1) != 19) {
                i13 = i21;
            } else {
                i13 += 6;
                i19 = 0;
            }
        }
        if (i18 < i16) {
            int i24 = 0;
            int i25 = 0;
            while (i13 <= i12 - i14) {
                i24 |= f149945k[str.charAt(i13)] << (18 - (i25 * 6));
                i25++;
                i13++;
            }
            int i26 = 16;
            while (i18 < i16) {
                bArr[i18] = (byte) (i24 >> i26);
                i26 -= 8;
                i18++;
            }
        }
        return bArr;
    }

    /* renamed from: d */
    public static int m166975d(byte[] bArr, int i11, int i12, char[] cArr) {
        return C4281z.m11257c(bArr, i11, i12, cArr);
    }

    /* renamed from: e */
    public static void m166976e(byte b11, int i11, char[] cArr) {
        C4281z.m11261g(b11, i11, cArr);
    }

    /* renamed from: f */
    public static void m166977f(int i11, int i12, char[] cArr) {
        C4281z.m11261g(i11, i12, cArr);
    }

    /* renamed from: g */
    public static void m166978g(long j11, int i11, char[] cArr) {
        C4281z.m11263i(j11, i11, cArr);
    }

    /* renamed from: h */
    public static int m166979h(int i11) {
        return C4281z.m11266l(i11);
    }

    /* renamed from: i */
    public static int m166980i(long j11) {
        return C4281z.m11267m(j11);
    }
}
