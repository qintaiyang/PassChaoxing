package p321q4;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import io.reactivex.b0;
import io.reactivex.c0;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicInteger;
import p311p4.InterfaceC6611b;
import p311p4.InterfaceC6612c;
import r40.g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q4.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6691j<T> implements InterfaceC6611b<T> {

    /* renamed from: d */
    public InterfaceC6612c<T> f20177d;

    /* renamed from: f */
    public b f20179f;

    /* renamed from: g */
    public AtomicInteger f20180g = new AtomicInteger();

    /* renamed from: e */
    public z<AiCallData<T>> f20178e = z.create(new c0() { // from class: q4.i
        /* renamed from: a */
        public final void m22066a(b0 b0Var) {
            C6691j.m22067a(this.f20176a, b0Var);
        }
    }).subscribeOn(io.reactivex.schedulers.b.d());

    /* renamed from: a */
    public static /* synthetic */ void m22067a(C6691j c6691j, b0 b0Var) {
        if (c6691j.f20180g.get() != 0) {
            return;
        }
        try {
            b0Var.onNext(AiCallData.buildSuccess(c6691j.f20177d.doInBackground()));
        } catch (Throwable th) {
            if (b0Var.isDisposed()) {
                th.printStackTrace();
            } else {
                b0Var.onError(th);
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m22068b(C6691j c6691j, MutableLiveData mutableLiveData, Throwable th) {
        if (c6691j.f20180g.compareAndSet(0, 1)) {
            mutableLiveData.postValue(AiCallData.buildError(th));
        }
        c6691j.m22070d();
    }

    /* renamed from: c */
    public static /* synthetic */ void m22069c(C6691j c6691j, MutableLiveData mutableLiveData, AiCallData aiCallData) {
        if (c6691j.f20180g.compareAndSet(0, 1)) {
            mutableLiveData.postValue(aiCallData);
        }
        c6691j.m22070d();
    }

    @Override // p311p4.InterfaceC6611b
    public boolean cancel() {
        if (this.f20180g.get() != 0 || !this.f20180g.compareAndSet(0, 10)) {
            return false;
        }
        m22070d();
        return true;
    }

    /* renamed from: d */
    public final void m22070d() {
        b bVar = this.f20179f;
        if (bVar != null && !bVar.isDisposed()) {
            this.f20179f.dispose();
        }
        this.f20179f = null;
    }

    @Override // p311p4.InterfaceC6611b
    public LiveData<AiCallData<T>> execute() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.f20179f = this.f20178e.subscribe(new g() { // from class: q4.g
            public final void accept(Object obj) {
                C6691j.m22069c(this.f20172a, mutableLiveData, (AiCallData) obj);
            }
        }, new g() { // from class: q4.h
            public final void accept(Object obj) {
                C6691j.m22068b(this.f20174a, mutableLiveData, (Throwable) obj);
            }
        });
        return mutableLiveData;
    }

    @Override // p311p4.InterfaceC6611b
    public boolean isCanceled() {
        return this.f20180g.get() == 10;
    }

    @Override // p311p4.InterfaceC6611b
    public boolean isDone() {
        return this.f20180g.get() == 1;
    }

    public C6691j(InterfaceC6612c<T> callable) {
        this.f20177d = callable;
    }
}
