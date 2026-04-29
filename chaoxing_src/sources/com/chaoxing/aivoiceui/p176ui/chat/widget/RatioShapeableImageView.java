package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import com.google.android.material.imageview.ShapeableImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RatioShapeableImageView extends ShapeableImageView {

    /* renamed from: a */
    public float f16801a;

    public RatioShapeableImageView(Context context) {
        super(context);
        this.f16801a = -1.0f;
    }

    public void onMeasure(int i9, int i10) {
        if (this.f16801a > 0.0f) {
            i10 = View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i9) / this.f16801a), BasicMeasure.EXACTLY);
        }
        super.onMeasure(i9, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRatio(float f10) {
        this.f16801a = f10;
        requestLayout();
    }

    public RatioShapeableImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16801a = -1.0f;
    }

    public RatioShapeableImageView(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16801a = -1.0f;
    }
}
