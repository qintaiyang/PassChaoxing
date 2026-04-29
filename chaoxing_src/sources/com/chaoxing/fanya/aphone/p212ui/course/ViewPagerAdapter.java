package com.chaoxing.fanya.aphone.p212ui.course;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewPagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public final List<Fragment> f23243a;

    /* renamed from: b */
    public final List<String> f23244b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object) {
        return -2;
    }

    /* renamed from: c */
    public void m27157c(int index, Fragment fragment, String title) {
        if (index > this.f23243a.size()) {
            index = this.f23243a.size();
        }
        this.f23243a.add(index, fragment);
        this.f23244b.add(index, title);
    }

    /* renamed from: d */
    public void m27158d(Fragment fragment, String title) {
        this.f23243a.add(fragment);
        this.f23244b.add(title);
    }

    /* renamed from: e */
    public void m27159e() {
        this.f23243a.clear();
        this.f23244b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: f */
    public int m27160f(String tag) {
        return this.f23244b.indexOf(tag);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f23243a.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        return this.f23243a.get(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        return this.f23244b.get(position);
    }

    public ViewPagerAdapter(FragmentManager fm2) {
        super(fm2);
        this.f23243a = new ArrayList();
        this.f23244b = new ArrayList();
    }
}
