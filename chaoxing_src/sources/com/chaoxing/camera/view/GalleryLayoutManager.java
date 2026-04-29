package com.chaoxing.camera.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GalleryLayoutManager extends LinearLayoutManager {
    private static final String TAG = "GalleryLayoutManager";
    private float OVERLYING_RATIO;
    private Map<Integer, Boolean> mChildHasAttached;
    private int mChildHeight;
    private int mChildIntervalWidth;
    private Map<Integer, Rect> mChildPositionRects;
    private int mChildWidth;
    private int mScrollDistanceX;
    private int mStartX;

    public GalleryLayoutManager(Context context) {
        super(context);
        this.mChildPositionRects = new HashMap();
        this.mChildHasAttached = new HashMap();
        this.OVERLYING_RATIO = 0.2f;
        this.mScrollDistanceX = 0;
    }

    private Rect getVisibleArea() {
        return new Rect(getPaddingLeft() + this.mScrollDistanceX, getPaddingTop(), (getWidth() - getPaddingRight()) + this.mScrollDistanceX, getHeight() - getPaddingBottom());
    }

    private void insertView(int i11, Rect rect, RecyclerView.Recycler recycler, boolean z11) {
        Rect rect2 = this.mChildPositionRects.get(Integer.valueOf(i11));
        if (rect2 == null || !Rect.intersects(rect, rect2) || this.mChildHasAttached.get(Integer.valueOf(i11)).booleanValue()) {
            return;
        }
        View viewForPosition = recycler.getViewForPosition(i11);
        if (z11) {
            addView(viewForPosition, 0);
        } else {
            addView(viewForPosition);
        }
        measureChildWithMargins(viewForPosition, 0, 0);
        int i12 = rect2.left;
        int i13 = this.mScrollDistanceX;
        layoutDecoratedWithMargins(viewForPosition, i12 - i13, rect2.top, rect2.right - i13, rect2.bottom);
        this.mChildHasAttached.put(Integer.valueOf(i11), Boolean.TRUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public int getCenterVisiblePosition() {
        int i11 = this.mScrollDistanceX;
        int i12 = this.mChildIntervalWidth;
        int i13 = i11 / i12;
        return i11 % i12 > i12 / 2 ? i13 + 1 : i13;
    }

    private int getHorizontalSpace() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public int getFirstVisiblePosition() {
        if (getChildCount() < 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getItemCount() == 0) {
            detachAndScrapAttachedViews(recycler);
            return;
        }
        this.mChildHasAttached.clear();
        this.mChildPositionRects.clear();
        detachAndScrapAttachedViews(recycler);
        if (this.mChildIntervalWidth <= 0) {
            View viewForPosition = recycler.getViewForPosition(0);
            measureChildWithMargins(viewForPosition, 0, 0);
            this.mChildWidth = getDecoratedMeasuredWidth(viewForPosition);
            this.mChildHeight = getDecoratedMeasuredHeight(viewForPosition);
            this.mChildIntervalWidth = (int) (this.mChildWidth * this.OVERLYING_RATIO);
        }
        this.mStartX = (getWidth() / 2) - (this.mChildWidth / 2);
        int i11 = 0;
        for (int i12 = 0; i12 < getItemCount(); i12++) {
            int i13 = this.mStartX;
            this.mChildPositionRects.put(Integer.valueOf(i12), new Rect(i11 + i13, 0, this.mChildWidth + i11 + i13, this.mChildHeight));
            this.mChildHasAttached.put(Integer.valueOf(i12), Boolean.FALSE);
            i11 += this.mChildIntervalWidth;
        }
        int horizontalSpace = getHorizontalSpace() / this.mChildIntervalWidth;
        Rect visibleArea = getVisibleArea();
        for (int i14 = 0; i14 < horizontalSpace; i14++) {
            insertView(i14, visibleArea, recycler, false);
            Log.d(TAG, "the i =" + i14 + " visible count = " + horizontalSpace + ",rect left = " + visibleArea.left);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() <= 0) {
            return i11;
        }
        int i12 = this.mScrollDistanceX;
        if (i12 + i11 < 0) {
            Log.d(TAG, "到达左边缘");
            i11 = -this.mScrollDistanceX;
        } else if (i12 + i11 > (getItemCount() - 1) * this.mChildIntervalWidth) {
            Log.d(TAG, "到达右边缘");
            i11 = ((getItemCount() - 1) * this.mChildIntervalWidth) - this.mScrollDistanceX;
        }
        this.mScrollDistanceX += i11;
        Rect visibleArea = getVisibleArea();
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            Rect rect = this.mChildPositionRects.get(Integer.valueOf(position));
            if (!Rect.intersects(rect, visibleArea)) {
                removeAndRecycleView(childAt, recycler);
                this.mChildHasAttached.put(Integer.valueOf(position), Boolean.FALSE);
                Log.d(TAG, "移除视图 位置：" + position);
            } else {
                int i13 = rect.left;
                int i14 = this.mScrollDistanceX;
                layoutDecoratedWithMargins(childAt, i13 - i14, rect.top, rect.right - i14, rect.bottom);
                this.mChildHasAttached.put(Integer.valueOf(position), Boolean.TRUE);
                Log.d(TAG, "放置视图 位置：" + position);
            }
        }
        View childAt2 = getChildAt(0);
        View childAt3 = getChildAt(getChildCount() - 1);
        if (i11 >= 0) {
            for (int position2 = getPosition(childAt2); position2 < getItemCount(); position2++) {
                insertView(position2, visibleArea, recycler, false);
            }
        } else {
            for (int position3 = getPosition(childAt3); position3 >= 0; position3--) {
                insertView(position3, visibleArea, recycler, true);
            }
        }
        return i11;
    }

    public GalleryLayoutManager(Context context, int i11, boolean z11) {
        super(context, i11, z11);
        this.mChildPositionRects = new HashMap();
        this.mChildHasAttached = new HashMap();
        this.OVERLYING_RATIO = 0.2f;
        this.mScrollDistanceX = 0;
    }

    public GalleryLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.mChildPositionRects = new HashMap();
        this.mChildHasAttached = new HashMap();
        this.OVERLYING_RATIO = 0.2f;
        this.mScrollDistanceX = 0;
    }
}
