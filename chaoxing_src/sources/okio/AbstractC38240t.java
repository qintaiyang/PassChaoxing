package okio;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.util.List;
import kotlin.C36585s;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import okio.C38249x0;
import okio.internal.ResourceFileSystem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,165:1\n52#2,21:166\n52#2,21:187\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n*L\n67#1:166,21\n81#1:187,21\n*E\n"})
/* renamed from: okio.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC38240t {

    /* renamed from: a */
    @NotNull
    public static final a f141117a = new a(null);

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public static final AbstractC38240t f141118b;

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public static final C38249x0 f141119c;

    /* renamed from: d */
    @InterfaceC38922g
    @NotNull
    public static final AbstractC38240t f141120d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @InterfaceC38925j(name = C40592d.f148095f)
        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final AbstractC38240t m157815a(@NotNull FileSystem fileSystem) {
            C35645f0.m144276p(fileSystem, "<this>");
            return new C38229n0(fileSystem);
        }
    }

    @Nullable
    /* renamed from: E */
    public abstract C38238s mo157189E(@NotNull C38249x0 c38249x0) throws IOException;

    @NotNull
    /* renamed from: F */
    public abstract AbstractC38236r mo157190F(@NotNull C38249x0 c38249x0) throws IOException;

    @NotNull
    /* renamed from: H */
    public abstract AbstractC38236r mo157191H(@NotNull C38249x0 c38249x0, boolean z11, boolean z12) throws IOException;

    @NotNull
    /* renamed from: K */
    public abstract InterfaceC38192e1 mo157192K(@NotNull C38249x0 c38249x0, boolean z11) throws IOException;

    @NotNull
    /* renamed from: M */
    public abstract InterfaceC38198g1 mo157193M(@NotNull C38249x0 c38249x0) throws IOException;

    @NotNull
    /* renamed from: e */
    public abstract InterfaceC38192e1 mo157197e(@NotNull C38249x0 c38249x0, boolean z11) throws IOException;

    /* renamed from: g */
    public abstract void mo157198g(@NotNull C38249x0 c38249x0, @NotNull C38249x0 c38249x02) throws IOException;

    @NotNull
    /* renamed from: h */
    public abstract C38249x0 mo157199h(@NotNull C38249x0 c38249x0) throws IOException;

    /* renamed from: n */
    public abstract void mo157200n(@NotNull C38249x0 c38249x0, boolean z11) throws IOException;

    /* renamed from: p */
    public abstract void mo157201p(@NotNull C38249x0 c38249x0, @NotNull C38249x0 c38249x02) throws IOException;

    /* renamed from: r */
    public abstract void mo157202r(@NotNull C38249x0 c38249x0, boolean z11) throws IOException;

    @NotNull
    /* renamed from: y */
    public abstract List<C38249x0> mo157203y(@NotNull C38249x0 c38249x0) throws IOException;

    @Nullable
    /* renamed from: z */
    public abstract List<C38249x0> mo157204z(@NotNull C38249x0 c38249x0);

    static {
        AbstractC38240t c38191e0;
        try {
            Class.forName("java.nio.file.Files");
            c38191e0 = new C38237r0();
        } catch (ClassNotFoundException unused) {
            c38191e0 = new C38191e0();
        }
        f141118b = c38191e0;
        C38249x0.a aVar = C38249x0.f141133b;
        String property = System.getProperty("java.io.tmpdir");
        C35645f0.m144275o(property, "getProperty(...)");
        f141119c = C38249x0.a.m157889h(aVar, property, false, 1, null);
        ClassLoader classLoader = ResourceFileSystem.class.getClassLoader();
        C35645f0.m144275o(classLoader, "getClassLoader(...)");
        f141120d = new ResourceFileSystem(classLoader, false, null, 4, null);
    }

    /* renamed from: C */
    public static /* synthetic */ InterfaceC36625m m157790C(AbstractC38240t abstractC38240t, C38249x0 c38249x0, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return abstractC38240t.mo157188B(c38249x0, z11);
    }

    /* renamed from: I */
    public static /* synthetic */ AbstractC38236r m157791I(AbstractC38240t abstractC38240t, C38249x0 c38249x0, boolean z11, boolean z12, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        return abstractC38240t.mo157191H(c38249x0, z11, z12);
    }

    /* renamed from: L */
    public static /* synthetic */ InterfaceC38192e1 m157792L(AbstractC38240t abstractC38240t, C38249x0 c38249x0, boolean z11, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return abstractC38240t.mo157192K(c38249x0, z11);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m157793c(AbstractC38240t abstractC38240t, C38249x0 file, boolean z11, InterfaceC39210l writerAction, int i11, Object obj) throws Throwable {
        Object objInvoke;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        C35645f0.m144276p(file, "file");
        C35645f0.m144276p(writerAction, "writerAction");
        InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(abstractC38240t.mo157192K(file, z11));
        Throwable th2 = null;
        try {
            objInvoke = writerAction.invoke(interfaceC38226mM157769d);
            C35639c0.m144233d(1);
            if (interfaceC38226mM157769d != null) {
                try {
                    interfaceC38226mM157769d.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            C35639c0.m144232c(1);
        } catch (Throwable th4) {
            C35639c0.m144233d(1);
            if (interfaceC38226mM157769d != null) {
                try {
                    interfaceC38226mM157769d.close();
                } catch (Throwable th5) {
                    C36585s.m149258a(th4, th5);
                }
            }
            C35639c0.m144232c(1);
            objInvoke = null;
            th2 = th4;
        }
        if (th2 != null) {
            throw th2;
        }
        C35645f0.m144273m(objInvoke);
        return objInvoke;
    }

    /* renamed from: f */
    public static /* synthetic */ InterfaceC38192e1 m157794f(AbstractC38240t abstractC38240t, C38249x0 c38249x0, boolean z11, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return abstractC38240t.mo157197e(c38249x0, z11);
    }

    /* renamed from: l */
    public static /* synthetic */ void m157795l(AbstractC38240t abstractC38240t, C38249x0 c38249x0, boolean z11, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        abstractC38240t.m157809k(c38249x0, z11);
    }

    /* renamed from: o */
    public static /* synthetic */ void m157796o(AbstractC38240t abstractC38240t, C38249x0 c38249x0, boolean z11, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        abstractC38240t.mo157200n(c38249x0, z11);
    }

    /* renamed from: s */
    public static /* synthetic */ void m157797s(AbstractC38240t abstractC38240t, C38249x0 c38249x0, boolean z11, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        abstractC38240t.mo157202r(c38249x0, z11);
    }

    /* renamed from: v */
    public static /* synthetic */ void m157798v(AbstractC38240t abstractC38240t, C38249x0 c38249x0, boolean z11, int i11, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        abstractC38240t.m157813u(c38249x0, z11);
    }

    @InterfaceC38925j(name = C40592d.f148095f)
    @InterfaceC38930o
    @NotNull
    /* renamed from: x */
    public static final AbstractC38240t m157799x(@NotNull FileSystem fileSystem) {
        return f141117a.m157815a(fileSystem);
    }

    @NotNull
    /* renamed from: A */
    public final InterfaceC36625m<C38249x0> m157800A(@NotNull C38249x0 dir) {
        C35645f0.m144276p(dir, "dir");
        return mo157188B(dir, false);
    }

    @NotNull
    /* renamed from: B */
    public InterfaceC36625m<C38249x0> mo157188B(@NotNull C38249x0 dir, boolean z11) {
        C35645f0.m144276p(dir, "dir");
        return okio.internal.FileSystem.m157340f(this, dir, z11);
    }

    @NotNull
    /* renamed from: D */
    public final C38238s m157801D(@NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(path, "path");
        return okio.internal.FileSystem.m157341g(this, path);
    }

    @NotNull
    /* renamed from: G */
    public final AbstractC38236r m157802G(@NotNull C38249x0 file) throws IOException {
        C35645f0.m144276p(file, "file");
        return mo157191H(file, false, false);
    }

    @NotNull
    /* renamed from: J */
    public final InterfaceC38192e1 m157803J(@NotNull C38249x0 file) throws IOException {
        C35645f0.m144276p(file, "file");
        return mo157192K(file, false);
    }

    @InterfaceC38925j(name = "-read")
    /* renamed from: a */
    public final <T> T m157804a(@NotNull C38249x0 file, @NotNull InterfaceC39210l<? super BufferedSource, ? extends T> readerAction) throws Throwable {
        T tInvoke;
        C35645f0.m144276p(file, "file");
        C35645f0.m144276p(readerAction, "readerAction");
        BufferedSource bufferedSourceM157770e = C38239s0.m157770e(mo157193M(file));
        Throwable th2 = null;
        try {
            tInvoke = readerAction.invoke(bufferedSourceM157770e);
            C35639c0.m144233d(1);
            if (bufferedSourceM157770e != null) {
                try {
                    bufferedSourceM157770e.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            C35639c0.m144232c(1);
        } catch (Throwable th4) {
            C35639c0.m144233d(1);
            if (bufferedSourceM157770e != null) {
                try {
                    bufferedSourceM157770e.close();
                } catch (Throwable th5) {
                    C36585s.m149258a(th4, th5);
                }
            }
            C35639c0.m144232c(1);
            th2 = th4;
            tInvoke = null;
        }
        if (th2 != null) {
            throw th2;
        }
        C35645f0.m144273m(tInvoke);
        return tInvoke;
    }

    @InterfaceC38925j(name = "-write")
    /* renamed from: b */
    public final <T> T m157805b(@NotNull C38249x0 file, boolean z11, @NotNull InterfaceC39210l<? super InterfaceC38226m, ? extends T> writerAction) throws Throwable {
        T tInvoke;
        C35645f0.m144276p(file, "file");
        C35645f0.m144276p(writerAction, "writerAction");
        InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(mo157192K(file, z11));
        Throwable th2 = null;
        try {
            tInvoke = writerAction.invoke(interfaceC38226mM157769d);
            C35639c0.m144233d(1);
            if (interfaceC38226mM157769d != null) {
                try {
                    interfaceC38226mM157769d.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            C35639c0.m144232c(1);
        } catch (Throwable th4) {
            C35639c0.m144233d(1);
            if (interfaceC38226mM157769d != null) {
                try {
                    interfaceC38226mM157769d.close();
                } catch (Throwable th5) {
                    C36585s.m149258a(th4, th5);
                }
            }
            C35639c0.m144232c(1);
            th2 = th4;
            tInvoke = null;
        }
        if (th2 != null) {
            throw th2;
        }
        C35645f0.m144273m(tInvoke);
        return tInvoke;
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC38192e1 m157806d(@NotNull C38249x0 file) throws IOException {
        C35645f0.m144276p(file, "file");
        return mo157197e(file, false);
    }

    /* renamed from: i */
    public void m157807i(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        okio.internal.FileSystem.m157336b(this, source, target);
    }

    /* renamed from: j */
    public final void m157808j(@NotNull C38249x0 dir) throws IOException {
        C35645f0.m144276p(dir, "dir");
        m157809k(dir, false);
    }

    /* renamed from: k */
    public final void m157809k(@NotNull C38249x0 dir, boolean z11) throws IOException {
        C35645f0.m144276p(dir, "dir");
        okio.internal.FileSystem.m157337c(this, dir, z11);
    }

    /* renamed from: m */
    public final void m157810m(@NotNull C38249x0 dir) throws IOException {
        C35645f0.m144276p(dir, "dir");
        mo157200n(dir, false);
    }

    /* renamed from: q */
    public final void m157811q(@NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(path, "path");
        mo157202r(path, false);
    }

    /* renamed from: t */
    public final void m157812t(@NotNull C38249x0 fileOrDirectory) throws IOException {
        C35645f0.m144276p(fileOrDirectory, "fileOrDirectory");
        m157813u(fileOrDirectory, false);
    }

    /* renamed from: u */
    public void m157813u(@NotNull C38249x0 fileOrDirectory, boolean z11) throws IOException {
        C35645f0.m144276p(fileOrDirectory, "fileOrDirectory");
        okio.internal.FileSystem.m157338d(this, fileOrDirectory, z11);
    }

    /* renamed from: w */
    public final boolean m157814w(@NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(path, "path");
        return okio.internal.FileSystem.m157339e(this, path);
    }
}
