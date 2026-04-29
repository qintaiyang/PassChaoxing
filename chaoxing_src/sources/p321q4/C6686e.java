package p321q4;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import p311p4.InterfaceC6611b;
import p311p4.InterfaceC6612c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6686e<T> implements InterfaceC6611b<T> {

    /* renamed from: d */
    public InterfaceC6612c<T> f20169d;

    /* renamed from: e */
    public FutureTask<Void> f20170e;

    /* renamed from: f */
    public AtomicInteger f20171f = new AtomicInteger();

    /* renamed from: a */
    public static /* synthetic */ Void m22065a(C6686e c6686e, MutableLiveData mutableLiveData) {
        AiCallData aiCallDataBuildError;
        if (c6686e.f20171f.get() == 0) {
            try {
                aiCallDataBuildError = AiCallData.buildSuccess(c6686e.f20169d.doInBackground());
            } catch (Throwable th) {
                try {
                    aiCallDataBuildError = AiCallData.buildError(th);
                    if (c6686e.f20171f.compareAndSet(0, 1)) {
                    }
                } catch (Throwable th2) {
                    if (c6686e.f20171f.compareAndSet(0, 1)) {
                        mutableLiveData.postValue(null);
                    }
                    throw th2;
                }
            }
            if (c6686e.f20171f.compareAndSet(0, 1)) {
                mutableLiveData.postValue(aiCallDataBuildError);
            }
        }
        return null;
    }

    @Override // p311p4.InterfaceC6611b
    public boolean cancel() {
        boolean z9 = false;
        if (this.f20171f.get() == 0 && this.f20171f.compareAndSet(0, 10)) {
            FutureTask<Void> futureTask = this.f20170e;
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
        this.f20170e = new FutureTask<>(new Callable() { // from class: q4.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C6686e.m22065a(this.f20167a, mutableLiveData);
            }
        });
        new Thread(this.f20170e).start();
        return mutableLiveData;
    }

    @Override // p311p4.InterfaceC6611b
    public boolean isCanceled() {
        return this.f20171f.get() == 10;
    }

    @Override // p311p4.InterfaceC6611b
    public boolean isDone() {
        return this.f20171f.get() == 1;
    }

    public C6686e(InterfaceC6612c<T> jobCallable) {
        this.f20169d = jobCallable;
    }
}
