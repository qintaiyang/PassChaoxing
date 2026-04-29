package kotlin.p721io;

import com.alibaba.android.arouter.utils.C3734b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.InterfaceC35700o;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utils.kt\nkotlin/io/FilesKt__UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,473:1\n1#2:474\n1292#3,3:475\n*S KotlinDebug\n*F\n+ 1 Utils.kt\nkotlin/io/FilesKt__UtilsKt\n*L\n347#1:475,3\n*E\n"})
/* renamed from: kotlin.io.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35508o extends C35506m {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.io.o$a */
    public static final class a implements InterfaceC39214p {

        /* renamed from: a */
        public static final a f133572a = new a();

        @Override // q50.InterfaceC39214p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(File file, IOException exception) throws IOException {
            C35645f0.m144276p(file, "<unused var>");
            C35645f0.m144276p(exception, "exception");
            throw exception;
        }
    }

    /* renamed from: T */
    public static final boolean m143861T(@NotNull File file, @NotNull File target, boolean z11, @NotNull final InterfaceC39214p<? super File, ? super IOException, ? extends OnErrorAction> onError) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(target, "target");
        C35645f0.m144276p(onError, "onError");
        if (!file.exists()) {
            return onError.invoke(file, new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null)) != OnErrorAction.TERMINATE;
        }
        try {
            Iterator<File> it = C35506m.m143859R(file).m143810k(new InterfaceC39214p() { // from class: kotlin.io.n
                @Override // q50.InterfaceC39214p
                public final Object invoke(Object obj, Object obj2) {
                    return C35508o.m143863V(onError, (File) obj, (IOException) obj2);
                }
            }).iterator();
            while (it.hasNext()) {
                File next = it.next();
                if (next.exists()) {
                    File file2 = new File(target, m143888u0(next, file));
                    if (file2.exists() && (!next.isDirectory() || !file2.isDirectory())) {
                        if (z11) {
                            if (file2.isDirectory()) {
                                if (!m143870c0(file2)) {
                                }
                            } else if (!file2.delete()) {
                            }
                        }
                        if (onError.invoke(file2, new FileAlreadyExistsException(next, file2, "The destination file already exists.")) == OnErrorAction.TERMINATE) {
                            return false;
                        }
                    }
                    if (next.isDirectory()) {
                        file2.mkdirs();
                    } else {
                        boolean z12 = z11;
                        if (m143865X(next, file2, z12, 0, 4, null).length() != next.length() && onError.invoke(next, new IOException("Source file wasn't copied completely, length of destination file differs.")) == OnErrorAction.TERMINATE) {
                            return false;
                        }
                        z11 = z12;
                    }
                } else if (onError.invoke(next, new NoSuchFileException(next, null, "The source file doesn't exist.", 2, null)) == OnErrorAction.TERMINATE) {
                    return false;
                }
            }
            return true;
        } catch (TerminateException unused) {
            return false;
        }
    }

    /* renamed from: U */
    public static /* synthetic */ boolean m143862U(File file, File file2, boolean z11, InterfaceC39214p interfaceC39214p, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            interfaceC39214p = a.f133572a;
        }
        return m143861T(file, file2, z11, interfaceC39214p);
    }

    /* renamed from: V */
    public static final C35487h2 m143863V(InterfaceC39214p interfaceC39214p, File f11, IOException e11) throws TerminateException {
        C35645f0.m144276p(f11, "f");
        C35645f0.m144276p(e11, "e");
        if (interfaceC39214p.invoke(f11, e11) != OnErrorAction.TERMINATE) {
            return C35487h2.f133515a;
        }
        throw new TerminateException(f11);
    }

    @NotNull
    /* renamed from: W */
    public static final File m143864W(@NotNull File file, @NotNull File target, boolean z11, int i11) throws FileSystemException {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(target, "target");
        if (!file.exists()) {
            throw new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null);
        }
        if (target.exists()) {
            if (!z11) {
                throw new FileAlreadyExistsException(file, target, "The destination file already exists.");
            }
            if (!target.delete()) {
                throw new FileAlreadyExistsException(file, target, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (target.mkdirs()) {
                return target;
            }
            throw new FileSystemException(file, target, "Failed to create target directory.");
        }
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(target);
            try {
                C35492a.m143698k(fileInputStream, fileOutputStream, i11);
                C35493b.m143717a(fileOutputStream, null);
                C35493b.m143717a(fileInputStream, null);
                return target;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: X */
    public static /* synthetic */ File m143865X(File file, File file2, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = 8192;
        }
        return m143864W(file, file2, z11, i11);
    }

    @InterfaceC35700o(message = "Avoid creating temporary directories in the default temp location with this function due to too wide permissions on the newly created directory. Use kotlin.io.path.createTempDirectory instead.")
    @NotNull
    /* renamed from: Y */
    public static final File m143866Y(@NotNull String prefix, @Nullable String str, @Nullable File file) throws IOException {
        C35645f0.m144276p(prefix, "prefix");
        File fileCreateTempFile = File.createTempFile(prefix, str, file);
        fileCreateTempFile.delete();
        if (fileCreateTempFile.mkdir()) {
            C35645f0.m144273m(fileCreateTempFile);
            return fileCreateTempFile;
        }
        throw new IOException("Unable to create temporary directory " + fileCreateTempFile + '.');
    }

    /* renamed from: Z */
    public static /* synthetic */ File m143867Z(String str, String str2, File file, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "tmp";
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            file = null;
        }
        return m143866Y(str, str2, file);
    }

    @InterfaceC35700o(message = "Avoid creating temporary files in the default temp location with this function due to too wide permissions on the newly created file. Use kotlin.io.path.createTempFile instead or resort to java.io.File.createTempFile.")
    @NotNull
    /* renamed from: a0 */
    public static final File m143868a0(@NotNull String prefix, @Nullable String str, @Nullable File file) throws IOException {
        C35645f0.m144276p(prefix, "prefix");
        File fileCreateTempFile = File.createTempFile(prefix, str, file);
        C35645f0.m144275o(fileCreateTempFile, "createTempFile(...)");
        return fileCreateTempFile;
    }

    /* renamed from: b0 */
    public static /* synthetic */ File m143869b0(String str, String str2, File file, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "tmp";
        }
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        if ((i11 & 4) != 0) {
            file = null;
        }
        return m143868a0(str, str2, file);
    }

    /* renamed from: c0 */
    public static final boolean m143870c0(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        while (true) {
            boolean z11 = true;
            for (File file2 : C35506m.m143858Q(file)) {
                if (!file2.delete() && file2.exists()) {
                    z11 = false;
                } else {
                    if (z11) {
                        break;
                    }
                    z11 = false;
                }
            }
            return z11;
        }
    }

    /* renamed from: d0 */
    public static final boolean m143871d0(@NotNull File file, @NotNull File other) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(other, "other");
        C35500g c35500gM143821f = C35503j.m143821f(file);
        C35500g c35500gM143821f2 = C35503j.m143821f(other);
        if (c35500gM143821f2.m143800i()) {
            return C35645f0.m144267g(file, other);
        }
        int iM143799h = c35500gM143821f.m143799h() - c35500gM143821f2.m143799h();
        if (iM143799h < 0) {
            return false;
        }
        return c35500gM143821f.m143798g().subList(iM143799h, c35500gM143821f.m143799h()).equals(c35500gM143821f2.m143798g());
    }

    /* renamed from: e0 */
    public static final boolean m143872e0(@NotNull File file, @NotNull String other) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(other, "other");
        return m143871d0(file, new File(other));
    }

    @NotNull
    /* renamed from: f0 */
    public static final String m143873f0(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        String name = file.getName();
        C35645f0.m144275o(name, "getName(...)");
        return C36680l0.m150121N5(name, '.', "");
    }

    @NotNull
    /* renamed from: g0 */
    public static final String m143874g0(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        char c11 = File.separatorChar;
        if (c11 != '/') {
            String path = file.getPath();
            C35645f0.m144275o(path, "getPath(...)");
            return C36670g0.m149946y2(path, c11, '/', false, 4, null);
        }
        String path2 = file.getPath();
        C35645f0.m144275o(path2, "getPath(...)");
        return path2;
    }

    @NotNull
    /* renamed from: h0 */
    public static final String m143875h0(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        String name = file.getName();
        C35645f0.m144275o(name, "getName(...)");
        return C36680l0.m150154Y5(name, C3734b.f7400h, null, 2, null);
    }

    @NotNull
    /* renamed from: i0 */
    public static final File m143876i0(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        C35500g c35500gM143821f = C35503j.m143821f(file);
        File fileM143796e = c35500gM143821f.m143796e();
        List<File> listM143877j0 = m143877j0(c35500gM143821f.m143798g());
        String separator = File.separator;
        C35645f0.m144275o(separator, "separator");
        return m143883p0(fileM143796e, C35411r0.m143370r3(listM143877j0, separator, null, null, 0, null, null, 62, null));
    }

    /* renamed from: j0 */
    public static final List<File> m143877j0(List<? extends File> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (File file : list) {
            String name = file.getName();
            if (C35645f0.m144267g(name, C3734b.f7400h)) {
                C35487h2 c35487h2 = C35487h2.f133515a;
            } else if (!C35645f0.m144267g(name, "..")) {
                arrayList.add(file);
            } else if (arrayList.isEmpty() || C35645f0.m144267g(((File) C35411r0.m143385u3(arrayList)).getName(), "..")) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    /* renamed from: k0 */
    public static final C35500g m143878k0(C35500g c35500g) {
        return new C35500g(c35500g.m143796e(), m143877j0(c35500g.m143798g()));
    }

    @NotNull
    /* renamed from: l0 */
    public static final File m143879l0(@NotNull File file, @NotNull File base) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(base, "base");
        return new File(m143888u0(file, base));
    }

    @Nullable
    /* renamed from: m0 */
    public static final File m143880m0(@NotNull File file, @NotNull File base) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(base, "base");
        String strM143889v0 = m143889v0(file, base);
        if (strM143889v0 != null) {
            return new File(strM143889v0);
        }
        return null;
    }

    @NotNull
    /* renamed from: n0 */
    public static final File m143881n0(@NotNull File file, @NotNull File base) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(base, "base");
        String strM143889v0 = m143889v0(file, base);
        return strM143889v0 != null ? new File(strM143889v0) : file;
    }

    @NotNull
    /* renamed from: o0 */
    public static final File m143882o0(@NotNull File file, @NotNull File relative) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(relative, "relative");
        if (C35503j.m143819d(relative)) {
            return relative;
        }
        String string = file.toString();
        C35645f0.m144275o(string, "toString(...)");
        if (string.length() != 0) {
            char c11 = File.separatorChar;
            if (!C36680l0.m150229s3(string, c11, false, 2, null)) {
                return new File(string + c11 + relative);
            }
        }
        return new File(string + relative);
    }

    @NotNull
    /* renamed from: p0 */
    public static final File m143883p0(@NotNull File file, @NotNull String relative) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(relative, "relative");
        return m143882o0(file, new File(relative));
    }

    @NotNull
    /* renamed from: q0 */
    public static final File m143884q0(@NotNull File file, @NotNull File relative) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(relative, "relative");
        C35500g c35500gM143821f = C35503j.m143821f(file);
        return m143882o0(m143882o0(c35500gM143821f.m143796e(), c35500gM143821f.m143799h() == 0 ? new File("..") : c35500gM143821f.m143801j(0, c35500gM143821f.m143799h() - 1)), relative);
    }

    @NotNull
    /* renamed from: r0 */
    public static final File m143885r0(@NotNull File file, @NotNull String relative) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(relative, "relative");
        return m143884q0(file, new File(relative));
    }

    /* renamed from: s0 */
    public static final boolean m143886s0(@NotNull File file, @NotNull File other) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(other, "other");
        C35500g c35500gM143821f = C35503j.m143821f(file);
        C35500g c35500gM143821f2 = C35503j.m143821f(other);
        if (C35645f0.m144267g(c35500gM143821f.m143796e(), c35500gM143821f2.m143796e()) && c35500gM143821f.m143799h() >= c35500gM143821f2.m143799h()) {
            return c35500gM143821f.m143798g().subList(0, c35500gM143821f2.m143799h()).equals(c35500gM143821f2.m143798g());
        }
        return false;
    }

    /* renamed from: t0 */
    public static final boolean m143887t0(@NotNull File file, @NotNull String other) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(other, "other");
        return m143886s0(file, new File(other));
    }

    @NotNull
    /* renamed from: u0 */
    public static final String m143888u0(@NotNull File file, @NotNull File base) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(base, "base");
        String strM143889v0 = m143889v0(file, base);
        if (strM143889v0 != null) {
            return strM143889v0;
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + base + '.');
    }

    /* renamed from: v0 */
    public static final String m143889v0(File file, File file2) {
        C35500g c35500gM143878k0 = m143878k0(C35503j.m143821f(file));
        C35500g c35500gM143878k02 = m143878k0(C35503j.m143821f(file2));
        if (!C35645f0.m144267g(c35500gM143878k0.m143796e(), c35500gM143878k02.m143796e())) {
            return null;
        }
        int iM143799h = c35500gM143878k02.m143799h();
        int iM143799h2 = c35500gM143878k0.m143799h();
        int iMin = Math.min(iM143799h2, iM143799h);
        int i11 = 0;
        while (i11 < iMin && C35645f0.m144267g(c35500gM143878k0.m143798g().get(i11), c35500gM143878k02.m143798g().get(i11))) {
            i11++;
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = iM143799h - 1;
        if (i11 <= i12) {
            while (!C35645f0.m144267g(c35500gM143878k02.m143798g().get(i12).getName(), "..")) {
                sb2.append("..");
                if (i12 != i11) {
                    sb2.append(File.separatorChar);
                }
                if (i12 != i11) {
                    i12--;
                }
            }
            return null;
        }
        if (i11 < iM143799h2) {
            if (i11 < iM143799h) {
                sb2.append(File.separatorChar);
            }
            List listM143314g2 = C35411r0.m143314g2(c35500gM143878k0.m143798g(), i11);
            String separator = File.separator;
            C35645f0.m144275o(separator, "separator");
            C35411r0.m143360p3(listM143314g2, sb2, separator, null, null, 0, null, null, InterfaceC32369r.f125218l0, null);
        }
        return sb2.toString();
    }
}
