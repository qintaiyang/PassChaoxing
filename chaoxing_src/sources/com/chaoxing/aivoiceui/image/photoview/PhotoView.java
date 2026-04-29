package com.chaoxing.aivoiceui.image.photoview;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.aivoiceui.image.photoview.ViewOnTouchListenerC5974b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PhotoView extends AppCompatImageView implements InterfaceC5973a {

    /* renamed from: a */
    public final ViewOnTouchListenerC5974b f17638a;

    /* renamed from: b */
    public ImageView.ScaleType f17639b;

    public PhotoView(Context context) {
        this(context, null);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    /* renamed from: d */
    public boolean mo20457d() {
        return this.f17638a.mo20457d();
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    /* renamed from: e */
    public void mo20458e(float f11, float f12, float f13) {
        this.f17638a.mo20458e(f11, f12, f13);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public RectF getDisplayRect() {
        return this.f17638a.getDisplayRect();
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public float getMaxScale() {
        return this.f17638a.getMaxScale();
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public float getMidScale() {
        return this.f17638a.getMidScale();
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public float getMinScale() {
        return this.f17638a.getMinScale();
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public float getScale() {
        return this.f17638a.getScale();
    }

    @Override // android.widget.ImageView, com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public ImageView.ScaleType getScaleType() {
        return this.f17638a.getScaleType();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        this.f17638a.m20480p();
        super.onDetachedFromWindow();
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setAllowParentInterceptOnEdge(boolean z11) {
        this.f17638a.setAllowParentInterceptOnEdge(z11);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setMaxScale(float f11) {
        this.f17638a.setMaxScale(f11);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setMidScale(float f11) {
        this.f17638a.setMidScale(f11);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setMinScale(float f11) {
        this.f17638a.setMinScale(f11);
    }

    @Override // android.view.View, com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17638a.setOnLongClickListener(onLongClickListener);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setOnMatrixChangeListener(ViewOnTouchListenerC5974b.e eVar) {
        this.f17638a.setOnMatrixChangeListener(eVar);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setOnPhotoTapListener(ViewOnTouchListenerC5974b.f fVar) {
        this.f17638a.setOnPhotoTapListener(fVar);
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setOnViewTapListener(ViewOnTouchListenerC5974b.g gVar) {
        this.f17638a.setOnViewTapListener(gVar);
    }

    @Override // android.widget.ImageView, com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setScaleType(ImageView.ScaleType scaleType) {
        ViewOnTouchListenerC5974b viewOnTouchListenerC5974b = this.f17638a;
        if (viewOnTouchListenerC5974b != null) {
            viewOnTouchListenerC5974b.setScaleType(scaleType);
        } else {
            this.f17639b = scaleType;
        }
    }

    @Override // com.chaoxing.aivoiceui.image.photoview.InterfaceC5973a
    public void setZoomable(boolean z11) {
        this.f17638a.setZoomable(z11);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.f17638a = new ViewOnTouchListenerC5974b(this);
        ImageView.ScaleType scaleType = this.f17639b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f17639b = null;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        ViewOnTouchListenerC5974b viewOnTouchListenerC5974b = this.f17638a;
        if (viewOnTouchListenerC5974b != null) {
            viewOnTouchListenerC5974b.m20483z();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        super.setImageResource(i11);
        ViewOnTouchListenerC5974b viewOnTouchListenerC5974b = this.f17638a;
        if (viewOnTouchListenerC5974b != null) {
            viewOnTouchListenerC5974b.m20483z();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ViewOnTouchListenerC5974b viewOnTouchListenerC5974b = this.f17638a;
        if (viewOnTouchListenerC5974b != null) {
            viewOnTouchListenerC5974b.m20483z();
        }
    }
}
