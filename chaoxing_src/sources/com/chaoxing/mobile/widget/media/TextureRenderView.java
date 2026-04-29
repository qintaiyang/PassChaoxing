package com.chaoxing.mobile.widget.media;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.widget.media.InterfaceC23414a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p1058wp.C41222a;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.ISurfaceTextureHolder;
import tv.danmaku.ijk.media.player.ISurfaceTextureHost;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(14)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TextureRenderView extends TextureView implements InterfaceC23414a {

    /* renamed from: c */
    public static final String f86605c = "TextureRenderView";

    /* renamed from: a */
    public C41222a f86606a;

    /* renamed from: b */
    public TextureViewSurfaceTextureListenerC23413b f86607b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.media.TextureRenderView$a */
    public static final class C23412a implements InterfaceC23414a.b {

        /* renamed from: a */
        public TextureRenderView f86608a;

        /* renamed from: b */
        public SurfaceTexture f86609b;

        /* renamed from: c */
        public ISurfaceTextureHost f86610c;

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.b
        @Nullable
        /* renamed from: c */
        public SurfaceHolder mo93957c() {
            return null;
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.b
        @Nullable
        /* renamed from: a */
        public Surface mo93955a() {
            if (this.f86609b == null) {
                return null;
            }
            return new Surface(this.f86609b);
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.b
        @TargetApi(16)
        /* renamed from: b */
        public void mo93956b(IMediaPlayer mp2) {
            if (mp2 == null) {
                return;
            }
            if (!(mp2 instanceof ISurfaceTextureHolder)) {
                mp2.setSurface(mo93955a());
                return;
            }
            ISurfaceTextureHolder iSurfaceTextureHolder = (ISurfaceTextureHolder) mp2;
            this.f86608a.f86607b.m93962e(false);
            SurfaceTexture surfaceTexture = iSurfaceTextureHolder.getSurfaceTexture();
            if (surfaceTexture != null) {
                this.f86608a.setSurfaceTexture(surfaceTexture);
            } else {
                iSurfaceTextureHolder.setSurfaceTexture(this.f86609b);
                iSurfaceTextureHolder.setSurfaceTextureHost(this.f86608a.f86607b);
            }
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.b
        @NonNull
        public InterfaceC23414a getRenderView() {
            return this.f86608a;
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.b
        @Nullable
        public SurfaceTexture getSurfaceTexture() {
            return this.f86609b;
        }

        public C23412a(@NonNull TextureRenderView textureView, @Nullable SurfaceTexture surfaceTexture, @NonNull ISurfaceTextureHost surfaceTextureHost) {
            this.f86608a = textureView;
            this.f86609b = surfaceTexture;
            this.f86610c = surfaceTextureHost;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.media.TextureRenderView$b */
    public static final class TextureViewSurfaceTextureListenerC23413b implements TextureView.SurfaceTextureListener, ISurfaceTextureHost {

        /* renamed from: a */
        public SurfaceTexture f86611a;

        /* renamed from: b */
        public boolean f86612b;

        /* renamed from: c */
        public int f86613c;

        /* renamed from: d */
        public int f86614d;

        /* renamed from: h */
        public WeakReference<TextureRenderView> f86618h;

        /* renamed from: e */
        public boolean f86615e = true;

        /* renamed from: f */
        public boolean f86616f = false;

        /* renamed from: g */
        public boolean f86617g = false;

        /* renamed from: i */
        public Map<InterfaceC23414a.a, Object> f86619i = new ConcurrentHashMap();

        /* renamed from: b */
        public void m93959b(@NonNull InterfaceC23414a.a callback) {
            C23412a c23412a;
            this.f86619i.put(callback, callback);
            if (this.f86611a != null) {
                c23412a = new C23412a(this.f86618h.get(), this.f86611a, this);
                callback.mo68184b(c23412a, this.f86613c, this.f86614d);
            } else {
                c23412a = null;
            }
            if (this.f86612b) {
                if (c23412a == null) {
                    c23412a = new C23412a(this.f86618h.get(), this.f86611a, this);
                }
                callback.mo68183a(c23412a, 0, this.f86613c, this.f86614d);
            }
        }

        /* renamed from: d */
        public void m93961d(@NonNull InterfaceC23414a.a callback) {
            this.f86619i.remove(callback);
        }

        /* renamed from: e */
        public void m93962e(boolean ownSurfaceTexture) {
            this.f86615e = ownSurfaceTexture;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            this.f86611a = surface;
            this.f86612b = false;
            this.f86613c = 0;
            this.f86614d = 0;
            C23412a c23412a = new C23412a(this.f86618h.get(), surface, this);
            Iterator<InterfaceC23414a.a> it = this.f86619i.keySet().iterator();
            while (it.hasNext()) {
                it.next().mo68184b(c23412a, 0, 0);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            this.f86611a = surface;
            this.f86612b = false;
            this.f86613c = 0;
            this.f86614d = 0;
            C23412a c23412a = new C23412a(this.f86618h.get(), surface, this);
            Iterator<InterfaceC23414a.a> it = this.f86619i.keySet().iterator();
            while (it.hasNext()) {
                it.next().mo68185c(c23412a);
            }
            C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "onSurfaceTextureDestroyed: destroy: " + this.f86615e);
            return this.f86615e;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            this.f86611a = surface;
            this.f86612b = true;
            this.f86613c = width;
            this.f86614d = height;
            C23412a c23412a = new C23412a(this.f86618h.get(), surface, this);
            Iterator<InterfaceC23414a.a> it = this.f86619i.keySet().iterator();
            while (it.hasNext()) {
                it.next().mo68183a(c23412a, 0, width, height);
            }
        }

        @Override // tv.danmaku.ijk.media.player.ISurfaceTextureHost
        public void releaseSurfaceTexture(SurfaceTexture surfaceTexture) {
            if (surfaceTexture == null) {
                C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: null");
                return;
            }
            if (this.f86617g) {
                if (surfaceTexture != this.f86611a) {
                    C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: didDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                    return;
                } else if (this.f86615e) {
                    C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: didDetachFromWindow(): already released by TextureView");
                    return;
                } else {
                    C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: didDetachFromWindow(): release detached SurfaceTexture");
                    surfaceTexture.release();
                    return;
                }
            }
            if (this.f86616f) {
                if (surfaceTexture != this.f86611a) {
                    C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: willDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                    return;
                } else if (this.f86615e) {
                    C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: willDetachFromWindow(): will released by TextureView");
                    return;
                } else {
                    C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: willDetachFromWindow(): re-attach SurfaceTexture to TextureView");
                    m93962e(true);
                    return;
                }
            }
            if (surfaceTexture != this.f86611a) {
                C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: alive: release different SurfaceTexture");
                surfaceTexture.release();
            } else if (this.f86615e) {
                C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: alive: will released by TextureView");
            } else {
                C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "releaseSurfaceTexture: alive: re-attach SurfaceTexture to TextureView");
                m93962e(true);
            }
        }

        public TextureViewSurfaceTextureListenerC23413b(@NonNull TextureRenderView renderView) {
            this.f86618h = new WeakReference<>(renderView);
        }

        /* renamed from: c */
        public void m93960c() {
            C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "didDetachFromWindow()");
            this.f86617g = true;
        }

        /* renamed from: f */
        public void m93963f() {
            C6335d.m22919d().mo22905d(TextureRenderView.f86605c, "willDetachFromWindow()");
            this.f86616f = true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        }
    }

    public TextureRenderView(Context context) {
        super(context);
        m93954g(context);
    }

    @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a
    /* renamed from: c */
    public boolean mo93951c() {
        return false;
    }

    @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a
    /* renamed from: a */
    public void mo93949a(int videoWidth, int videoHeight) {
        if (videoWidth <= 0 || videoHeight <= 0) {
            return;
        }
        this.f86606a.m166656h(videoWidth, videoHeight);
        requestLayout();
    }

    @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a
    /* renamed from: b */
    public void mo93950b(InterfaceC23414a.a callback) {
        this.f86607b.m93961d(callback);
    }

    @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a
    /* renamed from: d */
    public void mo93952d(InterfaceC23414a.a callback) {
        this.f86607b.m93959b(callback);
    }

    @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a
    /* renamed from: e */
    public void mo93953e(int videoSarNum, int videoSarDen) {
        if (videoSarNum <= 0 || videoSarDen <= 0) {
            return;
        }
        this.f86606a.m166655g(videoSarNum, videoSarDen);
        requestLayout();
    }

    /* renamed from: g */
    public final void m93954g(Context context) {
        this.f86606a = new C41222a(this);
        TextureViewSurfaceTextureListenerC23413b textureViewSurfaceTextureListenerC23413b = new TextureViewSurfaceTextureListenerC23413b(this);
        this.f86607b = textureViewSurfaceTextureListenerC23413b;
        setSurfaceTextureListener(textureViewSurfaceTextureListenerC23413b);
    }

    public InterfaceC23414a.b getSurfaceHolder() {
        return new C23412a(this, this.f86607b.f86611a, this.f86607b);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f86607b.m93963f();
        super.onDetachedFromWindow();
        this.f86607b.m93960c();
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.f86606a.m166649a(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(this.f86606a.m166651c(), this.f86606a.m166650b());
    }

    @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a
    public void setAspectRatio(int aspectRatio) {
        this.f86606a.m166653e(aspectRatio);
        requestLayout();
    }

    @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a
    public void setVideoRotation(int degree) {
        this.f86606a.m166654f(degree);
        setRotation(degree);
    }

    public TextureRenderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m93954g(context);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        super.onInitializeAccessibilityEvent(event);
        event.setClassName(TextureRenderView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        info.setClassName(TextureRenderView.class.getName());
    }

    public TextureRenderView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m93954g(context);
    }

    @TargetApi(21)
    public TextureRenderView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        m93954g(context);
    }

    @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a
    public View getView() {
        return this;
    }
}
