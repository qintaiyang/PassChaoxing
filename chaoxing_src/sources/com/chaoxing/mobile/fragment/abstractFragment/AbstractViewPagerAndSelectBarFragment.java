package com.chaoxing.mobile.fragment.abstractFragment;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.widget.GeneralSelectBar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractViewPagerAndSelectBarFragment extends AbstractViewPagerAndRadioGroupFragment {

    /* renamed from: l */
    public static final String f46342l = "AbstractViewPagerAndSelectBarFragment";

    /* renamed from: j */
    public GeneralSelectBar f46343j;

    /* renamed from: k */
    public int f46344k;

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int arg0) {
        if (this.f46344k == 0 && getSelectedItemPosition() != arg0) {
            m51950r9(arg0, 0.0f);
        }
        super.onPageSelected(arg0);
    }

    /* renamed from: r9 */
    public void m51950r9(int position, float positionOffset) {
        this.f46343j.m93757b(position, positionOffset, 0.0f);
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        m51950r9(getSelectedItemPosition(), 0.0f);
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int arg0) {
        super.onPageScrollStateChanged(arg0);
        this.f46344k = arg0;
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffsex, int pixOffset) {
        super.onPageScrolled(position, positionOffsex, pixOffset);
        m51950r9(position, positionOffsex);
    }

    @Override // com.chaoxing.mobile.fragment.abstractFragment.AbstractViewPagerAndRadioGroupFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.f46343j = (GeneralSelectBar) view.findViewById(C8207R.id.selectBar);
    }
}
