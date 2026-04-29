package com.rkcloud.rtcengine.device.media.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import e10.InterfaceC32693i;
import j10.InterfaceC35026a;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l00.C37291c;
import m70.C37690b;
import org.webrtc.CapturerObserver;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoCapturer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import u10.AbstractC40416f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29969u implements VideoCapturer, VideoSink {

    /* renamed from: p */
    public static final a f113829p = new a(null);

    /* renamed from: a */
    public final MediaProjection f113830a;

    /* renamed from: b */
    public final InterfaceC32693i f113831b;

    /* renamed from: c */
    public CapturerObserver f113832c;

    /* renamed from: d */
    public VirtualDisplay f113833d;

    /* renamed from: e */
    public SurfaceTextureHelper f113834e;

    /* renamed from: f */
    public int f113835f;

    /* renamed from: g */
    public int f113836g;

    /* renamed from: h */
    public int f113837h;

    /* renamed from: i */
    public boolean f113838i;

    /* renamed from: j */
    public long f113839j;

    /* renamed from: k */
    public Surface f113840k;

    /* renamed from: l */
    public boolean f113841l;

    /* renamed from: m */
    public final Handler f113842m;

    /* renamed from: n */
    public final MediaProjection.Callback f113843n;

    /* renamed from: o */
    public final VirtualDisplay.Callback f113844o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.u$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.u$b */
    public static final class b extends MediaProjection.Callback {
        public b() {
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onCapturedContentResize(int i11, int i12) {
            super.onCapturedContentResize(i11, i12);
            C29969u.this.m121446l("onCapturedContentResize " + i11 + " x " + i12);
            C29969u c29969u = C29969u.this;
            c29969u.changeCaptureFormat(i11, i12, c29969u.f113837h);
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onCapturedContentVisibilityChanged(boolean z11) {
            super.onCapturedContentVisibilityChanged(z11);
            C29969u.this.m121446l("onCapturedContentVisibilityChanged " + z11);
            C29969u.this.f113831b.mo132942a(z11);
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            super.onStop();
            C29969u.this.m121446l("onStop");
            if (C29969u.this.f113841l) {
                C29969u.this.f113831b.mo132943b();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.u$c */
    public static final class c extends VirtualDisplay.Callback {
        public c() {
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onPaused() {
            super.onPaused();
            C29969u.this.m121444g("VirtualDisplay onPaused");
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onResumed() {
            super.onResumed();
            C29969u.this.m121444g("VirtualDisplay onResumed");
        }

        @Override // android.hardware.display.VirtualDisplay.Callback
        public void onStopped() {
            super.onStopped();
            C29969u.this.m121444g("VirtualDisplay onStopped");
        }
    }

    @Override // org.webrtc.VideoCapturer
    public void dispose() {
        this.f113838i = true;
    }

    @Override // org.webrtc.VideoCapturer
    public boolean isScreencast() {
        return true;
    }

    public C29969u(MediaProjection mediaProjection, InterfaceC32693i callback) {
        C35645f0.m144276p(mediaProjection, "mediaProjection");
        C35645f0.m144276p(callback, "callback");
        this.f113830a = mediaProjection;
        this.f113831b = callback;
        HandlerThread handlerThread = new HandlerThread("ObserverVideoFrame");
        handlerThread.start();
        this.f113842m = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.rkcloud.rtcengine.device.media.video.o
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return C29969u.m121436h(this.f113810a, message);
            }
        });
        this.f113843n = new b();
        this.f113844o = new c();
    }

    /* renamed from: d */
    public static final void m121433d(Handler handler, final C29969u c29969u, final int i11, final int i12) {
        ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.q
            @Override // java.lang.Runnable
            public final void run() {
                C29969u.m121434e(this.f113820a, i11, i12);
            }
        });
    }

    /* renamed from: e */
    public static final void m121434e(C29969u c29969u, int i11, int i12) {
        if (Build.VERSION.SDK_INT < 34) {
            VirtualDisplay virtualDisplay = c29969u.f113833d;
            C35645f0.m144273m(virtualDisplay);
            virtualDisplay.release();
            c29969u.m121445j();
            return;
        }
        SurfaceTextureHelper surfaceTextureHelper = c29969u.f113834e;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.setTextureSize(i11, i12);
        }
        VirtualDisplay virtualDisplay2 = c29969u.f113833d;
        if (virtualDisplay2 != null) {
            virtualDisplay2.resize(i11, i12, 400);
        }
    }

    /* renamed from: h */
    public static final boolean m121436h(C29969u c29969u, Message it) {
        C35645f0.m144276p(it, "it");
        if (it.what != 16) {
            return false;
        }
        c29969u.m121444g("numCapturedFrames== " + c29969u.f113839j);
        c29969u.f113842m.sendEmptyMessageDelayed(16, C37690b.f138800r);
        return false;
    }

    /* renamed from: n */
    public static final void m121440n(C29969u c29969u) {
        CapturerObserver capturerObserver = c29969u.f113832c;
        if (capturerObserver != null) {
            capturerObserver.onCapturerStarted(true);
        }
    }

    /* renamed from: o */
    public static final void m121441o(C29969u c29969u) {
        SurfaceTextureHelper surfaceTextureHelper = c29969u.f113834e;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.stopListening();
        }
        CapturerObserver capturerObserver = c29969u.f113832c;
        if (capturerObserver != null) {
            capturerObserver.onCapturerStopped();
        }
        VirtualDisplay virtualDisplay = c29969u.f113833d;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        c29969u.f113833d = null;
        c29969u.f113830a.unregisterCallback(c29969u.f113843n);
        c29969u.f113830a.stop();
        Surface surface = c29969u.f113840k;
        if (surface != null) {
            surface.release();
        }
        c29969u.f113840k = null;
    }

    /* renamed from: a */
    public final int m121442a(String filePath, InterfaceC35026a callback, Handler handler) {
        C35645f0.m144276p(filePath, "filePath");
        C35645f0.m144276p(callback, "callback");
        C35645f0.m144276p(handler, "handler");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f113835f, this.f113836g, Bitmap.Config.ARGB_8888);
        C35645f0.m144275o(bitmapCreateBitmap, "createBitmap(width, height, config)");
        Surface surface = this.f113840k;
        if (surface != null) {
            return AbstractC40416f.m164287a(surface, filePath, callback, bitmapCreateBitmap, handler);
        }
        m121446l("takeScreenshot--: surface is null");
        callback.mo139049a(0, 0, -1);
        return -1;
    }

    /* renamed from: c */
    public final void m121443c() {
        if (this.f113838i) {
            throw new RuntimeException("capturer is disposed.");
        }
    }

    /* renamed from: g */
    public final void m121444g(String str) {
        C37291c.m153262d("ScreenCaptureVideo", str);
    }

    /* renamed from: j */
    public final void m121445j() {
        SurfaceTextureHelper surfaceTextureHelper = this.f113834e;
        C35645f0.m144273m(surfaceTextureHelper);
        this.f113840k = new Surface(surfaceTextureHelper.getSurfaceTexture());
        SurfaceTextureHelper surfaceTextureHelper2 = this.f113834e;
        if (surfaceTextureHelper2 != null) {
            surfaceTextureHelper2.setTextureSize(this.f113835f, this.f113836g);
        }
        this.f113833d = this.f113830a.createVirtualDisplay("ScreenCaptureVideo", this.f113835f, this.f113836g, 400, 3, this.f113840k, this.f113844o, null);
    }

    /* renamed from: l */
    public final void m121446l(String str) {
        C37291c.m153268j("ScreenCaptureVideo", str);
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        this.f113839j++;
        CapturerObserver capturerObserver = this.f113832c;
        if (capturerObserver != null) {
            capturerObserver.onFrameCaptured(videoFrame);
        }
    }

    @Override // org.webrtc.VideoCapturer
    public void startCapture(int i11, int i12, int i13) {
        Handler handler;
        m121444g("startCapture width: " + i11 + ", height: " + i12 + ", framerate: " + i13);
        this.f113841l = true;
        m121443c();
        this.f113835f = i11;
        this.f113836g = i12;
        MediaProjection mediaProjection = this.f113830a;
        MediaProjection.Callback callback = this.f113843n;
        SurfaceTextureHelper surfaceTextureHelper = this.f113834e;
        C35645f0.m144273m(surfaceTextureHelper);
        mediaProjection.registerCallback(callback, surfaceTextureHelper.getHandler());
        m121445j();
        SurfaceTextureHelper surfaceTextureHelper2 = this.f113834e;
        if (surfaceTextureHelper2 != null && (handler = surfaceTextureHelper2.getHandler()) != null) {
            handler.post(new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.t
                @Override // java.lang.Runnable
                public final void run() {
                    C29969u.m121440n(this.f113828a);
                }
            });
        }
        SurfaceTextureHelper surfaceTextureHelper3 = this.f113834e;
        if (surfaceTextureHelper3 != null) {
            surfaceTextureHelper3.startListening(this);
        }
        this.f113842m.sendEmptyMessage(16);
    }

    @Override // org.webrtc.VideoCapturer
    public void changeCaptureFormat(final int i11, final int i12, int i13) {
        SurfaceTextureHelper surfaceTextureHelper;
        final Handler handler;
        m121443c();
        m121444g("changeCaptureFormat width: " + i11 + ", height: " + i12 + ", framerate: " + i13);
        if (this.f113835f == i11 && this.f113836g == i12) {
            m121446l("changeCaptureFormat size not change");
            return;
        }
        this.f113835f = i11;
        this.f113836g = i12;
        this.f113837h = i13;
        if (this.f113833d != null && (surfaceTextureHelper = this.f113834e) != null && (handler = surfaceTextureHelper.getHandler()) != null) {
            handler.post(new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.r
                @Override // java.lang.Runnable
                public final void run() {
                    C29969u.m121433d(handler, this, i11, i12);
                }
            });
        }
    }

    @Override // org.webrtc.VideoCapturer
    public void initialize(SurfaceTextureHelper surfaceTextureHelper, Context applicationContext, CapturerObserver capturerObserver) {
        C35645f0.m144276p(surfaceTextureHelper, "surfaceTextureHelper");
        C35645f0.m144276p(applicationContext, "applicationContext");
        C35645f0.m144276p(capturerObserver, "capturerObserver");
        m121443c();
        this.f113832c = capturerObserver;
        this.f113834e = surfaceTextureHelper;
    }

    @Override // org.webrtc.VideoCapturer
    public void stopCapture() {
        m121444g("stopCapture");
        this.f113841l = false;
        m121443c();
        SurfaceTextureHelper surfaceTextureHelper = this.f113834e;
        C35645f0.m144273m(surfaceTextureHelper);
        ThreadUtils.invokeAtFrontUninterruptibly(surfaceTextureHelper.getHandler(), new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.s
            @Override // java.lang.Runnable
            public final void run() {
                C29969u.m121441o(this.f113827a);
            }
        });
        this.f113842m.removeMessages(16);
        this.f113842m.getLooper().quitSafely();
    }
}
