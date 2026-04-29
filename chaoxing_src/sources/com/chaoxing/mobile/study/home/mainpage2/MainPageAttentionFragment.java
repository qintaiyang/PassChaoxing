package com.chaoxing.mobile.study.home.mainpage2;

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
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.NoScrollViewPager;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.note.p238ui.AttentionDynamicListFragment;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.event.MainToTopClickEvent;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageAttentionViewModel;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.p267ui.PersonGroupFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import e20.InterfaceC32703g;
import i20.InterfaceC33815h;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1021vm.InterfaceC40765d;
import p723ks.C37258c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageAttentionFragment extends MainPageBaseFragment implements InterfaceC33815h {

    /* renamed from: i */
    public Activity f82437i;

    /* renamed from: j */
    public SmartRefreshLayout f82438j;

    /* renamed from: k */
    public MainPageIndicator f82439k;

    /* renamed from: l */
    public NoScrollViewPager f82440l;

    /* renamed from: m */
    public AttentionPagerAdapter f82441m;

    /* renamed from: n */
    public MainPageAttentionViewModel f82442n;

    /* renamed from: o */
    public MainPageIndicator.InterfaceC22574c f82443o = new C22360c();

    /* renamed from: p */
    public InterfaceC24057a f82444p = new C22361d();

    /* renamed from: q */
    public View.OnClickListener f82445q = new ViewOnClickListenerC22362e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AttentionPagerAdapter extends FragmentStatePagerAdapter {

        /* renamed from: a */
        public List<NoteGroup> f82446a;

        /* renamed from: b */
        public List<C22357a> f82447b;

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object object) {
            return -2;
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageAttentionFragment$AttentionPagerAdapter$a */
        public static class C22357a {

            /* renamed from: a */
            public Fragment f82448a;

            /* renamed from: b */
            public int f82449b;

            public C22357a(Fragment fragment, int position) {
                this.f82448a = fragment;
                this.f82449b = position;
            }
        }

        /* renamed from: c */
        public Fragment m89096c(int position) {
            if (position < 0 || position >= this.f82447b.size()) {
                return null;
            }
            return this.f82447b.get(position).f82448a;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            this.f82447b.set(position, null);
            super.destroyItem(container, position, object);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<NoteGroup> list = this.f82446a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            return AttentionDynamicListFragment.m67925ub(this.f82446a.get(position), false);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int position) {
            List<NoteGroup> list;
            return (position < 0 || (list = this.f82446a) == null || list.size() <= position) ? "" : this.f82446a.get(position).getName();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            while (this.f82447b.size() <= position) {
                this.f82447b.add(null);
            }
            Fragment fragment = (Fragment) super.instantiateItem(container, position);
            this.f82447b.set(position, new C22357a(fragment, position));
            return fragment;
        }

        public void setData(List<NoteGroup> list) {
            this.f82446a.clear();
            if (list != null) {
                this.f82446a.addAll(list);
            }
            notifyDataSetChanged();
        }

        public AttentionPagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
            this.f82446a = new ArrayList();
            this.f82447b = new ArrayList();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageAttentionFragment$a */
    public class C22358a implements Observer<List<NoteGroup>> {
        public C22358a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<NoteGroup> noteGroupList) throws Resources.NotFoundException {
            MainPageAttentionFragment.this.m89093B9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageAttentionFragment$b */
    public class C22359b implements InterfaceC40765d {
        public C22359b() {
        }

        @Override // p1021vm.InterfaceC40765d
        /* renamed from: b */
        public void mo89099b(boolean success) {
            if (MainPageAttentionFragment.this.f82438j != null) {
                MainPageAttentionFragment.this.f82438j.mo121849V();
            }
        }

        @Override // p1021vm.InterfaceC40765d
        /* renamed from: a */
        public void mo89098a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageAttentionFragment$c */
    public class C22360c implements MainPageIndicator.InterfaceC22574c {
        public C22360c() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.widget.MainPageIndicator.InterfaceC22574c
        /* renamed from: E */
        public void mo89100E(View view) {
            Bundle bundle = new Bundle();
            bundle.putString("title", MainPageAttentionFragment.this.getString(C8207R.string.pcenter_message_my_Persongroup));
            C8107h.m31046a(MainPageAttentionFragment.this.f82437i, PersonGroupFragment.class, bundle);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageAttentionFragment$d */
    public class C22361d extends C24062c0 {
        public C22361d() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            if (MainPageAttentionFragment.this.m88605k9()) {
                MainPageAttentionFragment.this.mo67968m9();
            }
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() throws Resources.NotFoundException {
            MainPageAttentionFragment.this.f82442n.m90159e().clear();
            MainPageAttentionFragment.this.m89093B9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageAttentionFragment$e */
    public class ViewOnClickListenerC22362e implements View.OnClickListener {
        public ViewOnClickListenerC22362e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Bundle bundle = new Bundle();
            bundle.putString("title", MainPageAttentionFragment.this.getString(C8207R.string.pcenter_message_my_Persongroup));
            C8107h.m31046a(MainPageAttentionFragment.this.f82437i, PersonGroupFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: A9 */
    public static MainPageAttentionFragment m89086A9() {
        return new MainPageAttentionFragment();
    }

    private void initView(View view) throws Resources.NotFoundException {
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(C8207R.id.srf_main_attention);
        this.f82438j = smartRefreshLayout;
        smartRefreshLayout.mo121871i0(false);
        this.f82438j.mo121859c0(false);
        this.f82438j.mo121873j0(false);
        this.f82439k = (MainPageIndicator) view.findViewById(C8207R.id.indicator_attention);
        NoScrollViewPager noScrollViewPager = (NoScrollViewPager) view.findViewById(C8207R.id.vp_main_attention);
        this.f82440l = noScrollViewPager;
        noScrollViewPager.setNoScroll(true);
        this.f82441m = new AttentionPagerAdapter(getChildFragmentManager());
        this.f82440l.setOffscreenPageLimit(4);
        this.f82440l.setAdapter(this.f82441m);
        this.f82439k.setupWithViewPager(this.f82440l);
        this.f82440l.setCurrentItem(0);
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m89087s9(MainPageAttentionFragment mainPageAttentionFragment, List list) throws Resources.NotFoundException {
        if (list == null) {
            mainPageAttentionFragment.getClass();
        } else if (mainPageAttentionFragment.f82442n.m90162h(list)) {
            mainPageAttentionFragment.m89093B9();
        }
    }

    /* renamed from: B9 */
    public final void m89093B9() throws Resources.NotFoundException {
        this.f82441m.setData(this.f82442n.m90159e());
        this.f82440l.setCurrentItem(0);
        this.f82439k.m90281f();
        this.f82439k.setCurrentItem(0);
    }

    @Subscribe
    public void onReceiveToTopClickEvent(MainToTopClickEvent event) {
        if (event.f82724a == MainToTopClickEvent.From.Attention) {
            Fragment fragmentM89096c = this.f82441m.m89096c(this.f82440l.getCurrentItem());
            if (fragmentM89096c instanceof AttentionDynamicListFragment) {
                ((AttentionDynamicListFragment) fragmentM89096c).m67960ec();
            }
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: q9 */
    public void mo88610q9() {
        AttentionPagerAdapter attentionPagerAdapter = this.f82441m;
        if (attentionPagerAdapter != null) {
            Fragment fragmentM89096c = attentionPagerAdapter.m89096c(this.f82440l.getCurrentItem());
            if (fragmentM89096c instanceof AttentionDynamicListFragment) {
                AttentionDynamicListFragment attentionDynamicListFragment = (AttentionDynamicListFragment) fragmentM89096c;
                attentionDynamicListFragment.m67941Kb();
                attentionDynamicListFragment.m67951Tb(new C22359b());
            }
        }
    }

    /* renamed from: x9 */
    public final void m89094x9() {
        this.f82442n.m90158d().observe(this, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                MainPageAttentionFragment.m89087s9(this.f82553a, (List) obj);
            }
        });
    }

    /* renamed from: y9 */
    public final void m89095y9() {
        this.f82442n.m90157c().observe(this, new C22358a());
    }

    /* renamed from: z9 */
    private void m89092z9() {
        EventBus.getDefault().register(this);
        this.f82438j.mo121848U(this);
        this.f82439k.setOnIndicatorCallback(this.f82443o);
        AccountManager.m97946E().m98021l(this, this.f82444p);
    }

    @Override // i20.InterfaceC33815h
    /* renamed from: Q7 */
    public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
        mo88610q9();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        m89095y9();
        m89094x9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f82437i = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f82442n = (MainPageAttentionViewModel) new ViewModelProvider(this).get(MainPageAttentionViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_attention, container, false);
        initView(viewInflate);
        m89092z9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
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

    @Subscribe
    public void refreshGroupTab(C37258c event) throws Resources.NotFoundException {
        if (m88605k9()) {
            if (this.f82442n.m90162h(C24207u.m98747O())) {
                m89093B9();
            }
        }
    }
}
