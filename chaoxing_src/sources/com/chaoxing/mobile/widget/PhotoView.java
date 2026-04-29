package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.mobile.widget.ViewOnTouchListenerC23405f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PhotoView extends ImageView implements InterfaceC23403d {

    /* renamed from: a */
    public final ViewOnTouchListenerC23405f f86398a;

    /* renamed from: b */
    public ImageView.ScaleType f86399b;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attr) {
        this(context, attr, 0);
    }

    /* renamed from: a */
    public void m93798a() {
        this.f86398a.m93895F();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    /* renamed from: d */
    public boolean mo93799d() {
        return this.f86398a.mo93799d();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    /* renamed from: e */
    public void mo93800e(float scale, float focalX, float focalY, boolean animate) {
        this.f86398a.mo93800e(scale, focalX, focalY, animate);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    /* renamed from: f */
    public void mo93801f(float scale, boolean animate) {
        this.f86398a.mo93801f(scale, animate);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    /* renamed from: g */
    public boolean mo93802g(Matrix finalRectangle) {
        return this.f86398a.mo93802g(finalRectangle);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public Matrix getDisplayMatrix() {
        return this.f86398a.m93906u();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public RectF getDisplayRect() {
        return this.f86398a.getDisplayRect();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public float getMaximumScale() {
        return this.f86398a.getMaximumScale();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public float getMediumScale() {
        return this.f86398a.getMediumScale();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public float getMinimumScale() {
        return this.f86398a.getMinimumScale();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public ViewOnTouchListenerC23405f.f getOnPhotoTapListener() {
        return this.f86398a.getOnPhotoTapListener();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public ViewOnTouchListenerC23405f.g getOnViewTapListener() {
        return this.f86398a.getOnViewTapListener();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public float getScale() {
        return this.f86398a.getScale();
    }

    @Override // android.widget.ImageView, com.chaoxing.mobile.widget.InterfaceC23403d
    public ImageView.ScaleType getScaleType() {
        return this.f86398a.getScaleType();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public Bitmap getVisibleRectangleBitmap() {
        return this.f86398a.getVisibleRectangleBitmap();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        this.f86398a.m93904s();
        super.onDetachedFromWindow();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setAllowParentInterceptOnEdge(boolean allow) {
        this.f86398a.setAllowParentInterceptOnEdge(allow);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setMaximumScale(float maximumScale) {
        this.f86398a.setMaximumScale(maximumScale);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setMediumScale(float mediumScale) {
        this.f86398a.setMediumScale(mediumScale);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setMinimumScale(float minimumScale) {
        this.f86398a.setMinimumScale(minimumScale);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener newOnDoubleTapListener) {
        this.f86398a.m93894E(newOnDoubleTapListener);
    }

    @Override // android.view.View, com.chaoxing.mobile.widget.InterfaceC23403d
    public void setOnLongClickListener(View.OnLongClickListener l11) {
        this.f86398a.setOnLongClickListener(l11);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setOnMatrixChangeListener(ViewOnTouchListenerC23405f.e listener) {
        this.f86398a.setOnMatrixChangeListener(listener);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setOnPhotoTapListener(ViewOnTouchListenerC23405f.f listener) {
        this.f86398a.setOnPhotoTapListener(listener);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setOnViewTapListener(ViewOnTouchListenerC23405f.g listener) {
        this.f86398a.setOnViewTapListener(listener);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setPhotoViewRotation(float rotationDegree) {
        this.f86398a.setPhotoViewRotation(rotationDegree);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setScale(float scale) {
        this.f86398a.setScale(scale);
    }

    @Override // android.widget.ImageView, com.chaoxing.mobile.widget.InterfaceC23403d
    public void setScaleType(ImageView.ScaleType scaleType) {
        ViewOnTouchListenerC23405f viewOnTouchListenerC23405f = this.f86398a;
        if (viewOnTouchListenerC23405f != null) {
            viewOnTouchListenerC23405f.setScaleType(scaleType);
        } else {
            this.f86399b = scaleType;
        }
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    public void setZoomable(boolean zoomable) {
        this.f86398a.setZoomable(zoomable);
    }

    public PhotoView(Context context, AttributeSet attr, int defStyle) {
        super(context, attr, defStyle);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.f86398a = new ViewOnTouchListenerC23405f(this);
        ImageView.ScaleType scaleType = this.f86399b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f86399b = null;
        }
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public float getMaxScale() {
        return getMaximumScale();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public float getMidScale() {
        return getMediumScale();
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public float getMinScale() {
        return getMinimumScale();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        ViewOnTouchListenerC23405f viewOnTouchListenerC23405f = this.f86398a;
        if (viewOnTouchListenerC23405f != null) {
            viewOnTouchListenerC23405f.m93895F();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int resId) {
        super.setImageResource(resId);
        ViewOnTouchListenerC23405f viewOnTouchListenerC23405f = this.f86398a;
        if (viewOnTouchListenerC23405f != null) {
            viewOnTouchListenerC23405f.m93895F();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ViewOnTouchListenerC23405f viewOnTouchListenerC23405f = this.f86398a;
        if (viewOnTouchListenerC23405f != null) {
            viewOnTouchListenerC23405f.m93895F();
        }
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public void setMaxScale(float maxScale) {
        setMaximumScale(maxScale);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public void setMidScale(float midScale) {
        setMediumScale(midScale);
    }

    @Override // com.chaoxing.mobile.widget.InterfaceC23403d
    @Deprecated
    public void setMinScale(float minScale) {
        setMinimumScale(minScale);
    }
}
