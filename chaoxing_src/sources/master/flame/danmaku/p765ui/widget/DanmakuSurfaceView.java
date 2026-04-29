package master.flame.danmaku.p765ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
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
public class DanmakuSurfaceView extends SurfaceView implements InterfaceC37709f, InterfaceC37710g, SurfaceHolder.Callback {

    /* renamed from: o */
    public static final String f139067o = "DanmakuSurfaceView";

    /* renamed from: p */
    public static final int f139068p = 50;

    /* renamed from: q */
    public static final int f139069q = 1000;

    /* renamed from: a */
    public HandlerC37706c.d f139070a;

    /* renamed from: b */
    public SurfaceHolder f139071b;

    /* renamed from: c */
    public HandlerThread f139072c;

    /* renamed from: d */
    public HandlerC37706c f139073d;

    /* renamed from: e */
    public boolean f139074e;

    /* renamed from: f */
    public boolean f139075f;

    /* renamed from: g */
    public InterfaceC37709f.a f139076g;

    /* renamed from: h */
    public float f139077h;

    /* renamed from: i */
    public float f139078i;

    /* renamed from: j */
    public C37722a f139079j;

    /* renamed from: k */
    public boolean f139080k;

    /* renamed from: l */
    public boolean f139081l;

    /* renamed from: m */
    public int f139082m;

    /* renamed from: n */
    public LinkedList<Long> f139083n;

    public DanmakuSurfaceView(Context context) {
        super(context);
        this.f139075f = true;
        this.f139081l = true;
        this.f139082m = 0;
        m155136u();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: h */
    public long mo155013h() {
        this.f139081l = false;
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c == null) {
            return 0L;
        }
        return handlerC37706c.hideDanmakus(true);
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void hide() {
        this.f139081l = false;
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c == null) {
            return;
        }
        handlerC37706c.hideDanmakus(false);
    }

    @Override // android.view.View, master.flame.danmaku.controller.InterfaceC37709f, master.flame.danmaku.controller.InterfaceC37710g
    public boolean isHardwareAccelerated() {
        return false;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: j */
    public void mo155014j(Long l11) {
        this.f139081l = true;
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c == null) {
            return;
        }
        handlerC37706c.showDanmakus(l11);
    }

    /* renamed from: s */
    public synchronized Looper m155135s(int i11) {
        try {
            HandlerThread handlerThread = this.f139072c;
            if (handlerThread != null) {
                handlerThread.quit();
                this.f139072c = null;
            }
            if (i11 == 1) {
                return Looper.getMainLooper();
            }
            int i12 = i11 != 2 ? i11 != 3 ? 0 : 19 : -8;
            HandlerThread handlerThread2 = new HandlerThread("DFM Handler Thread #" + i12, i12);
            this.f139072c = handlerThread2;
            handlerThread2.start();
            return this.f139072c.getLooper();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void show() {
        mo155014j(null);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f139074e = true;
        Canvas canvasLockCanvas = surfaceHolder.lockCanvas();
        if (canvasLockCanvas != null) {
            C37707d.m154980a(canvasLockCanvas);
            surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f139074e = false;
    }

    /* renamed from: u */
    public final void m155136u() {
        setZOrderMediaOverlay(true);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        SurfaceHolder holder = getHolder();
        this.f139071b = holder;
        holder.addCallback(this);
        this.f139071b.setFormat(-2);
        C37707d.m154985f(true, true);
        this.f139079j = C37722a.m155188j(this);
    }

    /* renamed from: y */
    public final synchronized void m155139y() {
        try {
            HandlerC37706c handlerC37706c = this.f139073d;
            if (handlerC37706c != null) {
                handlerC37706c.quit();
                this.f139073d = null;
            }
            HandlerThread handlerThread = this.f139072c;
            this.f139072c = null;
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

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: a */
    public void mo155006a(AbstractC37394d abstractC37394d) {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            handlerC37706c.addDanmaku(abstractC37394d);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: b */
    public void mo155007b(long j11) {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c == null) {
            m155137v();
        } else {
            handlerC37706c.removeCallbacksAndMessages(null);
        }
        this.f139073d.obtainMessage(1, Long.valueOf(j11)).sendToTarget();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: c */
    public void mo155008c(AbstractC37394d abstractC37394d, boolean z11) {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            handlerC37706c.invalidateDanmaku(abstractC37394d, z11);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: d */
    public void mo155009d(boolean z11) {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            handlerC37706c.removeAllDanmakus(z11);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f, master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: e */
    public boolean mo155010e() {
        return this.f139075f;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: f */
    public void mo155011f() {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            handlerC37706c.removeAllLiveDanmakus();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: g */
    public void mo155012g(boolean z11) {
        this.f139080k = z11;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public DanmakuContext getConfig() {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c == null) {
            return null;
        }
        return handlerC37706c.getConfig();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public long getCurrentTime() {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            return handlerC37706c.getCurrentTime();
        }
        return 0L;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public InterfaceC37403m getCurrentVisibleDanmakus() {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            return handlerC37706c.getCurrentVisibleDanmakus();
        }
        return null;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public InterfaceC37709f.a getOnDanmakuClickListener() {
        return this.f139076g;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public float getXOff() {
        return this.f139077h;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public float getYOff() {
        return this.f139078i;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: i */
    public long mo155023i() {
        if (!this.f139074e) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long jM162717b = C40025c.m162717b();
        Canvas canvasLockCanvas = this.f139071b.lockCanvas();
        if (canvasLockCanvas != null) {
            HandlerC37706c handlerC37706c = this.f139073d;
            if (handlerC37706c != null) {
                InterfaceC39239a.c cVarDraw = handlerC37706c.draw(canvasLockCanvas);
                if (this.f139080k) {
                    if (this.f139083n == null) {
                        this.f139083n = new LinkedList<>();
                    }
                    C40025c.m162717b();
                    C37707d.m154983d(canvasLockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(m155134o()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(cVarDraw.f142598r), Long.valueOf(cVarDraw.f142599s)));
                }
            }
            if (this.f139074e) {
                this.f139071b.unlockCanvasAndPost(canvasLockCanvas);
            }
        }
        return C40025c.m162717b() - jM162717b;
    }

    @Override // android.view.View, master.flame.danmaku.controller.InterfaceC37709f
    public boolean isShown() {
        return this.f139081l && super.isShown();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: k */
    public boolean mo155015k() {
        HandlerC37706c handlerC37706c = this.f139073d;
        return handlerC37706c != null && handlerC37706c.isPrepared();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: m */
    public void mo155017m() {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            handlerC37706c.clearDanmakusOnScreen();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: n */
    public boolean mo155024n() {
        return this.f139074e;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM155189k = this.f139079j.m155189k(motionEvent);
        return !zM155189k ? super.onTouchEvent(motionEvent) : zM155189k;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void pause() {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            handlerC37706c.pause();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: q */
    public void mo155019q(Long l11) {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            handlerC37706c.seekTo(l11);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: r */
    public void mo155020r(InterfaceC37709f.a aVar, float f11, float f12) {
        this.f139076g = aVar;
        this.f139077h = f11;
        this.f139078i = f12;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void resume() {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null && handlerC37706c.isPrepared()) {
            this.f139073d.resume();
        } else if (this.f139073d == null) {
            m155138x();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void setCallback(HandlerC37706c.d dVar) {
        this.f139070a = dVar;
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            handlerC37706c.setCallback(dVar);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void setDrawingThreadType(int i11) {
        this.f139082m = i11;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void setOnDanmakuClickListener(InterfaceC37709f.a aVar) {
        this.f139076g = aVar;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void start() {
        mo155007b(0L);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            handlerC37706c.notifyDispSizeChanged(i12, i13);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: t */
    public boolean mo155021t() {
        HandlerC37706c handlerC37706c = this.f139073d;
        if (handlerC37706c != null) {
            return handlerC37706c.isStop();
        }
        return false;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void toggle() {
        if (this.f139074e) {
            HandlerC37706c handlerC37706c = this.f139073d;
            if (handlerC37706c == null) {
                start();
            } else if (handlerC37706c.isStop()) {
                resume();
            } else {
                pause();
            }
        }
    }

    /* renamed from: v */
    public final void m155137v() {
        if (this.f139073d == null) {
            this.f139073d = new HandlerC37706c(m155135s(this.f139082m), this, this.f139081l);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: w */
    public void mo155022w(boolean z11) {
        this.f139075f = z11;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    public void clear() {
        Canvas canvasLockCanvas;
        if (mo155024n() && (canvasLockCanvas = this.f139071b.lockCanvas()) != null) {
            C37707d.m154980a(canvasLockCanvas);
            this.f139071b.unlockCanvasAndPost(canvasLockCanvas);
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

    /* renamed from: o */
    public final float m155134o() {
        long jM162717b = C40025c.m162717b();
        this.f139083n.addLast(Long.valueOf(jM162717b));
        Long lPeekFirst = this.f139083n.peekFirst();
        if (lPeekFirst == null) {
            return 0.0f;
        }
        float fLongValue = jM162717b - lPeekFirst.longValue();
        if (this.f139083n.size() > 50) {
            this.f139083n.removeFirst();
        }
        if (fLongValue <= 0.0f) {
            return 0.0f;
        }
        return (this.f139083n.size() * 1000) / fLongValue;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: p */
    public void mo155018p(AbstractC38110a abstractC38110a, DanmakuContext danmakuContext) {
        m155137v();
        this.f139073d.setConfig(danmakuContext);
        this.f139073d.setParser(abstractC38110a);
        this.f139073d.setCallback(this.f139070a);
        this.f139073d.prepare();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void release() {
        stop();
        LinkedList<Long> linkedList = this.f139083n;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void stop() {
        m155139y();
    }

    /* renamed from: x */
    public void m155138x() {
        stop();
        start();
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f139075f = true;
        this.f139081l = true;
        this.f139082m = 0;
        m155136u();
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f139075f = true;
        this.f139081l = true;
        this.f139082m = 0;
        m155136u();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public View getView() {
        return this;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: l */
    public void mo155016l() {
    }
}
