package com.fanzhou.scholarship.p293ui;

import android.os.Parcelable;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MyPagerAdapter extends PagerAdapter {

    /* renamed from: a */
    public ArrayList<View> f99385a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object object) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(View arg0, int arg1, Object arg2) {
        ((ViewPager) arg0).removeView((View) arg2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f99385a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(View arg0, int arg1) {
        ((ViewPager) arg0).addView(this.f99385a.get(arg1));
        return this.f99385a.get(arg1);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View arg0, Object arg1) {
        return arg0 == arg1;
    }

    public MyPagerAdapter(ArrayList<View> pageList) {
        this.f99385a = pageList;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(View arg0) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void startUpdate(View arg0) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(Parcelable arg0, ClassLoader arg1) {
    }
}
