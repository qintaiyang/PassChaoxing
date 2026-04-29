package com.chaoxing.mobile.study.home.record;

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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.record.CommonUseRecordActivity;
import com.chaoxing.mobile.study.home.record.adapter.CommonUseRecordAdapter;
import com.chaoxing.mobile.study.record.viewmodel.RecentRecordViewModel;
import com.fanzhou.C25727R;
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
import p748lo.C37487b0;
import p748lo.C37495f0;
import p926rm.C39588a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CommonUseRecordActivity extends BaseActivity implements CToolbar.InterfaceC8173c, InterfaceC37621c, InterfaceC37623e {

    /* renamed from: a */
    public CToolbar f83489a;

    /* renamed from: b */
    public View f83490b;

    /* renamed from: c */
    public SwipeRecyclerView f83491c;

    /* renamed from: d */
    public LoadMoreFooter f83492d;

    /* renamed from: e */
    public RecentRecordViewModel f83493e;

    /* renamed from: f */
    public LinearLayoutManager f83494f;

    /* renamed from: g */
    public CommonUseRecordAdapter f83495g;

    /* renamed from: h */
    public C32876t f83496h;

    /* renamed from: i */
    public final Handler f83497i = new Handler(Looper.getMainLooper());

    /* renamed from: j */
    public final Observer<List<ResourceLog>> f83498j = new C22601a();

    /* renamed from: k */
    public final Observer<List<ResourceLog>> f83499k = new C22602b();

    /* renamed from: l */
    public final RecyclerView.OnScrollListener f83500l = new C22603c();

    /* renamed from: m */
    public final InterfaceC37626h f83501m = new C22604d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.CommonUseRecordActivity$a */
    public class C22601a implements Observer<List<ResourceLog>> {
        public C22601a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable final List<ResourceLog> recordList) {
            if (recordList == null || recordList.isEmpty()) {
                return;
            }
            CommonUseRecordActivity.this.f83491c.post(new Runnable() { // from class: eo.g
                @Override // java.lang.Runnable
                public final void run() {
                    CommonUseRecordActivity.C22601a.m90422a(this.f126689a, recordList);
                }
            });
        }

        /* renamed from: a */
        public static /* synthetic */ void m90422a(C22601a c22601a, List list) {
            c22601a.getClass();
            if (list.size() == 1) {
                CommonUseRecordActivity.this.f83495g.m90532o((ResourceLog) list.get(0));
            } else {
                CommonUseRecordActivity.this.f83495g.m90533p(list);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.CommonUseRecordActivity$b */
    public class C22602b implements Observer<List<ResourceLog>> {
        public C22602b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ResourceLog> resourceLogList) {
            CommonUseRecordActivity.this.f83491c.m131417o(false, false);
            CommonUseRecordActivity.this.f83495g.m90533p(resourceLogList);
            CommonUseRecordActivity.this.m90417q5();
            boolean z11 = resourceLogList == null || resourceLogList.isEmpty();
            CommonUseRecordActivity.this.m90418t5(z11);
            CommonUseRecordActivity.this.f83489a.getRightAction().setVisibility(z11 ? 8 : 0);
            CommonUseRecordActivity.this.f83496h.m133674d(CommonUseRecordActivity.this, resourceLogList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.CommonUseRecordActivity$c */
    public class C22603c extends RecyclerView.OnScrollListener {
        public C22603c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            CommonUseRecordActivity.this.m90417q5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.CommonUseRecordActivity$d */
    public class C22604d implements InterfaceC37626h {

        /* renamed from: a */
        public final Paint f83505a = new Paint();

        /* renamed from: b */
        public C37627i m90425b(int topSign) {
            CommonUseRecordActivity commonUseRecordActivity;
            int i11;
            if (topSign == 1) {
                commonUseRecordActivity = CommonUseRecordActivity.this;
                i11 = C8207R.string.common_stick;
            } else {
                commonUseRecordActivity = CommonUseRecordActivity.this;
                i11 = C8207R.string.common_cancel_stick;
            }
            String string = commonUseRecordActivity.getString(i11);
            this.f83505a.setTextSize(C6514d.m23595d(CommonUseRecordActivity.this, 16.0f));
            return new C37627i(CommonUseRecordActivity.this).m154664m(Color.parseColor("#C4C9CC")).m154670s(string).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f83505a.measureText(string)) + C6514d.m23592a(CommonUseRecordActivity.this, 20.0f))).m154666o(-1);
        }

        public C22604d() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            ResourceLog resourceLogM90848h = CommonUseRecordActivity.this.f83493e.m90848h(position);
            if (resourceLogM90848h == null || resourceLogM90848h.getSpeTop() == 1) {
                return;
            }
            if (resourceLogM90848h.getTopSign() == 1 || resourceLogM90848h.getTopSign() == 2) {
                rightMenu.m154641a(m90425b(resourceLogM90848h.getTopSign()));
                rightMenu.m154641a(m90426c());
            }
            if (C22300b.m88749e(resourceLogM90848h)) {
                rightMenu.m154641a(m90427d(C8207R.string.public_delete_record));
            }
        }

        /* renamed from: c */
        public C37627i m90426c() {
            String string = CommonUseRecordActivity.this.getString(C25727R.string.sort);
            this.f83505a.setTextSize(C6514d.m23595d(CommonUseRecordActivity.this, 16.0f));
            return new C37627i(CommonUseRecordActivity.this).m154664m(Color.parseColor("#FF9500")).m154670s(string).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f83505a.measureText(string)) + C6514d.m23592a(CommonUseRecordActivity.this, 20.0f))).m154666o(-1);
        }

        /* renamed from: d */
        public C37627i m90427d(@StringRes int res) {
            String string = CommonUseRecordActivity.this.getString(res);
            this.f83505a.setTextSize(C6514d.m23595d(CommonUseRecordActivity.this, 16.0f));
            return new C37627i(CommonUseRecordActivity.this).m154664m(Color.parseColor("#FF3B30")).m154670s(string).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f83505a.measureText(string)) + C6514d.m23592a(CommonUseRecordActivity.this, 20.0f))).m154666o(-1);
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m90405W4(CommonUseRecordActivity commonUseRecordActivity, Boolean bool) {
        if (bool == Boolean.TRUE) {
            commonUseRecordActivity.f83493e.m90852l();
        } else {
            commonUseRecordActivity.getClass();
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m90407a5(CommonUseRecordActivity commonUseRecordActivity, Boolean bool) {
        if (bool == Boolean.TRUE) {
            commonUseRecordActivity.f83493e.m90852l();
        } else {
            commonUseRecordActivity.getClass();
        }
    }

    private void init() {
        this.f83489a.setTitle(C8207R.string.string_home_recent_more);
        this.f83489a.getRightAction().setActionText(C8207R.string.string_home_record_edit);
        this.f83489a.getRightAction().setVisibility(8);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f83494f = linearLayoutManager;
        this.f83491c.setLayoutManager(linearLayoutManager);
        this.f83491c.setSwipeMenuCreator(this.f83501m);
        this.f83491c.setOnItemClickListener(this);
        this.f83491c.setOnItemMenuClickListener(this);
        CommonUseRecordAdapter commonUseRecordAdapter = new CommonUseRecordAdapter();
        this.f83495g = commonUseRecordAdapter;
        this.f83491c.setAdapter(commonUseRecordAdapter);
        this.f83493e.m90849i().observe(this, this.f83499k);
        this.f83496h.m133673c().observe(this, this.f83498j);
    }

    private void initView() {
        this.f83489a = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f83491c = (SwipeRecyclerView) findViewById(C8207R.id.rv_record);
        this.f83490b = findViewById(C8207R.id.view_empty);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f83492d = loadMoreFooter;
        this.f83491c.m131409b(loadMoreFooter);
        this.f83491c.setLoadMoreView(this.f83492d);
        this.f83489a.setOnActionClickListener(this);
        this.f83491c.addOnScrollListener(this.f83500l);
        EventBus.getDefault().register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m90417q5() {
        if (this.f83492d.m31680b()) {
            return;
        }
        int iFindLastVisibleItemPosition = this.f83494f.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = this.f83494f.findFirstVisibleItemPosition();
        if (this.f83491c.getAdapter() != null) {
            if (this.f83491c.getAdapter().getItemCount() - this.f83491c.getFooterCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
                this.f83492d.m31681c();
            } else {
                this.f83492d.m31683e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m90418t5(boolean isShow) {
        this.f83490b.setVisibility(isShow ? 0 : 8);
    }

    /* renamed from: u5 */
    public static void m90419u5(Context context) {
        Intent intent = new Intent(context, (Class<?>) CommonUseRecordActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        ResourceLog resourceLogM90848h = this.f83493e.m90848h(adapterPosition);
        if (resourceLogM90848h != null) {
            if (resourceLogM90848h.getTopSign() >= 1) {
                this.f83493e.m90854n(resourceLogM90848h).observe(this, new EmptyObserver());
                this.f83493e.m90855o(resourceLogM90848h).observe(this, new EmptyObserver());
            }
            C22300b.m88748d().m88758l(this, this, resourceLogM90848h);
        }
    }

    @Override // m30.InterfaceC37623e
    /* renamed from: a7 */
    public void mo23861a7(C37625g menuBridge, int adapterPosition) {
        final ResourceLog resourceLogM90848h = this.f83493e.m90848h(adapterPosition);
        if (resourceLogM90848h != null) {
            if (resourceLogM90848h.getTopSign() == 0) {
                m90421s5(menuBridge, resourceLogM90848h);
                return;
            }
            if (menuBridge.m154651c() == 0) {
                menuBridge.m154649a();
                this.f83497i.postDelayed(new Runnable() { // from class: eo.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f126685a.m90420n5(resourceLogM90848h);
                    }
                }, 200L);
            } else if (menuBridge.m154651c() != 1) {
                m90421s5(menuBridge, resourceLogM90848h);
            } else {
                menuBridge.m154649a();
                MainRecordManagerActivity.m90435P5(this);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f83497i.removeCallbacksAndMessages(null);
        C22300b.m88747c();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Subscribe
    public void onReceiveRecordRefreshEvent(C39588a event) {
        if (event == null || !event.f143648a) {
            return;
        }
        this.f83493e.m90852l();
    }

    /* renamed from: s5 */
    public final void m90421s5(final C37625g menuBridge, final ResourceLog resourceLog) {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31044y(C8207R.string.string_home_clear_record);
        dialogC8106g.m31026K(C8207R.string.string_home_clear, new DialogInterface.OnClickListener() { // from class: eo.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                CommonUseRecordActivity.m90406X4(this.f126679a, menuBridge, resourceLog, dialogInterface, i11);
            }
        });
        dialogC8106g.m31021F(C8207R.string.validate_listview_Cancel, new DialogInterface.OnClickListener() { // from class: eo.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                menuBridge.m154649a();
            }
        });
        dialogC8106g.setCancelable(false);
        dialogC8106g.show();
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m90406X4(final CommonUseRecordActivity commonUseRecordActivity, C37625g c37625g, final ResourceLog resourceLog, DialogInterface dialogInterface, int i11) {
        commonUseRecordActivity.getClass();
        c37625g.m154649a();
        commonUseRecordActivity.f83497i.postDelayed(new Runnable() { // from class: eo.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f126683a.m90416l5(resourceLog);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m90416l5(ResourceLog resourceLog) {
        int topSign = resourceLog.getTopSign();
        this.f83493e.m90847g(resourceLog).observe(this, new Observer() { // from class: eo.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommonUseRecordActivity.m90405W4(this.f126687a, (Boolean) obj);
            }
        });
        if (topSign > 0) {
            this.f83493e.m90846f(resourceLog).observe(this, new EmptyObserver());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: n5 */
    public final void m90420n5(ResourceLog resourceLog) {
        int i11 = 2;
        if (resourceLog.getTopSign() != 1) {
            if (resourceLog.getTopSign() == 2) {
                i11 = 1;
            } else {
                i11 = 0;
            }
        }
        if (i11 > 0) {
            C37487b0.m154230T().m154267K(getApplicationContext(), resourceLog, i11).observe(this, new Observer() { // from class: eo.f
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CommonUseRecordActivity.m90407a5(this.f126688a, (Boolean) obj);
                }
            });
            C37495f0.m154285o().m154309y(resourceLog, i11).observe(this, new EmptyObserver());
        }
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            onBackPressed();
        } else if (view == cToolbar.getRightAction()) {
            MainRecordManagerActivity.m90435P5(this);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_commonuse_record);
        this.f83493e = (RecentRecordViewModel) new ViewModelProvider(this).get(RecentRecordViewModel.class);
        this.f83496h = new C32876t();
        initView();
        init();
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
        this.f83493e.m90852l();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
