package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.office.PunchBaseActivity;
import com.chaoxing.mobile.office.apiresponse.LeaveTypeResponse;
import com.chaoxing.mobile.office.attendance.statistics.LeaveRankingAdapter;
import com.chaoxing.mobile.office.attendance.statistics.LeaveTypeRankingActivity;
import com.chaoxing.mobile.office.bean.ASBundleParams;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.LeaveBean;
import com.chaoxing.mobile.office.bean.LeaveTypeBean;
import com.chaoxing.mobile.office.bean.LeaveTypeParams;
import com.chaoxing.mobile.office.bean.StatisticsParams;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.viewmodel.LeaveRankingViewModel;
import com.chaoxing.mobile.office.widget.ASErrorLayout;
import com.chaoxing.mobile.office.widget.LeaveTypeRankingHeaderView;
import com.chaoxing.mobile.office.widget.PunchLoadingView;
import com.chaoxing.mobile.office.widget.PunchTopTitleLayout;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import p584ft.C33154n;
import pk.C39002a2;
import pk.C39059t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveTypeRankingActivity extends PunchBaseActivity {

    /* renamed from: r */
    public static final int f73320r = 20;

    /* renamed from: a */
    public LeaveRankingAdapter f73321a;

    /* renamed from: b */
    public SwipeRefreshLayout f73322b;

    /* renamed from: c */
    public SwipeRecyclerView f73323c;

    /* renamed from: d */
    public PunchLoadingView f73324d;

    /* renamed from: e */
    public LeaveTypeRankingHeaderView f73325e;

    /* renamed from: f */
    public LoadMoreFooter f73326f;

    /* renamed from: g */
    public LeaveRankingViewModel f73327g;

    /* renamed from: h */
    public ASErrorLayout f73328h;

    /* renamed from: i */
    public int f73329i;

    /* renamed from: k */
    public ASBundleParams f73331k;

    /* renamed from: l */
    public boolean f73332l;

    /* renamed from: j */
    public final List<LeaveBean> f73330j = new ArrayList();

    /* renamed from: m */
    public final SwipeRecyclerView.InterfaceC32249g f73333m = new C19888a();

    /* renamed from: n */
    public final Observer<Boolean> f73334n = new C19889b();

    /* renamed from: o */
    public final Observer<Boolean> f73335o = new C19890c();

    /* renamed from: p */
    public final Observer<LeaveTypeParams> f73336p = new C19891d();

    /* renamed from: q */
    public final Observer<LeaveTypeResponse> f73337q = new C19892e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveTypeRankingActivity$a */
    public class C19888a implements SwipeRecyclerView.InterfaceC32249g {
        public C19888a() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            LeaveTypeRankingActivity.this.f73326f.mo31684f();
            LeaveTypeRankingActivity leaveTypeRankingActivity = LeaveTypeRankingActivity.this;
            leaveTypeRankingActivity.m78740F5(leaveTypeRankingActivity.f73325e.getLeaveListType(), true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveTypeRankingActivity$b */
    public class C19889b implements Observer<Boolean> {
        public C19889b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            LeaveTypeRankingActivity.this.f73324d.m79797d(aBoolean == Boolean.TRUE ? 0 : 8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveTypeRankingActivity$c */
    public class C19890c implements Observer<Boolean> {
        public C19890c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (aBoolean == Boolean.TRUE) {
                LeaveTypeRankingActivity.this.f73328h.m79614c(C8207R.string.wf_no_data).m79613b(C8207R.drawable.as_nodata_icon).setVisibility(0);
                LeaveTypeRankingActivity.this.f73323c.setVisibility(8);
            } else {
                LeaveTypeRankingActivity.this.f73328h.setVisibility(8);
                LeaveTypeRankingActivity.this.f73323c.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveTypeRankingActivity$d */
    public class C19891d implements Observer<LeaveTypeParams> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LeaveTypeParams leaveTypeParams) {
            if (leaveTypeParams != null) {
                List<LeaveTypeBean> leaveTypeList = leaveTypeParams.getLeaveTypeList();
                if (!C22766f.m91330a(leaveTypeList)) {
                    C39059t0.m159052c(leaveTypeParams.getLeaveTypes());
                    LeaveTypeRankingActivity.this.f73325e.m79745d(leaveTypeList, LeaveTypeRankingActivity.this.f73325e.getLeaveType());
                }
                if (!LeaveTypeRankingActivity.this.f73332l) {
                    LeaveTypeRankingActivity leaveTypeRankingActivity = LeaveTypeRankingActivity.this;
                    leaveTypeRankingActivity.m78740F5(leaveTypeRankingActivity.f73325e.getLeaveListType(), false);
                }
                LeaveTypeRankingActivity.this.f73332l = false;
            } else {
                LeaveTypeRankingActivity.this.f73332l = false;
                LeaveTypeRankingActivity.this.f73327g.m79576i(true);
            }
            LeaveTypeRankingActivity.this.f73322b.setRefreshing(false);
        }

        public C19891d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveTypeRankingActivity$e */
    public class C19892e implements Observer<LeaveTypeResponse> {
        public C19892e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LeaveTypeResponse response) {
            if (LeaveTypeRankingActivity.this.f73329i == 1) {
                LeaveTypeRankingActivity.this.f73330j.clear();
            }
            if (response != null && response.isSuccess()) {
                List<LeaveBean> userList = response.getData().getUserList();
                if (C22766f.m91330a(userList) || userList.size() != 20) {
                    LeaveTypeRankingActivity.this.f73323c.m131417o(false, false);
                    LeaveTypeRankingActivity.this.f73326f.mo31685g(false, false);
                } else {
                    LeaveTypeRankingActivity.this.f73323c.m131417o(false, true);
                    LeaveTypeRankingActivity.this.f73326f.mo31685g(false, true);
                }
                if (!C22766f.m91330a(userList)) {
                    LeaveTypeRankingActivity.this.f73330j.addAll(userList);
                }
            }
            LeaveTypeRankingActivity.this.m78720G5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveTypeRankingActivity$f */
    public class C19893f extends RecyclerView.OnScrollListener {
        public C19893f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            LeaveTypeRankingActivity.this.m78741H5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveTypeRankingActivity$g */
    public class C19894g implements LeaveTypeRankingHeaderView.InterfaceC20170a {
        public C19894g() {
        }

        @Override // com.chaoxing.mobile.office.widget.LeaveTypeRankingHeaderView.InterfaceC20170a
        /* renamed from: a */
        public void mo78749a(boolean checkCount) {
            LeaveTypeRankingActivity leaveTypeRankingActivity = LeaveTypeRankingActivity.this;
            leaveTypeRankingActivity.m78740F5(leaveTypeRankingActivity.f73325e.getLeaveListType(), false);
        }

        @Override // com.chaoxing.mobile.office.widget.LeaveTypeRankingHeaderView.InterfaceC20170a
        /* renamed from: b */
        public void mo78750b(boolean checkCount) {
            LeaveTypeRankingActivity.this.f73332l = true;
            LeaveTypeRankingActivity.this.f73322b.setRefreshing(true);
            LeaveTypeRankingActivity leaveTypeRankingActivity = LeaveTypeRankingActivity.this;
            leaveTypeRankingActivity.m78739E5(leaveTypeRankingActivity.f73325e.getLeaveType());
        }
    }

    /* renamed from: F5 */
    public final void m78740F5(int type, boolean loadMore) {
        if (loadMore) {
            this.f73329i++;
        } else {
            this.f73322b.setRefreshing(true);
            this.f73329i = 1;
        }
        ASQueryParams aSQueryParamsM78744z5 = m78744z5();
        aSQueryParamsM78744z5.setEnc(C33154n.m134641f("[cpage=" + this.f73329i + "][datetime=" + aSQueryParamsM78744z5.getDateTime() + "][deptId=" + aSQueryParamsM78744z5.getDeptId() + "][groupId=" + aSQueryParamsM78744z5.getOrgId() + "][month=" + aSQueryParamsM78744z5.getMonth() + "][pageSize=20][sign=officeApp][type=" + type + "][uid=" + aSQueryParamsM78744z5.getUid() + "]" + C20077a2.m79228a()));
        this.f73327g.m79575h(aSQueryParamsM78744z5, type, this.f73329i, 20);
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        JniLib.m107279cV(LeaveTypeRankingActivity.class, this, bundle, 90);
    }

    /* renamed from: A5 */
    private void m78718A5() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f73326f = loadMoreFooter;
        loadMoreFooter.m31681c();
    }

    /* renamed from: C5 */
    private void m78719C5() {
        LeaveTypeRankingHeaderView leaveTypeRankingHeaderView = new LeaveTypeRankingHeaderView(this);
        this.f73325e = leaveTypeRankingHeaderView;
        leaveTypeRankingHeaderView.m79746e(C20143w1.m79509z(this.f73331k.getDate()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G5 */
    public void m78720G5() {
        this.f73322b.setRefreshing(false);
        this.f73327g.m79577j(false);
        this.f73321a.m78712t(this.f73325e.getLeaveListType());
        this.f73321a.notifyDataSetChanged();
        this.f73327g.m79576i(this.f73321a.getItemCount() <= 0);
        m78741H5();
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m78721a5(LeaveTypeRankingActivity leaveTypeRankingActivity, int i11) {
        LeaveBean leaveBean = leaveTypeRankingActivity.f73330j.get(i11);
        Intent intent = new Intent(leaveTypeRankingActivity, (Class<?>) IndividualDetailActivity.class);
        StatisticsParams statisticsParams = new StatisticsParams();
        statisticsParams.setUid(leaveBean.getUid());
        statisticsParams.setName(leaveBean.getUname());
        statisticsParams.setTime(leaveTypeRankingActivity.f73331k.getDate());
        statisticsParams.setTitle(leaveTypeRankingActivity.getString(C8207R.string.leave_individual));
        statisticsParams.setType(1);
        statisticsParams.setOrgId(leaveTypeRankingActivity.f73331k.getDepartmentID());
        statisticsParams.setNumber(leaveBean.getNumber());
        statisticsParams.setDuration(leaveBean.getDuration());
        intent.putExtra("params", statisticsParams);
        leaveTypeRankingActivity.startActivity(intent);
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m78722b5(LeaveTypeRankingActivity leaveTypeRankingActivity) {
        leaveTypeRankingActivity.f73322b.setRefreshing(true);
        leaveTypeRankingActivity.initData();
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m78723c5(LeaveTypeRankingActivity leaveTypeRankingActivity) {
        leaveTypeRankingActivity.f73322b.setRefreshing(true);
        leaveTypeRankingActivity.initData();
    }

    /* renamed from: H5 */
    public final void m78741H5() {
        if (this.f73326f.m31680b()) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f73323c.getLayoutManager();
        if (C20086d1.m79259b(layoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (C20086d1.m79259b(this.f73323c.getAdapter())) {
                if (this.f73323c.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                    this.f73326f.m31681c();
                } else {
                    this.f73326f.m31683e();
                }
            }
        }
    }

    /* renamed from: I5 */
    public final void m78742I5() {
        this.f73327g.m79571d().observe(this, this.f73334n);
        this.f73327g.m79572e().observe(this, this.f73336p);
        this.f73327g.m79570c().observe(this, this.f73335o);
        this.f73327g.m79573f().observe(this, this.f73337q);
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    /* renamed from: T4 */
    public int mo78003T4() {
        return C8207R.layout.activity_leave_type_ranking;
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    /* renamed from: U4 */
    public void mo78004U4() {
        this.f73326f.mo31679a(this.f73333m);
        this.f73323c.setLoadMoreListener(this.f73333m);
        this.f73322b.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: pk.u0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                LeaveTypeRankingActivity.m78723c5(this.f142108a);
            }
        });
        this.f73323c.addOnScrollListener(new C19893f());
        this.f73325e.setOnSwitchCheckedListener(new C19894g());
        this.f73321a.m78711s(new LeaveRankingAdapter.InterfaceC19887c() { // from class: pk.v0
            @Override // com.chaoxing.mobile.office.attendance.statistics.LeaveRankingAdapter.InterfaceC19887c
            /* renamed from: a */
            public final void mo78717a(int i11) {
                LeaveTypeRankingActivity.m78721a5(this.f142111a, i11);
            }
        });
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    public void initData() {
        m78739E5(this.f73325e.getLeaveType());
    }

    /* renamed from: z5 */
    public final ASQueryParams m78744z5() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDate(C20143w1.m79478A(this.f73331k.getDate()));
        aSQueryParams.setMonth(C20143w1.m79478A(this.f73331k.getDate()));
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setOrgId(this.f73331k.getDepartmentID());
        return aSQueryParams;
    }

    /* renamed from: E5 */
    public final void m78739E5(int type) {
        ASQueryParams aSQueryParamsM78744z5 = m78744z5();
        aSQueryParamsM78744z5.setEnc(C33154n.m134641f("[datetime=" + aSQueryParamsM78744z5.getDateTime() + "][deptId=" + aSQueryParamsM78744z5.getDeptId() + "][groupId=" + aSQueryParamsM78744z5.getOrgId() + "][month=" + aSQueryParamsM78744z5.getMonth() + "][sign=officeApp][type=" + type + "][uid=" + aSQueryParamsM78744z5.getUid() + "]" + C20077a2.m79228a()));
        this.f73327g.m79574g(aSQueryParamsM78744z5, type);
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    /* renamed from: W4 */
    public void mo78005W4() {
        ASBundleParams aSBundleParams = (ASBundleParams) getIntent().getParcelableExtra("params");
        this.f73331k = aSBundleParams;
        if (aSBundleParams == null) {
            finish();
        }
        this.f73327g = (LeaveRankingViewModel) new ViewModelProvider(this).get(LeaveRankingViewModel.class);
        this.f73328h = (ASErrorLayout) findViewById(C8207R.id.errorLayout);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(C8207R.id.swipeRefreshLayout);
        this.f73322b = swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        this.f73323c = (SwipeRecyclerView) findViewById(C8207R.id.recyclerView);
        PunchTopTitleLayout punchTopTitleLayout = (PunchTopTitleLayout) findViewById(C8207R.id.titleLayout);
        this.f73324d = (PunchLoadingView) findViewById(C8207R.id.loadingView);
        m78719C5();
        m78718A5();
        punchTopTitleLayout.m79926p(getString(C8207R.string.leave_ranking)).m79924n(8).m79918h();
        this.f73323c.setLayoutManager(new LinearLayoutManager(this));
        LeaveRankingAdapter leaveRankingAdapter = new LeaveRankingAdapter(this.f73330j);
        this.f73321a = leaveRankingAdapter;
        leaveRankingAdapter.m78712t(this.f73325e.getLeaveListType());
        this.f73323c.m131410c(this.f73325e);
        this.f73323c.m131409b(this.f73326f);
        this.f73323c.setLoadMoreView(this.f73326f);
        this.f73323c.setAutoLoadMore(true);
        this.f73323c.setAdapter(this.f73321a);
        this.f73323c.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.office.PunchBaseActivity
    /* renamed from: X4 */
    public void mo78006X4(Bundle savedInstanceState) {
        mo78005W4();
        m78742I5();
        mo78004U4();
        m78743y5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: y5 */
    public final void m78743y5() {
        getWeakHandler().post(new Runnable() { // from class: pk.w0
            @Override // java.lang.Runnable
            public final void run() {
                LeaveTypeRankingActivity.m78722b5(this.f142116a);
            }
        });
    }
}
