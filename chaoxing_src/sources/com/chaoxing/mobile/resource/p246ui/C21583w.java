package com.chaoxing.mobile.resource.p246ui;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.ui.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21583w extends Animation {

    /* renamed from: a */
    public final float f79436a;

    /* renamed from: b */
    public final float f79437b;

    /* renamed from: c */
    public final float f79438c;

    /* renamed from: d */
    public final float f79439d;

    /* renamed from: e */
    public final float f79440e;

    /* renamed from: f */
    public final boolean f79441f;

    /* renamed from: g */
    public Camera f79442g;

    @Override // android.view.animation.Animation
    public void applyTransformation(float interpolatedTime, Transformation t11) {
        float f11 = this.f79436a;
        float f12 = f11 + ((this.f79437b - f11) * interpolatedTime);
        float f13 = this.f79438c;
        float f14 = this.f79439d;
        Camera camera = this.f79442g;
        Matrix matrix = t11.getMatrix();
        camera.save();
        if (this.f79441f) {
            camera.translate(0.0f, 0.0f, this.f79440e * interpolatedTime);
        } else {
            camera.translate(0.0f, 0.0f, this.f79440e * (1.0f - interpolatedTime));
        }
        camera.rotateY(f12);
        camera.getMatrix(matrix);
        camera.restore();
        matrix.preTranslate(-f13, -f14);
        matrix.postTranslate(f13, f14);
    }

    public C21583w(float fromDegrees, float toDegrees, float centerX, float centerY, float depthZ, boolean reverse) {
        this.f79436a = fromDegrees;
        this.f79437b = toDegrees;
        this.f79438c = centerX;
        this.f79439d = centerY;
        this.f79440e = depthZ;
        this.f79441f = reverse;
    }

    @Override // android.view.animation.Animation
    public void initialize(int width, int height, int parentWidth, int parentHeight) {
        super.initialize(width, height, parentWidth, parentHeight);
        this.f79442g = new Camera();
    }
}
