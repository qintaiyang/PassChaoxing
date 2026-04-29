package com.rkcloud.rtcengine.device.media.video;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import l00.C37291c;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.GlRectDrawer;
import org.webrtc.RendererCommon;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SurfaceHolderCallbackC29962n extends SurfaceView implements SurfaceHolder.Callback, InterfaceC29946c0 {

    /* renamed from: a */
    public String f113801a;

    /* renamed from: b */
    public final RendererCommon.VideoLayoutMeasure f113802b;

    /* renamed from: c */
    public SurfaceHolderCallbackC29972x f113803c;

    /* renamed from: d */
    public RendererCommon.RendererEvents f113804d;

    /* renamed from: e */
    public int f113805e;

    /* renamed from: f */
    public int f113806f;

    /* renamed from: g */
    public boolean f113807g;

    /* renamed from: h */
    public int f113808h;

    /* renamed from: i */
    public int f113809i;

    /* renamed from: d */
    private void m121421d(String str) {
        C37291c.m153262d("SurfaceViewRenderer", this.f113801a + ": " + str);
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29946c0
    public void addFrameListener(EglRenderer.FrameListener frameListener, float f11) {
        this.f113803c.addFrameListener(frameListener, f11);
    }

    /* renamed from: b */
    public final /* synthetic */ void m121423b(int i11, int i12) {
        this.f113805e = i11;
        this.f113806f = i12;
        m121422a();
        requestLayout();
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29946c0
    public void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents) {
        this.f113803c = new SurfaceHolderCallbackC29972x(this.f113801a);
        m121425e(context, rendererEvents, EglBase.CONFIG_PLAIN, new GlRectDrawer());
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onFirstFrameRendered() {
        RendererCommon.RendererEvents rendererEvents = this.f113804d;
        if (rendererEvents != null) {
            rendererEvents.onFirstFrameRendered();
        }
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        this.f113803c.onFrame(videoFrame);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onFrameResolutionChanged(final int i11, int i12, int i13) {
        RendererCommon.RendererEvents rendererEvents = this.f113804d;
        if (rendererEvents != null) {
            rendererEvents.onFrameResolutionChanged(i11, i12, i13);
        }
        final int i14 = (i13 == 0 || i13 == 180) ? i11 : i12;
        if (i13 == 0 || i13 == 180) {
            i11 = i12;
        }
        m121424c(new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f113856a.m121423b(i14, i11);
            }
        });
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29946c0
    public void release() {
        m121421d("release : " + this.f113801a);
        this.f113803c.release();
    }

    public void setFpsReduction(float f11) {
        this.f113803c.setFpsReduction(f11);
    }

    public void setMirror(boolean z11) {
        this.f113803c.setMirror(z11);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        this.f113803c.surfaceChanged(surfaceHolder, i11, i12, i13);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f113803c.surfaceDestroyed(surfaceHolder);
    }

    public SurfaceHolderCallbackC29962n(Context context, String str) {
        super(context);
        this.f113802b = new RendererCommon.VideoLayoutMeasure();
        this.f113801a = str;
        m121421d("create " + str);
    }

    /* renamed from: a */
    public final void m121422a() {
        ThreadUtils.checkIsOnMainThread();
        if (this.f113807g && this.f113805e != 0 && this.f113806f != 0 && getWidth() != 0 && getHeight() != 0) {
            float width = getWidth() / getHeight();
            int i11 = this.f113805e;
            float f11 = i11;
            int i12 = this.f113806f;
            float f12 = i12;
            if (f11 / f12 > width) {
                i11 = (int) (f12 * width);
            } else {
                i12 = (int) (f11 / width);
            }
            int iMin = Math.min(getWidth(), i11);
            int iMin2 = Math.min(getHeight(), i12);
            m121421d("updateSurfaceSize. Layout size: " + getWidth() + "x" + getHeight() + ", frame size: " + this.f113805e + "x" + this.f113806f + ", requested surface size: " + iMin + "x" + iMin2 + ", old surface size: " + this.f113808h + "x" + this.f113809i);
            if (iMin == this.f113808h && iMin2 == this.f113809i) {
                return;
            }
            this.f113808h = iMin;
            this.f113809i = iMin2;
            getHolder().setFixedSize(iMin, iMin2);
            return;
        }
        this.f113809i = 0;
        this.f113808h = 0;
        getHolder().setSizeFromLayout();
    }

    /* renamed from: c */
    public final void m121424c(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    /* renamed from: e */
    public void m121425e(EglBase.Context context, RendererCommon.RendererEvents rendererEvents, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        ThreadUtils.checkIsOnMainThread();
        this.f113804d = rendererEvents;
        this.f113805e = 0;
        this.f113806f = 0;
        this.f113803c.init(context, this, iArr, glDrawer);
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        ThreadUtils.checkIsOnMainThread();
        this.f113803c.setLayoutAspectRatio((i13 - i11) / (i14 - i12));
        m121422a();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i11, int i12) {
        ThreadUtils.checkIsOnMainThread();
        Point pointMeasure = this.f113802b.measure(i11, i12, this.f113805e, this.f113806f);
        setMeasuredDimension(pointMeasure.x, pointMeasure.y);
        m121421d("onMeasure(). New size: " + pointMeasure.x + "x" + pointMeasure.y);
    }

    public void setEnableHardwareScaler(boolean z11) {
        ThreadUtils.checkIsOnMainThread();
        this.f113807g = z11;
        m121422a();
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29946c0
    public void setScalingType(RendererCommon.ScalingType scalingType) {
        ThreadUtils.checkIsOnMainThread();
        this.f113802b.setScalingType(scalingType);
        requestLayout();
    }

    public void setViewAlpha(float f11) {
        setAlpha(f11);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        this.f113809i = 0;
        this.f113808h = 0;
        m121422a();
        this.f113803c.surfaceCreated(surfaceHolder);
    }
}
