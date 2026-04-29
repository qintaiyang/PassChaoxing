package com.chaoxing.gallery.album.widget.photoview;

import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.gallery.album.widget.photoview.ViewOnTouchListenerC7476b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.gallery.album.widget.photoview.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC7475a {
    /* renamed from: d */
    boolean mo27792d();

    /* renamed from: e */
    void mo27793e(float f11, float f12, float f13);

    RectF getDisplayRect();

    float getMaxScale();

    float getMidScale();

    float getMinScale();

    float getScale();

    ImageView.ScaleType getScaleType();

    void setAllowParentInterceptOnEdge(boolean z11);

    void setMaxScale(float f11);

    void setMidScale(float f11);

    void setMinScale(float f11);

    void setOnLongClickListener(View.OnLongClickListener onLongClickListener);

    void setOnMatrixChangeListener(ViewOnTouchListenerC7476b.e eVar);

    void setOnPhotoTapListener(ViewOnTouchListenerC7476b.f fVar);

    void setOnViewTapListener(ViewOnTouchListenerC7476b.g gVar);

    void setScaleType(ImageView.ScaleType scaleType);

    void setZoomable(boolean z11);
}
