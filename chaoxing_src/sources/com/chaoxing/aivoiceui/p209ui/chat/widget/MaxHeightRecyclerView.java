package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.chaoxing.aivoiceui.C5947R;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MaxHeightRecyclerView extends SwipeRecyclerView {

    /* renamed from: C */
    public int f18527C;

    public MaxHeightRecyclerView(Context context) {
        this(context, null);
    }

    public MaxHeightRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setMaxHeight(int i11) {
        this.f18527C = i11;
        requestLayout();
    }

    public MaxHeightRecyclerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5947R.styleable.cxai_MaxHeightRecyclerView);
            this.f18527C = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5947R.styleable.cxai_MaxHeightRecyclerView_rv_max_height, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f18527C > 0 && getMeasuredHeight() > this.f18527C) {
            setMeasuredDimension(getMeasuredWidth(), this.f18527C);
        }
    }
}
