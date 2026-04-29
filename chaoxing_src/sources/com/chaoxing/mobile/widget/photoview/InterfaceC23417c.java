package com.chaoxing.mobile.widget.photoview;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.mobile.widget.photoview.ViewOnTouchListenerC23418d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.photoview.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC23417c {

    /* renamed from: k0 */
    public static final float f86630k0 = 3.0f;

    /* renamed from: l0 */
    public static final float f86631l0 = 1.75f;

    /* renamed from: m0 */
    public static final float f86632m0 = 1.0f;

    /* renamed from: n0 */
    public static final int f86633n0 = 200;

    /* renamed from: d */
    boolean mo93964d();

    /* renamed from: e */
    void mo93965e(float scale, float focalX, float focalY, boolean animate);

    /* renamed from: f */
    void mo93966f(float scale, boolean animate);

    /* renamed from: g */
    boolean mo93967g(Matrix finalMatrix);

    Matrix getDisplayMatrix();

    RectF getDisplayRect();

    InterfaceC23417c getIPhotoViewImplementation();

    @Deprecated
    float getMaxScale();

    float getMaximumScale();

    float getMediumScale();

    @Deprecated
    float getMidScale();

    @Deprecated
    float getMinScale();

    float getMinimumScale();

    ViewOnTouchListenerC23418d.f getOnPhotoTapListener();

    ViewOnTouchListenerC23418d.g getOnViewTapListener();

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

    void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener newOnDoubleTapListener);

    void setOnLongClickListener(View.OnLongClickListener listener);

    void setOnMatrixChangeListener(ViewOnTouchListenerC23418d.e listener);

    void setOnPhotoTapListener(ViewOnTouchListenerC23418d.f listener);

    void setOnViewTapListener(ViewOnTouchListenerC23418d.g listener);

    void setPhotoViewRotation(float rotationDegree);

    void setRotationBy(float rotationDegree);

    void setRotationTo(float rotationDegree);

    void setScale(float scale);

    void setScaleType(ImageView.ScaleType scaleType);

    void setZoomTransitionDuration(int milliseconds);

    void setZoomable(boolean zoomable);
}
