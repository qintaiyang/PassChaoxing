package com.android.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FragmentPagerHostWithCursor extends FragmentPagerHost implements ViewPager.OnPageChangeListener {
    protected int mCurrentPager;

    public FragmentPagerHostWithCursor(Context context) {
        super(context);
        this.mCurrentPager = -1;
        initPagerHost();
    }

    private void initPagerHost() {
        setFocusableInTouchMode(true);
        setDescendantFocusability(262144);
        this.mCurrentPager = -1;
    }

    @Override // com.android.common.widget.FragmentPagerHost
    public void moveCursor(final int oldIndex, final int newIndex) {
        ((FragmentPagerWidgetWithCursor) this.mPagerWidget).moveCursor(newIndex);
    }

    public FragmentPagerHostWithCursor(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mCurrentPager = -1;
        initPagerHost();
    }

    @Override // com.android.common.widget.FragmentPagerHost
    public void initCursor() {
    }

    @Override // com.android.common.widget.FragmentPagerHost
    public void initCursorOffset() {
    }
}
