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
import com.chaoxing.mobile.office.apiresponse.DailyDetailsResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.PunchRecord;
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
public class DailyPunchRecordFragment extends BaseFragment {

    /* renamed from: w */
    public static final String f73140w = "DailyPunchRecordFragment";

    /* renamed from: x */
    public static final int f73141x = 10;

    /* renamed from: y */
    public static final Handler f73142y = new Handler();

    /* renamed from: e */
    public SwipeRecyclerView f73143e;

    /* renamed from: f */
    public DailyStatisticsAdapter f73144f;

    /* renamed from: g */
    public PunchLoadingView f73145g;

    /* renamed from: h */
    public DailyStatisticsViewModel f73146h;

    /* renamed from: i */
    public LoadMoreFooter f73147i;

    /* renamed from: j */
    public ASErrorLayout f73148j;

    /* renamed from: l */
    public int f73150l;

    /* renamed from: m */
    public boolean f73151m;

    /* renamed from: n */
    public long f73152n;

    /* renamed from: o */
    public int f73153o;

    /* renamed from: p */
    public int f73154p;

    /* renamed from: q */
    public int f73155q;

    /* renamed from: r */
    public boolean f73156r;

    /* renamed from: s */
    public String f73157s;

    /* renamed from: k */
    public final List<PunchRecord> f73149k = new ArrayList();

    /* renamed from: t */
    public final SwipeRecyclerView.InterfaceC32249g f73158t = new C19857a();

    /* renamed from: u */
    public final Observer<Boolean> f73159u = new C19858b();

    /* renamed from: v */
    public final Observer<DailyDetailsResponse> f73160v = new C19859c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyPunchRecordFragment$a */
    public class C19857a implements SwipeRecyclerView.InterfaceC32249g {
        public C19857a() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            DailyPunchRecordFragment.this.f73147i.mo31684f();
            DailyPunchRecordFragment.m78514m9(DailyPunchRecordFragment.this);
            DailyPunchRecordFragment.this.m78530x9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyPunchRecordFragment$b */
    public class C19858b implements Observer<Boolean> {
        public C19858b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean show) {
            DailyPunchRecordFragment.this.f73145g.m79797d(show == Boolean.TRUE ? 0 : 8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyPunchRecordFragment$c */
    public class C19859c implements Observer<DailyDetailsResponse> {
        public C19859c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DailyDetailsResponse response) {
            if (DailyPunchRecordFragment.this.f73150l == 1) {
                DailyPunchRecordFragment.this.f73149k.clear();
            }
            if (response == null || !response.isSuccess()) {
                DailyPunchRecordFragment.this.f73151m = false;
            } else {
                List<PunchRecord> punchList = response.getData().getPunchList();
                if (C22766f.m91330a(punchList) || punchList.size() != 10) {
                    DailyPunchRecordFragment.this.f73143e.m131417o(false, false);
                    DailyPunchRecordFragment.this.f73147i.mo31685g(false, false);
                } else {
                    DailyPunchRecordFragment.this.f73143e.m131417o(false, true);
                    DailyPunchRecordFragment.this.f73147i.mo31685g(false, true);
                }
                if (!C22766f.m91330a(punchList)) {
                    DailyPunchRecordFragment.this.f73149k.addAll(punchList);
                }
                DailyPunchRecordFragment.this.f73151m = true;
            }
            DailyPunchRecordFragment.this.m78507E9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyPunchRecordFragment$d */
    public class C19860d extends RecyclerView.OnScrollListener {
        public C19860d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            boolean z11;
            super.onScrollStateChanged(recyclerView, newState);
            DailyPunchRecordFragment dailyPunchRecordFragment = DailyPunchRecordFragment.this;
            if (newState == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            dailyPunchRecordFragment.f73156r = z11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            DailyPunchRecordFragment.this.m78508F9();
        }
    }

    /* renamed from: y9 */
    private void m78525y9() {
        this.f73150l = 1;
        m78528H9(this.f73152n, this.f73153o);
    }

    /* renamed from: H9 */
    public void m78528H9(long dateTime, int departmentId) {
        this.f73150l = 1;
        this.f73152n = dateTime;
        this.f73153o = departmentId;
        m78530x9();
    }

    /* renamed from: A9 */
    private void m78504A9() {
        this.f73144f = new DailyStatisticsAdapter(this.f73149k, this.f73154p, this.f73157s);
        this.f73143e.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f73143e.m131409b(this.f73147i);
        this.f73143e.setLoadMoreView(this.f73147i);
        this.f73143e.setAutoLoadMore(true);
        this.f73147i.mo31679a(this.f73158t);
        this.f73143e.setLoadMoreListener(this.f73158t);
        this.f73143e.setAdapter(this.f73144f);
    }

    /* renamed from: B9 */
    private void m78505B9(View view) {
        this.f73146h = (DailyStatisticsViewModel) new ViewModelProvider(this).get(DailyStatisticsViewModel.class);
        this.f73143e = (SwipeRecyclerView) view.findViewById(C8207R.id.dailyRecyclerView);
        this.f73148j = (ASErrorLayout) view.findViewById(C8207R.id.errorLayout);
        this.f73145g = (PunchLoadingView) view.findViewById(C8207R.id.loadingView);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getActivity());
        this.f73147i = loadMoreFooter;
        loadMoreFooter.m31681c();
        m78504A9();
    }

    /* renamed from: D9 */
    public static DailyPunchRecordFragment m78506D9(long dateTime, int departmentId, int duty, int seq, String punchName) {
        DailyPunchRecordFragment dailyPunchRecordFragment = new DailyPunchRecordFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("dateTime", dateTime);
        bundle.putInt("departmentId", departmentId);
        bundle.putInt("duty", duty);
        bundle.putInt("seq", seq);
        bundle.putString("punchName", punchName);
        dailyPunchRecordFragment.setArguments(bundle);
        return dailyPunchRecordFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m78508F9() {
        if (this.f73147i.m31680b()) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f73143e.getLayoutManager();
        if (C20086d1.m79259b(layoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (C20086d1.m79259b(this.f73143e.getAdapter())) {
                if (this.f73143e.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                    this.f73147i.m31681c();
                } else {
                    this.f73147i.m31683e();
                }
            }
        }
    }

    /* renamed from: G9 */
    private void m78509G9() {
        this.f73146h.m78618p().observe(getViewLifecycleOwner(), this.f73160v);
        this.f73146h.m78626x().observe(getViewLifecycleOwner(), this.f73159u);
    }

    /* renamed from: I9 */
    private void m78510I9() {
        if (this.f73143e.isComputingLayout()) {
            f73142y.post(new Runnable() { // from class: pk.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f142063a.f73144f.notifyDataSetChanged();
                }
            });
        } else {
            this.f73144f.notifyDataSetChanged();
        }
    }

    /* renamed from: m9 */
    public static /* synthetic */ int m78514m9(DailyPunchRecordFragment dailyPunchRecordFragment) {
        int i11 = dailyPunchRecordFragment.f73150l;
        dailyPunchRecordFragment.f73150l = i11 + 1;
        return i11;
    }

    /* renamed from: w9 */
    private ASQueryParams m78524w9() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDate(C20143w1.m79480C(this.f73152n));
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setOrgId(this.f73153o);
        aSQueryParams.setDuty(this.f73154p);
        aSQueryParams.setSeq(this.f73155q);
        return aSQueryParams;
    }

    /* renamed from: z9 */
    private void m78526z9() {
        this.f73143e.addOnScrollListener(new C19860d());
    }

    /* renamed from: C9 */
    public boolean m78527C9() {
        return this.f73156r;
    }

    /* renamed from: J9 */
    public void m78529J9(boolean show, boolean error) {
        if (!show) {
            this.f73148j.setVisibility(8);
        } else if (error) {
            this.f73148j.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_data_error).setVisibility(0);
        } else {
            this.f73148j.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_no_data).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m78507E9() {
        try {
            EventBus.getDefault().post(new C20186b0(true));
            boolean z11 = false;
            this.f73146h.m78628z(false);
            m78510I9();
            if (this.f73144f.getItemCount() <= 0) {
                z11 = true;
            }
            m78529J9(z11, !this.f73151m);
            m78508F9();
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f73140w, (String) null, e11);
        }
    }

    /* renamed from: v9 */
    private void m78523v9() {
        m78525y9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (C20086d1.m79259b(arguments)) {
            this.f73152n = arguments.getLong("dateTime");
            this.f73153o = arguments.getInt("departmentId");
            this.f73154p = arguments.getInt("duty");
            this.f73155q = Math.abs(arguments.getInt("seq"));
            this.f73157s = arguments.getString("punchName");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_daily_punch_list, container, false);
        m78505B9(viewInflate);
        m78526z9();
        m78509G9();
        m78523v9();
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

    /* renamed from: x9 */
    public final void m78530x9() {
        ASQueryParams aSQueryParamsM78524w9 = m78524w9();
        aSQueryParamsM78524w9.setEnc(C33154n.m134641f("[cpage=" + this.f73150l + "][date=" + aSQueryParamsM78524w9.getDate() + "][datetime=" + aSQueryParamsM78524w9.getDateTime() + "][deptId=" + aSQueryParamsM78524w9.getDeptId() + "][duty=" + aSQueryParamsM78524w9.getDuty() + "][groupId=" + aSQueryParamsM78524w9.getOrgId() + "][pageSize=10][seq=" + aSQueryParamsM78524w9.getSeq() + "][sign=officeApp][uid=" + aSQueryParamsM78524w9.getUid() + "]" + C20077a2.m79228a()));
        this.f73146h.m78612j(this.f73150l, 10, aSQueryParamsM78524w9);
    }
}
