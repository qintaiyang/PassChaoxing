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
import pl.droidsonroids.relinker.C6660d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.relinker.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6657a implements C6660d.a {

    /* renamed from: a */
    public static final int f20085a = 5;

    /* renamed from: b */
    public static final int f20086b = 4096;

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:?, code lost:
    
        return;
     */
    @Override // pl.droidsonroids.relinker.C6660d.a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo21968a(Context context, String[] strArr, String str, File file, C6661e c6661e) throws Throwable {
        String[] strArrM21972e;
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        a aVar = null;
        Closeable closeable = null;
        try {
            a aVarM21971d = m21971d(context, strArr, str, c6661e);
            try {
                if (aVarM21971d == null) {
                    try {
                        strArrM21972e = m21972e(context, str);
                    } catch (Exception e10) {
                        strArrM21972e = new String[]{e10.toString()};
                    }
                    throw new MissingLibraryException(str, strArr, strArrM21972e);
                }
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1;
                    try {
                        if (i9 < 5) {
                            c6661e.m21999m("Found %s! Extracting...", str);
                            try {
                                if (file.exists() || file.createNewFile()) {
                                    try {
                                        inputStream = aVarM21971d.f20087a.getInputStream(aVarM21971d.f20088b);
                                        try {
                                            fileOutputStream = new FileOutputStream(file);
                                            try {
                                                long jM21970c = m21970c(inputStream, fileOutputStream);
                                                fileOutputStream.getFD().sync();
                                                if (jM21970c == file.length()) {
                                                    m21969b(inputStream);
                                                    m21969b(fileOutputStream);
                                                    file.setReadable(true, false);
                                                    file.setExecutable(true, false);
                                                    file.setWritable(true);
                                                    zipFile = aVarM21971d.f20087a;
                                                    if (zipFile == null) {
                                                        return;
                                                    }
                                                }
                                            } catch (FileNotFoundException | IOException unused) {
                                            } catch (Throwable th) {
                                                th = th;
                                                closeable = inputStream;
                                                m21969b(closeable);
                                                m21969b(fileOutputStream);
                                                throw th;
                                            }
                                        } catch (FileNotFoundException unused2) {
                                            fileOutputStream = null;
                                        } catch (IOException unused3) {
                                            fileOutputStream = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            fileOutputStream = null;
                                        }
                                    } catch (FileNotFoundException unused4) {
                                        inputStream = null;
                                        fileOutputStream = null;
                                    } catch (IOException unused5) {
                                        inputStream = null;
                                        fileOutputStream = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileOutputStream = null;
                                    }
                                    m21969b(inputStream);
                                    m21969b(fileOutputStream);
                                }
                            } catch (IOException unused6) {
                            }
                            i9 = i10;
                        } else {
                            c6661e.m21998l("FATAL! Couldn't extract the library from the APK!");
                            zipFile = aVarM21971d.f20087a;
                            if (zipFile == null) {
                                return;
                            }
                        }
                    } catch (IOException unused7) {
                        return;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                aVar = aVarM21971d;
                if (aVar != null) {
                    try {
                        ZipFile zipFile2 = aVar.f20087a;
                        if (zipFile2 != null) {
                            zipFile2.close();
                        }
                    } catch (IOException unused8) {
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: pl.droidsonroids.relinker.a$a */
    public static class a {

        /* renamed from: a */
        public ZipFile f20087a;

        /* renamed from: b */
        public ZipEntry f20088b;

        public a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f20087a = zipFile;
            this.f20088b = zipEntry;
        }
    }

    /* renamed from: b */
    public final void m21969b(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public final long m21970c(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j9 = 0;
        while (true) {
            int i9 = inputStream.read(bArr);
            if (i9 == -1) {
                outputStream.flush();
                return j9;
            }
            outputStream.write(bArr, 0, i9);
            j9 += i9;
        }
    }

    /* renamed from: d */
    public final a m21971d(Context context, String[] strArr, String str, C6661e c6661e) throws IOException {
        String[] strArrM21973f = m21973f(context);
        int length = strArrM21973f.length;
        char c10 = 0;
        int i9 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i9 >= length) {
                return null;
            }
            String str2 = strArrM21973f[i9];
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i10 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i10 = i11;
                }
            }
            if (zipFile != null) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    if (i12 < 5) {
                        int length2 = strArr.length;
                        int i14 = 0;
                        while (i14 < length2) {
                            String str3 = strArr[i14];
                            StringBuilder sb = new StringBuilder();
                            sb.append(C6661e.f20095g);
                            char c11 = File.separatorChar;
                            sb.append(c11);
                            sb.append(str3);
                            sb.append(c11);
                            sb.append(str);
                            String string = sb.toString();
                            Object[] objArr = new Object[2];
                            objArr[c10] = string;
                            objArr[1] = str2;
                            c6661e.m21999m("Looking for %s in APK %s...", objArr);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new a(zipFile, entry);
                            }
                            i14++;
                            c10 = 0;
                        }
                        i12 = i13;
                        c10 = 0;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i9++;
            c10 = 0;
        }
    }

    /* renamed from: e */
    public final String[] m21972e(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(C6661e.f20095g);
        char c10 = File.separatorChar;
        sb.append(c10);
        sb.append("([^\\");
        sb.append(c10);
        sb.append("]*)");
        sb.append(c10);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : m21973f(context)) {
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
    public final String[] m21973f(Context context) {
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
