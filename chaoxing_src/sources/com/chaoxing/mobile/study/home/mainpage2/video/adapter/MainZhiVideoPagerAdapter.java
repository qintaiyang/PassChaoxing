package com.chaoxing.mobile.study.home.mainpage2.video.adapter;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.chaoxing.mobile.study.home.mainpage2.video.MainZhiVideoFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.ZhiVideoListFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabel;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.ZhiVideoListParams;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainZhiVideoPagerAdapter extends FragmentStatePagerAdapter {

    /* renamed from: a */
    public List<VideoLabel> f83011a;

    /* renamed from: b */
    public List<C22499a> f83012b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object object) {
        return -2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.adapter.MainZhiVideoPagerAdapter$a */
    public static class C22499a {

        /* renamed from: a */
        public Fragment f83013a;

        /* renamed from: b */
        public int f83014b;

        public C22499a(Fragment fragment, int position) {
            this.f83013a = fragment;
            this.f83014b = position;
        }
    }

    /* renamed from: c */
    public final VideoLabel m89838c() {
        VideoLabel videoLabel = new VideoLabel();
        videoLabel.setUuid("-1");
        videoLabel.setTitle("全部");
        return videoLabel;
    }

    /* renamed from: d */
    public Fragment m89839d(int position) {
        if (position < 0 || position >= this.f83012b.size()) {
            return null;
        }
        return this.f83012b.get(position).f83013a;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        this.f83012b.set(position, null);
        super.destroyItem(container, position, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<VideoLabel> list = this.f83011a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        return ZhiVideoListFragment.m89816E9(ZhiVideoListParams.create4Main(MainZhiVideoFragment.f82983s, this.f83011a.get(position).getUuid()));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int position) {
        List<VideoLabel> list;
        return (position < 0 || (list = this.f83011a) == null || list.size() <= position) ? "" : this.f83011a.get(position).getTitle();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        while (this.f83012b.size() <= position) {
            this.f83012b.add(null);
        }
        Fragment fragment = (Fragment) super.instantiateItem(container, position);
        this.f83012b.set(position, new C22499a(fragment, position));
        return fragment;
    }

    public void setData(List<VideoLabel> videoLabelList) {
        this.f83011a.clear();
        this.f83011a.add(m89838c());
        if (videoLabelList != null) {
            this.f83011a.addAll(videoLabelList);
        }
        notifyDataSetChanged();
    }

    public MainZhiVideoPagerAdapter(FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f83011a = new ArrayList();
        this.f83012b = new ArrayList();
    }
}
