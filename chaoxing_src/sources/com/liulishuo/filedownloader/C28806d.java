package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bz.C3037c;
import com.liulishuo.filedownloader.InterfaceC28803a;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.exception.DownloadSecurityException;
import com.liulishuo.okdownload.core.exception.NetworkPolicyException;
import com.liulishuo.okdownload.core.exception.PreAllocateException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p1103xy.C41496a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.filedownloader.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28806d {

    /* renamed from: h */
    public static final Executor f108363h = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C28829c.m115065E("OkDownload Block Complete", false));

    /* renamed from: i */
    public static final String f108364i = "CompatListenerAssist";

    /* renamed from: a */
    @NonNull
    public final e f108365a;

    /* renamed from: b */
    @NonNull
    public final Handler f108366b;

    /* renamed from: c */
    public boolean f108367c;

    /* renamed from: d */
    public String f108368d;

    /* renamed from: e */
    @NonNull
    public final AtomicBoolean f108369e;

    /* renamed from: f */
    @Nullable
    public Exception f108370f;

    /* renamed from: g */
    public boolean f108371g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.filedownloader.d$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C28807e val$downloadTaskAdapter;

        public a(C28807e c28807e) {
            this.val$downloadTaskAdapter = c28807e;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28806d.this.m114791f(this.val$downloadTaskAdapter);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.filedownloader.d$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C28807e val$downloadTaskAdapter;

        public b(C28807e c28807e) {
            this.val$downloadTaskAdapter = c28807e;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28806d.this.f108365a.mo114779f(this.val$downloadTaskAdapter);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.filedownloader.d$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C28807e val$downloadTaskAdapter;
        final /* synthetic */ Throwable val$throwable;

        public c(C28807e c28807e, Throwable th2) {
            this.val$downloadTaskAdapter = c28807e;
            this.val$throwable = th2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28806d.this.m114794i(this.val$downloadTaskAdapter, new Exception(this.val$throwable));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.d$e */
    public interface e {
        /* renamed from: a */
        void mo114774a(InterfaceC28803a interfaceC28803a, String str, boolean z11, long j11, long j12);

        /* renamed from: b */
        void mo114775b(InterfaceC28803a interfaceC28803a);

        /* renamed from: c */
        void mo114776c(InterfaceC28803a interfaceC28803a) throws Throwable;

        /* renamed from: d */
        void mo114777d(InterfaceC28803a interfaceC28803a, long j11, long j12);

        /* renamed from: e */
        void mo114778e(InterfaceC28803a interfaceC28803a, long j11, long j12);

        /* renamed from: f */
        void mo114779f(InterfaceC28803a interfaceC28803a);

        /* renamed from: g */
        void mo114780g(InterfaceC28803a interfaceC28803a, Throwable th2, int i11, long j11);

        /* renamed from: h */
        void mo114781h(InterfaceC28803a interfaceC28803a);

        /* renamed from: i */
        void mo114782i(InterfaceC28803a interfaceC28803a, long j11, long j12);

        /* renamed from: j */
        void mo114783j(InterfaceC28803a interfaceC28803a, Throwable th2);
    }

    public C28806d(@NonNull e eVar) {
        this(eVar, new Handler(Looper.getMainLooper()));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.d$d */
    public static /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f108372a;

        static {
            int[] iArr = new int[EndCause.values().length];
            f108372a = iArr;
            try {
                iArr[EndCause.PRE_ALLOCATE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f108372a[EndCause.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f108372a[EndCause.CANCELED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f108372a[EndCause.FILE_BUSY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f108372a[EndCause.SAME_TASK_BUSY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f108372a[EndCause.COMPLETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C28806d(@NonNull e eVar, @NonNull Handler handler) {
        this.f108365a = eVar;
        this.f108369e = new AtomicBoolean(false);
        this.f108366b = handler;
    }

    /* renamed from: b */
    public void m114787b(C28854g c28854g) {
        C28807e c28807eM4804g;
        if (!this.f108369e.compareAndSet(false, true) || (c28807eM4804g = C3037c.m4804g(c28854g)) == null) {
            return;
        }
        long jM114808m0 = c28807eM4804g.m114808m0();
        long jM114809n0 = c28807eM4804g.m114809n0();
        c28807eM4804g.m114806k0().m166817f(jM114808m0);
        c28807eM4804g.m114806k0().m166812a(jM114809n0);
        this.f108365a.mo114774a(c28807eM4804g, this.f108368d, this.f108367c, jM114808m0, jM114809n0);
    }

    /* renamed from: d */
    public String m114789d() {
        return this.f108368d;
    }

    @Nullable
    /* renamed from: e */
    public Exception m114790e() {
        return this.f108370f;
    }

    /* renamed from: f */
    public void m114791f(@NonNull C28807e c28807e) {
        try {
            this.f108365a.mo114776c(c28807e);
            this.f108366b.post(new b(c28807e));
        } catch (Throwable th2) {
            this.f108366b.post(new c(c28807e, th2));
        }
    }

    /* renamed from: g */
    public void m114792g(@NonNull C28807e c28807e) {
        this.f108365a.mo114782i(c28807e, c28807e.m114806k0().m166815d(), c28807e.m114809n0());
    }

    /* renamed from: h */
    public void m114793h(@NonNull C28807e c28807e) {
        this.f108371g = !this.f108369e.get();
        if (c28807e.m114804i0().m115277P()) {
            f108363h.execute(new a(c28807e));
            return;
        }
        try {
            this.f108365a.mo114776c(c28807e);
            this.f108365a.mo114779f(c28807e);
        } catch (Throwable th2) {
            m114794i(c28807e, new Exception(th2));
        }
    }

    /* renamed from: j */
    public void m114795j(@NonNull C28807e c28807e, EndCause endCause, Exception exc) {
        C28829c.m115066F(f108364i, "handle warn, cause: " + endCause + "real cause: " + exc);
        this.f108365a.mo114775b(c28807e);
    }

    /* renamed from: k */
    public boolean m114796k() {
        return this.f108367c;
    }

    /* renamed from: l */
    public boolean m114797l() {
        return this.f108371g;
    }

    /* renamed from: m */
    public void m114798m(@NonNull C28807e c28807e) {
        C28829c.m115075i(f108364i, "on task finish, have finish listener: " + c28807e.mo114766g0());
        Iterator<InterfaceC28803a.a> it = c28807e.m114805j0().iterator();
        while (it.hasNext()) {
            it.next().m114757a(c28807e);
        }
        C28812j.m114841f().m114849h(c28807e);
    }

    /* renamed from: n */
    public void m114799n(String str) {
        this.f108368d = str;
    }

    /* renamed from: o */
    public void m114800o(boolean z11) {
        this.f108367c = z11;
    }

    /* renamed from: c */
    public void m114788c(@NonNull C28854g c28854g, long j11) {
        C28807e c28807eM4804g = C3037c.m4804g(c28854g);
        if (c28807eM4804g == null) {
            return;
        }
        c28807eM4804g.m114806k0().m166818g(c28807eM4804g, j11, this.f108365a);
    }

    /* renamed from: i */
    public void m114794i(@NonNull C28807e c28807e, @Nullable Exception exc) {
        Throwable th2;
        C41496a c41496aM114807l0 = c28807e.m114807l0();
        if (c41496aM114807l0 != null && c41496aM114807l0.m167908a()) {
            Log.d(f108364i, "handle retry " + Thread.currentThread().getName());
            this.f108365a.mo114780g(c28807e, exc, c41496aM114807l0.m167910c() + 1, c28807e.m114806k0().m166815d());
            c41496aM114807l0.m167909b(c28807e.m114804i0());
            return;
        }
        Log.d(f108364i, "handle error");
        if (exc instanceof NetworkPolicyException) {
            th2 = new FileDownloadNetworkPolicyException();
        } else if (exc instanceof PreAllocateException) {
            PreAllocateException preAllocateException = (PreAllocateException) exc;
            th2 = new FileDownloadOutOfSpaceException(preAllocateException.getFreeSpace(), preAllocateException.getRequireSpace(), c28807e.m114806k0().m166815d(), preAllocateException);
        } else if (exc instanceof DownloadSecurityException) {
            th2 = new FileDownloadSecurityException(exc.getMessage());
        } else {
            th2 = new Throwable(exc);
        }
        this.f108365a.mo114783j(c28807e, th2);
    }

    /* renamed from: p */
    public void m114801p(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc) {
        C28807e c28807eM4804g = C3037c.m4804g(c28854g);
        if (c28807eM4804g == null) {
            return;
        }
        c28807eM4804g.m114806k0().m166814c();
        this.f108370f = exc;
        switch (d.f108372a[endCause.ordinal()]) {
            case 1:
            case 2:
                m114794i(c28807eM4804g, exc);
                break;
            case 3:
                m114792g(c28807eM4804g);
                break;
            case 4:
            case 5:
                m114795j(c28807eM4804g, endCause, exc);
                break;
            case 6:
                m114793h(c28807eM4804g);
                break;
        }
        m114798m(c28807eM4804g);
    }

    /* renamed from: q */
    public void m114802q(@NonNull C28854g c28854g) {
        C28807e c28807eM4804g = C3037c.m4804g(c28854g);
        if (c28807eM4804g == null) {
            return;
        }
        this.f108365a.mo114777d(c28807eM4804g, c28807eM4804g.m114808m0(), c28807eM4804g.m114809n0());
        this.f108365a.mo114781h(c28807eM4804g);
    }
}
