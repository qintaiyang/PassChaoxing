package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.Map;
import p1162zn.InterfaceC41961a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LinearLayoutManagerCompat extends LinearLayoutManager implements InterfaceC41961a {

    /* renamed from: c */
    public static final int f83333c = 40;

    /* renamed from: a */
    public Map<Integer, Integer> f83334a;

    /* renamed from: b */
    public int f83335b;

    public LinearLayoutManagerCompat(Context context) {
        super(context);
        this.f83334a = new HashMap();
        this.f83335b = 40;
    }

    @Override // p1162zn.InterfaceC41961a
    /* renamed from: e */
    public void mo90270e(Map<Integer, Integer> data) {
        if (data != null) {
            this.f83334a = new HashMap(data);
        }
    }

    @Override // p1162zn.InterfaceC41961a
    /* renamed from: l */
    public Map<Integer, Integer> mo90272l() {
        return this.f83334a;
    }

    /* renamed from: n */
    public void m90274n(int offsetCount) {
        this.f83335b = offsetCount;
    }

    @Override // p1162zn.InterfaceC41961a
    /* renamed from: i */
    public boolean mo90271i(int limit) {
        int iIntValue;
        if (getChildCount() == 0) {
            return false;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition >= this.f83335b) {
            return true;
        }
        try {
            View viewFindViewByPosition = findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                int i11 = -viewFindViewByPosition.getTop();
                for (int i12 = 0; i12 < iFindFirstVisibleItemPosition; i12++) {
                    Integer num = this.f83334a.get(Integer.valueOf(i12));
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 40) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt != null) {
                    this.f83334a.put(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(childAt.getHeight()));
                }
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public LinearLayoutManagerCompat(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
        this.f83334a = new HashMap();
        this.f83335b = 40;
    }

    public LinearLayoutManagerCompat(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.f83334a = new HashMap();
        this.f83335b = 40;
    }
}
