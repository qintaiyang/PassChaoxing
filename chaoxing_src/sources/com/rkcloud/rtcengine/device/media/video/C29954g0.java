package com.rkcloud.rtcengine.device.media.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.rkcloud.data.VideoDisplayConfig;
import com.rkcloud.rtcengine.device.media.video.C29954g0;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l00.C37291c;
import l00.InterfaceC37290b;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.RendererCommon;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29954g0 {

    /* renamed from: n */
    public static final a f113737n = new a(null);

    /* renamed from: a */
    public final String f113738a;

    /* renamed from: b */
    public final InterfaceC29944b0 f113739b;

    /* renamed from: c */
    public final EglBase.Context f113740c;

    /* renamed from: d */
    public final InterfaceC37290b f113741d;

    /* renamed from: e */
    public VideoDisplayConfig f113742e;

    /* renamed from: f */
    public VideoTrack f113743f;

    /* renamed from: g */
    public InterfaceC29946c0 f113744g;

    /* renamed from: h */
    public final Handler f113745h;

    /* renamed from: i */
    public SurfaceHolder f113746i;

    /* renamed from: j */
    public int f113747j;

    /* renamed from: k */
    public int f113748k;

    /* renamed from: l */
    public int f113749l;

    /* renamed from: m */
    public SurfaceTexture f113750m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.g0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.g0$c */
    public static final class c implements RendererCommon.RendererEvents {

        /* renamed from: b */
        public final /* synthetic */ VideoDisplayConfig f113754b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC29946c0 f113755c;

        public c(VideoDisplayConfig videoDisplayConfig, InterfaceC29946c0 interfaceC29946c0) {
            this.f113754b = videoDisplayConfig;
            this.f113755c = interfaceC29946c0;
        }

        @Override // org.webrtc.RendererCommon.RendererEvents
        public void onFirstFrameRendered() {
            C29954g0 c29954g0 = C29954g0.this;
            c29954g0.m121377p("onFirstFrameRendered:   " + c29954g0.f113738a);
        }

        @Override // org.webrtc.RendererCommon.RendererEvents
        public void onFrameResolutionChanged(int i11, int i12, int i13) {
            C29954g0 c29954g0 = C29954g0.this;
            c29954g0.m121377p("onFrameResolutionChanged: " + c29954g0.f113738a + ", videoWidth: " + i11 + ", videoHeight: " + i12 + ", rotation: " + i13);
            InterfaceC29944b0 interfaceC29944b0M121371b = C29954g0.this.m121371b();
            if (interfaceC29944b0M121371b != null) {
                String userId = this.f113754b.f113637a;
                C35645f0.m144275o(userId, "userId");
                String strName = this.f113754b.f113639c.name();
                Locale locale = Locale.getDefault();
                C35645f0.m144275o(locale, "getDefault(...)");
                String lowerCase = strName.toLowerCase(locale);
                C35645f0.m144275o(lowerCase, "toLowerCase(...)");
                interfaceC29944b0M121371b.mo4911b(userId, lowerCase, i11, i12, i13);
            }
            if (Build.VERSION.SDK_INT <= 22) {
                Handler handler = C29954g0.this.f113745h;
                final C29954g0 c29954g02 = C29954g0.this;
                final VideoDisplayConfig videoDisplayConfig = this.f113754b;
                final InterfaceC29946c0 interfaceC29946c0 = this.f113755c;
                handler.post(new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C29954g0.c.m121384a(c29954g02, videoDisplayConfig, interfaceC29946c0);
                    }
                });
            }
        }

        /* renamed from: a */
        public static final void m121384a(C29954g0 c29954g0, VideoDisplayConfig videoDisplayConfig, InterfaceC29946c0 interfaceC29946c0) {
            c29954g0.m121377p("onFrameResolutionChanged: updateVideoView: " + c29954g0.f113738a);
            ViewGroup container = videoDisplayConfig.f113638b;
            C35645f0.m144275o(container, "container");
            c29954g0.m121372c(container, interfaceC29946c0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.g0$d */
    public static final class d implements SurfaceHolder.Callback {

        /* renamed from: b */
        public final /* synthetic */ SurfaceHolderCallbackC29962n f113757b;

        public d(SurfaceHolderCallbackC29962n surfaceHolderCallbackC29962n) {
            this.f113757b = surfaceHolderCallbackC29962n;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int i11, int i12, int i13) {
            C35645f0.m144276p(holder, "holder");
            C29954g0 c29954g0 = C29954g0.this;
            c29954g0.m121377p("surfaceChanged:  key:" + c29954g0.f113738a + " format: " + i11 + ", width: " + i12 + ", height: " + i13);
            this.f113757b.surfaceChanged(holder, i11, i12, i13);
            InterfaceC29944b0 interfaceC29944b0M121371b = C29954g0.this.m121371b();
            if (interfaceC29944b0M121371b != null) {
                VideoDisplayConfig videoDisplayConfig = C29954g0.this.f113742e;
                C35645f0.m144273m(videoDisplayConfig);
                String userId = videoDisplayConfig.f113637a;
                C35645f0.m144275o(userId, "userId");
                interfaceC29944b0M121371b.mo4908a(userId, i12, i13);
            }
            C29954g0.this.f113747j = i11;
            C29954g0.this.f113748k = i12;
            C29954g0.this.f113749l = i13;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            C35645f0.m144276p(holder, "holder");
            C29954g0 c29954g0 = C29954g0.this;
            c29954g0.m121377p("surfaceCreated key:" + c29954g0.f113738a + " ");
            this.f113757b.surfaceCreated(holder);
            C29954g0.this.f113746i = holder;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            C35645f0.m144276p(holder, "holder");
            this.f113757b.surfaceDestroyed(holder);
            C29954g0 c29954g0 = C29954g0.this;
            c29954g0.m121377p("surfaceDestroyed: key:" + c29954g0.f113738a + " ");
            C29954g0.this.f113746i = null;
            C29954g0.this.f113748k = 0;
            C29954g0.this.f113749l = 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.g0$e */
    public static final class e implements TextureView.SurfaceTextureListener {

        /* renamed from: b */
        public final /* synthetic */ TextureViewSurfaceTextureListenerC29964p f113759b;

        public e(TextureViewSurfaceTextureListenerC29964p textureViewSurfaceTextureListenerC29964p) {
            this.f113759b = textureViewSurfaceTextureListenerC29964p;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int i11, int i12) {
            C35645f0.m144276p(surface, "surface");
            C29954g0 c29954g0 = C29954g0.this;
            c29954g0.m121377p("onSurfaceTextureAvailable key:" + c29954g0.f113738a + "  width: " + i11 + ", height: " + i12);
            this.f113759b.setKeepScreenOn(true);
            this.f113759b.onSurfaceTextureAvailable(surface, i11, i12);
            InterfaceC29944b0 interfaceC29944b0M121371b = C29954g0.this.m121371b();
            if (interfaceC29944b0M121371b != null) {
                VideoDisplayConfig videoDisplayConfig = C29954g0.this.f113742e;
                C35645f0.m144273m(videoDisplayConfig);
                String userId = videoDisplayConfig.f113637a;
                C35645f0.m144275o(userId, "userId");
                interfaceC29944b0M121371b.mo4908a(userId, i11, i12);
            }
            C29954g0.this.f113750m = surface;
            C29954g0.this.f113748k = i11;
            C29954g0.this.f113749l = i12;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            C35645f0.m144276p(surface, "surface");
            C29954g0 c29954g0 = C29954g0.this;
            c29954g0.m121377p("onSurfaceTextureDestroyed: key:" + c29954g0.f113738a + " ");
            this.f113759b.setKeepScreenOn(false);
            this.f113759b.onSurfaceTextureDestroyed(surface);
            C29954g0.this.f113750m = null;
            C29954g0.this.f113748k = 0;
            C29954g0.this.f113749l = 0;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i11, int i12) {
            C35645f0.m144276p(surface, "surface");
            C29954g0 c29954g0 = C29954g0.this;
            c29954g0.m121377p("onSurfaceTextureSizeChanged key:" + c29954g0.f113738a + "   width: " + i11 + ", height: " + i12);
            this.f113759b.onSurfaceTextureSizeChanged(surface, i11, i12);
            C29954g0.this.f113748k = i11;
            C29954g0.this.f113749l = i12;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            C35645f0.m144276p(surface, "surface");
            this.f113759b.onSurfaceTextureUpdated(surface);
        }
    }

    /* renamed from: e */
    public final void m121374e(TextureViewSurfaceTextureListenerC29964p textureViewSurfaceTextureListenerC29964p) {
        textureViewSurfaceTextureListenerC29964p.setEnabled(true);
        textureViewSurfaceTextureListenerC29964p.setSurfaceTextureListener(new e(textureViewSurfaceTextureListenerC29964p));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.rtcengine.device.media.video.g0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113751a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f113752b;

        static {
            int[] iArr = new int[VideoDisplayConfig.ViewType.values().length];
            try {
                iArr[VideoDisplayConfig.ViewType.SURFACE_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VideoDisplayConfig.ViewType.TEXTURE_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f113751a = iArr;
            int[] iArr2 = new int[VideoDisplayConfig.ScalingType.values().length];
            try {
                iArr2[VideoDisplayConfig.ScalingType.SCALE_ASPECT_FIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[VideoDisplayConfig.ScalingType.SCALE_ASPECT_FILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[VideoDisplayConfig.ScalingType.SCALE_ASPECT_BALANCED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f113752b = iArr2;
        }
    }

    public C29954g0(String key, InterfaceC29944b0 interfaceC29944b0, EglBase.Context context, InterfaceC37290b interfaceC37290b) {
        C35645f0.m144276p(key, "key");
        this.f113738a = key;
        this.f113739b = interfaceC29944b0;
        this.f113740c = context;
        this.f113741d = interfaceC37290b;
        this.f113745h = new Handler(Looper.getMainLooper());
    }

    /* renamed from: A */
    public static final void m121357A(C29954g0 c29954g0) {
        c29954g0.m121382w("release " + c29954g0.f113738a);
        InterfaceC29946c0 interfaceC29946c0 = c29954g0.f113744g;
        if (interfaceC29946c0 != null) {
            interfaceC29946c0.release();
        }
        c29954g0.m121383y();
    }

    /* renamed from: l */
    public static final void m121363l(C29954g0 c29954g0, VideoDisplayConfig videoDisplayConfig, Context context) {
        InterfaceC29946c0 surfaceHolderCallbackC29962n;
        if (c29954g0.f113744g != null) {
            c29954g0.m121382w("addView: " + c29954g0.f113738a + " videoRenderer is not null");
            InterfaceC29946c0 interfaceC29946c0 = c29954g0.f113744g;
            if (interfaceC29946c0 != null) {
                interfaceC29946c0.release();
            }
            c29954g0.m121383y();
        }
        VideoDisplayConfig.ViewType viewType = videoDisplayConfig.f113641e;
        int i11 = viewType == null ? -1 : b.f113751a[viewType.ordinal()];
        if (i11 == 1) {
            surfaceHolderCallbackC29962n = new SurfaceHolderCallbackC29962n(context, c29954g0.f113738a);
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            surfaceHolderCallbackC29962n = new TextureViewSurfaceTextureListenerC29964p(context, c29954g0.f113738a);
        }
        c29954g0.f113744g = surfaceHolderCallbackC29962n;
        VideoTrack videoTrack = c29954g0.f113743f;
        if (videoTrack != null) {
            videoTrack.addSink(surfaceHolderCallbackC29962n);
            InterfaceC29946c0 interfaceC29946c02 = c29954g0.f113744g;
            C35645f0.m144273m(interfaceC29946c02);
            VideoTrack videoTrack2 = c29954g0.f113743f;
            C35645f0.m144273m(videoTrack2);
            m121364m(c29954g0, interfaceC29946c02, videoDisplayConfig, videoTrack2, false, 8, null);
            return;
        }
        c29954g0.m121382w("addView: " + c29954g0.f113738a + " videoTrack is null");
    }

    /* renamed from: m */
    public static /* synthetic */ void m121364m(C29954g0 c29954g0, InterfaceC29946c0 interfaceC29946c0, VideoDisplayConfig videoDisplayConfig, VideoTrack videoTrack, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        c29954g0.m121376g(interfaceC29946c0, videoDisplayConfig, videoTrack, z11);
    }

    /* renamed from: o */
    public static final void m121366o(C29954g0 c29954g0, VideoTrack videoTrack) {
        VideoDisplayConfig videoDisplayConfig = c29954g0.f113742e;
        if ((videoDisplayConfig != null ? videoDisplayConfig.f113641e : null) == VideoDisplayConfig.ViewType.SURFACE_VIEW && c29954g0.f113746i != null) {
            InterfaceC29946c0 interfaceC29946c0 = c29954g0.f113744g;
            C35645f0.m144274n(interfaceC29946c0, "null cannot be cast to non-null type com.rkcloud.rtcengine.device.media.video.SurfaceViewRenderer");
            SurfaceHolderCallbackC29962n surfaceHolderCallbackC29962n = (SurfaceHolderCallbackC29962n) interfaceC29946c0;
            InterfaceC29946c0 interfaceC29946c02 = c29954g0.f113744g;
            C35645f0.m144273m(interfaceC29946c02);
            VideoDisplayConfig videoDisplayConfig2 = c29954g0.f113742e;
            C35645f0.m144273m(videoDisplayConfig2);
            c29954g0.m121375f(interfaceC29946c02, videoDisplayConfig2);
            videoTrack.addSink(c29954g0.f113744g);
            SurfaceHolder surfaceHolder = c29954g0.f113746i;
            C35645f0.m144273m(surfaceHolder);
            surfaceHolderCallbackC29962n.surfaceCreated(surfaceHolder);
            SurfaceHolder surfaceHolder2 = c29954g0.f113746i;
            C35645f0.m144273m(surfaceHolder2);
            surfaceHolderCallbackC29962n.surfaceChanged(surfaceHolder2, c29954g0.f113747j, c29954g0.f113748k, c29954g0.f113749l);
        }
        VideoDisplayConfig videoDisplayConfig3 = c29954g0.f113742e;
        if ((videoDisplayConfig3 != null ? videoDisplayConfig3.f113641e : null) != VideoDisplayConfig.ViewType.TEXTURE_VIEW || c29954g0.f113750m == null) {
            return;
        }
        InterfaceC29946c0 interfaceC29946c03 = c29954g0.f113744g;
        C35645f0.m144274n(interfaceC29946c03, "null cannot be cast to non-null type com.rkcloud.rtcengine.device.media.video.TextureViewRenderer");
        InterfaceC29946c0 interfaceC29946c04 = c29954g0.f113744g;
        C35645f0.m144273m(interfaceC29946c04);
        VideoDisplayConfig videoDisplayConfig4 = c29954g0.f113742e;
        C35645f0.m144273m(videoDisplayConfig4);
        c29954g0.m121375f(interfaceC29946c04, videoDisplayConfig4);
        videoTrack.addSink(c29954g0.f113744g);
        SurfaceTexture surfaceTexture = c29954g0.f113750m;
        C35645f0.m144273m(surfaceTexture);
        ((TextureViewSurfaceTextureListenerC29964p) interfaceC29946c03).onSurfaceTextureAvailable(surfaceTexture, c29954g0.f113748k, c29954g0.f113749l);
    }

    /* renamed from: b */
    public final InterfaceC29944b0 m121371b() {
        return this.f113739b;
    }

    /* renamed from: d */
    public final void m121373d(SurfaceHolderCallbackC29962n surfaceHolderCallbackC29962n) {
        m121377p("surfaceViewRender: key: " + this.f113738a);
        surfaceHolderCallbackC29962n.setZOrderMediaOverlay(true);
        surfaceHolderCallbackC29962n.setEnabled(true);
        surfaceHolderCallbackC29962n.getHolder().setKeepScreenOn(true);
        surfaceHolderCallbackC29962n.getHolder().addCallback(new d(surfaceHolderCallbackC29962n));
    }

    /* renamed from: f */
    public final void m121375f(InterfaceC29946c0 interfaceC29946c0, VideoDisplayConfig videoDisplayConfig) {
        interfaceC29946c0.init(this.f113740c, new c(videoDisplayConfig, interfaceC29946c0));
    }

    /* renamed from: g */
    public final void m121376g(InterfaceC29946c0 interfaceC29946c0, VideoDisplayConfig videoDisplayConfig, VideoTrack videoTrack, boolean z11) {
        RendererCommon.ScalingType scalingType;
        VideoDisplayConfig.ScalingType scalingType2 = videoDisplayConfig.f113640d;
        int i11 = scalingType2 == null ? -1 : b.f113752b[scalingType2.ordinal()];
        if (i11 == 1) {
            scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
        } else if (i11 == 2) {
            scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            scalingType = RendererCommon.ScalingType.SCALE_ASPECT_BALANCED;
        }
        interfaceC29946c0.setScalingType(scalingType);
        m121375f(interfaceC29946c0, videoDisplayConfig);
        VideoDisplayConfig.ViewType viewType = videoDisplayConfig.f113641e;
        int i12 = viewType != null ? b.f113751a[viewType.ordinal()] : -1;
        if (i12 == 1) {
            C35645f0.m144274n(interfaceC29946c0, "null cannot be cast to non-null type com.rkcloud.rtcengine.device.media.video.SurfaceViewRenderer");
            m121373d((SurfaceHolderCallbackC29962n) interfaceC29946c0);
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            C35645f0.m144274n(interfaceC29946c0, "null cannot be cast to non-null type com.rkcloud.rtcengine.device.media.video.TextureViewRenderer");
            m121374e((TextureViewSurfaceTextureListenerC29964p) interfaceC29946c0);
        }
        if (z11) {
            ViewGroup container = videoDisplayConfig.f113638b;
            C35645f0.m144275o(container, "container");
            m121372c(container, interfaceC29946c0);
        }
    }

    /* renamed from: p */
    public final void m121377p(String str) {
        InterfaceC37290b interfaceC37290b = this.f113741d;
        if (interfaceC37290b == null) {
            C37291c.m153262d("VideoRendererView", str);
        } else {
            interfaceC37290b.mo153259d("VideoRendererView", str);
        }
    }

    /* renamed from: q */
    public final void m121378q(EglRenderer.FrameListener listener, float f11) {
        C35645f0.m144276p(listener, "listener");
        InterfaceC29946c0 interfaceC29946c0 = this.f113744g;
        if (interfaceC29946c0 != null) {
            interfaceC29946c0.addFrameListener(listener, f11);
        }
    }

    /* renamed from: s */
    public final boolean m121380s(final Context context, final VideoDisplayConfig displayConfig) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(displayConfig, "displayConfig");
        m121377p("addView " + displayConfig);
        this.f113742e = displayConfig;
        this.f113745h.post(new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.e0
            @Override // java.lang.Runnable
            public final void run() {
                C29954g0.m121363l(this.f113727a, displayConfig, context);
            }
        });
        return this.f113743f != null;
    }

    /* renamed from: u */
    public final void m121381u() {
        this.f113745h.post(new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.f0
            @Override // java.lang.Runnable
            public final void run() {
                C29954g0.m121357A(this.f113730a);
            }
        });
    }

    /* renamed from: w */
    public final void m121382w(String str) {
        InterfaceC37290b interfaceC37290b = this.f113741d;
        if (interfaceC37290b == null) {
            C37291c.m153268j("VideoRendererView", str);
        } else {
            interfaceC37290b.mo153258c("VideoRendererView", str);
        }
    }

    /* renamed from: y */
    public final void m121383y() {
        VideoDisplayConfig videoDisplayConfig = this.f113742e;
        if ((videoDisplayConfig != null ? videoDisplayConfig.f113641e : null) == VideoDisplayConfig.ViewType.SURFACE_VIEW && this.f113746i != null) {
            InterfaceC29946c0 interfaceC29946c0 = this.f113744g;
            C35645f0.m144274n(interfaceC29946c0, "null cannot be cast to non-null type com.rkcloud.rtcengine.device.media.video.SurfaceViewRenderer");
            SurfaceHolder surfaceHolder = this.f113746i;
            C35645f0.m144273m(surfaceHolder);
            ((SurfaceHolderCallbackC29962n) interfaceC29946c0).surfaceDestroyed(surfaceHolder);
        }
        VideoDisplayConfig videoDisplayConfig2 = this.f113742e;
        if ((videoDisplayConfig2 != null ? videoDisplayConfig2.f113641e : null) != VideoDisplayConfig.ViewType.TEXTURE_VIEW || this.f113750m == null) {
            return;
        }
        InterfaceC29946c0 interfaceC29946c02 = this.f113744g;
        C35645f0.m144274n(interfaceC29946c02, "null cannot be cast to non-null type com.rkcloud.rtcengine.device.media.video.TextureViewRenderer");
        SurfaceTexture surfaceTexture = this.f113750m;
        C35645f0.m144273m(surfaceTexture);
        ((TextureViewSurfaceTextureListenerC29964p) interfaceC29946c02).onSurfaceTextureDestroyed(surfaceTexture);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final void m121372c(ViewGroup viewGroup, InterfaceC29946c0 interfaceC29946c0) {
        viewGroup.removeAllViews();
        C35645f0.m144274n(interfaceC29946c0, "null cannot be cast to non-null type android.view.View");
        View view = (View) interfaceC29946c0;
        view.requestLayout();
        if (viewGroup instanceof LinearLayout) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            viewGroup.addView(view, layoutParams);
        } else {
            if (viewGroup instanceof RelativeLayout) {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(13);
                viewGroup.addView(view, layoutParams2);
                return;
            }
            viewGroup.addView(view, new ViewGroup.LayoutParams(-2, -2));
        }
    }

    /* renamed from: r */
    public final void m121379r(final VideoTrack videoTrack) {
        C35645f0.m144276p(videoTrack, "videoTrack");
        m121377p("addTrack " + this.f113738a + " " + videoTrack + "  " + this.f113742e);
        this.f113743f = videoTrack;
        if (this.f113742e != null && this.f113744g != null) {
            m121377p("addTrack resetView " + this.f113738a + " ");
            this.f113745h.post(new Runnable() { // from class: com.rkcloud.rtcengine.device.media.video.d0
                @Override // java.lang.Runnable
                public final void run() {
                    C29954g0.m121366o(this.f113721a, videoTrack);
                }
            });
        }
    }
}
