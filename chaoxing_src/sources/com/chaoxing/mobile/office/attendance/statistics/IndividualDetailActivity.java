package com.chaoxing.mobile.office.attendance.statistics;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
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
import com.chaoxing.mobile.InterfaceC8509b;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.office.attendance.statistics.IndividualDetailActivity;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.BaseStatisticsBean;
import com.chaoxing.mobile.office.bean.BaseStatisticsDataParams;
import com.chaoxing.mobile.office.bean.LeaveParams;
import com.chaoxing.mobile.office.bean.LeaveSsBean;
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
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import p584ft.C33154n;
import p770mj.C37762k;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class IndividualDetailActivity extends BaseActivity {

    /* renamed from: A */
    public static final String f73234A = "params";

    /* renamed from: B */
    public static final int f73235B = 20;

    /* renamed from: a */
    public String f73236a;

    /* renamed from: b */
    public String f73237b;

    /* renamed from: c */
    public String f73238c;

    /* renamed from: d */
    public String f73239d;

    /* renamed from: e */
    public String f73240e;

    /* renamed from: f */
    public String f73241f;

    /* renamed from: g */
    public String f73242g;

    /* renamed from: h */
    public String f73243h;

    /* renamed from: i */
    public CToolbar f73244i;

    /* renamed from: j */
    public RelativeLayout f73245j;

    /* renamed from: k */
    public RoundedImageView f73246k;

    /* renamed from: l */
    public TextView f73247l;

    /* renamed from: m */
    public TextView f73248m;

    /* renamed from: n */
    public TextView f73249n;

    /* renamed from: o */
    public TextView f73250o;

    /* renamed from: p */
    public SwipeRecyclerView f73251p;

    /* renamed from: q */
    public IndividualDetailAdapter f73252q;

    /* renamed from: s */
    public LoadMoreFooter f73254s;

    /* renamed from: t */
    public ASErrorLayout f73255t;

    /* renamed from: u */
    public PunchLoadingView f73256u;

    /* renamed from: v */
    public SwipeRefreshLayout f73257v;

    /* renamed from: w */
    public IndividualDetailViewModel f73258w;

    /* renamed from: x */
    public StatisticsParams f73259x;

    /* renamed from: r */
    public final List<BaseStatisticsBean> f73253r = new ArrayList();

    /* renamed from: y */
    public final SwipeRecyclerView.InterfaceC32249g f73260y = new C19876b();

    /* renamed from: z */
    public int f73261z = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.IndividualDetailActivity$a */
    public class C19875a extends RecyclerView.OnScrollListener {
        public C19875a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            IndividualDetailActivity.this.m78640n5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.IndividualDetailActivity$b */
    public class C19876b implements SwipeRecyclerView.InterfaceC32249g {
        public C19876b() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            IndividualDetailActivity.this.f73254s.mo31684f();
            IndividualDetailActivity.m78636e5(IndividualDetailActivity.this);
            IndividualDetailActivity.this.initData();
        }
    }

    /* renamed from: j5 */
    public final void m78642j5(String countPrefix, String countSuffix, String timePrefix, String timeSuffix) {
        m78643l5(true, countPrefix, 0, countSuffix, timePrefix, 0.0f, timeSuffix);
    }

    /* renamed from: l5 */
    public final void m78643l5(boolean isError, String countPrefix, int count, String countSuffix, String timePrefix, float time, String timeSuffix) {
        if (isError) {
            this.f73255t.m79613b(C8207R.drawable.as_page_error).m79614c(C8207R.string.wf_data_error).setVisibility(0);
        } else {
            this.f73255t.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_no_data).setVisibility(0);
        }
        this.f73251p.setVisibility(0);
        C26119y.m106942q(this, InterfaceC8509b.f27855n + this.f73259x.getUid() + "_50", this.f73246k, C8207R.drawable.ic_default_image);
        this.f73247l.setText(this.f73259x.getName());
        this.f73248m.setText(C20143w1.m79478A(this.f73259x.getTime()));
        int i11 = C8207R.color.color_333333;
        m78646t5(countPrefix, i11, count, C8207R.color.chaoxing_blue, countSuffix, i11, timePrefix, i11, m78648v5(time), C8207R.color.chaoxing_blue, timeSuffix, C8207R.color.color_333333);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.f73245j.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -1;
        this.f73245j.setLayoutParams(layoutParams);
    }

    /* renamed from: s5 */
    public final void m78645s5(String countPrefix, String countSuffix, String timePrefix, String timeSuffix) {
        m78643l5(false, countPrefix, 0, countSuffix, timePrefix, 0.0f, timeSuffix);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78629T4(IndividualDetailActivity individualDetailActivity, BaseStatisticsDataParams baseStatisticsDataParams) {
        individualDetailActivity.f73256u.setVisibility(8);
        individualDetailActivity.f73257v.setRefreshing(false);
        if (baseStatisticsDataParams == null) {
            if (individualDetailActivity.f73259x.getType() == 2) {
                individualDetailActivity.m78642j5(individualDetailActivity.f73236a, individualDetailActivity.f73242g, individualDetailActivity.f73237b, individualDetailActivity.f73243h);
                return;
            } else if (individualDetailActivity.f73259x.getType() == 3) {
                individualDetailActivity.m78642j5(individualDetailActivity.f73238c, individualDetailActivity.f73242g, individualDetailActivity.f73239d, individualDetailActivity.f73243h);
                return;
            } else {
                if (individualDetailActivity.f73259x.getType() == 1) {
                    individualDetailActivity.m78642j5(individualDetailActivity.f73240e, individualDetailActivity.f73242g, individualDetailActivity.f73241f, individualDetailActivity.f73243h);
                    return;
                }
                return;
            }
        }
        if (baseStatisticsDataParams instanceof OutParams) {
            List<OutSsBean> goOutList = ((OutParams) baseStatisticsDataParams).getGoOutList();
            if (goOutList == null || goOutList.size() == 0) {
                individualDetailActivity.m78645s5(individualDetailActivity.f73236a, individualDetailActivity.f73242g, individualDetailActivity.f73237b, individualDetailActivity.f73243h);
                return;
            } else {
                individualDetailActivity.m78644q5(goOutList, individualDetailActivity.f73236a, individualDetailActivity.f73259x.getNumber(), individualDetailActivity.f73242g, individualDetailActivity.f73237b, individualDetailActivity.f73259x.getDuration(), individualDetailActivity.f73243h);
                return;
            }
        }
        if (baseStatisticsDataParams instanceof OvertimeParams) {
            List<OvertimeSsBean> overtimeList = ((OvertimeParams) baseStatisticsDataParams).getOvertimeList();
            if (overtimeList == null || overtimeList.size() == 0) {
                individualDetailActivity.m78645s5(individualDetailActivity.f73238c, individualDetailActivity.f73242g, individualDetailActivity.f73239d, individualDetailActivity.f73243h);
                return;
            } else {
                individualDetailActivity.m78644q5(overtimeList, individualDetailActivity.f73238c, individualDetailActivity.f73259x.getNumber(), individualDetailActivity.f73242g, individualDetailActivity.f73239d, individualDetailActivity.f73259x.getDuration(), individualDetailActivity.f73243h);
                return;
            }
        }
        if (baseStatisticsDataParams instanceof LeaveParams) {
            List<LeaveSsBean> leaveList = ((LeaveParams) baseStatisticsDataParams).getLeaveList();
            if (leaveList == null || leaveList.size() == 0) {
                individualDetailActivity.m78645s5(individualDetailActivity.f73240e, individualDetailActivity.f73242g, individualDetailActivity.f73241f, individualDetailActivity.f73243h);
            } else {
                individualDetailActivity.m78644q5(leaveList, individualDetailActivity.f73240e, individualDetailActivity.f73259x.getNumber(), individualDetailActivity.f73242g, individualDetailActivity.f73241f, individualDetailActivity.f73259x.getDuration(), individualDetailActivity.f73243h);
            }
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m78632X4(IndividualDetailActivity individualDetailActivity, CToolbar cToolbar, View view) {
        if (view == individualDetailActivity.f73244i.getLeftAction()) {
            individualDetailActivity.finish();
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m78633a5(IndividualDetailActivity individualDetailActivity) {
        individualDetailActivity.f73257v.setRefreshing(true);
        individualDetailActivity.f73261z = 1;
        individualDetailActivity.f73253r.clear();
        individualDetailActivity.f73252q.notifyDataSetChanged();
        individualDetailActivity.initData();
    }

    /* renamed from: e5 */
    public static /* synthetic */ int m78636e5(IndividualDetailActivity individualDetailActivity) {
        int i11 = individualDetailActivity.f73261z;
        individualDetailActivity.f73261z = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        this.f73258w.m78659b(this.f73261z, 20, m78641g5(), this.f73259x.getType());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.tool_bar);
        this.f73244i = cToolbar;
        cToolbar.setTitle(this.f73259x.getTitle());
        this.f73244i.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: pk.g0
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar2, View view) {
                IndividualDetailActivity.m78632X4(this.f142053a, cToolbar2, view);
            }
        });
        m78639i5();
        PunchLoadingView punchLoadingView = (PunchLoadingView) findViewById(C8207R.id.loading_view);
        this.f73256u = punchLoadingView;
        punchLoadingView.m79797d(0).m79796c(8).setVisibility(0);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(C8207R.id.refresh_layout);
        this.f73257v = swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        this.f73257v.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: pk.h0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                IndividualDetailActivity.m78633a5(this.f142058a);
            }
        });
        IndividualDetailViewModel individualDetailViewModel = (IndividualDetailViewModel) new ViewModelProvider(this).get(IndividualDetailViewModel.class);
        this.f73258w = individualDetailViewModel;
        individualDetailViewModel.m78660c().observe(this, new Observer() { // from class: pk.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IndividualDetailActivity.m78629T4(this.f142061a, (BaseStatisticsDataParams) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m78640n5() {
        if (this.f73254s.m31680b()) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f73251p.getLayoutManager();
        if (C20086d1.m79259b(layoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (C20086d1.m79259b(this.f73251p.getAdapter())) {
                if (this.f73251p.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                    this.f73254s.m31681c();
                } else {
                    this.f73254s.m31683e();
                }
            }
        }
    }

    /* renamed from: g5 */
    public final ASQueryParams m78641g5() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setMonth(C20143w1.m79478A(this.f73259x.getTime()));
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(this.f73259x.getUid());
        aSQueryParams.setEnc(C33154n.m134641f("[cpage=" + this.f73261z + "][datetime=" + aSQueryParams.getDateTime() + "][deptId=" + aSQueryParams.getDeptId() + "][month=" + aSQueryParams.getMonth() + "][pageSize=20][sign=officeApp][uid=" + aSQueryParams.getUid() + "]" + C20077a2.m79228a()));
        return aSQueryParams;
    }

    /* renamed from: q5 */
    public final void m78644q5(List<? extends BaseStatisticsBean> list, String countPrefix, int count, String countSuffix, String timePrefix, float time, String timeSuffix) {
        this.f73255t.setVisibility(8);
        this.f73251p.setVisibility(0);
        C26119y.m106942q(this, InterfaceC8509b.f27855n + this.f73259x.getUid() + "_50", this.f73246k, C8207R.drawable.ic_default_image);
        this.f73247l.setText(this.f73259x.getName());
        this.f73248m.setText(C20143w1.m79478A(this.f73259x.getTime()));
        int i11 = C8207R.color.color_333333;
        m78646t5(countPrefix, i11, count, C8207R.color.chaoxing_blue, countSuffix, i11, timePrefix, i11, m78648v5(time), C8207R.color.chaoxing_blue, timeSuffix, C8207R.color.color_333333);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.f73245j.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        this.f73245j.setLayoutParams(layoutParams);
        if (list.size() == 20) {
            this.f73251p.m131417o(false, true);
            this.f73254s.mo31685g(false, true);
        } else {
            this.f73251p.m131417o(false, false);
            this.f73254s.mo31685g(false, false);
        }
        this.f73253r.addAll(list);
        this.f73252q.notifyDataSetChanged();
        m78640n5();
    }

    /* renamed from: t5 */
    public final void m78646t5(String countPrefix, int cPrefixColorId, int count, int cColorId, String countSuffix, int cSuffixColorId, String timePrefix, int tPrefixColorId, String time, int tColorId, String timeSuffix, int tSuffixColorId) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(countPrefix + count + countSuffix);
        int length = countPrefix.length();
        int length2 = String.valueOf(count).length();
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(cPrefixColorId)), 0, length, 17);
        int i11 = length2 + length;
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(cColorId)), length, i11, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(cSuffixColorId)), i11, spannableStringBuilder.length(), 17);
        this.f73249n.setText(spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(timePrefix + time + timeSuffix);
        int length3 = timePrefix.length();
        int length4 = time.length();
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(getResources().getColor(tPrefixColorId)), 0, length3, 17);
        int i12 = length4 + length3;
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(getResources().getColor(tColorId)), length3, i12, 17);
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(getResources().getColor(tSuffixColorId)), i12, spannableStringBuilder2.length(), 17);
        this.f73250o.setText(spannableStringBuilder2);
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m78630U4(IndividualDetailActivity individualDetailActivity, View view) {
        individualDetailActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        individualDetailActivity.m78647u5(individualDetailActivity.f73259x.getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m78631W4(IndividualDetailActivity individualDetailActivity, View view) {
        individualDetailActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        individualDetailActivity.m78647u5(individualDetailActivity.f73259x.getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: h5 */
    private void m78638h5() {
        this.f73259x = (StatisticsParams) getIntent().getParcelableExtra("params");
        this.f73236a = getResources().getString(C8207R.string.out_count2);
        this.f73237b = getResources().getString(C8207R.string.out_time_prefix);
        this.f73238c = getResources().getString(C8207R.string.overtime_count2);
        this.f73239d = getResources().getString(C8207R.string.overtime_time_prefix);
        this.f73240e = getResources().getString(C8207R.string.leave_count_prefix);
        this.f73241f = getResources().getString(C8207R.string.leave_time_prefix);
        this.f73242g = getResources().getString(C8207R.string.count_suffix);
        this.f73243h = getResources().getString(C8207R.string.time_suffix);
    }

    /* renamed from: i5 */
    private void m78639i5() {
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(this).inflate(C8207R.layout.view_leave_individual_header, (ViewGroup) null);
        this.f73245j = relativeLayout;
        relativeLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        RoundedImageView roundedImageView = (RoundedImageView) this.f73245j.findViewById(C8207R.id.avatar);
        this.f73246k = roundedImageView;
        roundedImageView.setOnClickListener(new View.OnClickListener() { // from class: pk.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IndividualDetailActivity.m78631W4(this.f142043a, view);
            }
        });
        TextView textView = (TextView) this.f73245j.findViewById(C8207R.id.name);
        this.f73247l = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: pk.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IndividualDetailActivity.m78630U4(this.f142048a, view);
            }
        });
        this.f73248m = (TextView) this.f73245j.findViewById(C8207R.id.date);
        this.f73249n = (TextView) this.f73245j.findViewById(C8207R.id.leave_count);
        this.f73250o = (TextView) this.f73245j.findViewById(C8207R.id.time);
        ASErrorLayout aSErrorLayout = (ASErrorLayout) this.f73245j.findViewById(C8207R.id.error_layout);
        this.f73255t = aSErrorLayout;
        aSErrorLayout.setVisibility(8);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f73254s = loadMoreFooter;
        loadMoreFooter.mo31679a(this.f73260y);
        this.f73254s.m31681c();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.recycler_view);
        this.f73251p = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f73251p.m131410c(this.f73245j);
        this.f73251p.m131409b(this.f73254s);
        this.f73251p.setLoadMoreView(this.f73254s);
        this.f73251p.setAutoLoadMore(true);
        this.f73251p.addOnScrollListener(new C19875a());
        this.f73251p.setLoadMoreListener(this.f73260y);
        IndividualDetailAdapter individualDetailAdapter = new IndividualDetailAdapter(this, this.f73253r);
        this.f73252q = individualDetailAdapter;
        this.f73251p.setAdapter(individualDetailAdapter);
        this.f73251p.setVisibility(8);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_individual_detail);
        m78638h5();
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

    /* renamed from: u5 */
    public final void m78647u5(String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(this, null, puid);
        }
    }

    /* renamed from: v5 */
    public final String m78648v5(float time) {
        String strValueOf = String.valueOf(time);
        if (!strValueOf.endsWith(".0") && !strValueOf.endsWith(".00") && !strValueOf.endsWith(".000")) {
            return time + "";
        }
        return ((int) time) + "";
    }
}
