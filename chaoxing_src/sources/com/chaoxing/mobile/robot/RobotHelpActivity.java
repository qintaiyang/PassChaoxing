package com.chaoxing.mobile.robot;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.robot.bean.HelpEntity;
import com.chaoxing.mobile.robot.p247ui.C21813e;
import com.chaoxing.mobile.robot.p247ui.RobotErrorView;
import com.chaoxing.mobile.robot.viewmodel.RobotHelpViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotHelpActivity extends BaseActivity {

    /* renamed from: a */
    public RobotHelpAdapter f80344a;

    /* renamed from: b */
    public final List<HelpEntity> f80345b = new ArrayList();

    /* renamed from: c */
    public RobotHelpViewModel f80346c;

    /* renamed from: d */
    public ProgressBar f80347d;

    /* renamed from: e */
    public RobotErrorView f80348e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotHelpActivity$a */
    public class C21784a implements CToolbar.InterfaceC8173c {

        /* renamed from: a */
        public final /* synthetic */ CToolbar f80349a;

        public C21784a(final CToolbar val$toolbar) {
            this.f80349a = val$toolbar;
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == this.f80349a.getLeftAction()) {
                RobotHelpActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.robot.RobotHelpActivity$b */
    public class ViewOnClickListenerC21785b implements View.OnClickListener {
        public ViewOnClickListenerC21785b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RobotHelpActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotHelpActivity$c */
    public class C21786c extends C21813e {
        public C21786c() {
        }

        @Override // com.chaoxing.mobile.robot.p247ui.C21813e, com.chaoxing.mobile.robot.p247ui.InterfaceC21807c
        /* renamed from: a */
        public void mo86166a() {
            super.mo86166a();
            RobotHelpActivity.this.f80347d.setVisibility(0);
            RobotHelpActivity.this.initData();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.RobotHelpActivity$d */
    public class C21787d implements Observer<List<HelpEntity>> {
        public C21787d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<HelpEntity> helpEntities) {
            RobotHelpActivity.this.f80347d.setVisibility(8);
            if (helpEntities == null || helpEntities.size() == 0) {
                RobotHelpActivity.this.onError();
            } else {
                RobotHelpActivity.this.m86165b5(helpEntities);
            }
        }
    }

    /* renamed from: a5 */
    private void m86164a5() {
        RobotHelpViewModel robotHelpViewModel = (RobotHelpViewModel) new ViewModelProvider(this).get(RobotHelpViewModel.class);
        this.f80346c = robotHelpViewModel;
        robotHelpViewModel.m86292c().observe(this, new C21787d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        this.f80346c.m86291b();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.tool_bar);
        cToolbar.setOnActionClickListener(new C21784a(cToolbar));
        ((TextView) findViewById(C8207R.id.go_try)).setOnClickListener(new ViewOnClickListenerC21785b());
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.recycler_view);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        swipeRecyclerView.m131410c((RelativeLayout) LayoutInflater.from(this).inflate(C8207R.layout.view_robot_help_header, (ViewGroup) null));
        RobotHelpAdapter robotHelpAdapter = new RobotHelpAdapter(this, this.f80345b);
        this.f80344a = robotHelpAdapter;
        swipeRecyclerView.setAdapter(robotHelpAdapter);
        ProgressBar progressBar = (ProgressBar) findViewById(C8207R.id.loading_view);
        this.f80347d = progressBar;
        progressBar.setVisibility(0);
        RobotErrorView robotErrorView = (RobotErrorView) findViewById(C8207R.id.error_view);
        this.f80348e = robotErrorView;
        robotErrorView.setOnRobotListener(new C21786c());
        this.f80348e.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError() {
        this.f80348e.setVisibility(0);
    }

    /* renamed from: b5 */
    public final void m86165b5(List<HelpEntity> helpEntities) {
        this.f80348e.setVisibility(8);
        this.f80345b.clear();
        this.f80345b.addAll(helpEntities);
        this.f80344a.notifyDataSetChanged();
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
        setContentView(C8207R.layout.activity_robot_help);
        initView();
        m86164a5();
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
