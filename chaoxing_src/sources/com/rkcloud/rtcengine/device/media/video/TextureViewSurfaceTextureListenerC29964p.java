package com.rkcloud.rtcengine.device.media.video;

import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.TextureView;
import l00.C37291c;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.GlRectDrawer;
import org.webrtc.RendererCommon;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TextureViewSurfaceTextureListenerC29964p extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC29946c0 {

    /* renamed from: a */
    public String f113811a;

    /* renamed from: b */
    public final RendererCommon.VideoLayoutMeasure f113812b;

    /* renamed from: c */
    public TextureViewSurfaceTextureListenerC29974z f113813c;

    /* renamed from: d */
    public RendererCommon.RendererEvents f113814d;

    /* renamed from: e */
    public int f113815e;

    /* renamed from: f */
    public int f113816f;

    /* renamed from: g */
    public boolean f113817g;

    /* renamed from: h */
    public int f113818h;

    /* renamed from: i */
    public int f113819i;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m121428c(int i11, int i12) {
        this.f113815e = i11;
        this.f113816f = i12;
        m121427b();
        requestLayout();
    }

    /* renamed from: e */
    private void m121430e(String str) {
        C37291c.m153262d("TextureViewRenderer", this.f113811a + ": " + str);
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29946c0
    public void addFrameListener(EglRenderer.FrameListener frameListener, float f11) {
        this.f113813c.addFrameListener(frameListener, f11);
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29946c0
    public void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents) {
        this.f113813c = new TextureViewSurfaceTextureListenerC29974z(this.f113811a);
        m121431f(context, rendererEvents, EglBase.CONFIG_PLAIN, new GlRectDrawer());
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onFirstFrameRendered() {
        RendererCommon.RendererEvents rendererEvents = this.f113814d;
        if (rendererEvents != null) {
            rendererEvents.onFirstFrameRendered();
        }
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        this.f113813c.onFrame(videoFrame);
    }

    @Override // org.webrtc.RendererCommon.RendererEvents
    public void onFrameResolutionChanged(final int i11, int i12, int i13) {
        RendererCommon.RendererEvents rendererEvents = this.f113814d;
        if (rendererEvents != null) {
            rendererEvents.onFrameResolutionChanged(i11, i12, i13);
        }
        final int i14 = (i13 == 0 || i13 == 180) ? i11 : i12;
        if (i13 == 0 || i13 == 180) {
            i11 = i12;
        }
        m121429d(new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f113715a.m121428c(i14, i11);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f113813c.onSurfaceTextureDestroyed(surfaceTexture);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        this.f113813c.onSurfaceTextureSizeChanged(surfaceTexture, i11, i12);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f113813c.onSurfaceTextureUpdated(surfaceTexture);
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29946c0
    public void release() {
        m121430e("release : ");
        this.f113813c.release();
    }

    public void setFpsReduction(float f11) {
        this.f113813c.setFpsReduction(f11);
    }

    public void setMirror(boolean z11) {
        this.f113813c.setMirror(z11);
    }

    public TextureViewSurfaceTextureListenerC29964p(Context context, String str) {
        super(context);
        this.f113812b = new RendererCommon.VideoLayoutMeasure();
        this.f113811a = str;
        m121430e("create ");
    }

    /* renamed from: b */
    private void m121427b() {
        ThreadUtils.checkIsOnMainThread();
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (this.f113817g && this.f113815e != 0 && this.f113816f != 0 && getWidth() != 0 && getHeight() != 0) {
            float width = getWidth() / getHeight();
            int i11 = this.f113815e;
            float f11 = i11;
            int i12 = this.f113816f;
            float f12 = i12;
            if (f11 / f12 > width) {
                i11 = (int) (f12 * width);
            } else {
                i12 = (int) (f11 / width);
            }
            int iMin = Math.min(getWidth(), i11);
            int iMin2 = Math.min(getHeight(), i12);
            m121430e("updateSurfaceSize. Layout size: " + getWidth() + "x" + getHeight() + ", frame size: " + this.f113815e + "x" + this.f113816f + ", requested surface size: " + iMin + "x" + iMin2 + ", old surface size: " + this.f113818h + "x" + this.f113819i);
            if (iMin != this.f113818h || iMin2 != this.f113819i) {
                this.f113818h = iMin;
                this.f113819i = iMin2;
            }
        }
        this.f113818h = getWidth();
        this.f113819i = getHeight();
        if (surfaceTexture != null) {
            m121430e("updateSurfaceSize: w x h = " + this.f113818h + " x " + this.f113819i);
            surfaceTexture.setDefaultBufferSize(this.f113818h, this.f113819i);
        }
    }

    /* renamed from: d */
    private void m121429d(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    /* renamed from: f */
    public void m121431f(EglBase.Context context, RendererCommon.RendererEvents rendererEvents, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        ThreadUtils.checkIsOnMainThread();
        this.f113814d = rendererEvents;
        this.f113815e = 0;
        this.f113816f = 0;
        this.f113813c.init(context, this, iArr, glDrawer);
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        ThreadUtils.checkIsOnMainThread();
        this.f113813c.setLayoutAspectRatio((i13 - i11) / (i14 - i12));
        m121427b();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        ThreadUtils.checkIsOnMainThread();
        Point pointMeasure = this.f113812b.measure(i11, i12, this.f113815e, this.f113816f);
        setMeasuredDimension(pointMeasure.x, pointMeasure.y);
        m121430e("onMeasure(). New size: " + pointMeasure.x + "x" + pointMeasure.y);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        ThreadUtils.checkIsOnMainThread();
        this.f113813c.onSurfaceTextureAvailable(surfaceTexture, i11, i12);
        this.f113819i = 0;
        this.f113818h = 0;
        m121427b();
    }

    public void setEnableHardwareScaler(boolean z11) {
        ThreadUtils.checkIsOnMainThread();
        this.f113817g = z11;
        m121427b();
    }

    @Override // com.rkcloud.rtcengine.device.media.video.InterfaceC29946c0
    public void setScalingType(RendererCommon.ScalingType scalingType) {
        ThreadUtils.checkIsOnMainThread();
        this.f113812b.setScalingType(scalingType);
        requestLayout();
    }

    public void setViewAlpha(float f11) {
        setAlpha(f11);
    }
}
