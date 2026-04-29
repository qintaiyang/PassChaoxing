package pl.droidsonroids.relinker;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import pl.droidsonroids.relinker.C39110d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.relinker.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39107a implements C39110d.a {

    /* renamed from: a */
    public static final int f142213a = 5;

    /* renamed from: b */
    public static final int f142214b = 4096;

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:?, code lost:
    
        return;
     */
    @Override // pl.droidsonroids.relinker.C39110d.a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo159232a(Context context, String[] strArr, String str, File file, C39111e c39111e) throws Throwable {
        String[] strArrM159236e;
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        a aVar = null;
        Closeable closeable = null;
        try {
            a aVarM159235d = m159235d(context, strArr, str, c39111e);
            try {
                if (aVarM159235d == null) {
                    try {
                        strArrM159236e = m159236e(context, str);
                    } catch (Exception e11) {
                        strArrM159236e = new String[]{e11.toString()};
                    }
                    throw new MissingLibraryException(str, strArr, strArrM159236e);
                }
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    try {
                        if (i11 < 5) {
                            c39111e.m159263m("Found %s! Extracting...", str);
                            try {
                                if (file.exists() || file.createNewFile()) {
                                    try {
                                        inputStream = aVarM159235d.f142215a.getInputStream(aVarM159235d.f142216b);
                                        try {
                                            fileOutputStream = new FileOutputStream(file);
                                            try {
                                                long jM159234c = m159234c(inputStream, fileOutputStream);
                                                fileOutputStream.getFD().sync();
                                                if (jM159234c == file.length()) {
                                                    m159233b(inputStream);
                                                    m159233b(fileOutputStream);
                                                    file.setReadable(true, false);
                                                    file.setExecutable(true, false);
                                                    file.setWritable(true);
                                                    zipFile = aVarM159235d.f142215a;
                                                    if (zipFile == null) {
                                                        return;
                                                    }
                                                }
                                            } catch (FileNotFoundException | IOException unused) {
                                            } catch (Throwable th2) {
                                                th = th2;
                                                closeable = inputStream;
                                                m159233b(closeable);
                                                m159233b(fileOutputStream);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException unused2) {
                                            fileOutputStream = null;
                                        } catch (IOException unused3) {
                                            fileOutputStream = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            fileOutputStream = null;
                                        }
                                    } catch (FileNotFoundException unused4) {
                                        inputStream = null;
                                        fileOutputStream = null;
                                    } catch (IOException unused5) {
                                        inputStream = null;
                                        fileOutputStream = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        fileOutputStream = null;
                                    }
                                    m159233b(inputStream);
                                    m159233b(fileOutputStream);
                                }
                            } catch (IOException unused6) {
                            }
                            i11 = i12;
                        } else {
                            c39111e.m159262l("FATAL! Couldn't extract the library from the APK!");
                            zipFile = aVarM159235d.f142215a;
                            if (zipFile == null) {
                                return;
                            }
                        }
                    } catch (IOException unused7) {
                        return;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                aVar = aVarM159235d;
                if (aVar != null) {
                    try {
                        ZipFile zipFile2 = aVar.f142215a;
                        if (zipFile2 != null) {
                            zipFile2.close();
                        }
                    } catch (IOException unused8) {
                    }
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.a$a */
    public static class a {

        /* renamed from: a */
        public ZipFile f142215a;

        /* renamed from: b */
        public ZipEntry f142216b;

        public a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f142215a = zipFile;
            this.f142216b = zipEntry;
        }
    }

    /* renamed from: b */
    public final void m159233b(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public final long m159234c(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                outputStream.flush();
                return j11;
            }
            outputStream.write(bArr, 0, i11);
            j11 += i11;
        }
    }

    /* renamed from: d */
    public final a m159235d(Context context, String[] strArr, String str, C39111e c39111e) throws IOException {
        String[] strArrM159237f = m159237f(context);
        int length = strArrM159237f.length;
        char c11 = 0;
        int i11 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i11 >= length) {
                return null;
            }
            String str2 = strArrM159237f[i11];
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i12 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i12 = i13;
                }
            }
            if (zipFile != null) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    if (i14 < 5) {
                        int length2 = strArr.length;
                        int i16 = 0;
                        while (i16 < length2) {
                            String str3 = strArr[i16];
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("lib");
                            char c12 = File.separatorChar;
                            sb2.append(c12);
                            sb2.append(str3);
                            sb2.append(c12);
                            sb2.append(str);
                            String string = sb2.toString();
                            Object[] objArr = new Object[2];
                            objArr[c11] = string;
                            objArr[1] = str2;
                            c39111e.m159263m("Looking for %s in APK %s...", objArr);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new a(zipFile, entry);
                            }
                            i16++;
                            c11 = 0;
                        }
                        i14 = i15;
                        c11 = 0;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i11++;
            c11 = 0;
        }
    }

    /* renamed from: e */
    public final String[] m159236e(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("lib");
        char c11 = File.separatorChar;
        sb2.append(c11);
        sb2.append("([^\\");
        sb2.append(c11);
        sb2.append("]*)");
        sb2.append(c11);
        sb2.append(str);
        Pattern patternCompile = Pattern.compile(sb2.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : m159237f(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* renamed from: f */
    public final String[] m159237f(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null && strArr.length != 0) {
            String[] strArr2 = new String[strArr.length + 1];
            strArr2[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
            return strArr2;
        }
        return new String[]{applicationInfo.sourceDir};
    }
}
