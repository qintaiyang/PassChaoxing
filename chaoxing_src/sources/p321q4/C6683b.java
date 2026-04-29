package p321q4;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import p311p4.InterfaceC6611b;
import p311p4.InterfaceC6612c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6683b<T> implements InterfaceC6611b<T> {

    /* renamed from: d */
    public InterfaceC6612c<T> f20163d;

    /* renamed from: e */
    public Executor f20164e;

    /* renamed from: f */
    public FutureTask<Void> f20165f;

    /* renamed from: g */
    public AtomicInteger f20166g = new AtomicInteger();

    /* renamed from: a */
    public static /* synthetic */ Void m22064a(C6683b c6683b, MutableLiveData mutableLiveData) {
        AiCallData aiCallDataBuildError;
        if (c6683b.f20166g.get() == 0) {
            try {
                aiCallDataBuildError = AiCallData.buildSuccess(c6683b.f20163d.doInBackground());
            } catch (Throwable th) {
                try {
                    aiCallDataBuildError = AiCallData.buildError(th);
                    if (c6683b.f20166g.compareAndSet(0, 1)) {
                    }
                } catch (Throwable th2) {
                    if (c6683b.f20166g.compareAndSet(0, 1)) {
                        mutableLiveData.postValue(null);
                    }
                    throw th2;
                }
            }
            if (c6683b.f20166g.compareAndSet(0, 1)) {
                mutableLiveData.postValue(aiCallDataBuildError);
            }
        }
        return null;
    }

    @Override // p311p4.InterfaceC6611b
    public boolean cancel() {
        boolean z9 = false;
        if (this.f20166g.get() == 0 && this.f20166g.compareAndSet(0, 10)) {
            FutureTask<Void> futureTask = this.f20165f;
            z9 = true;
            if (futureTask != null) {
                futureTask.cancel(true);
            }
        }
        return z9;
    }

    @Override // p311p4.InterfaceC6611b
    public LiveData<AiCallData<T>> execute() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        FutureTask<Void> futureTask = new FutureTask<>(new Callable() { // from class: q4.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C6683b.m22064a(this.f20161a, mutableLiveData);
            }
        });
        this.f20165f = futureTask;
        this.f20164e.execute(futureTask);
        return mutableLiveData;
    }

    @Override // p311p4.InterfaceC6611b
    public boolean isCanceled() {
        return this.f20166g.get() == 10;
    }

    @Override // p311p4.InterfaceC6611b
    public boolean isDone() {
        return this.f20166g.get() == 1;
    }

    public C6683b(InterfaceC6612c<T> callable, Executor executor) {
        this.f20163d = callable;
        this.f20164e = executor;
    }
}
