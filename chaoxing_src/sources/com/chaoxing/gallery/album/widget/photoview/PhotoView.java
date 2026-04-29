package com.chaoxing.gallery.album.widget.photoview;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.gallery.album.widget.photoview.ViewOnTouchListenerC7476b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PhotoView extends AppCompatImageView implements InterfaceC7475a {

    /* renamed from: a */
    public final ViewOnTouchListenerC7476b f23731a;

    /* renamed from: b */
    public ImageView.ScaleType f23732b;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    /* renamed from: d */
    public boolean mo27792d() {
        return this.f23731a.mo27792d();
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    /* renamed from: e */
    public void mo27793e(float f11, float f12, float f13) {
        this.f23731a.mo27793e(f11, f12, f13);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public RectF getDisplayRect() {
        return this.f23731a.getDisplayRect();
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public float getMaxScale() {
        return this.f23731a.getMaxScale();
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public float getMidScale() {
        return this.f23731a.getMidScale();
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public float getMinScale() {
        return this.f23731a.getMinScale();
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public float getScale() {
        return this.f23731a.getScale();
    }

    @Override // android.widget.ImageView, com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public ImageView.ScaleType getScaleType() {
        return this.f23731a.getScaleType();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        this.f23731a.m27811p();
        super.onDetachedFromWindow();
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setAllowParentInterceptOnEdge(boolean z11) {
        this.f23731a.setAllowParentInterceptOnEdge(z11);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setMaxScale(float f11) {
        this.f23731a.setMaxScale(f11);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setMidScale(float f11) {
        this.f23731a.setMidScale(f11);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setMinScale(float f11) {
        this.f23731a.setMinScale(f11);
    }

    @Override // android.view.View, com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f23731a.setOnLongClickListener(onLongClickListener);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setOnMatrixChangeListener(ViewOnTouchListenerC7476b.e eVar) {
        this.f23731a.setOnMatrixChangeListener(eVar);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setOnPhotoTapListener(ViewOnTouchListenerC7476b.f fVar) {
        this.f23731a.setOnPhotoTapListener(fVar);
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setOnViewTapListener(ViewOnTouchListenerC7476b.g gVar) {
        this.f23731a.setOnViewTapListener(gVar);
    }

    @Override // android.widget.ImageView, com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setScaleType(ImageView.ScaleType scaleType) {
        ViewOnTouchListenerC7476b viewOnTouchListenerC7476b = this.f23731a;
        if (viewOnTouchListenerC7476b != null) {
            viewOnTouchListenerC7476b.setScaleType(scaleType);
        } else {
            this.f23732b = scaleType;
        }
    }

    @Override // com.chaoxing.gallery.album.widget.photoview.InterfaceC7475a
    public void setZoomable(boolean z11) {
        this.f23731a.setZoomable(z11);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.f23731a = new ViewOnTouchListenerC7476b(this);
        ImageView.ScaleType scaleType = this.f23732b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f23732b = null;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        ViewOnTouchListenerC7476b viewOnTouchListenerC7476b = this.f23731a;
        if (viewOnTouchListenerC7476b != null) {
            viewOnTouchListenerC7476b.m27818z();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        super.setImageResource(i11);
        ViewOnTouchListenerC7476b viewOnTouchListenerC7476b = this.f23731a;
        if (viewOnTouchListenerC7476b != null) {
            viewOnTouchListenerC7476b.m27818z();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ViewOnTouchListenerC7476b viewOnTouchListenerC7476b = this.f23731a;
        if (viewOnTouchListenerC7476b != null) {
            viewOnTouchListenerC7476b.m27818z();
        }
    }
}
