package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.material.imageview.ShapeableImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RatioShapeableImageView extends ShapeableImageView {

    /* renamed from: a */
    public float f18528a;

    public RatioShapeableImageView(Context context) {
        super(context);
        this.f18528a = -1.0f;
    }

    @Override // com.google.android.material.imageview.ShapeableImageView, android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f18528a > 0.0f) {
            i12 = View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i11) / this.f18528a), 1073741824);
        }
        super.onMeasure(i11, i12);
    }

    public void setRatio(float f11) {
        this.f18528a = f11;
        requestLayout();
    }

    public RatioShapeableImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18528a = -1.0f;
    }

    public RatioShapeableImageView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18528a = -1.0f;
    }
}
