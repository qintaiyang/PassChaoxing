package com.chaoxing.mobile.office.attendance.statistics;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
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
import com.chaoxing.mobile.office.apiresponse.LateEarlyListResponse;
import com.chaoxing.mobile.office.attendance.statistics.MonthlyUserLateEarlyListActivity;
import com.chaoxing.mobile.office.bean.ASLateEarlyParams;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.LateEarlyEntity;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.utils.C20151z0;
import com.chaoxing.mobile.office.widget.MonthlyUserLateEarlyHeader;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyUserLateEarlyListActivity extends BaseActivity {

    /* renamed from: n */
    public static final String f73390n = "params";

    /* renamed from: o */
    public static final int f73391o = 20;

    /* renamed from: b */
    public SwipeRecyclerView f73393b;

    /* renamed from: c */
    public CToolbar f73394c;

    /* renamed from: d */
    public SwipeRefreshLayout f73395d;

    /* renamed from: e */
    public LoadMoreFooter f73396e;

    /* renamed from: f */
    public MonthlyUserLateEarlyHeader f73397f;

    /* renamed from: g */
    public ASLateEarlyParams f73398g;

    /* renamed from: h */
    public LateEarlyViewModel f73399h;

    /* renamed from: j */
    public MonthlyUserLateEarlyAdapter f73401j;

    /* renamed from: k */
    public boolean f73402k;

    /* renamed from: a */
    public int f73392a = 1;

    /* renamed from: i */
    public final List<LateEarlyEntity> f73400i = new ArrayList();

    /* renamed from: l */
    public final Observer<LateEarlyListResponse> f73403l = new C19907b();

    /* renamed from: m */
    public final SwipeRecyclerView.InterfaceC32249g f73404m = new C19908c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyUserLateEarlyListActivity$a */
    public class C19906a extends RecyclerView.OnScrollListener {
        public C19906a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            MonthlyUserLateEarlyListActivity.this.m78836u5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyUserLateEarlyListActivity$b */
    public class C19907b implements Observer<LateEarlyListResponse> {
        public C19907b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LateEarlyListResponse response) {
            if (MonthlyUserLateEarlyListActivity.this.f73392a == 1) {
                MonthlyUserLateEarlyListActivity.this.f73400i.clear();
            }
            if (response == null || response.getData() == null || !response.isSuccess()) {
                MonthlyUserLateEarlyListActivity.this.f73402k = false;
            } else {
                MonthlyUserLateEarlyListActivity.this.f73402k = true;
                List<LateEarlyEntity> punchList = response.getData().getPunchList();
                if (C22766f.m91330a(punchList) || punchList.size() != 20) {
                    MonthlyUserLateEarlyListActivity.this.f73393b.m131417o(false, false);
                    MonthlyUserLateEarlyListActivity.this.f73396e.mo31685g(false, false);
                } else {
                    MonthlyUserLateEarlyListActivity.this.f73393b.m131417o(false, true);
                    MonthlyUserLateEarlyListActivity.this.f73396e.mo31685g(false, true);
                }
                if (!C22766f.m91330a(punchList)) {
                    MonthlyUserLateEarlyListActivity.this.f73400i.addAll(punchList);
                }
            }
            MonthlyUserLateEarlyListActivity.this.m78835t5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyUserLateEarlyListActivity$c */
    public class C19908c implements SwipeRecyclerView.InterfaceC32249g {
        public C19908c() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            MonthlyUserLateEarlyListActivity.this.f73396e.mo31684f();
            MonthlyUserLateEarlyListActivity.m78823b5(MonthlyUserLateEarlyListActivity.this);
            MonthlyUserLateEarlyListActivity.this.m78832n5(true);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m78819U4(MonthlyUserLateEarlyListActivity monthlyUserLateEarlyListActivity) {
        monthlyUserLateEarlyListActivity.f73392a = 1;
        monthlyUserLateEarlyListActivity.m78830j5();
    }

    /* renamed from: b5 */
    public static /* synthetic */ int m78823b5(MonthlyUserLateEarlyListActivity monthlyUserLateEarlyListActivity) {
        int i11 = monthlyUserLateEarlyListActivity.f73392a;
        monthlyUserLateEarlyListActivity.f73392a = i11 + 1;
        return i11;
    }

    /* renamed from: l5 */
    private ASQueryParams m78831l5() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setMonth(C20143w1.m79478A(this.f73398g.getTime()));
        aSQueryParams.setDailyEntry(false);
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(this.f73398g.getUid());
        aSQueryParams.setOrgId(this.f73398g.getOrgId());
        ArrayList arrayList = new ArrayList();
        arrayList.add("cpage=" + this.f73392a);
        arrayList.add("datetime=" + aSQueryParams.getDateTime());
        arrayList.add("deptId=" + aSQueryParams.getDeptId());
        arrayList.add("groupId=" + aSQueryParams.getOrgId());
        arrayList.add("month=" + aSQueryParams.getMonth());
        arrayList.add("pageSize=20");
        arrayList.add("sign=officeApp");
        arrayList.add("uid=" + aSQueryParams.getUid());
        arrayList.add("Ou3xsbXu8_yir2ekEP");
        aSQueryParams.setEnc(C20151z0.m79532c(arrayList));
        return aSQueryParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m78832n5(boolean loaderMore) {
        if (!loaderMore) {
            this.f73395d.setRefreshing(true);
        }
        this.f73399h.m78705e(this.f73398g.isLateEntry(), this.f73392a, 20, m78831l5());
    }

    /* renamed from: q5 */
    private void m78833q5() {
        this.f73399h.m78704d().observe(this, this.f73403l);
        this.f73394c.getLeftAction().setOnClickListener(new View.OnClickListener() { // from class: pk.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonthlyUserLateEarlyListActivity.m78820W4(this.f142062a, view);
            }
        });
        this.f73395d.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: pk.j1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                MonthlyUserLateEarlyListActivity.m78819U4(this.f142066a);
            }
        });
        this.f73393b.addOnScrollListener(new C19906a());
    }

    /* renamed from: s5 */
    private void m78834s5() {
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.recyclerView);
        this.f73393b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f73393b.m131410c(this.f73397f);
        this.f73393b.m131409b(this.f73396e);
        this.f73393b.setLoadMoreView(this.f73396e);
        this.f73393b.setLoadMoreListener(this.f73404m);
        this.f73396e.mo31679a(this.f73404m);
        MonthlyUserLateEarlyAdapter monthlyUserLateEarlyAdapter = new MonthlyUserLateEarlyAdapter(this.f73400i, this.f73398g.isLateEntry());
        this.f73401j = monthlyUserLateEarlyAdapter;
        this.f73393b.setAdapter(monthlyUserLateEarlyAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m78835t5() {
        this.f73395d.setRefreshing(false);
        this.f73401j.notifyDataSetChanged();
        if (this.f73401j.getItemCount() > 0) {
            this.f73397f.m79793i(true, false, false);
        } else {
            this.f73397f.m79793i(false, true, !this.f73402k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m78836u5() {
        if (this.f73396e.m31680b()) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f73393b.getLayoutManager();
        if (C20086d1.m79259b(layoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (C20086d1.m79259b(this.f73393b.getAdapter())) {
                if (this.f73393b.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                    this.f73396e.m31681c();
                } else {
                    this.f73396e.m31683e();
                }
            }
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m78820W4(MonthlyUserLateEarlyListActivity monthlyUserLateEarlyListActivity, View view) {
        monthlyUserLateEarlyListActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        monthlyUserLateEarlyListActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void initView() {
        Resources resources;
        int i11;
        ASLateEarlyParams aSLateEarlyParams = (ASLateEarlyParams) getIntent().getParcelableExtra("params");
        this.f73398g = aSLateEarlyParams;
        if (aSLateEarlyParams == null) {
            finish();
            return;
        }
        this.f73399h = (LateEarlyViewModel) new ViewModelProvider(this).get(LateEarlyViewModel.class);
        this.f73394c = (CToolbar) findViewById(C8207R.id.titleBar);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(C8207R.id.swipeRefreshLayout);
        this.f73395d = swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        MonthlyUserLateEarlyHeader monthlyUserLateEarlyHeader = new MonthlyUserLateEarlyHeader(this);
        this.f73397f = monthlyUserLateEarlyHeader;
        monthlyUserLateEarlyHeader.m79791g(this.f73398g);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f73396e = loadMoreFooter;
        loadMoreFooter.m31681c();
        m78834s5();
        CToolbar cToolbar = this.f73394c;
        if (this.f73398g.isLateEntry()) {
            resources = getResources();
            i11 = C8207R.string.late_statics_detail;
        } else {
            resources = getResources();
            i11 = C8207R.string.early_statics_detail;
        }
        cToolbar.setTitle(resources.getString(i11));
    }

    /* renamed from: j5 */
    private void m78830j5() {
        getWeakHandler().post(new Runnable() { // from class: pk.h1
            @Override // java.lang.Runnable
            public final void run() {
                this.f142059a.m78832n5(false);
            }
        });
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
        setContentView(C8207R.layout.activity_late_early_list);
        initView();
        m78833q5();
        m78830j5();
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
