package com.chaoxing.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GridView extends AbsAdapterView<Adapter> {

    /* renamed from: t */
    public int f21151t;

    /* renamed from: u */
    public int f21152u;

    /* renamed from: v */
    public int f21153v;

    /* renamed from: w */
    public int f21154w;

    public GridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.GridView, defStyle, 0);
        this.f21151t = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C25727R.styleable.GridView_verticalSpacing, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.chaoxing.core.widget.AbsAdapterView
    /* renamed from: d */
    public void mo24783d() {
        super.mo24783d();
        if (getItemCount() != 0) {
            int childCount = getChildCount();
            int paddingTop = getPaddingTop();
            int i11 = 0;
            for (int i12 = 0; i12 < this.f21152u && i11 < childCount; i12++) {
                View childAt = getChildAt(i11);
                int paddingLeft = (this.f21042d / 2) + getPaddingLeft();
                childAt.layout(paddingLeft, paddingTop, this.f21154w + paddingLeft, this.f21153v + paddingTop);
                int i13 = paddingLeft + this.f21154w;
                i11++;
                for (int i14 = 1; i14 < this.f21044f && i11 < childCount; i14++) {
                    View childAt2 = getChildAt(i11);
                    int i15 = i13 + this.f21041c + this.f21042d;
                    childAt2.layout(i15, paddingTop, this.f21154w + i15, this.f21153v + paddingTop);
                    i13 = i15 + this.f21154w;
                    i11++;
                }
                paddingTop += this.f21153v + this.f21151t;
            }
        }
    }

    @Override // com.chaoxing.core.widget.AbsAdapterView
    /* renamed from: e */
    public void mo24784e(int widthMeasureSpec, int heightMeasureSpec) {
        int itemCount = getItemCount();
        if (this.f21044f > 0 && itemCount > 0) {
            int mode = View.MeasureSpec.getMode(widthMeasureSpec);
            int i11 = this.f21044f;
            int i12 = itemCount / i11;
            this.f21152u = i12;
            if (itemCount % i11 > 0) {
                this.f21152u = i12 + 1;
            }
            for (int i13 = 0; i13 < itemCount; i13++) {
                View childAt = getChildAt(i13);
                if (childAt == null) {
                    View view = this.f21039a.getView(i13, null, this);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = generateDefaultLayoutParams();
                        view.setLayoutParams(layoutParams);
                    }
                    measureChild(view, this.f21043e | mode, heightMeasureSpec);
                    addViewInLayout(view, i13, layoutParams, true);
                } else {
                    View view2 = this.f21039a.getView(i13, childAt, this);
                    if (view2 != childAt) {
                        removeDetachedView(childAt, false);
                        removeViewInLayout(childAt);
                        measureChild(childAt, this.f21043e | mode, heightMeasureSpec);
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        if (layoutParams2 == null) {
                            layoutParams2 = generateDefaultLayoutParams();
                            view2.setLayoutParams(layoutParams2);
                        }
                        addViewInLayout(view2, i13, layoutParams2, true);
                    } else {
                        measureChild(childAt, this.f21043e | mode, heightMeasureSpec);
                    }
                }
            }
            View childAt2 = getChildAt(0);
            if (childAt2 != null) {
                this.f21153v = childAt2.getMeasuredHeight();
                this.f21154w = childAt2.getMeasuredWidth();
                int i14 = this.f21153v;
                int i15 = this.f21152u;
                this.f21045g = (i14 * i15) + (this.f21151t * (i15 - 1)) + getPaddingTop() + getPaddingBottom();
                this.f21042d += this.f21043e - this.f21154w;
            }
        }
    }

    public GridView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public GridView(Context context) {
        super(context);
    }
}
