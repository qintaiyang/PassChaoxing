package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OffsetLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    public final Map<Integer, Integer> f74233a;

    public OffsetLinearLayoutManager(Context context) {
        super(context);
        this.f74233a = new HashMap();
    }

    public OffsetLinearLayoutManager(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
        this.f74233a = new HashMap();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        int iIntValue;
        C6335d.m22919d().mo22905d("ShareDynamicNote", "----computeVerticalScrollOffset----");
        if (getChildCount() == 0) {
            return 0;
        }
        try {
            int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
            View viewFindViewByPosition = findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                int i11 = -((int) viewFindViewByPosition.getY());
                for (int i12 = 0; i12 < iFindFirstVisibleItemPosition; i12++) {
                    if (this.f74233a.get(Integer.valueOf(i12)) == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = this.f74233a.get(Integer.valueOf(i12)).intValue();
                    }
                    i11 += iIntValue;
                }
                return i11;
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        int childCount = getChildCount();
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null) {
                this.f74233a.put(Integer.valueOf(i11 + iFindFirstVisibleItemPosition), Integer.valueOf(childAt.getHeight()));
            }
        }
    }

    public OffsetLinearLayoutManager(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.f74233a = new HashMap();
    }
}
