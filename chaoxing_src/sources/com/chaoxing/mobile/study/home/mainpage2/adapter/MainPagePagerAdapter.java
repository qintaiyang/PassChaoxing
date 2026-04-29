package com.chaoxing.mobile.study.home.mainpage2.adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.MainPageConfigManager;
import com.chaoxing.mobile.study.home.mainpage2.bean.MainPageTab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPagePagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public List<MainPageBaseFragment> f82681a;

    /* renamed from: b */
    public List<MainPageTab> f82682b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object object) {
        for (int i11 = 0; i11 < this.f82681a.size(); i11++) {
            if (this.f82681a.get(i11) == object) {
                return i11;
            }
        }
        return -2;
    }

    /* renamed from: c */
    public void m89448c() {
        try {
            for (MainPageBaseFragment mainPageBaseFragment : this.f82681a) {
                if (mainPageBaseFragment != null && mainPageBaseFragment.isAdded()) {
                    mainPageBaseFragment.mo88607n9();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f82681a.clear();
        this.f82682b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public MainPageTab m89449d(int position) {
        List<MainPageTab> list = this.f82682b;
        if (list == null || position < 0 || position >= list.size()) {
            return null;
        }
        return this.f82682b.get(position);
    }

    /* renamed from: e */
    public List<MainPageTab> m89450e() {
        return this.f82682b;
    }

    /* renamed from: f */
    public boolean m89451f() {
        List<MainPageBaseFragment> list = this.f82681a;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* renamed from: g */
    public boolean m89452g() {
        return this.f82682b.size() == 1 && MainPageConfigManager.m89124u(this.f82682b.get(0));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<MainPageBaseFragment> list = this.f82681a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        if (position < 0 || position >= this.f82681a.size()) {
            return null;
        }
        return this.f82681a.get(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int position) {
        List<MainPageTab> list = this.f82682b;
        return (list == null || position < 0 || position >= list.size()) ? "  " : this.f82682b.get(position).getName();
    }

    /* renamed from: h */
    public void m89453h(List<MainPageBaseFragment> fragmentList, List<MainPageTab> titleList) {
        this.f82681a.clear();
        this.f82681a.addAll(fragmentList);
        this.f82682b.clear();
        this.f82682b.addAll(titleList);
        notifyDataSetChanged();
    }

    /* renamed from: i */
    public void m89454i(List<MainPageTab> titleList) {
        if (titleList == null || titleList.isEmpty()) {
            return;
        }
        for (MainPageTab mainPageTab : this.f82682b) {
            for (MainPageTab mainPageTab2 : titleList) {
                if (mainPageTab.getKey().equals(mainPageTab2.getKey())) {
                    mainPageTab.setName(mainPageTab2.getName());
                    mainPageTab.setDefaultSelected(mainPageTab2.isDefaultSelected());
                }
            }
        }
    }

    public MainPagePagerAdapter(FragmentManager fm2) {
        super(fm2);
        this.f82681a = new ArrayList();
        this.f82682b = new ArrayList();
    }
}
