package master.flame.danmaku.p765ui.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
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
@SuppressLint({"NewApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DanmakuTextureView extends TextureView implements InterfaceC37709f, InterfaceC37710g, TextureView.SurfaceTextureListener {

    /* renamed from: n */
    public static final String f139084n = "DanmakuTextureView";

    /* renamed from: o */
    public static final int f139085o = 50;

    /* renamed from: p */
    public static final int f139086p = 1000;

    /* renamed from: a */
    public HandlerC37706c.d f139087a;

    /* renamed from: b */
    public HandlerThread f139088b;

    /* renamed from: c */
    public HandlerC37706c f139089c;

    /* renamed from: d */
    public boolean f139090d;

    /* renamed from: e */
    public boolean f139091e;

    /* renamed from: f */
    public InterfaceC37709f.a f139092f;

    /* renamed from: g */
    public float f139093g;

    /* renamed from: h */
    public float f139094h;

    /* renamed from: i */
    public C37722a f139095i;

    /* renamed from: j */
    public boolean f139096j;

    /* renamed from: k */
    public boolean f139097k;

    /* renamed from: l */
    public int f139098l;

    /* renamed from: m */
    public LinkedList<Long> f139099m;

    public DanmakuTextureView(Context context) {
        super(context);
        this.f139091e = true;
        this.f139097k = true;
        this.f139098l = 0;
        m155141u();
    }

    @TargetApi(11)
    /* renamed from: u */
    private void m155141u() {
        setLayerType(2, null);
        setOpaque(false);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        setSurfaceTextureListener(this);
        C37707d.m154985f(true, true);
        this.f139095i = C37722a.m155188j(this);
    }

    /* renamed from: y */
    private synchronized void m155143y() {
        try {
            HandlerC37706c handlerC37706c = this.f139089c;
            if (handlerC37706c != null) {
                handlerC37706c.quit();
                this.f139089c = null;
            }
            HandlerThread handlerThread = this.f139088b;
            this.f139088b = null;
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

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    public synchronized void clear() {
        if (mo155024n()) {
            Canvas canvasLockCanvas = lockCanvas();
            if (canvasLockCanvas != null) {
                C37707d.m154980a(canvasLockCanvas);
                unlockCanvasAndPost(canvasLockCanvas);
            }
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: h */
    public long mo155013h() {
        this.f139097k = false;
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c == null) {
            return 0L;
        }
        return handlerC37706c.hideDanmakus(true);
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void hide() {
        this.f139097k = false;
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c == null) {
            return;
        }
        handlerC37706c.hideDanmakus(false);
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: i */
    public synchronized long mo155023i() {
        try {
            if (!this.f139090d) {
                return 0L;
            }
            long jM162717b = C40025c.m162717b();
            if (!isShown()) {
                return -1L;
            }
            Canvas canvasLockCanvas = lockCanvas();
            if (canvasLockCanvas != null) {
                HandlerC37706c handlerC37706c = this.f139089c;
                if (handlerC37706c != null) {
                    InterfaceC39239a.c cVarDraw = handlerC37706c.draw(canvasLockCanvas);
                    if (this.f139096j) {
                        if (this.f139099m == null) {
                            this.f139099m = new LinkedList<>();
                        }
                        C40025c.m162717b();
                        C37707d.m154983d(canvasLockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(m155140o()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(cVarDraw.f142598r), Long.valueOf(cVarDraw.f142599s)));
                    }
                }
                if (this.f139090d) {
                    unlockCanvasAndPost(canvasLockCanvas);
                }
            }
            return C40025c.m162717b() - jM162717b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View, master.flame.danmaku.controller.InterfaceC37709f, master.flame.danmaku.controller.InterfaceC37710g
    public boolean isHardwareAccelerated() {
        return false;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: j */
    public void mo155014j(Long l11) {
        this.f139097k = true;
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c == null) {
            return;
        }
        handlerC37706c.showDanmakus(l11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        this.f139090d = true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public synchronized boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f139090d = false;
        return true;
    }

    /* renamed from: s */
    public synchronized Looper m155144s(int i11) {
        try {
            HandlerThread handlerThread = this.f139088b;
            if (handlerThread != null) {
                handlerThread.quit();
                this.f139088b = null;
            }
            if (i11 == 1) {
                return Looper.getMainLooper();
            }
            int i12 = i11 != 2 ? i11 != 3 ? 0 : 19 : -8;
            HandlerThread handlerThread2 = new HandlerThread("DFM Handler Thread #" + i12, i12);
            this.f139088b = handlerThread2;
            handlerThread2.start();
            return this.f139088b.getLooper();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void show() {
        mo155014j(null);
    }

    /* renamed from: v */
    private void m155142v() {
        if (this.f139089c == null) {
            this.f139089c = new HandlerC37706c(m155144s(this.f139098l), this, this.f139097k);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: a */
    public void mo155006a(AbstractC37394d abstractC37394d) {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            handlerC37706c.addDanmaku(abstractC37394d);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: b */
    public void mo155007b(long j11) {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c == null) {
            m155142v();
        } else {
            handlerC37706c.removeCallbacksAndMessages(null);
        }
        this.f139089c.obtainMessage(1, Long.valueOf(j11)).sendToTarget();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: c */
    public void mo155008c(AbstractC37394d abstractC37394d, boolean z11) {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            handlerC37706c.invalidateDanmaku(abstractC37394d, z11);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: d */
    public void mo155009d(boolean z11) {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            handlerC37706c.removeAllDanmakus(z11);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f, master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: e */
    public boolean mo155010e() {
        return this.f139091e;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: f */
    public void mo155011f() {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            handlerC37706c.removeAllLiveDanmakus();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: g */
    public void mo155012g(boolean z11) {
        this.f139096j = z11;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public DanmakuContext getConfig() {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c == null) {
            return null;
        }
        return handlerC37706c.getConfig();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public long getCurrentTime() {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            return handlerC37706c.getCurrentTime();
        }
        return 0L;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public InterfaceC37403m getCurrentVisibleDanmakus() {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            return handlerC37706c.getCurrentVisibleDanmakus();
        }
        return null;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public InterfaceC37709f.a getOnDanmakuClickListener() {
        return this.f139092f;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public float getXOff() {
        return this.f139093g;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public float getYOff() {
        return this.f139094h;
    }

    @Override // android.view.View, master.flame.danmaku.controller.InterfaceC37709f
    public boolean isShown() {
        return this.f139097k && super.isShown();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: k */
    public boolean mo155015k() {
        HandlerC37706c handlerC37706c = this.f139089c;
        return handlerC37706c != null && handlerC37706c.isPrepared();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: m */
    public void mo155017m() {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            handlerC37706c.clearDanmakusOnScreen();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: n */
    public boolean mo155024n() {
        return this.f139090d;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            handlerC37706c.notifyDispSizeChanged(i11, i12);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM155189k = this.f139095i.m155189k(motionEvent);
        return !zM155189k ? super.onTouchEvent(motionEvent) : zM155189k;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void pause() {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            handlerC37706c.pause();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: q */
    public void mo155019q(Long l11) {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            handlerC37706c.seekTo(l11);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: r */
    public void mo155020r(InterfaceC37709f.a aVar, float f11, float f12) {
        this.f139092f = aVar;
        this.f139093g = f11;
        this.f139094h = f12;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void resume() {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null && handlerC37706c.isPrepared()) {
            this.f139089c.resume();
        } else if (this.f139089c == null) {
            m155145x();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void setCallback(HandlerC37706c.d dVar) {
        this.f139087a = dVar;
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            handlerC37706c.setCallback(dVar);
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void setDrawingThreadType(int i11) {
        this.f139098l = i11;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void setOnDanmakuClickListener(InterfaceC37709f.a aVar) {
        this.f139092f = aVar;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void start() {
        mo155007b(0L);
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: t */
    public boolean mo155021t() {
        HandlerC37706c handlerC37706c = this.f139089c;
        if (handlerC37706c != null) {
            return handlerC37706c.isStop();
        }
        return false;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void toggle() {
        if (this.f139090d) {
            HandlerC37706c handlerC37706c = this.f139089c;
            if (handlerC37706c == null) {
                start();
            } else if (handlerC37706c.isStop()) {
                resume();
            } else {
                pause();
            }
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: w */
    public void mo155022w(boolean z11) {
        this.f139091e = z11;
    }

    /* renamed from: o */
    private float m155140o() {
        long jM162717b = C40025c.m162717b();
        this.f139099m.addLast(Long.valueOf(jM162717b));
        Long lPeekFirst = this.f139099m.peekFirst();
        if (lPeekFirst == null) {
            return 0.0f;
        }
        float fLongValue = jM162717b - lPeekFirst.longValue();
        if (this.f139099m.size() > 50) {
            this.f139099m.removeFirst();
        }
        if (fLongValue <= 0.0f) {
            return 0.0f;
        }
        return (this.f139099m.size() * 1000) / fLongValue;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    public int getViewHeight() {
        return super.getHeight();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37710g
    public int getViewWidth() {
        return super.getWidth();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: p */
    public void mo155018p(AbstractC38110a abstractC38110a, DanmakuContext danmakuContext) {
        m155142v();
        this.f139089c.setConfig(danmakuContext);
        this.f139089c.setParser(abstractC38110a);
        this.f139089c.setCallback(this.f139087a);
        this.f139089c.prepare();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void release() {
        stop();
        LinkedList<Long> linkedList = this.f139099m;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public void stop() {
        m155143y();
    }

    /* renamed from: x */
    public void m155145x() {
        stop();
        start();
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f139091e = true;
        this.f139097k = true;
        this.f139098l = 0;
        m155141u();
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f139091e = true;
        this.f139097k = true;
        this.f139098l = 0;
        m155141u();
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    public View getView() {
        return this;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: l */
    public void mo155016l() {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
