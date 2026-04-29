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
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class JavaAsyncJob<T> implements InterfaceC40497b<T> {

    /* renamed from: f */
    public static Handler f26468f = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public InterfaceC40498c<T> f26469a;

    /* renamed from: b */
    public InterfaceC40499d<T> f26470b;

    /* renamed from: c */
    public Executor f26471c;

    /* renamed from: d */
    public FutureTask<T> f26472d;

    /* renamed from: e */
    public AtomicBoolean f26473e = new AtomicBoolean();

    /* renamed from: c */
    public static /* synthetic */ Object m31196c(JavaAsyncJob javaAsyncJob, MutableLiveData mutableLiveData) {
        javaAsyncJob.f26473e.set(false);
        T tDoInBackground = null;
        try {
            tDoInBackground = javaAsyncJob.f26469a.doInBackground();
            mutableLiveData.postValue(C8130a.m31221b(tDoInBackground));
            return tDoInBackground;
        } catch (Throwable th2) {
            mutableLiveData.postValue(C8130a.m31220a(th2));
            return tDoInBackground;
        }
    }

    /* renamed from: h */
    public static /* synthetic */ Object m31201h(JavaAsyncJob javaAsyncJob) {
        javaAsyncJob.f26473e.set(false);
        T tDoInBackground = null;
        try {
            tDoInBackground = javaAsyncJob.f26469a.doInBackground();
            javaAsyncJob.m31202i(tDoInBackground);
            return tDoInBackground;
        } catch (Throwable th2) {
            javaAsyncJob.m31203j(th2);
            return tDoInBackground;
        }
    }

    /* renamed from: i */
    private void m31202i(final T t11) {
        f26468f.post(new Runnable() { // from class: com.chaoxing.library.async.job.d
            @Override // java.lang.Runnable
            public final void run() {
                JavaAsyncJob.m31199f(this.f26493a, t11);
            }
        });
    }

    /* renamed from: j */
    private void m31203j(final Throwable tr2) {
        f26468f.post(new Runnable() { // from class: com.chaoxing.library.async.job.c
            @Override // java.lang.Runnable
            public final void run() {
                JavaAsyncJob.m31197d(this.f26491a, tr2);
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
        owner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.library.async.job.JavaAsyncJob.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                C1715c.m2023a(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner source) {
                source.getLifecycle().removeObserver(this);
                JavaAsyncJob.this.cancel();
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
        this.f26470b = callback;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.observe(owner, new Observer() { // from class: com.chaoxing.library.async.job.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                JavaAsyncJob.m31198e(this.f26496a, (C8130a) obj);
            }
        });
        FutureTask<T> futureTask = new FutureTask<>(new Callable() { // from class: com.chaoxing.library.async.job.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return JavaAsyncJob.m31196c(this.f26497a, mediatorLiveData);
            }
        });
        this.f26472d = futureTask;
        this.f26471c.execute(futureTask);
    }

    @Override // p985ud.InterfaceC40497b
    /* renamed from: b */
    public void mo31205b(InterfaceC40499d<T> callback) {
        this.f26470b = callback;
        FutureTask<T> futureTask = new FutureTask<>(new Callable() { // from class: com.chaoxing.library.async.job.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return JavaAsyncJob.m31201h(this.f26490a);
            }
        });
        this.f26472d = futureTask;
        this.f26471c.execute(futureTask);
    }

    @Override // p985ud.InterfaceC40497b
    public void cancel() {
        this.f26473e.set(true);
        FutureTask<T> futureTask = this.f26472d;
        if (futureTask != null) {
            futureTask.cancel(true);
        }
        this.f26469a = null;
        this.f26470b = null;
    }

    @Override // p985ud.InterfaceC40497b
    public void execute() {
        this.f26471c.execute(new Runnable() { // from class: com.chaoxing.library.async.job.e
            @Override // java.lang.Runnable
            public final void run() {
                JavaAsyncJob.m31200g(this.f26495a);
            }
        });
    }

    @Override // p985ud.InterfaceC40497b
    public boolean isCanceled() {
        return this.f26473e.get();
    }

    public JavaAsyncJob(InterfaceC40498c<T> jobCallable, Executor executor) {
        this.f26469a = jobCallable;
        this.f26471c = executor;
    }

    /* renamed from: d */
    public static /* synthetic */ void m31197d(JavaAsyncJob javaAsyncJob, Throwable th2) {
        InterfaceC40499d<T> interfaceC40499d;
        if (!javaAsyncJob.isCanceled() && (interfaceC40499d = javaAsyncJob.f26470b) != null) {
            interfaceC40499d.onError(th2);
        }
    }

    /* renamed from: e */
    public static /* synthetic */ void m31198e(JavaAsyncJob javaAsyncJob, C8130a c8130a) {
        InterfaceC40499d<T> interfaceC40499d;
        if (!javaAsyncJob.isCanceled() && (interfaceC40499d = javaAsyncJob.f26470b) != null) {
            if (c8130a.f26487a == 1) {
                interfaceC40499d.onComplete(c8130a.f26488b);
            } else {
                interfaceC40499d.onError(c8130a.f26489c);
            }
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m31199f(JavaAsyncJob javaAsyncJob, Object obj) {
        InterfaceC40499d<T> interfaceC40499d;
        if (!javaAsyncJob.isCanceled() && (interfaceC40499d = javaAsyncJob.f26470b) != null) {
            interfaceC40499d.onComplete(obj);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m31200g(JavaAsyncJob javaAsyncJob) {
        javaAsyncJob.getClass();
        try {
            javaAsyncJob.f26469a.doInBackground();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
