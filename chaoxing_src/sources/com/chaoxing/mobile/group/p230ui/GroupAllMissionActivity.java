package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p740le.C37442g;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupAllMissionActivity extends BaseActivity {

    /* renamed from: c */
    public static final int f51537c = 34817;

    /* renamed from: a */
    public MissionOperationFragment f51538a;

    /* renamed from: b */
    public Group f51539b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionActivity$a */
    public class ViewOnClickListenerC14830a implements View.OnClickListener {
        public ViewOnClickListenerC14830a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupAllMissionActivity.this.getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_operation, GroupAllMissionActivity.this.f51538a).commitAllowingStateLoss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAllMissionActivity$b */
    public class C14831b implements MissionOperationFragment.InterfaceC12919g {
        public C14831b() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: F1 */
        public void mo48259F1(int operation) {
            if (operation == C8207R.string.attach_take_pic || operation == C8207R.string.attach_picture || operation == C8207R.string.attach_note) {
                return;
            }
            if (operation == C8207R.string.attach_vote_question) {
                GroupAllMissionActivity.this.m57317y5();
                return;
            }
            if (operation == C8207R.string.attach_my || operation == C8207R.string.attach_qa || operation == C8207R.string.attach_topic) {
                return;
            }
            if (operation == C8207R.string.attach_live) {
                GroupAllMissionActivity.this.m57310q5();
                return;
            }
            if (operation == C8207R.string.attach_sign_in) {
                GroupAllMissionActivity.this.m57313u5();
                return;
            }
            if (operation == C8207R.string.attach_preemptive_answer) {
                GroupAllMissionActivity.this.m57311s5();
                return;
            }
            if (operation == C8207R.string.attach_sel_person) {
                GroupAllMissionActivity.this.m57312t5();
                return;
            }
            if (operation == C8207R.string.attach_red_packet || operation == C8207R.string.attach_grouplist || operation == C8207R.string.attach_wechat || operation == C8207R.string.attach_yun_pan) {
                return;
            }
            if (operation == C8207R.string.attach_discuss_mission) {
                GroupAllMissionActivity.this.m57307j5();
                return;
            }
            if (operation == C8207R.string.attach_group_mission) {
                GroupAllMissionActivity.this.m57309n5();
                return;
            }
            if (operation == C8207R.string.attach_grade) {
                GroupAllMissionActivity.this.m57308l5();
                return;
            }
            if (operation == C8207R.string.attach_mission_ppt) {
                return;
            }
            if (operation == C8207R.string.attach_thesis) {
                GroupAllMissionActivity.this.m57316x5();
                return;
            }
            if (operation == C8207R.string.attach_knowledge || operation == C8207R.string.attach_datum) {
                return;
            }
            if (operation == C8207R.string.attach_test_mission) {
                GroupAllMissionActivity.this.m57315w5();
            } else if (operation == C8207R.string.attach_missions) {
                GroupAllMissionActivity.this.m57314v5();
            }
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: b */
        public void mo48261b() {
            GroupAllMissionActivity.this.getSupportFragmentManager().beginTransaction().remove(GroupAllMissionActivity.this.f51538a).commitAllowingStateLoss();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: a */
        public void mo48260a() {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f51538a.isAdded()) {
            getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m57307j5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m57308l5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164680L0(), this.f51539b.getId(), "", 3));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m57309n5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m57310q5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86705H4(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), this.f51539b.getId(), 17));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m57311s5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164708S0(), this.f51539b.getId(), 3));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m57312t5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m57313u5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164700Q0(), this.f51539b.getId(), AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 17));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m57314v5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        Intent intent = new Intent(this, (Class<?>) EditorForTaskFragment.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseId", this.f51539b.getId());
        bundle.putInt("from", 0);
        bundle.putInt("mode", 0);
        intent.putExtras(bundle);
        C37442g.m153805c(this, intent, 34817);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m57315w5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164712T0(), this.f51539b.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m57316x5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m57317y5() {
        getSupportFragmentManager().beginTransaction().remove(this.f51538a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164696P0(), this.f51539b.getId(), AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.group_all_mission_activity);
        this.f51538a = new MissionOperationFragment();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            extras.putInt("type", 1);
        }
        this.f51538a.setArguments(extras);
        this.f51538a.m49904o9(new C14831b());
        ((LinearLayout) findViewById(C8207R.id.mission_add)).setOnClickListener(new ViewOnClickListenerC14830a());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.f51539b = (Group) extras.getParcelable(CreateTopicActivityNew.f51311b1);
        supportFragmentManager.beginTransaction().add(C8207R.id.flMission, GroupAllMissionFragment.m57333Q9(extras)).commitAllowingStateLoss();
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
