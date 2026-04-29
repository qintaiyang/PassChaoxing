package com.rkcloud.rtcengine.device.media.video;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.util.concurrent.CountDownLatch;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.Logging;
import org.webrtc.RendererCommon;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TextureViewSurfaceTextureListenerC29974z extends EglRenderer implements TextureView.SurfaceTextureListener {

    /* renamed from: a */
    public RendererCommon.RendererEvents f113859a;

    /* renamed from: b */
    public final Object f113860b;

    /* renamed from: c */
    public boolean f113861c;

    /* renamed from: d */
    public boolean f113862d;

    /* renamed from: e */
    public int f113863e;

    /* renamed from: f */
    public int f113864f;

    /* renamed from: g */
    public int f113865g;

    public void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        ThreadUtils.checkIsOnMainThread();
        this.f113859a = rendererEvents;
        synchronized (this.f113860b) {
            this.f113862d = false;
            this.f113863e = 0;
            this.f113864f = 0;
            this.f113865g = 0;
        }
        super.init(context, iArr, glDrawer);
    }

    private void logD(String str) {
        Logging.m158480d("TextureEglRenderer", this.name + ": " + str);
    }

    private void updateFrameDimensionsAndReportEvents(VideoFrame videoFrame) {
        synchronized (this.f113860b) {
            try {
                if (this.f113861c) {
                    return;
                }
                if (!this.f113862d) {
                    this.f113862d = true;
                    logD("Reporting first rendered frame.");
                    RendererCommon.RendererEvents rendererEvents = this.f113859a;
                    if (rendererEvents != null) {
                        rendererEvents.onFirstFrameRendered();
                    }
                }
                if (this.f113863e != videoFrame.getRotatedWidth() || this.f113864f != videoFrame.getRotatedHeight() || this.f113865g != videoFrame.getRotation()) {
                    logD("Reporting frame resolution changed to " + videoFrame.getBuffer().getWidth() + "x" + videoFrame.getBuffer().getHeight() + " with rotation " + videoFrame.getRotation());
                    RendererCommon.RendererEvents rendererEvents2 = this.f113859a;
                    if (rendererEvents2 != null) {
                        rendererEvents2.onFrameResolutionChanged(videoFrame.getBuffer().getWidth(), videoFrame.getBuffer().getHeight(), videoFrame.getRotation());
                    }
                    this.f113863e = videoFrame.getRotatedWidth();
                    this.f113864f = videoFrame.getRotatedHeight();
                    this.f113865g = videoFrame.getRotation();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.webrtc.EglRenderer
    public void disableFpsReduction() {
        synchronized (this.f113860b) {
            this.f113861c = false;
        }
        super.disableFpsReduction();
    }

    @Override // org.webrtc.EglRenderer
    public void pauseVideo() {
        synchronized (this.f113860b) {
            this.f113861c = true;
        }
        super.pauseVideo();
    }

    @Override // org.webrtc.EglRenderer
    public void setFpsReduction(float f11) {
        synchronized (this.f113860b) {
            this.f113861c = f11 == 0.0f;
        }
        super.setFpsReduction(f11);
    }

    public TextureViewSurfaceTextureListenerC29974z(String str) {
        super(str);
        this.f113860b = new Object();
    }

    @Override // org.webrtc.EglRenderer, org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        updateFrameDimensionsAndReportEvents(videoFrame);
        super.onFrame(videoFrame);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        ThreadUtils.checkIsOnMainThread();
        createEglSurface(surfaceTexture);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ThreadUtils.checkIsOnMainThread();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        releaseEglSurface(new RunnableC29971w(countDownLatch));
        ThreadUtils.awaitUninterruptibly(countDownLatch);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        ThreadUtils.checkIsOnMainThread();
        logD("onSurfaceTextureSizeChanged: size: " + i11 + "x" + i12);
    }

    @Override // org.webrtc.EglRenderer
    public void init(EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        init(context, (RendererCommon.RendererEvents) null, iArr, glDrawer);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
