package com.chaoxing.library.async.job;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NewThreadAsyncJob<T> implements InterfaceC40497b<T> {

    /* renamed from: e */
    public static Handler f26475e = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public InterfaceC40498c<T> f26476a;

    /* renamed from: b */
    public InterfaceC40499d<T> f26477b;

    /* renamed from: c */
    public FutureTask<T> f26478c;

    /* renamed from: d */
    public AtomicBoolean f26479d = new AtomicBoolean();

    /* renamed from: f */
    public static /* synthetic */ Object m31209f(NewThreadAsyncJob newThreadAsyncJob, MutableLiveData mutableLiveData) {
        newThreadAsyncJob.f26479d.set(false);
        T tDoInBackground = null;
        try {
            tDoInBackground = newThreadAsyncJob.f26476a.doInBackground();
            mutableLiveData.postValue(C8130a.m31221b(tDoInBackground));
            return tDoInBackground;
        } catch (Throwable th2) {
            mutableLiveData.postValue(C8130a.m31220a(th2));
            return tDoInBackground;
        }
    }

    /* renamed from: h */
    public static /* synthetic */ Object m31211h(NewThreadAsyncJob newThreadAsyncJob) {
        newThreadAsyncJob.f26479d.set(false);
        T tDoInBackground = null;
        try {
            tDoInBackground = newThreadAsyncJob.f26476a.doInBackground();
            newThreadAsyncJob.m31212i(tDoInBackground);
            return tDoInBackground;
        } catch (Throwable th2) {
            newThreadAsyncJob.m31213j(th2);
            return tDoInBackground;
        }
    }

    /* renamed from: i */
    private void m31212i(final T t11) {
        f26475e.post(new Runnable() { // from class: com.chaoxing.library.async.job.l
            @Override // java.lang.Runnable
            public final void run() {
                NewThreadAsyncJob.m31206c(this.f26503a, t11);
            }
        });
    }

    /* renamed from: j */
    private void m31213j(final Throwable tr2) {
        f26475e.post(new Runnable() { // from class: com.chaoxing.library.async.job.m
            @Override // java.lang.Runnable
            public final void run() {
                NewThreadAsyncJob.m31207d(this.f26505a, tr2);
            }
        });
    }

    @Override // p985ud.InterfaceC40497b
    @SuppressLint({"RestrictedApi"})
    /* renamed from: a */
    public void mo31204a(LifecycleOwner owner, InterfaceC40499d<T> callback) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.library.async.job.NewThreadAsyncJob.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                C1715c.m2023a(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner source) {
                source.getLifecycle().removeObserver(this);
                NewThreadAsyncJob.this.cancel();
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
        this.f26477b = callback;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.observe(owner, new Observer() { // from class: com.chaoxing.library.async.job.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NewThreadAsyncJob.m31210g(this.f26500a, (C8130a) obj);
            }
        });
        this.f26478c = new FutureTask<>(new Callable() { // from class: com.chaoxing.library.async.job.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NewThreadAsyncJob.m31209f(this.f26501a, mediatorLiveData);
            }
        });
        new Thread(this.f26478c).start();
    }

    @Override // p985ud.InterfaceC40497b
    /* renamed from: b */
    public void mo31205b(InterfaceC40499d<T> callback) {
        this.f26477b = callback;
        this.f26478c = new FutureTask<>(new Callable() { // from class: com.chaoxing.library.async.job.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NewThreadAsyncJob.m31211h(this.f26499a);
            }
        });
        new Thread(this.f26478c).start();
    }

    @Override // p985ud.InterfaceC40497b
    public void cancel() {
        this.f26479d.set(true);
        FutureTask<T> futureTask = this.f26478c;
        if (futureTask != null) {
            futureTask.cancel(true);
        }
        this.f26476a = null;
        this.f26477b = null;
    }

    @Override // p985ud.InterfaceC40497b
    public void execute() {
        new Thread(new Runnable() { // from class: com.chaoxing.library.async.job.n
            @Override // java.lang.Runnable
            public final void run() {
                NewThreadAsyncJob.m31208e(this.f26507a);
            }
        }).start();
    }

    @Override // p985ud.InterfaceC40497b
    public boolean isCanceled() {
        return this.f26479d.get();
    }

    public NewThreadAsyncJob(InterfaceC40498c<T> jobCallable) {
        this.f26476a = jobCallable;
    }

    /* renamed from: c */
    public static /* synthetic */ void m31206c(NewThreadAsyncJob newThreadAsyncJob, Object obj) {
        InterfaceC40499d<T> interfaceC40499d;
        if (!newThreadAsyncJob.isCanceled() && (interfaceC40499d = newThreadAsyncJob.f26477b) != null) {
            interfaceC40499d.onComplete(obj);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m31207d(NewThreadAsyncJob newThreadAsyncJob, Throwable th2) {
        InterfaceC40499d<T> interfaceC40499d;
        if (!newThreadAsyncJob.isCanceled() && (interfaceC40499d = newThreadAsyncJob.f26477b) != null) {
            interfaceC40499d.onError(th2);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m31208e(NewThreadAsyncJob newThreadAsyncJob) {
        newThreadAsyncJob.getClass();
        try {
            newThreadAsyncJob.f26476a.doInBackground();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m31210g(NewThreadAsyncJob newThreadAsyncJob, C8130a c8130a) {
        InterfaceC40499d<T> interfaceC40499d;
        if (!newThreadAsyncJob.isCanceled() && (interfaceC40499d = newThreadAsyncJob.f26477b) != null) {
            if (c8130a.f26487a == 1) {
                interfaceC40499d.onComplete(c8130a.f26488b);
            } else {
                interfaceC40499d.onError(c8130a.f26489c);
            }
        }
    }
}
