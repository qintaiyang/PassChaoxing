package com.rkcloud.rtcengine.device.media.video;

import android.view.SurfaceHolder;
import java.util.concurrent.CountDownLatch;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.Logging;
import org.webrtc.RendererCommon;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SurfaceHolderCallbackC29972x extends EglRenderer implements SurfaceHolder.Callback {

    /* renamed from: a */
    public RendererCommon.RendererEvents f113849a;

    /* renamed from: b */
    public final Object f113850b;

    /* renamed from: c */
    public boolean f113851c;

    /* renamed from: d */
    public boolean f113852d;

    /* renamed from: e */
    public int f113853e;

    /* renamed from: f */
    public int f113854f;

    /* renamed from: g */
    public int f113855g;

    public void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        ThreadUtils.checkIsOnMainThread();
        this.f113849a = rendererEvents;
        synchronized (this.f113850b) {
            this.f113852d = false;
            this.f113853e = 0;
            this.f113854f = 0;
            this.f113855g = 0;
        }
        super.init(context, iArr, glDrawer);
    }

    @Override // org.webrtc.EglRenderer
    public void disableFpsReduction() {
        synchronized (this.f113850b) {
            this.f113851c = false;
        }
        super.disableFpsReduction();
    }

    public final void logD(String str) {
        Logging.m158480d("SurfaceEglRenderer", this.name + ": " + str);
    }

    @Override // org.webrtc.EglRenderer
    public void pauseVideo() {
        synchronized (this.f113850b) {
            this.f113851c = true;
        }
        super.pauseVideo();
    }

    @Override // org.webrtc.EglRenderer
    public void setFpsReduction(float f11) {
        synchronized (this.f113850b) {
            this.f113851c = f11 == 0.0f;
        }
        super.setFpsReduction(f11);
    }

    public final void updateFrameDimensionsAndReportEvents(VideoFrame videoFrame) {
        synchronized (this.f113850b) {
            try {
                if (this.f113851c) {
                    return;
                }
                if (!this.f113852d) {
                    this.f113852d = true;
                    logD("Reporting first rendered frame.");
                    RendererCommon.RendererEvents rendererEvents = this.f113849a;
                    if (rendererEvents != null) {
                        rendererEvents.onFirstFrameRendered();
                    }
                }
                if (this.f113853e != videoFrame.getRotatedWidth() || this.f113854f != videoFrame.getRotatedHeight() || this.f113855g != videoFrame.getRotation()) {
                    logD("Reporting frame resolution changed to " + videoFrame.getBuffer().getWidth() + "x" + videoFrame.getBuffer().getHeight() + " with rotation " + videoFrame.getRotation());
                    RendererCommon.RendererEvents rendererEvents2 = this.f113849a;
                    if (rendererEvents2 != null) {
                        rendererEvents2.onFrameResolutionChanged(videoFrame.getBuffer().getWidth(), videoFrame.getBuffer().getHeight(), videoFrame.getRotation());
                    }
                    this.f113853e = videoFrame.getRotatedWidth();
                    this.f113854f = videoFrame.getRotatedHeight();
                    this.f113855g = videoFrame.getRotation();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public SurfaceHolderCallbackC29972x(String str) {
        super(str);
        this.f113850b = new Object();
    }

    @Override // org.webrtc.EglRenderer, org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        updateFrameDimensionsAndReportEvents(videoFrame);
        super.onFrame(videoFrame);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        ThreadUtils.checkIsOnMainThread();
        logD("surfaceChanged: format: " + i11 + " size: " + i12 + "x" + i13);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        createEglSurface(surfaceHolder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        releaseEglSurface(new RunnableC29971w(countDownLatch));
        ThreadUtils.awaitUninterruptibly(countDownLatch);
    }

    @Override // org.webrtc.EglRenderer
    public void init(EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        init(context, (RendererCommon.RendererEvents) null, iArr, glDrawer);
    }
}
