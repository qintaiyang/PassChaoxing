package com.chaoxing.mobile.widget;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.mobile.widget.ViewOnTouchListenerC23405f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC23403d {
    /* renamed from: d */
    boolean mo93799d();

    /* renamed from: e */
    void mo93800e(float scale, float focalX, float focalY, boolean animate);

    /* renamed from: f */
    void mo93801f(float scale, boolean animate);

    /* renamed from: g */
    boolean mo93802g(Matrix finalMatrix);

    Matrix getDisplayMatrix();

    RectF getDisplayRect();

    @Deprecated
    float getMaxScale();

    float getMaximumScale();

    float getMediumScale();

    @Deprecated
    float getMidScale();

    @Deprecated
    float getMinScale();

    float getMinimumScale();

    ViewOnTouchListenerC23405f.f getOnPhotoTapListener();

    ViewOnTouchListenerC23405f.g getOnViewTapListener();

    float getScale();

    ImageView.ScaleType getScaleType();

    Bitmap getVisibleRectangleBitmap();

    void setAllowParentInterceptOnEdge(boolean allow);

    @Deprecated
    void setMaxScale(float maxScale);

    void setMaximumScale(float maximumScale);

    void setMediumScale(float mediumScale);

    @Deprecated
    void setMidScale(float midScale);

    @Deprecated
    void setMinScale(float minScale);

    void setMinimumScale(float minimumScale);

    void setOnLongClickListener(View.OnLongClickListener listener);

    void setOnMatrixChangeListener(ViewOnTouchListenerC23405f.e listener);

    void setOnPhotoTapListener(ViewOnTouchListenerC23405f.f listener);

    void setOnViewTapListener(ViewOnTouchListenerC23405f.g listener);

    void setPhotoViewRotation(float rotationDegree);

    void setScale(float scale);

    void setScaleType(ImageView.ScaleType scaleType);

    void setZoomable(boolean zoomable);
}
