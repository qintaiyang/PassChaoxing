package kotlin.p721io;

import j50.InterfaceC35063f;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.C35487h2;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.text.C36665e;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFileReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
/* renamed from: kotlin.io.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35505l extends C35503j {
    /* renamed from: H */
    public static /* synthetic */ Object m143829H(File file, Charset charset, InterfaceC39210l block, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(block, "block");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), 8192);
        try {
            Object objInvoke = block.invoke(C35629t.m144197i(bufferedReader));
            C35639c0.m144233d(1);
            C35493b.m143717a(bufferedReader, null);
            C35639c0.m144232c(1);
            return objInvoke;
        } finally {
        }
    }

    /* renamed from: A */
    public static /* synthetic */ List m143822A(File file, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        return m143855z(file, charset);
    }

    /* renamed from: B */
    public static final C35487h2 m143823B(ArrayList arrayList, String it) {
        C35645f0.m144276p(it, "it");
        arrayList.add(it);
        return C35487h2.f133515a;
    }

    @NotNull
    /* renamed from: C */
    public static final String m143824C(@NotNull File file, @NotNull Charset charset) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strM144201m = C35629t.m144201m(inputStreamReader);
            C35493b.m143717a(inputStreamReader, null);
            return strM144201m;
        } finally {
        }
    }

    /* renamed from: D */
    public static /* synthetic */ String m143825D(File file, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        return m143824C(file, charset);
    }

    @InterfaceC35063f
    /* renamed from: E */
    public static final InputStreamReader m143826E(File file, Charset charset) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    /* renamed from: F */
    public static /* synthetic */ InputStreamReader m143827F(File file, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    /* renamed from: G */
    public static final <T> T m143828G(@NotNull File file, @NotNull Charset charset, @NotNull InterfaceC39210l<? super InterfaceC36625m<String>, ? extends T> block) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(block, "block");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), 8192);
        try {
            T tInvoke = block.invoke(C35629t.m144197i(bufferedReader));
            C35639c0.m144233d(1);
            C35493b.m143717a(bufferedReader, null);
            C35639c0.m144232c(1);
            return tInvoke;
        } finally {
        }
    }

    /* renamed from: I */
    public static final void m143830I(@NotNull File file, @NotNull byte[] array) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(array);
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(fileOutputStream, null);
        } finally {
        }
    }

    /* renamed from: J */
    public static final void m143831J(@NotNull File file, @NotNull String text, @NotNull Charset charset) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(text, "text");
        C35645f0.m144276p(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            m143833L(fileOutputStream, text, charset);
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(fileOutputStream, null);
        } finally {
        }
    }

    /* renamed from: K */
    public static /* synthetic */ void m143832K(File file, String str, Charset charset, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            charset = C36665e.f136435b;
        }
        m143831J(file, str, charset);
    }

    /* renamed from: L */
    public static void m143833L(@NotNull OutputStream outputStream, @NotNull String text, @NotNull Charset charset) throws IOException {
        C35645f0.m144276p(outputStream, "<this>");
        C35645f0.m144276p(text, "text");
        C35645f0.m144276p(charset, "charset");
        if (text.length() < 16384) {
            byte[] bytes = text.getBytes(charset);
            C35645f0.m144275o(bytes, "getBytes(...)");
            outputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderM143850u = m143850u(charset);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        C35645f0.m144273m(charsetEncoderM143850u);
        ByteBuffer byteBufferM143844o = m143844o(8192, charsetEncoderM143850u);
        int i11 = 0;
        int i12 = 0;
        while (i11 < text.length()) {
            int iMin = Math.min(8192 - i12, text.length() - i11);
            int i13 = i11 + iMin;
            char[] cArrArray = charBufferAllocate.array();
            C35645f0.m144275o(cArrArray, "array(...)");
            text.getChars(i11, i13, cArrArray, i12);
            charBufferAllocate.limit(iMin + i12);
            i12 = 1;
            if (!charsetEncoderM143850u.encode(charBufferAllocate, byteBufferM143844o, i13 == text.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            outputStream.write(byteBufferM143844o.array(), 0, byteBufferM143844o.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i12 = 0;
            }
            charBufferAllocate.clear();
            byteBufferM143844o.clear();
            i11 = i13;
        }
    }

    @InterfaceC35063f
    /* renamed from: M */
    public static final OutputStreamWriter m143834M(File file, Charset charset) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    /* renamed from: N */
    public static /* synthetic */ OutputStreamWriter m143835N(File file, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    /* renamed from: h */
    public static final void m143837h(@NotNull File file, @NotNull byte[] array) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            fileOutputStream.write(array);
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(fileOutputStream, null);
        } finally {
        }
    }

    /* renamed from: i */
    public static final void m143838i(@NotNull File file, @NotNull String text, @NotNull Charset charset) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(text, "text");
        C35645f0.m144276p(charset, "charset");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            m143833L(fileOutputStream, text, charset);
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(fileOutputStream, null);
        } finally {
        }
    }

    /* renamed from: j */
    public static /* synthetic */ void m143839j(File file, String str, Charset charset, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            charset = C36665e.f136435b;
        }
        m143838i(file, str, charset);
    }

    @InterfaceC35063f
    /* renamed from: k */
    public static final BufferedReader m143840k(File file, Charset charset, int i11) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), i11);
    }

    /* renamed from: l */
    public static /* synthetic */ BufferedReader m143841l(File file, Charset charset, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        if ((i12 & 2) != 0) {
            i11 = 8192;
        }
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), i11);
    }

    @InterfaceC35063f
    /* renamed from: m */
    public static final BufferedWriter m143842m(File file, Charset charset, int i11) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), i11);
    }

    /* renamed from: n */
    public static /* synthetic */ BufferedWriter m143843n(File file, Charset charset, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        if ((i12 & 2) != 0) {
            i11 = 8192;
        }
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), i11);
    }

    @NotNull
    /* renamed from: o */
    public static ByteBuffer m143844o(int i11, @NotNull CharsetEncoder encoder) {
        C35645f0.m144276p(encoder, "encoder");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i11 * ((int) Math.ceil(encoder.maxBytesPerChar())));
        C35645f0.m144275o(byteBufferAllocate, "allocate(...)");
        return byteBufferAllocate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.lang.Object] */
    /* renamed from: p */
    public static final void m143845p(@NotNull File file, int i11, @NotNull InterfaceC39214p<? super byte[], ? super Integer, C35487h2> action) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(action, "action");
        ?? r22 = new byte[C41577u.m168385u(i11, 512)];
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i12 = fileInputStream.read(r22);
                if (i12 <= 0) {
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C35493b.m143717a(fileInputStream, null);
                    return;
                }
                action.invoke(r22, Integer.valueOf(i12));
            } finally {
            }
        }
    }

    /* renamed from: q */
    public static final void m143846q(@NotNull File file, @NotNull InterfaceC39214p<? super byte[], ? super Integer, C35487h2> action) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(action, "action");
        m143845p(file, 4096, action);
    }

    /* renamed from: r */
    public static final void m143847r(@NotNull File file, @NotNull Charset charset, @NotNull InterfaceC39210l<? super String, C35487h2> action) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(action, "action");
        C35629t.m144196h(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), action);
    }

    /* renamed from: s */
    public static /* synthetic */ void m143848s(File file, Charset charset, InterfaceC39210l interfaceC39210l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        m143847r(file, charset, interfaceC39210l);
    }

    @InterfaceC35063f
    /* renamed from: t */
    public static final FileInputStream m143849t(File file) {
        C35645f0.m144276p(file, "<this>");
        return new FileInputStream(file);
    }

    /* renamed from: u */
    public static CharsetEncoder m143850u(@NotNull Charset charset) {
        C35645f0.m144276p(charset, "<this>");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    @InterfaceC35063f
    /* renamed from: v */
    public static final FileOutputStream m143851v(File file) {
        C35645f0.m144276p(file, "<this>");
        return new FileOutputStream(file);
    }

    @InterfaceC35063f
    /* renamed from: w */
    public static final PrintWriter m143852w(File file, Charset charset) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), 8192));
    }

    /* renamed from: x */
    public static /* synthetic */ PrintWriter m143853x(File file, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), 8192));
    }

    @NotNull
    /* renamed from: y */
    public static final byte[] m143854y(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i11 = (int) length;
            byte[] bArrM143091v0 = new byte[i11];
            int i12 = i11;
            int i13 = 0;
            while (i12 > 0) {
                int i14 = fileInputStream.read(bArrM143091v0, i13, i12);
                if (i14 < 0) {
                    break;
                }
                i12 -= i14;
                i13 += i14;
            }
            if (i12 > 0) {
                bArrM143091v0 = Arrays.copyOf(bArrM143091v0, i13);
                C35645f0.m144275o(bArrM143091v0, "copyOf(...)");
            } else {
                int i15 = fileInputStream.read();
                if (i15 != -1) {
                    C35499f c35499f = new C35499f(8193);
                    c35499f.write(i15);
                    C35492a.m143699l(fileInputStream, c35499f, 0, 2, null);
                    int size = c35499f.size() + i11;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrM143791g = c35499f.m143791g();
                    byte[] bArrCopyOf = Arrays.copyOf(bArrM143091v0, size);
                    C35645f0.m144275o(bArrCopyOf, "copyOf(...)");
                    bArrM143091v0 = C35407q.m143091v0(bArrM143791g, bArrCopyOf, i11, 0, c35499f.size());
                }
            }
            C35493b.m143717a(fileInputStream, null);
            return bArrM143091v0;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C35493b.m143717a(fileInputStream, th2);
                throw th3;
            }
        }
    }

    @NotNull
    /* renamed from: z */
    public static final List<String> m143855z(@NotNull File file, @NotNull Charset charset) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(charset, "charset");
        final ArrayList arrayList = new ArrayList();
        m143847r(file, charset, new InterfaceC39210l() { // from class: kotlin.io.k
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C35505l.m143823B(arrayList, (String) obj);
            }
        });
        return arrayList;
    }
}
