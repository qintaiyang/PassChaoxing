package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p40.InterfaceC38909e;
import p40.InterfaceC38910f;
import s40.InterfaceC39988a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.schedulers.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C34786g extends AbstractC34354h0.c implements InterfaceC34340b {

    /* renamed from: a */
    public final ScheduledExecutorService f131968a;

    /* renamed from: b */
    public volatile boolean f131969b;

    @Override // io.reactivex.AbstractC34354h0.c
    @InterfaceC38909e
    public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable) {
        return schedule(runnable, 0L, null);
    }

    /* renamed from: b */
    public InterfaceC34340b m138418b(Runnable runnable, long j11, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(C41128a.m166355b0(runnable));
        try {
            scheduledDirectTask.setFuture(j11 <= 0 ? this.f131968a.submit(scheduledDirectTask) : this.f131968a.schedule(scheduledDirectTask, j11, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e11) {
            C41128a.m166350Y(e11);
            return EmptyDisposable.INSTANCE;
        }
    }

    /* renamed from: d */
    public void m138420d() {
        if (this.f131969b) {
            return;
        }
        this.f131969b = true;
        this.f131968a.shutdown();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        if (this.f131969b) {
            return;
        }
        this.f131969b = true;
        this.f131968a.shutdownNow();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.f131969b;
    }

    @Override // io.reactivex.AbstractC34354h0.c
    @InterfaceC38909e
    public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
        return this.f131969b ? EmptyDisposable.INSTANCE : m138417a(runnable, j11, timeUnit, null);
    }

    public C34786g(ThreadFactory threadFactory) {
        this.f131968a = C34789j.m138421a(threadFactory);
    }

    @InterfaceC38909e
    /* renamed from: a */
    public ScheduledRunnable m138417a(Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit, @InterfaceC38910f InterfaceC39988a interfaceC39988a) {
        Future<?> futureSchedule;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(C41128a.m166355b0(runnable), interfaceC39988a);
        if (interfaceC39988a != null && !interfaceC39988a.mo137940c(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j11 <= 0) {
                futureSchedule = this.f131968a.submit((Callable) scheduledRunnable);
            } else {
                futureSchedule = this.f131968a.schedule((Callable) scheduledRunnable, j11, timeUnit);
            }
            scheduledRunnable.setFuture(futureSchedule);
            return scheduledRunnable;
        } catch (RejectedExecutionException e11) {
            if (interfaceC39988a != null) {
                interfaceC39988a.mo137938a(scheduledRunnable);
            }
            C41128a.m166350Y(e11);
            return scheduledRunnable;
        }
    }

    /* renamed from: c */
    public InterfaceC34340b m138419c(Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        Runnable runnableM166355b0 = C41128a.m166355b0(runnable);
        if (j12 <= 0) {
            CallableC34783d callableC34783d = new CallableC34783d(runnableM166355b0, this.f131968a);
            try {
                if (j11 <= 0) {
                    futureSchedule = this.f131968a.submit(callableC34783d);
                } else {
                    futureSchedule = this.f131968a.schedule(callableC34783d, j11, timeUnit);
                }
                callableC34783d.setFirst(futureSchedule);
                return callableC34783d;
            } catch (RejectedExecutionException e11) {
                C41128a.m166350Y(e11);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableM166355b0);
        try {
            scheduledDirectPeriodicTask.setFuture(this.f131968a.scheduleAtFixedRate(scheduledDirectPeriodicTask, j11, j12, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e12) {
            C41128a.m166350Y(e12);
            return EmptyDisposable.INSTANCE;
        }
    }
}
