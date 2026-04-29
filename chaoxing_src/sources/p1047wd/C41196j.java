package p1047wd;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.library.async2.CallData;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import java.util.concurrent.atomic.AtomicInteger;
import p1015vd.InterfaceC40730b;
import p1015vd.InterfaceC40731c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wd.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41196j<T> implements InterfaceC40730b<T> {

    /* renamed from: d */
    public InterfaceC40731c<T> f149523d;

    /* renamed from: f */
    public InterfaceC34340b f149525f;

    /* renamed from: g */
    public AtomicInteger f149526g = new AtomicInteger();

    /* renamed from: e */
    public AbstractC34882z<CallData<T>> f149524e = AbstractC34882z.create(new InterfaceC34336c0() { // from class: wd.g
        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public final void mo2138a(InterfaceC34334b0 interfaceC34334b0) {
            C41196j.m166577a(this.f149518a, interfaceC34334b0);
        }
    }).subscribeOn(C34864b.m138669d());

    /* renamed from: a */
    public static /* synthetic */ void m166577a(C41196j c41196j, InterfaceC34334b0 interfaceC34334b0) {
        if (c41196j.f149526g.get() != 0) {
            return;
        }
        try {
            interfaceC34334b0.onNext(CallData.buildSuccess(c41196j.f149523d.doInBackground()));
        } catch (Throwable th2) {
            if (interfaceC34334b0.isDisposed()) {
                th2.printStackTrace();
            } else {
                interfaceC34334b0.onError(th2);
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m166578b(C41196j c41196j, MutableLiveData mutableLiveData, Throwable th2) {
        if (c41196j.f149526g.compareAndSet(0, 1)) {
            mutableLiveData.postValue(CallData.buildError(th2));
        }
        c41196j.m166580d();
    }

    /* renamed from: c */
    public static /* synthetic */ void m166579c(C41196j c41196j, MutableLiveData mutableLiveData, CallData callData) {
        if (c41196j.f149526g.compareAndSet(0, 1)) {
            mutableLiveData.postValue(callData);
        }
        c41196j.m166580d();
    }

    @Override // p1015vd.InterfaceC40730b
    public boolean cancel() {
        if (this.f149526g.get() != 0 || !this.f149526g.compareAndSet(0, 10)) {
            return false;
        }
        m166580d();
        return true;
    }

    /* renamed from: d */
    public final void m166580d() {
        InterfaceC34340b interfaceC34340b = this.f149525f;
        if (interfaceC34340b != null && !interfaceC34340b.isDisposed()) {
            this.f149525f.dispose();
        }
        this.f149525f = null;
    }

    @Override // p1015vd.InterfaceC40730b
    public LiveData<CallData<T>> execute() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.f149525f = this.f149524e.subscribe(new InterfaceC39432g() { // from class: wd.h
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C41196j.m166579c(this.f149519a, mutableLiveData, (CallData) obj);
            }
        }, new InterfaceC39432g() { // from class: wd.i
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C41196j.m166578b(this.f149521a, mutableLiveData, (Throwable) obj);
            }
        });
        return mutableLiveData;
    }

    @Override // p1015vd.InterfaceC40730b
    public boolean isCanceled() {
        return this.f149526g.get() == 10;
    }

    @Override // p1015vd.InterfaceC40730b
    public boolean isDone() {
        return this.f149526g.get() == 1;
    }

    public C41196j(InterfaceC40731c<T> callable) {
        this.f149523d = callable;
    }
}
