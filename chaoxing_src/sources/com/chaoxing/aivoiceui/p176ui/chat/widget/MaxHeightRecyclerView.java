package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.chaoxing.aivoiceui.C5421R;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MaxHeightRecyclerView extends SwipeRecyclerView {

    /* renamed from: C */
    public int f16800C;

    public MaxHeightRecyclerView(Context context) {
        this(context, null);
    }

    public MaxHeightRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMaxHeight(int i9) {
        this.f16800C = i9;
        requestLayout();
    }

    public MaxHeightRecyclerView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5421R.styleable.cxai_MaxHeightRecyclerView);
            this.f16800C = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5421R.styleable.cxai_MaxHeightRecyclerView_rv_max_height, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int i9, int i10) {
        super/*androidx.recyclerview.widget.RecyclerView*/.onMeasure(i9, i10);
        if (this.f16800C > 0 && getMeasuredHeight() > this.f16800C) {
            setMeasuredDimension(getMeasuredWidth(), this.f16800C);
        }
    }
}
