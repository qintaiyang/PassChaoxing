package com.fanzhou.refresh.extras;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.fanzhou.C25727R;
import com.fanzhou.refresh.PullToRefreshBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PullToRefreshViewPager extends PullToRefreshBase<ViewPager> {
    public PullToRefreshViewPager(Context context) {
        super(context);
    }

    public PullToRefreshViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public ViewPager mo105666r(Context context, AttributeSet attrs, int viewType) {
        ViewPager viewPager = new ViewPager(context, attrs);
        viewPager.setId(C25727R.id.viewpager);
        return viewPager;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    public final PullToRefreshBase.Orientation getPullToRefreshScrollDirection() {
        return PullToRefreshBase.Orientation.HORIZONTAL;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: x */
    public boolean mo105632x() {
        ViewPager refreshableView = getRefreshableView();
        PagerAdapter adapter = refreshableView.getAdapter();
        if (adapter == null || refreshableView.getCurrentItem() != adapter.getCount() - 1) {
            return false;
        }
        return true;
    }

    @Override // com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: y */
    public boolean mo105633y() {
        ViewPager refreshableView = getRefreshableView();
        if (refreshableView.getAdapter() == null || refreshableView.getCurrentItem() != 0) {
            return false;
        }
        return true;
    }
}
