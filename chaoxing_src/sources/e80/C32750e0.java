package e80;

import com.alibaba.android.arouter.utils.C3734b;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import d80.C32464r;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.progress.ProgressMonitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e80.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32750e0 {

    /* renamed from: a */
    public static final byte[] f126334a = {0, 0, -92, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE};

    /* renamed from: b */
    public static final byte[] f126335b = {0, 0, -19, 65};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e80.e0$a */
    public class a implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ String f126336a;

        public a(String str) {
            this.f126336a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f126336a + C3734b.f7400h);
        }
    }

    /* renamed from: b */
    public static void m133158b(Path path, byte[] bArr) throws IOException {
        if (bArr[2] == 0 && bArr[3] == 0) {
            return;
        }
        try {
            HashSet hashSet = new HashSet();
            m133157a(bArr[3], 0, hashSet, PosixFilePermission.OWNER_READ);
            m133157a(bArr[2], 7, hashSet, PosixFilePermission.OWNER_WRITE);
            m133157a(bArr[2], 6, hashSet, PosixFilePermission.OWNER_EXECUTE);
            m133157a(bArr[2], 5, hashSet, PosixFilePermission.GROUP_READ);
            m133157a(bArr[2], 4, hashSet, PosixFilePermission.GROUP_WRITE);
            m133157a(bArr[2], 3, hashSet, PosixFilePermission.GROUP_EXECUTE);
            m133157a(bArr[2], 2, hashSet, PosixFilePermission.OTHERS_READ);
            m133157a(bArr[2], 1, hashSet, PosixFilePermission.OTHERS_WRITE);
            m133157a(bArr[2], 0, hashSet, PosixFilePermission.OTHERS_EXECUTE);
            Files.setPosixFilePermissions(path, hashSet);
        } catch (IOException unused) {
        }
    }

    /* renamed from: c */
    public static void m133159c(Path path, byte[] bArr) throws IOException {
        DosFileAttributeView dosFileAttributeViewM133184a;
        if (bArr[0] == 0 || (dosFileAttributeViewM133184a = C32753g.m133184a(Files.getFileAttributeView(path, C32751f.m133183a(), LinkOption.NOFOLLOW_LINKS))) == null) {
            return;
        }
        try {
            dosFileAttributeViewM133184a.setReadOnly(C32741a.m133140a(bArr[0], 0));
            dosFileAttributeViewM133184a.setHidden(C32741a.m133140a(bArr[0], 1));
            dosFileAttributeViewM133184a.setSystem(C32741a.m133140a(bArr[0], 2));
            dosFileAttributeViewM133184a.setArchive(C32741a.m133140a(bArr[0], 5));
        } catch (IOException unused) {
        }
    }

    /* renamed from: i */
    public static byte[] m133165i(boolean z11) {
        byte[] bArr = new byte[4];
        if (!m133181y() && !m133178v()) {
            if (m133182z() && z11) {
                bArr[0] = C32741a.m133141b(bArr[0], 4);
            }
            return bArr;
        }
        if (z11) {
            System.arraycopy(f126335b, 0, bArr, 0, 4);
            return bArr;
        }
        System.arraycopy(f126334a, 0, bArr, 0, 4);
        return bArr;
    }

    /* renamed from: k */
    public static byte[] m133167k(File file) {
        if (file != null) {
            try {
                if (Files.isSymbolicLink(file.toPath()) || file.exists()) {
                    Path path = file.toPath();
                    if (m133182z()) {
                        return m133176t(path);
                    }
                    if (!m133178v() && !m133181y()) {
                        return new byte[4];
                    }
                    return m133173q(path);
                }
            } catch (NoSuchMethodError unused) {
                return new byte[4];
            }
        }
        return new byte[4];
    }

    /* renamed from: q */
    public static byte[] m133173q(Path path) {
        byte[] bArr = new byte[4];
        try {
            Set setPermissions = C32771t.m133236a(Files.getFileAttributeView(path, C32770s.m133235a(), LinkOption.NOFOLLOW_LINKS)).readAttributes().permissions();
            bArr[3] = m133153C(Files.isRegularFile(path, new LinkOption[0]), bArr[3], 7);
            bArr[3] = m133153C(Files.isDirectory(path, new LinkOption[0]), bArr[3], 6);
            bArr[3] = m133153C(Files.isSymbolicLink(path), bArr[3], 5);
            bArr[3] = m133153C(setPermissions.contains(PosixFilePermission.OWNER_READ), bArr[3], 0);
            bArr[2] = m133153C(setPermissions.contains(PosixFilePermission.OWNER_WRITE), bArr[2], 7);
            bArr[2] = m133153C(setPermissions.contains(PosixFilePermission.OWNER_EXECUTE), bArr[2], 6);
            bArr[2] = m133153C(setPermissions.contains(PosixFilePermission.GROUP_READ), bArr[2], 5);
            bArr[2] = m133153C(setPermissions.contains(PosixFilePermission.GROUP_WRITE), bArr[2], 4);
            bArr[2] = m133153C(setPermissions.contains(PosixFilePermission.GROUP_EXECUTE), bArr[2], 3);
            bArr[2] = m133153C(setPermissions.contains(PosixFilePermission.OTHERS_READ), bArr[2], 2);
            bArr[2] = m133153C(setPermissions.contains(PosixFilePermission.OTHERS_WRITE), bArr[2], 1);
            bArr[2] = m133153C(setPermissions.contains(PosixFilePermission.OTHERS_EXECUTE), bArr[2], 0);
        } catch (IOException unused) {
        }
        return bArr;
    }

    /* renamed from: t */
    public static byte[] m133176t(Path path) throws IOException {
        byte[] bArr = new byte[4];
        try {
            DosFileAttributeView dosFileAttributeViewM133184a = C32753g.m133184a(Files.getFileAttributeView(path, C32751f.m133183a(), LinkOption.NOFOLLOW_LINKS));
            if (dosFileAttributeViewM133184a != null) {
                DosFileAttributes attributes = dosFileAttributeViewM133184a.readAttributes();
                bArr[0] = m133153C(attributes.isArchive(), m133153C(attributes.isDirectory(), m133153C(attributes.isSystem(), m133153C(attributes.isHidden(), m133153C(attributes.isReadOnly(), (byte) 0, 0), 1), 2), 4), 5);
            }
        } catch (IOException unused) {
        }
        return bArr;
    }

    /* renamed from: A */
    public static boolean m133151A(String str) {
        return str.endsWith("/") || str.endsWith("\\");
    }

    /* renamed from: C */
    public static byte m133153C(boolean z11, byte b11, int i11) {
        return z11 ? C32741a.m133141b(b11, i11) : b11;
    }

    /* renamed from: D */
    public static void m133154D(Path path, byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (m133182z()) {
            m133159c(path, bArr);
        } else if (m133178v() || m133181y()) {
            m133158b(path, bArr);
        }
    }

    /* renamed from: E */
    public static void m133155E(Path path, long j11) throws IOException {
        if (j11 <= 0 || !Files.exists(path, new LinkOption[0])) {
            return;
        }
        try {
            Files.setLastModifiedTime(path, FileTime.fromMillis(C32760j0.m133216f(j11)));
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public static void m133163g(RandomAccessFile randomAccessFile, OutputStream outputStream, long j11, long j12, ProgressMonitor progressMonitor, int i11) throws InterruptedException, IOException {
        long j13 = 0;
        if (j11 < 0 || j12 < 0 || j11 > j12) {
            throw new ZipException("invalid offsets");
        }
        if (j11 == j12) {
            return;
        }
        try {
            randomAccessFile.seek(j11);
            long j14 = j12 - j11;
            byte[] bArr = j14 < ((long) i11) ? new byte[(int) j14] : new byte[i11];
            while (true) {
                int i12 = randomAccessFile.read(bArr);
                if (i12 == -1) {
                    return;
                }
                outputStream.write(bArr, 0, i12);
                long j15 = i12;
                progressMonitor.m156130x(j15);
                if (progressMonitor.m156118l()) {
                    progressMonitor.m156127u(ProgressMonitor.Result.CANCELLED);
                    return;
                }
                j13 += j15;
                if (j13 == j14) {
                    return;
                }
                if (bArr.length + j13 > j14) {
                    bArr = new byte[(int) (j14 - j13)];
                }
            }
        } catch (IOException e11) {
            throw new ZipException(e11);
        }
    }

    /* renamed from: j */
    public static String m133166j(int i11) {
        return i11 < 9 ? "00" : i11 < 99 ? "0" : "";
    }

    /* renamed from: m */
    public static String m133169m(String str) {
        int iLastIndexOf = str.lastIndexOf(C3734b.f7400h);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    /* renamed from: n */
    public static List<File> m133170n(File file, ZipParameters zipParameters) throws ZipException {
        if (file == null) {
            throw new ZipException("input path is null, cannot read files in the directory");
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (file.isDirectory() && file.canRead() && fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if ((zipParameters.m156089i() == null || !zipParameters.m156089i().m132180a(file2)) && (!file2.isHidden() || zipParameters.m156098r())) {
                    arrayList.add(file2);
                    ZipParameters.SymbolicLinkAction symbolicLinkActionM156094n = zipParameters.m156094n();
                    boolean zM133180x = m133180x(file2);
                    if ((zM133180x && !ZipParameters.SymbolicLinkAction.INCLUDE_LINK_ONLY.equals(symbolicLinkActionM156094n)) || (!zM133180x && file2.isDirectory())) {
                        arrayList.addAll(m133170n(file2, zipParameters));
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public static String m133172p(int i11) {
        return C3734b.f7400h + m133166j(i11) + (i11 + 1);
    }

    /* renamed from: s */
    public static List<File> m133175s(C32464r c32464r) throws ZipException {
        if (c32464r == null) {
            throw new ZipException("cannot get split zip files: zipmodel is null");
        }
        if (c32464r.m132259e() == null) {
            return null;
        }
        if (!c32464r.m132265m().exists()) {
            throw new ZipException("zip file does not exist");
        }
        ArrayList arrayList = new ArrayList();
        File fileM132265m = c32464r.m132265m();
        if (!c32464r.m132267o()) {
            arrayList.add(fileM132265m);
            return arrayList;
        }
        int iM132165d = c32464r.m132259e().m132165d();
        if (iM132165d == 0) {
            arrayList.add(fileM132265m);
            return arrayList;
        }
        int i11 = 0;
        while (i11 <= iM132165d) {
            if (i11 == iM132165d) {
                arrayList.add(c32464r.m132265m());
            } else {
                String str = i11 >= 9 ? ".z" : ".z0";
                arrayList.add(new File((fileM132265m.getName().contains(C3734b.f7400h) ? fileM132265m.getPath().substring(0, fileM132265m.getPath().lastIndexOf(C3734b.f7400h)) : fileM132265m.getPath()) + str + (i11 + 1)));
            }
            i11++;
        }
        return arrayList;
    }

    /* renamed from: v */
    public static boolean m133178v() {
        return System.getProperty("os.name").toLowerCase().contains("mac");
    }

    /* renamed from: y */
    public static boolean m133181y() {
        return System.getProperty("os.name").toLowerCase().contains("nux");
    }

    /* renamed from: z */
    public static boolean m133182z() {
        return System.getProperty("os.name").toLowerCase().contains("win");
    }

    /* renamed from: B */
    public static String m133152B(File file) {
        try {
            return Files.readSymbolicLink(file.toPath()).toString();
        } catch (Error | Exception unused) {
            return "";
        }
    }

    /* renamed from: F */
    public static void m133156F(File file, long j11) {
        file.setLastModified(C32760j0.m133216f(j11));
    }

    /* renamed from: a */
    public static void m133157a(byte b11, int i11, Set<PosixFilePermission> set, PosixFilePermission posixFilePermission) {
        if (C32741a.m133140a(b11, i11)) {
            set.add(posixFilePermission);
        }
    }

    /* renamed from: d */
    public static void m133160d(File file) throws ZipException {
        if (file.exists()) {
            return;
        }
        throw new ZipException("File does not exist: " + file);
    }

    /* renamed from: e */
    public static void m133161e(List<File> list, ZipParameters.SymbolicLinkAction symbolicLinkAction) throws ZipException {
        for (File file : list) {
            if (m133180x(file)) {
                if (symbolicLinkAction.equals(ZipParameters.SymbolicLinkAction.INCLUDE_LINK_AND_LINKED_FILE) || symbolicLinkAction.equals(ZipParameters.SymbolicLinkAction.INCLUDE_LINKED_FILE_ONLY)) {
                    m133162f(file);
                }
            } else {
                m133160d(file);
            }
        }
    }

    /* renamed from: f */
    public static void m133162f(File file) throws ZipException {
        if (file.exists()) {
            return;
        }
        throw new ZipException("Symlink target '" + m133152B(file) + "' does not exist for link '" + file + "'");
    }

    /* renamed from: h */
    public static File[] m133164h(File file) {
        File[] fileArrListFiles = file.getParentFile().listFiles(new a(m133169m(file.getName())));
        if (fileArrListFiles == null) {
            return new File[0];
        }
        Arrays.sort(fileArrListFiles);
        return fileArrListFiles;
    }

    /* renamed from: l */
    public static String m133168l(File file) {
        String name = file.getName();
        if (!name.contains(C3734b.f7400h)) {
            return "";
        }
        return name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
    }

    /* renamed from: o */
    public static String m133171o(File file, String str) throws IOException {
        if (C32760j0.m133220j(str)) {
            return str;
        }
        if (m133180x(file)) {
            return file.toPath().toRealPath(LinkOption.NOFOLLOW_LINKS).getFileName().toString();
        }
        return file.getName();
    }

    /* renamed from: r */
    public static String m133174r(File file, ZipParameters zipParameters) throws IOException {
        String strM133171o;
        String strSubstring;
        try {
            String canonicalPath = file.getCanonicalPath();
            if (C32760j0.m133220j(zipParameters.m156085e())) {
                String canonicalPath2 = new File(zipParameters.m156085e()).getCanonicalPath();
                String str = C32752f0.f126355s;
                if (!canonicalPath2.endsWith(str)) {
                    canonicalPath2 = canonicalPath2 + str;
                }
                if (m133180x(file)) {
                    strSubstring = new File(file.getParentFile().getCanonicalFile().getPath() + File.separator + file.getCanonicalFile().getName()).getPath().substring(canonicalPath2.length());
                } else if (!file.getCanonicalFile().toPath().startsWith(canonicalPath2)) {
                    strSubstring = file.getCanonicalFile().getParentFile().getName() + str + file.getCanonicalFile().getName();
                } else {
                    strSubstring = canonicalPath.substring(canonicalPath2.length());
                }
                if (strSubstring.startsWith(System.getProperty("file.separator"))) {
                    strSubstring = strSubstring.substring(1);
                }
                File file2 = new File(canonicalPath);
                if (file2.isDirectory()) {
                    strM133171o = strSubstring.replaceAll("\\\\", "/") + "/";
                } else {
                    strM133171o = strSubstring.substring(0, strSubstring.lastIndexOf(file2.getName())).replaceAll("\\\\", "/") + m133171o(file2, zipParameters.m156091k());
                }
            } else {
                File file3 = new File(canonicalPath);
                strM133171o = m133171o(file3, zipParameters.m156091k());
                if (file3.isDirectory()) {
                    strM133171o = strM133171o + "/";
                }
            }
            String strM156093m = zipParameters.m156093m();
            if (C32760j0.m133220j(strM156093m)) {
                if (!strM156093m.endsWith("\\") && !strM156093m.endsWith("/")) {
                    strM156093m = strM156093m + C32752f0.f126355s;
                }
                strM156093m = strM156093m.replaceAll("\\\\", "/");
                strM133171o = strM156093m + strM133171o;
            }
            if (!C32760j0.m133220j(strM133171o)) {
                String str2 = "fileName to add to zip is empty or null. fileName: '" + strM133171o + "' DefaultFolderPath: '" + zipParameters.m156085e() + "' FileNameInZip: " + zipParameters.m156091k();
                if (m133180x(file)) {
                    str2 = str2 + "isSymlink: true ";
                }
                if (C32760j0.m133220j(strM156093m)) {
                    str2 = "rootFolderNameInZip: '" + strM156093m + "' ";
                }
                throw new ZipException(str2);
            }
            return strM133171o;
        } catch (IOException e11) {
            throw new ZipException(e11);
        }
    }

    /* renamed from: u */
    public static String m133177u(String str) throws ZipException {
        if (C32760j0.m133220j(str)) {
            if (str.contains(System.getProperty("file.separator"))) {
                str = str.substring(str.lastIndexOf(System.getProperty("file.separator")) + 1);
            }
            if (str.endsWith(".zip")) {
                return str.substring(0, str.lastIndexOf(C3734b.f7400h));
            }
            return str;
        }
        throw new ZipException("zip file name is empty or null, cannot determine zip file name");
    }

    /* renamed from: w */
    public static boolean m133179w(File file) {
        return file.getName().endsWith(C32752f0.f126361y);
    }

    /* renamed from: x */
    public static boolean m133180x(File file) {
        try {
            return Files.isSymbolicLink(file.toPath());
        } catch (Error | Exception unused) {
            return false;
        }
    }
}
