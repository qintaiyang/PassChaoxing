package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PhotoView extends AppCompatImageView {

    /* renamed from: a */
    public ViewOnTouchListenerC26182l f100752a;

    /* renamed from: b */
    public ImageView.ScaleType f100753b;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    private void m107291c() {
        this.f100752a = new ViewOnTouchListenerC26182l(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f100753b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f100753b = null;
        }
    }

    /* renamed from: a */
    public void m107292a(Matrix matrix) {
        this.f100752a.m107347D(matrix);
    }

    /* renamed from: b */
    public void m107293b(Matrix matrix) {
        this.f100752a.m107359P(matrix);
    }

    /* renamed from: f */
    public boolean m107294f() {
        return this.f100752a.m107362S();
    }

    /* renamed from: g */
    public boolean m107295g(Matrix matrix) {
        return this.f100752a.m107366W(matrix);
    }

    public ViewOnTouchListenerC26182l getAttacher() {
        return this.f100752a;
    }

    public RectF getDisplayRect() {
        return this.f100752a.m107348E();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f100752a.m107351H();
    }

    public float getMaximumScale() {
        return this.f100752a.m107354K();
    }

    public float getMediumScale() {
        return this.f100752a.m107355L();
    }

    public float getMinimumScale() {
        return this.f100752a.m107356M();
    }

    public float getScale() {
        return this.f100752a.m107357N();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f100752a.m107358O();
    }

    /* renamed from: h */
    public void m107296h(float f11, float f12, float f13, boolean z11) {
        this.f100752a.m107384o0(f11, f12, f13, z11);
    }

    /* renamed from: i */
    public void m107297i(float f11, boolean z11) {
        this.f100752a.m107385p0(f11, z11);
    }

    /* renamed from: j */
    public void m107298j(float f11, float f12, float f13) {
        this.f100752a.m107386q0(f11, f12, f13);
    }

    /* renamed from: k */
    public boolean m107299k(Matrix matrix) {
        return this.f100752a.m107366W(matrix);
    }

    public void setAllowParentInterceptOnEdge(boolean z11) {
        this.f100752a.m107364U(z11);
    }

    public void setMaximumScale(float f11) {
        this.f100752a.m107368Y(f11);
    }

    public void setMediumScale(float f11) {
        this.f100752a.m107369Z(f11);
    }

    public void setMinimumScale(float f11) {
        this.f100752a.m107370a0(f11);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f100752a.m107371b0(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f100752a.m107372c0(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f100752a.m107373d0(onLongClickListener);
    }

    public void setOnMatrixChangeListener(InterfaceC26175e interfaceC26175e) {
        this.f100752a.m107374e0(interfaceC26175e);
    }

    public void setOnOutsidePhotoTapListener(InterfaceC26176f interfaceC26176f) {
        this.f100752a.m107375f0(interfaceC26176f);
    }

    public void setOnPhotoTapListener(InterfaceC26177g interfaceC26177g) {
        this.f100752a.m107376g0(interfaceC26177g);
    }

    public void setOnScaleChangeListener(InterfaceC26178h interfaceC26178h) {
        this.f100752a.m107377h0(interfaceC26178h);
    }

    public void setOnSingleFlingListener(InterfaceC26179i interfaceC26179i) {
        this.f100752a.m107378i0(interfaceC26179i);
    }

    public void setOnViewDragListener(InterfaceC26180j interfaceC26180j) {
        this.f100752a.m107379j0(interfaceC26180j);
    }

    public void setOnViewTapListener(InterfaceC26181k interfaceC26181k) {
        this.f100752a.m107380k0(interfaceC26181k);
    }

    public void setRotationBy(float f11) {
        this.f100752a.m107381l0(f11);
    }

    public void setRotationTo(float f11) {
        this.f100752a.m107382m0(f11);
    }

    public void setScale(float f11) {
        this.f100752a.m107383n0(f11);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ViewOnTouchListenerC26182l viewOnTouchListenerC26182l = this.f100752a;
        if (viewOnTouchListenerC26182l == null) {
            this.f100753b = scaleType;
        } else {
            viewOnTouchListenerC26182l.m107387r0(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i11) {
        this.f100752a.m107389t0(i11);
    }

    public void setZoomable(boolean z11) {
        this.f100752a.m107390u0(z11);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m107291c();
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i11, int i12, int i13, int i14) {
        boolean frame = super.setFrame(i11, i12, i13, i14);
        if (frame) {
            this.f100752a.m107391v0();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        ViewOnTouchListenerC26182l viewOnTouchListenerC26182l = this.f100752a;
        if (viewOnTouchListenerC26182l != null) {
            viewOnTouchListenerC26182l.m107391v0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        super.setImageResource(i11);
        ViewOnTouchListenerC26182l viewOnTouchListenerC26182l = this.f100752a;
        if (viewOnTouchListenerC26182l != null) {
            viewOnTouchListenerC26182l.m107391v0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ViewOnTouchListenerC26182l viewOnTouchListenerC26182l = this.f100752a;
        if (viewOnTouchListenerC26182l != null) {
            viewOnTouchListenerC26182l.m107391v0();
        }
    }
}
