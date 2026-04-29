package com.chaoxing.mobile.office.attendance.statistics;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.office.attendance.statistics.SpecificMonthlyUserCountActivity;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.StatisticsParams;
import com.chaoxing.mobile.office.bean.UserCountBean;
import com.chaoxing.mobile.office.bean.UserCountParams;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.widget.ASErrorLayout;
import com.chaoxing.mobile.office.widget.PunchLoadingView;
import com.chaoxing.mobile.office.widget.StatisticsHeaderView;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import p584ft.C33154n;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SpecificMonthlyUserCountActivity extends BaseActivity {

    /* renamed from: o */
    public static final String f73445o = "params";

    /* renamed from: p */
    public static final int f73446p = 20;

    /* renamed from: a */
    public CToolbar f73447a;

    /* renamed from: b */
    public RelativeLayout f73448b;

    /* renamed from: c */
    public StatisticsHeaderView f73449c;

    /* renamed from: d */
    public ASErrorLayout f73450d;

    /* renamed from: e */
    public SwipeRecyclerView f73451e;

    /* renamed from: f */
    public SpecificMonthlyUserCountAdapter f73452f;

    /* renamed from: g */
    public SpecificMonthlyUserCountViewModel f73453g;

    /* renamed from: i */
    public LoadMoreFooter f73455i;

    /* renamed from: j */
    public PunchLoadingView f73456j;

    /* renamed from: k */
    public SwipeRefreshLayout f73457k;

    /* renamed from: l */
    public StatisticsParams f73458l;

    /* renamed from: h */
    public final List<UserCountBean> f73454h = new ArrayList();

    /* renamed from: m */
    public final SwipeRecyclerView.InterfaceC32249g f73459m = new C19915b();

    /* renamed from: n */
    public int f73460n = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificMonthlyUserCountActivity$a */
    public class C19914a extends RecyclerView.OnScrollListener {
        public C19914a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            SpecificMonthlyUserCountActivity.this.m78886j5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificMonthlyUserCountActivity$b */
    public class C19915b implements SwipeRecyclerView.InterfaceC32249g {
        public C19915b() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            SpecificMonthlyUserCountActivity.this.f73455i.mo31684f();
            SpecificMonthlyUserCountActivity.m78879b5(SpecificMonthlyUserCountActivity.this);
            SpecificMonthlyUserCountActivity.this.initData();
        }
    }

    /* renamed from: l5 */
    private void m78887l5() {
        m78885i5(false);
    }

    private void onError() {
        m78885i5(true);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78874T4(SpecificMonthlyUserCountActivity specificMonthlyUserCountActivity) {
        specificMonthlyUserCountActivity.f73457k.setRefreshing(true);
        specificMonthlyUserCountActivity.f73460n = 1;
        specificMonthlyUserCountActivity.f73454h.clear();
        specificMonthlyUserCountActivity.f73452f.notifyDataSetChanged();
        specificMonthlyUserCountActivity.initData();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m78875U4(SpecificMonthlyUserCountActivity specificMonthlyUserCountActivity, UserCountParams userCountParams) {
        specificMonthlyUserCountActivity.f73456j.setVisibility(8);
        specificMonthlyUserCountActivity.f73457k.setRefreshing(false);
        specificMonthlyUserCountActivity.f73451e.setVisibility(0);
        if (userCountParams == null) {
            specificMonthlyUserCountActivity.onError();
            return;
        }
        if (userCountParams.getUserList() == null || userCountParams.getUserList().size() == 0) {
            specificMonthlyUserCountActivity.m78887l5();
            return;
        }
        specificMonthlyUserCountActivity.f73450d.setVisibility(8);
        if (specificMonthlyUserCountActivity.f73458l.getType() == 2) {
            specificMonthlyUserCountActivity.m78888n5(specificMonthlyUserCountActivity.getResources().getString(C8207R.string.wf_out_person_count), specificMonthlyUserCountActivity.f73458l.getUserCount(), specificMonthlyUserCountActivity.getResources().getString(C8207R.string.out_count2), specificMonthlyUserCountActivity.f73458l.getNumber());
        } else if (specificMonthlyUserCountActivity.f73458l.getType() == 3) {
            specificMonthlyUserCountActivity.m78888n5(specificMonthlyUserCountActivity.getResources().getString(C8207R.string.overtime_person_count), specificMonthlyUserCountActivity.f73458l.getUserCount(), specificMonthlyUserCountActivity.getResources().getString(C8207R.string.overtime_count2), specificMonthlyUserCountActivity.f73458l.getNumber());
        } else if (specificMonthlyUserCountActivity.f73458l.getType() == 4) {
            specificMonthlyUserCountActivity.m78888n5("", -1, specificMonthlyUserCountActivity.getResources().getString(C8207R.string.attendance_count2), specificMonthlyUserCountActivity.f73458l.getUserCount());
        }
        List<UserCountBean> userList = userCountParams.getUserList();
        if (userList == null || userList.size() != 20) {
            specificMonthlyUserCountActivity.f73451e.m131417o(false, false);
            specificMonthlyUserCountActivity.f73455i.mo31685g(false, false);
        } else {
            specificMonthlyUserCountActivity.f73451e.m131417o(false, true);
            specificMonthlyUserCountActivity.f73455i.mo31685g(false, true);
        }
        if (userList != null && userList.size() > 0) {
            specificMonthlyUserCountActivity.f73454h.addAll(userList);
            specificMonthlyUserCountActivity.f73452f.notifyDataSetChanged();
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) specificMonthlyUserCountActivity.f73448b.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        specificMonthlyUserCountActivity.f73448b.setLayoutParams(layoutParams);
        specificMonthlyUserCountActivity.m78886j5();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m78876W4(SpecificMonthlyUserCountActivity specificMonthlyUserCountActivity, CToolbar cToolbar, View view) {
        if (view == specificMonthlyUserCountActivity.f73447a.getLeftAction()) {
            specificMonthlyUserCountActivity.finish();
        }
    }

    /* renamed from: b5 */
    public static /* synthetic */ int m78879b5(SpecificMonthlyUserCountActivity specificMonthlyUserCountActivity) {
        int i11 = specificMonthlyUserCountActivity.f73460n;
        specificMonthlyUserCountActivity.f73460n = i11 + 1;
        return i11;
    }

    /* renamed from: e5 */
    private ASQueryParams m78881e5() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setMonth(C20143w1.m79478A(this.f73458l.getTime()));
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setOrgId(this.f73458l.getOrgId());
        aSQueryParams.setEnc(C33154n.m134641f("[cpage=" + this.f73460n + "][datetime=" + aSQueryParams.getDateTime() + "][deptId=" + aSQueryParams.getDeptId() + "][groupId=" + aSQueryParams.getOrgId() + "][month=" + aSQueryParams.getMonth() + "][pageSize=20][sign=officeApp][uid=" + aSQueryParams.getUid() + "]" + C20077a2.m79228a()));
        return aSQueryParams;
    }

    /* renamed from: h5 */
    private void m78884h5() {
        this.f73453g.m78903b().observe(this, new Observer() { // from class: pk.u1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SpecificMonthlyUserCountActivity.m78875U4(this.f142109a, (UserCountParams) obj);
            }
        });
    }

    /* renamed from: i5 */
    private void m78885i5(boolean isError) {
        if (this.f73458l.getType() == 2) {
            m78888n5(getResources().getString(C8207R.string.wf_out_person_count), 0, getResources().getString(C8207R.string.out_count2), 0);
        } else if (this.f73458l.getType() == 3) {
            m78888n5(getResources().getString(C8207R.string.overtime_person_count), 0, getResources().getString(C8207R.string.overtime_count2), 0);
        } else if (this.f73458l.getType() == 4) {
            m78888n5("", -1, getResources().getString(C8207R.string.attendance_count2), 0);
        }
        if (isError) {
            this.f73450d.m79613b(C8207R.drawable.as_page_error).m79614c(C8207R.string.wf_data_error).setVisibility(0);
        } else {
            this.f73450d.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_no_data).setVisibility(0);
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.f73448b.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
        this.f73448b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        this.f73453g.m78904c(this.f73460n, 20, m78881e5(), this.f73458l.getType());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f73447a = cToolbar;
        cToolbar.setTitle(this.f73458l.getTitle());
        this.f73447a.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: pk.s1
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar2, View view) {
                SpecificMonthlyUserCountActivity.m78876W4(this.f142101a, cToolbar2, view);
            }
        });
        m78883g5();
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(C8207R.id.refresh_layout);
        this.f73457k = swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        this.f73457k.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: pk.t1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                SpecificMonthlyUserCountActivity.m78874T4(this.f142106a);
            }
        });
        this.f73453g = (SpecificMonthlyUserCountViewModel) new ViewModelProvider(this).get(SpecificMonthlyUserCountViewModel.class);
        m78884h5();
        PunchLoadingView punchLoadingView = (PunchLoadingView) findViewById(C8207R.id.loading_view);
        this.f73456j = punchLoadingView;
        punchLoadingView.m79796c(8).m79797d(0).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m78886j5() {
        if (this.f73455i.m31680b()) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f73451e.getLayoutManager();
        if (C20086d1.m79259b(layoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (C20086d1.m79259b(this.f73451e.getAdapter())) {
                if (this.f73451e.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                    this.f73455i.m31681c();
                } else {
                    this.f73455i.m31683e();
                }
            }
        }
    }

    /* renamed from: f5 */
    private void m78882f5() {
        this.f73458l = (StatisticsParams) getIntent().getParcelableExtra("params");
    }

    /* renamed from: g5 */
    private void m78883g5() {
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(this).inflate(C8207R.layout.view_spec_monthly_usercount_header, (ViewGroup) null);
        this.f73448b = relativeLayout;
        relativeLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        StatisticsHeaderView statisticsHeaderView = (StatisticsHeaderView) this.f73448b.findViewById(C8207R.id.header_view);
        this.f73449c = statisticsHeaderView;
        statisticsHeaderView.m79957g(C20143w1.m79478A(this.f73458l.getTime())).m79958h(C25727R.color.color_999999);
        ASErrorLayout aSErrorLayout = (ASErrorLayout) this.f73448b.findViewById(C8207R.id.error_layout);
        this.f73450d = aSErrorLayout;
        aSErrorLayout.setVisibility(8);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f73455i = loadMoreFooter;
        loadMoreFooter.mo31679a(this.f73459m);
        this.f73455i.m31681c();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.recycler_view);
        this.f73451e = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f73451e.m131410c(this.f73448b);
        this.f73451e.m131409b(this.f73455i);
        this.f73451e.setLoadMoreView(this.f73455i);
        this.f73451e.setAutoLoadMore(true);
        this.f73451e.addOnScrollListener(new C19914a());
        this.f73451e.setLoadMoreListener(this.f73459m);
        SpecificMonthlyUserCountAdapter specificMonthlyUserCountAdapter = new SpecificMonthlyUserCountAdapter(this, this.f73454h, this.f73458l);
        this.f73452f = specificMonthlyUserCountAdapter;
        this.f73451e.setAdapter(specificMonthlyUserCountAdapter);
        this.f73451e.setVisibility(8);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public final void m78888n5(String userCountPrefix, int userCount, String leaveCountPrefix, int leaveCount) {
        if (!TextUtils.isEmpty(userCountPrefix) && userCount >= 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(userCountPrefix + userCount);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(C25727R.color.color_999999)), 0, userCountPrefix.length(), 17);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.chaoxing_blue)), userCountPrefix.length(), spannableStringBuilder.length(), 17);
            this.f73449c.m79955e(spannableStringBuilder);
        }
        if (!TextUtils.isEmpty(leaveCountPrefix) && leaveCount >= 0) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(leaveCountPrefix + leaveCount);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(getResources().getColor(C25727R.color.color_999999)), 0, leaveCountPrefix.length(), 17);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(getResources().getColor(C8207R.color.chaoxing_blue)), leaveCountPrefix.length(), spannableStringBuilder2.length(), 17);
            this.f73449c.m79954d(spannableStringBuilder2);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_specific_monthly_user_count);
        m78882f5();
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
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
}
