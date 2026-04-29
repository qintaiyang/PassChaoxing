package com.chaoxing.aicore.persistent.message.stream;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5831e {

    /* renamed from: a */
    public Timer f17112a;

    /* renamed from: b */
    public a f17113b;

    /* renamed from: c */
    public final AtomicBoolean f17114c = new AtomicBoolean();

    /* renamed from: d */
    public final AtomicReference<b> f17115d = new AtomicReference<>(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.stream.e$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                b bVar = (b) C5831e.this.f17115d.get();
                if (bVar != null) {
                    bVar.mo19480a();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.stream.e$b */
    public interface b {
        /* renamed from: a */
        void mo19480a();
    }

    /* renamed from: b */
    public boolean m19518b() {
        return this.f17114c.get();
    }

    /* renamed from: c */
    public void m19519c(b callback) {
        this.f17115d.set(callback);
    }

    /* renamed from: d */
    public void m19520d(long delay, long period) {
        if (this.f17112a == null) {
            this.f17112a = new Timer();
            a aVar = new a();
            this.f17113b = aVar;
            this.f17112a.schedule(aVar, delay, period);
        }
        this.f17114c.set(true);
    }

    /* renamed from: e */
    public void m19521e() {
        a aVar = this.f17113b;
        if (aVar != null) {
            aVar.cancel();
            this.f17113b = null;
        }
        Timer timer = this.f17112a;
        if (timer != null) {
            timer.cancel();
            this.f17112a = null;
        }
        this.f17114c.set(false);
    }
}
