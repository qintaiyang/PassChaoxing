package master.flame.danmaku.p765ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedList;
import java.util.Locale;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import master.flame.danmaku.controller.C37707d;
import master.flame.danmaku.controller.HandlerC37706c;
import master.flame.danmaku.controller.InterfaceC37709f;
import master.flame.danmaku.controller.InterfaceC37710g;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import o70.AbstractC38110a;
import q70.InterfaceC39239a;
import s70.C40025c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DanmakuView extends View implements InterfaceC37709f, InterfaceC37710g {

    /* renamed from: v */
    public static final String f139100v = "DanmakuView";

    /* renamed from: w */
    public static final int f139101w = 50;

    /* renamed from: x */
    public static final int f139102x = 1000;

    /* renamed from: a */
    public HandlerC37706c.d f139103a;

    /* renamed from: b */
    public HandlerThread f139104b;

    /* renamed from: c */
    public volatile HandlerC37706c f139105c;

    /* renamed from: d */
    public boolean f139106d;

    /* renamed from: e */
    public boolean f139107e;

    /* renamed from: f */
    public InterfaceC37709f.a f139108f;

    /* renamed from: g */
    public float f139109g;

    /* renamed from: h */
    public float f139110h;

    /* renamed from: i */
    public View.OnClickListener f139111i;

    /* renamed from: j */
    public C37722a f139112j;

    /* renamed from: k */
    public boolean f139113k;

    /* renamed from: l */
    public boolean f139114l;

    /* renamed from: m */
    public int f139115m;

    /* renamed from: n */
    public Object f139116n;

    /* renamed from: o */
    public boolean f139117o;

    /* renamed from: p */
    public boolean f139118p;

    /* renamed from: q */
    public long f139119q;

    /* renamed from: r */
    public LinkedList<Long> f139120r;

    /* renamed from: s */
    public boolean f139121s;

    /* renamed from: t */
    public int f139122t;

    /* renamed from: u */
    public Runnable f139123u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: master.flame.danmaku.ui.widget.DanmakuView$a */
    public class RunnableC37718a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC37718a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HandlerC37706c handlerC37706c = DanmakuView.this.f139105c;
            if (handlerC37706c == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            DanmakuView.m155151y(DanmakuView.this);
            if (DanmakuView.this.f139122t <= 4 && !DanmakuView.super.isShown()) {
                handlerC37706c.postDelayed(this, DanmakuView.this.f139122t * 100);
            } else {
                handlerC37706c.resume();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public DanmakuView(Context context) {
        super(context);
        this.f139107e = true;
        this.f139114l = true;
        this.f139115m = 0;
        this.f139116n = new Object();
        this.f139117o = false;
        this.f139118p = false;
        this.f139122t = 0;
        this.f139123u = new RunnableC37718a();
        m155147C();
    }

    /* renamed from: I */
    private synchronized void m155149I() {
        try {
            if (this.f139105c == null) {
                return;
            }
            HandlerC37706c handlerC37706c = this.f139105c;
            this.f139105c = null;
            m155158J();
            if (handlerC37706c != null) {
                handlerC37706c.quit();
            }
            HandlerThread handlerThread = this.f139104b;
            this.f139104b = null;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
                handlerThread.quit();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: B */
    public synchronized Looper m155153B(int i11) {
        try {
            HandlerThread handlerThread = this.f139104b;
            if (handlerThread != null) {
                handlerThread.quit();
                this.f139104b = null;
            }
            if (i11 == 1) {
                return Looper.getMainLooper();
            }
            int i12 = i11 != 2 ? i11 != 3 ? 0 : 19 : -8;
            HandlerThread handlerThread2 = new HandlerThread("DFM Handler Thread #" + i12, i12);
            this.f139104b = handlerThread2;
            handlerThread2.start();
            return this.f139104b.getLooper();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: E */
    public final void m155155E() {
        this.f139121s = true;
        m155154D();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: F */
    public final void m155156F() {
        this.f139118p = true;
        postInvalidateOnAnimation();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: h */
    public long mo155013h() {
        this.f139114l = false;
        if (this.f139105c == null) {
            return 0L;
        }
        return this.f139105c.hideDanmakus(true);
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void hide() {
        this.f139114l = false;
        if (this.f139105c == null) {
            return;
        }
        this.f139105c.hideDanmakus(false);
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: j */
    public void mo155014j(Long l11) {
        this.f139114l = true;
        this.f139121s = false;
        if (this.f139105c == null) {
            return;
        }
        this.f139105c.showDanmakus(l11);
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: l */
    public void mo155016l() {
        this.f139118p = true;
        this.f139105c.forceRender();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void show() {
        mo155014j(null);
    }

    /* renamed from: G */
    private void m155148G() {
        if (this.f139105c == null) {
            this.f139105c = new HandlerC37706c(m155153B(this.f139115m), this, this.f139114l);
        }
    }

    /* renamed from: y */
    public static /* synthetic */ int m155151y(DanmakuView danmakuView) {
        int i11 = danmakuView.f139122t;
        danmakuView.f139122t = i11 + 1;
        return i11;
    }

    /* renamed from: D */
    public void m155154D() {
        if (this.f139114l) {
            m155156F();
            synchronized (this.f139116n) {
                while (!this.f139117o && this.f139105c != null) {
                    try {
                        this.f139116n.wait(200L);
                    } catch (InterruptedException unused) {
                        if (!this.f139114l || this.f139105c == null || this.f139105c.isStop()) {
                            break;
                        } else {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                this.f139117o = false;
            }
        }
    }

    /* renamed from: J */
    public final void m155158J() {
        synchronized (this.f139116n) {
            this.f139117o = true;
            this.f139116n.notifyAll();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: a */
    public void mo155006a(AbstractC37394d abstractC37394d) {
        if (this.f139105c != null) {
            this.f139105c.addDanmaku(abstractC37394d);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: b */
    public void mo155007b(long j11) {
        if (this.f139105c == null) {
            m155148G();
        } else {
            this.f139105c.removeCallbacksAndMessages(null);
        }
        this.f139105c.obtainMessage(1, Long.valueOf(j11)).sendToTarget();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: c */
    public void mo155008c(AbstractC37394d abstractC37394d, boolean z11) {
        if (this.f139105c != null) {
            this.f139105c.invalidateDanmaku(abstractC37394d, z11);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: d */
    public void mo155009d(boolean z11) {
        if (this.f139105c != null) {
            this.f139105c.removeAllDanmakus(z11);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f, master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: e */
    public boolean mo155010e() {
        return this.f139107e;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: f */
    public void mo155011f() {
        if (this.f139105c != null) {
            this.f139105c.removeAllLiveDanmakus();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: g */
    public void mo155012g(boolean z11) {
        this.f139113k = z11;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public DanmakuContext getConfig() {
        if (this.f139105c == null) {
            return null;
        }
        return this.f139105c.getConfig();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public long getCurrentTime() {
        if (this.f139105c != null) {
            return this.f139105c.getCurrentTime();
        }
        return 0L;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public InterfaceC37403m getCurrentVisibleDanmakus() {
        if (this.f139105c != null) {
            return this.f139105c.getCurrentVisibleDanmakus();
        }
        return null;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public InterfaceC37709f.a getOnDanmakuClickListener() {
        return this.f139108f;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public float getXOff() {
        return this.f139109g;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public float getYOff() {
        return this.f139110h;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: i */
    public long mo155023i() {
        if (!this.f139106d) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long jM162717b = C40025c.m162717b();
        m155154D();
        return C40025c.m162717b() - jM162717b;
    }

    @Override // android.view.View, master.flame.danmaku.controller.InterfaceC37709f
    public boolean isShown() {
        return this.f139114l && super.isShown();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: k */
    public boolean mo155015k() {
        return this.f139105c != null && this.f139105c.isPrepared();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: m */
    public void mo155017m() {
        if (this.f139105c != null) {
            this.f139105c.clearDanmakusOnScreen();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: n */
    public boolean mo155024n() {
        return this.f139106d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (!this.f139114l && !this.f139118p) {
            super.onDraw(canvas);
            return;
        }
        if (this.f139121s) {
            C37707d.m154980a(canvas);
            this.f139121s = false;
        } else if (this.f139105c != null) {
            InterfaceC39239a.c cVarDraw = this.f139105c.draw(canvas);
            if (this.f139113k) {
                if (this.f139120r == null) {
                    this.f139120r = new LinkedList<>();
                }
                C37707d.m154983d(canvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(m155146A()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(cVarDraw.f142598r), Long.valueOf(cVarDraw.f142599s)));
            }
        }
        this.f139118p = false;
        m155158J();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM155189k = this.f139112j.m155189k(motionEvent);
        return !zM155189k ? super.onTouchEvent(motionEvent) : zM155189k;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void pause() {
        if (this.f139105c != null) {
            this.f139105c.removeCallbacks(this.f139123u);
            this.f139105c.pause();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: q */
    public void mo155019q(Long l11) {
        if (this.f139105c != null) {
            this.f139105c.seekTo(l11);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: r */
    public void mo155020r(InterfaceC37709f.a aVar, float f11, float f12) {
        this.f139108f = aVar;
        this.f139109g = f11;
        this.f139110h = f12;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void resume() {
        if (this.f139105c != null && this.f139105c.isPrepared()) {
            this.f139122t = 0;
            this.f139105c.post(this.f139123u);
        } else if (this.f139105c == null) {
            m155157H();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void setCallback(HandlerC37706c.d dVar) {
        this.f139103a = dVar;
        if (this.f139105c != null) {
            this.f139105c.setCallback(dVar);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void setDrawingThreadType(int i11) {
        this.f139115m = i11;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void setOnDanmakuClickListener(InterfaceC37709f.a aVar) {
        this.f139108f = aVar;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void start() {
        mo155007b(0L);
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: t */
    public boolean mo155021t() {
        if (this.f139105c != null) {
            return this.f139105c.isStop();
        }
        return false;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void toggle() {
        if (this.f139106d) {
            if (this.f139105c == null) {
                start();
            } else if (this.f139105c.isStop()) {
                resume();
            } else {
                pause();
            }
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: w */
    public void mo155022w(boolean z11) {
        this.f139107e = z11;
    }

    /* renamed from: A */
    private float m155146A() {
        long jM162717b = C40025c.m162717b();
        this.f139120r.addLast(Long.valueOf(jM162717b));
        Long lPeekFirst = this.f139120r.peekFirst();
        if (lPeekFirst == null) {
            return 0.0f;
        }
        float fLongValue = jM162717b - lPeekFirst.longValue();
        if (this.f139120r.size() > 50) {
            this.f139120r.removeFirst();
        }
        if (fLongValue <= 0.0f) {
            return 0.0f;
        }
        return (this.f139120r.size() * 1000) / fLongValue;
    }

    /* renamed from: C */
    private void m155147C() {
        this.f139119q = Thread.currentThread().getId();
        setBackgroundColor(0);
        setDrawingCacheBackgroundColor(0);
        C37707d.m154985f(true, false);
        this.f139112j = C37722a.m155188j(this);
    }

    /* renamed from: H */
    public void m155157H() {
        stop();
        start();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    public void clear() {
        if (!mo155024n()) {
            return;
        }
        if (this.f139114l && Thread.currentThread().getId() != this.f139119q) {
            m155155E();
        } else {
            this.f139121s = true;
            m155156F();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    public int getViewHeight() {
        return super.getHeight();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    public int getViewWidth() {
        return super.getWidth();
    }

    @Override // android.view.View, master.flame.danmaku.controller.InterfaceC37709f, master.flame.danmaku.controller.InterfaceC37710g
    @SuppressLint({"NewApi"})
    public boolean isHardwareAccelerated() {
        return super.isHardwareAccelerated();
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f139105c != null) {
            this.f139105c.notifyDispSizeChanged(i13 - i11, i14 - i12);
        }
        this.f139106d = true;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: p */
    public void mo155018p(AbstractC38110a abstractC38110a, DanmakuContext danmakuContext) {
        m155148G();
        this.f139105c.setConfig(danmakuContext);
        this.f139105c.setParser(abstractC38110a);
        this.f139105c.setCallback(this.f139103a);
        this.f139105c.prepare();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void release() {
        stop();
        LinkedList<Long> linkedList = this.f139120r;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void stop() {
        m155149I();
    }

    public DanmakuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f139107e = true;
        this.f139114l = true;
        this.f139115m = 0;
        this.f139116n = new Object();
        this.f139117o = false;
        this.f139118p = false;
        this.f139122t = 0;
        this.f139123u = new RunnableC37718a();
        m155147C();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public View getView() {
        return this;
    }

    public DanmakuView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f139107e = true;
        this.f139114l = true;
        this.f139115m = 0;
        this.f139116n = new Object();
        this.f139117o = false;
        this.f139118p = false;
        this.f139122t = 0;
        this.f139123u = new RunnableC37718a();
        m155147C();
    }
}
