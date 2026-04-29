package com.meizu.p337d;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class C28906b implements InterfaceC28910f {

    /* renamed from: g */
    private String f108761g;

    /* renamed from: j */
    private ThreadPoolExecutor f108764j;

    /* renamed from: d */
    private long f108758d = 60;

    /* renamed from: e */
    private int f108759e = 10;

    /* renamed from: i */
    private boolean f108763i = false;

    /* renamed from: a */
    private final SimpleDateFormat f108755a = new SimpleDateFormat("MM-dd HH:mm:ss");

    /* renamed from: b */
    private final List<c> f108756b = Collections.synchronizedList(new ArrayList());

    /* renamed from: c */
    private final Handler f108757c = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    private final C28909e f108760f = new C28909e();

    /* renamed from: h */
    private final String f108762h = String.valueOf(Process.myPid());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.d.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28906b.this.mo115550b(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.d.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<c> arrayList;
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (C28906b.this.f108756b) {
                try {
                    C28906b.this.f108757c.removeCallbacksAndMessages(null);
                    arrayList = new ArrayList(C28906b.this.f108756b);
                    C28906b.this.f108756b.clear();
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
            try {
                if (C28906b.this.f108761g != null) {
                    C28906b.this.f108760f.m115559a(C28906b.this.f108761g);
                    for (c cVar : arrayList) {
                        C28906b.this.f108760f.m115560a(cVar.f108767a, cVar.f108768b, cVar.f108769c);
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th2) {
                try {
                    C28906b.this.f108760f.m115557a();
                } catch (Exception unused2) {
                }
                throw th2;
            }
            try {
                C28906b.this.f108760f.m115557a();
            } catch (Exception unused3) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.d.b$c */
    public class c {

        /* renamed from: a */
        final String f108767a;

        /* renamed from: b */
        final String f108768b;

        /* renamed from: c */
        final String f108769c;

        public c(String str, String str2, String str3) {
            this.f108767a = C28906b.this.f108755a.format(new Date()) + " " + C28906b.this.f108762h + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Thread.currentThread().getId() + " " + str + "/";
            this.f108768b = str2;
            this.f108769c = str3;
        }
    }

    /* renamed from: a */
    private void m115536a(c cVar) {
        try {
            this.f108756b.add(cVar);
        } catch (Exception e11) {
            Log.e("Logger", "add logInfo error " + e11.getMessage());
        }
    }

    /* renamed from: b */
    private void m115538b() {
        if (this.f108756b.size() == this.f108759e) {
            mo115550b(true);
        }
    }

    /* renamed from: c */
    private void m115540c() {
        if (this.f108756b.size() == 0) {
            this.f108757c.postDelayed(new a(), this.f108758d * 1000);
        }
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: d */
    public void mo115552d(String str, String str2) {
        if (this.f108763i) {
            Log.d(str, str2);
        }
        synchronized (this.f108756b) {
            m115540c();
            m115536a(new c("D", str, str2));
            m115538b();
        }
    }

    public C28906b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C28914j().m115568a("log-pool-%d").m115569a());
        this.f108764j = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public void mo115544a(String str) {
        this.f108761g = str;
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: b */
    public void mo115549b(String str, String str2) {
        if (this.f108763i) {
            Log.e(str, str2);
        }
        synchronized (this.f108756b) {
            m115540c();
            m115536a(new c(ExifInterface.LONGITUDE_EAST, str, str2));
            m115538b();
        }
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: c */
    public void mo115551c(String str, String str2) {
        if (this.f108763i) {
            Log.w(str, str2);
        }
        synchronized (this.f108756b) {
            m115540c();
            m115536a(new c(ExifInterface.LONGITUDE_WEST, str, str2));
            m115538b();
        }
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public void mo115545a(String str, String str2) {
        if (this.f108763i) {
            Log.i(str, str2);
        }
        synchronized (this.f108756b) {
            m115540c();
            m115536a(new c("I", str, str2));
            m115538b();
        }
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: b */
    public void mo115550b(boolean z11) {
        ThreadPoolExecutor threadPoolExecutor;
        b bVar = new b();
        if (!z11 || (threadPoolExecutor = this.f108764j) == null) {
            bVar.run();
        } else {
            threadPoolExecutor.execute(bVar);
        }
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public void mo115546a(String str, String str2, Throwable th2) {
        if (this.f108763i) {
            Log.e(str, str2, th2);
        }
        synchronized (this.f108756b) {
            m115540c();
            m115536a(new c(ExifInterface.LONGITUDE_EAST, str, str2 + "\n" + Log.getStackTraceString(th2)));
            m115538b();
        }
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public void mo115547a(boolean z11) {
        this.f108763i = z11;
    }

    @Override // com.meizu.p337d.InterfaceC28910f
    /* renamed from: a */
    public boolean mo115548a() {
        return this.f108763i;
    }
}
