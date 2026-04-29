package p296o4;

import android.os.Handler;
import android.os.Looper;
import com.chaoxing.aicommon.async.AiCallData;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;
import p286n4.InterfaceC6287d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6331d<T> implements InterfaceC6285b<T> {

    /* renamed from: d */
    public InterfaceC6286c<T> f19539d;

    /* renamed from: e */
    public Executor f19540e;

    /* renamed from: f */
    public FutureTask<Void> f19541f;

    /* renamed from: g */
    public AtomicInteger f19542g = new AtomicInteger();

    /* renamed from: h */
    public Handler f19543h = new Handler(Looper.getMainLooper());

    /* renamed from: i */
    public InterfaceC6287d<T> f19544i;

    /* renamed from: b */
    public static /* synthetic */ void m21112b(C6331d c6331d, AiCallData aiCallData) {
        InterfaceC6287d<T> interfaceC6287d = c6331d.f19544i;
        if (interfaceC6287d != null) {
            interfaceC6287d.mo1967a(aiCallData);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m21113c(C6331d c6331d) {
        InterfaceC6287d<T> interfaceC6287d = c6331d.f19544i;
        if (interfaceC6287d != null) {
            interfaceC6287d.onCancel();
        }
    }

    /* renamed from: d */
    public static /* synthetic */ Void m21114d(C6331d c6331d) {
        AiCallData<T> aiCallDataBuildError;
        if (c6331d.f19542g.get() == 0) {
            try {
                aiCallDataBuildError = AiCallData.buildSuccess(c6331d.f19539d.doInBackground());
            } catch (Throwable th) {
                try {
                    aiCallDataBuildError = AiCallData.buildError(th);
                    if (c6331d.f19542g.compareAndSet(0, 1)) {
                    }
                } catch (Throwable th2) {
                    if (c6331d.f19542g.compareAndSet(0, 1)) {
                        c6331d.m21116f(null);
                    }
                    throw th2;
                }
            }
            if (c6331d.f19542g.compareAndSet(0, 1)) {
                c6331d.m21116f(aiCallDataBuildError);
            }
        }
        return null;
    }

    @Override // p286n4.InterfaceC6285b
    /* renamed from: a */
    public void mo20990a(InterfaceC6287d<T> callback) {
        this.f19544i = callback;
        FutureTask<Void> futureTask = new FutureTask<>(new Callable() { // from class: o4.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C6331d.m21114d(this.f19537a);
            }
        });
        this.f19541f = futureTask;
        this.f19540e.execute(futureTask);
    }

    @Override // p286n4.InterfaceC6285b
    public boolean cancel() {
        boolean z9 = false;
        if (this.f19542g.get() == 0 && this.f19542g.compareAndSet(0, 10)) {
            FutureTask<Void> futureTask = this.f19541f;
            z9 = true;
            if (futureTask != null) {
                futureTask.cancel(true);
            }
            m21115e();
        }
        return z9;
    }

    /* renamed from: e */
    public final void m21115e() {
        this.f19543h.post(new Runnable() { // from class: o4.c
            @Override // java.lang.Runnable
            public final void run() {
                C6331d.m21113c(this.f19538a);
            }
        });
    }

    /* renamed from: f */
    public final void m21116f(final AiCallData<T> callData) {
        this.f19543h.post(new Runnable() { // from class: o4.a
            @Override // java.lang.Runnable
            public final void run() {
                C6331d.m21112b(this.f19535a, callData);
            }
        });
    }

    @Override // p286n4.InterfaceC6285b
    public boolean isCanceled() {
        return this.f19542g.get() == 10;
    }

    @Override // p286n4.InterfaceC6285b
    public boolean isDone() {
        return this.f19542g.get() == 1;
    }

    public C6331d(InterfaceC6286c<T> callable, Executor executor) {
        this.f19539d = callable;
        this.f19540e = executor;
    }
}
