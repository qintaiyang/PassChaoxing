package com.chaoxing.mobile.contentcenter.newspaper.p221ui;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NPTabsAdapter extends FragmentPagerAdapter {

    /* renamed from: c */
    public static int f39131c = Integer.MAX_VALUE;

    /* renamed from: a */
    public final Context f39132a;

    /* renamed from: b */
    public final ArrayList<C11457a> f39133b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.NPTabsAdapter$a */
    public static final class C11457a {

        /* renamed from: a */
        public final String f39134a;

        /* renamed from: b */
        public final Class<?> f39135b;

        /* renamed from: c */
        public final Bundle f39136c;

        public C11457a(String _tag, Class<?> _class, Bundle _args) {
            this.f39134a = _tag;
            this.f39135b = _class;
            this.f39136c = _args;
        }
    }

    /* renamed from: c */
    public void m43986c(Class<?> clss, Bundle args, String tag) {
        this.f39133b.add(new C11457a(tag, clss, args));
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return f39131c;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int position) {
        C11457a c11457a = this.f39133b.get(position % 3);
        return Fragment.instantiate(this.f39132a, c11457a.f39135b.getName(), c11457a.f39136c);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        return this.f39133b.get(position % 3).f39134a;
    }

    public NPTabsAdapter(FragmentActivity activity) {
        super(activity.getSupportFragmentManager());
        this.f39133b = new ArrayList<>();
        this.f39132a = activity;
    }
}
