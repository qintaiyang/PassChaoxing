package com.chaoxing.mobile.study.home.mainpage2.school;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aivoiceui.p209ui.chat.widget.MaxHeightRecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.p235ui.MainTabChangeManager;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView;
import com.chaoxing.mobile.study.home.mainpage.view.banner.C22331e;
import com.chaoxing.mobile.study.home.mainpage2.school.C22479a;
import com.chaoxing.mobile.study.home.mainpage2.school.SchoolSupplyStationFragment;
import com.chaoxing.mobile.study.home.mainpage2.school.adapter.SchoolAppAdapter;
import com.chaoxing.mobile.study.home.mainpage2.school.adapter.SchoolColumnAdapter;
import com.chaoxing.mobile.study.home.mainpage2.school.adapter.SchoolRecentAppAdapter;
import com.chaoxing.mobile.study.home.mainpage2.school.bean.SchoolColumn;
import com.chaoxing.mobile.study.home.mainpage2.school.bean.SchoolData;
import com.chaoxing.mobile.study.home.mainpage2.school.viewmodel.SchoolSupplyStationViewModel;
import com.chaoxing.mobile.study.util.C22674c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.p434rd.animation.type.C29916b;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import m70.C37690b;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p551en.C32855a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolSupplyStationFragment extends MainPageBaseFragment implements C22479a.a, View.OnClickListener, MainTabChangeManager.InterfaceC17060a {

    /* renamed from: i */
    public SchoolNestedScrollView f82924i;

    /* renamed from: j */
    public LinearLayout f82925j;

    /* renamed from: k */
    public SwipeRecyclerView f82926k;

    /* renamed from: l */
    public TextView f82927l;

    /* renamed from: m */
    public BannerView f82928m;

    /* renamed from: n */
    public MaxHeightRecyclerView f82929n;

    /* renamed from: o */
    public MaxHeightRecyclerView f82930o;

    /* renamed from: p */
    public LinearLayout f82931p;

    /* renamed from: q */
    public SchoolRecentAppAdapter f82932q;

    /* renamed from: r */
    public SchoolColumnAdapter f82933r;

    /* renamed from: s */
    public SchoolAppAdapter f82934s;

    /* renamed from: t */
    public SchoolSupplyStationViewModel f82935t;

    /* renamed from: u */
    public final Observer<List<Resource>> f82936u = new Observer() { // from class: nn.i
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f140357a.m89737I9((List) obj);
        }
    };

    /* renamed from: v */
    public final Observer<List<BannerBean>> f82937v = new Observer() { // from class: nn.j
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f140358a.m89735F9((List) obj);
        }
    };

    /* renamed from: w */
    public final Observer<DataModel<SchoolData>> f82938w = new Observer() { // from class: nn.k
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f140359a.m89738J9((DataModel) obj);
        }
    };

    /* renamed from: x */
    public final Observer<List<Resource>> f82939x = new Observer() { // from class: nn.l
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            this.f140360a.m89734E9((List) obj);
        }
    };

    /* renamed from: y */
    public final BannerView.C22325e f82940y = new C22478a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.SchoolSupplyStationFragment$a */
    public class C22478a extends BannerView.C22325e {
        public C22478a() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.C22325e, com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView.InterfaceC22324d
        /* renamed from: a */
        public void mo53920a(int position) {
            BannerBean bannerBeanM89787f = SchoolSupplyStationFragment.this.f82935t.m89787f(position);
            if (bannerBeanM89787f == null || bannerBeanM89787f.getChannel() == null) {
                return;
            }
            new C21234p().m83857i(SchoolSupplyStationFragment.this.requireContext(), SchoolSupplyStationFragment.this, bannerBeanM89787f.getChannel());
        }
    }

    /* renamed from: C9 */
    private void m89722C9() {
        this.f82935t.m89790i().observe(getViewLifecycleOwner(), this.f82936u);
        this.f82935t.m89789h().observe(getViewLifecycleOwner(), this.f82937v);
        this.f82935t.m89793l().observe(getViewLifecycleOwner(), this.f82938w);
        this.f82935t.m89786e().observe(getViewLifecycleOwner(), this.f82939x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m89723H9(View view, int adapterPosition) {
        Resource resourceM89758n = this.f82932q.m89758n(adapterPosition);
        if (resourceM89758n != null) {
            new C21234p().m83857i(requireContext(), this, resourceM89758n);
            C22479a.m89746h().m89748e(resourceM89758n);
        }
    }

    /* renamed from: O9 */
    private void m89724O9() {
        this.f82926k.setLayoutManager(new GridLayoutManager(requireContext(), 4));
        SchoolRecentAppAdapter schoolRecentAppAdapter = new SchoolRecentAppAdapter(new ArrayList());
        this.f82932q = schoolRecentAppAdapter;
        this.f82926k.setAdapter(schoolRecentAppAdapter);
    }

    /* renamed from: y9 */
    public static /* synthetic */ void m89731y9(SchoolSupplyStationFragment schoolSupplyStationFragment) {
        int height = schoolSupplyStationFragment.f82924i.getHeight() - schoolSupplyStationFragment.f82931p.getHeight();
        schoolSupplyStationFragment.f82929n.setMaxHeight(height);
        schoolSupplyStationFragment.f82930o.setMaxHeight(height);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.school.C22479a.a
    /* renamed from: C7 */
    public void mo89712C7() {
        this.f82935t.m89791j();
    }

    /* renamed from: D9 */
    public final void m89733D9(View view, int adapterPosition) {
        Resource resourceM89753n = this.f82934s.m89753n(adapterPosition);
        if (resourceM89753n != null) {
            new C21234p().m83857i(requireContext(), this, resourceM89753n);
            C22479a.m89746h().m89748e(resourceM89753n);
        }
    }

    /* renamed from: E9 */
    public final void m89734E9(List<Resource> resourceList) {
        this.f82934s.m89754o(resourceList);
    }

    /* renamed from: F9 */
    public final void m89735F9(List<BannerBean> bannerList) {
        if (bannerList == null || bannerList.isEmpty()) {
            this.f82928m.m88915o();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<BannerBean> it = bannerList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getImgUrl());
        }
        this.f82928m.m88909A(arrayList);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: G9 */
    public final void m89736G9(View view, int adapterPosition) {
        SchoolColumn schoolColumnM89755n = this.f82933r.m89755n(adapterPosition);
        if (schoolColumnM89755n != null) {
            this.f82935t.m89795n(schoolColumnM89755n);
            this.f82933r.notifyDataSetChanged();
        }
    }

    /* renamed from: I9 */
    public final void m89737I9(List<Resource> resourceList) {
        this.f82932q.m89761q(resourceList);
        this.f82927l.setVisibility((resourceList == null || resourceList.isEmpty()) ? 0 : 8);
    }

    /* renamed from: J9 */
    public final void m89738J9(DataModel<SchoolData> dataModel) {
        if (dataModel != null && dataModel.getData() != null) {
            this.f82933r.m89757p(dataModel.getData().getLanmu());
        }
        m89739K9();
    }

    /* renamed from: K9 */
    public final void m89739K9() {
        this.f82924i.post(new Runnable() { // from class: nn.h
            @Override // java.lang.Runnable
            public final void run() {
                SchoolSupplyStationFragment.m89731y9(this.f140356a);
            }
        });
    }

    /* renamed from: L9 */
    public final void m89740L9() {
        this.f82928m.setCornerRadius((int) C6514d.m23592a(requireContext(), 8.0f));
        this.f82928m.setIndicatorNormalColor(C29916b.f113391i);
        this.f82928m.setIndicatorSelectedColor("#0099ff");
        this.f82928m.setIndicatorWidth(4.0f);
        this.f82928m.setIndicatorHeight(4.0f);
        this.f82928m.setIndicatorSelectedWidth(4.0f);
        this.f82928m.setIndicatorMargin(5.0f);
        this.f82928m.setIntervalTime(C37690b.f138800r);
        this.f82928m.setImageLoader(new C22331e());
        this.f82928m.setAutoPlay(true);
        this.f82928m.setAspectRatio(3.2f);
        this.f82928m.m88924x(14, 0, 0, 8);
        this.f82928m.m88915o();
    }

    /* renamed from: M9 */
    public final void m89741M9() {
        this.f82930o.setLayoutManager(new LinearLayoutManager(requireContext()));
        SchoolAppAdapter schoolAppAdapter = new SchoolAppAdapter();
        this.f82934s = schoolAppAdapter;
        this.f82930o.setAdapter(schoolAppAdapter);
    }

    /* renamed from: N9 */
    public final void m89742N9() {
        this.f82929n.setLayoutManager(new LinearLayoutManager(requireContext()));
        SchoolColumnAdapter schoolColumnAdapter = new SchoolColumnAdapter(this.f82935t.m89794m());
        this.f82933r = schoolColumnAdapter;
        this.f82929n.setAdapter(schoolColumnAdapter);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        this.f82935t.m89791j();
        this.f82935t.m89788g();
        this.f82935t.m89792k();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: o9 */
    public void mo88608o9(boolean isVisible) {
        if (isVisible) {
            this.f82928m.m88912D();
        } else {
            this.f82928m.m88913E();
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f82924i = (SchoolNestedScrollView) view.findViewById(C8207R.id.view_nested_scroll);
        this.f82925j = (LinearLayout) view.findViewById(C8207R.id.ll_my_app);
        this.f82926k = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_recent_app);
        this.f82927l = (TextView) view.findViewById(C8207R.id.tv_recent_app_empty);
        this.f82928m = (BannerView) view.findViewById(C8207R.id.view_banner);
        this.f82929n = (MaxHeightRecyclerView) view.findViewById(C8207R.id.rv_school_column);
        this.f82930o = (MaxHeightRecyclerView) view.findViewById(C8207R.id.rv_school_app);
        this.f82931p = (LinearLayout) view.findViewById(C8207R.id.ll_feedback);
        this.f82925j.setOnClickListener(this);
        this.f82931p.setOnClickListener(this);
        this.f82928m.setCallback(this.f82940y);
        this.f82926k.setOnItemClickListener(new InterfaceC37621c() { // from class: nn.m
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view2, int i11) {
                this.f140361a.m89723H9(view2, i11);
            }
        });
        this.f82929n.setOnItemClickListener(new InterfaceC37621c() { // from class: nn.n
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view2, int i11) {
                this.f140362a.m89736G9(view2, i11);
            }
        });
        this.f82930o.setOnItemClickListener(new InterfaceC37621c() { // from class: nn.o
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view2, int i11) {
                this.f140363a.m89733D9(view2, i11);
            }
        });
        C22479a.m89746h().m89747d(this);
        EventBus.getDefault().register(this);
        MainTabChangeManager.m66106g().m66109c(this, this);
        m89722C9();
        m89721B9();
    }

    /* renamed from: B9 */
    private void m89721B9() {
        m89739K9();
        m89724O9();
        m89740L9();
        m89742N9();
        m89741M9();
    }

    @Override // com.chaoxing.mobile.main.p235ui.MainTabChangeManager.InterfaceC17060a
    /* renamed from: R8 */
    public void mo66115R8(String tabId) {
        if (MainTabChangeManager.m66107h(tabId) && m88606l9()) {
            this.f82928m.m88912D();
        } else {
            this.f82928m.m88913E();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f82925j) {
            SchoolRecentAppActivity.m89711l5(requireContext());
        } else if (v11 == this.f82931p) {
            C22674c.m90872c(requireContext(), "反馈", "http://16q.cn/Yt9sdb");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f82935t = (SchoolSupplyStationViewModel) new ViewModelProvider(this).get(SchoolSupplyStationViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_school_supply_station, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        C22479a.m89746h().m89752j(this);
        super.onDestroyView();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f82928m.m88913E();
    }

    @Subscribe
    public void onReceiveRightFuncEvent(C32855a event) {
        if (C32855a.m133669c(event)) {
            this.f82935t.m89788g();
            this.f82935t.m89792k();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f82928m.m88912D();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
