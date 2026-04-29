package com.fanzhou.fragment;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TabHost;
import android.widget.TabWidget;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.core.DefaultFragmentActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class FragmentTabsPager extends DefaultFragmentActivity {

    /* renamed from: a */
    public TabHost f98838a;

    /* renamed from: b */
    public ViewPager f98839b;

    /* renamed from: c */
    public TabsAdapter f98840c;

    /* renamed from: d */
    public boolean f98841d = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class TabsAdapter extends FragmentPagerAdapter implements TabHost.OnTabChangeListener, ViewPager.OnPageChangeListener {

        /* renamed from: a */
        public final Context f98842a;

        /* renamed from: b */
        public final TabHost f98843b;

        /* renamed from: c */
        public final ViewPager f98844c;

        /* renamed from: d */
        public final ArrayList<C25823b> f98845d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.fragment.FragmentTabsPager$TabsAdapter$a */
        public static class C25822a implements TabHost.TabContentFactory {

            /* renamed from: a */
            public final Context f98846a;

            @Override // android.widget.TabHost.TabContentFactory
            public View createTabContent(String tag) {
                View view = new View(this.f98846a);
                view.setMinimumWidth(0);
                view.setMinimumHeight(0);
                return view;
            }

            public C25822a(Context context) {
                this.f98846a = context;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.fanzhou.fragment.FragmentTabsPager$TabsAdapter$b */
        public static final class C25823b {

            /* renamed from: a */
            public final String f98847a;

            /* renamed from: b */
            public final Class<?> f98848b;

            /* renamed from: c */
            public final Bundle f98849c;

            public C25823b(String _tag, Class<?> _class, Bundle _args) {
                this.f98847a = _tag;
                this.f98848b = _class;
                this.f98849c = _args;
            }
        }

        /* renamed from: c */
        public void m105407c(TabHost.TabSpec tabSpec, Class<?> clss, Bundle args) {
            tabSpec.setContent(new C25822a(this.f98842a));
            this.f98845d.add(new C25823b(tabSpec.getTag(), clss, args));
            this.f98843b.addTab(tabSpec);
            notifyDataSetChanged();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f98845d.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            C25823b c25823b = this.f98845d.get(position);
            return Fragment.instantiate(this.f98842a, c25823b.f98848b.getName(), c25823b.f98849c);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            TabWidget tabWidget = this.f98843b.getTabWidget();
            int descendantFocusability = tabWidget.getDescendantFocusability();
            tabWidget.setDescendantFocusability(393216);
            this.f98843b.setCurrentTab(position);
            tabWidget.setDescendantFocusability(descendantFocusability);
        }

        public TabsAdapter(FragmentActivity activity, TabHost tabHost, ViewPager pager) throws Resources.NotFoundException {
            super(activity.getSupportFragmentManager());
            this.f98845d = new ArrayList<>();
            this.f98842a = activity;
            this.f98843b = tabHost;
            this.f98844c = pager;
            tabHost.setOnTabChangedListener(this);
            pager.setAdapter(this);
            pager.setOnPageChangeListener(this);
        }

        @Override // android.widget.TabHost.OnTabChangeListener
        public void onTabChanged(String tabId) throws Resources.NotFoundException {
            NBSActionInstrumentation.onTabChangedEnter(tabId);
            this.f98844c.setCurrentItem(this.f98843b.getCurrentTab());
            NBSActionInstrumentation.onTabChangedExit();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.fragment.FragmentTabsPager$a */
    public class ViewOnTouchListenerC25824a implements View.OnTouchListener {
        public ViewOnTouchListenerC25824a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            return !FragmentTabsPager.this.f98841d;
        }
    }

    /* renamed from: Q4 */
    public abstract void m105406Q4(FragmentActivity activity, TabHost tabHost, ViewPager pager);

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.fragment_tabs_pager);
        TabHost tabHost = (TabHost) findViewById(R.id.tabhost);
        this.f98838a = tabHost;
        tabHost.setup();
        ViewPager viewPager = (ViewPager) findViewById(C25727R.id.pager);
        this.f98839b = viewPager;
        m105406Q4(this, this.f98838a, viewPager);
        this.f98839b.setOnTouchListener(new ViewOnTouchListenerC25824a());
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("tab", this.f98838a.getCurrentTabTag());
    }
}
