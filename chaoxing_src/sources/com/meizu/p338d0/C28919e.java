package com.meizu.p338d0;

import android.os.SystemClock;
import com.meizu.cloud.pushinternal.DebugLogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28919e {

    /* renamed from: a */
    private final File f108809a;

    /* renamed from: b */
    private final File f108810b;

    /* renamed from: c */
    private final String f108811c;

    /* renamed from: a */
    private int m115602a(InputStream inputStream, OutputStream outputStream) throws IOException {
        StringBuilder sb2;
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream, 8192);
        int i11 = 0;
        while (true) {
            try {
                try {
                    int i12 = bufferedInputStream.read(bArr, 0, 8192);
                    if (i12 == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, i12);
                    i11 += i12;
                } catch (IOException e11) {
                    DebugLogger.m115483e("ZipExtractTask", "Extracted IOException:" + e11.toString());
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException e12) {
                        DebugLogger.m115483e("ZipExtractTask", "out.close() IOException e=" + e12.toString());
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e13) {
                        e = e13;
                        sb2 = new StringBuilder();
                        sb2.append("in.close() IOException e=");
                        sb2.append(e.toString());
                        DebugLogger.m115483e("ZipExtractTask", sb2.toString());
                        return i11;
                    }
                }
            } finally {
            }
        }
        bufferedOutputStream.flush();
        try {
            bufferedOutputStream.close();
        } catch (IOException e14) {
            DebugLogger.m115483e("ZipExtractTask", "out.close() IOException e=" + e14.toString());
        }
        try {
            bufferedInputStream.close();
        } catch (IOException e15) {
            e = e15;
            sb2 = new StringBuilder();
            sb2.append("in.close() IOException e=");
            sb2.append(e.toString());
            DebugLogger.m115483e("ZipExtractTask", sb2.toString());
            return i11;
        }
        return i11;
    }

    /* renamed from: a */
    private void m115603a() {
        StringBuilder sb2;
        String str;
        File file = this.f108809a;
        if (file == null || !file.exists()) {
            return;
        }
        if (this.f108809a.delete()) {
            sb2 = new StringBuilder();
            str = "Delete file:";
        } else {
            sb2 = new StringBuilder();
            str = "Can't delete file:";
        }
        sb2.append(str);
        sb2.append(this.f108809a.toString());
        sb2.append(" after extracted.");
        DebugLogger.m115485i("ZipExtractTask", sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01ed  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long m115604c() throws Throwable {
        String str;
        Throwable th2;
        StringBuilder sb2;
        ZipFile zipFile;
        StringBuilder sb3;
        String absolutePath;
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        long jM115602a = 0;
        boolean z11 = false;
        ZipFile zipFile2 = null;
        String str2 = null;
        ZipFile zipFile3 = null;
        ZipFile zipFile4 = null;
        ZipFile zipFile5 = null;
        try {
            try {
                zipFile = new ZipFile(this.f108809a);
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (ZipException e11) {
            e = e11;
            str = null;
        } catch (IOException e12) {
            e = e12;
            str = null;
        } catch (Exception e13) {
            e = e13;
            str = null;
        }
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.isDirectory()) {
                    String name = zipEntryNextElement.getName();
                    if (name != null && name.contains("../")) {
                        throw new Exception("Unsafe zip file");
                    }
                    if (str2 == null && name != null) {
                        str2 = name.split("/")[0];
                        DebugLogger.m115485i("ZipExtractTask", "Extract temp directory=" + this.f108810b + "/" + str2);
                    }
                    if (name != null) {
                        File file = new File(this.f108810b, name);
                        if (!file.getParentFile().exists()) {
                            if (file.getParentFile().mkdirs()) {
                                sb3 = new StringBuilder();
                                sb3.append("Make Destination directory=");
                                absolutePath = file.getParentFile().getAbsolutePath();
                            } else {
                                sb3 = new StringBuilder();
                                sb3.append("Can't make destination directory=");
                                absolutePath = file.getParentFile().getAbsolutePath();
                            }
                            sb3.append(absolutePath);
                            DebugLogger.m115485i("ZipExtractTask", sb3.toString());
                        }
                        jM115602a += m115602a(zipFile.getInputStream(zipEntryNextElement), r13);
                        new FileOutputStream(file).close();
                    }
                }
            }
            String str3 = this.f108810b + "/" + str2;
            if (!this.f108811c.equals(str3)) {
                C28915a.m115570a(str3, this.f108811c);
                z11 = true;
            }
            try {
                zipFile.close();
            } catch (IOException e14) {
                DebugLogger.m115483e("ZipExtractTask", "Extracted IOException:" + e14.toString());
            }
        } catch (ZipException e15) {
            e = e15;
            str = null;
            zipFile4 = zipFile;
            DebugLogger.m115483e("ZipExtractTask", "ZipException :" + e.toString());
            if (zipFile4 != null) {
                try {
                    zipFile4.close();
                } catch (IOException e16) {
                    e = e16;
                    sb2 = new StringBuilder();
                    sb2.append("Extracted IOException:");
                    sb2.append(e.toString());
                    DebugLogger.m115483e("ZipExtractTask", sb2.toString());
                    str2 = str;
                    DebugLogger.m115485i("ZipExtractTask", "Extract file " + this.f108809a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
                    if (z11) {
                    }
                    m115603a();
                    return jM115602a;
                }
            }
            str2 = str;
            DebugLogger.m115485i("ZipExtractTask", "Extract file " + this.f108809a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
            if (z11) {
            }
            m115603a();
            return jM115602a;
        } catch (IOException e17) {
            e = e17;
            str = null;
            zipFile5 = zipFile;
            DebugLogger.m115483e("ZipExtractTask", "Extracted IOException:" + e.toString());
            if (zipFile5 != null) {
                try {
                    zipFile5.close();
                } catch (IOException e18) {
                    e = e18;
                    sb2 = new StringBuilder();
                    sb2.append("Extracted IOException:");
                    sb2.append(e.toString());
                    DebugLogger.m115483e("ZipExtractTask", sb2.toString());
                    str2 = str;
                    DebugLogger.m115485i("ZipExtractTask", "Extract file " + this.f108809a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
                    if (z11) {
                    }
                    m115603a();
                    return jM115602a;
                }
            }
            str2 = str;
            DebugLogger.m115485i("ZipExtractTask", "Extract file " + this.f108809a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
            if (z11) {
            }
            m115603a();
            return jM115602a;
        } catch (Exception e19) {
            e = e19;
            str = null;
            zipFile2 = zipFile;
            DebugLogger.m115483e("ZipExtractTask", "Extracted Exception " + e.toString());
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException e21) {
                    e = e21;
                    sb2 = new StringBuilder();
                    sb2.append("Extracted IOException:");
                    sb2.append(e.toString());
                    DebugLogger.m115483e("ZipExtractTask", sb2.toString());
                    str2 = str;
                    DebugLogger.m115485i("ZipExtractTask", "Extract file " + this.f108809a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
                    if (z11) {
                    }
                    m115603a();
                    return jM115602a;
                }
            }
            str2 = str;
            DebugLogger.m115485i("ZipExtractTask", "Extract file " + this.f108809a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
            if (z11) {
            }
            m115603a();
            return jM115602a;
        } catch (Throwable th4) {
            th2 = th4;
            zipFile3 = zipFile;
            if (zipFile3 == null) {
                throw th2;
            }
            try {
                zipFile3.close();
                throw th2;
            } catch (IOException e22) {
                DebugLogger.m115483e("ZipExtractTask", "Extracted IOException:" + e22.toString());
                throw th2;
            }
        }
        DebugLogger.m115485i("ZipExtractTask", "Extract file " + this.f108809a + ", UseTime =" + (SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis));
        if (z11) {
            C28915a.m115571a(this.f108810b + "/" + str2);
        }
        m115603a();
        return jM115602a;
    }

    public C28919e(String str, String str2) {
        File file = new File(str);
        this.f108809a = file;
        File file2 = new File(str2);
        this.f108810b = file2;
        this.f108811c = file2.getAbsolutePath();
        DebugLogger.m115485i("ZipExtractTask", "Extract mInput file = " + file.toString());
        DebugLogger.m115485i("ZipExtractTask", "Extract mOutput file = " + file2.toString());
    }

    /* renamed from: b */
    public boolean m115605b() {
        if (m115604c() > 0) {
            return true;
        }
        return false;
    }
}
