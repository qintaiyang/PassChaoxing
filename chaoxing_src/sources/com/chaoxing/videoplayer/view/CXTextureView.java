package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import au.InterfaceC2808a;
import au.InterfaceC2810c;
import com.chaoxing.android.log.C6335d;
import java.io.File;
import p1168zt.C41985a;
import p791nt.InterfaceC38017j;
import p791nt.InterfaceC38018k;
import yt.C41765c;
import yt.C41766d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CXTextureView extends TextureView implements TextureView.SurfaceTextureListener, InterfaceC2808a, C41766d.a {

    /* renamed from: a */
    public InterfaceC2810c f95385a;

    /* renamed from: b */
    public C41766d.a f95386b;

    /* renamed from: c */
    public C41766d f95387c;

    /* renamed from: d */
    public Surface f95388d;

    /* renamed from: e */
    public int f95389e;

    /* renamed from: f */
    public int f95390f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.CXTextureView$a */
    public class C25017a implements InterfaceC38017j {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC38018k f95391a;

        /* renamed from: b */
        public final /* synthetic */ File f95392b;

        public C25017a(final InterfaceC38018k val$videoShotSaveListener, final File val$file) {
            this.f95391a = val$videoShotSaveListener;
            this.f95392b = val$file;
        }

        @Override // p791nt.InterfaceC38017j
        /* renamed from: a */
        public void mo69072a(Bitmap bitmap) {
            if (bitmap == null) {
                this.f95391a.m156604a(false, this.f95392b);
            } else {
                C41765c.m168911e(bitmap, this.f95392b);
                this.f95391a.m156604a(true, this.f95392b);
            }
        }
    }

    public CXTextureView(Context context) {
        super(context);
        m102611f();
    }

    /* renamed from: g */
    public static Bitmap m102610g(int angle, Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (bitmapCreateBitmap != bitmap && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    @Override // au.InterfaceC2808a
    /* renamed from: a */
    public void mo2943a(InterfaceC38017j shotListener, boolean shotHigh) {
        if (shotHigh) {
            shotListener.mo69072a(mo2946d());
        } else {
            shotListener.mo69072a(mo2944b());
        }
    }

    @Override // au.InterfaceC2808a
    /* renamed from: c */
    public void mo2945c(final File file, boolean high, final InterfaceC38018k videoShotSaveListener) {
        C25017a c25017a = new C25017a(videoShotSaveListener, file);
        if (high) {
            c25017a.mo69072a(mo2946d());
        } else {
            c25017a.mo69072a(mo2944b());
        }
    }

    /* renamed from: f */
    public final void m102611f() {
        this.f95387c = new C41766d(this, this);
    }

    @Override // yt.C41766d.a
    public int getCurrentVideoHeight() {
        C41766d.a aVar = this.f95386b;
        if (aVar != null) {
            return aVar.getCurrentVideoHeight();
        }
        return 0;
    }

    @Override // yt.C41766d.a
    public int getCurrentVideoWidth() {
        C41766d.a aVar = this.f95386b;
        if (aVar != null) {
            return aVar.getCurrentVideoWidth();
        }
        return 0;
    }

    @Override // au.InterfaceC2808a
    public InterfaceC2810c getICXSurfaceListener() {
        return this.f95385a;
    }

    @Override // au.InterfaceC2808a
    public int getSizeH() {
        return this.f95390f;
    }

    @Override // au.InterfaceC2808a
    public int getSizeW() {
        return this.f95389e;
    }

    @Override // yt.C41766d.a
    public int getVideoSarDen() {
        C41766d.a aVar = this.f95386b;
        if (aVar == null) {
            return 0;
        }
        aVar.getVideoSarDen();
        return 0;
    }

    @Override // yt.C41766d.a
    public int getVideoSarNum() {
        C41766d.a aVar = this.f95386b;
        if (aVar == null) {
            return 0;
        }
        aVar.getVideoSarNum();
        return 0;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
        Surface surface2 = new Surface(surface);
        this.f95388d = surface2;
        InterfaceC2810c interfaceC2810c = this.f95385a;
        if (interfaceC2810c != null) {
            interfaceC2810c.mo2949e(surface2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        InterfaceC2810c interfaceC2810c = this.f95385a;
        if (interfaceC2810c == null) {
            return true;
        }
        interfaceC2810c.mo2951k(this.f95388d);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        InterfaceC2810c interfaceC2810c = this.f95385a;
        if (interfaceC2810c != null) {
            interfaceC2810c.mo2950g(this.f95388d, width, height);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        InterfaceC2810c interfaceC2810c = this.f95385a;
        if (interfaceC2810c != null) {
            interfaceC2810c.mo2948c(this.f95388d);
        }
    }

    @Override // au.InterfaceC2808a
    public void setVideoParamsListener(C41766d.a listener) {
        this.f95386b = listener;
    }

    public CXTextureView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m102611f();
    }

    /* renamed from: e */
    public static CXTextureView m102609e(Context context, ViewGroup textureViewContainer, int rotate, final InterfaceC2810c surfaceListener, final C41766d.a videoParamsListener) {
        if (textureViewContainer.getChildCount() > 0) {
            textureViewContainer.removeAllViews();
        }
        CXTextureView cXTextureView = new CXTextureView(context);
        cXTextureView.setICXSurfaceListener(surfaceListener);
        cXTextureView.setVideoParamsListener(videoParamsListener);
        cXTextureView.setRotation(rotate);
        C41985a.m170018a(textureViewContainer, cXTextureView);
        return cXTextureView;
    }

    @Override // au.InterfaceC2808a
    /* renamed from: b */
    public Bitmap mo2944b() {
        Bitmap bitmap = null;
        try {
            bitmap = getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
            if (getRotation() != 90.0f && getRotation() != 270.0f) {
                return bitmap;
            }
            return m102610g((int) getRotation(), bitmap);
        } catch (Exception e11) {
            e11.printStackTrace();
            return bitmap;
        }
    }

    @Override // au.InterfaceC2808a
    /* renamed from: d */
    public Bitmap mo2946d() {
        Bitmap bitmap = null;
        try {
            bitmap = getBitmap(Bitmap.createBitmap(getSizeW(), getSizeH(), Bitmap.Config.RGB_565));
            if (getRotation() != 90.0f && getRotation() != 270.0f) {
                return bitmap;
            }
            return m102610g((int) getRotation(), bitmap);
        } catch (Exception e11) {
            e11.printStackTrace();
            return bitmap;
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i11 = getContext().getResources().getDisplayMetrics().widthPixels;
        int i12 = getContext().getResources().getDisplayMetrics().heightPixels;
        this.f95387c.m168916e(widthMeasureSpec, heightMeasureSpec, (int) getRotation(), i11, i12, getContext().getResources().getConfiguration().orientation);
        this.f95389e = this.f95387c.m168913b();
        this.f95390f = this.f95387c.m168915d();
        if (getRotation() != 90.0f && getRotation() != 270.0f) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f95389e, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f95390f, 1073741824));
        } else {
            setMeasuredDimension(this.f95390f, this.f95389e);
        }
        C6335d.m22919d().mo22952m("onMeasure width : " + this.f95389e + " height : " + this.f95390f + " " + i11 + "x" + i12);
    }

    @Override // au.InterfaceC2808a
    public void setICXSurfaceListener(InterfaceC2810c surfaceListener) {
        setSurfaceTextureListener(this);
        this.f95385a = surfaceListener;
    }

    @Override // au.InterfaceC2808a
    public void setRenderTransform(Matrix transform) {
        setTransform(transform);
    }

    public CXTextureView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m102611f();
    }

    @Override // au.InterfaceC2808a
    public View getRenderView() {
        return this;
    }
}
