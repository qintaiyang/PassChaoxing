package kotlin.p721io;

import com.baidu.speech.asr.SpeechConstant;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nConsole.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Console.kt\nkotlin/io/LineReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
/* renamed from: kotlin.io.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35509p {

    /* renamed from: a */
    @NotNull
    public static final C35509p f133573a = new C35509p();

    /* renamed from: b */
    public static final int f133574b = 32;

    /* renamed from: c */
    public static CharsetDecoder f133575c;

    /* renamed from: d */
    public static boolean f133576d;

    /* renamed from: e */
    @NotNull
    public static final byte[] f133577e;

    /* renamed from: f */
    @NotNull
    public static final char[] f133578f;

    /* renamed from: g */
    @NotNull
    public static final ByteBuffer f133579g;

    /* renamed from: h */
    @NotNull
    public static final CharBuffer f133580h;

    /* renamed from: i */
    @NotNull
    public static final StringBuilder f133581i;

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        if (r10 <= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        r0 = kotlin.p721io.C35509p.f133578f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        if (r0[r10 - 1] != '\n') goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        r1 = r10 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        if (r1 <= 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008f, code lost:
    
        if (r0[r10 - 2] != '\r') goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        r10 = r10 - 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0094, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0095, code lost:
    
        r0 = kotlin.p721io.C35509p.f133581i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009b, code lost:
    
        if (r0.length() != 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a5, code lost:
    
        return new java.lang.String(kotlin.p721io.C35509p.f133578f, 0, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a6, code lost:
    
        r0.append(kotlin.p721io.C35509p.f133578f, 0, r10);
        r10 = r0.toString();
        kotlin.jvm.internal.C35645f0.m144275o(r10, "toString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b9, code lost:
    
        if (r0.length() <= 32) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bb, code lost:
    
        m143896f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00be, code lost:
    
        r0.setLength(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c2, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:3:0x0001, B:6:0x0014, B:9:0x001f, B:13:0x002f, B:15:0x003a, B:21:0x0048, B:35:0x007d, B:37:0x0085, B:39:0x0089, B:41:0x0091, B:43:0x0095, B:45:0x009d, B:48:0x00a6, B:50:0x00bb, B:51:0x00be, B:22:0x004d, B:25:0x0058, B:29:0x005f, B:31:0x006f, B:33:0x0077, B:54:0x00c3, B:11:0x0029), top: B:57:0x0001 }] */
    @Nullable
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized String m143894d(@NotNull InputStream inputStream, @NotNull Charset charset) {
        int iM143893c;
        try {
            C35645f0.m144276p(inputStream, "inputStream");
            C35645f0.m144276p(charset, "charset");
            CharsetDecoder charsetDecoder = f133575c;
            if (charsetDecoder == null) {
                m143897g(charset);
            } else {
                if (charsetDecoder == null) {
                    C35645f0.m144260S(SpeechConstant.DECODER);
                    charsetDecoder = null;
                }
                if (!C35645f0.m144267g(charsetDecoder.charset(), charset)) {
                }
            }
            int iM143891a = 0;
            int iM143892b = 0;
            while (true) {
                int i11 = inputStream.read();
                if (i11 != -1) {
                    int i12 = iM143891a + 1;
                    f133577e[iM143891a] = (byte) i11;
                    if (i11 == 10 || i12 == 32 || !f133576d) {
                        ByteBuffer byteBuffer = f133579g;
                        byteBuffer.limit(i12);
                        f133580h.position(iM143892b);
                        iM143892b = m143892b(false);
                        if (iM143892b > 0 && f133578f[iM143892b - 1] == '\n') {
                            byteBuffer.position(0);
                            iM143893c = iM143892b;
                            break;
                        }
                        iM143891a = m143891a();
                    } else {
                        iM143891a = i12;
                    }
                } else {
                    if (f133581i.length() == 0 && iM143891a == 0 && iM143892b == 0) {
                        return null;
                    }
                    iM143893c = m143893c(iM143891a, iM143892b);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    static {
        byte[] bArr = new byte[32];
        f133577e = bArr;
        char[] cArr = new char[32];
        f133578f = cArr;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        C35645f0.m144275o(byteBufferWrap, "wrap(...)");
        f133579g = byteBufferWrap;
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr);
        C35645f0.m144275o(charBufferWrap, "wrap(...)");
        f133580h = charBufferWrap;
        f133581i = new StringBuilder();
    }

    /* renamed from: a */
    public final int m143891a() {
        ByteBuffer byteBuffer = f133579g;
        byteBuffer.compact();
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        return iPosition;
    }

    /* renamed from: b */
    public final int m143892b(boolean z11) throws CharacterCodingException {
        while (true) {
            CharsetDecoder charsetDecoder = f133575c;
            if (charsetDecoder == null) {
                C35645f0.m144260S(SpeechConstant.DECODER);
                charsetDecoder = null;
            }
            ByteBuffer byteBuffer = f133579g;
            CharBuffer charBuffer = f133580h;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z11);
            C35645f0.m144275o(coderResultDecode, "decode(...)");
            if (coderResultDecode.isError()) {
                m143895e();
                coderResultDecode.throwException();
            }
            int iPosition = charBuffer.position();
            if (!coderResultDecode.isOverflow()) {
                return iPosition;
            }
            StringBuilder sb2 = f133581i;
            char[] cArr = f133578f;
            int i11 = iPosition - 1;
            sb2.append(cArr, 0, i11);
            charBuffer.position(0);
            charBuffer.limit(32);
            charBuffer.put(cArr[i11]);
        }
    }

    /* renamed from: c */
    public final int m143893c(int i11, int i12) throws CharacterCodingException {
        ByteBuffer byteBuffer = f133579g;
        byteBuffer.limit(i11);
        f133580h.position(i12);
        int iM143892b = m143892b(true);
        CharsetDecoder charsetDecoder = f133575c;
        if (charsetDecoder == null) {
            C35645f0.m144260S(SpeechConstant.DECODER);
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        byteBuffer.position(0);
        return iM143892b;
    }

    /* renamed from: e */
    public final void m143895e() {
        CharsetDecoder charsetDecoder = f133575c;
        if (charsetDecoder == null) {
            C35645f0.m144260S(SpeechConstant.DECODER);
            charsetDecoder = null;
        }
        charsetDecoder.reset();
        f133579g.position(0);
        f133581i.setLength(0);
    }

    /* renamed from: f */
    public final void m143896f() {
        StringBuilder sb2 = f133581i;
        sb2.setLength(32);
        sb2.trimToSize();
    }

    /* renamed from: g */
    public final void m143897g(Charset charset) {
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        C35645f0.m144275o(charsetDecoderNewDecoder, "newDecoder(...)");
        f133575c = charsetDecoderNewDecoder;
        ByteBuffer byteBuffer = f133579g;
        byteBuffer.clear();
        CharBuffer charBuffer = f133580h;
        charBuffer.clear();
        byteBuffer.put((byte) 10);
        byteBuffer.flip();
        CharsetDecoder charsetDecoder = f133575c;
        if (charsetDecoder == null) {
            C35645f0.m144260S(SpeechConstant.DECODER);
            charsetDecoder = null;
        }
        boolean z11 = false;
        charsetDecoder.decode(byteBuffer, charBuffer, false);
        if (charBuffer.position() == 1 && charBuffer.get(0) == '\n') {
            z11 = true;
        }
        f133576d = z11;
        m143895e();
    }
}
