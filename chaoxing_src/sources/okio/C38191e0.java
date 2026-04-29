package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C35393l0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import okio.C38249x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJvmSystemFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmSystemFileSystem.kt\nokio/JvmSystemFileSystem\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,158:1\n11400#2,3:159\n*S KotlinDebug\n*F\n+ 1 JvmSystemFileSystem.kt\nokio/JvmSystemFileSystem\n*L\n77#1:159,3\n*E\n"})
/* renamed from: okio.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38191e0 extends AbstractC38240t {
    @Override // okio.AbstractC38240t
    @Nullable
    /* renamed from: E */
    public C38238s mo157189E(@NotNull C38249x0 path) {
        C35645f0.m144276p(path, "path");
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || file.exists()) {
            return new C38238s(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
        }
        return null;
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: F */
    public AbstractC38236r mo157190F(@NotNull C38249x0 file) {
        C35645f0.m144276p(file, "file");
        return new C38188d0(false, new RandomAccessFile(file.toFile(), "r"));
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: H */
    public AbstractC38236r mo157191H(@NotNull C38249x0 file, boolean z11, boolean z12) throws IOException {
        C35645f0.m144276p(file, "file");
        if (z11 && z12) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        if (z11) {
            m157288O(file);
        }
        if (z12) {
            m157289P(file);
        }
        return new C38188d0(true, new RandomAccessFile(file.toFile(), "rw"));
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: K */
    public InterfaceC38192e1 mo157192K(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        if (z11) {
            m157288O(file);
        }
        return C38241t0.m157832q(file.toFile(), false, 1, null);
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: M */
    public InterfaceC38198g1 mo157193M(@NotNull C38249x0 file) {
        C35645f0.m144276p(file, "file");
        return C38239s0.m157785t(file.toFile());
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: e */
    public InterfaceC38192e1 mo157197e(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        if (z11) {
            m157289P(file);
        }
        return C38239s0.m157780o(file.toFile(), true);
    }

    @Override // okio.AbstractC38240t
    /* renamed from: g */
    public void mo157198g(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        if (source.toFile().renameTo(target.toFile())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: h */
    public C38249x0 mo157199h(@NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(path, "path");
        File canonicalFile = path.toFile().getCanonicalFile();
        if (!canonicalFile.exists()) {
            throw new FileNotFoundException("no such file");
        }
        C38249x0.a aVar = C38249x0.f141133b;
        C35645f0.m144273m(canonicalFile);
        return C38249x0.a.m157888g(aVar, canonicalFile, false, 1, null);
    }

    @Override // okio.AbstractC38240t
    /* renamed from: n */
    public void mo157200n(@NotNull C38249x0 dir, boolean z11) throws IOException {
        C35645f0.m144276p(dir, "dir");
        if (dir.toFile().mkdir()) {
            return;
        }
        C38238s c38238sMo157189E = mo157189E(dir);
        if (c38238sMo157189E == null || !c38238sMo157189E.m157764j()) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (z11) {
            throw new IOException(dir + " already exists.");
        }
    }

    @Override // okio.AbstractC38240t
    /* renamed from: p */
    public void mo157201p(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        throw new IOException("unsupported");
    }

    @Override // okio.AbstractC38240t
    /* renamed from: r */
    public void mo157202r(@NotNull C38249x0 path, boolean z11) throws IOException {
        C35645f0.m144276p(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = path.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            throw new IOException("failed to delete " + path);
        }
        if (z11) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @NotNull
    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // okio.AbstractC38240t
    @NotNull
    /* renamed from: y */
    public List<C38249x0> mo157203y(@NotNull C38249x0 dir) throws IOException {
        C35645f0.m144276p(dir, "dir");
        List<C38249x0> listM157287N = m157287N(dir, true);
        C35645f0.m144273m(listM157287N);
        return listM157287N;
    }

    @Override // okio.AbstractC38240t
    @Nullable
    /* renamed from: z */
    public List<C38249x0> mo157204z(@NotNull C38249x0 dir) {
        C35645f0.m144276p(dir, "dir");
        return m157287N(dir, false);
    }

    /* renamed from: N */
    private final List<C38249x0> m157287N(C38249x0 c38249x0, boolean z11) throws IOException {
        File file = c38249x0.toFile();
        String[] list = file.list();
        if (list == null) {
            if (z11) {
                if (!file.exists()) {
                    throw new FileNotFoundException("no such file: " + c38249x0);
                }
                throw new IOException("failed to list " + c38249x0);
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            C35645f0.m144273m(str);
            arrayList.add(c38249x0.m157883v(str));
        }
        C35393l0.m142675o0(arrayList);
        return arrayList;
    }

    /* renamed from: O */
    public final void m157288O(C38249x0 c38249x0) throws IOException {
        if (!m157814w(c38249x0)) {
            return;
        }
        throw new IOException(c38249x0 + " already exists.");
    }

    /* renamed from: P */
    public final void m157289P(C38249x0 c38249x0) throws IOException {
        if (m157814w(c38249x0)) {
            return;
        }
        throw new IOException(c38249x0 + " doesn't exist.");
    }
}
