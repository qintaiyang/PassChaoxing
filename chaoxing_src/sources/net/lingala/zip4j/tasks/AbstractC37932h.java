package net.lingala.zip4j.tasks;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: net.lingala.zip4j.tasks.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37932h<T> {

    /* renamed from: a */
    public final ProgressMonitor f140049a;

    /* renamed from: b */
    public final boolean f140050b;

    /* renamed from: c */
    public final ExecutorService f140051c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: net.lingala.zip4j.tasks.h$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Object val$taskParameters;

        public a(Object obj) {
            this.val$taskParameters = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                AbstractC37932h abstractC37932h = AbstractC37932h.this;
                abstractC37932h.m156189i(this.val$taskParameters, abstractC37932h.f140049a);
            } catch (ZipException unused) {
            } catch (Throwable th2) {
                AbstractC37932h.this.f140051c.shutdown();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
            AbstractC37932h.this.f140051c.shutdown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lingala.zip4j.tasks.h$b */
    public static class b {

        /* renamed from: a */
        public final ProgressMonitor f140052a;

        /* renamed from: b */
        public final boolean f140053b;

        /* renamed from: c */
        public final ExecutorService f140054c;

        public b(ExecutorService executorService, boolean z11, ProgressMonitor progressMonitor) {
            this.f140054c = executorService;
            this.f140053b = z11;
            this.f140052a = progressMonitor;
        }
    }

    /* renamed from: d */
    public abstract long mo156167d(T t11) throws ZipException;

    /* renamed from: f */
    public abstract void mo156168f(T t11, ProgressMonitor progressMonitor) throws IOException;

    /* renamed from: g */
    public abstract ProgressMonitor.Task mo156131g();

    /* renamed from: e */
    public void m156187e(T t11) throws ZipException {
        if (this.f140050b && ProgressMonitor.State.BUSY.equals(this.f140049a.m156115i())) {
            throw new ZipException("invalid operation - Zip4j is in busy state");
        }
        m156188h();
        if (!this.f140050b) {
            m156189i(t11, this.f140049a);
            return;
        }
        this.f140049a.m156129w(mo156167d(t11));
        this.f140051c.execute(new a(t11));
    }

    /* renamed from: h */
    public final void m156188h() {
        this.f140049a.m156109c();
        this.f140049a.m156128v(ProgressMonitor.State.BUSY);
        this.f140049a.m156122p(mo156131g());
    }

    /* renamed from: j */
    public void m156190j() throws ZipException {
        if (this.f140049a.m156118l()) {
            this.f140049a.m156127u(ProgressMonitor.Result.CANCELLED);
            this.f140049a.m156128v(ProgressMonitor.State.READY);
            throw new ZipException("Task cancelled", ZipException.Type.TASK_CANCELLED_EXCEPTION);
        }
    }

    public AbstractC37932h(b bVar) {
        this.f140049a = bVar.f140052a;
        this.f140050b = bVar.f140053b;
        this.f140051c = bVar.f140054c;
    }

    /* renamed from: i */
    public final void m156189i(T t11, ProgressMonitor progressMonitor) throws ZipException {
        try {
            mo156168f(t11, progressMonitor);
            progressMonitor.m156107a();
        } catch (ZipException e11) {
            progressMonitor.m156108b(e11);
            throw e11;
        } catch (Exception e12) {
            progressMonitor.m156108b(e12);
            throw new ZipException(e12);
        }
    }
}
