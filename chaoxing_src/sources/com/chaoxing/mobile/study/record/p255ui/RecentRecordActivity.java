package com.chaoxing.mobile.study.record.p255ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage.view.HomePageFloatButton;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.record.MainRecordManagerActivity;
import com.chaoxing.mobile.study.record.p255ui.RecentRecordActivity;
import com.chaoxing.mobile.study.record.p255ui.RecentRecordAdapter;
import com.chaoxing.mobile.study.record.viewmodel.RecentRecordViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p552eo.C32876t;
import p584ft.C33149i;
import p926rm.C39588a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecentRecordActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: s */
    public static final int f83725s = 1;

    /* renamed from: a */
    public RecentRecordViewModel f83726a;

    /* renamed from: b */
    public CToolbar f83727b;

    /* renamed from: c */
    public HomePageFloatButton f83728c;

    /* renamed from: d */
    public SwipeRecyclerView f83729d;

    /* renamed from: e */
    public RecentRecordAdapter f83730e;

    /* renamed from: f */
    public RelativeLayout f83731f;

    /* renamed from: g */
    public LinearLayoutManager f83732g;

    /* renamed from: h */
    public LoadMoreFooter f83733h;

    /* renamed from: i */
    public boolean f83734i;

    /* renamed from: k */
    public C32876t f83736k;

    /* renamed from: j */
    public Handler f83735j = new Handler(Looper.getMainLooper());

    /* renamed from: l */
    public RecyclerView.OnScrollListener f83737l = new C22662a();

    /* renamed from: m */
    public InterfaceC37626h f83738m = new C22663b();

    /* renamed from: n */
    public CToolbar.InterfaceC8173c f83739n = new C22664c();

    /* renamed from: o */
    public InterfaceC37621c f83740o = new C22665d();

    /* renamed from: p */
    public InterfaceC37623e f83741p = new C22666e();

    /* renamed from: q */
    public RecentRecordAdapter.InterfaceC22671a f83742q = new C22667f();

    /* renamed from: r */
    public final Observer<List<ResourceLog>> f83743r = new C22670i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordActivity$a */
    public class C22662a extends RecyclerView.OnScrollListener {
        public C22662a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            RecentRecordActivity.this.m90769z5();
            RecentRecordActivity.this.m90745A5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordActivity$b */
    public class C22663b implements InterfaceC37626h {

        /* renamed from: a */
        public Paint f83745a = new Paint();

        public C22663b() {
        }

        /* renamed from: b */
        private C37627i m90774b(String menu, int backgroundColor) {
            this.f83745a.setTextSize(C33149i.m134622p(RecentRecordActivity.this, 16.0f));
            return new C37627i(RecentRecordActivity.this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z(((int) this.f83745a.measureText(menu)) + C33149i.m134608b(RecentRecordActivity.this, 24)).m154666o(-1);
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            ResourceLog resourceLogM90782o = RecentRecordActivity.this.f83730e.m90782o(position);
            if (resourceLogM90782o == null || resourceLogM90782o.getSpeTop() == 1) {
                return;
            }
            rightMenu.m154641a(m90774b(RecentRecordActivity.this.getString(C8207R.string.public_delete_record), RecentRecordActivity.this.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordActivity$c */
    public class C22664c implements CToolbar.InterfaceC8173c {
        public C22664c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == RecentRecordActivity.this.f83727b.getLeftAction()) {
                RecentRecordActivity.this.onBackPressed();
            } else if (view == RecentRecordActivity.this.f83727b.getRightAction()) {
                if (RecentRecordActivity.this.f83734i) {
                    MainRecordManagerActivity.m90435P5(RecentRecordActivity.this);
                } else {
                    RecentRecordActivity.this.m90770C5();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordActivity$d */
    public class C22665d implements InterfaceC37621c {
        public C22665d() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            ResourceLog resourceLogM90782o;
            if (!CommonUtils.isFastClick() && (resourceLogM90782o = RecentRecordActivity.this.f83730e.m90782o(adapterPosition)) != null) {
                C22300b c22300bM88748d = C22300b.m88748d();
                RecentRecordActivity recentRecordActivity = RecentRecordActivity.this;
                c22300bM88748d.m88758l(recentRecordActivity, recentRecordActivity, resourceLogM90782o);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordActivity$e */
    public class C22666e implements InterfaceC37623e {
        public C22666e() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int adapterPosition) {
            ResourceLog resourceLogM90782o;
            if (!CommonUtils.isFastClick() && (resourceLogM90782o = RecentRecordActivity.this.f83730e.m90782o(adapterPosition)) != null) {
                RecentRecordActivity.this.m90746E5(menuBridge, resourceLogM90782o);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordActivity$f */
    public class C22667f implements RecentRecordAdapter.InterfaceC22671a {
        @Override // com.chaoxing.mobile.study.record.p255ui.RecentRecordAdapter.InterfaceC22671a
        /* renamed from: a */
        public void mo90775a(ResourceLog record, int topSign) {
            if (topSign == 1) {
                RecentRecordActivity.this.m90766u5(record);
            }
        }

        public C22667f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordActivity$g */
    public class C22668g implements Observer<Integer> {
        public C22668g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer integer) {
            if (integer == null || integer.intValue() <= 0) {
                return;
            }
            C6518a.m23606k(RecentRecordActivity.this, "设置成功").m23623s();
            RecentRecordActivity.this.f83726a.m90853m(RecentRecordActivity.this.f83734i);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordActivity$h */
    public class C22669h implements Observer<List<ResourceLog>> {
        public C22669h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ResourceLog> recordList) {
            RecentRecordActivity.this.f83729d.m131417o(false, false);
            RecentRecordActivity.this.f83730e.m90785s(recordList);
            RecentRecordActivity.this.m90769z5();
            RecentRecordActivity.this.m90771F5(recordList == null || recordList.isEmpty());
            RecentRecordActivity.this.f83736k.m133674d(RecentRecordActivity.this, recordList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordActivity$i */
    public class C22670i implements Observer<List<ResourceLog>> {
        public C22670i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable final List<ResourceLog> recordList) {
            if (recordList == null || recordList.isEmpty()) {
                return;
            }
            RecentRecordActivity.this.f83729d.post(new Runnable() { // from class: mo.i
                @Override // java.lang.Runnable
                public final void run() {
                    RecentRecordActivity.C22670i.m90778a(this.f139519a, recordList);
                }
            });
        }

        /* renamed from: a */
        public static /* synthetic */ void m90778a(C22670i c22670i, List list) {
            c22670i.getClass();
            if (list.size() == 1) {
                RecentRecordActivity.this.f83730e.m90783p((ResourceLog) list.get(0));
            } else {
                RecentRecordActivity.this.f83730e.m90785s(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m90745A5() {
        int iFindFirstVisibleItemPosition = this.f83732g.findFirstVisibleItemPosition();
        View viewFindViewByPosition = this.f83732g.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition != null) {
            int height = (iFindFirstVisibleItemPosition * viewFindViewByPosition.getHeight()) - viewFindViewByPosition.getTop();
            if (height >= this.f83726a.m90851k()) {
                this.f83728c.m88800c();
            } else if (height == 0) {
                this.f83728c.m88799a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m90746E5(final C37625g menuBridge, final ResourceLog record) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.string_home_clear_record));
        customerDialog.m24869N(getString(C8207R.string.string_home_clear), new DialogInterface.OnClickListener() { // from class: mo.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                RecentRecordActivity.m90748T4(this.f139511a, menuBridge, record, dialogInterface, i11);
            }
        });
        customerDialog.m24864I(getString(C8207R.string.validate_listview_Cancel), new DialogInterface.OnClickListener() { // from class: mo.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                menuBridge.m154649a();
            }
        });
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: G5 */
    public static void m90747G5(Context context, int showCommonUse) {
        Intent intent = new Intent(context, (Class<?>) RecentRecordActivity.class);
        intent.putExtra("showCommonUsed", showCommonUse);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m90750W4(RecentRecordActivity recentRecordActivity, Boolean bool) {
        if (bool == Boolean.TRUE) {
            recentRecordActivity.f83726a.m90853m(recentRecordActivity.f83734i);
        } else {
            recentRecordActivity.getClass();
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m90752a5(RecentRecordActivity recentRecordActivity, Boolean bool) {
        if (bool == Boolean.TRUE) {
            recentRecordActivity.f83726a.m90853m(recentRecordActivity.f83734i);
        } else {
            recentRecordActivity.getClass();
        }
    }

    private void init() {
        this.f83726a = (RecentRecordViewModel) new ViewModelProvider(this).get(RecentRecordViewModel.class);
        this.f83734i = getIntent().getIntExtra("showCommonUsed", 0) == 1;
        this.f83736k = new C32876t();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f83727b = cToolbar;
        cToolbar.setTitle(C8207R.string.mine_recentread);
        if (this.f83734i) {
            this.f83727b.getRightAction().setActionIcon(C8207R.drawable.ic_toolbar_more_24dp);
        } else {
            this.f83727b.getRightAction().setActionText(C8207R.string.string_home_clear_all);
            this.f83727b.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
        }
        this.f83731f = (RelativeLayout) findViewById(C8207R.id.view_empty);
        this.f83728c = (HomePageFloatButton) findViewById(C8207R.id.iv_to_top);
        this.f83729d = (SwipeRecyclerView) findViewById(C8207R.id.rv_record);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f83732g = linearLayoutManager;
        this.f83729d.setLayoutManager(linearLayoutManager);
        this.f83729d.setOnItemClickListener(this.f83740o);
        this.f83729d.setSwipeMenuCreator(this.f83738m);
        this.f83729d.setOnItemMenuClickListener(this.f83741p);
        m90765t5();
        RecentRecordAdapter recentRecordAdapter = new RecentRecordAdapter(this);
        this.f83730e = recentRecordAdapter;
        recentRecordAdapter.m90784q(this.f83742q);
        this.f83729d.setAdapter(this.f83730e);
    }

    /* renamed from: t5 */
    private void m90765t5() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f83733h = loadMoreFooter;
        this.f83729d.m131409b(loadMoreFooter);
        this.f83729d.setLoadMoreView(this.f83733h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m90766u5(ResourceLog record) {
        this.f83726a.m90844d(record).observe(this, new C22668g());
        this.f83726a.m90843c(record).observe(this, new EmptyObserver());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m90767w5(ResourceLog record) {
        this.f83726a.m90847g(record).observe(this, new Observer() { // from class: mo.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecentRecordActivity.m90750W4(this.f139517a, (Boolean) obj);
            }
        });
        if (record.getTopSign() > 0) {
            this.f83726a.m90846f(record).observe(this, new EmptyObserver());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m90769z5() {
        if (this.f83733h.m31680b()) {
            return;
        }
        int iFindLastVisibleItemPosition = this.f83732g.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = this.f83732g.findFirstVisibleItemPosition();
        if (this.f83729d.getAdapter() != null) {
            if (this.f83729d.getAdapter().getItemCount() - this.f83729d.getFooterCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                this.f83733h.m31681c();
            } else {
                this.f83733h.m31683e();
            }
        }
    }

    /* renamed from: C5 */
    public final void m90770C5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.string_home_clear_all_records);
        customerDialog.m24867L(C8207R.string.string_home_clear_all, new DialogInterface.OnClickListener() { // from class: mo.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f139518a.m90772v5();
            }
        });
        customerDialog.m24862G(C8207R.string.validate_listview_Cancel, null);
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: F5 */
    public void m90771F5(boolean isShow) {
        this.f83731f.setVisibility(isShow ? 0 : 8);
    }

    @Subscribe
    public void refreshRecords(C39588a event) {
        if (event == null || !event.f143648a) {
            return;
        }
        this.f83726a.m90853m(this.f83734i);
    }

    /* renamed from: v5 */
    public final void m90772v5() {
        this.f83726a.m90845e().observe(this, new Observer() { // from class: mo.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecentRecordActivity.m90752a5(this.f139510a, (Boolean) obj);
            }
        });
    }

    /* renamed from: y5 */
    public final void m90773y5() {
        this.f83726a.m90850j().observe(this, new C22669h());
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m90748T4(final RecentRecordActivity recentRecordActivity, C37625g c37625g, final ResourceLog resourceLog, DialogInterface dialogInterface, int i11) {
        recentRecordActivity.getClass();
        c37625g.m154649a();
        recentRecordActivity.f83735j.postDelayed(new Runnable() { // from class: mo.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f139515a.m90767w5(resourceLog);
            }
        }, 200L);
    }

    /* renamed from: x5 */
    private void m90768x5() {
        EventBus.getDefault().register(this);
        this.f83727b.setOnActionClickListener(this.f83739n);
        this.f83728c.setOnClickListener(this);
        this.f83729d.addOnScrollListener(this.f83737l);
        this.f83736k.m133673c().observe(this, this.f83743r);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == 1) {
            this.f83726a.m90853m(this.f83734i);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.iv_to_top) {
            this.f83729d.smoothScrollToPosition(0);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_recent_record);
        init();
        initView();
        m90768x5();
        m90773y5();
        this.f83726a.m90853m(this.f83734i);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C22300b.m88747c();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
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
