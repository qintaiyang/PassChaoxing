package com.chaoxing.mobile.attention.widget;

import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface PageIndicator extends ViewPager.OnPageChangeListener {
    /* renamed from: P1 */
    void mo32199P1(ViewPager view, int initialPosition);

    void notifyDataSetChanged();

    void setCurrentItem(int item);

    void setOnPageChangeListener(ViewPager.OnPageChangeListener listener);

    void setViewPager(ViewPager view);
}
