package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FlexboxItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: c */
    public static final int f100823c = 1;

    /* renamed from: d */
    public static final int f100824d = 2;

    /* renamed from: e */
    public static final int f100825e = 3;

    /* renamed from: f */
    public static final int[] f100826f = {android.R.attr.listDivider};

    /* renamed from: a */
    public Drawable f100827a;

    /* renamed from: b */
    public int f100828b;

    /* renamed from: d */
    public final boolean m107400d() {
        return (this.f100828b & 1) > 0;
    }

    /* renamed from: e */
    public final boolean m107401e() {
        return (this.f100828b & 2) > 0;
    }

    public void setDrawable(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.f100827a = drawable;
    }

    public void setOrientation(int orientation) {
        this.f100828b = orientation;
    }

    public FlexboxItemDecoration(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f100826f);
        this.f100827a = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        setOrientation(3);
    }

    /* renamed from: a */
    public final void m107397a(Canvas canvas, RecyclerView parent) {
        int top2;
        int intrinsicHeight;
        int left;
        int right;
        int i11;
        int iMin;
        int left2;
        if (m107400d()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) parent.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left3 = parent.getLeft() - parent.getPaddingLeft();
            int right2 = parent.getRight() + parent.getPaddingRight();
            int childCount = parent.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = parent.getChildAt(i12);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    intrinsicHeight = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    top2 = this.f100827a.getIntrinsicHeight() + intrinsicHeight;
                } else {
                    top2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    intrinsicHeight = top2 - this.f100827a.getIntrinsicHeight();
                }
                if (flexboxLayoutManager.mo107417m()) {
                    if (flexboxLayoutManager.isLayoutRtl()) {
                        iMin = Math.min(childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + this.f100827a.getIntrinsicWidth(), right2);
                        left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                        this.f100827a.setBounds(left2, intrinsicHeight, iMin, top2);
                        this.f100827a.draw(canvas);
                    } else {
                        left = Math.max((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f100827a.getIntrinsicWidth(), left3);
                        right = childAt.getRight();
                        i11 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    }
                } else {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    right = childAt.getRight();
                    i11 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                }
                int i13 = left;
                iMin = right + i11;
                left2 = i13;
                this.f100827a.setBounds(left2, intrinsicHeight, iMin, top2);
                this.f100827a.draw(canvas);
            }
        }
    }

    /* renamed from: b */
    public final void m107398b(Canvas canvas, RecyclerView parent) {
        int left;
        int intrinsicWidth;
        int iMax;
        int bottom;
        int i11;
        int i12;
        if (m107401e()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) parent.getLayoutManager();
            int top2 = parent.getTop() - parent.getPaddingTop();
            int bottom2 = parent.getBottom() + parent.getPaddingBottom();
            int childCount = parent.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = parent.getChildAt(i13);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexboxLayoutManager.isLayoutRtl()) {
                    intrinsicWidth = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    left = this.f100827a.getIntrinsicWidth() + intrinsicWidth;
                } else {
                    left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    intrinsicWidth = left - this.f100827a.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.mo107417m()) {
                    iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    bottom = childAt.getBottom();
                    i11 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else if (flexDirection == 3) {
                    int iMin = Math.min(childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.f100827a.getIntrinsicHeight(), bottom2);
                    iMax = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i12 = iMin;
                    this.f100827a.setBounds(intrinsicWidth, iMax, left, i12);
                    this.f100827a.draw(canvas);
                } else {
                    iMax = Math.max((childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f100827a.getIntrinsicHeight(), top2);
                    bottom = childAt.getBottom();
                    i11 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                i12 = bottom + i11;
                this.f100827a.setBounds(intrinsicWidth, iMax, left, i12);
                this.f100827a.draw(canvas);
            }
        }
    }

    /* renamed from: c */
    public final boolean m107399c(int position, List<C26197f> flexLines, FlexboxLayoutManager layoutManager) {
        int iM107449J = layoutManager.m107449J(position);
        if ((iM107449J != -1 && iM107449J < layoutManager.getFlexLinesInternal().size() && layoutManager.getFlexLinesInternal().get(iM107449J).f100939o == position) || position == 0) {
            return true;
        }
        if (flexLines.size() != 0 && flexLines.get(flexLines.size() - 1).f100940p == position - 1) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final void m107402f(Rect outRect, int position, FlexboxLayoutManager layoutManager, List<C26197f> flexLines) {
        if (flexLines.size() != 0 && layoutManager.m107449J(position) != 0) {
            if (layoutManager.mo107417m()) {
                if (!m107400d()) {
                    outRect.top = 0;
                    outRect.bottom = 0;
                    return;
                } else {
                    outRect.top = this.f100827a.getIntrinsicHeight();
                    outRect.bottom = 0;
                    return;
                }
            }
            if (!m107401e()) {
                return;
            }
            if (layoutManager.isLayoutRtl()) {
                outRect.right = this.f100827a.getIntrinsicWidth();
                outRect.left = 0;
            } else {
                outRect.left = this.f100827a.getIntrinsicWidth();
                outRect.right = 0;
            }
        }
    }

    /* renamed from: g */
    public final void m107403g(Rect outRect, int position, FlexboxLayoutManager layoutManager, List<C26197f> flexLines, int flexDirection) {
        if (m107399c(position, flexLines, layoutManager)) {
            return;
        }
        if (layoutManager.mo107417m()) {
            if (!m107401e()) {
                outRect.left = 0;
                outRect.right = 0;
                return;
            } else if (layoutManager.isLayoutRtl()) {
                outRect.right = this.f100827a.getIntrinsicWidth();
                outRect.left = 0;
                return;
            } else {
                outRect.left = this.f100827a.getIntrinsicWidth();
                outRect.right = 0;
                return;
            }
        }
        if (!m107400d()) {
            outRect.top = 0;
            outRect.bottom = 0;
        } else if (flexDirection == 3) {
            outRect.bottom = this.f100827a.getIntrinsicHeight();
            outRect.top = 0;
        } else {
            outRect.top = this.f100827a.getIntrinsicHeight();
            outRect.bottom = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, RecyclerView parent, @NonNull RecyclerView.State state) {
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            return;
        }
        if (!m107400d() && !m107401e()) {
            outRect.set(0, 0, 0, 0);
            return;
        }
        FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) parent.getLayoutManager();
        List<C26197f> flexLines = flexboxLayoutManager.getFlexLines();
        m107403g(outRect, childAdapterPosition, flexboxLayoutManager, flexLines, flexboxLayoutManager.getFlexDirection());
        m107402f(outRect, childAdapterPosition, flexboxLayoutManager, flexLines);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        m107397a(canvas, parent);
        m107398b(canvas, parent);
    }
}
