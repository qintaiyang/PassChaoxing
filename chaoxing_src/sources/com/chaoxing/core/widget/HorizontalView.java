package com.chaoxing.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class HorizontalView extends AbsAdapterView<Adapter> {
    public HorizontalView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public HorizontalView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public HorizontalView(Context context) {
        super(context);
    }

    @Override // com.chaoxing.core.widget.AbsAdapterView
    /* renamed from: d */
    public void mo24783d() {
        int childCount;
        if (getItemCount() != 0 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(0);
            int paddingLeft = (this.f21042d / 2) + getPaddingLeft();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i11 = paddingLeft + measuredWidth;
            childAt.layout(paddingLeft, 0, i11, measuredHeight);
            for (int i12 = 1; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                int i13 = this.f21041c + this.f21042d + i11;
                i11 = i13 + measuredWidth;
                childAt2.layout(i13, 0, i11, measuredHeight);
            }
        }
    }

    @Override // com.chaoxing.core.widget.AbsAdapterView
    /* renamed from: e */
    public void mo24784e(int widthMeasureSpec, int heightMeasureSpec) {
        int itemCount = getItemCount();
        if (itemCount > 0) {
            int mode = View.MeasureSpec.getMode(widthMeasureSpec);
            int i11 = this.f21044f;
            if (itemCount > i11) {
                itemCount = i11;
            }
            for (int i12 = 0; i12 < itemCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt == null) {
                    View view = this.f21039a.getView(i12, null, this);
                    measureChild(view, this.f21043e | mode, heightMeasureSpec);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = generateDefaultLayoutParams();
                        view.setLayoutParams(layoutParams);
                    }
                    addViewInLayout(view, i12, layoutParams, true);
                } else {
                    View view2 = this.f21039a.getView(i12, childAt, this);
                    if (view2 != childAt) {
                        removeDetachedView(childAt, false);
                        removeViewInLayout(childAt);
                        measureChild(childAt, this.f21043e | mode, heightMeasureSpec);
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        if (layoutParams2 == null) {
                            layoutParams2 = generateDefaultLayoutParams();
                            view2.setLayoutParams(layoutParams2);
                        }
                        addViewInLayout(view2, i12, layoutParams2, true);
                    } else {
                        measureChild(childAt, this.f21043e | mode, heightMeasureSpec);
                    }
                }
            }
        }
    }
}
