package p1047wd;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.library.async2.CallData;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import p1015vd.InterfaceC40730b;
import p1015vd.InterfaceC40731c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wd.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41191e<T> implements InterfaceC40730b<T> {

    /* renamed from: d */
    public InterfaceC40731c<T> f149515d;

    /* renamed from: e */
    public FutureTask<Void> f149516e;

    /* renamed from: f */
    public AtomicInteger f149517f = new AtomicInteger();

    /* renamed from: a */
    public static /* synthetic */ Void m166576a(C41191e c41191e, MutableLiveData mutableLiveData) {
        CallData callDataBuildError;
        if (c41191e.f149517f.get() == 0) {
            try {
                callDataBuildError = CallData.buildSuccess(c41191e.f149515d.doInBackground());
            } catch (Throwable th2) {
                try {
                    callDataBuildError = CallData.buildError(th2);
                    if (c41191e.f149517f.compareAndSet(0, 1)) {
                    }
                } catch (Throwable th3) {
                    if (c41191e.f149517f.compareAndSet(0, 1)) {
                        mutableLiveData.postValue(null);
                    }
                    throw th3;
                }
            }
            if (c41191e.f149517f.compareAndSet(0, 1)) {
                mutableLiveData.postValue(callDataBuildError);
            }
        }
        return null;
    }

    @Override // p1015vd.InterfaceC40730b
    public boolean cancel() {
        boolean z11 = false;
        if (this.f149517f.get() == 0 && this.f149517f.compareAndSet(0, 10)) {
            FutureTask<Void> futureTask = this.f149516e;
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
        this.f149516e = new FutureTask<>(new Callable() { // from class: wd.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C41191e.m166576a(this.f149513a, mutableLiveData);
            }
        });
        new Thread(this.f149516e).start();
        return mutableLiveData;
    }

    @Override // p1015vd.InterfaceC40730b
    public boolean isCanceled() {
        return this.f149517f.get() == 10;
    }

    @Override // p1015vd.InterfaceC40730b
    public boolean isDone() {
        return this.f149517f.get() == 1;
    }

    public C41191e(InterfaceC40731c<T> jobCallable) {
        this.f149515d = jobCallable;
    }
}
