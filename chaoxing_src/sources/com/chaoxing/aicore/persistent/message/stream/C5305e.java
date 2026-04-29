package com.chaoxing.aicore.persistent.message.stream;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5305e {

    /* renamed from: a */
    public Timer f15385a;

    /* renamed from: b */
    public a f15386b;

    /* renamed from: c */
    public final AtomicBoolean f15387c = new AtomicBoolean();

    /* renamed from: d */
    public final AtomicReference<b> f15388d = new AtomicReference<>(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.stream.e$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                b bVar = (b) C5305e.this.f15388d.get();
                if (bVar != null) {
                    bVar.mo16220a();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.stream.e$b */
    public interface b {
        /* renamed from: a */
        void mo16220a();
    }

    /* renamed from: b */
    public boolean m16258b() {
        return this.f15387c.get();
    }

    /* renamed from: c */
    public void m16259c(b callback) {
        this.f15388d.set(callback);
    }

    /* renamed from: d */
    public void m16260d(long delay, long period) {
        if (this.f15385a == null) {
            this.f15385a = new Timer();
            a aVar = new a();
            this.f15386b = aVar;
            this.f15385a.schedule(aVar, delay, period);
        }
        this.f15387c.set(true);
    }

    /* renamed from: e */
    public void m16261e() {
        a aVar = this.f15386b;
        if (aVar != null) {
            aVar.cancel();
            this.f15386b = null;
        }
        Timer timer = this.f15385a;
        if (timer != null) {
            timer.cancel();
            this.f15385a = null;
        }
        this.f15387c.set(false);
    }
}
