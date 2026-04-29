package com.chaoxing.library.async.job;

import androidx.annotation.NonNull;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.schedulers.C34864b;
import java.util.concurrent.atomic.AtomicBoolean;
import o40.C38092b;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RxjavaAsyncJob<T> implements InterfaceC40497b<T>, InterfaceC40499d<T> {

    /* renamed from: a */
    public InterfaceC40498c<T> f26481a;

    /* renamed from: b */
    public InterfaceC40499d<T> f26482b;

    /* renamed from: d */
    public InterfaceC34340b f26484d;

    /* renamed from: e */
    public AtomicBoolean f26485e = new AtomicBoolean();

    /* renamed from: c */
    public AbstractC34882z<C8130a<T>> f26483c = AbstractC34882z.create(new InterfaceC34336c0() { // from class: com.chaoxing.library.async.job.v
        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public final void mo2138a(InterfaceC34334b0 interfaceC34334b0) {
            RxjavaAsyncJob.m31217f(this.f26514a, interfaceC34334b0);
        }
    }).subscribeOn(C34864b.m138669d());

    /* renamed from: f */
    public static /* synthetic */ void m31217f(RxjavaAsyncJob rxjavaAsyncJob, InterfaceC34334b0 interfaceC34334b0) {
        rxjavaAsyncJob.f26485e.set(false);
        try {
            interfaceC34334b0.onNext(C8130a.m31221b(rxjavaAsyncJob.f26481a.doInBackground()));
        } catch (Throwable th2) {
            if (interfaceC34334b0.isDisposed()) {
                th2.printStackTrace();
            } else {
                interfaceC34334b0.onError(th2);
            }
        }
    }

    @Override // p985ud.InterfaceC40497b
    /* renamed from: a */
    public void mo31204a(LifecycleOwner owner, InterfaceC40499d<T> callback) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.library.async.job.RxjavaAsyncJob.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                C1715c.m2023a(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner source) {
                source.getLifecycle().removeObserver(this);
                RxjavaAsyncJob.this.cancel();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                C1715c.m2025c(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                C1715c.m2026d(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                C1715c.m2027e(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                C1715c.m2028f(this, lifecycleOwner);
            }
        });
        this.f26482b = callback;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.observe(owner, new Observer() { // from class: com.chaoxing.library.async.job.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RxjavaAsyncJob.m31218g(this.f26510a, (C8130a) obj);
            }
        });
        this.f26484d = this.f26483c.observeOn(C38092b.m156823c()).subscribe(new InterfaceC39432g() { // from class: com.chaoxing.library.async.job.s
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                mediatorLiveData.postValue((C8130a) obj);
            }
        }, new InterfaceC39432g() { // from class: com.chaoxing.library.async.job.t
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                mediatorLiveData.postValue(C8130a.m31220a((Throwable) obj));
            }
        });
    }

    @Override // p985ud.InterfaceC40497b
    /* renamed from: b */
    public void mo31205b(InterfaceC40499d<T> callback) {
        this.f26482b = callback;
        this.f26484d = this.f26483c.observeOn(C38092b.m156823c()).subscribe(new InterfaceC39432g() { // from class: com.chaoxing.library.async.job.u
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                RxjavaAsyncJob.m31216e(this.f26513a, (C8130a) obj);
            }
        }, new C8146q(this));
    }

    @Override // p985ud.InterfaceC40497b
    public void cancel() {
        this.f26485e.set(true);
        m31219h();
    }

    @Override // p985ud.InterfaceC40497b
    public void execute() {
        this.f26484d = this.f26483c.subscribe(new InterfaceC39432g() { // from class: com.chaoxing.library.async.job.p
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                RxjavaAsyncJob.m31215d(this.f26508a, (C8130a) obj);
            }
        }, new C8146q(this));
    }

    /* renamed from: h */
    public final void m31219h() {
        InterfaceC34340b interfaceC34340b = this.f26484d;
        if (interfaceC34340b != null && !interfaceC34340b.isDisposed()) {
            this.f26484d.dispose();
        }
        this.f26484d = null;
        this.f26481a = null;
        this.f26482b = null;
    }

    @Override // p985ud.InterfaceC40497b
    public boolean isCanceled() {
        return this.f26485e.get();
    }

    @Override // p985ud.InterfaceC40499d
    public void onComplete(T t11) {
        InterfaceC40499d<T> interfaceC40499d = this.f26482b;
        if (interfaceC40499d != null) {
            interfaceC40499d.onComplete(t11);
        }
        m31219h();
    }

    @Override // p985ud.InterfaceC40499d
    public void onError(Throwable tr2) {
        InterfaceC40499d<T> interfaceC40499d = this.f26482b;
        if (interfaceC40499d != null) {
            interfaceC40499d.onError(tr2);
        }
        m31219h();
    }

    public RxjavaAsyncJob(InterfaceC40498c<T> jobCallable) {
        this.f26481a = jobCallable;
    }

    /* renamed from: d */
    public static /* synthetic */ void m31215d(RxjavaAsyncJob rxjavaAsyncJob, C8130a c8130a) {
        rxjavaAsyncJob.getClass();
        rxjavaAsyncJob.onComplete(c8130a.f26488b);
    }

    /* renamed from: e */
    public static /* synthetic */ void m31216e(RxjavaAsyncJob rxjavaAsyncJob, C8130a c8130a) {
        rxjavaAsyncJob.getClass();
        rxjavaAsyncJob.onComplete(c8130a.f26488b);
    }

    /* renamed from: g */
    public static /* synthetic */ void m31218g(RxjavaAsyncJob rxjavaAsyncJob, C8130a c8130a) {
        if (!rxjavaAsyncJob.isCanceled()) {
            if (c8130a.f26487a == 1) {
                rxjavaAsyncJob.onComplete(c8130a.f26488b);
            } else {
                rxjavaAsyncJob.onError(c8130a.f26489c);
            }
        }
    }
}
