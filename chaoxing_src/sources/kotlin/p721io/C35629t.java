package kotlin.p721io;

import j50.InterfaceC35063f;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.C36665e;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,157:1\n57#1:158\n1#2:159\n1#2:162\n1321#3,2:160\n*S KotlinDebug\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n*L\n35#1:158\n35#1:159\n35#1:160,2\n*E\n"})
@InterfaceC38925j(name = "TextStreamsKt")
/* renamed from: kotlin.io.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35629t {
    @InterfaceC35063f
    /* renamed from: b */
    public static final BufferedReader m144190b(Reader reader, int i11) {
        C35645f0.m144276p(reader, "<this>");
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i11);
    }

    @InterfaceC35063f
    /* renamed from: c */
    public static final BufferedWriter m144191c(Writer writer, int i11) {
        C35645f0.m144276p(writer, "<this>");
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i11);
    }

    /* renamed from: d */
    public static /* synthetic */ BufferedReader m144192d(Reader reader, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 8192;
        }
        C35645f0.m144276p(reader, "<this>");
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i11);
    }

    /* renamed from: e */
    public static /* synthetic */ BufferedWriter m144193e(Writer writer, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 8192;
        }
        C35645f0.m144276p(writer, "<this>");
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i11);
    }

    /* renamed from: f */
    public static final long m144194f(@NotNull Reader reader, @NotNull Writer out, int i11) throws IOException {
        C35645f0.m144276p(reader, "<this>");
        C35645f0.m144276p(out, "out");
        char[] cArr = new char[i11];
        int i12 = reader.read(cArr);
        long j11 = 0;
        while (i12 >= 0) {
            out.write(cArr, 0, i12);
            j11 += i12;
            i12 = reader.read(cArr);
        }
        return j11;
    }

    /* renamed from: g */
    public static /* synthetic */ long m144195g(Reader reader, Writer writer, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 8192;
        }
        return m144194f(reader, writer, i11);
    }

    /* renamed from: h */
    public static final void m144196h(@NotNull Reader reader, @NotNull InterfaceC39210l<? super String, C35487h2> action) {
        C35645f0.m144276p(reader, "<this>");
        C35645f0.m144276p(action, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator<String> it = m144197i(bufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(bufferedReader, null);
        } finally {
        }
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC36625m<String> m144197i(@NotNull BufferedReader bufferedReader) {
        C35645f0.m144276p(bufferedReader, "<this>");
        return SequencesKt__SequencesKt.m149284k(new C35626q(bufferedReader));
    }

    @NotNull
    /* renamed from: j */
    public static final byte[] m144198j(@NotNull URL url) throws IOException {
        C35645f0.m144276p(url, "<this>");
        InputStream inputStreamOpenStream = url.openStream();
        try {
            C35645f0.m144273m(inputStreamOpenStream);
            byte[] bArrM143703p = C35492a.m143703p(inputStreamOpenStream);
            C35493b.m143717a(inputStreamOpenStream, null);
            return bArrM143703p;
        } finally {
        }
    }

    @NotNull
    /* renamed from: k */
    public static final List<String> m144199k(@NotNull Reader reader) {
        C35645f0.m144276p(reader, "<this>");
        final ArrayList arrayList = new ArrayList();
        m144196h(reader, new InterfaceC39210l() { // from class: kotlin.io.s
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C35629t.m144200l(arrayList, (String) obj);
            }
        });
        return arrayList;
    }

    /* renamed from: l */
    public static final C35487h2 m144200l(ArrayList arrayList, String it) {
        C35645f0.m144276p(it, "it");
        arrayList.add(it);
        return C35487h2.f133515a;
    }

    @NotNull
    /* renamed from: m */
    public static final String m144201m(@NotNull Reader reader) {
        C35645f0.m144276p(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        m144195g(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    @InterfaceC35063f
    /* renamed from: n */
    public static final String m144202n(URL url, Charset charset) {
        C35645f0.m144276p(url, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new String(m144198j(url), charset);
    }

    /* renamed from: o */
    public static /* synthetic */ String m144203o(URL url, Charset charset, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charset = C36665e.f136435b;
        }
        C35645f0.m144276p(url, "<this>");
        C35645f0.m144276p(charset, "charset");
        return new String(m144198j(url), charset);
    }

    @InterfaceC35063f
    /* renamed from: p */
    public static final StringReader m144204p(String str) {
        C35645f0.m144276p(str, "<this>");
        return new StringReader(str);
    }

    /* renamed from: q */
    public static final <T> T m144205q(@NotNull Reader reader, @NotNull InterfaceC39210l<? super InterfaceC36625m<String>, ? extends T> block) {
        C35645f0.m144276p(reader, "<this>");
        C35645f0.m144276p(block, "block");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            T tInvoke = block.invoke(m144197i(bufferedReader));
            C35639c0.m144233d(1);
            C35493b.m143717a(bufferedReader, null);
            C35639c0.m144232c(1);
            return tInvoke;
        } finally {
        }
    }
}
