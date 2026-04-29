package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.mobile.group.widget.ViewOnTouchListenerC16009g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PhotoView extends ImageView implements InterfaceC16006d {

    /* renamed from: a */
    public final ViewOnTouchListenerC16009g f56986a;

    /* renamed from: b */
    public ImageView.ScaleType f56987b;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attr) {
        this(context, attr, 0);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    /* renamed from: d */
    public boolean mo61844d() {
        return this.f56986a.mo61844d();
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    /* renamed from: e */
    public void mo61845e(float scale, float focalX, float focalY) {
        this.f56986a.mo61845e(scale, focalX, focalY);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public RectF getDisplayRect() {
        return this.f56986a.getDisplayRect();
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public float getMaxScale() {
        return this.f56986a.getMaxScale();
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public float getMidScale() {
        return this.f56986a.getMidScale();
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public float getMinScale() {
        return this.f56986a.getMinScale();
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public float getScale() {
        return this.f56986a.getScale();
    }

    @Override // android.widget.ImageView, com.chaoxing.mobile.group.widget.InterfaceC16006d
    public ImageView.ScaleType getScaleType() {
        return this.f56986a.getScaleType();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        this.f56986a.m61960p();
        super.onDetachedFromWindow();
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setAllowParentInterceptOnEdge(boolean allow) {
        this.f56986a.setAllowParentInterceptOnEdge(allow);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setMaxScale(float maxScale) {
        this.f56986a.setMaxScale(maxScale);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setMidScale(float midScale) {
        this.f56986a.setMidScale(midScale);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setMinScale(float minScale) {
        this.f56986a.setMinScale(minScale);
    }

    @Override // android.view.View, com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setOnLongClickListener(View.OnLongClickListener l11) {
        this.f56986a.setOnLongClickListener(l11);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setOnMatrixChangeListener(ViewOnTouchListenerC16009g.e listener) {
        this.f56986a.setOnMatrixChangeListener(listener);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setOnPhotoTapListener(ViewOnTouchListenerC16009g.f listener) {
        this.f56986a.setOnPhotoTapListener(listener);
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setOnViewTapListener(ViewOnTouchListenerC16009g.g listener) {
        this.f56986a.setOnViewTapListener(listener);
    }

    @Override // android.widget.ImageView, com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setScaleType(ImageView.ScaleType scaleType) {
        ViewOnTouchListenerC16009g viewOnTouchListenerC16009g = this.f56986a;
        if (viewOnTouchListenerC16009g != null) {
            viewOnTouchListenerC16009g.setScaleType(scaleType);
        } else {
            this.f56987b = scaleType;
        }
    }

    @Override // com.chaoxing.mobile.group.widget.InterfaceC16006d
    public void setZoomable(boolean zoomable) {
        this.f56986a.setZoomable(zoomable);
    }

    public PhotoView(Context context, AttributeSet attr, int defStyle) {
        super(context, attr, defStyle);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.f56986a = new ViewOnTouchListenerC16009g(this);
        ImageView.ScaleType scaleType = this.f56987b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f56987b = null;
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        ViewOnTouchListenerC16009g viewOnTouchListenerC16009g = this.f56986a;
        if (viewOnTouchListenerC16009g != null) {
            viewOnTouchListenerC16009g.m61967z();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int resId) {
        super.setImageResource(resId);
        ViewOnTouchListenerC16009g viewOnTouchListenerC16009g = this.f56986a;
        if (viewOnTouchListenerC16009g != null) {
            viewOnTouchListenerC16009g.m61967z();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ViewOnTouchListenerC16009g viewOnTouchListenerC16009g = this.f56986a;
        if (viewOnTouchListenerC16009g != null) {
            viewOnTouchListenerC16009g.m61967z();
        }
    }
}
