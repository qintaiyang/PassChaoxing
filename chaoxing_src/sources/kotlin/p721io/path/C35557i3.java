package kotlin.p721io.path;

import androidx.exifinterface.media.ExifInterface;
import cn.fly.tools.utils.C3529n;
import com.alibaba.android.arouter.utils.C3734b;
import j50.InterfaceC35063f;
import java.io.IOException;
import java.net.URI;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileStore;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36762y0;
import kotlin.InterfaceC36765z0;
import kotlin.KotlinNothingValueException;
import kotlin.collections.C35411r0;
import kotlin.collections.C35421u1;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import kotlin.sequences.InterfaceC36625m;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPathUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathUtils.kt\nkotlin/io/path/PathsKt__PathUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1195:1\n1#2:1196\n1869#3,2:1197\n*S KotlinDebug\n*F\n+ 1 PathUtils.kt\nkotlin/io/path/PathsKt__PathUtilsKt\n*L\n415#1:1197,2\n*E\n"})
/* renamed from: kotlin.io.path.i3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35557i3 extends PathsKt__PathRecursiveFunctionsKt {
    /* renamed from: L1 */
    public static /* synthetic */ Object m144009L1(Path path, String glob, InterfaceC39210l block, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            glob = "*";
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(glob, "glob");
        C35645f0.m144276p(block, "block");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            DirectoryStream directoryStreamM144091a = C35576n1.m144091a(directoryStreamNewDirectoryStream);
            C35645f0.m144273m(directoryStreamM144091a);
            Object objInvoke = block.invoke(C35411r0.m143174E1(directoryStreamM144091a));
            C35639c0.m144233d(1);
            C35493b.m143717a(directoryStreamNewDirectoryStream, null);
            C35639c0.m144232c(1);
            return objInvoke;
        } finally {
        }
    }

    /* renamed from: U0 */
    public static /* synthetic */ void m144023U0(Path path, String glob, InterfaceC39210l action, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            glob = "*";
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(glob, "glob");
        C35645f0.m144276p(action, "action");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            DirectoryStream directoryStreamM144091a = C35576n1.m144091a(directoryStreamNewDirectoryStream);
            C35645f0.m144273m(directoryStreamM144091a);
            Iterator it = directoryStreamM144091a.iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35639c0.m144233d(1);
            C35493b.m143717a(directoryStreamNewDirectoryStream, null);
            C35639c0.m144232c(1);
        } finally {
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: A0 */
    public static final Path m143986A0(String str, FileAttribute<?>... attributes) throws IOException {
        C35645f0.m144276p(attributes, "attributes");
        Path pathCreateTempDirectory = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateTempDirectory, "createTempDirectory(...)");
        return pathCreateTempDirectory;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: A1 */
    public static final Map<String, Object> m143987A1(Path path, String attributes, LinkOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(attributes, "attributes");
        C35645f0.m144276p(options, "options");
        Map<String, Object> attributes2 = Files.readAttributes(path, attributes, (LinkOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(attributes2, "readAttributes(...)");
        return attributes2;
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: B0 */
    public static final Path m143988B0(@Nullable Path path, @Nullable String str, @NotNull FileAttribute<?>... attributes) throws IOException {
        C35645f0.m144276p(attributes, "attributes");
        if (path != null) {
            Path pathCreateTempDirectory = Files.createTempDirectory(path, str, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
            C35645f0.m144275o(pathCreateTempDirectory, "createTempDirectory(...)");
            return pathCreateTempDirectory;
        }
        Path pathCreateTempDirectory2 = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateTempDirectory2, "createTempDirectory(...)");
        return pathCreateTempDirectory2;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: B1 */
    public static final Path m143989B1(Path path) throws IOException {
        C35645f0.m144276p(path, "<this>");
        Path symbolicLink = Files.readSymbolicLink(path);
        C35645f0.m144275o(symbolicLink, "readSymbolicLink(...)");
        return symbolicLink;
    }

    /* renamed from: C0 */
    public static /* synthetic */ Path m143990C0(String str, FileAttribute[] attributes, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            str = null;
        }
        C35645f0.m144276p(attributes, "attributes");
        Path pathCreateTempDirectory = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateTempDirectory, "createTempDirectory(...)");
        return pathCreateTempDirectory;
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: C1 */
    public static final Path m143991C1(@NotNull Path path, @NotNull Path base) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(base, "base");
        try {
            return C35539f0.f133589a.m143968a(path, base);
        } catch (IllegalArgumentException e11) {
            throw new IllegalArgumentException(e11.getMessage() + "\nthis path: " + path + "\nbase path: " + base, e11);
        }
    }

    /* renamed from: D0 */
    public static /* synthetic */ Path m143992D0(Path path, String str, FileAttribute[] fileAttributeArr, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            str = null;
        }
        return m143988B0(path, str, fileAttributeArr);
    }

    @InterfaceC35332b1(version = "1.5")
    @Nullable
    /* renamed from: D1 */
    public static final Path m143993D1(@NotNull Path path, @NotNull Path base) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(base, "base");
        try {
            return C35539f0.f133589a.m143968a(path, base);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: E0 */
    public static final Path m143994E0(String str, String str2, FileAttribute<?>... attributes) throws IOException {
        C35645f0.m144276p(attributes, "attributes");
        Path pathCreateTempFile = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateTempFile, "createTempFile(...)");
        return pathCreateTempFile;
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: E1 */
    public static final Path m143995E1(@NotNull Path path, @NotNull Path base) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(base, "base");
        Path pathM143993D1 = m143993D1(path, base);
        return pathM143993D1 == null ? path : pathM143993D1;
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: F0 */
    public static final Path m143996F0(@Nullable Path path, @Nullable String str, @Nullable String str2, @NotNull FileAttribute<?>... attributes) throws IOException {
        C35645f0.m144276p(attributes, "attributes");
        if (path != null) {
            Path pathCreateTempFile = Files.createTempFile(path, str, str2, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
            C35645f0.m144275o(pathCreateTempFile, "createTempFile(...)");
            return pathCreateTempFile;
        }
        Path pathCreateTempFile2 = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateTempFile2, "createTempFile(...)");
        return pathCreateTempFile2;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: F1 */
    public static final Path m143997F1(Path path, String attribute, Object obj, LinkOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(attribute, "attribute");
        C35645f0.m144276p(options, "options");
        Path attribute2 = Files.setAttribute(path, attribute, obj, (LinkOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(attribute2, "setAttribute(...)");
        return attribute2;
    }

    /* renamed from: G0 */
    public static /* synthetic */ Path m143998G0(String str, String str2, FileAttribute[] attributes, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        C35645f0.m144276p(attributes, "attributes");
        Path pathCreateTempFile = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateTempFile, "createTempFile(...)");
        return pathCreateTempFile;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: G1 */
    public static final Path m143999G1(Path path, FileTime value) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(value, "value");
        Path lastModifiedTime = Files.setLastModifiedTime(path, value);
        C35645f0.m144275o(lastModifiedTime, "setLastModifiedTime(...)");
        return lastModifiedTime;
    }

    /* renamed from: H0 */
    public static /* synthetic */ Path m144000H0(Path path, String str, String str2, FileAttribute[] fileAttributeArr, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        return m143996F0(path, str, str2, fileAttributeArr);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: H1 */
    public static final Path m144001H1(Path path, UserPrincipal value) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(value, "value");
        Path owner = Files.setOwner(path, value);
        C35645f0.m144275o(owner, "setOwner(...)");
        return owner;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: I0 */
    public static final void m144002I0(Path path) throws IOException {
        C35645f0.m144276p(path, "<this>");
        Files.delete(path);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: I1 */
    public static final Path m144003I1(Path path, Set<? extends PosixFilePermission> value) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(value, "value");
        Path posixFilePermissions = Files.setPosixFilePermissions(path, value);
        C35645f0.m144275o(posixFilePermissions, "setPosixFilePermissions(...)");
        return posixFilePermissions;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: J0 */
    public static final boolean m144004J0(Path path) throws IOException {
        C35645f0.m144276p(path, "<this>");
        return Files.deleteIfExists(path);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: J1 */
    public static final Path m144005J1(URI uri) {
        C35645f0.m144276p(uri, "<this>");
        Path path = Paths.get(uri);
        C35645f0.m144275o(path, "get(...)");
        return path;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: K0 */
    public static final Path m144006K0(Path path, String other) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(other, "other");
        Path pathResolve = path.resolve(other);
        C35645f0.m144275o(pathResolve, "resolve(...)");
        return pathResolve;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: K1 */
    public static final <T> T m144007K1(Path path, String glob, InterfaceC39210l<? super InterfaceC36625m<? extends Path>, ? extends T> block) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(glob, "glob");
        C35645f0.m144276p(block, "block");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            DirectoryStream directoryStreamM144091a = C35576n1.m144091a(directoryStreamNewDirectoryStream);
            C35645f0.m144273m(directoryStreamM144091a);
            T tInvoke = block.invoke(C35411r0.m143174E1(directoryStreamM144091a));
            C35639c0.m144233d(1);
            C35493b.m143717a(directoryStreamNewDirectoryStream, null);
            C35639c0.m144232c(1);
            return tInvoke;
        } finally {
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: L0 */
    public static final Path m144008L0(Path path, Path other) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(other, "other");
        Path pathResolve = path.resolve(other);
        C35645f0.m144275o(pathResolve, "resolve(...)");
        return pathResolve;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: M0 */
    public static final boolean m144010M0(Path path, LinkOption... options) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        return Files.exists(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC35689k2(markerClass = {InterfaceC35590r.class})
    /* renamed from: M1 */
    public static final void m144011M1(@NotNull Path path, int i11, boolean z11, @NotNull InterfaceC39210l<? super InterfaceC35594s, C35487h2> builderAction) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(builderAction, "builderAction");
        m144013N1(path, m144021S0(builderAction), i11, z11);
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: N0 */
    public static final Void m144012N0(@NotNull Path path, @NotNull Class<?> attributeViewClass) {
        C35645f0.m144276p(path, "path");
        C35645f0.m144276p(attributeViewClass, "attributeViewClass");
        throw new UnsupportedOperationException("The desired attribute view type " + attributeViewClass + " is not available for the file " + path + '.');
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC35689k2(markerClass = {InterfaceC35590r.class})
    /* renamed from: N1 */
    public static final void m144013N1(@NotNull Path path, @NotNull FileVisitor<Path> visitor, int i11, boolean z11) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(visitor, "visitor");
        Files.walkFileTree(path, z11 ? C35421u1.m143431f(FileVisitOption.FOLLOW_LINKS) : C35424v1.m143436k(), i11, visitor);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: O0 */
    public static final /* synthetic */ <V extends FileAttributeView> V m144014O0(Path path, LinkOption... options) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        C35645f0.m144285y(4, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        FileAttributeView fileAttributeView = Files.getFileAttributeView(path, C35547g3.m143976a(), (LinkOption[]) Arrays.copyOf(options, options.length));
        if (fileAttributeView != null) {
            return (V) C35521b2.m143951a(fileAttributeView);
        }
        C35645f0.m144285y(4, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        m144012N0(path, C35547g3.m143976a());
        throw new KotlinNothingValueException();
    }

    /* renamed from: O1 */
    public static /* synthetic */ void m144015O1(Path path, int i11, boolean z11, InterfaceC39210l interfaceC39210l, int i12, Object obj) throws IOException {
        if ((i12 & 1) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        m144011M1(path, i11, z11, interfaceC39210l);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: P0 */
    public static final /* synthetic */ <V extends FileAttributeView> V m144016P0(Path path, LinkOption... options) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        C35645f0.m144285y(4, ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        return (V) Files.getFileAttributeView(path, C35547g3.m143976a(), (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    /* renamed from: P1 */
    public static /* synthetic */ void m144017P1(Path path, FileVisitor fileVisitor, int i11, boolean z11, int i12, Object obj) throws IOException {
        if ((i12 & 2) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        m144013N1(path, fileVisitor, i11, z11);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: Q0 */
    public static final long m144018Q0(Path path) throws IOException {
        C35645f0.m144276p(path, "<this>");
        return Files.size(path);
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC35689k2(markerClass = {InterfaceC35590r.class})
    @NotNull
    /* renamed from: Q1 */
    public static final InterfaceC36625m<Path> m144019Q1(@NotNull Path path, @NotNull PathWalkOption... options) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        return new PathTreeWalk(path, options);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: R0 */
    public static final FileStore m144020R0(Path path) throws IOException {
        C35645f0.m144276p(path, "<this>");
        FileStore fileStore = Files.getFileStore(path);
        C35645f0.m144275o(fileStore, "getFileStore(...)");
        return fileStore;
    }

    @InterfaceC35332b1(version = "2.1")
    @InterfaceC35689k2(markerClass = {InterfaceC35590r.class})
    @NotNull
    /* renamed from: S0 */
    public static final FileVisitor<Path> m144021S0(@NotNull InterfaceC39210l<? super InterfaceC35594s, C35487h2> builderAction) {
        C35645f0.m144276p(builderAction, "builderAction");
        C35598t c35598t = new C35598t();
        builderAction.invoke(c35598t);
        return c35598t.m144121e();
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: T0 */
    public static final void m144022T0(Path path, String glob, InterfaceC39210l<? super Path, C35487h2> action) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(glob, "glob");
        C35645f0.m144276p(action, "action");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            DirectoryStream directoryStreamM144091a = C35576n1.m144091a(directoryStreamNewDirectoryStream);
            C35645f0.m144273m(directoryStreamM144091a);
            Iterator it = directoryStreamM144091a.iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            C35487h2 c35487h2 = C35487h2.f133515a;
            C35639c0.m144233d(1);
            C35493b.m143717a(directoryStreamNewDirectoryStream, null);
            C35639c0.m144232c(1);
        } finally {
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: V0 */
    public static final Object m144024V0(Path path, String attribute, LinkOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(attribute, "attribute");
        C35645f0.m144276p(options, "options");
        return Files.getAttribute(path, attribute, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @NotNull
    /* renamed from: W0 */
    public static final String m144025W0(@NotNull Path path) {
        String string;
        String strM150121N5;
        C35645f0.m144276p(path, "<this>");
        Path fileName = path.getFileName();
        return (fileName == null || (string = fileName.toString()) == null || (strM150121N5 = C36680l0.m150121N5(string, '.', "")) == null) ? "" : strM150121N5;
    }

    /* renamed from: Y0 */
    public static final String m144027Y0(Path path) {
        C35645f0.m144276p(path, "<this>");
        return m144029a1(path);
    }

    @NotNull
    /* renamed from: a1 */
    public static final String m144029a1(@NotNull Path path) {
        C35645f0.m144276p(path, "<this>");
        String separator = path.getFileSystem().getSeparator();
        if (C35645f0.m144267g(separator, "/")) {
            return path.toString();
        }
        String string = path.toString();
        C35645f0.m144273m(separator);
        return C36670g0.m149948z2(string, separator, "/", false, 4, null);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: c1 */
    public static final FileTime m144031c1(Path path, LinkOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        FileTime lastModifiedTime = Files.getLastModifiedTime(path, (LinkOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(lastModifiedTime, "getLastModifiedTime(...)");
        return lastModifiedTime;
    }

    @NotNull
    /* renamed from: d1 */
    public static final String m144032d1(@NotNull Path path) {
        C35645f0.m144276p(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        return string == null ? "" : string;
    }

    @NotNull
    /* renamed from: f1 */
    public static final String m144034f1(@NotNull Path path) {
        String string;
        String strM150154Y5;
        C35645f0.m144276p(path, "<this>");
        Path fileName = path.getFileName();
        return (fileName == null || (string = fileName.toString()) == null || (strM150154Y5 = C36680l0.m150154Y5(string, C3734b.f7400h, null, 2, null)) == null) ? "" : strM150154Y5;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: h1 */
    public static final UserPrincipal m144036h1(Path path, LinkOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        return Files.getOwner(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    /* renamed from: i1 */
    public static final String m144037i1(Path path) {
        C35645f0.m144276p(path, "<this>");
        return path.toString();
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: k1 */
    public static final Set<PosixFilePermission> m144039k1(Path path, LinkOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(path, (LinkOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(posixFilePermissions, "getPosixFilePermissions(...)");
        return posixFilePermissions;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: l1 */
    public static final boolean m144040l1(Path path, LinkOption... options) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        return Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: m1 */
    public static final boolean m144041m1(Path path) {
        C35645f0.m144276p(path, "<this>");
        return Files.isExecutable(path);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: n0 */
    public static final Path m144042n0(String path) {
        C35645f0.m144276p(path, "path");
        Path path2 = Paths.get(path, new String[0]);
        C35645f0.m144275o(path2, "get(...)");
        return path2;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: n1 */
    public static final boolean m144043n1(Path path) throws IOException {
        C35645f0.m144276p(path, "<this>");
        return Files.isHidden(path);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: o0 */
    public static final Path m144044o0(String base, String... subpaths) {
        C35645f0.m144276p(base, "base");
        C35645f0.m144276p(subpaths, "subpaths");
        Path path = Paths.get(base, (String[]) Arrays.copyOf(subpaths, subpaths.length));
        C35645f0.m144275o(path, "get(...)");
        return path;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: o1 */
    public static final boolean m144045o1(Path path) {
        C35645f0.m144276p(path, "<this>");
        return Files.isReadable(path);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: p0 */
    public static final Path m144046p0(Path path) {
        C35645f0.m144276p(path, "<this>");
        Path absolutePath = path.toAbsolutePath();
        C35645f0.m144275o(absolutePath, "toAbsolutePath(...)");
        return absolutePath;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: p1 */
    public static final boolean m144047p1(Path path, LinkOption... options) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        return Files.isRegularFile(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: q0 */
    public static final String m144048q0(Path path) {
        C35645f0.m144276p(path, "<this>");
        return path.toAbsolutePath().toString();
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: q1 */
    public static final boolean m144049q1(Path path, Path other) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(other, "other");
        return Files.isSameFile(path, other);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: r0 */
    public static final Path m144050r0(Path path, Path target, boolean z11) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        CopyOption[] copyOptionArr = z11 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathCopy = Files.copy(path, target, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C35645f0.m144275o(pathCopy, "copy(...)");
        return pathCopy;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: r1 */
    public static final boolean m144051r1(Path path) {
        C35645f0.m144276p(path, "<this>");
        return Files.isSymbolicLink(path);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: s0 */
    public static final Path m144052s0(Path path, Path target, CopyOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        C35645f0.m144276p(options, "options");
        Path pathCopy = Files.copy(path, target, (CopyOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(pathCopy, "copy(...)");
        return pathCopy;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: s1 */
    public static final boolean m144053s1(Path path) {
        C35645f0.m144276p(path, "<this>");
        return Files.isWritable(path);
    }

    /* renamed from: t0 */
    public static /* synthetic */ Path m144054t0(Path path, Path target, boolean z11, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        CopyOption[] copyOptionArr = z11 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathCopy = Files.copy(path, target, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C35645f0.m144275o(pathCopy, "copy(...)");
        return pathCopy;
    }

    @InterfaceC35332b1(version = "1.5")
    @NotNull
    /* renamed from: t1 */
    public static final List<Path> m144055t1(@NotNull Path path, @NotNull String glob) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(glob, "glob");
        DirectoryStream directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            DirectoryStream directoryStreamM144091a = C35576n1.m144091a(directoryStreamNewDirectoryStream);
            C35645f0.m144273m(directoryStreamM144091a);
            List<Path> listM143288a6 = C35411r0.m143288a6(directoryStreamM144091a);
            C35493b.m143717a(directoryStreamNewDirectoryStream, null);
            return listM143288a6;
        } finally {
        }
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: u0 */
    public static final Path m144056u0(Path path, FileAttribute<?>... attributes) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(attributes, "attributes");
        Path pathCreateDirectories = Files.createDirectories(path, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateDirectories, "createDirectories(...)");
        return pathCreateDirectories;
    }

    /* renamed from: u1 */
    public static /* synthetic */ List m144057u1(Path path, String str, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            str = "*";
        }
        return m144055t1(path, str);
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: v0 */
    public static final Path m144058v0(Path path, FileAttribute<?>... attributes) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(attributes, "attributes");
        Path pathCreateDirectory = Files.createDirectory(path, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateDirectory, "createDirectory(...)");
        return pathCreateDirectory;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: v1 */
    public static final Path m144059v1(Path path, Path target, boolean z11) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        CopyOption[] copyOptionArr = z11 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathMove = Files.move(path, target, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C35645f0.m144275o(pathMove, "move(...)");
        return pathMove;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: w0 */
    public static final Path m144060w0(Path path, FileAttribute<?>... attributes) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(attributes, "attributes");
        Path pathCreateFile = Files.createFile(path, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateFile, "createFile(...)");
        return pathCreateFile;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: w1 */
    public static final Path m144061w1(Path path, Path target, CopyOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        C35645f0.m144276p(options, "options");
        Path pathMove = Files.move(path, target, (CopyOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(pathMove, "move(...)");
        return pathMove;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: x0 */
    public static final Path m144062x0(Path path, Path target) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        Path pathCreateLink = Files.createLink(path, target);
        C35645f0.m144275o(pathCreateLink, "createLink(...)");
        return pathCreateLink;
    }

    /* renamed from: x1 */
    public static /* synthetic */ Path m144063x1(Path path, Path target, boolean z11, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        CopyOption[] copyOptionArr = z11 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathMove = Files.move(path, target, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        C35645f0.m144275o(pathMove, "move(...)");
        return pathMove;
    }

    @InterfaceC35332b1(version = "1.9")
    @NotNull
    /* renamed from: y0 */
    public static final Path m144064y0(@NotNull Path path, @NotNull FileAttribute<?>... attributes) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(attributes, "attributes");
        Path parent = path.getParent();
        if (parent != null && !Files.isDirectory(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
            try {
                FileAttribute[] fileAttributeArr = (FileAttribute[]) Arrays.copyOf(attributes, attributes.length);
                C35645f0.m144275o(Files.createDirectories(parent, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length)), "createDirectories(...)");
                return path;
            } catch (FileAlreadyExistsException e11) {
                if (!Files.isDirectory(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                    throw e11;
                }
            }
        }
        return path;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: y1 */
    public static final boolean m144065y1(Path path, LinkOption... options) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        return Files.notExists(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: z0 */
    public static final Path m144066z0(Path path, Path target, FileAttribute<?>... attributes) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        C35645f0.m144276p(attributes, "attributes");
        Path pathCreateSymbolicLink = Files.createSymbolicLink(path, target, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        C35645f0.m144275o(pathCreateSymbolicLink, "createSymbolicLink(...)");
        return pathCreateSymbolicLink;
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: z1 */
    public static final /* synthetic */ <A extends BasicFileAttributes> A m144067z1(Path path, LinkOption... options) throws IOException {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(options, "options");
        C35645f0.m144285y(4, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) C3529n.m8336a(), (LinkOption[]) Arrays.copyOf(options, options.length));
        C35645f0.m144275o(attributes, "readAttributes(...)");
        return (A) C35624z1.m144184a(attributes);
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: X0 */
    public static /* synthetic */ void m144026X0(Path path) {
    }

    @InterfaceC35332b1(version = "1.4")
    @InterfaceC35590r
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Use invariantSeparatorsPathString property instead.", replaceWith = @InterfaceC36765z0(expression = "invariantSeparatorsPathString", imports = {}))
    @InterfaceC35063f
    /* renamed from: Z0 */
    public static /* synthetic */ void m144028Z0(Path path) {
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: b1 */
    public static /* synthetic */ void m144030b1(Path path) {
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: e1 */
    public static /* synthetic */ void m144033e1(Path path) {
    }

    @InterfaceC35332b1(version = "1.5")
    /* renamed from: g1 */
    public static /* synthetic */ void m144035g1(Path path) {
    }

    @InterfaceC35332b1(version = "1.5")
    @InterfaceC35063f
    /* renamed from: j1 */
    public static /* synthetic */ void m144038j1(Path path) {
    }
}
