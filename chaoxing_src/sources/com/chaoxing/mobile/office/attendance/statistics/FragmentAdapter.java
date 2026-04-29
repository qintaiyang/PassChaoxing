package com.chaoxing.mobile.office.attendance.statistics;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.chaoxing.mobile.util.C22766f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public final List<Fragment> f73233a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object object) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        if (C22766f.m91330a(this.f73233a)) {
            return 0;
        }
        return this.f73233a.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        if (C22766f.m91330a(this.f73233a)) {
            return null;
        }
        return this.f73233a.get(position);
    }

    public FragmentAdapter(List<Fragment> fragmentList, FragmentManager fm2) {
        super(fm2);
        this.f73233a = fragmentList;
    }
}
