package p873q4;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import java.util.concurrent.atomic.AtomicInteger;
import p850p4.InterfaceC38903b;
import p850p4.InterfaceC38904c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q4.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39194j<T> implements InterfaceC38903b<T> {

    /* renamed from: d */
    public InterfaceC38904c<T> f142498d;

    /* renamed from: f */
    public InterfaceC34340b f142500f;

    /* renamed from: g */
    public AtomicInteger f142501g = new AtomicInteger();

    /* renamed from: e */
    public AbstractC34882z<AiCallData<T>> f142499e = AbstractC34882z.create(new InterfaceC34336c0() { // from class: q4.i
        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public final void mo2138a(InterfaceC34334b0 interfaceC34334b0) {
            C39194j.m159604a(this.f142497a, interfaceC34334b0);
        }
    }).subscribeOn(C34864b.m138669d());

    /* renamed from: a */
    public static /* synthetic */ void m159604a(C39194j c39194j, InterfaceC34334b0 interfaceC34334b0) {
        if (c39194j.f142501g.get() != 0) {
            return;
        }
        try {
            interfaceC34334b0.onNext(AiCallData.buildSuccess(c39194j.f142498d.doInBackground()));
        } catch (Throwable th2) {
            if (interfaceC34334b0.isDisposed()) {
                th2.printStackTrace();
            } else {
                interfaceC34334b0.onError(th2);
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m159605b(C39194j c39194j, MutableLiveData mutableLiveData, Throwable th2) {
        if (c39194j.f142501g.compareAndSet(0, 1)) {
            mutableLiveData.postValue(AiCallData.buildError(th2));
        }
        c39194j.m159607d();
    }

    /* renamed from: c */
    public static /* synthetic */ void m159606c(C39194j c39194j, MutableLiveData mutableLiveData, AiCallData aiCallData) {
        if (c39194j.f142501g.compareAndSet(0, 1)) {
            mutableLiveData.postValue(aiCallData);
        }
        c39194j.m159607d();
    }

    @Override // p850p4.InterfaceC38903b
    public boolean cancel() {
        if (this.f142501g.get() != 0 || !this.f142501g.compareAndSet(0, 10)) {
            return false;
        }
        m159607d();
        return true;
    }

    /* renamed from: d */
    public final void m159607d() {
        InterfaceC34340b interfaceC34340b = this.f142500f;
        if (interfaceC34340b != null && !interfaceC34340b.isDisposed()) {
            this.f142500f.dispose();
        }
        this.f142500f = null;
    }

    @Override // p850p4.InterfaceC38903b
    public LiveData<AiCallData<T>> execute() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.f142500f = this.f142499e.subscribe(new InterfaceC39432g() { // from class: q4.g
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C39194j.m159606c(this.f142493a, mutableLiveData, (AiCallData) obj);
            }
        }, new InterfaceC39432g() { // from class: q4.h
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                C39194j.m159605b(this.f142495a, mutableLiveData, (Throwable) obj);
            }
        });
        return mutableLiveData;
    }

    @Override // p850p4.InterfaceC38903b
    public boolean isCanceled() {
        return this.f142501g.get() == 10;
    }

    @Override // p850p4.InterfaceC38903b
    public boolean isDone() {
        return this.f142501g.get() == 1;
    }

    public C39194j(InterfaceC38904c<T> callable) {
        this.f142498d = callable;
    }
}
