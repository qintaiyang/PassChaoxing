package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.WorkHourHistogramAdapter;
import com.chaoxing.mobile.office.bean.ClockUser;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.fanzhou.util.C26117w;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TodayWorkHoursLayout extends FrameLayout {

    /* renamed from: n */
    public static final Handler f74355n = new Handler(Looper.getMainLooper());

    /* renamed from: o */
    public static final int f74356o = 10;

    /* renamed from: a */
    public WorkHourHistogramAdapter f74357a;

    /* renamed from: b */
    public C20187b1 f74358b;

    /* renamed from: c */
    public WorkHourRulesView f74359c;

    /* renamed from: d */
    public AVGWorkHoursView f74360d;

    /* renamed from: e */
    public SwipeRecyclerView f74361e;

    /* renamed from: f */
    public DSLoadMoreFooter f74362f;

    /* renamed from: g */
    public SwipeRefreshLayout f74363g;

    /* renamed from: h */
    public boolean f74364h;

    /* renamed from: i */
    public int f74365i;

    /* renamed from: j */
    public final List<ClockUser> f74366j;

    /* renamed from: k */
    public InterfaceC20178c f74367k;

    /* renamed from: l */
    public float f74368l;

    /* renamed from: m */
    public final SwipeRecyclerView.InterfaceC32249g f74369m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.TodayWorkHoursLayout$a */
    public class C20176a extends RecyclerView.OnScrollListener {
        public C20176a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                TodayWorkHoursLayout.this.f74363g.setEnabled(false);
            } else {
                TodayWorkHoursLayout.this.f74363g.setEnabled(TodayWorkHoursLayout.this.f74364h);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            TodayWorkHoursLayout.this.m79987l();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.TodayWorkHoursLayout$b */
    public class C20177b implements SwipeRecyclerView.InterfaceC32249g {
        public C20177b() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            TodayWorkHoursLayout.this.f74362f.mo31684f();
            TodayWorkHoursLayout.m79983h(TodayWorkHoursLayout.this);
            if (TodayWorkHoursLayout.this.f74367k != null) {
                TodayWorkHoursLayout.this.f74367k.mo79993a(TodayWorkHoursLayout.this.f74365i);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.TodayWorkHoursLayout$c */
    public interface InterfaceC20178c {
        /* renamed from: a */
        void mo79993a(int page);
    }

    public TodayWorkHoursLayout(@NonNull Context context) {
        this(context, null);
    }

    public TodayWorkHoursLayout(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public static /* synthetic */ void m79977b(TodayWorkHoursLayout todayWorkHoursLayout, boolean z11) {
        if (z11) {
            todayWorkHoursLayout.m79992q(-1);
        } else {
            todayWorkHoursLayout.getClass();
        }
    }

    /* renamed from: h */
    public static /* synthetic */ int m79983h(TodayWorkHoursLayout todayWorkHoursLayout) {
        int i11 = todayWorkHoursLayout.f74365i;
        todayWorkHoursLayout.f74365i = i11 + 1;
        return i11;
    }

    public int getCurrentPage() {
        return this.f74365i;
    }

    public DSLoadMoreFooter getFooter() {
        return this.f74362f;
    }

    public SwipeRecyclerView getWorkHourRecyclerView() {
        return this.f74361e;
    }

    /* renamed from: j */
    public void m79985j() {
        DSLoadMoreFooter dSLoadMoreFooter = this.f74362f;
        if (dSLoadMoreFooter != null) {
            dSLoadMoreFooter.m79687c();
        }
    }

    /* renamed from: l */
    public final void m79987l() {
        RecyclerView.LayoutManager layoutManager = this.f74361e.getLayoutManager();
        if (C20086d1.m79259b(layoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (C20086d1.m79259b(this.f74361e.getAdapter())) {
                if (this.f74361e.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                    this.f74362f.m79687c();
                } else {
                    this.f74362f.m79690i();
                }
            }
        }
    }

    /* renamed from: m */
    public void m79988m(float maxWorkHours, float baseWorkHours, float avgWorkHours, List<ClockUser> userList, final boolean isRefresh, float viewHeight) {
        this.f74359c.m80006d(maxWorkHours, baseWorkHours);
        this.f74360d.m79618c(maxWorkHours, avgWorkHours);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f74361e.getLayoutParams();
        layoutParams.height = (int) viewHeight;
        this.f74361e.setLayoutParams(layoutParams);
        if (isRefresh) {
            this.f74366j.clear();
        }
        this.f74366j.addAll(userList);
        this.f74357a.m78413s(maxWorkHours, baseWorkHours, this.f74366j, isRefresh);
        f74355n.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.widget.v0
            @Override // java.lang.Runnable
            public final void run() {
                TodayWorkHoursLayout.m79977b(this.f74548a, isRefresh);
            }
        }, 20L);
    }

    /* renamed from: n */
    public void m79989n() {
        f74355n.removeCallbacksAndMessages(null);
    }

    /* renamed from: o */
    public void m79990o(SwipeRefreshLayout refreshLayout, boolean enabled) {
        this.f74363g = refreshLayout;
        this.f74364h = enabled;
    }

    /* renamed from: p */
    public final void m79991p(WorkHourHistogramView parentView, int position) {
        String uname = this.f74366j.get(position).getUname();
        if (C26117w.m106865q(uname) || uname.length() <= 3) {
            return;
        }
        if (this.f74358b == null) {
            this.f74358b = new C20187b1(getContext());
        }
        this.f74358b.setOutsideTouchable(true);
        this.f74358b.setBackgroundDrawable(new BitmapDrawable());
        this.f74358b.setFocusable(false);
        this.f74358b.m80024b(uname);
        this.f74358b.showAsDropDown(parentView, 0, -((int) ((this.f74368l * 15.0f) / 2.0f)));
    }

    /* renamed from: q */
    public final void m79992q(int position) {
        this.f74357a.m78412r(position);
        if (position != -1) {
            this.f74361e.smoothScrollToPosition(position);
        }
        this.f74357a.notifyDataSetChanged();
    }

    public void setCurrentPage(int page) {
        this.f74365i = page;
    }

    public void setOnLoadMoreListener(InterfaceC20178c onLoadMoreListener) {
        this.f74367k = onLoadMoreListener;
    }

    public TodayWorkHoursLayout(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74365i = 1;
        this.f74366j = new ArrayList();
        this.f74369m = new C20177b();
        m79986k();
    }

    /* renamed from: a */
    public static /* synthetic */ void m79976a(TodayWorkHoursLayout todayWorkHoursLayout, int i11, WorkHourHistogramView workHourHistogramView) {
        todayWorkHoursLayout.m79992q(i11);
        todayWorkHoursLayout.m79991p(workHourHistogramView, i11);
    }

    /* renamed from: k */
    public final void m79986k() {
        View.inflate(getContext(), C8207R.layout.item_today_work_hours_layout, this);
        this.f74368l = getResources().getDisplayMetrics().density;
        DSLoadMoreFooter dSLoadMoreFooter = new DSLoadMoreFooter(getContext());
        this.f74362f = dSLoadMoreFooter;
        dSLoadMoreFooter.m79687c();
        this.f74361e = (SwipeRecyclerView) findViewById(C8207R.id.recyclerView);
        this.f74359c = (WorkHourRulesView) findViewById(C8207R.id.workHourRulesView);
        this.f74360d = (AVGWorkHoursView) findViewById(C8207R.id.avgHourView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        this.f74361e.setLayoutManager(linearLayoutManager);
        WorkHourHistogramAdapter workHourHistogramAdapter = new WorkHourHistogramAdapter(getContext());
        this.f74357a = workHourHistogramAdapter;
        this.f74361e.setAdapter(workHourHistogramAdapter);
        this.f74357a.m78411q(new WorkHourHistogramAdapter.InterfaceC19827b() { // from class: com.chaoxing.mobile.office.widget.u0
            @Override // com.chaoxing.mobile.office.WorkHourHistogramAdapter.InterfaceC19827b
            /* renamed from: a */
            public final void mo78414a(int i11, WorkHourHistogramView workHourHistogramView) {
                TodayWorkHoursLayout.m79976a(this.f74546a, i11, workHourHistogramView);
            }
        });
        this.f74361e.addOnScrollListener(new C20176a());
        this.f74361e.m131409b(this.f74362f);
        this.f74361e.setLoadMoreView(this.f74362f);
        this.f74361e.setAutoLoadMore(true);
        this.f74362f.mo31679a(this.f74369m);
        this.f74361e.setLoadMoreListener(this.f74369m);
    }
}
