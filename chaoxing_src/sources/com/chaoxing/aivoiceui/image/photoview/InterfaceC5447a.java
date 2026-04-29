package com.chaoxing.aivoiceui.image.photoview;

import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.aivoiceui.image.photoview.ViewOnTouchListenerC5448b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.photoview.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5447a {
    /* renamed from: d */
    boolean mo17198d();

    /* renamed from: e */
    void mo17199e(float f10, float f11, float f12);

    RectF getDisplayRect();

    float getMaxScale();

    float getMidScale();

    float getMinScale();

    float getScale();

    ImageView.ScaleType getScaleType();

    void setAllowParentInterceptOnEdge(boolean z9);

    void setMaxScale(float f10);

    void setMidScale(float f10);

    void setMinScale(float f10);

    void setOnLongClickListener(View.OnLongClickListener onLongClickListener);

    void setOnMatrixChangeListener(ViewOnTouchListenerC5448b.e eVar);

    void setOnPhotoTapListener(ViewOnTouchListenerC5448b.f fVar);

    void setOnViewTapListener(ViewOnTouchListenerC5448b.g gVar);

    void setScaleType(ImageView.ScaleType scaleType);

    void setZoomable(boolean z9);
}
