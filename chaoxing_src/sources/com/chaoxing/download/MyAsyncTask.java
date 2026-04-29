package com.chaoxing.download;

import android.os.Handler;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class MyAsyncTask<Params, Progress, Result> {

    /* renamed from: e */
    public static final int f21426e = 1;

    /* renamed from: f */
    public static final int f21427f = 2;

    /* renamed from: a */
    public HandlerC6840c f21428a = new HandlerC6840c();

    /* renamed from: b */
    public final AtomicBoolean f21429b = new AtomicBoolean();

    /* renamed from: c */
    public Status f21430c = Status.PENDING;

    /* renamed from: d */
    public Params[] f21431d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.download.MyAsyncTask$d */
    public class RunnableC6841d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC6841d() {
        }

        public /* synthetic */ RunnableC6841d(MyAsyncTask myAsyncTask, C6838a c6838a) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MyAsyncTask myAsyncTask = MyAsyncTask.this;
            myAsyncTask.m25038q(myAsyncTask.mo25026e(myAsyncTask.f21431d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: e */
    public abstract Result mo25026e(Params... params);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.MyAsyncTask$a */
    public static /* synthetic */ class C6838a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21432a;

        static {
            int[] iArr = new int[Status.values().length];
            f21432a = iArr;
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21432a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.download.MyAsyncTask$b */
    public static class C6839b<Data> {

        /* renamed from: a */
        public final MyAsyncTask f21433a;

        /* renamed from: b */
        public final Data[] f21434b;

        public C6839b(MyAsyncTask task, Data... data) {
            this.f21433a = task;
            this.f21434b = data;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.download.MyAsyncTask$c */
    public static class HandlerC6840c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6839b c6839b = (C6839b) msg.obj;
            int i11 = msg.what;
            if (i11 == 1) {
                c6839b.f21433a.m25029h(c6839b.f21434b[0]);
            } else if (i11 == 2) {
                c6839b.f21433a.mo25037p(c6839b.f21434b);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public final void m25025d(boolean mayInterruptIfRunning) {
        this.f21429b.set(true);
    }

    /* renamed from: f */
    public final void m25027f(Params... params) {
        Status status = this.f21430c;
        if (status != Status.PENDING) {
            int i11 = C6838a.f21432a[status.ordinal()];
            if (i11 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i11 == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f21430c = Status.RUNNING;
        mo25036o();
        this.f21431d = params;
        new Thread(new RunnableC6841d(this, null)).start();
    }

    /* renamed from: g */
    public final void m25028g(Params... params) {
        Status status = this.f21430c;
        if (status != Status.PENDING) {
            int i11 = C6838a.f21432a[status.ordinal()];
            if (i11 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i11 == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f21430c = Status.RUNNING;
        mo25036o();
        this.f21431d = params;
        m25038q(mo25026e(params));
    }

    /* renamed from: h */
    public final void m25029h(Result result) {
        this.f21430c = Status.FINISHED;
        if (m25031j()) {
            m25034m(result);
        } else {
            mo25035n(result);
        }
    }

    /* renamed from: i */
    public final Status m25030i() {
        return this.f21430c;
    }

    /* renamed from: j */
    public final boolean m25031j() {
        return this.f21429b.get();
    }

    /* renamed from: k */
    public final boolean m25032k() {
        return this.f21430c == Status.FINISHED;
    }

    /* renamed from: q */
    public final Result m25038q(Result result) {
        this.f21428a.obtainMessage(1, new C6839b(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: r */
    public final void m25039r(Progress... values) {
        if (!m25031j()) {
            this.f21428a.obtainMessage(2, new C6839b(this, values)).sendToTarget();
        }
    }

    /* renamed from: m */
    public void m25034m(Result result) {
    }

    /* renamed from: n */
    public void mo25035n(Result result) {
    }

    /* renamed from: p */
    public void mo25037p(Progress... values) {
    }

    /* renamed from: l */
    public void mo25033l() {
    }

    /* renamed from: o */
    public void mo25036o() {
    }
}
