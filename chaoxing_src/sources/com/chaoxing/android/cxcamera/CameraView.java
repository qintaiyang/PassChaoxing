package com.chaoxing.android.cxcamera;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Size;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ba.C2934b;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraView extends SurfaceView {

    /* renamed from: k */
    public static final String f18942k = "CameraView";

    /* renamed from: a */
    public ScaleType f18943a;

    /* renamed from: b */
    public CameraOptions f18944b;

    /* renamed from: c */
    public C6212j f18945c;

    /* renamed from: d */
    public final AtomicBoolean f18946d;

    /* renamed from: e */
    public final AtomicBoolean f18947e;

    /* renamed from: f */
    public InterfaceC6219q f18948f;

    /* renamed from: g */
    public InterfaceC6218p f18949g;

    /* renamed from: h */
    public Size f18950h;

    /* renamed from: i */
    public boolean f18951i;

    /* renamed from: j */
    public Size f18952j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ScaleType {
        CROP,
        FIT_WIDTH,
        FIT_HEIGHT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraView$a */
    public class SurfaceHolderCallbackC6163a implements SurfaceHolder.Callback {
        public SurfaceHolderCallbackC6163a() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) throws IOException {
            if (CameraView.this.m22239i()) {
                try {
                    if (CameraView.this.f18945c.m22440K()) {
                        return;
                    }
                    CameraView.this.f18945c.m22500w0(surfaceHolder);
                    CameraView.this.f18945c.m22441K0();
                } catch (Exception e11) {
                    e11.printStackTrace();
                    CameraView.this.f18945c.m22458V();
                    CameraView.this.f18945c = null;
                    if (CameraView.this.f18944b != null) {
                        try {
                            CameraView cameraView = CameraView.this;
                            cameraView.m22241k(cameraView.f18944b);
                        } catch (Exception unused) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
            if (CameraView.this.m22239i()) {
                CameraView.this.f18945c.m22447N0();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        }
    }

    public CameraView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m22232b(CameraView cameraView, Size size) {
        cameraView.f18951i = true;
        cameraView.f18952j = size;
        ViewGroup.LayoutParams layoutParams = cameraView.getLayoutParams();
        layoutParams.width = size.getWidth();
        layoutParams.height = size.getHeight();
        cameraView.setLayoutParams(layoutParams);
    }

    public CameraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: f */
    public final void m22236f(int i11, int i12) {
        Size size = new Size(getWidth(), getHeight());
        C2934b.m4126j().m4162i(f18942k).m4159f("size：" + size.getWidth() + "x" + size.getHeight() + "(" + new AspectRatio(size.getWidth(), size.getHeight()) + ")");
        final Size sizeM22237g = m22237g(i11, i12);
        C2934b.m4126j().m4162i(f18942k).m4159f("newSize：" + sizeM22237g.getWidth() + "x" + sizeM22237g.getHeight() + "(" + new AspectRatio(sizeM22237g.getWidth(), sizeM22237g.getHeight()) + ")");
        if (sizeM22237g.equals(size)) {
            return;
        }
        post(new Runnable() { // from class: com.chaoxing.android.cxcamera.c
            @Override // java.lang.Runnable
            public final void run() {
                CameraView.m22232b(this.f19096a, sizeM22237g);
            }
        });
    }

    /* renamed from: g */
    public final Size m22237g(int i11, int i12) {
        Size sizeM22420A = this.f18945c.m22420A();
        if (!m22238h()) {
            sizeM22420A = new Size(sizeM22420A.getHeight(), sizeM22420A.getWidth());
        }
        AspectRatio aspectRatio = new AspectRatio(sizeM22420A.getWidth(), sizeM22420A.getHeight());
        Size size = new Size(i11, i12);
        AspectRatio aspectRatio2 = new AspectRatio(size.getWidth(), size.getHeight());
        if (!aspectRatio.equals(aspectRatio2)) {
            ScaleType scaleType = this.f18943a;
            if (scaleType == ScaleType.CROP) {
                if (aspectRatio2.ratio > aspectRatio.ratio) {
                    i11 = size.getWidth();
                    i12 = (aspectRatio.ratioHeight * i11) / aspectRatio.ratioWidth;
                } else {
                    i12 = size.getHeight();
                    i11 = (aspectRatio.ratioWidth * i12) / aspectRatio.ratioHeight;
                }
            } else if (scaleType == ScaleType.FIT_WIDTH) {
                i11 = size.getWidth();
                i12 = (aspectRatio.ratioHeight * i11) / aspectRatio.ratioWidth;
            } else {
                i12 = size.getHeight();
                i11 = (aspectRatio.ratioWidth * i12) / aspectRatio.ratioHeight;
            }
        }
        return new Size(i11, i12);
    }

    public InterfaceC6218p getOnCameraOpenErrorListener() {
        return this.f18949g;
    }

    public InterfaceC6219q getOnCameraOpenedListener() {
        return this.f18948f;
    }

    @Nullable
    public CameraOptions getOptions() {
        return this.f18944b;
    }

    @NonNull
    public ScaleType getScaleType() {
        return this.f18943a;
    }

    /* renamed from: i */
    public boolean m22239i() {
        C6212j c6212j = this.f18945c;
        return c6212j != null && c6212j.m22438J();
    }

    /* renamed from: j */
    public final void m22240j() {
        CameraOptions cameraOptionsM22219o = this.f18944b;
        if (cameraOptionsM22219o == null) {
            return;
        }
        try {
            int width = this.f18950h.getWidth();
            int height = this.f18950h.getHeight();
            if (cameraOptionsM22219o.getTargetAspectRatio() == null) {
                cameraOptionsM22219o = cameraOptionsM22219o.newBuilder().m22215A(new AspectRatio(m22238h() ? width : height, m22238h() ? height : width)).m22219o();
            }
            if (cameraOptionsM22219o.getTargetPreviewPixels() == 0) {
                cameraOptionsM22219o = cameraOptionsM22219o.newBuilder().m22216B(width * height).m22219o();
            }
            this.f18945c = C6212j.m22411S(getContext(), cameraOptionsM22219o);
            m22236f(width, height);
            try {
                this.f18945c.m22500w0(getHolder());
                this.f18945c.m22441K0();
                this.f18946d.set(false);
                InterfaceC6219q interfaceC6219q = this.f18948f;
                if (interfaceC6219q != null) {
                    interfaceC6219q.mo22309a(this.f18945c);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (!this.f18947e.compareAndSet(false, true)) {
                    m22242l(e11);
                    return;
                }
                this.f18945c.m22458V();
                this.f18945c = null;
                post(new Runnable() { // from class: com.chaoxing.android.cxcamera.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19104a.m22240j();
                    }
                });
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            m22242l(e12);
        }
    }

    /* renamed from: k */
    public void m22241k(@NonNull CameraOptions cameraOptions) {
        if (this.f18946d.compareAndSet(false, true)) {
            if (m22239i()) {
                this.f18946d.set(false);
                return;
            }
            this.f18944b = cameraOptions;
            if (this.f18950h.getWidth() == 0 || this.f18950h.getHeight() == 0) {
                this.f18946d.set(false);
            } else {
                m22240j();
            }
        }
    }

    /* renamed from: m */
    public void m22243m() {
        C6212j c6212j = this.f18945c;
        if (c6212j != null) {
            c6212j.m22458V();
            this.f18945c = null;
        }
        this.f18944b = null;
        this.f18952j = null;
        this.f18946d.set(false);
        this.f18947e.set(false);
    }

    @NonNull
    /* renamed from: n */
    public C6212j m22244n() {
        return this.f18945c;
    }

    public void setOnCameraOpenErrorListener(InterfaceC6218p interfaceC6218p) {
        this.f18949g = interfaceC6218p;
    }

    public void setOnCameraOpenedListener(InterfaceC6219q interfaceC6219q) {
        this.f18948f = interfaceC6219q;
    }

    public void setScaleType(@NonNull ScaleType scaleType) {
        this.f18943a = scaleType;
        if (m22239i()) {
            CameraOptions cameraOptions = this.f18944b;
            m22243m();
            m22241k(cameraOptions);
        }
    }

    public CameraView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    private int getScreenOrientation() {
        int rotation = getDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return 180;
        }
        if (rotation == 3) {
            return 270;
        }
        return 0;
    }

    /* renamed from: h */
    public final boolean m22238h() {
        int screenOrientation = getScreenOrientation();
        if (screenOrientation != 90 && screenOrientation != 270) {
            return false;
        }
        return true;
    }

    /* renamed from: l */
    public final void m22242l(Exception exc) {
        m22243m();
        this.f18946d.set(false);
        InterfaceC6218p interfaceC6218p = this.f18949g;
        if (interfaceC6218p != null) {
            interfaceC6218p.mo22310a(exc);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        CameraOptions cameraOptions;
        super.onSizeChanged(i11, i12, i13, i14);
        if (!this.f18951i) {
            this.f18950h = new Size(i11, i12);
        }
        this.f18951i = false;
        if (i11 != 0 && i12 != 0 && (cameraOptions = this.f18944b) != null) {
            if (this.f18945c == null) {
                m22241k(cameraOptions);
                return;
            }
            Size size = this.f18952j;
            if (size != null) {
                if (size.getWidth() != i11 || this.f18952j.getHeight() != i12) {
                    CameraOptions cameraOptions2 = this.f18944b;
                    m22243m();
                    m22241k(cameraOptions2);
                }
            }
        }
    }

    public CameraView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f18943a = ScaleType.CROP;
        this.f18946d = new AtomicBoolean(false);
        this.f18947e = new AtomicBoolean(false);
        this.f18950h = new Size(0, 0);
        getHolder().addCallback(new SurfaceHolderCallbackC6163a());
    }
}
