package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.nio.file.CopyOption;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35378g0;
import kotlin.collections.C35393l0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.path.C35543g;
import kotlin.p721io.path.C35557i3;
import okio.C38249x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nNioFileSystemWrappingFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NioFileSystemWrappingFileSystem.kt\nokio/NioFileSystemWrappingFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,192:1\n1620#2,3:193\n1#3:196\n37#4,2:197\n37#4,2:199\n37#4,2:201\n*S KotlinDebug\n*F\n+ 1 NioFileSystemWrappingFileSystem.kt\nokio/NioFileSystemWrappingFileSystem\n*L\n77#1:193,3\n104#1:197,2\n125#1:199,2\n138#1:201,2\n*E\n"})
/* renamed from: okio.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38229n0 extends C38237r0 {

    /* renamed from: e */
    @NotNull
    public final FileSystem f141089e;

    public C38229n0(@NotNull FileSystem nioFileSystem) {
        C35645f0.m144276p(nioFileSystem, "nioFileSystem");
        this.f141089e = nioFileSystem;
    }

    @Override // okio.C38237r0, okio.C38191e0, okio.AbstractC38240t
    @Nullable
    /* renamed from: E */
    public C38238s mo157189E(@NotNull C38249x0 path) {
        C35645f0.m144276p(path, "path");
        return m157753Q(m157710S(path));
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    @NotNull
    /* renamed from: F */
    public AbstractC38236r mo157190F(@NotNull C38249x0 file) throws IOException {
        C35645f0.m144276p(file, "file");
        try {
            FileChannel fileChannelOpen = FileChannel.open(m157710S(file), StandardOpenOption.READ);
            C35645f0.m144273m(fileChannelOpen);
            return new C38194f0(false, fileChannelOpen);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + file);
        }
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    @NotNull
    /* renamed from: H */
    public AbstractC38236r mo157191H(@NotNull C38249x0 file, boolean z11, boolean z12) throws IOException {
        C35645f0.m144276p(file, "file");
        if (z11 && z12) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        List listM142515j = C35378g0.m142515j();
        listM142515j.add(StandardOpenOption.READ);
        listM142515j.add(StandardOpenOption.WRITE);
        if (z11) {
            listM142515j.add(StandardOpenOption.CREATE_NEW);
        } else if (!z12) {
            listM142515j.add(StandardOpenOption.CREATE);
        }
        List listM142507b = C35378g0.m142507b(listM142515j);
        try {
            Path pathM157710S = m157710S(file);
            StandardOpenOption[] standardOpenOptionArr = (StandardOpenOption[]) listM142507b.toArray(new StandardOpenOption[0]);
            FileChannel fileChannelOpen = FileChannel.open(pathM157710S, (OpenOption[]) Arrays.copyOf(standardOpenOptionArr, standardOpenOptionArr.length));
            C35645f0.m144273m(fileChannelOpen);
            return new C38194f0(true, fileChannelOpen);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + file);
        }
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    @NotNull
    /* renamed from: K */
    public InterfaceC38192e1 mo157192K(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        List listM142515j = C35378g0.m142515j();
        if (z11) {
            listM142515j.add(StandardOpenOption.CREATE_NEW);
        }
        List listM142507b = C35378g0.m142507b(listM142515j);
        try {
            Path pathM157710S = m157710S(file);
            StandardOpenOption[] standardOpenOptionArr = (StandardOpenOption[]) listM142507b.toArray(new StandardOpenOption[0]);
            OpenOption[] openOptionArr = (OpenOption[]) Arrays.copyOf(standardOpenOptionArr, standardOpenOptionArr.length);
            OutputStream outputStreamNewOutputStream = Files.newOutputStream(pathM157710S, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
            C35645f0.m144275o(outputStreamNewOutputStream, "newOutputStream(this, *options)");
            return C38239s0.m157781p(outputStreamNewOutputStream);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + file);
        }
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    @NotNull
    /* renamed from: M */
    public InterfaceC38198g1 mo157193M(@NotNull C38249x0 file) throws IOException {
        C35645f0.m144276p(file, "file");
        try {
            InputStream inputStreamNewInputStream = Files.newInputStream(m157710S(file), (OpenOption[]) Arrays.copyOf(new OpenOption[0], 0));
            C35645f0.m144275o(inputStreamNewInputStream, "newInputStream(this, *options)");
            return C38239s0.m157786u(inputStreamNewInputStream);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + file);
        }
    }

    /* renamed from: S */
    public final Path m157710S(C38249x0 c38249x0) {
        Path path = this.f141089e.getPath(c38249x0.toString(), new String[0]);
        C35645f0.m144275o(path, "getPath(...)");
        return path;
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    @NotNull
    /* renamed from: e */
    public InterfaceC38192e1 mo157197e(@NotNull C38249x0 file, boolean z11) throws IOException {
        C35645f0.m144276p(file, "file");
        List listM142515j = C35378g0.m142515j();
        listM142515j.add(StandardOpenOption.APPEND);
        if (!z11) {
            listM142515j.add(StandardOpenOption.CREATE);
        }
        List listM142507b = C35378g0.m142507b(listM142515j);
        Path pathM157710S = m157710S(file);
        StandardOpenOption[] standardOpenOptionArr = (StandardOpenOption[]) listM142507b.toArray(new StandardOpenOption[0]);
        OpenOption[] openOptionArr = (OpenOption[]) Arrays.copyOf(standardOpenOptionArr, standardOpenOptionArr.length);
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(pathM157710S, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        C35645f0.m144275o(outputStreamNewOutputStream, "newOutputStream(this, *options)");
        return C38239s0.m157781p(outputStreamNewOutputStream);
    }

    @Override // okio.C38237r0, okio.C38191e0, okio.AbstractC38240t
    /* renamed from: g */
    public void mo157198g(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        try {
            C35645f0.m144275o(Files.move(m157710S(source), m157710S(target), (CopyOption[]) Arrays.copyOf(new CopyOption[]{StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING}, 2)), "move(this, target, *options)");
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e11) {
            throw new FileNotFoundException(e11.getMessage());
        }
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    @NotNull
    /* renamed from: h */
    public C38249x0 mo157199h(@NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(path, "path");
        try {
            C38249x0.a aVar = C38249x0.f141133b;
            Path realPath = m157710S(path).toRealPath(new LinkOption[0]);
            C35645f0.m144275o(realPath, "toRealPath(...)");
            return C38249x0.a.m157890i(aVar, realPath, false, 1, null);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // okio.C38191e0, okio.AbstractC38240t
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo157200n(@NotNull C38249x0 dir, boolean z11) throws IOException {
        boolean z12;
        C35645f0.m144276p(dir, "dir");
        C38238s c38238sMo157189E = mo157189E(dir);
        if (c38238sMo157189E != null) {
            z12 = c38238sMo157189E.m157764j();
        }
        if (z12 && z11) {
            throw new IOException(dir + " already exists.");
        }
        try {
            C35645f0.m144275o(Files.createDirectory(m157710S(dir), (FileAttribute[]) Arrays.copyOf(new FileAttribute[0], 0)), "createDirectory(this, *attributes)");
        } catch (IOException e11) {
            if (z12) {
                return;
            }
            throw new IOException("failed to create directory: " + dir, e11);
        }
    }

    @Override // okio.C38237r0, okio.C38191e0, okio.AbstractC38240t
    /* renamed from: p */
    public void mo157201p(@NotNull C38249x0 source, @NotNull C38249x0 target) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        C35645f0.m144275o(Files.createSymbolicLink(m157710S(source), m157710S(target), (FileAttribute[]) Arrays.copyOf(new FileAttribute[0], 0)), "createSymbolicLink(this, target, *attributes)");
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    /* renamed from: r */
    public void mo157202r(@NotNull C38249x0 path, boolean z11) throws IOException {
        C35645f0.m144276p(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        Path pathM157710S = m157710S(path);
        try {
            Files.delete(pathM157710S);
        } catch (NoSuchFileException unused) {
            if (z11) {
                throw new FileNotFoundException("no such file: " + path);
            }
        } catch (IOException unused2) {
            if (Files.exists(pathM157710S, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                throw new IOException("failed to delete " + path);
            }
        }
    }

    @Override // okio.C38237r0, okio.C38191e0
    @NotNull
    public String toString() {
        String strMo144418E = C35661n0.m144339d(this.f141089e.getClass()).mo144418E();
        C35645f0.m144273m(strMo144418E);
        return strMo144418E;
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    @NotNull
    /* renamed from: y */
    public List<C38249x0> mo157203y(@NotNull C38249x0 dir) throws IOException {
        C35645f0.m144276p(dir, "dir");
        List<C38249x0> listM157709N = m157709N(dir, true);
        C35645f0.m144273m(listM157709N);
        return listM157709N;
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    @Nullable
    /* renamed from: z */
    public List<C38249x0> mo157204z(@NotNull C38249x0 dir) {
        C35645f0.m144276p(dir, "dir");
        return m157709N(dir, false);
    }

    /* renamed from: N */
    public final List<C38249x0> m157709N(C38249x0 c38249x0, boolean z11) throws IOException {
        Path pathM157710S = m157710S(c38249x0);
        try {
            List listM144057u1 = C35557i3.m144057u1(pathM157710S, null, 1, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listM144057u1.iterator();
            while (it.hasNext()) {
                arrayList.add(C38249x0.a.m157890i(C38249x0.f141133b, C35543g.m143972a(it.next()), false, 1, null));
            }
            C35393l0.m142675o0(arrayList);
            return arrayList;
        } catch (Exception unused) {
            if (!z11) {
                return null;
            }
            if (!Files.exists(pathM157710S, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                throw new FileNotFoundException("no such file: " + c38249x0);
            }
            throw new IOException("failed to list " + c38249x0);
        }
    }
}
