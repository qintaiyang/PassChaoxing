package com.chaoxing.mobile.study.home.mainpage2;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.NoScrollViewPager;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageRecommendFragment;
import com.chaoxing.mobile.study.home.mainpage2.event.MainToTopClickEvent;
import com.chaoxing.mobile.study.home.mainpage2.microread.MainPageMicroReadPagerAdapter;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.MicroReadChannelActivity;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageMicroReadViewModel;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator;
import com.chaoxing.mobile.study.home.mainpage2.widget.NestedScrollLayout;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24063d;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import e20.InterfaceC32703g;
import i20.InterfaceC33815h;
import java.util.ArrayList;
import java.util.List;
import kn.C35321a;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1021vm.InterfaceC40765d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageMicroReadFragment extends MainPageBaseFragment implements InterfaceC33815h {

    /* renamed from: u */
    public static final int f82494u = 16;

    /* renamed from: i */
    public NestedScrollLayout f82495i;

    /* renamed from: j */
    public SmartRefreshLayout f82496j;

    /* renamed from: k */
    public MainPageIndicator f82497k;

    /* renamed from: l */
    public NoScrollViewPager f82498l;

    /* renamed from: m */
    public MainPageMicroReadPagerAdapter f82499m;

    /* renamed from: n */
    public MainPageMicroReadViewModel f82500n;

    /* renamed from: o */
    public final InterfaceC24063d f82501o = new C22374a();

    /* renamed from: p */
    public final MainPageIndicator.InterfaceC22574c f82502p = new C22375b();

    /* renamed from: q */
    public final Observer<List<ChannelItem>> f82503q = new C22376c();

    /* renamed from: r */
    public final Observer<List<ChannelItem>> f82504r = new C22377d();

    /* renamed from: s */
    public InterfaceC40765d f82505s = new C22378e();

    /* renamed from: t */
    public final InterfaceC8103d f82506t = new C22379f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C22373a();
        public int scrollMode;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageMicroReadFragment$Params$a */
        public class C22373a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params(int scrollMode) {
            this.scrollMode = scrollMode;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.scrollMode);
        }

        public Params(Parcel in2) {
            this.scrollMode = in2.readInt();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageMicroReadFragment$a */
    public class C22374a implements InterfaceC24063d {
        public C22374a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24063d
        /* renamed from: a */
        public void mo89188a() {
            MainPageMicroReadFragment.this.f82500n.m90168e(MainPageMicroReadFragment.this.f82499m.m89549d());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageMicroReadFragment$b */
    public class C22375b implements MainPageIndicator.InterfaceC22574c {
        public C22375b() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator.InterfaceC22574c
        /* renamed from: E */
        public void mo89100E(View view) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            MainPageMicroReadFragment.this.startActivityForResult(new Intent(MainPageMicroReadFragment.this.getActivity(), (Class<?>) MicroReadChannelActivity.class), 16);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageMicroReadFragment$c */
    public class C22376c implements Observer<List<ChannelItem>> {
        public C22376c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ChannelItem> channelItemList) throws Resources.NotFoundException {
            MainPageMicroReadFragment.this.m89185G9(channelItemList);
            MainPageMicroReadFragment.this.f82500n.m90176m();
            MainPageMicroReadFragment.this.m89182B9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageMicroReadFragment$d */
    public class C22377d implements Observer<List<ChannelItem>> {
        public C22377d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ChannelItem> channelItemList) throws Resources.NotFoundException {
            MainPageMicroReadFragment.this.m89185G9(channelItemList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageMicroReadFragment$e */
    public class C22378e implements InterfaceC40765d {
        public C22378e() {
        }

        @Override // p1021vm.InterfaceC40765d
        /* renamed from: b */
        public void mo89099b(boolean success) {
            if (MainPageMicroReadFragment.this.f82496j != null) {
                MainPageMicroReadFragment.this.f82496j.mo121830F(success);
            }
        }

        @Override // p1021vm.InterfaceC40765d
        /* renamed from: a */
        public void mo89098a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageMicroReadFragment$f */
    public class C22379f extends C8115p {
        public C22379f() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (MainPageMicroReadFragment.this.m88606l9()) {
                MainPageMicroReadFragment.this.m89183E9(true);
                if (MainPageMicroReadFragment.this.f82500n.m90172i() == null) {
                    MainPageMicroReadFragment.this.f82500n.m90176m();
                }
                MainPageMicroReadFragment.this.m89182B9(false);
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            if (MainPageMicroReadFragment.this.m88606l9()) {
                MainPageMicroReadFragment.this.m89183E9(false);
            }
        }
    }

    /* renamed from: E9 */
    public final void m89183E9(boolean isAppForeground) {
        for (int i11 = 0; i11 < this.f82499m.getCount(); i11++) {
            Fragment item = this.f82499m.getItem(i11);
            if (item instanceof MainPageRecommendFragment) {
                if (isAppForeground) {
                    ((MainPageRecommendFragment) item).m88647Y9(getActivity());
                } else {
                    ((MainPageRecommendFragment) item).m88646X9(getActivity());
                }
            }
        }
    }

    /* renamed from: C9 */
    public static MainPageMicroReadFragment m89171C9() {
        return m89172D9(new Params(0));
    }

    /* renamed from: D9 */
    public static MainPageMicroReadFragment m89172D9(Params params) {
        MainPageMicroReadFragment mainPageMicroReadFragment = new MainPageMicroReadFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        mainPageMicroReadFragment.setArguments(bundle);
        return mainPageMicroReadFragment;
    }

    /* renamed from: H9 */
    private void m89173H9() {
        Fragment item = this.f82499m.getItem(this.f82498l.getCurrentItem());
        if (item instanceof MainPageRecommendFragment) {
            ((MainPageRecommendFragment) item).m88651da(false);
        }
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m89174s9(MainPageMicroReadFragment mainPageMicroReadFragment, boolean z11, Boolean bool) {
        if (bool == Boolean.TRUE) {
            int currentItem = mainPageMicroReadFragment.f82498l.getCurrentItem();
            for (int i11 = 0; i11 < mainPageMicroReadFragment.f82499m.getCount(); i11++) {
                Fragment item = mainPageMicroReadFragment.f82499m.getItem(i11);
                if (item instanceof MainPageRecommendFragment) {
                    if (currentItem == i11) {
                        ((MainPageRecommendFragment) item).onRefresh();
                    } else {
                        ((MainPageRecommendFragment) item).m88611r9(false);
                    }
                }
            }
            return;
        }
        if (z11) {
            Fragment item2 = mainPageMicroReadFragment.f82499m.getItem(mainPageMicroReadFragment.f82498l.getCurrentItem());
            if (item2 instanceof MainPageRecommendFragment) {
                ((MainPageRecommendFragment) item2).onRefresh();
                return;
            }
            return;
        }
        SmartRefreshLayout smartRefreshLayout = mainPageMicroReadFragment.f82496j;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo121849V();
        }
    }

    /* renamed from: B9 */
    public final void m89182B9(final boolean isForceLoad) {
        this.f82500n.m90177n().observe(this, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageMicroReadFragment.m89174s9(this.f82717a, isForceLoad, (Boolean) obj);
            }
        });
    }

    /* renamed from: F9 */
    public final void m89184F9() {
        this.f82500n.m90175l().observe(getViewLifecycleOwner(), this.f82503q);
        this.f82500n.m90173j().observe(getViewLifecycleOwner(), this.f82504r);
    }

    /* renamed from: G9 */
    public final void m89185G9(List<ChannelItem> channelList) throws Resources.NotFoundException {
        MainPageRecommendFragment mainPageRecommendFragmentM88625O9;
        if (channelList == null) {
            return;
        }
        boolean z11 = channelList.size() != this.f82499m.m89549d().size();
        ArrayList arrayList = new ArrayList();
        for (ChannelItem channelItem : channelList) {
            if (z11) {
                mainPageRecommendFragmentM88625O9 = MainPageRecommendFragment.m88625O9(channelItem);
            } else {
                Fragment fragmentM89550e = this.f82499m.m89550e(channelItem);
                mainPageRecommendFragmentM88625O9 = fragmentM89550e instanceof MainPageRecommendFragment ? (MainPageRecommendFragment) fragmentM89550e : MainPageRecommendFragment.m88625O9(channelItem);
            }
            mainPageRecommendFragmentM88625O9.m88653fa(this.f82505s);
            arrayList.add(mainPageRecommendFragmentM88625O9);
        }
        this.f82498l.setOffscreenPageLimit(channelList.size());
        this.f82499m.m89551f(arrayList, channelList);
        this.f82497k.m90281f();
        this.f82498l.setCurrentItem(0);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        this.f82500n.m90174k();
    }

    @Subscribe
    public void onReceiveChannelChangeEvent(C35321a event) {
        if (event == null || event.f133356a == null) {
            return;
        }
        this.f82500n.m90178p(this.f82499m.m89549d(), event.f133356a);
    }

    @Subscribe
    public void onReceiveToTopClickEvent(MainToTopClickEvent event) {
        if (event == null || event.f82724a != MainToTopClickEvent.From.MicroRead) {
            return;
        }
        m89173H9();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        this.f82495i = (NestedScrollLayout) view.findViewById(C8207R.id.view_nested_scroll);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(C8207R.id.srf_micro_read);
        this.f82496j = smartRefreshLayout;
        smartRefreshLayout.mo121871i0(false);
        this.f82496j.mo121881n0(true);
        this.f82496j.mo121859c0(false);
        this.f82496j.mo121873j0(false);
        this.f82497k = (MainPageIndicator) view.findViewById(C8207R.id.indicator_micro_read);
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) view.findViewById(C8207R.id.vp_main_micro_read);
        this.f82498l = noScrollViewPager;
        noScrollViewPager.setNoScroll(true);
        MainPageMicroReadPagerAdapter mainPageMicroReadPagerAdapter = new MainPageMicroReadPagerAdapter(getChildFragmentManager());
        this.f82499m = mainPageMicroReadPagerAdapter;
        this.f82498l.setAdapter(mainPageMicroReadPagerAdapter);
        this.f82497k.setupWithViewPager(this.f82498l);
        this.f82498l.setCurrentItem(0);
        this.f82496j.mo121848U(this);
        this.f82497k.setOnIndicatorCallback(this.f82502p);
        EventBus.getDefault().register(this);
        C8104e.m30969l().m30971d(this.f82506t);
        AccountManager.m97946E().m98023m(this, this.f82501o);
        m89184F9();
        Params params = getArguments() != null ? (Params) getArguments().getParcelable("params") : null;
        if (params != null) {
            this.f82495i.setMode(params.scrollMode);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: q9 */
    public void mo88610q9() {
        if (this.f82499m.getItem(this.f82498l.getCurrentItem()) instanceof MainPageRecommendFragment) {
            m89182B9(true);
        }
    }

    @Override // i20.InterfaceC33815h
    /* renamed from: Q7 */
    public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
        mo88610q9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f82500n = (MainPageMicroReadViewModel) new ViewModelProvider(this).get(MainPageMicroReadViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_micro_read, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        C8104e.m30969l().m30988v(this.f82506t);
        super.onDestroyView();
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
