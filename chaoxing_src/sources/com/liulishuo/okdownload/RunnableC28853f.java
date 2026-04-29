package com.liulishuo.okdownload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p639hz.AbstractC33724b;
import p639hz.C33728f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.liulishuo.okdownload.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RunnableC28853f extends AbstractC33724b implements Runnable {
    static final int ID_INVALID = 0;
    private static final Executor SERIAL_EXECUTOR = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), C28829c.m115065E("OkDownload DynamicSerial", false));
    private static final String TAG = "DownloadSerialQueue";

    @NonNull
    C33728f listenerBunch;
    volatile boolean looping;
    public transient NBSRunnableInspect nbsHandler;
    volatile boolean paused;
    volatile C28854g runningTask;
    volatile boolean shutedDown;
    private final ArrayList<C28854g> taskList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RunnableC28853f() {
        this(null);
        this.nbsHandler = new NBSRunnableInspect();
    }

    public synchronized void enqueue(C28854g c28854g) {
        this.taskList.add(c28854g);
        Collections.sort(this.taskList);
        if (!this.paused && !this.looping) {
            this.looping = true;
            startNewLooper();
        }
    }

    public synchronized void pause() {
        if (this.paused) {
            C28829c.m115066F(TAG, "require pause this queue(remain " + this.taskList.size() + "), butit has already been paused");
            return;
        }
        this.paused = true;
        if (this.runningTask != null) {
            this.runningTask.m115293m();
            this.taskList.add(0, this.runningTask);
            this.runningTask = null;
        }
    }

    public synchronized void resume() {
        if (this.paused) {
            this.paused = false;
            if (!this.taskList.isEmpty() && !this.looping) {
                this.looping = true;
                startNewLooper();
            }
            return;
        }
        C28829c.m115066F(TAG, "require resume this queue(remain " + this.taskList.size() + "), but it is still running");
    }

    public synchronized C28854g[] shutdown() {
        C28854g[] c28854gArr;
        try {
            this.shutedDown = true;
            if (this.runningTask != null) {
                this.runningTask.m115293m();
            }
            c28854gArr = new C28854g[this.taskList.size()];
            this.taskList.toArray(c28854gArr);
            this.taskList.clear();
        } catch (Throwable th2) {
            throw th2;
        }
        return c28854gArr;
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public synchronized void taskEnd(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc) {
        if (endCause != EndCause.CANCELED && c28854g == this.runningTask) {
            this.runningTask = null;
        }
    }

    public RunnableC28853f(InterfaceC28851d interfaceC28851d, ArrayList<C28854g> arrayList) {
        this.nbsHandler = new NBSRunnableInspect();
        this.shutedDown = false;
        this.looping = false;
        this.paused = false;
        this.listenerBunch = new C33728f.a().m136607a(this).m136607a(interfaceC28851d).m136608b();
        this.taskList = arrayList;
    }

    public int getWaitingTaskCount() {
        return this.taskList.size();
    }

    public int getWorkingTaskId() {
        if (this.runningTask != null) {
            return this.runningTask.mo115043c();
        }
        return 0;
    }

    public void setListener(InterfaceC28851d interfaceC28851d) {
        this.listenerBunch = new C33728f.a().m136607a(this).m136607a(interfaceC28851d).m136608b();
    }

    public void startNewLooper() {
        SERIAL_EXECUTOR.execute(this);
    }

    @Override // com.liulishuo.okdownload.InterfaceC28851d
    public void taskStart(@NonNull C28854g c28854g) {
        this.runningTask = c28854g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        r0.m115296r(r2.listenerBunch);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        while (!this.shutedDown) {
            synchronized (this) {
                try {
                    if (!this.taskList.isEmpty() && !this.paused) {
                        C28854g c28854gRemove = this.taskList.remove(0);
                    }
                    this.runningTask = null;
                    this.looping = false;
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RunnableC28853f(InterfaceC28851d interfaceC28851d) {
        this(interfaceC28851d, new ArrayList());
        this.nbsHandler = new NBSRunnableInspect();
    }
}
