package com.chaoxing.mobile.study.home.mainpage2.microread;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageMicroReadPagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public final List<Fragment> f82762a;

    /* renamed from: b */
    public final List<ChannelItem> f82763b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object object) {
        for (int i11 = 0; i11 < this.f82762a.size(); i11++) {
            if (this.f82762a.get(i11) == object) {
                return i11;
            }
        }
        return -2;
    }

    /* renamed from: c */
    public void m89548c() {
        this.f82762a.clear();
        this.f82763b.clear();
        notifyDataSetChanged();
    }

    /* renamed from: d */
    public List<ChannelItem> m89549d() {
        return this.f82763b;
    }

    /* renamed from: e */
    public Fragment m89550e(ChannelItem channelItem) {
        if (channelItem == null) {
            return null;
        }
        int i11 = -1;
        for (int i12 = 0; i12 < this.f82763b.size(); i12++) {
            if (channelItem.getId() == this.f82763b.get(i12).getId()) {
                i11 = i12;
            }
        }
        if (i11 != -1) {
            return getItem(i11);
        }
        return null;
    }

    /* renamed from: f */
    public void m89551f(List<Fragment> fragments, List<ChannelItem> channelItems) {
        this.f82762a.clear();
        this.f82763b.clear();
        this.f82762a.addAll(fragments);
        this.f82763b.addAll(channelItems);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f82762a.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        if (position < 0 || position >= this.f82762a.size()) {
            return null;
        }
        return this.f82762a.get(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int position) {
        ChannelItem channelItem;
        return (position < 0 || position >= this.f82763b.size() || (channelItem = this.f82763b.get(position)) == null) ? "" : channelItem.getChannel();
    }

    public MainPageMicroReadPagerAdapter(FragmentManager fm2) {
        super(fm2);
        this.f82762a = new ArrayList();
        this.f82763b = new ArrayList();
    }
}
