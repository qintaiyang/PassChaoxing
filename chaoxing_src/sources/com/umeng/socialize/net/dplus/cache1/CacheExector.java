package com.umeng.socialize.net.dplus.cache1;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CacheExector {

    /* renamed from: a */
    private static final String f120795a = "CacheExector";

    /* renamed from: b */
    private final int f120796b = 32;

    /* renamed from: c */
    private final int f120797c = BmLocated.HALF_LEFT_TOP;

    /* renamed from: d */
    private final int f120798d = 8;

    /* renamed from: e */
    private String f120799e;

    /* renamed from: a */
    private double m127144a(long j11) {
        if (j11 <= 0) {
            return 0.0d;
        }
        return j11 / 1024.0d;
    }

    /* renamed from: b */
    private File m127151b(File file, String str) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        String[] list = file.list();
        if (list == null || list.length <= 0) {
            return m127147a(file, str);
        }
        File fileM127153c = m127153c(file, str);
        return fileM127153c == null ? m127147a(file, str) : fileM127153c;
    }

    /* renamed from: d */
    private File m127154d(File file, String str) {
        String[] list;
        if (file == null || !file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
            return null;
        }
        return m127155e(file, str);
    }

    /* renamed from: a */
    private File m127146a() {
        if (TextUtils.isEmpty(this.f120799e)) {
            Log.d(f120795a, "Couldn't create directory mDirPath is null");
            return null;
        }
        File file = new File(this.f120799e);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        Log.d(f120795a, "Couldn't create directory" + this.f120799e);
        return null;
    }

    public CacheExector(String str) {
        this.f120799e = str;
    }

    /* renamed from: c */
    private File m127153c(File file, String str) {
        File[] fileArrM127150a = m127150a(file);
        if (fileArrM127150a == null || fileArrM127150a.length <= 0 || fileArrM127150a.length <= 0) {
            return null;
        }
        File file2 = fileArrM127150a[0];
        if (m127144a(file2.length()) > 32.0d) {
            return null;
        }
        return file2;
    }

    /* renamed from: e */
    private File m127155e(File file, String str) {
        File[] fileArrM127150a = m127150a(file);
        if (fileArrM127150a != null && fileArrM127150a.length > 0) {
            for (File file2 : fileArrM127150a) {
                if (m127144a(file2.length()) <= 40 && file2.getName().endsWith(str)) {
                    return file2;
                }
                Log.e(f120795a, "getReadableFileFromFiles:file length don't legal" + file2.length());
                deleteFile(file2.getName());
            }
        }
        return null;
    }

    public double checkSize(String str) {
        File fileM127146a = m127146a();
        double dM127144a = 0.0d;
        if (fileM127146a != null && fileM127146a.isDirectory()) {
            File[] fileArrListFiles = fileM127146a.listFiles();
            for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                File file = fileArrListFiles[i11];
                if (file != null && file.getName().contains(str)) {
                    dM127144a += m127144a(fileArrListFiles[i11].length());
                }
            }
        }
        return dM127144a;
    }

    public boolean deleteFile(String str) {
        File[] fileArrListFiles = m127146a().listFiles();
        boolean zDelete = false;
        for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
            File file = fileArrListFiles[i11];
            if (file != null && file.getName().contains(str)) {
                zDelete = fileArrListFiles[i11].delete();
            }
        }
        return zDelete;
    }

    public <T extends IReader> T readFile(String str, Class<T> cls) throws Throwable {
        FileInputStream fileInputStreamOpenRead;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        T t11;
        File fileM127154d = m127154d(m127146a(), str);
        Closeable closeable = null;
        if (fileM127154d == null) {
            return null;
        }
        try {
            fileInputStreamOpenRead = new AtomicFile(fileM127154d).openRead();
        } catch (IOException e11) {
            SLog.error(UmengText.CACHE.CACHEFILE, e11);
            deleteFile(fileM127154d.getName());
            fileInputStreamOpenRead = null;
        }
        if (fileInputStreamOpenRead == null) {
            return null;
        }
        try {
            t11 = (T) m127145a(fileM127154d.getName(), cls);
            inputStreamReader = new InputStreamReader(fileInputStreamOpenRead);
        } catch (IOException e12) {
            e = e12;
            inputStreamReader = null;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
            m127149a(fileInputStreamOpenRead);
            m127149a(closeable);
            m127149a(bufferedReader);
            throw th;
        }
        try {
            bufferedReader = new BufferedReader(inputStreamReader);
            try {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    int i11 = 0;
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        i11++;
                        Log.d(f120795a, "read file:" + i11 + line);
                        if (!TextUtils.isEmpty(line)) {
                            try {
                                sb2.append(line);
                            } catch (Exception e13) {
                                SLog.error(UmengText.CACHE.CACHEFILE, e13);
                            }
                        }
                    }
                    if (t11 != null) {
                        t11.create(sb2.toString());
                    }
                    m127149a(fileInputStreamOpenRead);
                    m127149a(inputStreamReader);
                    m127149a(bufferedReader);
                    return t11;
                } catch (IOException e14) {
                    e = e14;
                    SLog.error(UmengText.CACHE.CACHEFILE, e);
                    m127149a(fileInputStreamOpenRead);
                    m127149a(inputStreamReader);
                    m127149a(bufferedReader);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                closeable = inputStreamReader;
                m127149a(fileInputStreamOpenRead);
                m127149a(closeable);
                m127149a(bufferedReader);
                throw th;
            }
        } catch (IOException e15) {
            e = e15;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            closeable = inputStreamReader;
            m127149a(fileInputStreamOpenRead);
            m127149a(closeable);
            m127149a(bufferedReader);
            throw th;
        }
    }

    public boolean save(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStreamStartWrite;
        OutputStreamWriter outputStreamWriter;
        BufferedWriter bufferedWriter;
        File fileM127151b = m127151b(m127146a(), str2);
        boolean z11 = false;
        if (fileM127151b == null) {
            return false;
        }
        AtomicFile atomicFile = new AtomicFile(fileM127151b);
        Closeable closeable = null;
        try {
            fileOutputStreamStartWrite = atomicFile.startWrite(true);
        } catch (IOException e11) {
            SLog.error(UmengText.CACHE.CACHEFILE, e11);
            deleteFile(fileM127151b.getName());
            fileOutputStreamStartWrite = null;
        }
        if (fileOutputStreamStartWrite == null) {
            return false;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                outputStreamWriter = new OutputStreamWriter(fileOutputStreamStartWrite);
                try {
                    try {
                        bufferedWriter = new BufferedWriter(outputStreamWriter);
                    } catch (IOException e12) {
                        e = e12;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bufferedWriter.write(str);
                    bufferedWriter.newLine();
                    bufferedWriter.flush();
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    closeable = bufferedWriter;
                    z11 = true;
                } catch (IOException e13) {
                    e = e13;
                    closeable = bufferedWriter;
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                    SLog.error(UmengText.CACHE.CACHEFILE, e);
                    m127149a(closeable);
                    m127149a(outputStreamWriter);
                    m127149a(fileOutputStreamStartWrite);
                    return z11;
                } catch (Throwable th3) {
                    th = th3;
                    closeable = bufferedWriter;
                    m127149a(closeable);
                    m127149a(outputStreamWriter);
                    m127149a(fileOutputStreamStartWrite);
                    throw th;
                }
            } else {
                outputStreamWriter = null;
            }
        } catch (IOException e14) {
            e = e14;
            outputStreamWriter = null;
        } catch (Throwable th4) {
            th = th4;
            outputStreamWriter = null;
        }
        m127149a(closeable);
        m127149a(outputStreamWriter);
        m127149a(fileOutputStreamStartWrite);
        return z11;
    }

    /* renamed from: a */
    private File m127147a(File file, String str) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        return new File(file, m127148a(str));
    }

    /* renamed from: b */
    private Comparator<File> m127152b() {
        return new Comparator<File>() { // from class: com.umeng.socialize.net.dplus.cache1.CacheExector.1
            @Override // java.util.Comparator
            public int compare(File file, File file2) {
                return Long.valueOf(file.length()).compareTo(Long.valueOf(file2.length()));
            }
        };
    }

    /* renamed from: a */
    private String m127148a(String str) {
        return String.valueOf(System.currentTimeMillis()) + str;
    }

    /* renamed from: a */
    private File[] m127150a(File file) {
        if (file == null || !file.isDirectory()) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        Arrays.sort(fileArrListFiles, m127152b());
        return fileArrListFiles;
    }

    /* renamed from: a */
    private void m127149a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e11) {
                SLog.error(UmengText.CACHE.CACHEFILE, e11);
            }
        }
    }

    /* renamed from: a */
    private <T extends IReader> T m127145a(String str, Class<T> cls) {
        try {
            return cls.getConstructor(String.class).newInstance(str);
        } catch (Throwable th2) {
            SLog.error(UmengText.CACHE.CACHEFILE, th2);
            return null;
        }
    }
}
