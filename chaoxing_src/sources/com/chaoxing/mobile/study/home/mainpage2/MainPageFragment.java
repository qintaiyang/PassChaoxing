package com.chaoxing.mobile.study.home.mainpage2;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.p230ui.NoScrollViewPager;
import com.chaoxing.mobile.main.p235ui.MainTabChangeManager;
import com.chaoxing.mobile.note.C17357l;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.CreateNoteActivity;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import com.chaoxing.mobile.study.home.config.bean.RecommendAdsData;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage.view.HomePageFloatButton;
import com.chaoxing.mobile.study.home.mainpage.view.HomePageHeader;
import com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView;
import com.chaoxing.mobile.study.home.mainpage2.adapter.MainPagePagerAdapter;
import com.chaoxing.mobile.study.home.mainpage2.bean.MainPageConfig;
import com.chaoxing.mobile.study.home.mainpage2.bean.MainPageTab;
import com.chaoxing.mobile.study.home.mainpage2.event.MainToTopClickEvent;
import com.chaoxing.mobile.study.home.mainpage2.home.MainPageUnitSecondFragment;
import com.chaoxing.mobile.study.home.mainpage2.recommend.MainPageRecommendFragment2;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageViewModel;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageRightFuncView;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageTabLayout;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26119y;
import com.google.android.material.appbar.AppBarLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.MobclickAgent;
import ie.C33960f;
import java.util.List;
import java.util.Objects;
import jm.C35165e;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p010a9.C0112b;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p551en.C32855a;
import p551en.C32856b;
import p787nm.C37970a;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageFragment extends BaseFragment implements View.OnClickListener, MainTabChangeManager.InterfaceC17060a {

    /* renamed from: e */
    public AppBarLayout f82466e;

    /* renamed from: f */
    public ImageView f82467f;

    /* renamed from: g */
    public HomePageFloatButton f82468g;

    /* renamed from: h */
    public HomePageHeader f82469h;

    /* renamed from: i */
    public RelativeLayout f82470i;

    /* renamed from: j */
    public MainPageTabLayout f82471j;

    /* renamed from: k */
    public MainPageRightFuncView f82472k;

    /* renamed from: l */
    public View f82473l;

    /* renamed from: m */
    public NoScrollViewPager f82474m;

    /* renamed from: n */
    public MainPagePagerAdapter f82475n;

    /* renamed from: o */
    public MainPageViewModel f82476o;

    /* renamed from: p */
    public int f82477p;

    /* renamed from: q */
    public boolean f82478q;

    /* renamed from: r */
    public final MainPageRightFuncView.InterfaceC22576b f82479r = new C22368d();

    /* renamed from: s */
    public final Observer<Integer> f82480s = new C22369e();

    /* renamed from: t */
    public final ViewPager.OnPageChangeListener f82481t = new C22370f();

    /* renamed from: u */
    public final Observer<RecommendAdsData> f82482u = new C22371g();

    /* renamed from: v */
    public final BannerView.InterfaceC22324d f82483v = new C22372h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageFragment$a */
    public class C22365a implements InterfaceC40499d<NoteBook> {
        public C22365a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            if (C26119y.m106919e0(MainPageFragment.this.getActivity())) {
                return;
            }
            MainPageFragment.this.m89162v9(noteBook);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageFragment$b */
    public class C22366b implements InterfaceC40498c<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Context f82485a;

        public C22366b(final Context val$appContext) {
            this.f82485a = val$appContext;
        }

        /* renamed from: a */
        public NoteBook m89165a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67444b = new C17357l(this.f82485a).m67444b();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67444b;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM89165a = m89165a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM89165a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageFragment$c */
    public class C22367c implements C7685b.f {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f82487a;

        public C22367c(final NoteBook val$noteBook) {
            this.f82487a = val$noteBook;
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7685b.f
        /* renamed from: a */
        public void mo29145a() {
            Intent intent = new Intent(MainPageFragment.this.getActivity(), (Class<?>) CreateNoteActivity.class);
            intent.putExtra("noteBook", this.f82487a);
            intent.putExtra("useNewEditor", true);
            intent.putExtra("isSaveDraft", true);
            if (C18586d.m73064c(MainPageFragment.this.getContext()) || C0112b.m563d()) {
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
            }
            intent.putExtra(C10883e.f36843a, C10883e.f36814A);
            MainPageFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageFragment$d */
    public class C22368d implements MainPageRightFuncView.InterfaceC22576b {
        public C22368d() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.widget.MainPageRightFuncView.InterfaceC22576b
        /* renamed from: a */
        public void mo89166a() {
            EventBus.getDefault().post(C32855a.m133667a());
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.widget.MainPageRightFuncView.InterfaceC22576b
        /* renamed from: b */
        public void mo89167b() {
            int i11;
            if (C22462n.m89616a() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            C22462n.m89618c(i11);
            MainPageFragment.this.f82472k.m90287d(i11);
            EventBus.getDefault().post(C32855a.m133668b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageFragment$e */
    public class C22369e implements Observer<Integer> {
        public C22369e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer change) {
            MainPageConfig mainPageConfigM90224j;
            if (change == null) {
                return;
            }
            try {
                if (change.intValue() == 257) {
                    MainPageFragment.this.m89133E9();
                } else {
                    if (change.intValue() != 258 || (mainPageConfigM90224j = MainPageFragment.this.f82476o.m90224j()) == null || mainPageConfigM90224j.list == null) {
                        return;
                    }
                    MainPageFragment.this.f82475n.m89454i(mainPageConfigM90224j.list);
                    MainPageFragment.this.f82471j.m90294f();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageFragment$f */
    public class C22370f implements ViewPager.OnPageChangeListener {
        public C22370f() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            MainPageFragment.this.m89132C9();
            MainPageFragment.this.m89156K9();
            MainPageFragment.this.m89157L9();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageFragment$g */
    public class C22371g implements Observer<RecommendAdsData> {
        public C22371g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable RecommendAdsData data) {
            if (MainPageFragment.this.f82469h == null || data == null) {
                return;
            }
            MainPageFragment.this.f82469h.m88808h(data.isSearch == 1);
            if (MainPageFragment.this.f82475n.m89452g()) {
                return;
            }
            MainPageFragment.this.f82469h.m88807g(data.bannerListV2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageFragment$h */
    public class C22372h implements BannerView.InterfaceC22324d {
        public C22372h() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.InterfaceC22324d
        /* renamed from: a */
        public void mo53920a(int position) {
            BannerBean bannerBeanM90220f = MainPageFragment.this.f82476o.m90220f(position);
            if (bannerBeanM90220f == null || bannerBeanM90220f.getChannel() == null) {
                return;
            }
            Resource channel = bannerBeanM90220f.getChannel();
            C22300b.m88748d().m88759m(MainPageFragment.this.getActivity(), MainPageFragment.this.getViewLifecycleOwner(), channel);
            C35165e.m139670g(channel.getCataid(), channel.getKey());
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.InterfaceC22324d
        /* renamed from: b */
        public void mo88927b(int position) {
            BannerBean bannerBeanM90220f;
            if ((MainPageFragment.this.m89163w9() < 0 && Math.abs(MainPageFragment.this.m89163w9()) >= MainPageFragment.this.f82469h.getMeasuredHeight()) || (bannerBeanM90220f = MainPageFragment.this.f82476o.m90220f(position)) == null || bannerBeanM90220f.getChannel() == null) {
                return;
            }
            Resource channel = bannerBeanM90220f.getChannel();
            C35165e.m139671h(channel.getCataid(), channel.getKey());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f82478q = false;
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }

    /* renamed from: A9 */
    public static MainPageFragment m89131A9() {
        return new MainPageFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m89132C9() {
        int currentItem = this.f82474m.getCurrentItem();
        Fragment item = this.f82475n.getItem(currentItem);
        MainPageTab mainPageTabM89449d = this.f82475n.m89449d(currentItem);
        if (mainPageTabM89449d != null && (item instanceof MainPageBaseFragment)) {
            this.f82476o.m90217c(item);
            MainPageBaseFragment mainPageBaseFragment = (MainPageBaseFragment) item;
            if (mainPageTabM89449d.isInitialize() && mainPageBaseFragment.m88605k9()) {
                mainPageBaseFragment.mo88610q9();
            }
            mainPageTabM89449d.setInitialize(true);
            m89155J9(mainPageTabM89449d);
        }
        this.f82476o.m90216b(mainPageTabM89449d);
        if (MainPageConfigManager.m89125v(mainPageTabM89449d)) {
            this.f82469h.m88801a();
        } else {
            this.f82476o.m90229o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m89133E9() throws Resources.NotFoundException {
        this.f82476o.m90230p(MainPageConfigManager.m89116m());
        List<MainPageTab> listM90219e = this.f82476o.m90219e();
        List<MainPageBaseFragment> listM90218d = this.f82476o.m90218d(listM90219e);
        boolean z11 = listM90219e.size() == 1 && MainPageConfigManager.m89124u(listM90219e.get(0));
        boolean z12 = listM90219e.size() == 1 && MainPageConfigManager.m89126w(listM90219e.get(0));
        this.f82469h.m88810j(!z11);
        if (z11) {
            this.f82469h.m88801a();
        }
        int i11 = 8;
        this.f82470i.setVisibility(z11 ? 8 : 0);
        View view = this.f82473l;
        if (!z11 && !z12) {
            i11 = 0;
        }
        view.setVisibility(i11);
        m89152G9(listM90219e.size() == 1);
        this.f82475n.m89453h(listM90218d, listM90219e);
        this.f82471j.m90294f();
        this.f82474m.setCurrentItem(0);
        MainPageTab mainPageTabM89449d = this.f82475n.m89449d(0);
        if (mainPageTabM89449d != null) {
            mainPageTabM89449d.setInitialize(true);
            m89155J9(mainPageTabM89449d);
        }
        m89156K9();
        m89157L9();
        MainPageConfigManager.m89129z(z11 ? 1 : 2);
    }

    /* renamed from: x9 */
    private void m89146x9(boolean loadCache) {
        this.f82477p = C39327a.f143015U;
        if (AccountManager.m97946E().m98012c0() || this.f82477p == 0) {
            return;
        }
        this.f82476o.m90225k(loadCache);
    }

    /* renamed from: y9 */
    private void m89147y9() throws Resources.NotFoundException {
        this.f82469h.m88809i(true);
        this.f82469h.setTitle(getString(C8207R.string.string_home_search_information));
        this.f82474m.setNoScroll(true);
        this.f82474m.setOffscreenPageLimit(6);
        MainPagePagerAdapter mainPagePagerAdapter = new MainPagePagerAdapter(getChildFragmentManager());
        this.f82475n = mainPagePagerAdapter;
        this.f82474m.setAdapter(mainPagePagerAdapter);
        this.f82471j.setAutoLayout(false);
        this.f82471j.setupWithViewPager(this.f82474m);
        this.f82476o.m90222h().observe(getViewLifecycleOwner(), this.f82482u);
        this.f82476o.m90223i().observe(getViewLifecycleOwner(), this.f82480s);
        m89148z9();
    }

    /* renamed from: B9 */
    public final void m89149B9(View view) {
        if (view == this.f82469h.getSearchView()) {
            m89158M9();
        }
    }

    /* renamed from: F9 */
    public void m89151F9(int state) {
        if (state == 0) {
            if (this.f82478q && this.f82475n.m89451f()) {
                return;
            }
            m89148z9();
            return;
        }
        if (state != 1) {
            if (state == 2 && MainPageConfigManager.m89117n() == 2 && !MainPageConfigManager.m89127x()) {
                m89133E9();
                return;
            }
            return;
        }
        InviteCode inviteCodeM88170A = InviteCodeHelper.m88170A(getContext());
        if (inviteCodeM88170A == null || !Objects.equals(inviteCodeM88170A.getDwcode(), "000000")) {
            MainPagePagerAdapter mainPagePagerAdapter = this.f82475n;
            if (mainPagePagerAdapter != null && mainPagePagerAdapter.getCount() == 1 && MainPageConfigManager.m89124u(this.f82475n.m89449d(0))) {
                m89160O9();
            } else {
                m89161P9();
            }
        }
    }

    /* renamed from: G9 */
    public final void m89152G9(boolean z11) {
        ViewGroup.LayoutParams layoutParams = this.f82470i.getLayoutParams();
        if (layoutParams instanceof AppBarLayout.LayoutParams) {
            ((AppBarLayout.LayoutParams) layoutParams).setScrollFlags(z11 ? 1 : 0);
            this.f82470i.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: H9 */
    public final void m89153H9() {
        HomePageFloatButton homePageFloatButton = this.f82468g;
        if (homePageFloatButton != null) {
            homePageFloatButton.setVisibility(8);
        }
        int currentItem = this.f82474m.getCurrentItem();
        Fragment item = this.f82475n.getItem(currentItem);
        MainPageTab mainPageTabM89449d = this.f82475n.m89449d(currentItem);
        if (item instanceof MainPageAttentionFragment) {
            if (mainPageTabM89449d != null) {
                mainPageTabM89449d.setShowToTop(false);
            }
            EventBus.getDefault().post(new MainToTopClickEvent(MainToTopClickEvent.From.Attention));
            return;
        }
        if (item instanceof MainPageMicroReadFragment) {
            if (mainPageTabM89449d != null) {
                mainPageTabM89449d.setShowToTop(false);
            }
            EventBus.getDefault().post(new MainToTopClickEvent(MainToTopClickEvent.From.MicroRead));
        } else if (item instanceof MainPageRecordFragment) {
            if (mainPageTabM89449d != null) {
                mainPageTabM89449d.setShowToTop(false);
            }
            EventBus.getDefault().post(new MainToTopClickEvent(MainToTopClickEvent.From.Record));
        } else if (item instanceof MainPageRecommendFragment2) {
            if (mainPageTabM89449d != null) {
                mainPageTabM89449d.setShowToTop(false);
            }
            EventBus.getDefault().post(new MainToTopClickEvent(MainToTopClickEvent.From.Recommend2));
        }
    }

    /* renamed from: I9 */
    public void m89154I9() {
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) this.f82466e.getLayoutParams()).getBehavior();
        if (behavior instanceof AppBarLayout.Behavior) {
            AppBarLayout.Behavior behavior2 = (AppBarLayout.Behavior) behavior;
            if (behavior2.getTopAndBottomOffset() != 0) {
                behavior2.setTopAndBottomOffset(0);
            }
        }
    }

    /* renamed from: K9 */
    public final void m89156K9() {
        MainPageTab mainPageTabM89449d = this.f82475n.m89449d(this.f82474m.getCurrentItem());
        this.f82468g.setVisibility((mainPageTabM89449d == null || !mainPageTabM89449d.isShowToTop()) ? 8 : 0);
    }

    /* renamed from: L9 */
    public final void m89157L9() {
        MainPageTab mainPageTabM89449d = this.f82475n.m89449d(this.f82474m.getCurrentItem());
        this.f82467f.setVisibility((!MainPageConfigManager.m89120q(mainPageTabM89449d) || mainPageTabM89449d.isShowToTop()) ? 8 : 0);
    }

    /* renamed from: O9 */
    public final void m89160O9() {
        Fragment item = this.f82475n.getItem(0);
        if (item.isAdded() && (item instanceof MainPageUnitFragment)) {
            ((MainPageUnitFragment) item).mo67968m9();
        }
    }

    @Override // com.chaoxing.mobile.main.p235ui.MainTabChangeManager.InterfaceC17060a
    /* renamed from: R8 */
    public void mo66115R8(String tabId) {
        this.f82469h.m88804d(MainTabChangeManager.m66107h(tabId));
    }

    @Subscribe
    public void onReceiveToTopStateEvent(C32856b event) {
        MainPageTab mainPageTabM89449d = this.f82475n.m89449d(this.f82474m.getCurrentItem());
        if (mainPageTabM89449d != null) {
            mainPageTabM89449d.setShowToTop(event.f126678a);
        }
        m89156K9();
        m89157L9();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        this.f82466e = (AppBarLayout) view.findViewById(C8207R.id.ab_layout_main_page);
        this.f82467f = (ImageView) view.findViewById(C8207R.id.iv_write_note);
        this.f82468g = (HomePageFloatButton) view.findViewById(C8207R.id.iv_to_top);
        this.f82469h = (HomePageHeader) view.findViewById(C8207R.id.search_main_page);
        this.f82470i = (RelativeLayout) view.findViewById(C8207R.id.rl_indicator_container);
        this.f82471j = (MainPageTabLayout) view.findViewById(C8207R.id.indicator_main_page);
        this.f82472k = (MainPageRightFuncView) view.findViewById(C8207R.id.view_right_func);
        this.f82473l = view.findViewById(C8207R.id.view_divider_shadow);
        this.f82474m = (NoScrollViewPager) view.findViewById(C8207R.id.vp_main_page);
        this.f82467f.setOnClickListener(this);
        this.f82468g.setOnClickListener(this);
        this.f82469h.setCallback(new HomePageHeader.InterfaceC22307a() { // from class: com.chaoxing.mobile.study.home.mainpage2.b
            @Override // com.chaoxing.mobile.study.home.mainpage.view.HomePageHeader.InterfaceC22307a
            /* renamed from: a */
            public final void mo88812a(View view2) {
                this.f82716a.m89149B9(view2);
            }
        });
        this.f82469h.getBannerView().setCallback(this.f82483v);
        this.f82474m.addOnPageChangeListener(this.f82481t);
        this.f82472k.setOnFuncCallback(this.f82479r);
        MainTabChangeManager.m66106g().m66109c(this, this);
        EventBus.getDefault().register(this);
        m89147y9();
    }

    /* renamed from: w9 */
    public final int m89163w9() {
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) this.f82466e.getLayoutParams()).getBehavior();
        if (behavior instanceof AppBarLayout.Behavior) {
            return ((AppBarLayout.Behavior) behavior).getTopAndBottomOffset();
        }
        return 0;
    }

    /* renamed from: z9 */
    private void m89148z9() throws Resources.NotFoundException {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        m89146x9(true);
        m89133E9();
        m89150D9();
        this.f82478q = true;
    }

    /* renamed from: D9 */
    public final void m89150D9() {
        if (!AccountManager.m97946E().m98012c0()) {
            MainPageConfig mainPageConfigM90224j = this.f82476o.m90224j();
            if (this.f82469h != null && mainPageConfigM90224j != null) {
                int i11 = MainPageConfigManager.m89116m().showHp_zhizhen;
                mainPageConfigM90224j.showHp_zhizhen = i11;
                HomePageHeader homePageHeader = this.f82469h;
                boolean z11 = true;
                if (i11 != 1) {
                    z11 = false;
                }
                homePageHeader.m88809i(z11);
            }
        }
    }

    /* renamed from: J9 */
    public final void m89155J9(MainPageTab tab) {
        if (MainPageConfigManager.m89126w(tab)) {
            this.f82472k.m90287d(C22462n.m89616a());
        } else if (MainPageConfigManager.m89125v(tab)) {
            this.f82472k.m90288e();
        } else {
            this.f82472k.setVisibility(8);
        }
    }

    /* renamed from: M9 */
    public final void m89158M9() {
        MobclickAgent.onEvent(C8104e.m30969l().m30979m(), "home-search");
        RecommendAdsData recommendAdsDataM90221g = this.f82476o.m90221g();
        if (recommendAdsDataM90221g != null && !C33960f.m137127c(recommendAdsDataM90221g.searchUrl)) {
            MainWebSearchActivity.m89266C5(getContext(), getString(C8207R.string.string_home_search_information), recommendAdsDataM90221g.searchUrl);
        } else {
            MainWebSearchActivity.m89266C5(getContext(), getString(C8207R.string.string_home_search_information), "https://m.chaoxing.com/mobile/searchbox");
        }
    }

    /* renamed from: N9 */
    public final void m89159N9() {
        C40496a.m164886b().mo31222a(new C22366b(getContext().getApplicationContext())).mo31205b(new C22365a());
    }

    /* renamed from: P9 */
    public final void m89161P9() {
        HubFragment hubFragmentMo4108a1;
        if ((getContext() instanceof InterfaceC2923f) && (getContext() instanceof InterfaceC2922e) && (hubFragmentMo4108a1 = ((InterfaceC2923f) getContext()).mo4108a1()) != null) {
            List<Fragment> fragments = hubFragmentMo4108a1.getChildFragmentManager().getFragments();
            if (!fragments.isEmpty()) {
                Fragment fragment = fragments.get(fragments.size() - 1);
                if (fragment instanceof MainPageUnitSecondFragment) {
                    ((MainPageUnitSecondFragment) fragment).m89545s9();
                    return;
                }
            }
            hubFragmentMo4108a1.m22179j9(MainPageUnitSecondFragment.m89541v9());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137133i()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.iv_write_note) {
            m89159N9();
        } else if (id2 == C8207R.id.iv_to_top) {
            m89154I9();
            m89153H9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f82476o = (MainPageViewModel) new ViewModelProvider(this).get(MainPageViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page2, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f82469h.m88804d(false);
    }

    @Subscribe
    public void onReceiveUpdateConfigEvent(C37970a event) {
        if (!AccountManager.m97946E().m98012c0()) {
            m89150D9();
            this.f82476o.m90228n(this.f82475n.m89450e());
            if (this.f82477p == 0 && C39327a.f143015U != 0) {
                m89146x9(false);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f82469h.m88804d(true);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: v9 */
    public final void m89162v9(NoteBook noteBook) {
        C7685b.m29117f(getContext()).m29130d(getActivity(), new C22367c(noteBook));
    }
}
