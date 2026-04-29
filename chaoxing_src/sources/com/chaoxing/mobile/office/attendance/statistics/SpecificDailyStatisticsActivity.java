package com.chaoxing.mobile.office.attendance.statistics;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.chaoxing.mobile.fanya.p229ui.AutoGridView;
import com.chaoxing.mobile.office.attendance.statistics.SpecificDailyStatisticsActivity;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.AbsentParams;
import com.chaoxing.mobile.office.bean.BaseStatisticsBean;
import com.chaoxing.mobile.office.bean.LeaveParams;
import com.chaoxing.mobile.office.bean.LeaveSsBean;
import com.chaoxing.mobile.office.bean.LeaveTypeBean;
import com.chaoxing.mobile.office.bean.LeaveTypeParams;
import com.chaoxing.mobile.office.bean.OutParams;
import com.chaoxing.mobile.office.bean.OutSsBean;
import com.chaoxing.mobile.office.bean.OvertimeParams;
import com.chaoxing.mobile.office.bean.OvertimeSsBean;
import com.chaoxing.mobile.office.bean.StatisticsParams;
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
import l30.C37317b;
import p584ft.C33154n;
import pk.C39002a2;
import pk.C39010d;
import pk.C39059t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SpecificDailyStatisticsActivity extends BaseActivity {

    /* renamed from: v */
    public static final String f73408v = "params";

    /* renamed from: w */
    public static final int f73409w = 20;

    /* renamed from: a */
    public CToolbar f73410a;

    /* renamed from: b */
    public RelativeLayout f73411b;

    /* renamed from: c */
    public TextView f73412c;

    /* renamed from: d */
    public AutoGridView f73413d;

    /* renamed from: e */
    public C39010d f73414e;

    /* renamed from: g */
    public StatisticsHeaderView f73416g;

    /* renamed from: h */
    public SwipeRecyclerView f73417h;

    /* renamed from: i */
    public SpecificDailyStatisticsAdapter f73418i;

    /* renamed from: k */
    public LoadMoreFooter f73420k;

    /* renamed from: l */
    public DailyLeaveViewModel f73421l;

    /* renamed from: m */
    public DailyOutViewModel f73422m;

    /* renamed from: n */
    public DailyOvertimeViewModel f73423n;

    /* renamed from: o */
    public DailyAbsentViewModel f73424o;

    /* renamed from: p */
    public ASErrorLayout f73425p;

    /* renamed from: q */
    public PunchLoadingView f73426q;

    /* renamed from: r */
    public SwipeRefreshLayout f73427r;

    /* renamed from: s */
    public StatisticsParams f73428s;

    /* renamed from: f */
    public final List<LeaveTypeBean> f73415f = new ArrayList();

    /* renamed from: j */
    public final List<BaseStatisticsBean> f73419j = new ArrayList();

    /* renamed from: t */
    public final SwipeRecyclerView.InterfaceC32249g f73429t = new C19910b();

    /* renamed from: u */
    public int f73430u = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificDailyStatisticsActivity$a */
    public class C19909a extends RecyclerView.OnScrollListener {
        public C19909a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            SpecificDailyStatisticsActivity.this.m78852x5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificDailyStatisticsActivity$b */
    public class C19910b implements SwipeRecyclerView.InterfaceC32249g {
        public C19910b() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            SpecificDailyStatisticsActivity.this.f73420k.mo31684f();
            SpecificDailyStatisticsActivity.m78847g5(SpecificDailyStatisticsActivity.this);
            SpecificDailyStatisticsActivity.this.initData();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m78841X4(SpecificDailyStatisticsActivity specificDailyStatisticsActivity, LeaveTypeParams leaveTypeParams) {
        if (leaveTypeParams == null) {
            specificDailyStatisticsActivity.f73426q.setVisibility(8);
            specificDailyStatisticsActivity.f73427r.setRefreshing(false);
            specificDailyStatisticsActivity.m78854C5();
            return;
        }
        specificDailyStatisticsActivity.getClass();
        if (leaveTypeParams.getLeaveTypeList() == null || leaveTypeParams.getLeaveTypeList().size() == 0) {
            specificDailyStatisticsActivity.f73426q.setVisibility(8);
            specificDailyStatisticsActivity.f73427r.setRefreshing(false);
            specificDailyStatisticsActivity.m78856F5();
        } else {
            C39059t0.m159052c(leaveTypeParams.getLeaveTypes());
            specificDailyStatisticsActivity.f73415f.clear();
            specificDailyStatisticsActivity.f73415f.addAll(leaveTypeParams.getLeaveTypeList());
            specificDailyStatisticsActivity.f73421l.m78464d(specificDailyStatisticsActivity.f73430u, 20, specificDailyStatisticsActivity.m78849i5());
        }
    }

    /* renamed from: i5 */
    private ASQueryParams m78849i5() {
        return m78857j5(true);
    }

    private void onError() {
        m78863w5(true);
    }

    /* renamed from: A5 */
    public final void m78853A5(int titleId, float titleSpSize, int titleColorId, int recordCount, int recordCountTextDpSize, int recordCountColorId, String recordSuffix, int recordSuffixTextDpSize, int recordSuffixColorId, int personCount, int personCountTextDpSize, int personCountColorId, String personSuffix, int personSuffixTextDpSize, int personSuffixColorId) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(recordCount + recordSuffix);
        int length = String.valueOf(recordCount).length();
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(recordCountTextDpSize, true), 0, length, 17);
        int i11 = recordCountColorId;
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(i11)), 0, length, 17);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(recordSuffixTextDpSize, true), length, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(recordSuffixColorId)), length, spannableStringBuilder.length(), 17);
        int userCount = this.f73428s.getType() == 7 ? this.f73428s.getUserCount() : personCount;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(userCount + personSuffix);
        int length2 = String.valueOf(userCount).length();
        spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(personCountTextDpSize, true), 0, length2, 17);
        Resources resources = getResources();
        if (this.f73428s.getType() != 7) {
            i11 = personCountColorId;
        }
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(resources.getColor(i11)), 0, length2, 17);
        spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(personSuffixTextDpSize, true), length2, spannableStringBuilder2.length(), 17);
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(getResources().getColor(personSuffixColorId)), length2, spannableStringBuilder2.length(), 17);
        this.f73416g.m79956f(titleId).m79959i(titleSpSize).m79958h(titleColorId).m79954d(spannableStringBuilder2).m79955e(spannableStringBuilder).setVisibility(0);
    }

    /* renamed from: C5 */
    public final void m78854C5() {
        m78855E5(true);
    }

    /* renamed from: F5 */
    public final void m78856F5() {
        m78855E5(false);
    }

    /* renamed from: z5 */
    public final void m78865z5() {
        m78863w5(false);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78838T4(SpecificDailyStatisticsActivity specificDailyStatisticsActivity, OutParams outParams) {
        specificDailyStatisticsActivity.f73426q.setVisibility(8);
        specificDailyStatisticsActivity.f73427r.setRefreshing(false);
        specificDailyStatisticsActivity.f73417h.setVisibility(0);
        if (outParams == null) {
            specificDailyStatisticsActivity.onError();
            return;
        }
        if (outParams.getTotal() <= 0) {
            specificDailyStatisticsActivity.m78865z5();
            return;
        }
        specificDailyStatisticsActivity.m78864y5(false, C8207R.string.wf_out_record, outParams.getTotal(), specificDailyStatisticsActivity.getResources().getString(C8207R.string.out_record_suffix), outParams.getUserCount(), specificDailyStatisticsActivity.getResources().getString(C8207R.string.out_person_suffix));
        List<OutSsBean> goOutList = outParams.getGoOutList();
        if (goOutList == null || goOutList.size() != 20) {
            specificDailyStatisticsActivity.f73417h.m131417o(false, false);
            specificDailyStatisticsActivity.f73420k.mo31685g(false, false);
        } else {
            specificDailyStatisticsActivity.f73417h.m131417o(false, true);
            specificDailyStatisticsActivity.f73420k.mo31685g(false, true);
        }
        if (goOutList != null && goOutList.size() > 0) {
            specificDailyStatisticsActivity.f73419j.addAll(goOutList);
            specificDailyStatisticsActivity.f73418i.notifyDataSetChanged();
        }
        specificDailyStatisticsActivity.m78852x5();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m78839U4(SpecificDailyStatisticsActivity specificDailyStatisticsActivity) {
        specificDailyStatisticsActivity.f73427r.setRefreshing(true);
        specificDailyStatisticsActivity.f73430u = 1;
        specificDailyStatisticsActivity.f73419j.clear();
        specificDailyStatisticsActivity.f73418i.notifyDataSetChanged();
        specificDailyStatisticsActivity.initData();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m78840W4(SpecificDailyStatisticsActivity specificDailyStatisticsActivity, AbsentParams absentParams) {
        specificDailyStatisticsActivity.f73426q.setVisibility(8);
        specificDailyStatisticsActivity.f73427r.setRefreshing(false);
        specificDailyStatisticsActivity.f73417h.setVisibility(0);
        if (absentParams == null) {
            specificDailyStatisticsActivity.onError();
            return;
        }
        if (absentParams.getTotal() <= 0) {
            specificDailyStatisticsActivity.m78865z5();
            return;
        }
        specificDailyStatisticsActivity.m78864y5(false, C8207R.string.wf_absent_record, absentParams.getTotal(), specificDailyStatisticsActivity.getResources().getString(C8207R.string.absent_record_suffix), absentParams.getUserCount(), specificDailyStatisticsActivity.getResources().getString(C8207R.string.absent_person_suffix));
        List<BaseStatisticsBean> noAttendList = absentParams.getNoAttendList();
        if (noAttendList == null || noAttendList.size() != 20) {
            specificDailyStatisticsActivity.f73417h.m131417o(false, false);
            specificDailyStatisticsActivity.f73420k.mo31685g(false, false);
        } else {
            specificDailyStatisticsActivity.f73417h.m131417o(false, true);
            specificDailyStatisticsActivity.f73420k.mo31685g(false, true);
        }
        if (noAttendList != null && noAttendList.size() > 0) {
            specificDailyStatisticsActivity.f73419j.addAll(noAttendList);
            specificDailyStatisticsActivity.f73418i.notifyDataSetChanged();
        }
        specificDailyStatisticsActivity.m78852x5();
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m78842a5(SpecificDailyStatisticsActivity specificDailyStatisticsActivity, LeaveParams leaveParams) {
        specificDailyStatisticsActivity.f73426q.setVisibility(8);
        specificDailyStatisticsActivity.f73427r.setRefreshing(false);
        specificDailyStatisticsActivity.f73417h.setVisibility(0);
        if (leaveParams == null) {
            specificDailyStatisticsActivity.onError();
            return;
        }
        if (leaveParams.getTotal() <= 0) {
            specificDailyStatisticsActivity.m78865z5();
            return;
        }
        specificDailyStatisticsActivity.m78864y5(true, C8207R.string.wf_leave_record, leaveParams.getTotal(), specificDailyStatisticsActivity.getResources().getString(C8207R.string.leave_record_suffix), leaveParams.getUserCount(), specificDailyStatisticsActivity.getResources().getString(C8207R.string.leave_person_suffix));
        specificDailyStatisticsActivity.f73414e.notifyDataSetChanged();
        List<LeaveSsBean> leaveList = leaveParams.getLeaveList();
        if (leaveList == null || leaveList.size() != 20) {
            specificDailyStatisticsActivity.f73417h.m131417o(false, false);
            specificDailyStatisticsActivity.f73420k.mo31685g(false, false);
        } else {
            specificDailyStatisticsActivity.f73417h.m131417o(false, true);
            specificDailyStatisticsActivity.f73420k.mo31685g(false, true);
        }
        if (leaveList != null && leaveList.size() > 0) {
            specificDailyStatisticsActivity.f73419j.addAll(leaveList);
            specificDailyStatisticsActivity.f73418i.notifyDataSetChanged();
        }
        specificDailyStatisticsActivity.m78852x5();
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m78843b5(SpecificDailyStatisticsActivity specificDailyStatisticsActivity, OvertimeParams overtimeParams) {
        specificDailyStatisticsActivity.f73426q.setVisibility(8);
        specificDailyStatisticsActivity.f73427r.setRefreshing(false);
        specificDailyStatisticsActivity.f73417h.setVisibility(0);
        if (overtimeParams == null) {
            specificDailyStatisticsActivity.onError();
            return;
        }
        if (overtimeParams.getTotal() <= 0) {
            specificDailyStatisticsActivity.m78865z5();
            return;
        }
        specificDailyStatisticsActivity.m78864y5(false, C8207R.string.wf_over_time_record, overtimeParams.getTotal(), specificDailyStatisticsActivity.getResources().getString(C8207R.string.overtime_record_suffix), overtimeParams.getUserCount(), specificDailyStatisticsActivity.getResources().getString(C8207R.string.overtime_person_suffix));
        List<OvertimeSsBean> overtimeList = overtimeParams.getOvertimeList();
        if (overtimeList == null || overtimeList.size() != 20) {
            specificDailyStatisticsActivity.f73417h.m131417o(false, false);
            specificDailyStatisticsActivity.f73420k.mo31685g(false, false);
        } else {
            specificDailyStatisticsActivity.f73417h.m131417o(false, true);
            specificDailyStatisticsActivity.f73420k.mo31685g(false, true);
        }
        if (overtimeList != null && overtimeList.size() > 0) {
            specificDailyStatisticsActivity.f73419j.addAll(overtimeList);
            specificDailyStatisticsActivity.f73418i.notifyDataSetChanged();
        }
        specificDailyStatisticsActivity.m78852x5();
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m78844c5(SpecificDailyStatisticsActivity specificDailyStatisticsActivity, CToolbar cToolbar, View view) {
        if (view == specificDailyStatisticsActivity.f73410a.getLeftAction()) {
            specificDailyStatisticsActivity.finish();
        }
    }

    /* renamed from: g5 */
    public static /* synthetic */ int m78847g5(SpecificDailyStatisticsActivity specificDailyStatisticsActivity) {
        int i11 = specificDailyStatisticsActivity.f73430u;
        specificDailyStatisticsActivity.f73430u = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        if (this.f73428s.getType() == 2) {
            this.f73422m.m78468b(this.f73430u, 20, m78849i5());
            return;
        }
        if (this.f73428s.getType() == 3) {
            this.f73423n.m78471b(this.f73430u, 20, m78849i5());
        } else if (this.f73428s.getType() == 1) {
            this.f73421l.m78465e(m78857j5(false));
        } else {
            this.f73424o.m78460c(this.f73430u, 20, m78849i5());
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.tool_bar);
        this.f73410a = cToolbar;
        cToolbar.setTitle(this.f73428s.getTitle());
        this.f73410a.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: pk.k1
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar2, View view) {
                SpecificDailyStatisticsActivity.m78844c5(this.f142071a, cToolbar2, view);
            }
        });
        m78851q5();
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(C8207R.id.refresh_layout);
        this.f73427r = swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        this.f73427r.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: pk.l1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                SpecificDailyStatisticsActivity.m78839U4(this.f142075a);
            }
        });
        if (this.f73428s.getType() == 2) {
            this.f73422m = (DailyOutViewModel) new ViewModelProvider(this).get(DailyOutViewModel.class);
            m78861u5();
        } else if (this.f73428s.getType() == 3) {
            this.f73423n = (DailyOvertimeViewModel) new ViewModelProvider(this).get(DailyOvertimeViewModel.class);
            m78862v5();
        } else if (this.f73428s.getType() == 1) {
            this.f73421l = (DailyLeaveViewModel) new ViewModelProvider(this).get(DailyLeaveViewModel.class);
            m78860t5();
        } else {
            this.f73416g.m79960j(false);
            this.f73424o = (DailyAbsentViewModel) new ViewModelProvider(this).get(DailyAbsentViewModel.class);
            m78859s5();
        }
        PunchLoadingView punchLoadingView = (PunchLoadingView) findViewById(C8207R.id.loading_view);
        this.f73426q = punchLoadingView;
        punchLoadingView.m79797d(0).m79796c(8).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m78852x5() {
        if (this.f73420k.m31680b()) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f73417h.getLayoutManager();
        if (C20086d1.m79259b(layoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (C20086d1.m79259b(this.f73417h.getAdapter())) {
                if (this.f73417h.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                    this.f73420k.m31681c();
                } else {
                    this.f73420k.m31683e();
                }
            }
        }
    }

    /* renamed from: E5 */
    public final void m78855E5(boolean isError) {
        this.f73412c.setVisibility(8);
        if (isError) {
            this.f73425p.m79613b(C8207R.drawable.as_page_error).m79614c(C8207R.string.wf_data_error).setVisibility(0);
        } else {
            this.f73425p.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_no_data).setVisibility(0);
        }
        this.f73416g.setVisibility(8);
        this.f73413d.setVisibility(8);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.f73411b.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
        this.f73411b.setLayoutParams(layoutParams);
        this.f73417h.setVisibility(0);
    }

    /* renamed from: j5 */
    public final ASQueryParams m78857j5(boolean isPaged) {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDate(C20143w1.m79490g(this.f73428s.getTime(), C37317b.f137893b));
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setOrgId(this.f73428s.getOrgId());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(isPaged ? "[cpage=" : "");
        sb2.append(isPaged ? Integer.valueOf(this.f73430u) : "");
        sb2.append(isPaged ? "]" : "");
        sb2.append("[date=");
        sb2.append(aSQueryParams.getDate());
        sb2.append("]");
        sb2.append("[datetime=");
        sb2.append(aSQueryParams.getDateTime());
        sb2.append("]");
        sb2.append("[deptId=");
        sb2.append(aSQueryParams.getDeptId());
        sb2.append("]");
        sb2.append("[groupId=");
        sb2.append(aSQueryParams.getOrgId());
        sb2.append("]");
        sb2.append(isPaged ? "[pageSize=" : "");
        sb2.append(isPaged ? 20 : "");
        sb2.append(isPaged ? "]" : "");
        sb2.append("[sign=");
        sb2.append("officeApp");
        sb2.append("]");
        sb2.append("[uid=");
        sb2.append(aSQueryParams.getUid());
        sb2.append("]");
        sb2.append(C20077a2.m79228a());
        aSQueryParams.setEnc(C33154n.m134641f(sb2.toString()));
        return aSQueryParams;
    }

    /* renamed from: s5 */
    public final void m78859s5() {
        this.f73424o.m78459b().observe(this, new Observer() { // from class: pk.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SpecificDailyStatisticsActivity.m78840W4(this.f142084a, (AbsentParams) obj);
            }
        });
    }

    /* renamed from: t5 */
    public final void m78860t5() {
        this.f73421l.m78466f().observe(this, new Observer() { // from class: pk.m1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SpecificDailyStatisticsActivity.m78841X4(this.f142078a, (LeaveTypeParams) obj);
            }
        });
        this.f73421l.m78463c().observe(this, new Observer() { // from class: pk.n1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SpecificDailyStatisticsActivity.m78842a5(this.f142081a, (LeaveParams) obj);
            }
        });
    }

    /* renamed from: u5 */
    public final void m78861u5() {
        this.f73422m.m78469c().observe(this, new Observer() { // from class: pk.q1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SpecificDailyStatisticsActivity.m78838T4(this.f142092a, (OutParams) obj);
            }
        });
    }

    /* renamed from: v5 */
    public final void m78862v5() {
        this.f73423n.m78472c().observe(this, new Observer() { // from class: pk.p1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SpecificDailyStatisticsActivity.m78843b5(this.f142088a, (OvertimeParams) obj);
            }
        });
    }

    /* renamed from: w5 */
    public final void m78863w5(boolean isError) {
        this.f73412c.setVisibility(this.f73428s.getType() == 1 ? 0 : 8);
        if (isError) {
            this.f73425p.m79613b(C8207R.drawable.as_page_error).m79614c(C8207R.string.wf_data_error).setVisibility(0);
        } else {
            this.f73425p.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_no_data).setVisibility(0);
        }
        if (this.f73428s.getType() == 1) {
            this.f73425p.setVisibility(8);
        }
        if (this.f73428s.getType() == 2) {
            m78853A5(C8207R.string.wf_out_record, 13.0f, C25727R.color.color_999999, 0, 14, C8207R.color.chaoxing_blue, getResources().getString(C8207R.string.out_record_suffix), 13, C25727R.color.color_999999, 0, 14, C8207R.color.wifi_yellow, getResources().getString(C8207R.string.out_person_suffix), 13, C25727R.color.color_999999);
        } else if (this.f73428s.getType() == 3) {
            m78853A5(C8207R.string.wf_over_time_record, 13.0f, C25727R.color.color_999999, 0, 14, C8207R.color.chaoxing_blue, getResources().getString(C8207R.string.overtime_record_suffix), 13, C25727R.color.color_999999, 0, 14, C8207R.color.wifi_yellow, getResources().getString(C8207R.string.overtime_person_suffix), 13, C25727R.color.color_999999);
        } else if (this.f73428s.getType() == 1) {
            m78853A5(C8207R.string.wf_leave_record, 13.0f, C25727R.color.color_999999, 0, 14, C8207R.color.chaoxing_blue, getResources().getString(C8207R.string.leave_record_suffix), 13, C25727R.color.color_999999, 0, 14, C8207R.color.wifi_yellow, getResources().getString(C8207R.string.leave_person_suffix), 13, C25727R.color.color_999999);
        } else if (this.f73428s.getType() == 7) {
            m78853A5(C8207R.string.wf_absent_record, 13.0f, C25727R.color.color_999999, 0, 14, C8207R.color.chaoxing_blue, getResources().getString(C8207R.string.absent_record_suffix), 13, C25727R.color.color_999999, 0, 14, C8207R.color.wifi_yellow, getResources().getString(C8207R.string.absent_person_suffix), 13, C25727R.color.color_999999);
        }
        if (this.f73428s.getType() == 1) {
            this.f73414e.notifyDataSetChanged();
            this.f73413d.setVisibility(0);
        } else {
            this.f73413d.setVisibility(8);
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.f73411b.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
        this.f73411b.setLayoutParams(layoutParams);
    }

    /* renamed from: y5 */
    public final void m78864y5(boolean isLeave, int titleId, int recordCount, String recordSuffix, int personCount, String personSuffix) {
        this.f73412c.setVisibility(isLeave ? 0 : 8);
        this.f73413d.setVisibility(isLeave ? 0 : 8);
        int i11 = C25727R.color.color_999999;
        m78853A5(titleId, 13.0f, i11, recordCount, 14, C8207R.color.chaoxing_blue, recordSuffix, 13, i11, personCount, 14, C8207R.color.wifi_yellow, personSuffix, 13, i11);
        this.f73425p.setVisibility(8);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.f73411b.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        this.f73411b.setLayoutParams(layoutParams);
    }

    /* renamed from: l5 */
    private void m78850l5() {
        this.f73428s = (StatisticsParams) getIntent().getParcelableExtra("params");
    }

    /* renamed from: q5 */
    private void m78851q5() {
        m78858n5();
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f73420k = loadMoreFooter;
        loadMoreFooter.mo31679a(this.f73429t);
        this.f73420k.m31681c();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.recycler_view);
        this.f73417h = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f73417h.m131410c(this.f73411b);
        this.f73417h.m131409b(this.f73420k);
        this.f73417h.setLoadMoreView(this.f73420k);
        this.f73417h.setAutoLoadMore(true);
        this.f73417h.addOnScrollListener(new C19909a());
        this.f73417h.setLoadMoreListener(this.f73429t);
        SpecificDailyStatisticsAdapter specificDailyStatisticsAdapter = new SpecificDailyStatisticsAdapter(this, this.f73419j, this.f73428s.getType());
        this.f73418i = specificDailyStatisticsAdapter;
        this.f73417h.setAdapter(specificDailyStatisticsAdapter);
        this.f73417h.setVisibility(8);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public final void m78858n5() {
        int i11;
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(this).inflate(C8207R.layout.view_header_daily_statistics, (ViewGroup) null);
        this.f73411b = relativeLayout;
        relativeLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        TextView textView = (TextView) this.f73411b.findViewById(C8207R.id.date);
        this.f73412c = textView;
        textView.setText(C20143w1.m79490g(this.f73428s.getTime(), C37317b.f137893b));
        TextView textView2 = this.f73412c;
        int i12 = 0;
        if (this.f73428s.getType() != 2 && this.f73428s.getType() != 3) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView2.setVisibility(i11);
        AutoGridView autoGridView = (AutoGridView) this.f73411b.findViewById(C8207R.id.summary_view);
        this.f73413d = autoGridView;
        if (this.f73428s.getType() == 2 || this.f73428s.getType() == 3) {
            i12 = 8;
        }
        autoGridView.setVisibility(i12);
        C39010d c39010d = new C39010d(this, this.f73415f);
        this.f73414e = c39010d;
        this.f73413d.setAdapter((ListAdapter) c39010d);
        StatisticsHeaderView statisticsHeaderView = (StatisticsHeaderView) this.f73411b.findViewById(C8207R.id.head_view);
        this.f73416g = statisticsHeaderView;
        statisticsHeaderView.setVisibility(8);
        this.f73416g.m79960j(true);
        ASErrorLayout aSErrorLayout = (ASErrorLayout) this.f73411b.findViewById(C8207R.id.error_layout);
        this.f73425p = aSErrorLayout;
        aSErrorLayout.setVisibility(8);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_specific_daily_statistics);
        m78850l5();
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
