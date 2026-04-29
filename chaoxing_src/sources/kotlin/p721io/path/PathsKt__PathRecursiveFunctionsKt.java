package kotlin.p721io.path;

import com.alibaba.android.arouter.utils.C3734b;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.InterfaceC35332b1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35675u0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPathRecursiveFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,532:1\n378#1,2:536\n386#1:538\n386#1:539\n380#1,4:540\n378#1,2:544\n386#1:546\n380#1,4:547\n386#1:551\n378#1,6:552\n378#1,2:558\n386#1:560\n380#1,4:561\n1#2:533\n1869#3,2:534\n*S KotlinDebug\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n*L\n394#1:536,2\n409#1:538\n412#1:539\n394#1:540,4\n420#1:544,2\n421#1:546\n420#1:547,4\n432#1:551\n440#1:552,6\n463#1:558,2\n464#1:560\n463#1:561,4\n314#1:534,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class PathsKt__PathRecursiveFunctionsKt extends C35599t0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$b */
    public static final class C35511b implements InterfaceC39215q {

        /* renamed from: a */
        public static final C35511b f133586a = new C35511b();

        /* renamed from: a */
        public final Void m143941a(Path path, Path path2, Exception exception) throws Exception {
            C35645f0.m144276p(path, "<unused var>");
            C35645f0.m144276p(path2, "<unused var>");
            C35645f0.m144276p(exception, "exception");
            throw exception;
        }

        @Override // q50.InterfaceC39215q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m143941a(C35543g.m143972a(obj), C35543g.m143972a(obj2), (Exception) obj3);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$c */
    public static final class C35512c implements InterfaceC39215q {

        /* renamed from: a */
        public static final C35512c f133587a = new C35512c();

        /* renamed from: a */
        public final Void m143942a(Path path, Path path2, Exception exception) throws Exception {
            C35645f0.m144276p(path, "<unused var>");
            C35645f0.m144276p(path2, "<unused var>");
            C35645f0.m144276p(exception, "exception");
            throw exception;
        }

        @Override // q50.InterfaceC39215q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m143942a(C35543g.m143972a(obj), C35543g.m143972a(obj2), (Exception) obj3);
        }
    }

    /* renamed from: f0 */
    public static final void m143933f0(SecureDirectoryStream<Path> secureDirectoryStream, Path path, C35586q c35586q) throws IOException {
        SecureDirectoryStream secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (Exception e11) {
                c35586q.m144101a(e11);
                return;
            }
        } catch (NoSuchFileException unused) {
            secureDirectoryStreamNewDirectoryStream = null;
        }
        if (secureDirectoryStreamNewDirectoryStream == null) {
            return;
        }
        try {
            SecureDirectoryStream secureDirectoryStreamM144099a = C35584p1.m144099a(secureDirectoryStreamNewDirectoryStream);
            Iterator it = secureDirectoryStreamM144099a.iterator();
            C35645f0.m144275o(it, "iterator(...)");
            while (it.hasNext()) {
                Path fileName = C35543g.m143972a(it.next()).getFileName();
                C35645f0.m144275o(fileName, "getFileName(...)");
                m143934g0(secureDirectoryStreamM144099a, fileName, c35586q.m144105e(), c35586q);
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(secureDirectoryStreamNewDirectoryStream, null);
        } finally {
        }
    }

    /* renamed from: h0 */
    public static final void m143935h0(Path path, C35586q c35586q) throws IOException {
        DirectoryStream directoryStreamNewDirectoryStream;
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (Exception e11) {
                c35586q.m144101a(e11);
                return;
            }
        } catch (NoSuchFileException unused) {
            directoryStreamNewDirectoryStream = null;
        }
        if (directoryStreamNewDirectoryStream == null) {
            return;
        }
        try {
            Iterator it = C35576n1.m144091a(directoryStreamNewDirectoryStream).iterator();
            C35645f0.m144275o(it, "iterator(...)");
            while (it.hasNext()) {
                Path pathM143972a = C35543g.m143972a(it.next());
                C35645f0.m144273m(pathM143972a);
                m143936i0(pathM143972a, path, c35586q);
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35493b.m143717a(directoryStreamNewDirectoryStream, null);
        } finally {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$a */
    public static final /* synthetic */ class C35510a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133584a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f133585b;

        static {
            int[] iArr = new int[CopyActionResult.values().length];
            try {
                iArr[CopyActionResult.CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CopyActionResult.TERMINATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CopyActionResult.SKIP_SUBTREE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133584a = iArr;
            int[] iArr2 = new int[OnErrorResult.values().length];
            try {
                iArr2[OnErrorResult.TERMINATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OnErrorResult.SKIP_SUBTREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f133585b = iArr2;
        }
    }

    /* renamed from: O */
    public static final void m143916O(@NotNull Path path) throws IllegalFileNameException {
        C35645f0.m144276p(path, "<this>");
        String strM144032d1 = C35557i3.m144032d1(path);
        int iHashCode = strM144032d1.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !strM144032d1.equals("./")) {
                                return;
                            }
                        } else if (!strM144032d1.equals("..")) {
                            return;
                        }
                    } else if (!strM144032d1.equals("..\\")) {
                        return;
                    }
                } else if (!strM144032d1.equals("../")) {
                    return;
                }
            } else if (!strM144032d1.equals(".\\")) {
                return;
            }
        } else if (!strM144032d1.equals(C3734b.f7400h)) {
            return;
        }
        throw new IllegalFileNameException(path);
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35590r
    @NotNull
    /* renamed from: R */
    public static final Path m143919R(@NotNull final Path path, @NotNull final Path target, @NotNull final InterfaceC39215q<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> onError, boolean z11, @NotNull final InterfaceC39215q<? super InterfaceC35513a, ? super Path, ? super Path, ? extends CopyActionResult> copyAction) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        C35645f0.m144276p(onError, "onError");
        C35645f0.m144276p(copyAction, "copyAction");
        LinkOption[] linkOptionArrM144171a = C35614x.f133616a.m144171a(z11);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrM144171a, linkOptionArrM144171a.length);
        if (!Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            C35568l1.m144083a();
            throw C35560j1.m144076a(path.toString(), target.toString(), "The source file doesn't exist.");
        }
        boolean zStartsWith = false;
        if (Files.exists(path, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && (z11 || !Files.isSymbolicLink(path))) {
            boolean z12 = Files.exists(target, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && !Files.isSymbolicLink(target);
            if (!z12 || !Files.isSameFile(path, target)) {
                if (C35645f0.m144267g(path.getFileSystem(), target.getFileSystem())) {
                    if (z12) {
                        zStartsWith = target.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]));
                    } else {
                        Path parent = target.getParent();
                        if (parent != null && Files.exists(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && parent.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]))) {
                            zStartsWith = true;
                        }
                    }
                }
                if (zStartsWith) {
                    C35582p.m144097a();
                    throw C35564k1.m144079a(path.toString(), target.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
                }
            }
        }
        final Path pathNormalize = target.normalize();
        final ArrayList arrayList = new ArrayList();
        C35557i3.m144015O1(path, 0, z11, new InterfaceC39210l() { // from class: kotlin.io.path.w1
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return PathsKt__PathRecursiveFunctionsKt.m143928a0(arrayList, copyAction, path, target, pathNormalize, onError, (InterfaceC35594s) obj);
            }
        }, 1, null);
        return target;
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35590r
    @NotNull
    /* renamed from: S */
    public static final Path m143920S(@NotNull Path path, @NotNull Path target, @NotNull InterfaceC39215q<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> onError, final boolean z11, boolean z12) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        C35645f0.m144276p(onError, "onError");
        return z12 ? m143919R(path, target, onError, z11, new InterfaceC39215q() { // from class: kotlin.io.path.v1
            @Override // q50.InterfaceC39215q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PathsKt__PathRecursiveFunctionsKt.m143926Y(z11, (InterfaceC35513a) obj, (Path) obj2, (Path) obj3);
            }
        }) : m143922U(path, target, onError, z11, null, 8, null);
    }

    /* renamed from: U */
    public static /* synthetic */ Path m143922U(Path path, Path path2, InterfaceC39215q interfaceC39215q, final boolean z11, InterfaceC39215q interfaceC39215q2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC39215q = C35512c.f133587a;
        }
        if ((i11 & 8) != 0) {
            interfaceC39215q2 = new InterfaceC39215q() { // from class: kotlin.io.path.u1
                @Override // q50.InterfaceC39215q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return PathsKt__PathRecursiveFunctionsKt.m143927Z(z11, (InterfaceC35513a) obj2, (Path) obj3, (Path) obj4);
                }
            };
        }
        return m143919R(path, path2, interfaceC39215q, z11, interfaceC39215q2);
    }

    /* renamed from: V */
    public static /* synthetic */ Path m143923V(Path path, Path path2, InterfaceC39215q interfaceC39215q, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC39215q = C35511b.f133586a;
        }
        return m143920S(path, path2, interfaceC39215q, z11, z12);
    }

    /* renamed from: Y */
    public static final CopyActionResult m143926Y(boolean z11, InterfaceC35513a copyToRecursively, Path src, Path dst) throws IOException {
        C35645f0.m144276p(copyToRecursively, "$this$copyToRecursively");
        C35645f0.m144276p(src, "src");
        C35645f0.m144276p(dst, "dst");
        LinkOption[] linkOptionArrM144171a = C35614x.f133616a.m144171a(z11);
        boolean zIsDirectory = Files.isDirectory(dst, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrM144171a, linkOptionArrM144171a.length);
        if (!Files.isDirectory(src, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !zIsDirectory) {
            if (zIsDirectory) {
                m143931d0(dst);
            }
            C35675u0 c35675u0 = new C35675u0(2);
            c35675u0.m144438b(linkOptionArrM144171a);
            c35675u0.m144437a(StandardCopyOption.REPLACE_EXISTING);
            CopyOption[] copyOptionArr = (CopyOption[]) c35675u0.m144440d(new CopyOption[c35675u0.m144439c()]);
            C35645f0.m144275o(Files.copy(src, dst, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
        }
        return CopyActionResult.CONTINUE;
    }

    /* renamed from: Z */
    public static final CopyActionResult m143927Z(boolean z11, InterfaceC35513a interfaceC35513a, Path src, Path dst) {
        C35645f0.m144276p(interfaceC35513a, "<this>");
        C35645f0.m144276p(src, "src");
        C35645f0.m144276p(dst, "dst");
        return interfaceC35513a.mo143943a(src, dst, z11);
    }

    /* renamed from: a0 */
    public static final C35487h2 m143928a0(final ArrayList arrayList, final InterfaceC39215q interfaceC39215q, final Path path, final Path path2, final Path path3, final InterfaceC39215q interfaceC39215q2, InterfaceC35594s visitFileTree) {
        C35645f0.m144276p(visitFileTree, "$this$visitFileTree");
        visitFileTree.mo144116c(new InterfaceC39214p() { // from class: kotlin.io.path.x1
            @Override // q50.InterfaceC39214p
            public final Object invoke(Object obj, Object obj2) {
                return PathsKt__PathRecursiveFunctionsKt.m143929b0(arrayList, interfaceC39215q, path, path2, path3, interfaceC39215q2, (Path) obj, (BasicFileAttributes) obj2);
            }
        });
        visitFileTree.mo144115b(new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2(arrayList, interfaceC39215q, path, path2, path3, interfaceC39215q2));
        visitFileTree.mo144117d(new PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$3(interfaceC39215q2, path, path2, path3));
        visitFileTree.mo144114a(new InterfaceC39214p() { // from class: kotlin.io.path.y1
            @Override // q50.InterfaceC39214p
            public final Object invoke(Object obj, Object obj2) {
                return PathsKt__PathRecursiveFunctionsKt.m143930c0(arrayList, interfaceC39215q2, path, path2, path3, (Path) obj, (IOException) obj2);
            }
        });
        return C35487h2.f133515a;
    }

    /* renamed from: b0 */
    public static final FileVisitResult m143929b0(ArrayList arrayList, InterfaceC39215q interfaceC39215q, Path path, Path path2, Path path3, InterfaceC39215q interfaceC39215q2, Path directory, BasicFileAttributes attributes) {
        C35645f0.m144276p(directory, "directory");
        C35645f0.m144276p(attributes, "attributes");
        FileVisitResult fileVisitResultM143921T = m143921T(arrayList, interfaceC39215q, path, path2, path3, interfaceC39215q2, directory, attributes);
        if (fileVisitResultM143921T == FileVisitResult.CONTINUE) {
            arrayList.add(directory);
        }
        return fileVisitResultM143921T;
    }

    /* renamed from: c0 */
    public static final FileVisitResult m143930c0(ArrayList arrayList, InterfaceC39215q interfaceC39215q, Path path, Path path2, Path path3, Path directory, IOException iOException) {
        C35645f0.m144276p(directory, "directory");
        C35396m0.m142720Q0(arrayList);
        return iOException == null ? FileVisitResult.CONTINUE : m143925X(interfaceC39215q, path, path2, path3, directory, iOException);
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC35590r
    /* renamed from: d0 */
    public static final void m143931d0(@NotNull Path path) throws IOException {
        C35645f0.m144276p(path, "<this>");
        List<Exception> listM143932e0 = m143932e0(path);
        if (listM143932e0.isEmpty()) {
            return;
        }
        FileSystemException fileSystemExceptionM144093a = C35578o.m144093a("Failed to delete one or more files. See suppressed exceptions for details.");
        Iterator<T> it = listM143932e0.iterator();
        while (it.hasNext()) {
            C36585s.m149258a(fileSystemExceptionM144093a, (Exception) it.next());
        }
        throw fileSystemExceptionM144093a;
    }

    /* renamed from: e0 */
    public static final List<Exception> m143932e0(Path path) throws IOException {
        DirectoryStream directoryStreamNewDirectoryStream;
        boolean z11 = false;
        boolean z12 = true;
        C35586q c35586q = new C35586q(0, 1, null);
        Path fileName = path.getFileName();
        if (fileName != null) {
            Path parent = path.getParent();
            if (parent == null) {
                parent = path.getFileSystem().getPath("", new String[0]);
            }
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(parent);
            } catch (Throwable unused) {
                directoryStreamNewDirectoryStream = null;
            }
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    DirectoryStream directoryStreamM144091a = C35576n1.m144091a(directoryStreamNewDirectoryStream);
                    if (C35580o1.m144095a(directoryStreamM144091a)) {
                        c35586q.m144107g(parent);
                        m143934g0(C35584p1.m144099a(directoryStreamM144091a), fileName, null, c35586q);
                    } else {
                        z11 = true;
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C35493b.m143717a(directoryStreamNewDirectoryStream, null);
                    z12 = z11;
                } finally {
                }
            }
        }
        if (z12) {
            m143936i0(path, null, c35586q);
        }
        return c35586q.m144104d();
    }

    /* renamed from: i0 */
    public static final void m143936i0(Path path, Path path2, C35586q c35586q) throws IOException {
        if (path2 != null) {
            try {
                m143916O(path);
                m143917P(path, path2);
            } catch (Exception e11) {
                c35586q.m144101a(e11);
                return;
            }
        }
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            Files.deleteIfExists(path);
            return;
        }
        int iM144106f = c35586q.m144106f();
        m143935h0(path, c35586q);
        if (iM144106f == c35586q.m144106f()) {
            Files.deleteIfExists(path);
        }
    }

    @InterfaceC35590r
    /* renamed from: k0 */
    public static final FileVisitResult m143938k0(CopyActionResult copyActionResult) {
        int i11 = C35510a.f133584a[copyActionResult.ordinal()];
        if (i11 == 1) {
            return FileVisitResult.CONTINUE;
        }
        if (i11 == 2) {
            return FileVisitResult.TERMINATE;
        }
        if (i11 == 3) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @InterfaceC35590r
    /* renamed from: l0 */
    public static final FileVisitResult m143939l0(OnErrorResult onErrorResult) {
        int i11 = C35510a.f133585b[onErrorResult.ordinal()];
        if (i11 == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i11 == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: P */
    public static final void m143917P(Path path, Path path2) throws FileSystemLoopException {
        if (!Files.isSymbolicLink(path) && Files.isSameFile(path, path2)) {
            C35549h0.m143978a();
            throw C35544g0.m143973a(path.toString());
        }
    }

    /* renamed from: Q */
    public static final void m143918Q(C35586q c35586q, InterfaceC39199a<C35487h2> interfaceC39199a) {
        try {
            interfaceC39199a.invoke();
        } catch (Exception e11) {
            c35586q.m144101a(e11);
        }
    }

    /* renamed from: T */
    public static final FileVisitResult m143921T(ArrayList<Path> arrayList, InterfaceC39215q<? super InterfaceC35513a, ? super Path, ? super Path, ? extends CopyActionResult> interfaceC39215q, Path path, Path path2, Path path3, InterfaceC39215q<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> interfaceC39215q2, Path path4, BasicFileAttributes basicFileAttributes) {
        try {
            if (!arrayList.isEmpty()) {
                m143916O(path4);
                Object objM143385u3 = C35411r0.m143385u3(arrayList);
                C35645f0.m144275o(objM143385u3, "last(...)");
                m143917P(path4, C35543g.m143972a(objM143385u3));
            }
            return m143938k0(interfaceC39215q.invoke(C35533e.f133588a, path4, m143924W(path, path2, path3, path4)));
        } catch (Exception e11) {
            return m143925X(interfaceC39215q2, path, path2, path3, path4, e11);
        }
    }

    /* renamed from: W */
    public static final Path m143924W(Path path, Path path2, Path path3, Path path4) throws IllegalFileNameException {
        Path pathResolve = path2.resolve(C35557i3.m143991C1(path4, path).toString());
        if (pathResolve.normalize().startsWith(path3)) {
            C35645f0.m144273m(pathResolve);
            return pathResolve;
        }
        throw new IllegalFileNameException(path4, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
    }

    /* renamed from: X */
    public static final FileVisitResult m143925X(InterfaceC39215q<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> interfaceC39215q, Path path, Path path2, Path path3, Path path4, Exception exc) {
        return m143939l0(interfaceC39215q.invoke(path4, m143924W(path, path2, path3, path4), exc));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038 A[Catch: Exception -> 0x0013, NoSuchFileException -> 0x0041, TRY_LEAVE, TryCatch #0 {NoSuchFileException -> 0x0041, blocks: (B:11:0x0032, B:12:0x0038), top: B:19:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[Catch: Exception -> 0x0013, TRY_LEAVE, TryCatch #1 {Exception -> 0x0013, blocks: (B:4:0x0005, B:7:0x0015, B:9:0x0025, B:11:0x0032, B:12:0x0038), top: B:21:0x0005 }] */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m143934g0(SecureDirectoryStream<Path> secureDirectoryStream, Path path, Path path2, C35586q c35586q) throws IOException {
        c35586q.m144102b(path);
        if (path2 != null) {
            try {
                Path pathM144105e = c35586q.m144105e();
                C35645f0.m144273m(pathM144105e);
                m143916O(pathM144105e);
                m143917P(pathM144105e, path2);
                try {
                    if (m143937j0(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
                        secureDirectoryStream.deleteFile(path);
                        C35487h2 c35487h2 = C35487h2.f133515a;
                    } else {
                        int iM144106f = c35586q.m144106f();
                        m143933f0(secureDirectoryStream, path, c35586q);
                        if (iM144106f == c35586q.m144106f()) {
                            secureDirectoryStream.deleteDirectory(path);
                            C35487h2 c35487h22 = C35487h2.f133515a;
                        }
                    }
                } catch (NoSuchFileException unused) {
                }
            } catch (Exception e11) {
                c35586q.m144101a(e11);
            }
        } else if (m143937j0(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
        }
        c35586q.m144103c(path);
    }

    /* renamed from: j0 */
    public static final boolean m143937j0(SecureDirectoryStream<Path> secureDirectoryStream, Path path, LinkOption... linkOptionArr) {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(C35520b1.m143950a(secureDirectoryStream.getFileAttributeView(path, C35623z0.m144183a(), (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))).readAttributes().isDirectory());
        } catch (NoSuchFileException unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    /* renamed from: m0 */
    public static final <R> R m143940m0(InterfaceC39199a<? extends R> interfaceC39199a) {
        try {
            return interfaceC39199a.invoke();
        } catch (NoSuchFileException unused) {
            return null;
        }
    }
}
