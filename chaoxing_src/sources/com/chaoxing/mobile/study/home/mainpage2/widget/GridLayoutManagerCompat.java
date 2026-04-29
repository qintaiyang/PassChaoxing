package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;
import p1162zn.InterfaceC41961a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GridLayoutManagerCompat extends GridLayoutManager implements InterfaceC41961a {

    /* renamed from: c */
    public static final int f83330c = 50;

    /* renamed from: a */
    public Map<Integer, Integer> f83331a;

    /* renamed from: b */
    public int f83332b;

    public GridLayoutManagerCompat(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.f83331a = new HashMap();
        this.f83332b = 50;
    }

    @Override // p1162zn.InterfaceC41961a
    /* renamed from: l */
    public Map<Integer, Integer> mo90272l() {
        return null;
    }

    @Override // p1162zn.InterfaceC41961a
    /* renamed from: e */
    public void mo90270e(Map<Integer, Integer> data) {
        if (data != null) {
            this.f83331a = new HashMap(data);
        }
    }

    /* renamed from: n */
    public void m90273n(int offsetCount) {
        this.f83332b = offsetCount;
    }

    @Override // p1162zn.InterfaceC41961a
    /* renamed from: i */
    public boolean mo90271i(int limit) {
        int iIntValue;
        if (getChildCount() == 0) {
            return false;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition >= this.f83332b) {
            return true;
        }
        try {
            View viewFindViewByPosition = findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                int i11 = -viewFindViewByPosition.getTop();
                for (int i12 = 0; i12 < iFindFirstVisibleItemPosition; i12++) {
                    Integer num = this.f83331a.get(Integer.valueOf(i12));
                    if (num == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = num.intValue();
                    }
                    i11 += iIntValue;
                }
                if (i11 >= limit) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        int height;
        super.onLayoutCompleted(state);
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 50) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt != null && (childAt.getLayoutParams() instanceof GridLayoutManager.LayoutParams)) {
                    int spanIndex = ((GridLayoutManager.LayoutParams) childAt.getLayoutParams()).getSpanIndex();
                    Map<Integer, Integer> map = this.f83331a;
                    Integer numValueOf = Integer.valueOf(iFindFirstVisibleItemPosition);
                    if (spanIndex == 0) {
                        height = childAt.getHeight();
                    } else {
                        height = 0;
                    }
                    map.put(numValueOf, Integer.valueOf(height));
                }
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public GridLayoutManagerCompat(Context context, int spanCount) {
        super(context, spanCount);
        this.f83331a = new HashMap();
        this.f83332b = 50;
    }

    public GridLayoutManagerCompat(Context context, int spanCount, int orientation, boolean reverseLayout) {
        super(context, spanCount, orientation, reverseLayout);
        this.f83331a = new HashMap();
        this.f83332b = 50;
    }
}
