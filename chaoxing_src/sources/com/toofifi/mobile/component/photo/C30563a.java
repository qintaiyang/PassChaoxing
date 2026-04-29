package com.toofifi.mobile.component.photo;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.photo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30563a extends PagerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewPager f116476a;

    /* renamed from: b */
    public final /* synthetic */ DisplayImageOptions f116477b;

    /* renamed from: c */
    public final /* synthetic */ PagerActivity f116478c;

    public C30563a(PagerActivity pagerActivity, ViewPager viewPager, DisplayImageOptions displayImageOptions) {
        this.f116478c = pagerActivity;
        this.f116476a = viewPager;
        this.f116477b = displayImageOptions;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i11, Object obj) {
        Log.e("photo_debug", " -- destroyItem -- position = " + i11);
        TouchImageView touchImageView = (TouchImageView) obj;
        if (touchImageView != null) {
            touchImageView.m123911K();
        }
        viewGroup.removeView(touchImageView);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return C40428h.f147604p.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i11) {
        Log.e("photo_debug", " -- instantiateItem -- position = " + i11 + ", pager.getCurrentItem = " + this.f116476a.getCurrentItem());
        TouchImageView touchImageView = new TouchImageView(this.f116478c);
        PagerActivity.m123869H5(this.f116478c).displayImage(C40428h.f147604p.get(i11), touchImageView, this.f116477b);
        viewGroup.addView(touchImageView);
        return touchImageView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i11, Object obj) {
        Log.e("photo_debug", " -- setPrimaryItem -- position = " + i11);
        this.f116478c.f116343w = i11;
        this.f116478c.f116337q = (TouchImageView) obj;
        PagerActivity pagerActivity = this.f116478c;
        PagerActivity.m123874P5(pagerActivity, pagerActivity.f116337q);
    }
}
