package com.chaoxing.mobile.study.home.mainpage2.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage.view.HomePageSwipeRecyclerView;
import com.chaoxing.mobile.study.home.mainpage2.video.ZhiVideoListFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter;
import com.chaoxing.mobile.study.home.mainpage2.video.adapter.viewholder.ZhiVideoViewHolder;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.ZhiVideoListParams;
import com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.MainZhiVideoDataManager;
import com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.ZhiVideoListViewModel;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.ZhiVideoDetailActivity;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.Param4Main;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.Param4PersonInfo;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.ZhiVideoDetailParams;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.WebLink;
import com.chaoxing.webkit.layer.data.VideoData;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import cu.C32300a;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;
import p1021vm.InterfaceC40765d;
import p770mj.C37762k;
import p927rn.DialogC39589a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoListFragment extends MainPageBaseFragment implements SwipeRecyclerView.InterfaceC32249g, InterfaceC37621c, ZhiVideoListAdapter.InterfaceC22500a {

    /* renamed from: i */
    public Activity f82996i;

    /* renamed from: j */
    public HomePageSwipeRecyclerView f82997j;

    /* renamed from: k */
    public LinearLayoutManager f82998k;

    /* renamed from: l */
    public LoadMoreFooter f82999l;

    /* renamed from: m */
    public ZhiVideoListViewModel f83000m;

    /* renamed from: n */
    public ZhiVideoListAdapter f83001n;

    /* renamed from: o */
    public InterfaceC40765d f83002o;

    /* renamed from: p */
    public String f83003p;

    /* renamed from: q */
    public ZhiVideoListParams f83004q;

    /* renamed from: r */
    public final View.OnLayoutChangeListener f83005r = new ViewOnLayoutChangeListenerC22496a();

    /* renamed from: s */
    public final MainZhiVideoDataManager.InterfaceC22516a f83006s = new C22497b();

    /* renamed from: t */
    public final RecyclerView.OnScrollListener f83007t = new C22498c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.ZhiVideoListFragment$a */
    public class ViewOnLayoutChangeListenerC22496a implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC22496a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v11, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            ZhiVideoListFragment.this.f82997j.removeOnLayoutChangeListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.ZhiVideoListFragment$b */
    public class C22497b implements MainZhiVideoDataManager.InterfaceC22516a {
        public C22497b() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.MainZhiVideoDataManager.InterfaceC22516a
        /* renamed from: a */
        public void mo89837a(String uuid, VideoData videoData) {
            VideoItem videoItemM89842p = ZhiVideoListFragment.this.f83001n.m89842p(uuid);
            if (videoItemM89842p == null || ZhiVideoListFragment.this.f83003p == null || !ZhiVideoListFragment.this.f83003p.equals(videoItemM89842p.getUuid())) {
                return;
            }
            ZhiVideoListFragment.this.m89829F9(videoItemM89842p, ZhiVideoListFragment.this.f83001n.m89843q(videoItemM89842p), false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.ZhiVideoListFragment$c */
    public class C22498c extends RecyclerView.OnScrollListener {
        public C22498c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            ZhiVideoListFragment.this.m89818I9();
        }
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m89822t9(ZhiVideoListFragment zhiVideoListFragment, boolean z11, Result result) {
        InterfaceC40765d interfaceC40765d;
        if (!z11 && (interfaceC40765d = zhiVideoListFragment.f83002o) != null) {
            interfaceC40765d.mo89099b(result != null && result.getResult() == 1);
        }
        if (result != null) {
            zhiVideoListFragment.getClass();
            if (result.getResult() == 1) {
                zhiVideoListFragment.f83001n.m89844r((List) result.getData(), z11);
                zhiVideoListFragment.f82997j.m88821L(false, true ^ zhiVideoListFragment.f83000m.m89941h());
                zhiVideoListFragment.f82997j.stopScroll();
                if (z11) {
                    return;
                }
                zhiVideoListFragment.f82997j.removeOnLayoutChangeListener(zhiVideoListFragment.f83005r);
                zhiVideoListFragment.f82997j.addOnLayoutChangeListener(zhiVideoListFragment.f83005r);
                return;
            }
        }
        zhiVideoListFragment.f82997j.m88820K();
        zhiVideoListFragment.m89818I9();
    }

    /* renamed from: G9 */
    public void m89830G9() {
        m89828C9(false);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m89828C9(true);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        m89828C9(false);
    }

    /* renamed from: D9 */
    private void m89815D9() {
        this.f82997j.setLoadMoreListener(this);
        this.f82997j.addOnScrollListener(this.f83007t);
        this.f82999l.mo31679a(this);
        this.f83001n.m89845s(this);
        MainZhiVideoDataManager.m89924d().m89925c(this, this.f83006s);
    }

    /* renamed from: E9 */
    public static ZhiVideoListFragment m89816E9(ZhiVideoListParams params) {
        ZhiVideoListFragment zhiVideoListFragment = new ZhiVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("zhi_params", params);
        zhiVideoListFragment.setArguments(bundle);
        return zhiVideoListFragment;
    }

    /* renamed from: H9 */
    private void m89817H9(VideoItem videoItem) {
        Intent intent = new Intent(this.f82996i, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", "webURL");
        bundle.putString("sourceIdstr", videoItem.getUuid());
        bundle.putString("sourceContent", videoItem.getWebUrl());
        intent.putExtra("args", bundle);
        this.f82996i.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m89818I9() {
        if (this.f83001n.getItemCount() == 0) {
            this.f82999l.m31681c();
            return;
        }
        if (this.f82997j.getAdapter() != null) {
            int itemCount = this.f82997j.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = this.f82998k.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - this.f82998k.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f82999l.m31681c();
            } else {
                this.f82999l.m31683e();
            }
        }
    }

    /* renamed from: K9 */
    private void m89819K9(VideoItem videoItem, int position) {
        ZhiVideoDetailParams zhiVideoDetailParams = new ZhiVideoDetailParams();
        zhiVideoDetailParams.setUuid(videoItem.getUuid());
        zhiVideoDetailParams.setLastPage(this.f83000m.f83075a);
        zhiVideoDetailParams.setLastValue(this.f83000m.f83076b);
        float aspectRatio = videoItem.getAspectRatio();
        if (aspectRatio > 0.0f) {
            zhiVideoDetailParams.setAspectRatio(aspectRatio);
        }
        if (this.f83004q.isFromMain()) {
            Param4Main param4Main = new Param4Main();
            param4Main.setBbsId(this.f83004q.getBbsId());
            param4Main.setLabelUuid(this.f83004q.getLabelUuid());
            zhiVideoDetailParams.setParam4Main(param4Main);
        } else if (this.f83004q.isFromPersonInfo()) {
            Param4PersonInfo param4PersonInfo = new Param4PersonInfo();
            param4PersonInfo.setOtherPuid(this.f83004q.getOtherPuid());
            zhiVideoDetailParams.setParam4PersonInfo(param4PersonInfo);
        }
        ZhiVideoDetailActivity.m89976Y5(this.f82996i, zhiVideoDetailParams, this.f83001n.m89840n(position));
    }

    private void initView(View view) {
        this.f82997j = (HomePageSwipeRecyclerView) view.findViewById(C8207R.id.rv_main_video);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.f82998k = linearLayoutManager;
        this.f82997j.setLayoutManager(linearLayoutManager);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f82999l = loadMoreFooter;
        this.f82997j.m131438b(loadMoreFooter);
        this.f82997j.setLoadMoreView(this.f82999l);
        this.f82997j.setAutoLoadMore(true);
        this.f82999l.m31681c();
        this.f82997j.setOnItemClickListener(this);
        RecyclerView.ItemAnimator itemAnimator = this.f82997j.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
            itemAnimator.setRemoveDuration(0L);
            itemAnimator.setAddDuration(0L);
            if (itemAnimator instanceof SimpleItemAnimator) {
                ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            }
        }
        ZhiVideoListAdapter zhiVideoListAdapter = new ZhiVideoListAdapter(this.f82996i);
        this.f83001n = zhiVideoListAdapter;
        this.f82997j.setAdapter(zhiVideoListAdapter);
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m89821s9(ZhiVideoListFragment zhiVideoListFragment, VideoItem videoItem, int i11) {
        if (i11 == 0) {
            zhiVideoListFragment.m89814B9(videoItem);
            return;
        }
        if (i11 == 1) {
            zhiVideoListFragment.m89813A9(videoItem);
        } else if (i11 == 2) {
            zhiVideoListFragment.m89817H9(videoItem);
        } else {
            zhiVideoListFragment.getClass();
        }
    }

    /* renamed from: C9 */
    public final void m89828C9(final boolean isLoadMore) {
        LiveData<Result<List<VideoItem>>> liveDataM89939f = this.f83004q.isFromMain() ? this.f83000m.m89939f(this.f83004q.getBbsId(), this.f83004q.getLabelUuid()) : this.f83004q.isFromPersonInfo() ? this.f83000m.m89937d(this.f83004q.getOtherPuid()) : null;
        if (liveDataM89939f != null) {
            liveDataM89939f.observe(this, new Observer() { // from class: qn.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ZhiVideoListFragment.m89822t9(this.f142963a, isLoadMore, (Result) obj);
                }
            });
        }
    }

    /* renamed from: J9 */
    public void m89831J9(InterfaceC40765d subFragmentListener) {
        this.f83002o = subFragmentListener;
    }

    /* renamed from: L9 */
    public final void m89832L9(VideoItem videoItem) {
        WebLink webLink = new WebLink();
        webLink.setToolbarType(videoItem.getToolbarType());
        webLink.setUrl(videoItem.getWebUrl());
        C32300a.m131644a().m131646b().mo4595a(this.f82996i, webLink);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter.InterfaceC22500a
    /* renamed from: Z5 */
    public void mo89833Z5(final VideoItem videoItem) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DialogC39589a.c(C8207R.drawable.ic_main_option_forward, ResourceSelectorFragment.f79085W0));
        arrayList.add(new DialogC39589a.c(C8207R.drawable.ic_main_option_collect, "收藏"));
        arrayList.add(new DialogC39589a.c(C8207R.drawable.ic_main_option_report, "举报"));
        DialogC39589a dialogC39589a = new DialogC39589a(this.f82996i);
        dialogC39589a.m160579f(new DialogC39589a.a() { // from class: qn.d
            @Override // p927rn.DialogC39589a.a
            /* renamed from: a */
            public final void mo160016a(int i11) {
                ZhiVideoListFragment.m89821s9(this.f142965a, videoItem, i11);
            }
        });
        dialogC39589a.m160580g(arrayList);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        VideoItem videoItemM89841o = this.f83001n.m89841o(adapterPosition);
        if (videoItemM89841o == null) {
            return;
        }
        if (videoItemM89841o.getIsBanner() == 1) {
            m89832L9(videoItemM89841o);
        } else {
            m89819K9(videoItemM89841o, adapterPosition);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter.InterfaceC22500a
    /* renamed from: c9 */
    public void mo89834c9(VideoItem videoItem) {
        m89829F9(videoItem, this.f83001n.m89843q(videoItem), true);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter.InterfaceC22500a
    /* renamed from: j4 */
    public void mo89835j4(VideoItem videoItem) {
        if (videoItem != null) {
            C37762k.m155294d(this.f82996i, videoItem.getCreatorPuid());
        }
    }

    /* renamed from: z9 */
    public final void m89836z9() {
        VideoItem videoItemM89841o;
        if (C33960f.m137142r(this.f82996i)) {
            int iFindFirstCompletelyVisibleItemPosition = this.f82998k.findFirstCompletelyVisibleItemPosition();
            int iFindLastCompletelyVisibleItemPosition = this.f82998k.findLastCompletelyVisibleItemPosition();
            int i11 = -1;
            if (iFindFirstCompletelyVisibleItemPosition == -1 || iFindLastCompletelyVisibleItemPosition == -1) {
                return;
            }
            while (true) {
                if (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                    videoItemM89841o = this.f83001n.m89841o(iFindFirstCompletelyVisibleItemPosition);
                    if (videoItemM89841o != null && videoItemM89841o.getIsBanner() == 0) {
                        i11 = iFindFirstCompletelyVisibleItemPosition;
                        break;
                    }
                    iFindFirstCompletelyVisibleItemPosition++;
                } else {
                    videoItemM89841o = null;
                    break;
                }
            }
            if (videoItemM89841o == null || videoItemM89841o.getUuid() == null || videoItemM89841o.getUuid().equals(this.f83003p)) {
                return;
            }
            m89829F9(videoItemM89841o, i11, false);
            this.f83003p = videoItemM89841o.getUuid();
        }
    }

    /* renamed from: M9 */
    private void m89820M9(String uuid) {
        if (C33960f.m137137m(uuid)) {
            this.f83000m.m89942i(uuid).observe(this, new EmptyObserver());
        }
    }

    /* renamed from: F9 */
    public final void m89829F9(VideoItem videoItem, int position, boolean isRetry) {
        if (videoItem.getAttVideoInfo() != null) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.f82997j.findViewHolderForAdapterPosition(position);
            if (viewHolderFindViewHolderForAdapterPosition instanceof ZhiVideoViewHolder) {
                VideoData videoDataM89926e = MainZhiVideoDataManager.m89924d().m89926e(videoItem.getUuid());
                if (videoDataM89926e != null && (!isRetry || videoDataM89926e.getResult() != 0)) {
                    ((ZhiVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).m89855p(videoDataM89926e);
                    m89820M9(videoItem.getUuid());
                } else {
                    MainZhiVideoDataManager.m89924d().m89927f(videoItem);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f82996i = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f83000m = (ZhiVideoListViewModel) new ViewModelProvider(this).get(ZhiVideoListViewModel.class);
        if (getArguments() != null) {
            this.f83004q = (ZhiVideoListParams) getArguments().getParcelable("zhi_params");
        }
        ZhiVideoListParams zhiVideoListParamsCreateInvalid = this.f83004q;
        if (zhiVideoListParamsCreateInvalid == null) {
            zhiVideoListParamsCreateInvalid = ZhiVideoListParams.createInvalid();
        }
        this.f83004q = zhiVideoListParamsCreateInvalid;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_video_list, container, false);
        initView(viewInflate);
        m89815D9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f83003p = null;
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

    /* renamed from: A9 */
    private void m89813A9(VideoItem videoItem) {
    }

    /* renamed from: B9 */
    private void m89814B9(VideoItem videoItem) {
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: o9 */
    public void mo88608o9(boolean isVisible) {
    }
}
