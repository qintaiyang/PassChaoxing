package com.chaoxing.mobile.study.home.record.adapter;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordManagerPagerAdapter extends FragmentPagerAdapter {

    /* renamed from: a */
    public List<Fragment> f83598a;

    /* renamed from: b */
    public List<String> f83599b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<String> list = this.f83599b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int position) {
        return this.f83598a.get(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int position) {
        return this.f83599b.get(position);
    }

    public RecordManagerPagerAdapter(FragmentManager fm2, List<Fragment> fragmentList, List<String> titleList) {
        super(fm2);
        this.f83598a = fragmentList;
        this.f83599b = titleList;
    }
}
