package com.chaoxing.mobile.study.home.mainpage2.video;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.utils.NetworkHelper;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.NoScrollViewPager;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.MainZhiVideoFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.adapter.MainZhiVideoPagerAdapter;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabel;
import com.chaoxing.mobile.study.home.mainpage2.video.player.C22513a;
import com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.MainZhiVideoViewModel;
import com.chaoxing.mobile.study.home.mainpage2.videocategory.ZhiVideoChannelSortActivity;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import e20.InterfaceC32703g;
import i20.InterfaceC33815h;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1021vm.InterfaceC40765d;
import sn.C40075a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainZhiVideoFragment extends MainPageBaseFragment implements InterfaceC33815h, MainPageIndicator.InterfaceC22574c {

    /* renamed from: s */
    public static final String f82983s = "3415a2ab-3b0f-49ab-861e-6df47be52596";

    /* renamed from: i */
    public Activity f82984i;

    /* renamed from: j */
    public SmartRefreshLayout f82985j;

    /* renamed from: k */
    public MainPageIndicator f82986k;

    /* renamed from: l */
    public NoScrollViewPager f82987l;

    /* renamed from: m */
    public MainZhiVideoPagerAdapter f82988m;

    /* renamed from: n */
    public MainZhiVideoViewModel f82989n;

    /* renamed from: o */
    public NetworkHelper f82990o;

    /* renamed from: p */
    public final NetworkHelper.InterfaceC8035a f82991p = new NetworkHelper.InterfaceC8035a() { // from class: qn.b
        @Override // com.chaoxing.libhtmleditor.utils.NetworkHelper.InterfaceC8035a
        /* renamed from: a */
        public final void mo30656a(int i11) {
            MainZhiVideoFragment.m89804s9(this.f142962a, i11);
        }
    };

    /* renamed from: q */
    public final Observer<List<VideoLabel>> f82992q = new C22494a();

    /* renamed from: r */
    public final InterfaceC40765d f82993r = new C22495b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.MainZhiVideoFragment$a */
    public class C22494a implements Observer<List<VideoLabel>> {
        public C22494a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<VideoLabel> videoLabelList) {
            MainZhiVideoFragment.this.f82988m.setData(videoLabelList);
            MainZhiVideoFragment.this.f82986k.m90281f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.MainZhiVideoFragment$b */
    public class C22495b implements InterfaceC40765d {
        public C22495b() {
        }

        @Override // p1021vm.InterfaceC40765d
        /* renamed from: b */
        public void mo89099b(boolean success) {
            if (MainZhiVideoFragment.this.f82985j != null) {
                MainZhiVideoFragment.this.f82985j.mo121830F(success);
            }
        }

        @Override // p1021vm.InterfaceC40765d
        /* renamed from: a */
        public void mo89098a() {
        }
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m89804s9(MainZhiVideoFragment mainZhiVideoFragment, int i11) {
        if (i11 == 2) {
            C6518a.m23606k(mainZhiVideoFragment.f82984i, "当前为非Wi-Fi环境，请注意流量消耗").m23623s();
        } else {
            mainZhiVideoFragment.getClass();
        }
    }

    /* renamed from: A9 */
    private void m89803A9() {
        NetworkHelper networkHelper = this.f82990o;
        if (networkHelper != null) {
            networkHelper.m30655e();
        }
    }

    private void initView(View view) throws Resources.NotFoundException {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(C8207R.id.srf_main_video);
        this.f82985j = smartRefreshLayout;
        smartRefreshLayout.mo121871i0(false);
        this.f82985j.mo121859c0(false);
        this.f82985j.mo121873j0(false);
        MainPageIndicator mainPageIndicator = (MainPageIndicator) view.findViewById(C8207R.id.indicator_main_video);
        this.f82986k = mainPageIndicator;
        mainPageIndicator.setShowMoreButton(true);
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) view.findViewById(C8207R.id.vp_main_video);
        this.f82987l = noScrollViewPager;
        noScrollViewPager.setNoScroll(true);
        this.f82988m = new MainZhiVideoPagerAdapter(getChildFragmentManager());
        this.f82987l.setOffscreenPageLimit(4);
        this.f82987l.setAdapter(this.f82988m);
        this.f82986k.setupWithViewPager(this.f82987l);
        this.f82987l.setCurrentItem(0);
    }

    /* renamed from: x9 */
    public static MainZhiVideoFragment m89809x9() {
        return new MainZhiVideoFragment();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator.InterfaceC22574c
    /* renamed from: E */
    public void mo89100E(View view) {
        ZhiVideoChannelSortActivity.m89950f5(this.f82984i, this.f82989n.m89930b());
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        this.f82989n.m89931c();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: o9 */
    public void mo88608o9(boolean isVisible) {
        MainZhiVideoPagerAdapter mainZhiVideoPagerAdapter;
        if (isVisible) {
            m89810y9();
        } else {
            m89803A9();
        }
        if (isVisible || (mainZhiVideoPagerAdapter = this.f82988m) == null) {
            return;
        }
        Fragment fragmentM89839d = mainZhiVideoPagerAdapter.m89839d(this.f82987l.getCurrentItem());
        if (fragmentM89839d instanceof ZhiVideoListFragment) {
            ((ZhiVideoListFragment) fragmentM89839d).mo88608o9(false);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C22513a.m89898e(this.f82984i);
        EventBus.getDefault().unregister(this);
        m89803A9();
        super.onDestroyView();
    }

    @Subscribe
    public void onReceiveLabelRefreshEvent(C40075a event) throws Resources.NotFoundException {
        if (event != null) {
            this.f82988m.setData(event.f146072a);
            this.f82986k.m90281f();
            this.f82987l.setCurrentItem(0);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: q9 */
    public void mo88610q9() {
        MainZhiVideoPagerAdapter mainZhiVideoPagerAdapter = this.f82988m;
        if (mainZhiVideoPagerAdapter != null) {
            Fragment fragmentM89839d = mainZhiVideoPagerAdapter.m89839d(this.f82987l.getCurrentItem());
            if (fragmentM89839d instanceof ZhiVideoListFragment) {
                ZhiVideoListFragment zhiVideoListFragment = (ZhiVideoListFragment) fragmentM89839d;
                zhiVideoListFragment.m89831J9(this.f82993r);
                zhiVideoListFragment.m89830G9();
            }
        }
    }

    /* renamed from: y9 */
    public final void m89810y9() {
        if (this.f82990o == null) {
            this.f82990o = new NetworkHelper(this.f82984i);
        }
        this.f82990o.m30654d(this.f82991p);
        this.f82990o.m30653c();
    }

    /* renamed from: z9 */
    public final void m89811z9() {
        this.f82989n.m89933e().observe(getViewLifecycleOwner(), this.f82992q);
    }

    /* renamed from: w9 */
    private void m89808w9() {
        EventBus.getDefault().register(this);
        this.f82985j.mo121848U(this);
        this.f82986k.setOnIndicatorCallback(this);
    }

    @Override // i20.InterfaceC33815h
    /* renamed from: Q7 */
    public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
        mo88610q9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f82984i = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f82989n = (MainZhiVideoViewModel) new ViewModelProvider(this).get(MainZhiVideoViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_video, container, false);
        initView(viewInflate);
        m89811z9();
        m89808w9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
