package com.chaoxing.mobile.study.home.mainpage2.active.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveTab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageActivePagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public List<MainActiveTab> f82620a;

    /* renamed from: b */
    public List<Fragment> f82621b;

    /* renamed from: c */
    public Fragment f82622c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object object) {
        for (int i11 = 0; i11 < this.f82621b.size(); i11++) {
            if (this.f82621b.get(i11) == object) {
                return i11;
            }
        }
        return -2;
    }

    /* renamed from: c */
    public void m89345c() {
        this.f82620a.clear();
        this.f82621b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public List<MainActiveTab> m89346d() {
        return this.f82620a;
    }

    /* renamed from: e */
    public Fragment m89347e() {
        return this.f82622c;
    }

    /* renamed from: f */
    public void m89348f(List<Fragment> fragmentList, List<MainActiveTab> tabList) {
        this.f82620a.clear();
        this.f82621b.clear();
        this.f82620a.addAll(tabList);
        this.f82621b.addAll(fragmentList);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<Fragment> list = this.f82621b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        if (position < 0 || position >= this.f82621b.size()) {
            return null;
        }
        return this.f82621b.get(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int position) {
        return (position < 0 || position >= this.f82620a.size()) ? "  " : this.f82620a.get(position).getName();
    }

    public MainPageActivePagerAdapter(FragmentManager fm2) {
        super(fm2);
        this.f82620a = new ArrayList();
        this.f82621b = new ArrayList();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        super.setPrimaryItem(container, position, object);
        this.f82622c = (Fragment) object;
    }
}
