package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChapterDetailAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public List<Fragment> f22050a;

    /* renamed from: b */
    public List<String> f22051b;

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        Fragment fragment = (Fragment) object;
        if (fragment instanceof ChapterWrapperFragment) {
            ((ChapterWrapperFragment) fragment).m25925t9();
        }
        super.destroyItem(container, position, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object object) {
        return -2;
    }

    /* renamed from: c */
    public List<Fragment> m25902c() {
        return this.f22050a;
    }

    /* renamed from: d */
    public void m25903d() {
        List<Fragment> list = this.f22050a;
        if (list != null) {
            list.clear();
        }
        List<String> list2 = this.f22051b;
        if (list2 != null) {
            list2.clear();
        }
        notifyDataSetChanged();
    }

    /* renamed from: e */
    public void m25904e(List<Fragment> fragmentList) {
        this.f22050a = fragmentList;
    }

    /* renamed from: f */
    public void m25905f(List<String> titleList) {
        this.f22051b = titleList;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<Fragment> list = this.f22050a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        return this.f22050a.get(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int position) {
        List<String> list = this.f22051b;
        return (list == null || list.isEmpty()) ? "" : this.f22051b.get(position);
    }

    public ChapterDetailAdapter(FragmentManager fm2) {
        super(fm2);
    }
}
