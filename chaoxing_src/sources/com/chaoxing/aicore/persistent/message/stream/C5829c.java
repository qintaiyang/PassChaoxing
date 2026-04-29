package com.chaoxing.aicore.persistent.message.stream;

import android.os.Handler;
import android.os.Looper;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.stream.C5831e;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aicore.tencent.tts.TencentTimbre;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p1074x5.C41309b;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.stream.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5829c implements C5831e.b {

    /* renamed from: k */
    public static final long f17100k = 20;

    /* renamed from: i */
    public AbstractC40454m f17109i;

    /* renamed from: a */
    public final StringBuilder f17101a = new StringBuilder();

    /* renamed from: b */
    public final AtomicInteger f17102b = new AtomicInteger(0);

    /* renamed from: c */
    public final AtomicBoolean f17103c = new AtomicBoolean(false);

    /* renamed from: d */
    public final AtomicBoolean f17104d = new AtomicBoolean(false);

    /* renamed from: e */
    public final AtomicReference<a> f17105e = new AtomicReference<>(null);

    /* renamed from: f */
    public final C5831e f17106f = new C5831e();

    /* renamed from: g */
    public final Handler f17107g = new Handler(Looper.getMainLooper());

    /* renamed from: h */
    public final StringBuffer f17108h = new StringBuffer();

    /* renamed from: j */
    public final Runnable f17110j = new Runnable() { // from class: com.chaoxing.aicore.persistent.message.stream.b
        @Override // java.lang.Runnable
        public final void run() {
            C5829c.m19479b(this.f17099a);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.message.stream.c$a */
    public interface a {
        /* renamed from: b */
        void mo19498b(String content);

        /* renamed from: d */
        void mo19499d();

        /* renamed from: e */
        void mo19500e(String content);

        /* renamed from: h */
        void mo19501h();
    }

    @Override // com.chaoxing.aicore.persistent.message.stream.C5831e.b
    /* renamed from: a */
    public synchronized void mo19480a() {
        try {
            if (this.f17101a.length() > this.f17102b.get()) {
                this.f17102b.getAndIncrement();
                m19489k(this.f17101a.substring(0, this.f17102b.get()));
            }
            if (this.f17101a.length() == this.f17102b.get() && this.f17103c.get()) {
                m19495q();
                m19486h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public void m19481c(a callback) {
        this.f17105e.set(callback);
        m19488j(m19482d());
        m19493o();
    }

    /* renamed from: d */
    public String m19482d() {
        int i11 = this.f17102b.get();
        return this.f17101a.length() >= i11 ? this.f17101a.substring(0, i11) : this.f17101a.toString();
    }

    /* renamed from: e */
    public void m19483e() {
        this.f17104d.set(true);
        m19495q();
    }

    /* renamed from: f */
    public boolean m19484f() {
        return this.f17104d.get();
    }

    /* renamed from: g */
    public boolean m19485g() {
        return this.f17101a.length() == this.f17102b.get();
    }

    /* renamed from: h */
    public final void m19486h() {
        this.f17104d.set(true);
        this.f17107g.removeCallbacks(this.f17110j);
        this.f17107g.post(this.f17110j);
    }

    /* renamed from: i */
    public final void m19487i() {
        a aVar = this.f17105e.get();
        if (aVar != null) {
            aVar.mo19499d();
        }
    }

    /* renamed from: j */
    public final void m19488j(String displayText) {
        a aVar = this.f17105e.get();
        if (aVar != null) {
            aVar.mo19500e(displayText);
        }
    }

    /* renamed from: k */
    public final void m19489k(String displayText) {
        a aVar = this.f17105e.get();
        if (aVar != null) {
            aVar.mo19498b(displayText);
        }
    }

    /* renamed from: l */
    public void m19490l(AbstractC40454m message) {
        this.f17109i = message;
    }

    /* renamed from: m */
    public final void m19491m(String append, boolean isEnd) {
        if (this.f17109i.m164446K()) {
            TencentFlowingTTS.m20164j().m20173m(append);
            if (isEnd) {
                TencentFlowingTTS.m20164j().m20169h();
            }
        }
    }

    /* renamed from: n */
    public void m19492n() {
        if (this.f17109i.m164446K()) {
            return;
        }
        TencentTimbre tencentTimbreValueOf = TencentTimbre.valueOf(C41309b.m167128c());
        if (this.f17109i.m164497t().isStreaming()) {
            TencentFlowingTTS.m20164j().m20176p(this.f17109i.m164478j(), tencentTimbreValueOf, this.f17108h.toString());
        } else {
            TencentFlowingTTS.m20164j().m20172l(this.f17109i.m164478j(), tencentTimbreValueOf, this.f17108h.toString());
        }
        this.f17109i.m164479j0(true);
    }

    /* renamed from: o */
    public void m19493o() {
        m19494p(0L, 20L);
    }

    /* renamed from: p */
    public void m19494p(long delay, long timeInterval) {
        if (this.f17104d.get() || this.f17106f.m19518b()) {
            return;
        }
        m19495q();
        this.f17106f.m19519c(this);
        this.f17106f.m19520d(delay, timeInterval);
    }

    /* renamed from: q */
    public final void m19495q() {
        this.f17106f.m19519c(null);
        this.f17106f.m19521e();
    }

    /* renamed from: s */
    public void m19497s(String append, boolean streamEnd, boolean isContent) {
        if (isContent) {
            this.f17108h.append(append);
            m19491m(append, streamEnd);
        }
        if (this.f17104d.get()) {
            return;
        }
        this.f17103c.set(streamEnd);
        this.f17101a.append(append);
        if (streamEnd && this.f17101a.length() == this.f17102b.get()) {
            m19486h();
        }
    }

    public C5829c(AbstractC40454m message) {
        this.f17109i = message;
    }

    /* renamed from: b */
    public static /* synthetic */ void m19479b(C5829c c5829c) {
        c5829c.getClass();
        MessageCenter.m19324q().m19333m(c5829c.f17109i);
        a aVar = c5829c.f17105e.get();
        if (aVar != null) {
            aVar.mo19501h();
        }
    }

    /* renamed from: r */
    public void m19496r() {
        m19487i();
        this.f17105e.set(null);
    }
}
