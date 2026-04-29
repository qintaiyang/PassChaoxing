package anetwork.channel.download;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.InterfaceC2527a;
import anetwork.channel.aidl.InterfaceC2543f;
import anetwork.channel.entity.C2560c;
import anetwork.channel.http.NetworkSdkSetting;
import com.arthenica.ffmpegkit.C4032p;
import com.baidu.speech.utils.auth.RangeFileAsyncHttpResponseHandler;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.Channels;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p271m.InterfaceC6196a;
import p306p.C6579a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.download.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2556a {

    /* renamed from: e */
    public static final String f1847e = "anet.DownloadManager";

    /* renamed from: f */
    public static final int f1848f = -100;

    /* renamed from: g */
    public static final int f1849g = -101;

    /* renamed from: h */
    public static final int f1850h = -102;

    /* renamed from: i */
    public static final int f1851i = -103;

    /* renamed from: j */
    public static final int f1852j = -104;

    /* renamed from: k */
    public static final int f1853k = -105;

    /* renamed from: l */
    public static final int f1854l = -106;

    /* renamed from: a */
    public SparseArray<c> f1855a;

    /* renamed from: b */
    public AtomicInteger f1856b;

    /* renamed from: c */
    public ThreadPoolExecutor f1857c;

    /* renamed from: d */
    public Context f1858d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.download.a$a */
    public interface a {
        /* renamed from: a */
        void m1817a(int i9, String str);

        /* renamed from: b */
        void m1818b(int i9, int i10, String str);

        /* renamed from: c */
        void m1819c(int i9, long j9, long j10);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.download.a$b */
    public static class b {

        /* renamed from: a */
        public static C2556a f1859a = new C2556a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: anetwork.channel.download.a$c */
    public class c implements Runnable {

        /* renamed from: a */
        final int f1860a;

        /* renamed from: b */
        final URL f1861b;

        /* renamed from: d */
        private final String f1863d;

        /* renamed from: e */
        private final CopyOnWriteArrayList<a> f1864e;

        /* renamed from: i */
        private boolean f1868i;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: f */
        private final AtomicBoolean f1865f = new AtomicBoolean(false);

        /* renamed from: g */
        private final AtomicBoolean f1866g = new AtomicBoolean(false);

        /* renamed from: h */
        private volatile InterfaceC2527a f1867h = null;

        /* renamed from: a */
        public boolean m1827a(a aVar) {
            if (this.f1866g.get()) {
                return false;
            }
            this.f1864e.add(aVar);
            return true;
        }

        public c(URL url, String str, String str2, a aVar) {
            this.f1868i = true;
            this.f1860a = C2556a.this.f1856b.getAndIncrement();
            this.f1861b = url;
            str2 = TextUtils.isEmpty(str2) ? m1821a(url) : str2;
            if (TextUtils.isEmpty(str)) {
                this.f1863d = C2556a.this.m1813f(str2);
            } else {
                if (str.endsWith("/")) {
                    this.f1863d = str + str2;
                } else {
                    this.f1863d = str + '/' + str2;
                }
                if (str.startsWith("/data/user") || str.startsWith("/data/data")) {
                    this.f1868i = false;
                }
            }
            CopyOnWriteArrayList<a> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f1864e = copyOnWriteArrayList;
            copyOnWriteArrayList.add(aVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:219:0x0298 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:227:0x02ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:231:0x0289 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:238:0x0290 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:246:0x02bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:248:0x02c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:259:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:265:0x0282 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            RandomAccessFile randomAccessFile;
            InterfaceC2543f interfaceC2543f;
            BufferedOutputStream bufferedOutputStream;
            InterfaceC2543f inputStream;
            long j9;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f1865f.get()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                try {
                    File fileM1810b = C2556a.this.m1810b(this.f1861b.toString(), this.f1868i);
                    boolean zExists = fileM1810b.exists();
                    C2560c c2560c = new C2560c(this.f1861b);
                    c2560c.mo1831B(0);
                    c2560c.setFollowRedirects(true);
                    if (zExists) {
                        c2560c.addHeader("Range", "bytes=" + fileM1810b.length() + "-");
                    }
                    C6579a c6579a = new C6579a(C2556a.this.f1858d);
                    this.f1867h = c6579a.mo1759a(c2560c, null);
                    int statusCode = this.f1867h.getStatusCode();
                    if (statusCode > 0 && (statusCode == 200 || statusCode == 206 || statusCode == 416)) {
                        if (zExists) {
                            if (statusCode == 416) {
                                m1825a(c2560c.mo1833a());
                                if (this.f1865f.get()) {
                                    synchronized (C2556a.this.f1855a) {
                                        try {
                                            C2556a.this.f1855a.remove(this.f1860a);
                                        } finally {
                                        }
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                this.f1867h = c6579a.mo1759a(c2560c, null);
                                zExists = false;
                            }
                            if (statusCode == 200) {
                                zExists = false;
                            }
                        }
                        if (this.f1865f.get()) {
                            synchronized (C2556a.this.f1855a) {
                                try {
                                    C2556a.this.f1855a.remove(this.f1860a);
                                } finally {
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (zExists) {
                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(fileM1810b, "rw");
                            try {
                                long length = randomAccessFile2.length();
                                randomAccessFile2.seek(length);
                                randomAccessFile = randomAccessFile2;
                                bufferedOutputStream = new BufferedOutputStream(Channels.newOutputStream(randomAccessFile2.getChannel()));
                                j9 = length;
                            } catch (Exception e10) {
                                e = e10;
                                inputStream = null;
                                randomAccessFile = randomAccessFile2;
                                bufferedOutputStream = null;
                                ALog.m1717e(C2556a.f1847e, "file download failed!", null, e, new Object[0]);
                                m1822a(-104, e.toString());
                                if (bufferedOutputStream != null) {
                                }
                                if (randomAccessFile != null) {
                                }
                                if (inputStream != null) {
                                }
                                synchronized (C2556a.this.f1855a) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                interfaceC2543f = null;
                                randomAccessFile = randomAccessFile2;
                                if (bufferedOutputStream2 != null) {
                                }
                                if (randomAccessFile != null) {
                                }
                                if (interfaceC2543f != null) {
                                }
                                synchronized (C2556a.this.f1855a) {
                                }
                            }
                        } else {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileM1810b));
                            j9 = 0;
                            randomAccessFile = null;
                        }
                        try {
                            long jM1820a = m1820a(statusCode, this.f1867h.getConnHeadFields(), j9);
                            inputStream = this.f1867h.getInputStream();
                            try {
                                if (inputStream == null) {
                                    m1822a(-103, "input stream is null.");
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (Exception unused) {
                                    }
                                    if (randomAccessFile != null) {
                                        try {
                                            randomAccessFile.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    synchronized (C2556a.this.f1855a) {
                                        try {
                                            C2556a.this.f1855a.remove(this.f1860a);
                                        } finally {
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                        }
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                byte[] bArr = new byte[2048];
                                int i9 = 0;
                                while (true) {
                                    int i10 = inputStream.read(bArr);
                                    if (i10 == -1) {
                                        bufferedOutputStream.flush();
                                        if (this.f1865f.get()) {
                                            try {
                                                bufferedOutputStream.close();
                                            } catch (Exception unused4) {
                                            }
                                            if (randomAccessFile != null) {
                                                try {
                                                    randomAccessFile.close();
                                                } catch (Exception unused5) {
                                                }
                                            }
                                            try {
                                                inputStream.close();
                                            } catch (Exception unused6) {
                                            }
                                            synchronized (C2556a.this.f1855a) {
                                                try {
                                                    C2556a.this.f1855a.remove(this.f1860a);
                                                } finally {
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                }
                                            }
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return;
                                        }
                                        if (fileM1810b.renameTo(new File(this.f1863d))) {
                                            m1824a(this.f1863d);
                                        } else {
                                            m1822a(-106, "file rename to " + this.f1863d + " failed");
                                        }
                                        try {
                                            bufferedOutputStream.close();
                                        } catch (Exception unused7) {
                                        }
                                        if (randomAccessFile != null) {
                                            try {
                                                randomAccessFile.close();
                                            } catch (Exception unused8) {
                                            }
                                        }
                                        try {
                                            inputStream.close();
                                        } catch (Exception unused9) {
                                        }
                                        synchronized (C2556a.this.f1855a) {
                                            try {
                                                C2556a.this.f1855a.remove(this.f1860a);
                                            } finally {
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                            }
                                        }
                                    } else {
                                        if (this.f1865f.get()) {
                                            this.f1867h.cancel();
                                            try {
                                                bufferedOutputStream.close();
                                            } catch (Exception unused10) {
                                            }
                                            if (randomAccessFile != null) {
                                                try {
                                                    randomAccessFile.close();
                                                } catch (Exception unused11) {
                                                }
                                            }
                                            try {
                                                inputStream.close();
                                            } catch (Exception unused12) {
                                            }
                                            synchronized (C2556a.this.f1855a) {
                                                try {
                                                    C2556a.this.f1855a.remove(this.f1860a);
                                                } finally {
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                }
                                            }
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return;
                                        }
                                        i9 += i10;
                                        bufferedOutputStream.write(bArr, 0, i10);
                                        m1823a(i9 + j9, jM1820a);
                                    }
                                }
                            } catch (Exception e11) {
                                e = e11;
                                ALog.m1717e(C2556a.f1847e, "file download failed!", null, e, new Object[0]);
                                m1822a(-104, e.toString());
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (Exception unused13) {
                                    }
                                }
                                if (randomAccessFile != null) {
                                    try {
                                        randomAccessFile.close();
                                    } catch (Exception unused14) {
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Exception unused15) {
                                    }
                                }
                                synchronized (C2556a.this.f1855a) {
                                    try {
                                        C2556a.this.f1855a.remove(this.f1860a);
                                    } finally {
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            inputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC2543f = null;
                            bufferedOutputStream2 = bufferedOutputStream;
                            if (bufferedOutputStream2 != null) {
                                try {
                                    bufferedOutputStream2.close();
                                } catch (Exception unused16) {
                                }
                            }
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (Exception unused17) {
                                }
                            }
                            if (interfaceC2543f != null) {
                                try {
                                    interfaceC2543f.close();
                                } catch (Exception unused18) {
                                }
                            }
                            synchronized (C2556a.this.f1855a) {
                                try {
                                    C2556a.this.f1855a.remove(this.f1860a);
                                } finally {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th;
                        }
                    }
                    m1822a(-102, "ResponseCode:" + statusCode);
                    synchronized (C2556a.this.f1855a) {
                        try {
                            C2556a.this.f1855a.remove(this.f1860a);
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e13) {
                e = e13;
                bufferedOutputStream = null;
                randomAccessFile = null;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = null;
                interfaceC2543f = null;
            }
        }

        /* renamed from: a */
        public void m1826a() {
            this.f1865f.set(true);
            m1822a(-105, "download canceled.");
            if (this.f1867h != null) {
                try {
                    this.f1867h.cancel();
                } catch (RemoteException unused) {
                }
            }
        }

        /* renamed from: a */
        private void m1824a(String str) {
            if (this.f1866g.compareAndSet(false, true)) {
                Iterator<a> it = this.f1864e.iterator();
                while (it.hasNext()) {
                    it.next().m1817a(this.f1860a, str);
                }
            }
        }

        /* renamed from: a */
        private void m1822a(int i9, String str) {
            if (this.f1866g.compareAndSet(false, true)) {
                Iterator<a> it = this.f1864e.iterator();
                while (it.hasNext()) {
                    it.next().m1818b(this.f1860a, i9, str);
                }
            }
        }

        /* renamed from: a */
        private void m1823a(long j9, long j10) {
            if (this.f1866g.get()) {
                return;
            }
            Iterator<a> it = this.f1864e.iterator();
            while (it.hasNext()) {
                it.next().m1819c(this.f1860a, j9, j10);
            }
        }

        /* renamed from: a */
        private long m1820a(int i9, Map<String, List<String>> map, long j9) {
            int iLastIndexOf;
            try {
                if (i9 == 200) {
                    return Long.parseLong(HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.CONTENT_LENGTH));
                }
                if (i9 != 206) {
                    return 0L;
                }
                String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, RangeFileAsyncHttpResponseHandler.HEADER_CONTENT_RANGE);
                long j10 = (singleHeaderFieldByKey == null || (iLastIndexOf = singleHeaderFieldByKey.lastIndexOf(47)) == -1) ? 0L : Long.parseLong(singleHeaderFieldByKey.substring(iLastIndexOf + 1));
                if (j10 != 0) {
                    return j10;
                }
                try {
                    return Long.parseLong(HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.CONTENT_LENGTH)) + j9;
                } catch (Exception unused) {
                    return j10;
                }
            } catch (Exception unused2) {
                return 0L;
            }
        }

        /* renamed from: a */
        private void m1825a(List<InterfaceC6196a> list) {
            if (list != null) {
                ListIterator<InterfaceC6196a> listIterator = list.listIterator();
                while (listIterator.hasNext()) {
                    if ("Range".equalsIgnoreCase(listIterator.next().getName())) {
                        listIterator.remove();
                        return;
                    }
                }
            }
        }

        /* renamed from: a */
        private String m1821a(URL url) {
            String path = url.getPath();
            int iLastIndexOf = path.lastIndexOf(47);
            String strSubstring = iLastIndexOf != -1 ? path.substring(iLastIndexOf + 1, path.length()) : null;
            return (TextUtils.isEmpty(strSubstring) && (strSubstring = StringUtils.md5ToHex(url.toString())) == null) ? url.getFile() : strSubstring;
        }
    }

    /* renamed from: h */
    public int m1815h(String str, String str2, a aVar) {
        return m1816i(str, null, str2, aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (r1.m1827a(r14) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        r12 = r1.f1860a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
    
        return r12;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m1816i(String str, String str2, String str3, a aVar) throws Throwable {
        Throwable th;
        int i9 = 0;
        if (ALog.isPrintLog(2)) {
            ALog.m1719i(f1847e, "enqueue", null, "folder", str2, C4032p.f8177e, str3, "url", str);
        }
        if (this.f1858d == null) {
            ALog.m1718e(f1847e, "network sdk not initialized.", null, new Object[0]);
            return -1;
        }
        try {
            URL url = new URL(str);
            if (!TextUtils.isEmpty(str2) && !m1812e(str2)) {
                ALog.m1718e(f1847e, "file folder invalid.", null, new Object[0]);
                if (aVar != null) {
                    aVar.m1818b(-1, -101, "file folder path invalid");
                }
                return -1;
            }
            synchronized (this.f1855a) {
                try {
                    try {
                        int size = this.f1855a.size();
                        while (true) {
                            if (i9 >= size) {
                                break;
                            }
                            try {
                                c cVarValueAt = this.f1855a.valueAt(i9);
                                if (url.equals(cVarValueAt.f1861b)) {
                                    break;
                                }
                                i9++;
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        c cVar = new c(url, str2, str3, aVar);
                        this.f1855a.put(cVar.f1860a, cVar);
                        this.f1857c.submit(cVar);
                        return cVar.f1860a;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    throw th;
                }
            }
        } catch (MalformedURLException e10) {
            ALog.m1717e(f1847e, "url invalid.", null, e10, new Object[0]);
            if (aVar != null) {
                aVar.m1818b(-1, -100, "url invalid");
            }
            return -1;
        }
    }

    public C2556a() {
        this.f1855a = new SparseArray<>(6);
        this.f1856b = new AtomicInteger(0);
        this.f1857c = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.f1858d = null;
        this.f1858d = NetworkSdkSetting.getContext();
        this.f1857c.allowCoreThreadTimeOut(true);
        m1811d();
    }

    /* renamed from: j */
    public static C2556a m1809j() {
        return b.f1859a;
    }

    /* renamed from: d */
    public final void m1811d() {
        if (this.f1858d != null) {
            File file = new File(this.f1858d.getExternalFilesDir(null), "downloads");
            if (file.exists()) {
                return;
            }
            file.mkdir();
        }
    }

    /* renamed from: e */
    public final boolean m1812e(String str) {
        if (this.f1858d != null) {
            try {
                File file = new File(str);
                if (file.exists()) {
                    return true;
                }
                return file.mkdir();
            } catch (Exception unused) {
                ALog.m1718e(f1847e, "create folder failed", null, "folder", str);
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m1813f(String str) {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f1858d.getExternalFilesDir(null));
        sb.append("/");
        sb.append("downloads");
        sb.append("/");
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: g */
    public void m1814g(int i9) {
        synchronized (this.f1855a) {
            try {
                c cVar = this.f1855a.get(i9);
                if (cVar != null) {
                    if (ALog.isPrintLog(2)) {
                        ALog.m1719i(f1847e, "try cancel task" + i9 + " url=" + cVar.f1861b.toString(), null, new Object[0]);
                    }
                    this.f1855a.remove(i9);
                    cVar.m1826a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final File m1810b(String str, boolean z9) {
        String strMd5ToHex = StringUtils.md5ToHex(str);
        if (strMd5ToHex != null) {
            str = strMd5ToHex;
        }
        if (z9) {
            return new File(this.f1858d.getExternalCacheDir(), str);
        }
        return new File(this.f1858d.getCacheDir(), str);
    }
}
