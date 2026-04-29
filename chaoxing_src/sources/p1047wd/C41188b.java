package p1047wd;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.library.async2.CallData;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import p1015vd.InterfaceC40730b;
import p1015vd.InterfaceC40731c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wd.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41188b<T> implements InterfaceC40730b<T> {

    /* renamed from: d */
    public InterfaceC40731c<T> f149509d;

    /* renamed from: e */
    public Executor f149510e;

    /* renamed from: f */
    public FutureTask<Void> f149511f;

    /* renamed from: g */
    public AtomicInteger f149512g = new AtomicInteger();

    /* renamed from: a */
    public static /* synthetic */ Void m166575a(C41188b c41188b, MutableLiveData mutableLiveData) {
        CallData callDataBuildError;
        if (c41188b.f149512g.get() == 0) {
            try {
                callDataBuildError = CallData.buildSuccess(c41188b.f149509d.doInBackground());
            } catch (Throwable th2) {
                try {
                    callDataBuildError = CallData.buildError(th2);
                    if (c41188b.f149512g.compareAndSet(0, 1)) {
                    }
                } catch (Throwable th3) {
                    if (c41188b.f149512g.compareAndSet(0, 1)) {
                        mutableLiveData.postValue(null);
                    }
                    throw th3;
                }
            }
            if (c41188b.f149512g.compareAndSet(0, 1)) {
                mutableLiveData.postValue(callDataBuildError);
            }
        }
        return null;
    }

    @Override // p1015vd.InterfaceC40730b
    public boolean cancel() {
        boolean z11 = false;
        if (this.f149512g.get() == 0 && this.f149512g.compareAndSet(0, 10)) {
            FutureTask<Void> futureTask = this.f149511f;
            z11 = true;
            if (futureTask != null) {
                futureTask.cancel(true);
            }
        }
        return z11;
    }

    @Override // p1015vd.InterfaceC40730b
    public LiveData<CallData<T>> execute() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        FutureTask<Void> futureTask = new FutureTask<>(new Callable() { // from class: wd.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C41188b.m166575a(this.f149507a, mutableLiveData);
            }
        });
        this.f149511f = futureTask;
        this.f149510e.execute(futureTask);
        return mutableLiveData;
    }

    @Override // p1015vd.InterfaceC40730b
    public boolean isCanceled() {
        return this.f149512g.get() == 10;
    }

    @Override // p1015vd.InterfaceC40730b
    public boolean isDone() {
        return this.f149512g.get() == 1;
    }

    public C41188b(InterfaceC40731c<T> callable, Executor executor) {
        this.f149509d = callable;
        this.f149510e = executor;
    }
}
