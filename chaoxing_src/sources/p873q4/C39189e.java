package p873q4;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import p850p4.InterfaceC38903b;
import p850p4.InterfaceC38904c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39189e<T> implements InterfaceC38903b<T> {

    /* renamed from: d */
    public InterfaceC38904c<T> f142490d;

    /* renamed from: e */
    public FutureTask<Void> f142491e;

    /* renamed from: f */
    public AtomicInteger f142492f = new AtomicInteger();

    /* renamed from: a */
    public static /* synthetic */ Void m159603a(C39189e c39189e, MutableLiveData mutableLiveData) {
        AiCallData aiCallDataBuildError;
        if (c39189e.f142492f.get() == 0) {
            try {
                aiCallDataBuildError = AiCallData.buildSuccess(c39189e.f142490d.doInBackground());
            } catch (Throwable th2) {
                try {
                    aiCallDataBuildError = AiCallData.buildError(th2);
                    if (c39189e.f142492f.compareAndSet(0, 1)) {
                    }
                } catch (Throwable th3) {
                    if (c39189e.f142492f.compareAndSet(0, 1)) {
                        mutableLiveData.postValue(null);
                    }
                    throw th3;
                }
            }
            if (c39189e.f142492f.compareAndSet(0, 1)) {
                mutableLiveData.postValue(aiCallDataBuildError);
            }
        }
        return null;
    }

    @Override // p850p4.InterfaceC38903b
    public boolean cancel() {
        boolean z11 = false;
        if (this.f142492f.get() == 0 && this.f142492f.compareAndSet(0, 10)) {
            FutureTask<Void> futureTask = this.f142491e;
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
        this.f142491e = new FutureTask<>(new Callable() { // from class: q4.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C39189e.m159603a(this.f142488a, mutableLiveData);
            }
        });
        new Thread(this.f142491e).start();
        return mutableLiveData;
    }

    @Override // p850p4.InterfaceC38903b
    public boolean isCanceled() {
        return this.f142492f.get() == 10;
    }

    @Override // p850p4.InterfaceC38903b
    public boolean isDone() {
        return this.f142492f.get() == 1;
    }

    public C39189e(InterfaceC38904c<T> jobCallable) {
        this.f142490d = jobCallable;
    }
}
