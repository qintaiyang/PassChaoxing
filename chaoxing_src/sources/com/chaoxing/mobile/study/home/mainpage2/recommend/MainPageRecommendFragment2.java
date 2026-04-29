package com.chaoxing.mobile.study.home.mainpage2.recommend;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.main.p235ui.MainTabChangeManager;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter;
import com.chaoxing.mobile.study.home.mainpage2.event.MainToTopClickEvent;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendNote;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendTopic;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageRecordViewModel;
import com.chaoxing.mobile.study.home.mainpage2.widget.LinearLayoutManagerCompat;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24063d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.List;
import java.util.Objects;
import jm.C35165e;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1162zn.InterfaceC41961a;
import p1162zn.ViewOnClickListenerC41964d;
import p551en.C32855a;
import p551en.C32856b;
import p770mj.C37762k;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageRecommendFragment2 extends MainPageBaseFragment implements SwipeRecyclerView.InterfaceC32249g, ViewOnClickListenerC41964d.a, MainTabChangeManager.InterfaceC17060a, View.OnClickListener {

    /* renamed from: i */
    public MainSwipeRecyclerView f82830i;

    /* renamed from: j */
    public View f82831j;

    /* renamed from: k */
    public LoadMoreFooter f82832k;

    /* renamed from: l */
    public MainPageEmptyView f82833l;

    /* renamed from: m */
    public MainPageRecordAdapter f82834m;

    /* renamed from: n */
    public LinearLayoutManagerCompat f82835n;

    /* renamed from: o */
    public MainPageRecordViewModel f82836o;

    /* renamed from: q */
    public ViewOnClickListenerC41964d f82838q;

    /* renamed from: r */
    public int f82839r;

    /* renamed from: p */
    public final C22476f f82837p = new C22476f();

    /* renamed from: s */
    public final InterfaceC24063d f82840s = new C22464a();

    /* renamed from: t */
    public final MainPageRecordAdapter.InterfaceC22422d f82841t = new C22465b();

    /* renamed from: u */
    public final RecyclerView.OnScrollListener f82842u = new C22466c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.MainPageRecommendFragment2$a */
    public class C22464a implements InterfaceC24063d {
        public C22464a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24063d
        /* renamed from: a */
        public void mo89188a() {
            if (MainPageRecommendFragment2.this.f82836o.m90198j()) {
                MainPageRecommendFragment2.this.m89623B9(false, false, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.MainPageRecommendFragment2$b */
    public class C22465b implements MainPageRecordAdapter.InterfaceC22422d {
        public C22465b() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: b */
        public void mo89240b(ResourceLog resourceLog) {
            MainPageRecommendFragment2.this.f82836o.m90191G(resourceLog);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: c */
        public void mo89241c(ResourceLog resourceLog) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendNote) {
                RecommendNote recommendNote = (RecommendNote) resource.getContents();
                Intent intent = new Intent(MainPageRecommendFragment2.this.getContext(), (Class<?>) ShowNoteActivity.class);
                intent.putExtra("createrId", recommendNote.getCreaterId());
                intent.putExtra("createrPuId", recommendNote.getCreaterPuid());
                intent.putExtra("noteId", recommendNote.getCid());
                intent.putExtra("enterMarkType", 1);
                intent.putExtra("isShowRecommend", true);
                intent.putExtra("canClickTitle", true);
                MainPageRecommendFragment2.this.startActivity(intent);
                C22476f.m89676a(resource.getCataid(), resource.getKey());
                C35165e.m139674k(resource.getCataid(), resource.getKey(), null);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: f */
        public void mo89244f(View view, ResourceLog resourceLog) {
            if (MainPageRecommendFragment2.this.f82838q == null) {
                MainPageRecommendFragment2 mainPageRecommendFragment2 = MainPageRecommendFragment2.this;
                mainPageRecommendFragment2.f82838q = new ViewOnClickListenerC41964d(mainPageRecommendFragment2.getContext());
                MainPageRecommendFragment2.this.f82838q.m169943h(MainPageRecommendFragment2.this);
            }
            MainPageRecommendFragment2.this.f82838q.m169944i(view, resourceLog);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: a */
        public void mo89239a(ResourceLog resourceLog) {
            ?? r12;
            int iMax;
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendNote) {
                RecommendNote recommendNote = (RecommendNote) resource.getContents();
                if (recommendNote.getIsPraise() != 1) {
                    r12 = 1;
                } else {
                    r12 = 0;
                }
                if (r12 != 0) {
                    iMax = recommendNote.getPraiseCount() + 1;
                } else {
                    iMax = Math.max(recommendNote.getPraiseCount() - 1, 0);
                }
                recommendNote.setPraiseCount(iMax);
                if (r12 != 0) {
                    recommendNote.addS_praisecount(1);
                } else {
                    recommendNote.delS_praisecount(1);
                }
                recommendNote.setIsPraise(r12);
                MainPageRecommendFragment2.this.f82834m.m89479L(resourceLog);
                MainPageRecommendFragment2.this.f82836o.m90188D(recommendNote.getCid(), r12).observe(MainPageRecommendFragment2.this, new EmptyObserver());
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: d */
        public void mo89242d(ResourceLog resourceLog) {
            SourceData sourceDataM89673a = C22475e.m89673a(MainPageRecommendFragment2.this.getContext(), resourceLog.getResource());
            if (sourceDataM89673a != null) {
                C13449m.m51828R(MainPageRecommendFragment2.this, sourceDataM89673a);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: e */
        public void mo89243e(ResourceLog resourceLog) {
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendTopic) {
                RecommendTopic recommendTopic = (RecommendTopic) resource.getContents();
                MainPageRecommendFragment2.this.startActivity(TopicBodyFragment.m59468zc(MainPageRecommendFragment2.this.getContext(), recommendTopic.getCircleId(), recommendTopic.getBbsid(), recommendTopic.getCircleName(), 0L, recommendTopic.getUuid()));
                C22476f.m89676a(resource.getCataid(), resource.getKey());
                C35165e.m139674k(resource.getCataid(), resource.getKey(), recommendTopic.getUuid());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: g */
        public void mo89245g(ResourceLog resourceLog) throws NumberFormatException {
            ?? r12;
            int iMax;
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendTopic) {
                RecommendTopic recommendTopic = (RecommendTopic) resource.getContents();
                if (recommendTopic.getIsPraise() != 1) {
                    r12 = 1;
                } else {
                    r12 = 0;
                }
                if (r12 != 0) {
                    iMax = recommendTopic.getPraiseCount() + 1;
                } else {
                    iMax = Math.max(recommendTopic.getPraiseCount() - 1, 0);
                }
                recommendTopic.setPraiseCount(iMax);
                if (r12 != 0) {
                    recommendTopic.addS_praisecount(1);
                } else {
                    recommendTopic.delS_praisecount(1);
                }
                recommendTopic.setIsPraise(r12);
                MainPageRecommendFragment2.this.f82834m.m89479L(resourceLog);
                MainPageRecommendFragment2.this.f82836o.m90189E(recommendTopic.getUuid(), r12).observe(MainPageRecommendFragment2.this, new EmptyObserver());
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: h */
        public void mo89246h(ResourceLog resourceLog) {
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendNote) {
                C37762k.m155295e(MainPageRecommendFragment2.this, ((RecommendNote) resource.getContents()).getCreaterPuid(), 1);
            } else if (resource.getContents() instanceof RecommendTopic) {
                C37762k.m155295e(MainPageRecommendFragment2.this, ((RecommendTopic) resource.getContents()).getCreaterPuid(), 1);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: i */
        public void mo89247i(ResourceLog resourceLog) {
            SourceData sourceDataM89673a = C22475e.m89673a(MainPageRecommendFragment2.this.getContext(), resourceLog.getResource());
            if (sourceDataM89673a != null) {
                C13449m.m51828R(MainPageRecommendFragment2.this, sourceDataM89673a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.recommend.MainPageRecommendFragment2$c */
    public class C22466c extends RecyclerView.OnScrollListener {
        public C22466c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            MainPageRecommendFragment2.this.m89628H9();
            MainPageRecommendFragment2.this.m89627F9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m89623B9(boolean isChange, boolean isLoadMore, boolean isFirstLoad) {
        boolean z11 = false;
        m89638I9(false);
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        if (this.f82836o.m90186B() && this.f82836o.m90213y()) {
            z11 = true;
        }
        m89639J9(z11);
        this.f82836o.m90203o(isChange, isLoadMore, isFirstLoad).observe(this, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.recommend.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageRecommendFragment2.m89629s9(this.f82859a, (DataModel) obj);
            }
        });
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m89629s9(MainPageRecommendFragment2 mainPageRecommendFragment2, DataModel dataModel) {
        boolean z11 = false;
        mainPageRecommendFragment2.m89639J9(false);
        if (dataModel == null) {
            return;
        }
        if (dataModel.getResult() == 1) {
            mainPageRecommendFragment2.f82834m.m89483P((List) dataModel.getData());
            mainPageRecommendFragment2.f82830i.m90303L(false, !mainPageRecommendFragment2.f82836o.m90185A() && mainPageRecommendFragment2.f82836o.m90213y());
            mainPageRecommendFragment2.f82830i.stopScroll();
        } else {
            if (mainPageRecommendFragment2.f82836o.m90186B() && mainPageRecommendFragment2.f82836o.m90213y()) {
                z11 = true;
            }
            mainPageRecommendFragment2.m89638I9(z11);
            mainPageRecommendFragment2.f82830i.m90302K();
        }
        mainPageRecommendFragment2.m89628H9();
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m89623B9(false, true, false);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        m89623B9(false, false, true);
    }

    /* renamed from: A9 */
    private void m89622A9(boolean start) {
        if (!start) {
            this.f82837p.m89681f();
            return;
        }
        C22476f c22476f = this.f82837p;
        MainPageRecordAdapter mainPageRecordAdapter = this.f82834m;
        c22476f.m89680e(mainPageRecordAdapter.f82690c, mainPageRecordAdapter.f82691d);
    }

    /* renamed from: E9 */
    public static MainPageRecommendFragment2 m89626E9() {
        return new MainPageRecommendFragment2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: F9 */
    public void m89627F9() {
        boolean zMo90271i;
        if (!(this.f82830i.getLayoutManager() instanceof InterfaceC41961a) || this.f82839r == (zMo90271i = ((InterfaceC41961a) this.f82830i.getLayoutManager()).mo90271i(this.f82836o.m90210v()))) {
            return;
        }
        this.f82839r = zMo90271i ? 1 : 0;
        EventBus.getDefault().post(new C32856b(this.f82839r == 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m89628H9() {
        if (this.f82834m.getItemCount() == 0) {
            LoadMoreFooter loadMoreFooter = this.f82832k;
            if (loadMoreFooter != null) {
                loadMoreFooter.m31681c();
                return;
            }
            return;
        }
        if (this.f82830i.getAdapter() != null) {
            int itemCount = this.f82830i.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = this.f82835n.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - this.f82835n.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                LoadMoreFooter loadMoreFooter2 = this.f82832k;
                if (loadMoreFooter2 != null) {
                    loadMoreFooter2.m31681c();
                    return;
                }
                return;
            }
            LoadMoreFooter loadMoreFooter3 = this.f82832k;
            if (loadMoreFooter3 != null) {
                loadMoreFooter3.m31683e();
            }
        }
    }

    /* renamed from: G9 */
    public final void m89637G9() {
        LinearLayoutManagerCompat linearLayoutManagerCompat = new LinearLayoutManagerCompat(getActivity(), 1, false);
        this.f82835n = linearLayoutManagerCompat;
        this.f82830i.setLayoutManager(linearLayoutManagerCompat);
        this.f82830i.m90304M();
        this.f82830i.m131438b(this.f82833l);
        this.f82830i.m131438b(this.f82832k);
        this.f82830i.setLoadMoreView(this.f82832k);
        this.f82830i.setAutoLoadMore(true);
        this.f82832k.m31681c();
        MainPageRecordAdapter mainPageRecordAdapter = new MainPageRecordAdapter();
        this.f82834m = mainPageRecordAdapter;
        mainPageRecordAdapter.m89481N(this.f82841t);
        this.f82830i.setAdapter(this.f82834m);
    }

    /* renamed from: I9 */
    public final void m89638I9(boolean visible) {
        ViewGroup.LayoutParams layoutParams = this.f82833l.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RecyclerView.LayoutParams(-1, -2);
        }
        layoutParams.width = -1;
        layoutParams.height = visible ? -1 : 0;
        this.f82833l.setLayoutParams(layoutParams);
        this.f82833l.setVisibility(visible ? 0 : 8);
    }

    /* renamed from: J9 */
    public final void m89639J9(boolean visible) {
        this.f82831j.setVisibility(visible ? 0 : 8);
    }

    @Subscribe
    public void onReceiveToTopClickEvent(MainToTopClickEvent event) {
        if (event.f82724a == MainToTopClickEvent.From.Recommend2) {
            this.f82830i.scrollToPosition(0);
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f82830i = (MainSwipeRecyclerView) view.findViewById(C8207R.id.rv_recommend);
        this.f82831j = view.findViewById(C8207R.id.view_loading);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f82832k = loadMoreFooter;
        loadMoreFooter.setContentColor(Color.parseColor("#F5F6F8"));
        this.f82833l = new MainPageEmptyView(getContext());
        m89624C9();
    }

    @Override // p1162zn.ViewOnClickListenerC41964d.a
    /* renamed from: v5 */
    public void mo89249v5(ResourceLog resource) {
        this.f82834m.m89475H(resource);
    }

    /* renamed from: C9 */
    private void m89624C9() {
        m89625D9();
        m89637G9();
    }

    /* renamed from: D9 */
    private void m89625D9() {
        EventBus.getDefault().register(this);
        this.f82830i.addOnScrollListener(this.f82842u);
        this.f82830i.setLoadMoreListener(this);
        this.f82832k.mo31679a(this);
        this.f82833l.f82829a.setOnClickListener(this);
        AccountManager.m97946E().m98023m(this, this.f82840s);
        MainTabChangeManager.m66106g().m66109c(this, this);
    }

    @Override // com.chaoxing.mobile.main.p235ui.MainTabChangeManager.InterfaceC17060a
    /* renamed from: R8 */
    public void mo66115R8(String tabId) {
        boolean z11;
        if (m88606l9() && MainTabChangeManager.m66107h(tabId)) {
            z11 = true;
        } else {
            z11 = false;
        }
        m89622A9(z11);
    }

    @Override // p1162zn.ViewOnClickListenerC41964d.a
    /* renamed from: c8 */
    public void mo89248c8(ResourceLog resourceLog) {
        Resource resource = resourceLog.getResource();
        Intent intent = new Intent(getContext(), (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        if (Objects.equals(resource.getCataid(), "100000020")) {
            bundle.putString("type", "topic");
            if (resource.getContents() instanceof RecommendTopic) {
                RecommendTopic recommendTopic = (RecommendTopic) resource.getContents();
                if (TextUtils.isDigitsOnly(recommendTopic.getId())) {
                    bundle.putLong("sourceId", Long.parseLong(resource.getKey()));
                }
                bundle.putString("sourceContent", "{\"bbsid\":" + recommendTopic.getBbsid() + C37850f.f139769d);
            }
        } else {
            bundle.putString("type", "note");
            bundle.putString("sourceIdstr", resource.getKey());
        }
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: o9 */
    public void mo88608o9(boolean isVisible) {
        m89622A9(isVisible);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f82833l.f82829a) {
            m89623B9(false, false, true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f82836o = (MainPageRecordViewModel) new ViewModelProvider(this).get(MainPageRecordViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_recommend2, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        this.f82837p.m89681f();
        super.onDestroyView();
    }

    @Subscribe
    public void onReceiveRightFuncEvent(C32855a event) {
        if (C32855a.m133669c(event)) {
            m89623B9(true, false, false);
        }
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
