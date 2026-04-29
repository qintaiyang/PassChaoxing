package anetwork.channel.download;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.InterfaceC2722a;
import anetwork.channel.aidl.InterfaceC2738f;
import anetwork.channel.entity.C2755c;
import anetwork.channel.http.NetworkSdkSetting;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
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
import p754m.InterfaceC37577a;
import p845p.C38850a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.download.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2751a {

    /* renamed from: e */
    public static final String f2577e = "anet.DownloadManager";

    /* renamed from: f */
    public static final int f2578f = -100;

    /* renamed from: g */
    public static final int f2579g = -101;

    /* renamed from: h */
    public static final int f2580h = -102;

    /* renamed from: i */
    public static final int f2581i = -103;

    /* renamed from: j */
    public static final int f2582j = -104;

    /* renamed from: k */
    public static final int f2583k = -105;

    /* renamed from: l */
    public static final int f2584l = -106;

    /* renamed from: a */
    public SparseArray<c> f2585a;

    /* renamed from: b */
    public AtomicInteger f2586b;

    /* renamed from: c */
    public ThreadPoolExecutor f2587c;

    /* renamed from: d */
    public Context f2588d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.download.a$a */
    public interface a {
        /* renamed from: a */
        void m2753a(int i11, String str);

        /* renamed from: b */
        void m2754b(int i11, int i12, String str);

        /* renamed from: c */
        void m2755c(int i11, long j11, long j12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.download.a$b */
    public static class b {

        /* renamed from: a */
        public static C2751a f2589a = new C2751a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: anetwork.channel.download.a$c */
    public class c implements Runnable {

        /* renamed from: a */
        final int f2590a;

        /* renamed from: b */
        final URL f2591b;

        /* renamed from: d */
        private final String f2593d;

        /* renamed from: e */
        private final CopyOnWriteArrayList<a> f2594e;

        /* renamed from: i */
        private boolean f2598i;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: f */
        private final AtomicBoolean f2595f = new AtomicBoolean(false);

        /* renamed from: g */
        private final AtomicBoolean f2596g = new AtomicBoolean(false);

        /* renamed from: h */
        private volatile InterfaceC2722a f2597h = null;

        /* renamed from: a */
        public boolean m2763a(a aVar) {
            if (this.f2596g.get()) {
                return false;
            }
            this.f2594e.add(aVar);
            return true;
        }

        public c(URL url, String str, String str2, a aVar) {
            this.f2598i = true;
            this.f2590a = C2751a.this.f2586b.getAndIncrement();
            this.f2591b = url;
            str2 = TextUtils.isEmpty(str2) ? m2757a(url) : str2;
            if (TextUtils.isEmpty(str)) {
                this.f2593d = C2751a.this.m2749f(str2);
            } else {
                if (str.endsWith("/")) {
                    this.f2593d = str + str2;
                } else {
                    this.f2593d = str + '/' + str2;
                }
                if (str.startsWith("/data/user") || str.startsWith("/data/data")) {
                    this.f2598i = false;
                }
            }
            CopyOnWriteArrayList<a> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f2594e = copyOnWriteArrayList;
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
            InterfaceC2738f interfaceC2738f;
            BufferedOutputStream bufferedOutputStream;
            InterfaceC2738f inputStream;
            long j11;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f2595f.get()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                try {
                    File fileM2746b = C2751a.this.m2746b(this.f2591b.toString(), this.f2598i);
                    boolean zExists = fileM2746b.exists();
                    C2755c c2755c = new C2755c(this.f2591b);
                    c2755c.mo2767B(0);
                    c2755c.setFollowRedirects(true);
                    if (zExists) {
                        c2755c.addHeader("Range", "bytes=" + fileM2746b.length() + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    }
                    C38850a c38850a = new C38850a(C2751a.this.f2588d);
                    this.f2597h = c38850a.mo2695a(c2755c, null);
                    int statusCode = this.f2597h.getStatusCode();
                    if (statusCode > 0 && (statusCode == 200 || statusCode == 206 || statusCode == 416)) {
                        if (zExists) {
                            if (statusCode == 416) {
                                m2761a(c2755c.mo2769a());
                                if (this.f2595f.get()) {
                                    synchronized (C2751a.this.f2585a) {
                                        try {
                                            C2751a.this.f2585a.remove(this.f2590a);
                                        } finally {
                                        }
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                this.f2597h = c38850a.mo2695a(c2755c, null);
                                zExists = false;
                            }
                            if (statusCode == 200) {
                                zExists = false;
                            }
                        }
                        if (this.f2595f.get()) {
                            synchronized (C2751a.this.f2585a) {
                                try {
                                    C2751a.this.f2585a.remove(this.f2590a);
                                } finally {
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (zExists) {
                            RandomAccessFile randomAccessFile2 = new RandomAccessFile(fileM2746b, "rw");
                            try {
                                long length = randomAccessFile2.length();
                                randomAccessFile2.seek(length);
                                randomAccessFile = randomAccessFile2;
                                bufferedOutputStream = new BufferedOutputStream(Channels.newOutputStream(randomAccessFile2.getChannel()));
                                j11 = length;
                            } catch (Exception e11) {
                                e = e11;
                                inputStream = null;
                                randomAccessFile = randomAccessFile2;
                                bufferedOutputStream = null;
                                ALog.m2653e(C2751a.f2577e, "file download failed!", null, e, new Object[0]);
                                m2758a(-104, e.toString());
                                if (bufferedOutputStream != null) {
                                }
                                if (randomAccessFile != null) {
                                }
                                if (inputStream != null) {
                                }
                                synchronized (C2751a.this.f2585a) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                interfaceC2738f = null;
                                randomAccessFile = randomAccessFile2;
                                if (bufferedOutputStream2 != null) {
                                }
                                if (randomAccessFile != null) {
                                }
                                if (interfaceC2738f != null) {
                                }
                                synchronized (C2751a.this.f2585a) {
                                }
                            }
                        } else {
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileM2746b));
                            j11 = 0;
                            randomAccessFile = null;
                        }
                        try {
                            long jM2756a = m2756a(statusCode, this.f2597h.getConnHeadFields(), j11);
                            inputStream = this.f2597h.getInputStream();
                            try {
                                if (inputStream == null) {
                                    m2758a(-103, "input stream is null.");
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
                                    synchronized (C2751a.this.f2585a) {
                                        try {
                                            C2751a.this.f2585a.remove(this.f2590a);
                                        } finally {
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                        }
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                byte[] bArr = new byte[2048];
                                int i11 = 0;
                                while (true) {
                                    int i12 = inputStream.read(bArr);
                                    if (i12 == -1) {
                                        bufferedOutputStream.flush();
                                        if (this.f2595f.get()) {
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
                                            synchronized (C2751a.this.f2585a) {
                                                try {
                                                    C2751a.this.f2585a.remove(this.f2590a);
                                                } finally {
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                }
                                            }
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return;
                                        }
                                        if (fileM2746b.renameTo(new File(this.f2593d))) {
                                            m2760a(this.f2593d);
                                        } else {
                                            m2758a(-106, "file rename to " + this.f2593d + " failed");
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
                                        synchronized (C2751a.this.f2585a) {
                                            try {
                                                C2751a.this.f2585a.remove(this.f2590a);
                                            } finally {
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                            }
                                        }
                                    } else {
                                        if (this.f2595f.get()) {
                                            this.f2597h.cancel();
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
                                            synchronized (C2751a.this.f2585a) {
                                                try {
                                                    C2751a.this.f2585a.remove(this.f2590a);
                                                } finally {
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                }
                                            }
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return;
                                        }
                                        i11 += i12;
                                        bufferedOutputStream.write(bArr, 0, i12);
                                        m2759a(i11 + j11, jM2756a);
                                    }
                                }
                            } catch (Exception e12) {
                                e = e12;
                                ALog.m2653e(C2751a.f2577e, "file download failed!", null, e, new Object[0]);
                                m2758a(-104, e.toString());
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
                                synchronized (C2751a.this.f2585a) {
                                    try {
                                        C2751a.this.f2585a.remove(this.f2590a);
                                    } finally {
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            inputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC2738f = null;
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
                            if (interfaceC2738f != null) {
                                try {
                                    interfaceC2738f.close();
                                } catch (Exception unused18) {
                                }
                            }
                            synchronized (C2751a.this.f2585a) {
                                try {
                                    C2751a.this.f2585a.remove(this.f2590a);
                                } finally {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th;
                        }
                    }
                    m2758a(-102, "ResponseCode:" + statusCode);
                    synchronized (C2751a.this.f2585a) {
                        try {
                            C2751a.this.f2585a.remove(this.f2590a);
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Exception e14) {
                e = e14;
                bufferedOutputStream = null;
                randomAccessFile = null;
                inputStream = null;
            } catch (Throwable th5) {
                th = th5;
                randomAccessFile = null;
                interfaceC2738f = null;
            }
        }

        /* renamed from: a */
        public void m2762a() {
            this.f2595f.set(true);
            m2758a(-105, "download canceled.");
            if (this.f2597h != null) {
                try {
                    this.f2597h.cancel();
                } catch (RemoteException unused) {
                }
            }
        }

        /* renamed from: a */
        private void m2760a(String str) {
            if (this.f2596g.compareAndSet(false, true)) {
                Iterator<a> it = this.f2594e.iterator();
                while (it.hasNext()) {
                    it.next().m2753a(this.f2590a, str);
                }
            }
        }

        /* renamed from: a */
        private void m2758a(int i11, String str) {
            if (this.f2596g.compareAndSet(false, true)) {
                Iterator<a> it = this.f2594e.iterator();
                while (it.hasNext()) {
                    it.next().m2754b(this.f2590a, i11, str);
                }
            }
        }

        /* renamed from: a */
        private void m2759a(long j11, long j12) {
            if (this.f2596g.get()) {
                return;
            }
            Iterator<a> it = this.f2594e.iterator();
            while (it.hasNext()) {
                it.next().m2755c(this.f2590a, j11, j12);
            }
        }

        /* renamed from: a */
        private long m2756a(int i11, Map<String, List<String>> map, long j11) {
            int iLastIndexOf;
            try {
                if (i11 == 200) {
                    return Long.parseLong(HttpHelper.getSingleHeaderFieldByKey(map, "Content-Length"));
                }
                if (i11 != 206) {
                    return 0L;
                }
                String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, "Content-Range");
                long j12 = (singleHeaderFieldByKey == null || (iLastIndexOf = singleHeaderFieldByKey.lastIndexOf(47)) == -1) ? 0L : Long.parseLong(singleHeaderFieldByKey.substring(iLastIndexOf + 1));
                if (j12 != 0) {
                    return j12;
                }
                try {
                    return Long.parseLong(HttpHelper.getSingleHeaderFieldByKey(map, "Content-Length")) + j11;
                } catch (Exception unused) {
                    return j12;
                }
            } catch (Exception unused2) {
                return 0L;
            }
        }

        /* renamed from: a */
        private void m2761a(List<InterfaceC37577a> list) {
            if (list != null) {
                ListIterator<InterfaceC37577a> listIterator = list.listIterator();
                while (listIterator.hasNext()) {
                    if ("Range".equalsIgnoreCase(listIterator.next().getName())) {
                        listIterator.remove();
                        return;
                    }
                }
            }
        }

        /* renamed from: a */
        private String m2757a(URL url) {
            String path = url.getPath();
            int iLastIndexOf = path.lastIndexOf(47);
            String strSubstring = iLastIndexOf != -1 ? path.substring(iLastIndexOf + 1, path.length()) : null;
            return (TextUtils.isEmpty(strSubstring) && (strSubstring = StringUtils.md5ToHex(url.toString())) == null) ? url.getFile() : strSubstring;
        }
    }

    /* renamed from: h */
    public int m2751h(String str, String str2, a aVar) {
        return m2752i(str, null, str2, aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (r1.m2763a(r14) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        r12 = r1.f2590a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
    
        return r12;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m2752i(String str, String str2, String str3, a aVar) throws Throwable {
        Throwable th2;
        int i11 = 0;
        if (ALog.isPrintLog(2)) {
            ALog.m2655i(f2577e, "enqueue", null, "folder", str2, "filename", str3, "url", str);
        }
        if (this.f2588d == null) {
            ALog.m2654e(f2577e, "network sdk not initialized.", null, new Object[0]);
            return -1;
        }
        try {
            URL url = new URL(str);
            if (!TextUtils.isEmpty(str2) && !m2748e(str2)) {
                ALog.m2654e(f2577e, "file folder invalid.", null, new Object[0]);
                if (aVar != null) {
                    aVar.m2754b(-1, -101, "file folder path invalid");
                }
                return -1;
            }
            synchronized (this.f2585a) {
                try {
                    try {
                        int size = this.f2585a.size();
                        while (true) {
                            if (i11 >= size) {
                                break;
                            }
                            try {
                                c cVarValueAt = this.f2585a.valueAt(i11);
                                if (url.equals(cVarValueAt.f2591b)) {
                                    break;
                                }
                                i11++;
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        c cVar = new c(url, str2, str3, aVar);
                        this.f2585a.put(cVar.f2590a, cVar);
                        this.f2587c.submit(cVar);
                        return cVar.f2590a;
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th2 = th;
                    throw th2;
                }
            }
        } catch (MalformedURLException e11) {
            ALog.m2653e(f2577e, "url invalid.", null, e11, new Object[0]);
            if (aVar != null) {
                aVar.m2754b(-1, -100, "url invalid");
            }
            return -1;
        }
    }

    public C2751a() {
        this.f2585a = new SparseArray<>(6);
        this.f2586b = new AtomicInteger(0);
        this.f2587c = new ThreadPoolExecutor(2, 2, 30L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        this.f2588d = null;
        this.f2588d = NetworkSdkSetting.getContext();
        this.f2587c.allowCoreThreadTimeOut(true);
        m2747d();
    }

    /* renamed from: j */
    public static C2751a m2745j() {
        return b.f2589a;
    }

    /* renamed from: d */
    public final void m2747d() {
        if (this.f2588d != null) {
            File file = new File(this.f2588d.getExternalFilesDir(null), "downloads");
            if (file.exists()) {
                return;
            }
            file.mkdir();
        }
    }

    /* renamed from: e */
    public final boolean m2748e(String str) {
        if (this.f2588d != null) {
            try {
                File file = new File(str);
                if (file.exists()) {
                    return true;
                }
                return file.mkdir();
            } catch (Exception unused) {
                ALog.m2654e(f2577e, "create folder failed", null, "folder", str);
            }
        }
        return false;
    }

    /* renamed from: f */
    public final String m2749f(String str) {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f2588d.getExternalFilesDir(null));
        sb2.append("/");
        sb2.append("downloads");
        sb2.append("/");
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: g */
    public void m2750g(int i11) {
        synchronized (this.f2585a) {
            try {
                c cVar = this.f2585a.get(i11);
                if (cVar != null) {
                    if (ALog.isPrintLog(2)) {
                        ALog.m2655i(f2577e, "try cancel task" + i11 + " url=" + cVar.f2591b.toString(), null, new Object[0]);
                    }
                    this.f2585a.remove(i11);
                    cVar.m2762a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final File m2746b(String str, boolean z11) {
        String strMd5ToHex = StringUtils.md5ToHex(str);
        if (strMd5ToHex != null) {
            str = strMd5ToHex;
        }
        if (z11) {
            return new File(this.f2588d.getExternalCacheDir(), str);
        }
        return new File(this.f2588d.getCacheDir(), str);
    }
}
