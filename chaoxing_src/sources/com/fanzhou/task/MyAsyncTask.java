package com.fanzhou.task;

import android.os.Handler;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class MyAsyncTask<Params, Progress, Result> {

    /* renamed from: f */
    public static final int f100067f = 1;

    /* renamed from: g */
    public static final int f100068g = 2;

    /* renamed from: a */
    public HandlerC26055c f100069a = new HandlerC26055c();

    /* renamed from: b */
    public final AtomicBoolean f100070b = new AtomicBoolean();

    /* renamed from: c */
    public Status f100071c = Status.PENDING;

    /* renamed from: d */
    public Params[] f100072d;

    /* renamed from: e */
    public InterfaceC26057a f100073e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.task.MyAsyncTask$d */
    public class RunnableC26056d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC26056d() {
        }

        public /* synthetic */ RunnableC26056d(MyAsyncTask myAsyncTask, C26053a c26053a) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MyAsyncTask myAsyncTask = MyAsyncTask.this;
            myAsyncTask.m106463r(myAsyncTask.mo886e(myAsyncTask.f100072d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: e */
    public abstract Result mo886e(Params... params);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.task.MyAsyncTask$a */
    public static /* synthetic */ class C26053a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f100074a;

        static {
            int[] iArr = new int[Status.values().length];
            f100074a = iArr;
            try {
                iArr[Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f100074a[Status.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.task.MyAsyncTask$b */
    public static class C26054b<Data> {

        /* renamed from: a */
        public final MyAsyncTask f100075a;

        /* renamed from: b */
        public final Data[] f100076b;

        public C26054b(MyAsyncTask task, Data... data) {
            this.f100075a = task;
            this.f100076b = data;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.task.MyAsyncTask$c */
    public static class HandlerC26055c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26054b c26054b = (C26054b) msg.obj;
            int i11 = msg.what;
            if (i11 == 1) {
                c26054b.f100075a.m106458h(c26054b.f100076b[0]);
            } else if (i11 == 2) {
                c26054b.f100075a.mo889q(c26054b.f100076b);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: d */
    public final void m106455d(boolean mayInterruptIfRunning) {
        this.f100070b.set(true);
    }

    /* renamed from: f */
    public final void m106456f(Params... params) {
        Status status = this.f100071c;
        if (status != Status.PENDING) {
            int i11 = C26053a.f100074a[status.ordinal()];
            if (i11 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i11 == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f100071c = Status.RUNNING;
        mo888p();
        this.f100072d = params;
        new Thread(new RunnableC26056d(this, null)).start();
    }

    /* renamed from: g */
    public final void m106457g(Params... params) {
        Status status = this.f100071c;
        if (status != Status.PENDING) {
            int i11 = C26053a.f100074a[status.ordinal()];
            if (i11 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i11 == 2) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f100071c = Status.RUNNING;
        mo888p();
        this.f100072d = params;
        m106463r(mo886e(params));
    }

    /* renamed from: h */
    public final void m106458h(Result result) {
        this.f100071c = Status.FINISHED;
        if (m106460k()) {
            m106462n(result);
        } else {
            mo887o(result);
        }
    }

    /* renamed from: i */
    public InterfaceC26057a mo64960i() {
        return this.f100073e;
    }

    /* renamed from: j */
    public final Status m106459j() {
        return this.f100071c;
    }

    /* renamed from: k */
    public final boolean m106460k() {
        return this.f100070b.get();
    }

    /* renamed from: l */
    public final boolean m106461l() {
        return this.f100071c == Status.FINISHED;
    }

    /* renamed from: o */
    public void mo887o(Result result) {
        InterfaceC26057a interfaceC26057a = this.f100073e;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPostExecute(result);
        }
    }

    /* renamed from: p */
    public void mo888p() {
        InterfaceC26057a interfaceC26057a = this.f100073e;
        if (interfaceC26057a != null) {
            interfaceC26057a.onPreExecute();
        }
    }

    /* renamed from: q */
    public void mo889q(Progress... values) {
        InterfaceC26057a interfaceC26057a = this.f100073e;
        if (interfaceC26057a != null) {
            interfaceC26057a.onUpdateProgress(values);
        }
    }

    /* renamed from: r */
    public final Result m106463r(Result result) {
        this.f100069a.obtainMessage(1, new C26054b(this, result)).sendToTarget();
        return result;
    }

    /* renamed from: t */
    public void mo890t(InterfaceC26057a asyncTaskListener) {
        this.f100073e = asyncTaskListener;
    }

    /* renamed from: s */
    public final void m106464s(Progress... values) {
        if (!m106460k()) {
            this.f100069a.obtainMessage(2, new C26054b(this, values)).sendToTarget();
        }
    }

    /* renamed from: m */
    public void mo93270m() {
    }

    /* renamed from: n */
    public void m106462n(Result result) {
    }
}
