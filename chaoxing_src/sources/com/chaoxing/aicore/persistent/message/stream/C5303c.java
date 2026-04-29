package com.chaoxing.aicore.persistent.message.stream;

import android.os.Handler;
import android.os.Looper;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.stream.C5305e;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aicore.tencent.tts.TencentTimbre;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p363u5.AbstractC7384m;
import p393x5.C7756b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5303c implements C5305e.b {

    /* renamed from: k */
    public static final long f15373k = 20;

    /* renamed from: i */
    public AbstractC7384m f15382i;

    /* renamed from: a */
    public final StringBuilder f15374a = new StringBuilder();

    /* renamed from: b */
    public final AtomicInteger f15375b = new AtomicInteger(0);

    /* renamed from: c */
    public final AtomicBoolean f15376c = new AtomicBoolean(false);

    /* renamed from: d */
    public final AtomicBoolean f15377d = new AtomicBoolean(false);

    /* renamed from: e */
    public final AtomicReference<a> f15378e = new AtomicReference<>(null);

    /* renamed from: f */
    public final C5305e f15379f = new C5305e();

    /* renamed from: g */
    public final Handler f15380g = new Handler(Looper.getMainLooper());

    /* renamed from: h */
    public final StringBuffer f15381h = new StringBuffer();

    /* renamed from: j */
    public final Runnable f15383j = new Runnable() { // from class: com.chaoxing.aicore.persistent.message.stream.b
        @Override // java.lang.Runnable
        public final void run() {
            C5303c.m16219b(this.f15372a);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.stream.c$a */
    public interface a {
        /* renamed from: b */
        void mo16238b(String content);

        /* renamed from: d */
        void mo16239d();

        /* renamed from: e */
        void mo16240e(String content);

        /* renamed from: h */
        void mo16241h();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5305e.b
    /* renamed from: a */
    public synchronized void mo16220a() {
        try {
            if (this.f15374a.length() > this.f15375b.get()) {
                this.f15375b.getAndIncrement();
                m16229k(this.f15374a.substring(0, this.f15375b.get()));
            }
            if (this.f15374a.length() == this.f15375b.get() && this.f15376c.get()) {
                m16235q();
                m16226h();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public void m16221c(a callback) {
        this.f15378e.set(callback);
        m16228j(m16222d());
        m16233o();
    }

    /* renamed from: d */
    public String m16222d() {
        int i9 = this.f15375b.get();
        return this.f15374a.length() >= i9 ? this.f15374a.substring(0, i9) : this.f15374a.toString();
    }

    /* renamed from: e */
    public void m16223e() {
        this.f15377d.set(true);
        m16235q();
    }

    /* renamed from: f */
    public boolean m16224f() {
        return this.f15377d.get();
    }

    /* renamed from: g */
    public boolean m16225g() {
        return this.f15374a.length() == this.f15375b.get();
    }

    /* renamed from: h */
    public final void m16226h() {
        this.f15377d.set(true);
        this.f15380g.removeCallbacks(this.f15383j);
        this.f15380g.post(this.f15383j);
    }

    /* renamed from: i */
    public final void m16227i() {
        a aVar = this.f15378e.get();
        if (aVar != null) {
            aVar.mo16239d();
        }
    }

    /* renamed from: j */
    public final void m16228j(String displayText) {
        a aVar = this.f15378e.get();
        if (aVar != null) {
            aVar.mo16240e(displayText);
        }
    }

    /* renamed from: k */
    public final void m16229k(String displayText) {
        a aVar = this.f15378e.get();
        if (aVar != null) {
            aVar.mo16238b(displayText);
        }
    }

    /* renamed from: l */
    public void m16230l(AbstractC7384m message) {
        this.f15382i = message;
    }

    /* renamed from: m */
    public final void m16231m(String append, boolean isEnd) {
        if (this.f15382i.m24668K()) {
            TencentFlowingTTS.m16905j().m16914m(append);
            if (isEnd) {
                TencentFlowingTTS.m16905j().m16910h();
            }
        }
    }

    /* renamed from: n */
    public void m16232n() {
        if (this.f15382i.m24668K()) {
            return;
        }
        TencentTimbre tencentTimbreValueOf = TencentTimbre.valueOf(C7756b.m25385c());
        if (this.f15382i.m24719t().isStreaming()) {
            TencentFlowingTTS.m16905j().m16917p(this.f15382i.m24700j(), tencentTimbreValueOf, this.f15381h.toString());
        } else {
            TencentFlowingTTS.m16905j().m16913l(this.f15382i.m24700j(), tencentTimbreValueOf, this.f15381h.toString());
        }
        this.f15382i.m24701j0(true);
    }

    /* renamed from: o */
    public void m16233o() {
        m16234p(0L, 20L);
    }

    /* renamed from: p */
    public void m16234p(long delay, long timeInterval) {
        if (this.f15377d.get() || this.f15379f.m16258b()) {
            return;
        }
        m16235q();
        this.f15379f.m16259c(this);
        this.f15379f.m16260d(delay, timeInterval);
    }

    /* renamed from: q */
    public final void m16235q() {
        this.f15379f.m16259c(null);
        this.f15379f.m16261e();
    }

    /* renamed from: s */
    public void m16237s(String append, boolean streamEnd, boolean isContent) {
        if (isContent) {
            this.f15381h.append(append);
            m16231m(append, streamEnd);
        }
        if (this.f15377d.get()) {
            return;
        }
        this.f15376c.set(streamEnd);
        this.f15374a.append(append);
        if (streamEnd && this.f15374a.length() == this.f15375b.get()) {
            m16226h();
        }
    }

    public C5303c(AbstractC7384m message) {
        this.f15382i = message;
    }

    /* renamed from: b */
    public static /* synthetic */ void m16219b(C5303c c5303c) {
        c5303c.getClass();
        MessageCenter.m16064q().m16073m(c5303c.f15382i);
        a aVar = c5303c.f15378e.get();
        if (aVar != null) {
            aVar.mo16241h();
        }
    }

    /* renamed from: r */
    public void m16236r() {
        m16227i();
        this.f15378e.set(null);
    }
}
