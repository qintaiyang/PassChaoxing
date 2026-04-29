package com.chaoxing.mobile.study.home.micro;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.micro.SelectMicroUnitActivity;
import com.chaoxing.mobile.study.home.micro.adapter.MicroUnitAdapter;
import com.chaoxing.mobile.study.home.micro.viewmodel.MicroUnitViewModel;
import com.chaoxing.mobile.study.home.record.RecordManagerActivity;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SelectMicroUnitActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f83464a;

    /* renamed from: b */
    public SwipeRecyclerView f83465b;

    /* renamed from: c */
    public MicroUnitAdapter f83466c;

    /* renamed from: d */
    public MicroUnitViewModel f83467d;

    /* renamed from: e */
    public InterfaceC37621c f83468e = new C22594a();

    /* renamed from: f */
    public CToolbar.InterfaceC8173c f83469f = new C22595b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.SelectMicroUnitActivity$a */
    public class C22594a implements InterfaceC37621c {
        public C22594a() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            InviteCode inviteCodeM90381n = SelectMicroUnitActivity.this.f83466c.m90381n(adapterPosition);
            if (inviteCodeM90381n == null || "000000".equals(inviteCodeM90381n.getDwcode())) {
                return;
            }
            RecordManagerActivity.m90492f5(SelectMicroUnitActivity.this, inviteCodeM90381n.getDisplayname(), inviteCodeM90381n.getFid() + "", inviteCodeM90381n.getDwcode());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.SelectMicroUnitActivity$b */
    public class C22595b implements CToolbar.InterfaceC8173c {
        public C22595b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == SelectMicroUnitActivity.this.f83464a.getLeftAction()) {
                SelectMicroUnitActivity.this.onBackPressed();
            }
        }
    }

    /* renamed from: X4 */
    private void m90372X4() {
        this.f83464a.setOnActionClickListener(this.f83469f);
    }

    /* renamed from: a5 */
    public static void m90373a5(Context context) {
        context.startActivity(new Intent(context, (Class<?>) SelectMicroUnitActivity.class));
    }

    private void initData() {
        this.f83467d.m90400c().observe(this, new Observer() { // from class: bo.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelectMicroUnitActivity.m90369T4(this.f3242a, (Result) obj);
            }
        });
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f83464a = cToolbar;
        cToolbar.setTitle("选择单位");
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_select_unit);
        this.f83465b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f83465b.setOnItemClickListener(this.f83468e);
        MicroUnitAdapter microUnitAdapter = new MicroUnitAdapter(this);
        this.f83466c = microUnitAdapter;
        this.f83465b.setAdapter(microUnitAdapter);
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m90369T4(SelectMicroUnitActivity selectMicroUnitActivity, Result result) {
        selectMicroUnitActivity.getClass();
        if (result != null) {
            if (result.getResult() == 1) {
                selectMicroUnitActivity.f83466c.m90382o((List) result.getData());
            } else {
                C6518a.m23606k(selectMicroUnitActivity, result.getMessage()).m23623s();
            }
        }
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
        setContentView(C8207R.layout.activity_main_micro_select_unit);
        this.f83467d = (MicroUnitViewModel) new ViewModelProvider(this).get(MicroUnitViewModel.class);
        initView();
        m90372X4();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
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
