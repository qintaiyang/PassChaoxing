package kotlin.p721io;

import j50.InterfaceC35063f;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.NoSuchElementException;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC35703p;
import kotlin.InterfaceC36765z0;
import kotlin.collections.AbstractC35369d0;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36665e;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "ByteStreamsKt")
/* renamed from: kotlin.io.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35492a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.io.a$a */
    public static final class a extends AbstractC35369d0 {

        /* renamed from: a */
        public int f133516a = -1;

        /* renamed from: b */
        public boolean f133517b;

        /* renamed from: c */
        public boolean f133518c;

        /* renamed from: d */
        public final /* synthetic */ BufferedInputStream f133519d;

        public a(BufferedInputStream bufferedInputStream) {
            this.f133519d = bufferedInputStream;
        }

        /* renamed from: c */
        public final boolean m143710c() {
            return this.f133518c;
        }

        /* renamed from: d */
        public final int m143711d() {
            return this.f133516a;
        }

        /* renamed from: h */
        public final boolean m143712h() {
            return this.f133517b;
        }

        /* renamed from: i */
        public final void m143713i() throws IOException {
            if (this.f133517b || this.f133518c) {
                return;
            }
            int i11 = this.f133519d.read();
            this.f133516a = i11;
            this.f133517b = true;
            this.f133518c = i11 == -1;
        }

        /* renamed from: j */
        public final void m143714j(boolean z11) {
            this.f133518c = z11;
        }

        /* renamed from: k */
        public final void m143715k(int i11) {
            this.f133516a = i11;
        }

        /* renamed from: l */
        public final void m143716l(boolean z11) {
            this.f133517b = z11;
        }

        @Override // kotlin.collections.AbstractC35369d0
        /* renamed from: g */
        public byte mo142485g() throws IOException {
            m143713i();
            if (!this.f133518c) {
                byte b11 = (byte) this.f133516a;
                this.f133517b = false;
                return b11;
            }
            throw new NoSuchElementException("Input stream is over.");
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            m143713i();
            return !this.f133518c;
        }
    }

    @InterfaceC35063f
    /* renamed from: a */
    public static final BufferedInputStream m143688a(InputStream inputStream, int i11) {
        C35645f0.m144276p(inputStream, "<this>");
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, i11);
    }

    @InterfaceC35063f
    /* renamed from: b */
    public static final BufferedOutputStream m143689b(OutputStream outputStream, int i11) {
        C35645f0.m144276p(outputStream, "<this>");
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, i11);
    }

    /* renamed from: c */
    public static /* synthetic */ BufferedInputStream m143690c(InputStream inputStream, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 8192;
        }
        C35645f0.m144276p(inputStream, "<this>");
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, i11);
    }

    /* renamed from: d */
    public static /* synthetic */ BufferedOutputStream m143691d(OutputStream outputStream, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 8192;
        }
        C35645f0.m144276p(outputStream, "<this>");
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, i11);
    }

    @InterfaceC35063f
    /* renamed from: e */
    public static final BufferedReader m143692e(InputStream inputStream, Charset charset) {
        C35645f0.m144276p(inputStream, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
    }

    /* renamed from: f */
    public static /* synthetic */ BufferedReader m143693f(InputStream inputStream, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(inputStream, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
    }

    @InterfaceC35063f
    /* renamed from: g */
    public static final BufferedWriter m143694g(OutputStream outputStream, Charset charset) {
        C35645f0.m144276p(outputStream, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new BufferedWriter(new OutputStreamWriter(outputStream, charset), 8192);
    }

    /* renamed from: h */
    public static /* synthetic */ BufferedWriter m143695h(OutputStream outputStream, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(outputStream, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new BufferedWriter(new OutputStreamWriter(outputStream, charset), 8192);
    }

    @InterfaceC35063f
    /* renamed from: i */
    public static final ByteArrayInputStream m143696i(String str, Charset charset) {
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C35645f0.m144275o(bytes, "getBytes(...)");
        return new ByteArrayInputStream(bytes);
    }

    /* renamed from: j */
    public static /* synthetic */ ByteArrayInputStream m143697j(String str, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C35645f0.m144275o(bytes, "getBytes(...)");
        return new ByteArrayInputStream(bytes);
    }

    /* renamed from: k */
    public static final long m143698k(@NotNull InputStream inputStream, @NotNull OutputStream out, int i11) throws IOException {
        C35645f0.m144276p(inputStream, "<this>");
        C35645f0.m144276p(out, "out");
        byte[] bArr = new byte[i11];
        int i12 = inputStream.read(bArr);
        long j11 = 0;
        while (i12 >= 0) {
            out.write(bArr, 0, i12);
            j11 += i12;
            i12 = inputStream.read(bArr);
        }
        return j11;
    }

    /* renamed from: l */
    public static /* synthetic */ long m143699l(InputStream inputStream, OutputStream outputStream, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 8192;
        }
        return m143698k(inputStream, outputStream, i11);
    }

    @InterfaceC35063f
    /* renamed from: m */
    public static final ByteArrayInputStream m143700m(byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return new ByteArrayInputStream(bArr);
    }

    @InterfaceC35063f
    /* renamed from: n */
    public static final ByteArrayInputStream m143701n(byte[] bArr, int i11, int i12) {
        C35645f0.m144276p(bArr, "<this>");
        return new ByteArrayInputStream(bArr, i11, i12);
    }

    @NotNull
    /* renamed from: o */
    public static final AbstractC35369d0 m143702o(@NotNull BufferedInputStream bufferedInputStream) {
        C35645f0.m144276p(bufferedInputStream, "<this>");
        return new a(bufferedInputStream);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: p */
    public static final byte[] m143703p(@NotNull InputStream inputStream) {
        C35645f0.m144276p(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        m143699l(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C35645f0.m144275o(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @InterfaceC35700o(message = "Use readBytes() overload without estimatedSize parameter", replaceWith = @InterfaceC36765z0(expression = "readBytes()", imports = {}))
    @InterfaceC35703p(errorSince = "1.5", warningSince = "1.3")
    @NotNull
    /* renamed from: q */
    public static final byte[] m143704q(@NotNull InputStream inputStream, int i11) {
        C35645f0.m144276p(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(i11, inputStream.available()));
        m143699l(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C35645f0.m144275o(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* renamed from: r */
    public static /* synthetic */ byte[] m143705r(InputStream inputStream, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 8192;
        }
        return m143704q(inputStream, i11);
    }

    @InterfaceC35063f
    /* renamed from: s */
    public static final InputStreamReader m143706s(InputStream inputStream, Charset charset) {
        C35645f0.m144276p(inputStream, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new InputStreamReader(inputStream, charset);
    }

    /* renamed from: t */
    public static /* synthetic */ InputStreamReader m143707t(InputStream inputStream, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(inputStream, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new InputStreamReader(inputStream, charset);
    }

    @InterfaceC35063f
    /* renamed from: u */
    public static final OutputStreamWriter m143708u(OutputStream outputStream, Charset charset) {
        C35645f0.m144276p(outputStream, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new OutputStreamWriter(outputStream, charset);
    }

    /* renamed from: v */
    public static /* synthetic */ OutputStreamWriter m143709v(OutputStream outputStream, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(outputStream, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new OutputStreamWriter(outputStream, charset);
    }
}
