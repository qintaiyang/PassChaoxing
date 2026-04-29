package com.chaoxing.mobile.study.home.record;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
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
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage.view.HomePageFloatButton;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.micro.SelectMicroUnitActivity;
import com.chaoxing.mobile.study.home.record.MainRecordManagerActivity;
import com.chaoxing.mobile.study.home.record.adapter.MainRecordManagerAdapter;
import com.chaoxing.mobile.study.home.record.adapter.RecordItemTouchHelperCallback;
import com.chaoxing.mobile.study.home.record.viewmodel.MainRecordManagerViewModel;
import com.chaoxing.mobile.study.record.p255ui.RecordViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p926rm.C39588a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainRecordManagerActivity extends BaseActivity implements View.OnClickListener, InterfaceC37621c, CToolbar.InterfaceC8173c {

    /* renamed from: a */
    public CToolbar f83507a;

    /* renamed from: b */
    public HomePageFloatButton f83508b;

    /* renamed from: c */
    public View f83509c;

    /* renamed from: d */
    public View f83510d;

    /* renamed from: e */
    public RelativeLayout f83511e;

    /* renamed from: f */
    public RelativeLayout f83512f;

    /* renamed from: g */
    public SwipeRecyclerView f83513g;

    /* renamed from: h */
    public MainRecordManagerAdapter f83514h;

    /* renamed from: i */
    public LinearLayoutManager f83515i;

    /* renamed from: j */
    public View f83516j;

    /* renamed from: k */
    public LoadMoreFooter f83517k;

    /* renamed from: l */
    public ItemTouchHelper f83518l;

    /* renamed from: m */
    public MainRecordManagerViewModel f83519m;

    /* renamed from: n */
    public final Observer<Boolean> f83520n = new C22605a();

    /* renamed from: o */
    public final Observer<Boolean> f83521o = new C22606b();

    /* renamed from: p */
    public final Observer<List<ResourceLog>> f83522p = new C22607c();

    /* renamed from: q */
    public final Observer<List<ResourceLog>> f83523q = new C22608d();

    /* renamed from: r */
    public final MainRecordManagerAdapter.InterfaceC22625b f83524r = new C22609e();

    /* renamed from: s */
    public final MainRecordManagerAdapter.InterfaceC22624a f83525s = new C22610f();

    /* renamed from: t */
    public final RecyclerView.OnScrollListener f83526t = new C22611g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.MainRecordManagerActivity$a */
    public class C22605a implements Observer<Boolean> {
        public C22605a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean canDelete) {
            MainRecordManagerActivity.this.f83510d.setVisibility(canDelete == Boolean.TRUE ? 8 : 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.MainRecordManagerActivity$b */
    public class C22606b implements Observer<Boolean> {
        public C22606b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean selectAll) {
            MainRecordManagerActivity.this.f83507a.getLeftAction2().setActionText(selectAll == Boolean.TRUE ? C8207R.string.grouplist_CancelAll : C8207R.string.grouplist_SelectAll);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.MainRecordManagerActivity$c */
    public class C22607c implements Observer<List<ResourceLog>> {
        public C22607c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ResourceLog> recordList) {
            MainRecordManagerActivity.this.f83513g.m131417o(false, false);
            MainRecordManagerActivity.this.f83517k.mo31685g(false, false);
            MainRecordManagerActivity.this.m90429C5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.MainRecordManagerActivity$d */
    public class C22608d implements Observer<List<ResourceLog>> {
        public C22608d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ResourceLog> recordList) {
            MainRecordManagerActivity.this.f83513g.m131417o(false, false);
            MainRecordManagerActivity.this.f83517k.mo31685g(false, false);
            MainRecordManagerActivity.this.f83516j.setVisibility(MainRecordManagerActivity.this.f83519m.m90614i().size() <= 1 ? 8 : 0);
            MainRecordManagerActivity.this.f83514h.m90541s(recordList);
            MainRecordManagerActivity.this.m90430F5();
            MainRecordManagerActivity mainRecordManagerActivity = MainRecordManagerActivity.this;
            mainRecordManagerActivity.m90433K5(mainRecordManagerActivity.f83519m.m90614i().isEmpty());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.MainRecordManagerActivity$e */
    public class C22609e implements MainRecordManagerAdapter.InterfaceC22625b {
        public C22609e() {
        }

        @Override // com.chaoxing.mobile.study.home.record.adapter.MainRecordManagerAdapter.InterfaceC22625b
        /* renamed from: a */
        public void mo90468a(ResourceLog record) {
            MainRecordManagerActivity.this.m90458E5(record);
        }

        @Override // com.chaoxing.mobile.study.home.record.adapter.MainRecordManagerAdapter.InterfaceC22625b
        /* renamed from: b */
        public void mo90469b(ResourceLog record, boolean selected) {
            MainRecordManagerActivity.this.f83519m.m90627v(record, selected);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.MainRecordManagerActivity$f */
    public class C22610f implements MainRecordManagerAdapter.InterfaceC22624a {
        public C22610f() {
        }

        @Override // com.chaoxing.mobile.study.home.record.adapter.MainRecordManagerAdapter.InterfaceC22624a
        /* renamed from: a */
        public void mo90470a(RecordViewHolder holder) {
            if (MainRecordManagerActivity.this.f83518l != null) {
                MainRecordManagerActivity.this.f83518l.startDrag(holder);
            }
        }

        @Override // com.chaoxing.mobile.study.home.record.adapter.MainRecordManagerAdapter.InterfaceC22624a
        /* renamed from: i */
        public void mo90471i() {
            MainRecordManagerActivity.this.f83519m.f83638i = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.MainRecordManagerActivity$g */
    public class C22611g extends RecyclerView.OnScrollListener {
        public C22611g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            MainRecordManagerActivity.this.m90459G5();
            MainRecordManagerActivity.this.m90430F5();
        }
    }

    /* renamed from: A5 */
    private void m90428A5() {
        this.f83512f.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m90429C5() {
        this.f83516j.setVisibility(this.f83519m.m90614i().size() > 1 ? 0 : 8);
        this.f83514h.notifyDataSetChanged();
        m90430F5();
        m90433K5(this.f83519m.m90614i().isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F5 */
    public void m90430F5() {
        if (this.f83517k.m31680b() || this.f83513g.getAdapter() == null) {
            return;
        }
        int iFindLastVisibleItemPosition = this.f83515i.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = this.f83515i.findFirstVisibleItemPosition();
        if (this.f83516j.getVisibility() == 8) {
            iFindFirstVisibleItemPosition--;
        }
        if (this.f83513g.getAdapter().getItemCount() - this.f83513g.getFooterCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
            this.f83517k.m31681c();
        } else {
            this.f83517k.m31683e();
        }
    }

    /* renamed from: H5 */
    private void m90431H5() {
        this.f83507a.setTitle(C8207R.string.string_home_edit_common);
        this.f83507a.getRightAction().setActionIcon(C8207R.drawable.toolbar_add);
        this.f83507a.getLeftAction2().setText(C8207R.string.grouplist_SelectAll);
        this.f83507a.getLeftAction2().setTextColor(Color.parseColor(WheelView.f45509w));
        this.f83507a.getLeftAction2().setVisibility(0);
    }

    /* renamed from: J5 */
    private void m90432J5() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B("将应用从常用移出？");
        dialogC8106g.m31026K(C8207R.string.move_out, new DialogInterface.OnClickListener() { // from class: eo.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f126694a.m90463z5();
            }
        });
        dialogC8106g.m31021F(C8207R.string.validate_listview_Cancel, new DialogInterface.OnClickListener() { // from class: eo.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                MainRecordManagerActivity.m90441b5(dialogInterface, i11);
            }
        });
        dialogC8106g.setCancelable(false);
        dialogC8106g.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m90433K5(boolean isShow) {
        this.f83511e.setVisibility(isShow ? 0 : 8);
    }

    /* renamed from: L5 */
    private void m90434L5() {
        this.f83512f.setVisibility(0);
    }

    /* renamed from: P5 */
    public static void m90435P5(Context context) {
        context.startActivity(new Intent(context, (Class<?>) MainRecordManagerActivity.class));
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m90436T4(MainRecordManagerActivity mainRecordManagerActivity, DataModel dataModel) {
        if (dataModel == null) {
            mainRecordManagerActivity.m90428A5();
            return;
        }
        mainRecordManagerActivity.getClass();
        if (dataModel.getResult() == 1) {
            mainRecordManagerActivity.m90462y5();
        } else {
            mainRecordManagerActivity.m90428A5();
            C6518a.m23606k(mainRecordManagerActivity, dataModel.getErrorMsg()).m23623s();
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m90438W4(MainRecordManagerActivity mainRecordManagerActivity, Boolean bool) {
        if (bool == Boolean.TRUE) {
            mainRecordManagerActivity.m90429C5();
        } else {
            mainRecordManagerActivity.getClass();
        }
    }

    private void initView() {
        this.f83507a = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f83511e = (RelativeLayout) findViewById(C8207R.id.view_empty);
        this.f83512f = (RelativeLayout) findViewById(C8207R.id.view_loading);
        this.f83508b = (HomePageFloatButton) findViewById(C8207R.id.iv_to_top);
        this.f83513g = (SwipeRecyclerView) findViewById(C8207R.id.rv_record);
        this.f83509c = findViewById(C8207R.id.view_batch_delete);
        this.f83510d = findViewById(C8207R.id.view_batch_delete_cover);
        this.f83507a.setOnActionClickListener(this);
        this.f83508b.setOnClickListener(this);
        this.f83509c.setOnClickListener(this);
    }

    /* renamed from: w5 */
    private void m90456w5() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f83517k = loadMoreFooter;
        loadMoreFooter.setContentColor(Color.parseColor("#FFFFFFFF"));
        this.f83513g.m131409b(this.f83517k);
        this.f83513g.setLoadMoreView(this.f83517k);
        this.f83513g.setAutoLoadMore(true);
    }

    /* renamed from: G5 */
    public final void m90459G5() {
        int iFindFirstVisibleItemPosition = this.f83515i.findFirstVisibleItemPosition();
        View viewFindViewByPosition = this.f83515i.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition != null) {
            int height = (iFindFirstVisibleItemPosition * viewFindViewByPosition.getHeight()) - viewFindViewByPosition.getTop();
            if (height >= this.f83519m.m90622q()) {
                this.f83508b.m88800c();
            } else if (height == 0) {
                this.f83508b.m88799a();
            }
        }
    }

    /* renamed from: O5 */
    public final void m90461O5() {
        this.f83519m.m90630y().observe(this, new Observer() { // from class: eo.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainRecordManagerActivity.m90440a5(this.f126691a, (Boolean) obj);
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f83519m.f83638i) {
            m90461O5();
        } else {
            super.onBackPressed();
        }
    }

    @Subscribe
    public void onReceiveRecordChange(C39588a event) {
        if (event == null || !event.f143648a) {
            return;
        }
        this.f83519m.m90615j();
    }

    /* renamed from: y5 */
    public final void m90462y5() {
        this.f83519m.m90610e().observe(this, new Observer() { // from class: eo.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainRecordManagerActivity.m90439X4(this.f126693a, (Boolean) obj);
            }
        });
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m90439X4(MainRecordManagerActivity mainRecordManagerActivity, Boolean bool) {
        mainRecordManagerActivity.m90428A5();
        mainRecordManagerActivity.f83519m.m90613h();
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m90440a5(MainRecordManagerActivity mainRecordManagerActivity, Boolean bool) {
        mainRecordManagerActivity.getClass();
        super.onBackPressed();
    }

    private void init() {
        m90431H5();
        m90460I5();
        EventBus.getDefault().register(this);
        this.f83519m.m90617l().observe(this, this.f83522p);
        this.f83519m.m90616k().observe(this, this.f83523q);
        this.f83519m.m90620o().observe(this, this.f83521o);
        this.f83519m.m90618m().observe(this, this.f83520n);
    }

    /* renamed from: x5 */
    private void m90457x5() {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.item_record_manager_divider, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_divider_left);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tv_divider_center);
        this.f83516j = viewInflate.findViewById(C8207R.id.rl_header);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        textView.setVisibility(8);
        textView2.setVisibility(0);
        this.f83513g.m131410c(viewInflate);
    }

    /* renamed from: E5 */
    public final void m90458E5(ResourceLog record) {
        int i11 = 2;
        if (record.getTopSign() != 1) {
            if (record.getTopSign() == 2) {
                i11 = 1;
            } else {
                i11 = 0;
            }
        }
        if (i11 > 0) {
            this.f83519m.m90631z(record, i11).observe(this, new Observer() { // from class: eo.m
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    MainRecordManagerActivity.m90438W4(this.f126695a, (Boolean) obj);
                }
            });
            this.f83519m.m90628w(record, i11).observe(this, new EmptyObserver());
        }
    }

    /* renamed from: I5 */
    public final void m90460I5() {
        m90457x5();
        m90456w5();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f83515i = linearLayoutManager;
        this.f83513g.setLayoutManager(linearLayoutManager);
        this.f83513g.addOnScrollListener(this.f83526t);
        this.f83513g.setOnItemClickListener(this);
        MainRecordManagerAdapter mainRecordManagerAdapter = new MainRecordManagerAdapter(this.f83519m.m90614i());
        this.f83514h = mainRecordManagerAdapter;
        mainRecordManagerAdapter.m90540r(this.f83524r);
        this.f83514h.m90542t(this.f83525s);
        this.f83513g.setAdapter(this.f83514h);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new RecordItemTouchHelperCallback(this.f83514h, 1));
        this.f83518l = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.f83513g);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        if (CommonUtils.isFastClick()) {
            return;
        }
        C22300b.m88748d().m88758l(this, this, this.f83514h.m90539q(adapterPosition));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View actionView) {
        if (actionView == toolbar.getLeftAction()) {
            onBackPressed();
        } else if (actionView == toolbar.getLeftAction2()) {
            this.f83519m.m90629x();
        } else if (actionView == toolbar.getRightAction()) {
            SelectMicroUnitActivity.m90373a5(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.iv_to_top) {
            this.f83513g.scrollToPosition(0);
        } else if (id2 == C8207R.id.view_batch_delete && this.f83519m.m90625t()) {
            m90432J5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_main_record_manager);
        this.f83519m = (MainRecordManagerViewModel) new ViewModelProvider(this).get(MainRecordManagerViewModel.class);
        initView();
        init();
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
        this.f83519m.m90615j();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: z5 */
    public final void m90463z5() {
        m90434L5();
        this.f83519m.m90611f().observe(this, new Observer() { // from class: eo.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainRecordManagerActivity.m90436T4(this.f126692a, (DataModel) obj);
            }
        });
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m90441b5(DialogInterface dialogInterface, int i11) {
    }
}
