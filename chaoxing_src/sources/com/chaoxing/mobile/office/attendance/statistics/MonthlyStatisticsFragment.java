package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.apiresponse.AttendanceGroupResponse;
import com.chaoxing.mobile.office.apiresponse.MonthlyCountResponse;
import com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsAdapter;
import com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsFragment;
import com.chaoxing.mobile.office.bean.ASBundleParams;
import com.chaoxing.mobile.office.bean.ASLateEarlyParams;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.CountDateBean;
import com.chaoxing.mobile.office.bean.MSAttendanceBean;
import com.chaoxing.mobile.office.bean.MonthlyCountBean;
import com.chaoxing.mobile.office.bean.StatisticsParams;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.widget.AttendanceGroupSelectLayout;
import com.chaoxing.mobile.office.widget.MSHeaderView;
import com.chaoxing.mobile.office.widget.OffsetLinearLayoutManager;
import com.chaoxing.mobile.office.widget.PunchLoadingView;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import p584ft.C33154n;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyStatisticsFragment extends BaseFragment {

    /* renamed from: e */
    public MonthlyStatisticsAdapter f73363e;

    /* renamed from: f */
    public PunchLoadingView f73364f;

    /* renamed from: g */
    public MonthlyStatisticsViewModel f73365g;

    /* renamed from: i */
    public MSHeaderView f73367i;

    /* renamed from: j */
    public SwipeRefreshLayout f73368j;

    /* renamed from: k */
    public SwipeRecyclerView f73369k;

    /* renamed from: h */
    public final List<MSAttendanceBean> f73366h = new ArrayList();

    /* renamed from: l */
    public final Observer<AttendanceGroupResponse> f73370l = new C19901a();

    /* renamed from: m */
    public final Observer<Boolean> f73371m = new C19902b();

    /* renamed from: n */
    public final Observer<MonthlyCountResponse> f73372n = new C19903c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsFragment$a */
    public class C19901a implements Observer<AttendanceGroupResponse> {
        public C19901a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable AttendanceGroupResponse response) {
            ArrayList arrayList = new ArrayList();
            if (C20086d1.m79259b(response) && response.isSuccess() && !C22766f.m91330a(response.getData())) {
                arrayList.addAll(response.getData());
            }
            if (C22766f.m91330a(arrayList)) {
                MonthlyStatisticsFragment.this.f73367i.m79750c();
            } else {
                AttendanceRules attendanceRules = (AttendanceRules) arrayList.get(0);
                if (attendanceRules != null) {
                    MonthlyStatisticsFragment.this.f73367i.m79754g(attendanceRules.getId(), attendanceRules.getName(), arrayList);
                }
            }
            MonthlyStatisticsFragment.this.m78787D9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsFragment$b */
    public class C19902b implements Observer<Boolean> {
        public C19902b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            MonthlyStatisticsFragment.this.f73364f.m79797d(aBoolean == Boolean.TRUE ? 0 : 8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsFragment$c */
    public class C19903c implements Observer<MonthlyCountResponse> {
        public C19903c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable MonthlyCountResponse response) {
            if (response == null || !response.isSuccess()) {
                MonthlyStatisticsFragment.this.m78788F9(null);
            } else {
                List<CountDateBean> dailyCounts = response.getData().getDailyCounts();
                MonthlyStatisticsFragment.this.m78788F9(response.getData());
                if (!C22766f.m91330a(dailyCounts)) {
                    MonthlyStatisticsFragment.this.f73367i.m79752e(dailyCounts);
                }
            }
            MonthlyStatisticsFragment.this.f73365g.m78811n(false);
        }
    }

    /* renamed from: B9 */
    private void m78771B9() {
        this.f73368j.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: pk.b1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                MonthlyStatisticsFragment.m78779n9(this.f142026a);
            }
        });
        this.f73363e.m78765o(new MonthlyStatisticsAdapter.InterfaceC19900c() { // from class: pk.c1
            @Override // com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsAdapter.InterfaceC19900c
            /* renamed from: a */
            public final void mo78769a(int i11) {
                MonthlyStatisticsFragment.m78777l9(this.f142033a, i11);
            }
        });
    }

    /* renamed from: C9 */
    private void m78772C9(View view) {
        this.f73365g = (MonthlyStatisticsViewModel) new ViewModelProvider(this).get(MonthlyStatisticsViewModel.class);
        this.f73364f = (PunchLoadingView) view.findViewById(C8207R.id.loadingView);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(C8207R.id.swipeRefreshLayout);
        this.f73368j = swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.monthlyRecyclerView);
        this.f73369k = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new OffsetLinearLayoutManager(getActivity()));
        this.f73369k.m131410c(m78791v9());
        MonthlyStatisticsAdapter monthlyStatisticsAdapter = new MonthlyStatisticsAdapter(this.f73366h);
        this.f73363e = monthlyStatisticsAdapter;
        this.f73369k.setAdapter(monthlyStatisticsAdapter);
    }

    /* renamed from: E9 */
    public static MonthlyStatisticsFragment m78773E9() {
        return new MonthlyStatisticsFragment();
    }

    /* renamed from: G9 */
    private void m78774G9() {
        this.f73365g.m78809l().observe(getViewLifecycleOwner(), this.f73371m);
        this.f73365g.m78804g().observe(getViewLifecycleOwner(), this.f73372n);
        this.f73365g.m78803f().observe(getViewLifecycleOwner(), this.f73370l);
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m78775j9(MonthlyStatisticsFragment monthlyStatisticsFragment, int i11, String str) {
        monthlyStatisticsFragment.f73368j.setRefreshing(true);
        monthlyStatisticsFragment.f73367i.m79756i(str).setGroupId(i11);
        monthlyStatisticsFragment.m78787D9();
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m78776k9(MonthlyStatisticsFragment monthlyStatisticsFragment) {
        monthlyStatisticsFragment.f73368j.setRefreshing(true);
        monthlyStatisticsFragment.m78770A9();
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m78777l9(MonthlyStatisticsFragment monthlyStatisticsFragment, int i11) {
        MSAttendanceBean mSAttendanceBean = monthlyStatisticsFragment.f73366h.get(i11);
        switch (mSAttendanceBean.getType()) {
            case 1:
                monthlyStatisticsFragment.m78794z9();
                break;
            case 2:
                monthlyStatisticsFragment.m78789H9(monthlyStatisticsFragment.getString(C8207R.string.wf_out_count), 2, monthlyStatisticsFragment.f73367i.getDateTime(), mSAttendanceBean);
                break;
            case 3:
                monthlyStatisticsFragment.m78789H9(monthlyStatisticsFragment.getString(C8207R.string.wf_over_time_count), 3, monthlyStatisticsFragment.f73367i.getDateTime(), mSAttendanceBean);
                break;
            case 4:
                monthlyStatisticsFragment.m78789H9(monthlyStatisticsFragment.getString(C8207R.string.wf_attendance_count), 4, monthlyStatisticsFragment.f73367i.getDateTime(), mSAttendanceBean);
                break;
            case 5:
                monthlyStatisticsFragment.m78793y9(true);
                break;
            case 6:
                monthlyStatisticsFragment.m78793y9(false);
                break;
        }
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m78778m9(MonthlyStatisticsFragment monthlyStatisticsFragment, long j11) {
        monthlyStatisticsFragment.f73368j.setRefreshing(true);
        monthlyStatisticsFragment.m78787D9();
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m78779n9(MonthlyStatisticsFragment monthlyStatisticsFragment) {
        monthlyStatisticsFragment.f73368j.setRefreshing(true);
        monthlyStatisticsFragment.m78787D9();
    }

    /* renamed from: x9 */
    private ASQueryParams m78786x9() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDate(C20143w1.m79478A(this.f73367i.getDateTime()));
        aSQueryParams.setMonth(C20143w1.m79478A(this.f73367i.getDateTime()));
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setOrgId(this.f73367i.getDepartmentID());
        return aSQueryParams;
    }

    /* renamed from: F9 */
    public final void m78788F9(MonthlyCountBean countBean) {
        this.f73366h.clear();
        for (int i11 = 0; i11 < 6; i11++) {
            MSAttendanceBean mSAttendanceBean = new MSAttendanceBean();
            mSAttendanceBean.setShow(1);
            if (i11 == 0) {
                mSAttendanceBean.setType(4);
                mSAttendanceBean.setName(getString(C8207R.string.wf_attendance_count));
                mSAttendanceBean.setUserCount(countBean != null ? countBean.getAttendCount() : 0);
            } else if (i11 == 1) {
                mSAttendanceBean.setType(5);
                mSAttendanceBean.setName(getString(C8207R.string.wf_late_count));
                mSAttendanceBean.setUserCount(countBean != null ? countBean.getLateCount() : 0);
            } else if (i11 == 2) {
                mSAttendanceBean.setType(6);
                mSAttendanceBean.setName(getString(C8207R.string.wf_early_count));
                mSAttendanceBean.setUserCount(countBean != null ? countBean.getEarlyCount() : 0);
            } else if (i11 == 3) {
                mSAttendanceBean.setType(1);
                mSAttendanceBean.setName(getString(C8207R.string.wf_leave_count));
                mSAttendanceBean.setUserCount(countBean != null ? countBean.getLeaveCount() : 0);
            } else if (i11 == 4) {
                mSAttendanceBean.setType(2);
                mSAttendanceBean.setName(getString(C8207R.string.wf_out_count));
                mSAttendanceBean.setUserCount(countBean != null ? countBean.getGoOutCount() : 0);
                mSAttendanceBean.setNumber(countBean != null ? countBean.getGoOutTotalCount() : 0);
            } else {
                mSAttendanceBean.setType(3);
                mSAttendanceBean.setName(getString(C8207R.string.wf_over_time_count));
                mSAttendanceBean.setUserCount(countBean != null ? countBean.getOvertimeCount() : 0);
                mSAttendanceBean.setNumber(countBean != null ? countBean.getOvertimeTotalCount() : 0);
            }
            if (mSAttendanceBean.getShow() != 0) {
                this.f73366h.add(mSAttendanceBean);
            }
        }
        this.f73368j.setRefreshing(false);
        this.f73363e.notifyDataSetChanged();
        if (this.f73369k.computeVerticalScrollOffset() != 0) {
            SwipeRecyclerView swipeRecyclerView = this.f73369k;
            swipeRecyclerView.scrollTo(0, swipeRecyclerView.computeVerticalScrollOffset());
        }
    }

    /* renamed from: H9 */
    public final void m78789H9(String title, int type, long time, MSAttendanceBean msBean) {
        Intent intent = new Intent(getActivity(), (Class<?>) SpecificMonthlyUserCountActivity.class);
        StatisticsParams statisticsParams = new StatisticsParams();
        statisticsParams.setTitle(title);
        statisticsParams.setType(type);
        statisticsParams.setTime(time);
        statisticsParams.setOrgId(this.f73367i.getDepartmentID());
        statisticsParams.setUserCount(msBean.getUserCount());
        statisticsParams.setNumber(msBean.getNumber());
        intent.putExtra("params", statisticsParams);
        startActivity(intent);
    }

    /* renamed from: u9 */
    public final ASBundleParams m78790u9() {
        return new ASBundleParams().setDate(this.f73367i.getDateTime()).setDepartmentID(this.f73367i.getDepartmentID());
    }

    /* renamed from: v9 */
    public final MSHeaderView m78791v9() {
        MSHeaderView mSHeaderView = new MSHeaderView(getActivity());
        this.f73367i = mSHeaderView;
        mSHeaderView.m79757j(new MSHeaderView.InterfaceC20171a() { // from class: pk.z0
            @Override // com.chaoxing.mobile.office.widget.MSHeaderView.InterfaceC20171a
            /* renamed from: a */
            public final void mo79759a(long j11) {
                MonthlyStatisticsFragment.m78778m9(this.f142139a, j11);
            }
        }).setOnAttendanceGroupSelectListener(new AttendanceGroupSelectLayout.InterfaceC20161a() { // from class: pk.a1
            @Override // com.chaoxing.mobile.office.widget.AttendanceGroupSelectLayout.InterfaceC20161a
            /* renamed from: a */
            public final void mo79641a(int i11, String str) {
                MonthlyStatisticsFragment.m78775j9(this.f142021a, i11, str);
            }
        });
        return this.f73367i;
    }

    /* renamed from: w9 */
    public final ASLateEarlyParams m78792w9(boolean lateEntry) {
        ASLateEarlyParams aSLateEarlyParams = new ASLateEarlyParams();
        aSLateEarlyParams.setLateEntry(lateEntry);
        aSLateEarlyParams.setDailyEntry(false);
        aSLateEarlyParams.setOrgId(this.f73367i.getDepartmentID());
        aSLateEarlyParams.setTime(this.f73367i.getDateTime());
        return aSLateEarlyParams;
    }

    /* renamed from: z9 */
    public final void m78794z9() {
        Intent intent = new Intent(getActivity(), (Class<?>) LeaveTypeRankingActivity.class);
        intent.putExtra("params", m78790u9());
        startActivity(intent);
    }

    /* renamed from: A9 */
    private void m78770A9() {
        ASQueryParams aSQueryParamsM78786x9 = m78786x9();
        aSQueryParamsM78786x9.setEnc(C33154n.m134641f("[datetime=" + aSQueryParamsM78786x9.getDateTime() + "][deptId=" + aSQueryParamsM78786x9.getDeptId() + "][sign=officeApp][uid=" + aSQueryParamsM78786x9.getUid() + "]" + C20077a2.m79228a()));
        this.f73365g.m78802e(aSQueryParamsM78786x9);
    }

    /* renamed from: t9 */
    private void m78785t9() {
        m22178i9().post(new Runnable() { // from class: pk.d1
            @Override // java.lang.Runnable
            public final void run() {
                MonthlyStatisticsFragment.m78776k9(this.f142040a);
            }
        });
    }

    /* renamed from: D9 */
    public final void m78787D9() {
        ASQueryParams aSQueryParamsM78786x9 = m78786x9();
        aSQueryParamsM78786x9.setEnc(C33154n.m134641f("[datetime=" + aSQueryParamsM78786x9.getDateTime() + "][deptId=" + aSQueryParamsM78786x9.getDeptId() + "][groupId=" + aSQueryParamsM78786x9.getOrgId() + "][month=" + aSQueryParamsM78786x9.getMonth() + "][sign=officeApp][uid=" + aSQueryParamsM78786x9.getUid() + "]" + C20077a2.m79228a()));
        this.f73365g.m78810m(aSQueryParamsM78786x9);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_monthly_statistics, container, false);
        m78772C9(viewInflate);
        m78771B9();
        m78774G9();
        m78785t9();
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

    /* renamed from: y9 */
    public final void m78793y9(boolean lateEntry) {
        if (C20086d1.m79259b(getContext())) {
            Intent intent = new Intent(getContext(), (Class<?>) LateEarlyListActivity.class);
            intent.putExtra("params", m78792w9(lateEntry));
            getContext().startActivity(intent);
        }
    }
}
