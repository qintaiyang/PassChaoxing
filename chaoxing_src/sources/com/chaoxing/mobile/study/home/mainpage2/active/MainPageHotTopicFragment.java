package com.chaoxing.mobile.study.home.mainpage2.active;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.C15859d2;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageHotTopicAdapter;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainHotGroup;
import com.chaoxing.mobile.study.home.mainpage2.active.viewmodel.MainPageHotViewModel;
import com.chaoxing.mobile.study.home.mainpage2.event.MainToTopClickEvent;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.mainpage2.widget.nested.NestedChildRecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p551en.C32856b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageHotTopicFragment extends MainPageBaseFragment implements SwipeRecyclerView.InterfaceC32249g {

    /* renamed from: i */
    public NestedChildRecyclerView f82598i;

    /* renamed from: j */
    public ProgressBar f82599j;

    /* renamed from: k */
    public LoadMoreFooter f82600k;

    /* renamed from: l */
    public MainPageHotTopicAdapter f82601l;

    /* renamed from: m */
    public LinearLayoutManager f82602m;

    /* renamed from: n */
    public MainPageHotViewModel f82603n;

    /* renamed from: o */
    public int f82604o;

    /* renamed from: p */
    public final MainPageHotTopicAdapter.InterfaceC22412a f82605p = new C22406b();

    /* renamed from: q */
    public final Observer<DataModel<List<Resource>>> f82606q = new C22407c();

    /* renamed from: r */
    public final Observer<Boolean> f82607r = new C22408d();

    /* renamed from: s */
    public final RecyclerView.OnScrollListener f82608s = new C22409e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageHotTopicFragment$a */
    public class C22405a extends AbstractC22299a {

        /* renamed from: a */
        public final /* synthetic */ MainHotGroup f82609a;

        /* renamed from: b */
        public final /* synthetic */ Resource f82610b;

        public C22405a(final MainHotGroup val$group, final Resource val$resource) {
            this.f82609a = val$group;
            this.f82610b = val$resource;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: f */
        public void mo59953f(String msg) {
            if (MainPageHotTopicFragment.this.isAdded()) {
                if (!C33960f.m137129e(msg)) {
                    C6518a.m23606k(MainPageHotTopicFragment.this.getContext(), msg).m23623s();
                }
                if (msg.equals("已加入过该小组") && this.f82609a.getJoinState() == 0) {
                    this.f82609a.setJoinState(1);
                    MainPageHotTopicFragment.this.m89332I9(this.f82610b);
                }
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: g */
        public void mo59954g() {
            if (MainPageHotTopicFragment.this.isAdded()) {
                C6518a.m23606k(MainPageHotTopicFragment.this.getContext(), "欢迎加入" + this.f82609a.getName() + "小组，快去留下你的足迹吧").m23623s();
                this.f82609a.setJoinState(1);
                MainPageHotTopicFragment.this.m89332I9(this.f82610b);
                GroupManager.m53092I(MainPageHotTopicFragment.this.getContext()).m53128Y(MainPageHotTopicFragment.this.getContext(), GroupManager.LoadMode.REFRESH);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: h */
        public void mo59955h(String msg) {
            if (MainPageHotTopicFragment.this.isAdded()) {
                if (C33960f.m137127c(msg)) {
                    msg = "请求发送失败";
                }
                C6518a.m23606k(MainPageHotTopicFragment.this.getContext(), msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: i */
        public void mo59956i(Group group, String msg) {
            if (MainPageHotTopicFragment.this.isAdded()) {
                if (C33960f.m137127c(msg)) {
                    msg = "您的申请已发送成功";
                }
                C6518a.m23606k(MainPageHotTopicFragment.this.getContext(), msg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageHotTopicFragment$b */
    public class C22406b implements MainPageHotTopicAdapter.InterfaceC22412a {
        public C22406b() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageHotTopicAdapter.InterfaceC22412a
        /* renamed from: a */
        public void mo89334a(Resource resource) {
            new C21234p().m83857i(MainPageHotTopicFragment.this.getContext(), MainPageHotTopicFragment.this, resource);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageHotTopicAdapter.InterfaceC22412a
        /* renamed from: b */
        public void mo89335b(Resource resource) {
            MainPageHotTopicFragment.this.m89330E9(resource);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageHotTopicAdapter.InterfaceC22412a
        /* renamed from: c */
        public void mo89336c(Resource resource) {
            SourceData sourceDataM89438c = MainPageHotTopicFragment.this.f82603n.m89438c(resource);
            if (sourceDataM89438c != null) {
                C13449m.m51828R(MainPageHotTopicFragment.this, sourceDataM89438c);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageHotTopicAdapter.InterfaceC22412a
        /* renamed from: d */
        public void mo89337d(Resource resource) {
            MainPageHotTopicFragment.this.m89331H9(resource);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageHotTopicAdapter.InterfaceC22412a
        /* renamed from: e */
        public void mo89338e(Resource resource) {
            MainHotGroup mainHotGroup;
            Topic showHotTopic;
            if ((resource.getContents() instanceof MainHotGroup) && (showHotTopic = (mainHotGroup = (MainHotGroup) resource.getContents()).getShowHotTopic()) != null) {
                MainPageHotTopicFragment.this.startActivity(TopicBodyFragment.m59468zc(MainPageHotTopicFragment.this.getContext(), mainHotGroup.getId(), mainHotGroup.getBbsid(), mainHotGroup.getName(), showHotTopic.getId(), showHotTopic.getUuid()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageHotTopicFragment$c */
    public class C22407c implements Observer<DataModel<List<Resource>>> {
        public C22407c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DataModel<List<Resource>> dataModel) {
            MainPageHotTopicFragment.this.m89314C9();
            if (dataModel == null) {
                return;
            }
            if (dataModel.getResult() == 1) {
                MainPageHotTopicFragment.this.f82601l.notifyDataSetChanged();
                MainPageHotTopicFragment.this.f82598i.m90303L(false, true ^ MainPageHotTopicFragment.this.f82603n.m89445j());
                MainPageHotTopicFragment.this.f82598i.stopScroll();
                MainPageHotTopicFragment.this.f82603n.m89442g(dataModel.getData());
            } else {
                MainPageHotTopicFragment.this.f82598i.m90302K();
            }
            MainPageHotTopicFragment.this.m89320M9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageHotTopicFragment$d */
    public class C22408d implements Observer<Boolean> {
        public C22408d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean refresh) {
            if (refresh == Boolean.TRUE) {
                MainPageHotTopicFragment.this.f82601l.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.MainPageHotTopicFragment$e */
    public class C22409e extends RecyclerView.OnScrollListener {
        public C22409e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            MainPageHotTopicFragment.this.m89320M9();
            MainPageHotTopicFragment.this.m89318J9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m89314C9() {
        this.f82599j.setVisibility(8);
    }

    /* renamed from: D9 */
    private void m89315D9() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        this.f82602m = linearLayoutManager;
        this.f82598i.setLayoutManager(linearLayoutManager);
        this.f82598i.m131438b(this.f82600k);
        this.f82598i.setLoadMoreView(this.f82600k);
        this.f82598i.setAutoLoadMore(true);
        m89333K9();
        this.f82600k.m31681c();
        MainPageHotTopicAdapter mainPageHotTopicAdapter = new MainPageHotTopicAdapter(this.f82603n.m89441f());
        this.f82601l = mainPageHotTopicAdapter;
        this.f82598i.setAdapter(mainPageHotTopicAdapter);
        this.f82601l.m89356u(this.f82605p);
        EventBus.getDefault().register(this);
        m89317G9();
    }

    /* renamed from: F9 */
    public static MainPageHotTopicFragment m89316F9() {
        return new MainPageHotTopicFragment();
    }

    /* renamed from: G9 */
    private void m89317G9() {
        this.f82603n.m89440e().observe(getViewLifecycleOwner(), this.f82606q);
        this.f82603n.m89443h().observe(getViewLifecycleOwner(), this.f82607r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m89318J9() {
        int iFindFirstVisibleItemPosition = this.f82602m.findFirstVisibleItemPosition();
        View viewFindViewByPosition = this.f82602m.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            if (this.f82604o == 1) {
                this.f82604o = 0;
                EventBus.getDefault().post(new C32856b(false));
                return;
            }
            return;
        }
        int height = (iFindFirstVisibleItemPosition * viewFindViewByPosition.getHeight()) - viewFindViewByPosition.getTop();
        if (height >= this.f82603n.m89444i()) {
            if (this.f82604o == 0) {
                this.f82604o = 1;
                EventBus.getDefault().post(new C32856b(true));
                return;
            }
            return;
        }
        if (height == 0 && this.f82604o == 1) {
            this.f82604o = 0;
            EventBus.getDefault().post(new C32856b(false));
        }
    }

    /* renamed from: L9 */
    private void m89319L9() {
        this.f82599j.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m89320M9() {
        if (this.f82600k == null) {
            return;
        }
        if (this.f82601l.getItemCount() == 0) {
            this.f82600k.m31681c();
            return;
        }
        if (this.f82598i.getAdapter() != null) {
            int itemCount = this.f82598i.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = this.f82602m.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - this.f82602m.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f82600k.m31681c();
            } else {
                this.f82600k.m31683e();
            }
        }
    }

    /* renamed from: B9 */
    public NestedChildRecyclerView m89329B9() {
        return this.f82598i;
    }

    /* renamed from: I9 */
    public final void m89332I9(Resource resource) {
        int iIndexOf = this.f82603n.m89441f().indexOf(resource);
        if (iIndexOf >= 0) {
            this.f82601l.notifyItemChanged(iIndexOf);
        }
    }

    /* renamed from: K9 */
    public final void m89333K9() {
        RecyclerView.ItemAnimator itemAnimator = this.f82598i.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setAddDuration(0L);
            itemAnimator.setChangeDuration(0L);
            itemAnimator.setMoveDuration(0L);
            itemAnimator.setRemoveDuration(0L);
            if (itemAnimator instanceof SimpleItemAnimator) {
                ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            }
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        this.f82603n.m89439d(true);
    }

    @Subscribe
    public void onReceiveToTopClickEvent(MainToTopClickEvent event) {
        if (event != null) {
            MainToTopClickEvent.From from = event.f82724a;
            if (from == MainToTopClickEvent.From.Record || from == MainToTopClickEvent.From.Future) {
                this.f82598i.scrollToPosition(0);
                this.f82604o = 0;
            }
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f82599j = (ProgressBar) view.findViewById(C8207R.id.pb_loading);
        this.f82598i = (NestedChildRecyclerView) view.findViewById(C8207R.id.rv_hot);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f82600k = loadMoreFooter;
        loadMoreFooter.setContentColor(Color.parseColor("#F5F6F8"));
        this.f82598i.addOnScrollListener(this.f82608s);
        this.f82598i.setLoadMoreListener(this);
        this.f82600k.mo31679a(this);
        m89315D9();
    }

    /* renamed from: E9 */
    public final void m89330E9(Resource resource) {
        if (!(resource.getContents() instanceof MainHotGroup)) {
            return;
        }
        MainHotGroup mainHotGroup = (MainHotGroup) resource.getContents();
        C15859d2 c15859d2M61111h = C15859d2.m61111h(getActivity(), mainHotGroup, getLoaderManager(), 1);
        C22405a c22405a = new C22405a(mainHotGroup, resource);
        c15859d2M61111h.m61116j(c22405a);
        c15859d2M61111h.m61114f(getView(), c22405a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* renamed from: H9 */
    public final void m89331H9(Resource resource) {
        Topic showHotTopic;
        ?? r12;
        if ((resource.getContents() instanceof MainHotGroup) && (showHotTopic = ((MainHotGroup) resource.getContents()).getShowHotTopic()) != 0) {
            if (showHotTopic.getIsPraise() != 1) {
                r12 = 1;
            } else {
                r12 = 0;
            }
            if (r12 != 0) {
                showHotTopic.setPraise_count(showHotTopic.getPraise_count() + 1);
            } else {
                showHotTopic.setPraise_count(Math.max(showHotTopic.getPraise_count() - 1, 0));
            }
            showHotTopic.setIsPraise(r12);
            m89332I9(resource);
            this.f82603n.m89446k(showHotTopic.getUuid(), r12).observe(this, new EmptyObserver());
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        m89319L9();
        this.f82603n.m89439d(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f82603n = (MainPageHotViewModel) new ViewModelProvider(this).get(MainPageHotViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_hot_topic, container, false);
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
}
