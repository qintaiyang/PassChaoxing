package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.C36585s;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import okio.C38249x0;
import okio.internal.C38214h;
import okio.internal.C38215i;
import okio.internal.ZipFilesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nZipFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,175:1\n52#2,5:176\n52#2,21:181\n60#2,10:202\n57#2,2:212\n71#2,2:214\n52#2,21:216\n*S KotlinDebug\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n*L\n102#1:176,5\n103#1:181,21\n102#1:202,10\n102#1:212,2\n102#1:214,2\n132#1:216,21\n*E\n"})
/* renamed from: okio.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38222k1 extends AbstractC38240t {

    /* renamed from: i */
    @NotNull
    public static final a f141068i = new a(null);

    /* renamed from: j */
    @NotNull
    public static final C38249x0 f141069j = C38249x0.a.m157889h(C38249x0.f141133b, "/", false, 1, null);

    /* renamed from: e */
    @NotNull
    public final C38249x0 f141070e;

    /* renamed from: f */
    @NotNull
    public final AbstractC38240t f141071f;

    /* renamed from: g */
    @NotNull
    public final Map<C38249x0, C38215i> f141072g;

    /* renamed from: h */
    @Nullable
    public final String f141073h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: okio.k1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C38249x0 m157633a() {
            return C38222k1.f141069j;
        }
    }

    public C38222k1(@NotNull C38249x0 zipPath, @NotNull AbstractC38240t fileSystem, @NotNull Map<C38249x0, C38215i> entries, @Nullable String str) {
        C35645f0.m144276p(zipPath, "zipPath");
        C35645f0.m144276p(fileSystem, "fileSystem");
        C35645f0.m144276p(entries, "entries");
        this.f141070e = zipPath;
        this.f141071f = fileSystem;
        this.f141072g = entries;
        this.f141073h = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0084 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #4 {all -> 0x007d, blocks: (B:13:0x0054, B:33:0x0084, B:39:0x0090, B:28:0x0079, B:24:0x0073, B:14:0x0060), top: B:58:0x0054, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090 A[Catch: all -> 0x007d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x007d, blocks: (B:13:0x0054, B:33:0x0084, B:39:0x0090, B:28:0x0079, B:24:0x0073, B:14:0x0060), top: B:58:0x0054, inners: #1, #5 }] */
    @Override // okio.AbstractC38240t
    @Nullable
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C38238s mo157189E(@NotNull C38249x0 path) throws Throwable {
        C38238s c38238sM157365i;
        Throwable th2;
        C35645f0.m144276p(path, "path");
        C38215i c38215i = this.f141072g.get(m157632O(path));
        Throwable th3 = null;
        if (c38215i == null) {
            return null;
        }
        C38238s c38238s = new C38238s(!c38215i.m157602j(), c38215i.m157602j(), null, c38215i.m157602j() ? null : Long.valueOf(c38215i.m157601i()), null, c38215i.m157599g(), null, null, 128, null);
        if (c38215i.m157600h() == -1) {
            return c38238s;
        }
        AbstractC38236r abstractC38236rMo157190F = this.f141071f.mo157190F(this.f141070e);
        try {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(abstractC38236rMo157190F.m157740w0(c38215i.m157600h()));
            try {
                c38238sM157365i = ZipFilesKt.m157365i(bufferedSourceM157770e, c38238s);
            } catch (Throwable th4) {
                if (bufferedSourceM157770e != null) {
                    try {
                        bufferedSourceM157770e.close();
                    } catch (Throwable th5) {
                        C36585s.m149258a(th4, th5);
                    }
                }
                th2 = th4;
                c38238sM157365i = null;
            }
            if (bufferedSourceM157770e != null) {
                try {
                    bufferedSourceM157770e.close();
                    th2 = null;
                } catch (Throwable th6) {
                    th2 = th6;
                }
                if (th2 == null) {
                    throw th2;
                }
                C35645f0.m144273m(c38238sM157365i);
                if (abstractC38236rMo157190F != null) {
                    try {
                        abstractC38236rMo157190F.close();
                    } catch (Throwable th7) {
                        th3 = th7;
                    }
                }
            } else {
                th2 = null;
                if (th2 == null) {
                }
            }
        } catch (Throwable th8) {
            if (abstractC38236rMo157190F != null) {
                try {
                    abstractC38236rMo157190F.close();
                } catch (Throwable th9) {
                    C36585s.m149258a(th8, th9);
                }
            }
            c38238sM157365i = null;
            th3 = th8;
        }
        if (th3 != null) {
            throw th3;
        }
        C35645f0.m144273m(c38238sM157365i);
        return c38238sM157365i;
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: F */
    public AbstractC38236r mo157190F(@NotNull C38249x0 file) {
        C35645f0.m144276p(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: H */
    public AbstractC38236r mo157191H(@NotNull C38249x0 file, boolean z11, boolean z12) throws IOException {
        C35645f0.m144276p(file, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: K */
    public InterfaceC38192e1 mo157192K(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: M */
    public InterfaceC38198g1 mo157193M(@NotNull C38249x0 file) throws Throwable {
        BufferedSource bufferedSourceM157770e;
        C35645f0.m144276p(file, "file");
        C38215i c38215i = this.f141072g.get(m157632O(file));
        if (c38215i == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        AbstractC38236r abstractC38236rMo157190F = this.f141071f.mo157190F(this.f141070e);
        Throwable th2 = null;
        try {
            bufferedSourceM157770e = C38239s0.m157770e(abstractC38236rMo157190F.m157740w0(c38215i.m157600h()));
            if (abstractC38236rMo157190F != null) {
                try {
                    abstractC38236rMo157190F.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
        } catch (Throwable th4) {
            if (abstractC38236rMo157190F != null) {
                try {
                    abstractC38236rMo157190F.close();
                } catch (Throwable th5) {
                    C36585s.m149258a(th4, th5);
                }
            }
            bufferedSourceM157770e = null;
            th2 = th4;
        }
        if (th2 != null) {
            throw th2;
        }
        C35645f0.m144273m(bufferedSourceM157770e);
        ZipFilesKt.m157368l(bufferedSourceM157770e);
        return c38215i.m157597e() == 0 ? new C38214h(bufferedSourceM157770e, c38215i.m157601i(), true) : new C38214h(new C38182b0(new C38214h(bufferedSourceM157770e, c38215i.m157596d(), true), new Inflater(true)), c38215i.m157601i(), false);
    }

    /* renamed from: O */
    public final C38249x0 m157632O(C38249x0 c38249x0) {
        return f141069j.m157868A(c38249x0, true);
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: e */
    public InterfaceC38192e1 mo157197e(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC38240t
    /* renamed from: g */
    public void mo157198g(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: h */
    public C38249x0 mo157199h(@NotNull C38249x0 path) throws FileNotFoundException {
        C35645f0.m144276p(path, "path");
        C38249x0 c38249x0M157632O = m157632O(path);
        if (this.f141072g.containsKey(c38249x0M157632O)) {
            return c38249x0M157632O;
        }
        throw new FileNotFoundException(String.valueOf(path));
    }

    @Override // okio.AbstractC38240t
    /* renamed from: n */
    public void mo157200n(@NotNull C38249x0 dir, boolean z11) throws IOException {
        C35645f0.m144276p(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC38240t
    /* renamed from: p */
    public void mo157201p(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC38240t
    /* renamed from: r */
    public void mo157202r(@NotNull C38249x0 path, boolean z11) throws IOException {
        C35645f0.m144276p(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: y */
    public List<C38249x0> mo157203y(@NotNull C38249x0 dir) throws IOException {
        C35645f0.m144276p(dir, "dir");
        List<C38249x0> listM157631P = m157631P(dir, true);
        C35645f0.m144273m(listM157631P);
        return listM157631P;
    }

    @Override // okio.AbstractC38240t
    @Nullable
    /* renamed from: z */
    public List<C38249x0> mo157204z(@NotNull C38249x0 dir) {
        C35645f0.m144276p(dir, "dir");
        return m157631P(dir, false);
    }

    /* renamed from: P */
    private final List<C38249x0> m157631P(C38249x0 c38249x0, boolean z11) throws IOException {
        C38215i c38215i = this.f141072g.get(m157632O(c38249x0));
        if (c38215i == null) {
            if (!z11) {
                return null;
            }
            throw new IOException("not a directory: " + c38249x0);
        }
        return C35411r0.m143288a6(c38215i.m157594b());
    }
}
