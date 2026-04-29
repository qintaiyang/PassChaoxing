package p801o4;

import android.os.Handler;
import android.os.Looper;
import com.chaoxing.aicommon.async.AiCallData;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38089d<T> implements InterfaceC37869b<T> {

    /* renamed from: d */
    public InterfaceC37870c<T> f140666d;

    /* renamed from: e */
    public Executor f140667e;

    /* renamed from: f */
    public FutureTask<Void> f140668f;

    /* renamed from: g */
    public AtomicInteger f140669g = new AtomicInteger();

    /* renamed from: h */
    public Handler f140670h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    public InterfaceC37871d<T> f140671i;

    /* renamed from: b */
    public static /* synthetic */ void m156815b(C38089d c38089d, AiCallData aiCallData) {
        InterfaceC37871d<T> interfaceC37871d = c38089d.f140671i;
        if (interfaceC37871d != null) {
            interfaceC37871d.mo3996a(aiCallData);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m156816c(C38089d c38089d) {
        InterfaceC37871d<T> interfaceC37871d = c38089d.f140671i;
        if (interfaceC37871d != null) {
            interfaceC37871d.onCancel();
        }
    }

    /* renamed from: d */
    public static /* synthetic */ Void m156817d(C38089d c38089d) {
        AiCallData<T> aiCallDataBuildError;
        if (c38089d.f140669g.get() == 0) {
            try {
                aiCallDataBuildError = AiCallData.buildSuccess(c38089d.f140666d.doInBackground());
            } catch (Throwable th2) {
                try {
                    aiCallDataBuildError = AiCallData.buildError(th2);
                    if (c38089d.f140669g.compareAndSet(0, 1)) {
                    }
                } catch (Throwable th3) {
                    if (c38089d.f140669g.compareAndSet(0, 1)) {
                        c38089d.m156819f(null);
                    }
                    throw th3;
                }
            }
            if (c38089d.f140669g.compareAndSet(0, 1)) {
                c38089d.m156819f(aiCallDataBuildError);
            }
        }
        return null;
    }

    @Override // p776n4.InterfaceC37869b
    /* renamed from: a */
    public void mo155842a(InterfaceC37871d<T> callback) {
        this.f140671i = callback;
        FutureTask<Void> futureTask = new FutureTask<>(new Callable() { // from class: o4.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C38089d.m156817d(this.f140664a);
            }
        });
        this.f140668f = futureTask;
        this.f140667e.execute(futureTask);
    }

    @Override // p776n4.InterfaceC37869b
    public boolean cancel() {
        boolean z11 = false;
        if (this.f140669g.get() == 0 && this.f140669g.compareAndSet(0, 10)) {
            FutureTask<Void> futureTask = this.f140668f;
            z11 = true;
            if (futureTask != null) {
                futureTask.cancel(true);
            }
            m156818e();
        }
        return z11;
    }

    /* renamed from: e */
    public final void m156818e() {
        this.f140670h.post(new Runnable() { // from class: o4.c
            @Override // java.lang.Runnable
            public final void run() {
                C38089d.m156816c(this.f140665a);
            }
        });
    }

    /* renamed from: f */
    public final void m156819f(final AiCallData<T> callData) {
        this.f140670h.post(new Runnable() { // from class: o4.a
            @Override // java.lang.Runnable
            public final void run() {
                C38089d.m156815b(this.f140662a, callData);
            }
        });
    }

    @Override // p776n4.InterfaceC37869b
    public boolean isCanceled() {
        return this.f140669g.get() == 10;
    }

    @Override // p776n4.InterfaceC37869b
    public boolean isDone() {
        return this.f140669g.get() == 1;
    }

    public C38089d(InterfaceC37870c<T> callable, Executor executor) {
        this.f140666d = callable;
        this.f140667e = executor;
    }
}
