package com.chaoxing.android.scan;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;
import ba.C2934b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AutoFitSurfaceView extends SurfaceView {

    /* renamed from: a */
    public float f19889a;

    public AutoFitSurfaceView(Context context) {
        super(context);
        this.f19889a = 0.0f;
    }

    /* renamed from: a */
    public void m23439a(int i11, int i12) {
        if (i11 > 0 && i12 > 0) {
            this.f19889a = i11 / i12;
            getHolder().setFixedSize(i11, i12);
            requestLayout();
        }
        C2934b.m4126j().m4162i(C6475c.f19994a).m4159f("setAspectRatio: " + i11 + "x" + i12);
    }

    public AutoFitSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19889a = 0.0f;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        float f11 = this.f19889a;
        if (f11 == 0.0f) {
            setMeasuredDimension(size, size2);
        } else {
            if (size <= size2) {
                f11 = 1.0f / f11;
            }
            float f12 = size;
            float f13 = size2 * f11;
            if (f12 < f13) {
                size = Math.round(f13);
            } else {
                size2 = Math.round(f12 / f11);
            }
            setMeasuredDimension(size, size2);
        }
        C2934b.m4126j().m4162i(C6475c.f19994a).m4159f("onMeasure: " + getMeasuredWidth() + "x" + getMeasuredHeight());
    }

    public AutoFitSurfaceView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f19889a = 0.0f;
    }

    public AutoFitSurfaceView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f19889a = 0.0f;
    }
}
