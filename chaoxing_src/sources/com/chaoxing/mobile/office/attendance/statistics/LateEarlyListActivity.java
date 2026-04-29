package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Intent;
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
import com.chaoxing.mobile.office.attendance.statistics.LateEarlyListActivity;
import com.chaoxing.mobile.office.attendance.statistics.MonthlyLateEarlyAdapter;
import com.chaoxing.mobile.office.bean.ASLateEarlyParams;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.bean.LateEarlyEntity;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.utils.C20151z0;
import com.chaoxing.mobile.office.widget.LateEarlyHeaderView;
import com.chaoxing.mobile.office.widget.MonthlyLateEarlyListHeader;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.study.account.AccountManager;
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
public class LateEarlyListActivity extends BaseActivity {

    /* renamed from: p */
    public static final String f73286p = "params";

    /* renamed from: q */
    public static final int f73287q = 20;

    /* renamed from: b */
    public SwipeRecyclerView f73289b;

    /* renamed from: c */
    public CToolbar f73290c;

    /* renamed from: d */
    public SwipeRefreshLayout f73291d;

    /* renamed from: e */
    public LoadMoreFooter f73292e;

    /* renamed from: f */
    public MonthlyLateEarlyListHeader f73293f;

    /* renamed from: g */
    public LateEarlyHeaderView f73294g;

    /* renamed from: h */
    public ASLateEarlyParams f73295h;

    /* renamed from: i */
    public LateEarlyViewModel f73296i;

    /* renamed from: k */
    public LateEarlyAdapter f73298k;

    /* renamed from: l */
    public MonthlyLateEarlyAdapter f73299l;

    /* renamed from: m */
    public boolean f73300m;

    /* renamed from: a */
    public int f73288a = 1;

    /* renamed from: j */
    public final List<LateEarlyEntity> f73297j = new ArrayList();

    /* renamed from: n */
    public final Observer<LateEarlyListResponse> f73301n = new C19883b();

    /* renamed from: o */
    public final SwipeRecyclerView.InterfaceC32249g f73302o = new C19884c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LateEarlyListActivity$a */
    public class C19882a extends RecyclerView.OnScrollListener {
        public C19882a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            LateEarlyListActivity.this.m78696z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LateEarlyListActivity$b */
    public class C19883b implements Observer<LateEarlyListResponse> {
        public C19883b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LateEarlyListResponse response) {
            List<LateEarlyEntity> countList;
            if (LateEarlyListActivity.this.f73288a == 1) {
                LateEarlyListActivity.this.f73297j.clear();
            }
            if (C20086d1.m79259b(response) && C20086d1.m79259b(response.getData()) && response.isSuccess()) {
                LateEarlyListActivity.this.f73300m = true;
                if (LateEarlyListActivity.this.f73295h.isDailyEntry()) {
                    countList = LateEarlyListActivity.this.f73295h.isLateEntry() ? response.getData().getLateList() : response.getData().getEarlyList();
                    LateEarlyListActivity.this.f73294g.m79726b(response.getData().getUserCount());
                } else {
                    countList = response.getData().getCountList();
                    LateEarlyListActivity.this.f73293f.m79769b(response.getData().getTotal());
                }
                if (C22766f.m91330a(countList) || countList.size() != 20) {
                    LateEarlyListActivity.this.f73289b.m131417o(false, false);
                    LateEarlyListActivity.this.f73292e.mo31685g(false, false);
                } else {
                    LateEarlyListActivity.this.f73289b.m131417o(false, true);
                    LateEarlyListActivity.this.f73292e.mo31685g(false, true);
                }
                if (!C22766f.m91330a(countList)) {
                    LateEarlyListActivity.this.f73297j.addAll(countList);
                }
            } else {
                LateEarlyListActivity.this.f73300m = false;
            }
            LateEarlyListActivity.this.m78695y5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LateEarlyListActivity$c */
    public class C19884c implements SwipeRecyclerView.InterfaceC32249g {
        public C19884c() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            LateEarlyListActivity.this.f73292e.mo31684f();
            LateEarlyListActivity.m78682e5(LateEarlyListActivity.this);
            LateEarlyListActivity.this.m78698u5(true);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m78676U4(LateEarlyListActivity lateEarlyListActivity) {
        lateEarlyListActivity.f73288a = 1;
        lateEarlyListActivity.m78691s5();
    }

    /* renamed from: A5 */
    public final void m78697A5(int count) {
        if (count > 0) {
            if (this.f73295h.isDailyEntry()) {
                this.f73294g.m79728d(true, false, false);
                return;
            } else {
                this.f73293f.m79771d(true, false, false);
                return;
            }
        }
        if (this.f73295h.isDailyEntry()) {
            this.f73294g.m79728d(false, true, !this.f73300m);
        } else {
            this.f73293f.m79771d(false, true, !this.f73300m);
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78675T4(LateEarlyListActivity lateEarlyListActivity, int i11) {
        if (C22766f.m91330a(lateEarlyListActivity.f73297j)) {
            return;
        }
        lateEarlyListActivity.m78699v5(lateEarlyListActivity.f73297j.get(i11));
    }

    /* renamed from: e5 */
    public static /* synthetic */ int m78682e5(LateEarlyListActivity lateEarlyListActivity) {
        int i11 = lateEarlyListActivity.f73288a;
        lateEarlyListActivity.f73288a = i11 + 1;
        return i11;
    }

    /* renamed from: t5 */
    private ASQueryParams m78692t5() {
        ASQueryParams aSQueryParams = new ASQueryParams();
        if (this.f73295h.isDailyEntry()) {
            aSQueryParams.setDate(C20143w1.m79480C(this.f73295h.getTime()));
            aSQueryParams.setDailyEntry(true);
        } else {
            aSQueryParams.setMonth(C20143w1.m79478A(this.f73295h.getTime()));
            aSQueryParams.setDailyEntry(false);
        }
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setOrgId(this.f73295h.getOrgId());
        ArrayList arrayList = new ArrayList();
        arrayList.add("cpage=" + this.f73288a);
        if (this.f73295h.isDailyEntry()) {
            arrayList.add("date=" + aSQueryParams.getDate());
        }
        arrayList.add("datetime=" + aSQueryParams.getDateTime());
        arrayList.add("deptId=" + aSQueryParams.getDeptId());
        arrayList.add("groupId=" + aSQueryParams.getOrgId());
        if (!this.f73295h.isDailyEntry()) {
            arrayList.add("month=" + aSQueryParams.getMonth());
        }
        arrayList.add("pageSize=20");
        arrayList.add("sign=officeApp");
        arrayList.add("uid=" + aSQueryParams.getUid());
        arrayList.add("Ou3xsbXu8_yir2ekEP");
        aSQueryParams.setEnc(C20151z0.m79532c(arrayList));
        return aSQueryParams;
    }

    /* renamed from: w5 */
    private void m78693w5() {
        this.f73296i.m78704d().observe(this, this.f73301n);
        this.f73290c.getLeftAction().setOnClickListener(new View.OnClickListener() { // from class: pk.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LateEarlyListActivity.m78678X4(this.f142077a, view);
            }
        });
        this.f73291d.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: pk.n0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                LateEarlyListActivity.m78676U4(this.f142080a);
            }
        });
        this.f73289b.addOnScrollListener(new C19882a());
        if (this.f73295h.isDailyEntry()) {
            return;
        }
        this.f73299l.m78757t(new MonthlyLateEarlyAdapter.InterfaceC19897c() { // from class: pk.o0
            @Override // com.chaoxing.mobile.office.attendance.statistics.MonthlyLateEarlyAdapter.InterfaceC19897c
            /* renamed from: a */
            public final void mo78763a(int i11) {
                LateEarlyListActivity.m78675T4(this.f142083a, i11);
            }
        });
    }

    /* renamed from: x5 */
    private void m78694x5() {
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.recyclerView);
        this.f73289b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f73292e = loadMoreFooter;
        loadMoreFooter.m31681c();
        if (this.f73295h.isDailyEntry()) {
            LateEarlyHeaderView lateEarlyHeaderView = new LateEarlyHeaderView(this);
            this.f73294g = lateEarlyHeaderView;
            lateEarlyHeaderView.m79727c(C20143w1.m79480C(this.f73295h.getTime()));
            this.f73294g.setLateEntry(this.f73295h.isLateEntry());
            this.f73289b.m131410c(this.f73294g);
            LateEarlyAdapter lateEarlyAdapter = new LateEarlyAdapter(this.f73297j, this.f73295h.isLateEntry());
            this.f73298k = lateEarlyAdapter;
            this.f73289b.setAdapter(lateEarlyAdapter);
        } else {
            MonthlyLateEarlyListHeader monthlyLateEarlyListHeader = new MonthlyLateEarlyListHeader(this);
            this.f73293f = monthlyLateEarlyListHeader;
            monthlyLateEarlyListHeader.m79770c(C20143w1.m79478A(this.f73295h.getTime()));
            this.f73293f.m79769b(0);
            this.f73293f.setLateEntry(this.f73295h.isLateEntry());
            this.f73289b.m131410c(this.f73293f);
            MonthlyLateEarlyAdapter monthlyLateEarlyAdapter = new MonthlyLateEarlyAdapter(this.f73297j, this.f73295h.isLateEntry());
            this.f73299l = monthlyLateEarlyAdapter;
            this.f73289b.setAdapter(monthlyLateEarlyAdapter);
        }
        this.f73289b.m131409b(this.f73292e);
        this.f73289b.setLoadMoreView(this.f73292e);
        this.f73289b.setLoadMoreListener(this.f73302o);
        this.f73292e.mo31679a(this.f73302o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m78695y5() {
        this.f73291d.setRefreshing(false);
        if (this.f73295h.isDailyEntry()) {
            this.f73298k.notifyDataSetChanged();
            m78697A5(this.f73298k.getItemCount());
        } else {
            this.f73299l.notifyDataSetChanged();
            m78697A5(this.f73299l.getItemCount());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m78696z5() {
        if (this.f73292e.m31680b()) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = this.f73289b.getLayoutManager();
        if (C20086d1.m79259b(layoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (C20086d1.m79259b(this.f73289b.getAdapter())) {
                if (this.f73289b.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                    this.f73292e.m31681c();
                } else {
                    this.f73292e.m31683e();
                }
            }
        }
    }

    /* renamed from: u5 */
    public final void m78698u5(boolean loaderMore) {
        if (!loaderMore) {
            this.f73291d.setRefreshing(true);
        }
        this.f73296i.m78703c(this.f73295h.isLateEntry(), this.f73288a, 20, m78692t5());
    }

    /* renamed from: v5 */
    public final void m78699v5(LateEarlyEntity entity) {
        Intent intent = new Intent(this, (Class<?>) MonthlyUserLateEarlyListActivity.class);
        this.f73295h.setUid(entity.getUid());
        this.f73295h.setCount(entity.getTimes());
        this.f73295h.setHour((int) entity.getHours());
        this.f73295h.setMin((int) entity.getMinutes());
        this.f73295h.setuName(entity.getUsername());
        intent.putExtra("params", this.f73295h);
        startActivity(intent);
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m78678X4(LateEarlyListActivity lateEarlyListActivity, View view) {
        lateEarlyListActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        lateEarlyListActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void initView() {
        Resources resources;
        int i11;
        Resources resources2;
        int i12;
        ASLateEarlyParams aSLateEarlyParams = (ASLateEarlyParams) getIntent().getParcelableExtra("params");
        this.f73295h = aSLateEarlyParams;
        if (aSLateEarlyParams == null) {
            finish();
            return;
        }
        this.f73296i = (LateEarlyViewModel) new ViewModelProvider(this).get(LateEarlyViewModel.class);
        this.f73290c = (CToolbar) findViewById(C8207R.id.titleBar);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(C8207R.id.swipeRefreshLayout);
        this.f73291d = swipeRefreshLayout;
        swipeRefreshLayout.setColorSchemeColors(getResources().getColor(C23932R.color.chaoxingBlue), getResources().getColor(C8207R.color.wifi_light_red));
        m78694x5();
        if (this.f73295h.isDailyEntry()) {
            CToolbar cToolbar = this.f73290c;
            if (this.f73295h.isLateEntry()) {
                resources2 = getResources();
                i12 = C8207R.string.day_late_statics;
            } else {
                resources2 = getResources();
                i12 = C8207R.string.day_early_statics;
            }
            cToolbar.setTitle(resources2.getString(i12));
            return;
        }
        CToolbar cToolbar2 = this.f73290c;
        if (this.f73295h.isLateEntry()) {
            resources = getResources();
            i11 = C8207R.string.month_late_statics;
        } else {
            resources = getResources();
            i11 = C8207R.string.month_early_statics;
        }
        cToolbar2.setTitle(resources.getString(i11));
    }

    /* renamed from: s5 */
    private void m78691s5() {
        getWeakHandler().post(new Runnable() { // from class: pk.l0
            @Override // java.lang.Runnable
            public final void run() {
                this.f142074a.m78698u5(false);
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
        m78693w5();
        m78691s5();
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
