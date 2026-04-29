package kotlin.p721io.path;

import j50.InterfaceC35063f;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import kotlin.p721io.C35505l;
import kotlin.p721io.C35629t;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36665e;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPathReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,327:1\n1#2:328\n1#2:330\n57#3:329\n1321#4,2:331\n*S KotlinDebug\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n*L\n208#1:330\n208#1:329\n208#1:331,2\n*E\n"})
/* renamed from: kotlin.io.path.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35599t0 {
    /* renamed from: m */
    public static /* synthetic */ void m144143m(Path path, Charset charset, InterfaceC39210l action, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(action, "action");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        C35645f0.m144275o(bufferedReaderNewBufferedReader, "newBufferedReader(...)");
        try {
            Iterator<String> it = C35629t.m144197i(bufferedReaderNewBufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35639c0.m144233d(1);
            C35493b.m143717a(bufferedReaderNewBufferedReader, null);
            C35639c0.m144232c(1);
        } finally {
        }
    }

    /* renamed from: x */
    public static /* synthetic */ Object m144154x(Path path, Charset charset, InterfaceC39210l block, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(block, "block");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        try {
            C35645f0.m144273m(bufferedReaderNewBufferedReader);
            Object objInvoke = block.invoke(C35629t.m144197i(bufferedReaderNewBufferedReader));
            C35639c0.m144233d(1);
            C35493b.m143717a(bufferedReaderNewBufferedReader, null);
            C35639c0.m144232c(1);
            return objInvoke;
        } finally {
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: A */
    public static final Path m144124A(Path path, InterfaceC36625m<? extends CharSequence> lines, Charset charset, OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(lines, "lines");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        Path pathWrite = Files.write(path, SequencesKt___SequencesKt.m149447l0(lines), charset, (OpenOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(pathWrite, "write(...)");
        return pathWrite;
    }

    /* renamed from: B */
    public static /* synthetic */ Path m144125B(Path path, Iterable lines, Charset charset, OpenOption[] options, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(lines, "lines");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        Path pathWrite = Files.write(path, lines, charset, (OpenOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(pathWrite, "write(...)");
        return pathWrite;
    }

    /* renamed from: C */
    public static /* synthetic */ Path m144126C(Path path, InterfaceC36625m lines, Charset charset, OpenOption[] options, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(lines, "lines");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        Path pathWrite = Files.write(path, SequencesKt___SequencesKt.m149447l0(lines), charset, (OpenOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(pathWrite, "write(...)");
        return pathWrite;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: D */
    public static final void m144127D(@NotNull Path path, @NotNull CharSequence text, @NotNull Charset charset, @NotNull OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(text, "text");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        try {
            if (text instanceof String) {
                C35645f0.m144273m(outputStreamNewOutputStream);
                C35505l.m143833L(outputStreamNewOutputStream, (String) text, charset);
            } else {
                CharsetEncoder charsetEncoderM143850u = C35505l.m143850u(charset);
                CharBuffer charBufferAsReadOnlyBuffer = text instanceof CharBuffer ? ((CharBuffer) text).asReadOnlyBuffer() : CharBuffer.wrap(text);
                int iMin = Math.min(text.length(), 8192);
                C35645f0.m144273m(charsetEncoderM143850u);
                ByteBuffer byteBufferM143844o = C35505l.m143844o(iMin, charsetEncoderM143850u);
                while (charBufferAsReadOnlyBuffer.hasRemaining()) {
                    if (charsetEncoderM143850u.encode(charBufferAsReadOnlyBuffer, byteBufferM143844o, true).isError()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    outputStreamNewOutputStream.write(byteBufferM143844o.array(), 0, byteBufferM143844o.position());
                    byteBufferM143844o.clear();
                }
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(outputStreamNewOutputStream, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C35493b.m143717a(outputStreamNewOutputStream, th2);
                throw th3;
            }
        }
    }

    /* renamed from: E */
    public static /* synthetic */ void m144128E(Path path, CharSequence charSequence, Charset charset, OpenOption[] openOptionArr, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            charset = C36665e.f136435b;
        }
        m144127D(path, charSequence, charset, openOptionArr);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: F */
    public static final OutputStreamWriter m144129F(Path path, Charset charset, OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        return new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset);
    }

    /* renamed from: G */
    public static /* synthetic */ OutputStreamWriter m144130G(Path path, Charset charset, OpenOption[] options, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        return new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: a */
    public static final void m144131a(Path path, byte[] array) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(array, "array");
        Files.write(path, array, StandardOpenOption.APPEND);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: b */
    public static final Path m144132b(Path path, Iterable<? extends CharSequence> lines, Charset charset) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(lines, "lines");
        C35645f0.m144276p(charset, "charset");
        Path pathWrite = Files.write(path, lines, charset, StandardOpenOption.APPEND);
        C35645f0.m144275o(pathWrite, "write(...)");
        return pathWrite;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: c */
    public static final Path m144133c(Path path, InterfaceC36625m<? extends CharSequence> lines, Charset charset) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(lines, "lines");
        C35645f0.m144276p(charset, "charset");
        Path pathWrite = Files.write(path, SequencesKt___SequencesKt.m149447l0(lines), charset, StandardOpenOption.APPEND);
        C35645f0.m144275o(pathWrite, "write(...)");
        return pathWrite;
    }

    /* renamed from: d */
    public static /* synthetic */ Path m144134d(Path path, Iterable lines, Charset charset, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(lines, "lines");
        C35645f0.m144276p(charset, "charset");
        Path pathWrite = Files.write(path, lines, charset, StandardOpenOption.APPEND);
        C35645f0.m144275o(pathWrite, "write(...)");
        return pathWrite;
    }

    /* renamed from: e */
    public static /* synthetic */ Path m144135e(Path path, InterfaceC36625m lines, Charset charset, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(lines, "lines");
        C35645f0.m144276p(charset, "charset");
        Path pathWrite = Files.write(path, SequencesKt___SequencesKt.m149447l0(lines), charset, StandardOpenOption.APPEND);
        C35645f0.m144275o(pathWrite, "write(...)");
        return pathWrite;
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: f */
    public static final void m144136f(@NotNull Path path, @NotNull CharSequence text, @NotNull Charset charset) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(text, "text");
        C35645f0.m144276p(charset, "charset");
        m144127D(path, text, charset, StandardOpenOption.APPEND);
    }

    /* renamed from: g */
    public static /* synthetic */ void m144137g(Path path, CharSequence charSequence, Charset charset, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            charset = C36665e.f136435b;
        }
        m144136f(path, charSequence, charset);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: h */
    public static final BufferedReader m144138h(Path path, Charset charset, int i11, OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        return new BufferedReader(new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset), i11);
    }

    /* renamed from: i */
    public static /* synthetic */ BufferedReader m144139i(Path path, Charset charset, int i11, OpenOption[] options, int i12, Object obj) throws IOException {
        if ((i12 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        if ((i12 & 2) != 0) {
            i11 = 8192;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        return new BufferedReader(new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset), i11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: j */
    public static final BufferedWriter m144140j(Path path, Charset charset, int i11, OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset), i11);
    }

    /* renamed from: k */
    public static /* synthetic */ BufferedWriter m144141k(Path path, Charset charset, int i11, OpenOption[] options, int i12, Object obj) throws IOException {
        if ((i12 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        if ((i12 & 2) != 0) {
            i11 = 8192;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset), i11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: l */
    public static final void m144142l(Path path, Charset charset, InterfaceC39210l<? super String, C35487h2> action) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(action, "action");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        C35645f0.m144275o(bufferedReaderNewBufferedReader, "newBufferedReader(...)");
        try {
            Iterator<String> it = C35629t.m144197i(bufferedReaderNewBufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35639c0.m144233d(1);
            C35493b.m143717a(bufferedReaderNewBufferedReader, null);
            C35639c0.m144232c(1);
        } finally {
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: n */
    public static final InputStream m144144n(Path path, OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        InputStream inputStreamNewInputStream = Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(inputStreamNewInputStream, "newInputStream(...)");
        return inputStreamNewInputStream;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: o */
    public static final OutputStream m144145o(Path path, OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(outputStreamNewOutputStream, "newOutputStream(...)");
        return outputStreamNewOutputStream;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: p */
    public static final byte[] m144146p(Path path) throws IOException {
        C35645f0.m144276p(path, "<this>");
        byte[] allBytes = Files.readAllBytes(path);
        C35645f0.m144275o(allBytes, "readAllBytes(...)");
        return allBytes;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: q */
    public static final List<String> m144147q(Path path, Charset charset) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        List<String> allLines = Files.readAllLines(path, charset);
        C35645f0.m144275o(allLines, "readAllLines(...)");
        return allLines;
    }

    /* renamed from: r */
    public static /* synthetic */ List m144148r(Path path, Charset charset, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        List allLines = Files.readAllLines(path, charset);
        C35645f0.m144275o(allLines, "readAllLines(...)");
        return allLines;
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: s */
    public static final String m144149s(@NotNull Path path, @NotNull Charset charset) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(new OpenOption[0], 0)), charset);
        try {
            String strM144201m = C35629t.m144201m(inputStreamReader);
            C35493b.m143717a(inputStreamReader, null);
            return strM144201m;
        } finally {
        }
    }

    /* renamed from: t */
    public static /* synthetic */ String m144150t(Path path, Charset charset, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        return m144149s(path, charset);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: u */
    public static final InputStreamReader m144151u(Path path, Charset charset, OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        return new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset);
    }

    /* renamed from: v */
    public static /* synthetic */ InputStreamReader m144152v(Path path, Charset charset, OpenOption[] options, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        return new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(options, options.length)), charset);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: w */
    public static final <T> T m144153w(Path path, Charset charset, InterfaceC39210l<? super InterfaceC36625m<String>, ? extends T> block) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(block, "block");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        try {
            C35645f0.m144273m(bufferedReaderNewBufferedReader);
            T tInvoke = block.invoke(C35629t.m144197i(bufferedReaderNewBufferedReader));
            C35639c0.m144233d(1);
            C35493b.m143717a(bufferedReaderNewBufferedReader, null);
            C35639c0.m144232c(1);
            return tInvoke;
        } finally {
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: y */
    public static final void m144155y(Path path, byte[] array, OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(array, "array");
        C35645f0.m144276p(options, "options");
        Files.write(path, array, (OpenOption[]) Arrays.copyOf(options, options.length));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: z */
    public static final Path m144156z(Path path, Iterable<? extends CharSequence> lines, Charset charset, OpenOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(lines, "lines");
        C35645f0.m144276p(charset, "charset");
        C35645f0.m144276p(options, "options");
        Path pathWrite = Files.write(path, lines, charset, (OpenOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(pathWrite, "write(...)");
        return pathWrite;
    }
}
