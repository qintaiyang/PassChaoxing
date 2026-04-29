package com.chaoxing.mobile.study.home.mainpage2.active;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import ao.InterfaceC2783a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.NoScrollViewPager;
import com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment;
import com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageActivePagerAdapter;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveTab;
import com.chaoxing.mobile.study.home.mainpage2.active.viewmodel.MainPageActiveViewModel;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator;
import com.chaoxing.mobile.study.home.mainpage2.widget.nested.NestedChildRecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageActiveView extends FrameLayout implements InterfaceC2783a, View.OnClickListener {

    /* renamed from: a */
    public NoScrollViewPager f82590a;

    /* renamed from: b */
    public MainPageActivePagerAdapter f82591b;

    /* renamed from: c */
    public MainPageIndicator f82592c;

    /* renamed from: d */
    public MainPageIndicator f82593d;

    /* renamed from: e */
    public TextView f82594e;

    /* renamed from: f */
    public InterfaceC22404a f82595f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveView$a */
    public interface InterfaceC22404a {
        /* renamed from: a */
        void mo89311a();
    }

    public MainPageActiveView(@NonNull Context context) {
        this(context, null);
    }

    public MainPageActiveView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public void m89306b(MainPageIndicator indicator) {
        indicator.setupWithViewPager(this.f82590a);
        this.f82593d = indicator;
        indicator.m90281f();
        this.f82593d.setCurrentItem(this.f82590a.getCurrentItem());
    }

    /* renamed from: c */
    public void m89307c(MainPageIndicator indicator) {
        indicator.setupWithViewPager(this.f82590a);
        this.f82592c = indicator;
        indicator.m90281f();
        this.f82592c.setCurrentItem(this.f82590a.getCurrentItem());
    }

    /* renamed from: d */
    public void m89308d() {
        this.f82591b.m89345c();
        MainPageIndicator mainPageIndicator = this.f82592c;
        if (mainPageIndicator != null) {
            mainPageIndicator.m90281f();
        }
    }

    /* renamed from: f */
    public void m89310f() {
        Fragment fragmentM89347e;
        MainPageActivePagerAdapter mainPageActivePagerAdapter = this.f82591b;
        if (mainPageActivePagerAdapter == null || (fragmentM89347e = mainPageActivePagerAdapter.m89347e()) == null || !fragmentM89347e.isAdded() || !(fragmentM89347e instanceof MainPageActiveListFragment)) {
            return;
        }
        ((MainPageActiveListFragment) fragmentM89347e).m89298D9();
    }

    @Override // ao.InterfaceC2783a
    public NestedChildRecyclerView getCurNestedChildRecyclerView() {
        Fragment fragmentM89347e;
        MainPageActivePagerAdapter mainPageActivePagerAdapter = this.f82591b;
        if (mainPageActivePagerAdapter == null || (fragmentM89347e = mainPageActivePagerAdapter.m89347e()) == null || !fragmentM89347e.isAdded()) {
            return null;
        }
        if (fragmentM89347e instanceof MainPageActiveListFragment) {
            return ((MainPageActiveListFragment) fragmentM89347e).m89299y9();
        }
        if (fragmentM89347e instanceof MainPageHotTopicFragment) {
            return ((MainPageHotTopicFragment) fragmentM89347e).m89329B9();
        }
        return null;
    }

    public List<MainActiveTab> getTabList() {
        MainPageActivePagerAdapter mainPageActivePagerAdapter = this.f82591b;
        if (mainPageActivePagerAdapter != null) {
            return mainPageActivePagerAdapter.m89346d();
        }
        return null;
    }

    public void setActiveViewCallback(InterfaceC22404a activeViewCallback) {
        this.f82595f = activeViewCallback;
    }

    public void setData(List<MainActiveTab> tabList) {
        this.f82594e.setVisibility(tabList == null ? 0 : 8);
        if (tabList == null) {
            tabList = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        for (MainActiveTab mainActiveTab : tabList) {
            if ("100000013".equals(mainActiveTab.getCataid())) {
                if (MainPageActiveViewModel.f82661l.equals(mainActiveTab.getId())) {
                    arrayList.add(MainPageHotTopicFragment.m89316F9());
                } else {
                    arrayList.add(MainPageActiveListFragment.m89286B9(MainPageActiveListFragment.Params.create(mainActiveTab.getCataid(), mainActiveTab.getId())));
                }
            }
        }
        MainPageActivePagerAdapter mainPageActivePagerAdapter = this.f82591b;
        if (mainPageActivePagerAdapter != null) {
            mainPageActivePagerAdapter.m89348f(arrayList, tabList);
        }
        MainPageIndicator mainPageIndicator = this.f82592c;
        if (mainPageIndicator != null) {
            mainPageIndicator.m90281f();
        }
        MainPageIndicator mainPageIndicator2 = this.f82593d;
        if (mainPageIndicator2 != null) {
            mainPageIndicator2.m90281f();
        }
    }

    public void setFragmentManager(FragmentManager fm2) {
        MainPageActivePagerAdapter mainPageActivePagerAdapter = new MainPageActivePagerAdapter(fm2);
        this.f82591b = mainPageActivePagerAdapter;
        this.f82590a.setAdapter(mainPageActivePagerAdapter);
    }

    public MainPageActiveView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        m89309e();
    }

    @Override // ao.InterfaceC2783a
    /* renamed from: a */
    public int mo2855a() {
        return getTop();
    }

    /* renamed from: e */
    public final void m89309e() throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_main_page_active, (ViewGroup) this, false);
        addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) viewInflate.findViewById(C8207R.id.vp_main_active);
        this.f82590a = noScrollViewPager;
        noScrollViewPager.setNoScroll(true);
        this.f82590a.setOffscreenPageLimit(3);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_error);
        this.f82594e = textView;
        textView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        InterfaceC22404a interfaceC22404a;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f82594e && (interfaceC22404a = this.f82595f) != null) {
            interfaceC22404a.mo89311a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
