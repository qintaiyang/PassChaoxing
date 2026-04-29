package com.chaoxing.mobile.office.attendance.statistics;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.office.apiresponse.DailyUnPunchedResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.ClockUser;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.widget.ASErrorLayout;
import com.chaoxing.mobile.office.widget.C20186b0;
import com.chaoxing.mobile.office.widget.PunchLoadingView;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p584ft.C33154n;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyPunchPersonFragment extends BaseFragment {

    /* renamed from: x */
    public static final String f73114x = "DailyPunchPersonFragment";

    /* renamed from: y */
    public static final int f73115y = 10;

    /* renamed from: z */
    public static final Handler f73116z = new Handler();

    /* renamed from: e */
    public SwipeRecyclerView f73117e;

    /* renamed from: f */
    public UnPunchedPersonAdapter f73118f;

    /* renamed from: g */
    public PunchLoadingView f73119g;

    /* renamed from: h */
    public DailyStatisticsViewModel f73120h;

    /* renamed from: i */
    public LoadMoreFooter f73121i;

    /* renamed from: k */
    public ASErrorLayout f73123k;

    /* renamed from: l */
    public int f73124l;

    /* renamed from: m */
    public boolean f73125m;

    /* renamed from: n */
    public long f73126n;

    /* renamed from: o */
    public int f73127o;

    /* renamed from: p */
    public int f73128p;

    /* renamed from: q */
    public int f73129q;

    /* renamed from: r */
    public int f73130r;

    /* renamed from: s */
    public boolean f73131s;

    /* renamed from: t */
    public String f73132t;

    /* renamed from: j */
    public final List<ClockUser> f73122j = new ArrayList();

    /* renamed from: u */
    public final SwipeRecyclerView.InterfaceC32249g f73133u = new C19853a();

    /* renamed from: v */
    public final Observer<Boolean> f73134v = new C19854b();

    /* renamed from: w */
    public final Observer<DailyUnPunchedResponse> f73135w = new C19855c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyPunchPersonFragment$a */
    public class C19853a implements SwipeRecyclerView.InterfaceC32249g {
        public C19853a() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            DailyPunchPersonFragment.this.f73121i.mo31684f();
            DailyPunchPersonFragment.m78486n9(DailyPunchPersonFragment.this);
            DailyPunchPersonFragment.this.m78501z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyPunchPersonFragment$b */
    public class C19854b implements Observer<Boolean> {
        public C19854b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean show) {
            DailyPunchPersonFragment.this.f73119g.m79797d(show == Boolean.TRUE ? 0 : 8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyPunchPersonFragment$c */
    public class C19855c implements Observer<DailyUnPunchedResponse> {
        public C19855c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DailyUnPunchedResponse response) {
            if (DailyPunchPersonFragment.this.f73124l == 1) {
                DailyPunchPersonFragment.this.f73122j.clear();
            }
            if (response == null || !response.isSuccess()) {
                DailyPunchPersonFragment.this.f73125m = false;
            } else {
                List<ClockUser> unpunchList = response.getData().getUnpunchList();
                DailyPunchPersonFragment.this.f73130r = response.getData().getTotal();
                if (C22766f.m91330a(unpunchList) || unpunchList.size() != 10) {
                    DailyPunchPersonFragment.this.f73117e.m131417o(false, false);
                    DailyPunchPersonFragment.this.f73121i.mo31685g(false, false);
                } else {
                    DailyPunchPersonFragment.this.f73117e.m131417o(false, true);
                    DailyPunchPersonFragment.this.f73121i.mo31685g(false, true);
                }
                if (!C22766f.m91330a(unpunchList)) {
                    DailyPunchPersonFragment.this.f73122j.addAll(unpunchList);
                }
                DailyPunchPersonFragment.this.f73125m = true;
            }
            DailyPunchPersonFragment.this.m78478G9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyPunchPersonFragment$d */
    public class C19856d extends RecyclerView.OnScrollListener {
        public C19856d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            boolean z11;
            super.onScrollStateChanged(recyclerView, newState);
            DailyPunchPersonFragment dailyPunchPersonFragment = DailyPunchPersonFragment.this;
            if (newState == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            dailyPunchPersonFragment.f73131s = z11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            DailyPunchPersonFragment.this.m78479H9();
        }
    }

    /* renamed from: A9 */
    private void m78473A9() {
        this.f73124l = 1;
        m78498J9(this.f73126n, this.f73127o);
    }

    /* renamed from: J9 */
    public void m78498J9(long dateTime, int departmentId) {
        this.f73124l = 1;
        this.f73126n = dateTime;
        this.f73127o = departmentId;
        m78501z9();
    }

    /* renamed from: B9 */
    private void m78474B9() {
        this.f73117e.addOnScrollListener(new C19856d());
    }

    /* renamed from: C9 */
    private void m78475C9() {
        this.f73118f = new UnPunchedPersonAdapter(this.f73122j, this.f73128p, this.f73132t);
        this.f73117e.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f73117e.m131409b(this.f73121i);
        this.f73117e.setLoadMoreView(this.f73121i);
        this.f73117e.setAutoLoadMore(true);
        this.f73121i.mo31679a(this.f73133u);
        this.f73117e.setLoadMoreListener(this.f73133u);
        this.f73117e.setAdapter(this.f73118f);
    }

    /* renamed from: D9 */
    private void m78476D9(View view) {
        this.f73120h = (DailyStatisticsViewModel) new ViewModelProvider(this).get(DailyStatisticsViewModel.class);
        this.f73117e = (SwipeRecyclerView) view.findViewById(C8207R.id.dailyRecyclerView);
        this.f73119g = (PunchLoadingView) view.findViewById(C8207R.id.loadingView);
        this.f73123k = (ASErrorLayout) view.findViewById(C8207R.id.errorLayout);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getActivity());
        this.f73121i = loadMoreFooter;
        loadMoreFooter.m31681c();
        m78475C9();
    }

    /* renamed from: F9 */
    public static DailyPunchPersonFragment m78477F9(long dateTime, int departmentId, int duty, int seq, String punchName) {
        DailyPunchPersonFragment dailyPunchPersonFragment = new DailyPunchPersonFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("dateTime", dateTime);
        bundle.putInt("departmentId", departmentId);
        bundle.putInt("duty", duty);
        bundle.putInt("seq", seq);
        bundle.putString("punchName", punchName);
        dailyPunchPersonFragment.setArguments(bundle);
        return dailyPunchPersonFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m78479H9() {
        if (this.f73121i.m31680b()) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f73117e.getLayoutManager();
        if (C20086d1.m79259b(layoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (C20086d1.m79259b(this.f73117e.getAdapter())) {
                if (this.f73117e.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                    this.f73121i.m31681c();
                } else {
                    this.f73121i.m31683e();
                }
            }
        }
    }

    /* renamed from: I9 */
    private void m78480I9() {
        this.f73120h.m78620r().observe(getViewLifecycleOwner(), this.f73135w);
        this.f73120h.m78626x().observe(getViewLifecycleOwner(), this.f73134v);
    }

    /* renamed from: K9 */
    private void m78481K9() {
        if (this.f73117e.isComputingLayout()) {
            f73116z.post(new Runnable() { // from class: pk.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f142060a.f73118f.notifyDataSetChanged();
                }
            });
        } else {
            this.f73118f.notifyDataSetChanged();
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ int m78486n9(DailyPunchPersonFragment dailyPunchPersonFragment) {
        int i11 = dailyPunchPersonFragment.f73124l;
        dailyPunchPersonFragment.f73124l = i11 + 1;
        return i11;
    }

    /* renamed from: x9 */
    private ASQueryParams m78496x9() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDate(C20143w1.m79480C(this.f73126n));
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setOrgId(this.f73127o);
        aSQueryParams.setDuty(this.f73128p);
        aSQueryParams.setSeq(this.f73129q);
        return aSQueryParams;
    }

    /* renamed from: E9 */
    public boolean m78497E9() {
        return this.f73131s;
    }

    /* renamed from: L9 */
    public void m78499L9(boolean show, boolean error) {
        if (!show) {
            this.f73123k.setVisibility(8);
        } else if (error) {
            this.f73123k.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_data_error).setVisibility(0);
        } else {
            this.f73123k.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_no_data).setVisibility(0);
        }
    }

    /* renamed from: y9 */
    public int m78500y9() {
        return this.f73130r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m78478G9() {
        try {
            EventBus.getDefault().post(new C20186b0(true));
            boolean z11 = false;
            this.f73120h.m78628z(false);
            m78481K9();
            if (this.f73118f.getItemCount() <= 0) {
                z11 = true;
            }
            m78499L9(z11, !this.f73125m);
            m78479H9();
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f73114x, (String) null, e11);
        }
    }

    /* renamed from: w9 */
    private void m78495w9() {
        m78473A9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (C20086d1.m79259b(arguments)) {
            this.f73126n = arguments.getLong("dateTime");
            this.f73127o = arguments.getInt("departmentId");
            this.f73128p = arguments.getInt("duty");
            this.f73129q = arguments.getInt("seq");
            this.f73132t = arguments.getString("punchName");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_daily_punch_list, container, false);
        m78476D9(viewInflate);
        m78474B9();
        m78480I9();
        m78495w9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: z9 */
    public final void m78501z9() {
        ASQueryParams aSQueryParamsM78496x9 = m78496x9();
        aSQueryParamsM78496x9.setEnc(C33154n.m134641f("[cpage=" + this.f73124l + "][date=" + aSQueryParamsM78496x9.getDate() + "][datetime=" + aSQueryParamsM78496x9.getDateTime() + "][deptId=" + aSQueryParamsM78496x9.getDeptId() + "][duty=" + aSQueryParamsM78496x9.getDuty() + "][groupId=" + aSQueryParamsM78496x9.getOrgId() + "][pageSize=10][seq=" + aSQueryParamsM78496x9.getSeq() + "][sign=officeApp][uid=" + aSQueryParamsM78496x9.getUid() + "]" + C20077a2.m79228a()));
        this.f73120h.m78614l(this.f73124l, 10, aSQueryParamsM78496x9);
    }
}
