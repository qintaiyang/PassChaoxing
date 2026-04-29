package com.chaoxing.reader.statistics;

import android.annotation.SuppressLint;
import android.os.Handler;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.reader.statistics.StatisticsTimer;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class StatisticsTimer {

    /* renamed from: e */
    public static StatisticsTimer f89506e;

    /* renamed from: a */
    public Timer f89507a;

    /* renamed from: b */
    public C23868a f89508b;

    /* renamed from: c */
    public final Handler f89509c = new Handler();

    /* renamed from: d */
    public InterfaceC23869b f89510d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.statistics.StatisticsTimer$a */
    public class C23868a extends TimerTask {
        private C23868a() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m96828a(C23868a c23868a) {
            if (StatisticsTimer.this.f89510d != null) {
                StatisticsTimer.this.f89510d.mo95175a();
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            StatisticsTimer.this.f89509c.post(new Runnable() { // from class: com.chaoxing.reader.statistics.b
                @Override // java.lang.Runnable
                public final void run() {
                    StatisticsTimer.C23868a.m96828a(this.f89515a);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.statistics.StatisticsTimer$b */
    public interface InterfaceC23869b {
        /* renamed from: a */
        void mo95175a();
    }

    /* renamed from: e */
    public static StatisticsTimer m96824e() {
        if (f89506e == null) {
            synchronized (StatisticsTimer.class) {
                try {
                    if (f89506e == null) {
                        f89506e = new StatisticsTimer();
                    }
                } finally {
                }
            }
        }
        return f89506e;
    }

    /* renamed from: d */
    public void m96825d() {
        C23868a c23868a = this.f89508b;
        if (c23868a != null) {
            c23868a.cancel();
            this.f89508b = null;
        }
        Timer timer = this.f89507a;
        if (timer != null) {
            timer.cancel();
            this.f89507a = null;
        }
        this.f89509c.removeCallbacksAndMessages(null);
    }

    /* renamed from: f */
    public void m96826f() {
        if (this.f89507a == null) {
            this.f89507a = new Timer();
            C23868a c23868a = new C23868a();
            this.f89508b = c23868a;
            this.f89507a.schedule(c23868a, 30000L, 30000L);
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: g */
    public void m96827g(final LifecycleOwner owner, InterfaceC23869b callback) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.reader.statistics.StatisticsTimer.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    owner.getLifecycle().removeObserver(this);
                    StatisticsTimer.this.f89510d = null;
                }
            }
        });
        this.f89510d = callback;
    }
}
