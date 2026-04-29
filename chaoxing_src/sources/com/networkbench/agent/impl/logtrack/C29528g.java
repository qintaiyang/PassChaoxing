package com.networkbench.agent.impl.logtrack;

import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.logtrack.C29526e;
import com.networkbench.agent.impl.logtrack.SendLogRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.logtrack.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C29528g extends Thread {

    /* renamed from: u */
    private static final String f111421u = "LoganThread";

    /* renamed from: v */
    private static final int f111422v = 60000;

    /* renamed from: w */
    private static final long f111423w = 86400000;

    /* renamed from: x */
    private static final int f111424x = 1024;

    /* renamed from: d */
    private long f111428d;

    /* renamed from: e */
    private volatile boolean f111429e;

    /* renamed from: f */
    private File f111430f;

    /* renamed from: g */
    private boolean f111431g;

    /* renamed from: h */
    private long f111432h;

    /* renamed from: i */
    private C29527f f111433i;

    /* renamed from: j */
    private ConcurrentLinkedQueue<C29526e> f111434j;

    /* renamed from: k */
    private String f111435k;

    /* renamed from: l */
    private String f111436l;

    /* renamed from: m */
    private long f111437m;

    /* renamed from: n */
    private long f111438n;

    /* renamed from: o */
    private long f111439o;

    /* renamed from: p */
    private String f111440p;

    /* renamed from: q */
    private String f111441q;

    /* renamed from: r */
    private int f111442r;

    /* renamed from: t */
    private ExecutorService f111444t;

    /* renamed from: a */
    private final Object f111425a = new Object();

    /* renamed from: b */
    private final Object f111426b = new Object();

    /* renamed from: c */
    private volatile boolean f111427c = true;

    /* renamed from: s */
    private ConcurrentLinkedQueue<C29526e> f111443s = new ConcurrentLinkedQueue<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.logtrack.g$a */
    public class a implements OnLoganProtocolStatus {
        public a() {
        }

        @Override // com.networkbench.agent.impl.logtrack.OnLoganProtocolStatus
        public void loganProtocolStatus(String str, int i11) {
            Logan.m118685a(str, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.logtrack.g$b */
    public class b implements SendLogRunnable.OnSendLogCallBackListener {
        public b() {
        }

        @Override // com.networkbench.agent.impl.logtrack.SendLogRunnable.OnSendLogCallBackListener
        public void onCallBack(int i11) {
            synchronized (C29528g.this.f111426b) {
                try {
                    C29528g.this.f111442r = i11;
                    if (i11 == 10002) {
                        C29528g.this.f111434j.addAll(C29528g.this.f111443s);
                        C29528g.this.f111443s.clear();
                        C29528g.this.m118749d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.logtrack.g$c */
    public class c implements ThreadFactory {
        public c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(Thread.currentThread().getThreadGroup(), runnable, "logan-thread-send-log", 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    /* renamed from: e */
    public void m118750e() {
        this.f111427c = false;
        if (this.f111429e) {
            return;
        }
        synchronized (this.f111425a) {
            this.f111425a.notify();
        }
    }

    /* renamed from: b */
    private boolean m118745b(C29529h c29529h) {
        if (Logan.f111339c) {
            Log.d(f111421u, "prepare log file");
        }
        if (!m118741a(c29529h.f111449b)) {
            c29529h.f111450c = "";
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f111436l);
        String str = File.separator;
        sb2.append(str);
        sb2.append(c29529h.f111449b);
        String string = sb2.toString();
        if (!c29529h.f111449b.equals(String.valueOf(C29531j.m118757a()))) {
            c29529h.f111450c = string;
            return true;
        }
        m118736a();
        String str2 = this.f111436l + str + c29529h.f111449b + C29531j.f111457a;
        if (!m118742a(string, str2)) {
            return false;
        }
        c29529h.f111450c = str2;
        return true;
    }

    /* renamed from: c */
    private boolean m118747c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f111428d;
        return j11 < jCurrentTimeMillis && j11 + 86400000 > jCurrentTimeMillis;
    }

    /* renamed from: d */
    public void m118749d() {
        if (this.f111429e) {
            return;
        }
        synchronized (this.f111425a) {
            this.f111425a.notify();
        }
    }

    public C29528g(ConcurrentLinkedQueue<C29526e> concurrentLinkedQueue, String str, String str2, long j11, long j12, long j13, String str3, String str4) {
        this.f111434j = concurrentLinkedQueue;
        this.f111435k = str;
        this.f111436l = str2;
        this.f111437m = j11;
        this.f111438n = j12;
        this.f111439o = j13;
        this.f111440p = str3;
        this.f111441q = str4;
    }

    /* renamed from: a */
    private void m118738a(C29526e c29526e) {
        if (c29526e == null || !c29526e.m118732a()) {
            return;
        }
        if (this.f111433i == null) {
            C29527f c29527fM118733a = C29527f.m118733a();
            this.f111433i = c29527fM118733a;
            c29527fM118733a.setOnLoganProtocolStatus(new a());
            this.f111433i.logan_init(this.f111435k, this.f111436l, (int) this.f111438n, this.f111440p, this.f111441q);
            this.f111433i.logan_debug(Logan.f111339c);
        }
        C29526e.a aVar = c29526e.f111410a;
        if (aVar == C29526e.a.WRITE) {
            m118740a(c29526e.f111411b);
            return;
        }
        if (aVar == C29526e.a.SEND) {
            if (c29526e.f111412c.f111451d != null) {
                synchronized (this.f111426b) {
                    try {
                        if (this.f111442r == 10001) {
                            this.f111443s.add(c29526e);
                        } else {
                            m118739a(c29526e.f111412c);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            return;
        }
        if (aVar == C29526e.a.FLUSH) {
            m118736a();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        while (this.f111427c) {
            synchronized (this.f111425a) {
                try {
                    this.f111429e = true;
                    C29526e c29526ePoll = this.f111434j.poll();
                    if (c29526ePoll == null) {
                        this.f111429e = false;
                        this.f111425a.wait();
                        this.f111429e = true;
                    } else {
                        m118738a(c29526ePoll);
                    }
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                    this.f111429e = false;
                } finally {
                }
            }
        }
    }

    /* renamed from: b */
    private boolean m118744b() {
        try {
            StatFs statFs = new StatFs(this.f111436l);
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize()) > this.f111439o;
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private void m118736a() {
        if (Logan.f111339c) {
            Log.d(f111421u, "Logan flush start");
        }
        C29527f c29527f = this.f111433i;
        if (c29527f != null) {
            c29527f.logan_flush();
        }
    }

    /* renamed from: a */
    public void m118748a(int i11, long j11) {
        File[] fileArrM118760a;
        File file = new File(this.f111436l);
        if (!file.isDirectory() || (fileArrM118760a = C29531j.m118760a(file)) == null || fileArrM118760a.length <= 1) {
            return;
        }
        C29531j.m118759a(fileArrM118760a);
        int i12 = 0;
        boolean z11 = false;
        for (File file2 : fileArrM118760a) {
            if (file2.getName().equals(Long.toString(j11))) {
                z11 = true;
            }
        }
        if (fileArrM118760a.length >= i11) {
            if (fileArrM118760a.length == i11 && z11) {
                return;
            }
            while (i12 < (fileArrM118760a.length - i11) + 1) {
                if (!fileArrM118760a[i12].getName().equals(Long.toString(j11))) {
                    if (Logan.f111339c) {
                        Log.d(f111421u, "should delete file is " + fileArrM118760a[i12].getName() + ", currentDayMillS:" + j11);
                    }
                    fileArrM118760a[i12].delete();
                } else {
                    i12++;
                    if (fileArrM118760a.length > i12) {
                        if (Logan.f111339c) {
                            Log.d(f111421u, "should delete file is " + fileArrM118760a[i12].getName() + ", currentDayMillS:" + j11);
                        }
                        fileArrM118760a[i12].delete();
                    }
                }
                i12++;
            }
        }
    }

    /* renamed from: a */
    private void m118737a(long j11) {
        String[] list;
        File file = new File(this.f111436l);
        if (!file.isDirectory() || (list = file.list()) == null) {
            return;
        }
        for (String str : list) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split("\\.");
                    if (strArrSplit.length > 0 && Long.valueOf(strArrSplit[0]).longValue() <= j11 && strArrSplit.length == 1) {
                        new File(this.f111436l, str).delete();
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private void m118740a(C29532k c29532k) {
        if (Logan.f111339c) {
            Log.d(f111421u, "Logan write start");
        }
        if (this.f111430f == null) {
            this.f111430f = new File(this.f111436l);
        }
        if (!m118747c()) {
            long jM118757a = C29531j.m118757a();
            m118748a(7, jM118757a);
            this.f111428d = jM118757a;
            this.f111433i.logan_open(String.valueOf(jM118757a));
        }
        if (System.currentTimeMillis() - this.f111432h > 60000) {
            this.f111431g = m118744b();
        }
        this.f111432h = System.currentTimeMillis();
        if (this.f111431g) {
            this.f111433i.logan_write(c29532k.f111467i, c29532k.f111459a, c29532k.f111463e, c29532k.f111465g, c29532k.f111466h, c29532k.f111462d, c29532k.f111461c + "", c29532k.f111468j, c29532k.f111469k);
        }
    }

    /* renamed from: a */
    private void m118739a(C29529h c29529h) {
        if (Logan.f111339c) {
            Log.d(f111421u, "Logan send start");
        }
        if (TextUtils.isEmpty(this.f111436l) || c29529h == null || !c29529h.m118751a()) {
            return;
        }
        if (!m118745b(c29529h)) {
            if (Logan.f111339c) {
                Log.d(f111421u, "Logan prepare log file failed, can't find log file");
            }
        } else {
            c29529h.f111451d.m118721a(c29529h);
            c29529h.f111451d.m118720a(new b());
            this.f111442r = 10001;
            if (this.f111444t == null) {
                this.f111444t = Executors.newSingleThreadExecutor(new c());
            }
            this.f111444t.execute(c29529h.f111451d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m118742a(String str, String str2) throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        boolean z11 = false;
        FileInputStream fileInputStream2 = null;
        FileOutputStream fileOutputStream = null;
        fileInputStream2 = null;
        fileInputStream2 = null;
        fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(new File((String) str));
                } catch (Throwable th3) {
                    th2 = th3;
                    fileInputStream = fileInputStream2;
                    fileOutputStream = str;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (fileOutputStream == null) {
                        try {
                            fileOutputStream.close();
                            throw th2;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            throw th2;
                        }
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e13) {
                e = e13;
                str = 0;
            } catch (IOException e14) {
                e = e14;
                str = 0;
            } catch (Throwable th4) {
                th2 = th4;
                str = 0;
                fileInputStream = fileInputStream2;
                fileOutputStream = str;
                if (fileInputStream != null) {
                }
                if (fileOutputStream == null) {
                }
            }
            try {
                str = new FileOutputStream(new File(str2));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i11 = fileInputStream.read(bArr);
                        if (i11 >= 0) {
                            str.write(bArr, 0, i11);
                            str.flush();
                        } else {
                            try {
                                break;
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                        }
                    }
                    fileInputStream.close();
                    z11 = true;
                    str.close();
                } catch (FileNotFoundException e16) {
                    e = e16;
                    fileInputStream2 = fileInputStream;
                    str = str;
                    e.printStackTrace();
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Exception e17) {
                            e17.printStackTrace();
                        }
                    }
                    if (str != 0) {
                        str.close();
                    }
                    return z11;
                } catch (IOException e18) {
                    e = e18;
                    fileInputStream2 = fileInputStream;
                    str = str;
                    e.printStackTrace();
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Exception e19) {
                            e19.printStackTrace();
                        }
                    }
                    if (str != 0) {
                        str.close();
                    }
                    return z11;
                } catch (Throwable th5) {
                    th2 = th5;
                    fileOutputStream = str;
                    if (fileInputStream != null) {
                    }
                    if (fileOutputStream == null) {
                    }
                }
            } catch (FileNotFoundException e21) {
                e = e21;
                str = 0;
            } catch (IOException e22) {
                e = e22;
                str = 0;
            } catch (Throwable th6) {
                th2 = th6;
                if (fileInputStream != null) {
                }
                if (fileOutputStream == null) {
                }
            }
        } catch (Exception e23) {
            e23.printStackTrace();
        }
        return z11;
    }

    /* renamed from: a */
    private boolean m118741a(String str) {
        if (TextUtils.isEmpty(this.f111436l)) {
            return false;
        }
        File file = new File(this.f111436l + File.separator + str);
        return file.exists() && file.isFile();
    }
}
