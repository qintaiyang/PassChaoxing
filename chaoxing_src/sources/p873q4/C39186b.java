package p873q4;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import p850p4.InterfaceC38903b;
import p850p4.InterfaceC38904c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39186b<T> implements InterfaceC38903b<T> {

    /* renamed from: d */
    public InterfaceC38904c<T> f142484d;

    /* renamed from: e */
    public Executor f142485e;

    /* renamed from: f */
    public FutureTask<Void> f142486f;

    /* renamed from: g */
    public AtomicInteger f142487g = new AtomicInteger();

    /* renamed from: a */
    public static /* synthetic */ Void m159602a(C39186b c39186b, MutableLiveData mutableLiveData) {
        AiCallData aiCallDataBuildError;
        if (c39186b.f142487g.get() == 0) {
            try {
                aiCallDataBuildError = AiCallData.buildSuccess(c39186b.f142484d.doInBackground());
            } catch (Throwable th2) {
                try {
                    aiCallDataBuildError = AiCallData.buildError(th2);
                    if (c39186b.f142487g.compareAndSet(0, 1)) {
                    }
                } catch (Throwable th3) {
                    if (c39186b.f142487g.compareAndSet(0, 1)) {
                        mutableLiveData.postValue(null);
                    }
                    throw th3;
                }
            }
            if (c39186b.f142487g.compareAndSet(0, 1)) {
                mutableLiveData.postValue(aiCallDataBuildError);
            }
        }
        return null;
    }

    @Override // p850p4.InterfaceC38903b
    public boolean cancel() {
        boolean z11 = false;
        if (this.f142487g.get() == 0 && this.f142487g.compareAndSet(0, 10)) {
            FutureTask<Void> futureTask = this.f142486f;
            z11 = true;
            if (futureTask != null) {
                futureTask.cancel(true);
            }
        }
        return z11;
    }

    @Override // p850p4.InterfaceC38903b
    public LiveData<AiCallData<T>> execute() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        FutureTask<Void> futureTask = new FutureTask<>(new Callable() { // from class: q4.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C39186b.m159602a(this.f142482a, mutableLiveData);
            }
        });
        this.f142486f = futureTask;
        this.f142485e.execute(futureTask);
        return mutableLiveData;
    }

    @Override // p850p4.InterfaceC38903b
    public boolean isCanceled() {
        return this.f142487g.get() == 10;
    }

    @Override // p850p4.InterfaceC38903b
    public boolean isDone() {
        return this.f142487g.get() == 1;
    }

    public C39186b(InterfaceC38904c<T> callable, Executor executor) {
        this.f142484d = callable;
        this.f142485e = executor;
    }
}
