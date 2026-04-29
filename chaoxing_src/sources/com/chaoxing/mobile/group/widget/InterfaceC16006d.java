package com.chaoxing.mobile.group.widget;

import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.mobile.group.widget.ViewOnTouchListenerC16009g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.widget.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC16006d {
    /* renamed from: d */
    boolean mo61844d();

    /* renamed from: e */
    void mo61845e(float scale, float focalX, float focalY);

    RectF getDisplayRect();

    float getMaxScale();

    float getMidScale();

    float getMinScale();

    float getScale();

    ImageView.ScaleType getScaleType();

    void setAllowParentInterceptOnEdge(boolean allow);

    void setMaxScale(float maxScale);

    void setMidScale(float midScale);

    void setMinScale(float minScale);

    void setOnLongClickListener(View.OnLongClickListener listener);

    void setOnMatrixChangeListener(ViewOnTouchListenerC16009g.e listener);

    void setOnPhotoTapListener(ViewOnTouchListenerC16009g.f listener);

    void setOnViewTapListener(ViewOnTouchListenerC16009g.g listener);

    void setScaleType(ImageView.ScaleType scaleType);

    void setZoomable(boolean zoomable);
}
