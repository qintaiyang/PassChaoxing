package okio.internal;

import c50.C3132g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import kotlin.C35467d2;
import kotlin.C35487h2;
import kotlin.C35632j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlin.p721io.C35493b;
import kotlin.text.C36661c;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import okhttp3.internal.p819ws.WebSocketProtocol;
import okio.AbstractC38236r;
import okio.AbstractC38240t;
import okio.BufferedSource;
import okio.C38222k1;
import okio.C38238s;
import okio.C38239s0;
import okio.C38249x0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nZipFiles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,459:1\n1045#2:460\n*S KotlinDebug\n*F\n+ 1 ZipFiles.kt\nokio/internal/ZipFilesKt\n*L\n156#1:460\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ZipFilesKt {

    /* renamed from: a */
    public static final int f141018a = 67324752;

    /* renamed from: b */
    public static final int f141019b = 33639248;

    /* renamed from: c */
    public static final int f141020c = 101010256;

    /* renamed from: d */
    public static final int f141021d = 117853008;

    /* renamed from: e */
    public static final int f141022e = 101075792;

    /* renamed from: f */
    public static final int f141023f = 8;

    /* renamed from: g */
    public static final int f141024g = 0;

    /* renamed from: h */
    public static final int f141025h = 1;

    /* renamed from: i */
    public static final int f141026i = 1;

    /* renamed from: j */
    public static final long f141027j = 4294967295L;

    /* renamed from: k */
    public static final int f141028k = 1;

    /* renamed from: l */
    public static final int f141029l = 21589;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 ZipFiles.kt\nokio/internal/ZipFilesKt\n*L\n1#1,328:1\n156#2:329\n*E\n"})
    /* renamed from: okio.internal.ZipFilesKt$a */
    public static final class C38206a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return C3132g.m5184l(((C38215i) t11).m157593a(), ((C38215i) t12).m157593a());
        }
    }

    /* renamed from: b */
    public static final Long m157358b(int i11, int i12) {
        if (i12 == -1) {
            return null;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(((i11 >> 9) & 127) + 1980, ((i11 >> 5) & 15) - 1, i11 & 31, (i12 >> 11) & 31, (i12 >> 5) & 63, (i12 & 31) << 1);
        return Long.valueOf(gregorianCalendar.getTime().getTime());
    }

    /* renamed from: h */
    public static final void m157364h(BufferedSource bufferedSource, int i11, InterfaceC39214p<? super Integer, ? super Long, C35487h2> interfaceC39214p) throws IOException {
        long j11 = i11;
        while (j11 != 0) {
            if (j11 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iMo157162r = bufferedSource.mo157162r() & C35467d2.f133506d;
            long jMo157162r = bufferedSource.mo157162r() & WebSocketProtocol.PAYLOAD_SHORT_MAX;
            long j12 = j11 - 4;
            if (j12 < jMo157162r) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            bufferedSource.mo157150b0(jMo157162r);
            long size = bufferedSource.getBuffer().size();
            interfaceC39214p.invoke(Integer.valueOf(iMo157162r), Long.valueOf(jMo157162r));
            long size2 = (bufferedSource.getBuffer().size() + jMo157162r) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iMo157162r);
            }
            if (size2 > 0) {
                bufferedSource.getBuffer().skip(size2);
            }
            j11 = j12 - jMo157162r;
        }
    }

    /* renamed from: a */
    public static final Map<C38249x0, C38215i> m157357a(List<C38215i> list) {
        C38249x0 c38249x0M157889h = C38249x0.a.m157889h(C38249x0.f141133b, "/", false, 1, null);
        Map<C38249x0, C38215i> mapM142644j0 = C35391k1.m142644j0(C35632j1.m144207a(c38249x0M157889h, new C38215i(c38249x0M157889h, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null)));
        for (C38215i c38215i : C35411r0.m143409z5(list, new C38206a())) {
            if (mapM142644j0.put(c38215i.m157593a(), c38215i) == null) {
                while (true) {
                    C38249x0 c38249x0M157881t = c38215i.m157593a().m157881t();
                    if (c38249x0M157881t != null) {
                        C38215i c38215i2 = mapM142644j0.get(c38249x0M157881t);
                        if (c38215i2 != null) {
                            c38215i2.m157594b().add(c38215i.m157593a());
                            break;
                        }
                        C38215i c38215i3 = new C38215i(c38249x0M157881t, true, null, 0L, 0L, 0L, 0, null, 0L, 508, null);
                        mapM142644j0.put(c38249x0M157881t, c38215i3);
                        c38215i3.m157594b().add(c38215i.m157593a());
                        c38215i = c38215i3;
                    }
                }
            }
        }
        return mapM142644j0;
    }

    /* renamed from: c */
    public static final String m157359c(int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0x");
        String string = Integer.toString(i11, C36661c.m149711a(16));
        C35645f0.m144275o(string, "toString(this, checkRadix(radix))");
        sb2.append(string);
        return sb2.toString();
    }

    /* JADX WARN: Finally extract failed */
    @NotNull
    /* renamed from: d */
    public static final C38222k1 m157360d(@NotNull C38249x0 zipPath, @NotNull AbstractC38240t fileSystem, @NotNull InterfaceC39210l<? super C38215i, Boolean> predicate) throws IOException {
        BufferedSource bufferedSourceM157770e;
        C35645f0.m144276p(zipPath, "zipPath");
        C35645f0.m144276p(fileSystem, "fileSystem");
        C35645f0.m144276p(predicate, "predicate");
        AbstractC38236r abstractC38236rMo157190F = fileSystem.mo157190F(zipPath);
        try {
            long size = abstractC38236rMo157190F.size() - 22;
            if (size < 0) {
                throw new IOException("not a zip: size=" + abstractC38236rMo157190F.size());
            }
            long jMax = Math.max(size - 65536, 0L);
            do {
                BufferedSource bufferedSourceM157770e2 = C38239s0.m157770e(abstractC38236rMo157190F.m157740w0(size));
                try {
                    if (bufferedSourceM157770e2.mo157157h0() == 101010256) {
                        C38213g c38213gM157363g = m157363g(bufferedSourceM157770e2);
                        String strMo157166y = bufferedSourceM157770e2.mo157166y(c38213gM157363g.m157590b());
                        bufferedSourceM157770e2.close();
                        long j11 = size - 20;
                        if (j11 > 0) {
                            bufferedSourceM157770e = C38239s0.m157770e(abstractC38236rMo157190F.m157740w0(j11));
                            try {
                                if (bufferedSourceM157770e.mo157157h0() == 117853008) {
                                    int iMo157157h0 = bufferedSourceM157770e.mo157157h0();
                                    long jMo157163s = bufferedSourceM157770e.mo157163s();
                                    if (bufferedSourceM157770e.mo157157h0() != 1 || iMo157157h0 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    bufferedSourceM157770e = C38239s0.m157770e(abstractC38236rMo157190F.m157740w0(jMo157163s));
                                    try {
                                        int iMo157157h02 = bufferedSourceM157770e.mo157157h0();
                                        if (iMo157157h02 != 101075792) {
                                            throw new IOException("bad zip: expected " + m157359c(f141022e) + " but was " + m157359c(iMo157157h02));
                                        }
                                        c38213gM157363g = m157367k(bufferedSourceM157770e, c38213gM157363g);
                                        C35487h2 c35487h2 = C35487h2.f133515a;
                                        C35493b.m143717a(bufferedSourceM157770e, null);
                                    } finally {
                                    }
                                }
                                C35487h2 c35487h22 = C35487h2.f133515a;
                                C35493b.m143717a(bufferedSourceM157770e, null);
                            } finally {
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        bufferedSourceM157770e = C38239s0.m157770e(abstractC38236rMo157190F.m157740w0(c38213gM157363g.m157589a()));
                        try {
                            long jM157591c = c38213gM157363g.m157591c();
                            for (long j12 = 0; j12 < jM157591c; j12++) {
                                C38215i c38215iM157362f = m157362f(bufferedSourceM157770e);
                                if (c38215iM157362f.m157600h() >= c38213gM157363g.m157589a()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (predicate.invoke(c38215iM157362f).booleanValue()) {
                                    arrayList.add(c38215iM157362f);
                                }
                            }
                            C35487h2 c35487h23 = C35487h2.f133515a;
                            C35493b.m143717a(bufferedSourceM157770e, null);
                            C38222k1 c38222k1 = new C38222k1(zipPath, fileSystem, m157357a(arrayList), strMo157166y);
                            C35493b.m143717a(abstractC38236rMo157190F, null);
                            return c38222k1;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } finally {
                            }
                        }
                    }
                    bufferedSourceM157770e2.close();
                    size--;
                } finally {
                    bufferedSourceM157770e2.close();
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } finally {
        }
    }

    /* renamed from: e */
    public static /* synthetic */ C38222k1 m157361e(C38249x0 c38249x0, AbstractC38240t abstractC38240t, InterfaceC39210l interfaceC39210l, int i11, Object obj) throws IOException {
        if ((i11 & 4) != 0) {
            interfaceC39210l = new InterfaceC39210l<C38215i, Boolean>() { // from class: okio.internal.ZipFilesKt$openZip$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull C38215i it) {
                    C35645f0.m144276p(it, "it");
                    return Boolean.TRUE;
                }
            };
        }
        return m157360d(c38249x0, abstractC38240t, interfaceC39210l);
    }

    @NotNull
    /* renamed from: f */
    public static final C38215i m157362f(@NotNull final BufferedSource bufferedSource) throws IOException {
        C35645f0.m144276p(bufferedSource, "<this>");
        int iMo157157h0 = bufferedSource.mo157157h0();
        if (iMo157157h0 != 33639248) {
            throw new IOException("bad zip: expected " + m157359c(f141019b) + " but was " + m157359c(iMo157157h0));
        }
        bufferedSource.skip(4L);
        short sMo157162r = bufferedSource.mo157162r();
        int i11 = sMo157162r & C35467d2.f133506d;
        if ((sMo157162r & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m157359c(i11));
        }
        int iMo157162r = bufferedSource.mo157162r() & C35467d2.f133506d;
        Long lM157358b = m157358b(bufferedSource.mo157162r() & C35467d2.f133506d, bufferedSource.mo157162r() & C35467d2.f133506d);
        long jMo157157h0 = bufferedSource.mo157157h0() & 4294967295L;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = bufferedSource.mo157157h0() & 4294967295L;
        final Ref.LongRef longRef2 = new Ref.LongRef();
        longRef2.element = bufferedSource.mo157157h0() & 4294967295L;
        int iMo157162r2 = bufferedSource.mo157162r() & C35467d2.f133506d;
        int iMo157162r3 = bufferedSource.mo157162r() & C35467d2.f133506d;
        int iMo157162r4 = bufferedSource.mo157162r() & C35467d2.f133506d;
        bufferedSource.skip(8L);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.element = bufferedSource.mo157157h0() & 4294967295L;
        String strMo157166y = bufferedSource.mo157166y(iMo157162r2);
        if (C36680l0.m150205m3(strMo157166y, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j11 = longRef2.element == 4294967295L ? 8 : 0L;
        if (longRef.element == 4294967295L) {
            j11 += 8;
        }
        if (longRef3.element == 4294967295L) {
            j11 += 8;
        }
        final long j12 = j11;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        m157364h(bufferedSource, iMo157162r3, new InterfaceC39214p<Integer, Long, C35487h2>() { // from class: okio.internal.ZipFilesKt$readEntry$1
            @Override // q50.InterfaceC39214p
            public /* bridge */ /* synthetic */ C35487h2 invoke(Integer num, Long l11) throws IOException {
                invoke(num.intValue(), l11.longValue());
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final void invoke(int i12, long j13) throws IOException {
                if (i12 == 1) {
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element) {
                        throw new IOException("bad zip: zip64 extra repeated");
                    }
                    booleanRef2.element = true;
                    if (j13 < j12) {
                        throw new IOException("bad zip: zip64 extra too short");
                    }
                    Ref.LongRef longRef4 = longRef2;
                    long jMo157163s = longRef4.element;
                    if (jMo157163s == 4294967295L) {
                        jMo157163s = bufferedSource.mo157163s();
                    }
                    longRef4.element = jMo157163s;
                    Ref.LongRef longRef5 = longRef;
                    longRef5.element = longRef5.element == 4294967295L ? bufferedSource.mo157163s() : 0L;
                    Ref.LongRef longRef6 = longRef3;
                    longRef6.element = longRef6.element == 4294967295L ? bufferedSource.mo157163s() : 0L;
                }
            }
        });
        if (j12 <= 0 || booleanRef.element) {
            return new C38215i(C38249x0.a.m157889h(C38249x0.f141133b, "/", false, 1, null).m157883v(strMo157166y), C36670g0.m149919b2(strMo157166y, "/", false, 2, null), bufferedSource.mo157166y(iMo157162r4), jMo157157h0, longRef.element, longRef2.element, iMo157162r, lM157358b, longRef3.element);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    @NotNull
    /* renamed from: i */
    public static final C38238s m157365i(@NotNull BufferedSource bufferedSource, @NotNull C38238s basicMetadata) throws IOException {
        C35645f0.m144276p(bufferedSource, "<this>");
        C35645f0.m144276p(basicMetadata, "basicMetadata");
        C38238s c38238sM157366j = m157366j(bufferedSource, basicMetadata);
        C35645f0.m144273m(c38238sM157366j);
        return c38238sM157366j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static final C38238s m157366j(final BufferedSource bufferedSource, C38238s c38238s) throws IOException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = c38238s != null ? c38238s.m157761g() : 0;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        int iMo157157h0 = bufferedSource.mo157157h0();
        if (iMo157157h0 != 67324752) {
            throw new IOException("bad zip: expected " + m157359c(f141018a) + " but was " + m157359c(iMo157157h0));
        }
        bufferedSource.skip(2L);
        short sMo157162r = bufferedSource.mo157162r();
        int i11 = sMo157162r & C35467d2.f133506d;
        if ((sMo157162r & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m157359c(i11));
        }
        bufferedSource.skip(18L);
        long jMo157162r = bufferedSource.mo157162r() & WebSocketProtocol.PAYLOAD_SHORT_MAX;
        int iMo157162r = bufferedSource.mo157162r() & C35467d2.f133506d;
        bufferedSource.skip(jMo157162r);
        if (c38238s == null) {
            bufferedSource.skip(iMo157162r);
            return null;
        }
        m157364h(bufferedSource, iMo157162r, new InterfaceC39214p<Integer, Long, C35487h2>() { // from class: okio.internal.ZipFilesKt$readOrSkipLocalHeader$1
            @Override // q50.InterfaceC39214p
            public /* bridge */ /* synthetic */ C35487h2 invoke(Integer num, Long l11) throws IOException {
                invoke(num.intValue(), l11.longValue());
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Long] */
            /* JADX WARN: Type inference failed for: r10v3, types: [T, java.lang.Long] */
            public final void invoke(int i12, long j11) throws IOException {
                if (i12 == 21589) {
                    if (j11 < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    byte b11 = bufferedSource.readByte();
                    boolean z11 = (b11 & 1) == 1;
                    boolean z12 = (b11 & 2) == 2;
                    boolean z13 = (b11 & 4) == 4;
                    BufferedSource bufferedSource2 = bufferedSource;
                    long j12 = z11 ? 5L : 1L;
                    if (z12) {
                        j12 += 4;
                    }
                    if (z13) {
                        j12 += 4;
                    }
                    if (j11 < j12) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z11) {
                        objectRef.element = Long.valueOf(bufferedSource2.mo157157h0() * 1000);
                    }
                    if (z12) {
                        objectRef2.element = Long.valueOf(bufferedSource.mo157157h0() * 1000);
                    }
                    if (z13) {
                        objectRef3.element = Long.valueOf(bufferedSource.mo157157h0() * 1000);
                    }
                }
            }
        });
        return new C38238s(c38238s.m157765k(), c38238s.m157764j(), null, c38238s.m157762h(), (Long) objectRef3.element, (Long) objectRef.element, (Long) objectRef2.element, null, 128, null);
    }

    /* renamed from: k */
    public static final C38213g m157367k(BufferedSource bufferedSource, C38213g c38213g) throws IOException {
        bufferedSource.skip(12L);
        int iMo157157h0 = bufferedSource.mo157157h0();
        int iMo157157h02 = bufferedSource.mo157157h0();
        long jMo157163s = bufferedSource.mo157163s();
        if (jMo157163s != bufferedSource.mo157163s() || iMo157157h0 != 0 || iMo157157h02 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        bufferedSource.skip(8L);
        return new C38213g(jMo157163s, bufferedSource.mo157163s(), c38213g.m157590b());
    }

    /* renamed from: l */
    public static final void m157368l(@NotNull BufferedSource bufferedSource) throws IOException {
        C35645f0.m144276p(bufferedSource, "<this>");
        m157366j(bufferedSource, null);
    }

    /* renamed from: g */
    public static final C38213g m157363g(BufferedSource bufferedSource) throws IOException {
        int iMo157162r = bufferedSource.mo157162r() & C35467d2.f133506d;
        int iMo157162r2 = bufferedSource.mo157162r() & C35467d2.f133506d;
        long jMo157162r = bufferedSource.mo157162r() & C35467d2.f133506d;
        if (jMo157162r == (bufferedSource.mo157162r() & C35467d2.f133506d) && iMo157162r == 0 && iMo157162r2 == 0) {
            bufferedSource.skip(4L);
            return new C38213g(jMo157162r, 4294967295L & bufferedSource.mo157157h0(), bufferedSource.mo157162r() & C35467d2.f133506d);
        }
        throw new IOException("unsupported zip: spanned");
    }
}
