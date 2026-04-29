package com.chaoxing.mobile.study.home.mainpage.p253ui;

import android.view.ViewGroup;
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
public class PagerFragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public final List<Fragment> f82094a;

    /* renamed from: b */
    public final List<ChannelItem> f82095b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object object) {
        for (int i11 = 0; i11 < this.f82094a.size(); i11++) {
            if (this.f82094a.get(i11) == object) {
                return i11;
            }
        }
        return -2;
    }

    /* renamed from: c */
    public void m88684c(Fragment fragment, ChannelItem channelItem) {
        this.f82094a.add(fragment);
        this.f82095b.add(channelItem);
    }

    /* renamed from: d */
    public List<ChannelItem> m88685d() {
        return this.f82095b;
    }

    /* renamed from: e */
    public ChannelItem m88686e(int position) {
        List<ChannelItem> list = this.f82095b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: f */
    public void m88687f(List<Fragment> fragments, List<ChannelItem> channelItems) {
        this.f82094a.clear();
        this.f82095b.clear();
        this.f82094a.addAll(fragments);
        this.f82095b.addAll(channelItems);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f82094a.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        if (this.f82094a.isEmpty()) {
            return null;
        }
        return this.f82094a.get(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int position) {
        List<ChannelItem> list = this.f82095b;
        return (list == null || list.isEmpty()) ? "" : this.f82095b.get(position).getChannel();
    }

    public PagerFragmentAdapter(FragmentManager fm2) {
        super(fm2);
        this.f82094a = new ArrayList();
        this.f82095b = new ArrayList();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        return super.instantiateItem(container, position);
    }
}
