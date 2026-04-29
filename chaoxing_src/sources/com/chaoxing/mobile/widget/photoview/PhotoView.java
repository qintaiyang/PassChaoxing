package com.chaoxing.mobile.widget.photoview;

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
import com.chaoxing.mobile.widget.photoview.ViewOnTouchListenerC23418d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PhotoView extends ImageView implements InterfaceC23417c {

    /* renamed from: a */
    public final ViewOnTouchListenerC23418d f86626a;

    /* renamed from: b */
    public ImageView.ScaleType f86627b;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attr) {
        this(context, attr, 0);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    /* renamed from: d */
    public boolean mo93964d() {
        return this.f86626a.mo93964d();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    /* renamed from: e */
    public void mo93965e(float scale, float focalX, float focalY, boolean animate) {
        this.f86626a.mo93965e(scale, focalX, focalY, animate);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    /* renamed from: f */
    public void mo93966f(float scale, boolean animate) {
        this.f86626a.mo93966f(scale, animate);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    /* renamed from: g */
    public boolean mo93967g(Matrix finalRectangle) {
        return this.f86626a.mo93967g(finalRectangle);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public Matrix getDisplayMatrix() {
        return this.f86626a.m93994s();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public RectF getDisplayRect() {
        return this.f86626a.getDisplayRect();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public InterfaceC23417c getIPhotoViewImplementation() {
        return this.f86626a;
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public float getMaximumScale() {
        return this.f86626a.getMaximumScale();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public float getMediumScale() {
        return this.f86626a.getMediumScale();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public float getMinimumScale() {
        return this.f86626a.getMinimumScale();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public ViewOnTouchListenerC23418d.f getOnPhotoTapListener() {
        return this.f86626a.getOnPhotoTapListener();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public ViewOnTouchListenerC23418d.g getOnViewTapListener() {
        return this.f86626a.getOnViewTapListener();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public float getScale() {
        return this.f86626a.getScale();
    }

    @Override // android.widget.ImageView, com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public ImageView.ScaleType getScaleType() {
        return this.f86626a.getScaleType();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public Bitmap getVisibleRectangleBitmap() {
        return this.f86626a.getVisibleRectangleBitmap();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        this.f86626a.m93992q();
        super.onDetachedFromWindow();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setAllowParentInterceptOnEdge(boolean allow) {
        this.f86626a.setAllowParentInterceptOnEdge(allow);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setMaximumScale(float maximumScale) {
        this.f86626a.setMaximumScale(maximumScale);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setMediumScale(float mediumScale) {
        this.f86626a.setMediumScale(mediumScale);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setMinimumScale(float minimumScale) {
        this.f86626a.setMinimumScale(minimumScale);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener newOnDoubleTapListener) {
        this.f86626a.setOnDoubleTapListener(newOnDoubleTapListener);
    }

    @Override // android.view.View, com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnLongClickListener(View.OnLongClickListener l11) {
        this.f86626a.setOnLongClickListener(l11);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnMatrixChangeListener(ViewOnTouchListenerC23418d.e listener) {
        this.f86626a.setOnMatrixChangeListener(listener);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnPhotoTapListener(ViewOnTouchListenerC23418d.f listener) {
        this.f86626a.setOnPhotoTapListener(listener);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setOnViewTapListener(ViewOnTouchListenerC23418d.g listener) {
        this.f86626a.setOnViewTapListener(listener);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setPhotoViewRotation(float rotationDegree) {
        this.f86626a.setRotationTo(rotationDegree);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setRotationBy(float rotationDegree) {
        this.f86626a.setRotationBy(rotationDegree);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setRotationTo(float rotationDegree) {
        this.f86626a.setRotationTo(rotationDegree);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setScale(float scale) {
        this.f86626a.setScale(scale);
    }

    @Override // android.widget.ImageView, com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setScaleType(ImageView.ScaleType scaleType) {
        ViewOnTouchListenerC23418d viewOnTouchListenerC23418d = this.f86626a;
        if (viewOnTouchListenerC23418d != null) {
            viewOnTouchListenerC23418d.setScaleType(scaleType);
        } else {
            this.f86627b = scaleType;
        }
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setZoomTransitionDuration(int milliseconds) {
        this.f86626a.setZoomTransitionDuration(milliseconds);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    public void setZoomable(boolean zoomable) {
        this.f86626a.setZoomable(zoomable);
    }

    public PhotoView(Context context, AttributeSet attr, int defStyle) {
        super(context, attr, defStyle);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.f86626a = new ViewOnTouchListenerC23418d(this);
        ImageView.ScaleType scaleType = this.f86627b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f86627b = null;
        }
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public float getMaxScale() {
        return getMaximumScale();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public float getMidScale() {
        return getMediumScale();
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public float getMinScale() {
        return getMinimumScale();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        ViewOnTouchListenerC23418d viewOnTouchListenerC23418d = this.f86626a;
        if (viewOnTouchListenerC23418d != null) {
            viewOnTouchListenerC23418d.m93983C();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int resId) {
        super.setImageResource(resId);
        ViewOnTouchListenerC23418d viewOnTouchListenerC23418d = this.f86626a;
        if (viewOnTouchListenerC23418d != null) {
            viewOnTouchListenerC23418d.m93983C();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ViewOnTouchListenerC23418d viewOnTouchListenerC23418d = this.f86626a;
        if (viewOnTouchListenerC23418d != null) {
            viewOnTouchListenerC23418d.m93983C();
        }
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public void setMaxScale(float maxScale) {
        setMaximumScale(maxScale);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public void setMidScale(float midScale) {
        setMediumScale(midScale);
    }

    @Override // com.chaoxing.mobile.widget.photoview.InterfaceC23417c
    @Deprecated
    public void setMinScale(float minScale) {
        setMinimumScale(minScale);
    }
}
