package com.chaoxing.mobile.fanya.p229ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseMissionActivity extends BaseActivity {

    /* renamed from: c */
    public static final int f43715c = 34817;

    /* renamed from: a */
    public MissionOperationFragment f43716a;

    /* renamed from: b */
    public Course f43717b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionActivity$a */
    public class ViewOnClickListenerC12749a implements View.OnClickListener {
        public ViewOnClickListenerC12749a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CourseMissionActivity.this.getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_operation, CourseMissionActivity.this.f43716a).commitAllowingStateLoss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionActivity$b */
    public class C12750b implements C16753a.c {
        public C12750b() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            CourseMissionActivity.this.m49394z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseMissionActivity$c */
    public class C12751c implements MissionOperationFragment.InterfaceC12919g {
        public C12751c() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: F1 */
        public void mo48259F1(int operation) {
            if (operation == C8207R.string.attach_take_pic || operation == C8207R.string.attach_picture || operation == C8207R.string.attach_note) {
                return;
            }
            if (operation == C8207R.string.attach_vote_question) {
                CourseMissionActivity.this.m49369J5();
                return;
            }
            if (operation == C8207R.string.attach_my || operation == C8207R.string.attach_qa || operation == C8207R.string.attach_topic) {
                return;
            }
            if (operation == C8207R.string.attach_live) {
                CourseMissionActivity.this.m49388t5();
                return;
            }
            if (operation == C8207R.string.attach_sign_in) {
                CourseMissionActivity.this.m49365F5();
                return;
            }
            if (operation == C8207R.string.attach_preemptive_answer) {
                CourseMissionActivity.this.m49363C5();
                return;
            }
            if (operation == C8207R.string.attach_sel_person) {
                CourseMissionActivity.this.m49364E5();
                return;
            }
            if (operation == C8207R.string.attach_red_packet || operation == C8207R.string.attach_grouplist || operation == C8207R.string.attach_wechat || operation == C8207R.string.attach_yun_pan) {
                return;
            }
            if (operation == C8207R.string.attach_discuss_mission) {
                CourseMissionActivity.this.m49390v5();
                return;
            }
            if (operation == C8207R.string.attach_group_mission) {
                CourseMissionActivity.this.m49392x5();
                return;
            }
            if (operation == C8207R.string.attach_grade) {
                CourseMissionActivity.this.m49391w5();
                return;
            }
            if (operation == C8207R.string.attach_mission_ppt) {
                CourseMissionActivity.this.m49362A5();
                return;
            }
            if (operation == C8207R.string.attach_thesis) {
                CourseMissionActivity.this.m49368I5();
                return;
            }
            if (operation == C8207R.string.attach_knowledge) {
                CourseMissionActivity.this.m49393y5();
                return;
            }
            if (operation == C8207R.string.attach_datum) {
                CourseMissionActivity.this.m49389u5();
            } else if (operation == C8207R.string.attach_test_mission) {
                CourseMissionActivity.this.m49367H5();
            } else if (operation == C8207R.string.attach_missions) {
                CourseMissionActivity.this.m49366G5();
            }
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: a */
        public void mo48260a() {
            CourseMissionActivity.this.m49370K5();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: b */
        public void mo48261b() {
            CourseMissionActivity.this.getSupportFragmentManager().beginTransaction().remove(CourseMissionActivity.this.f43716a).commitAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m49388t5() {
        C16753a.m64942c(this, new C12750b());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f43716a.isAdded()) {
            getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m49362A5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164631A1(), this.f43717b.f23564id, "", AccountManager.m97946E().m97969F().getPuid(), 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m49363C5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164661G1(), this.f43717b.f23564id, "", 0, AccountManager.m97946E().m97969F().getPuid(), "", 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m49364E5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164685M1(), this.f43717b.f23564id, "", 0, AccountManager.m97946E().m97969F().getPuid(), "", 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F5 */
    public void m49365F5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164821q1(), this.f43717b.f23564id, "", AccountManager.m97946E().m97969F().getPuid(), 0, 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G5 */
    public void m49366G5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        Bundle bundle = new Bundle();
        bundle.putString("courseId", this.f43717b.f23564id);
        bundle.putInt("from", 0);
        bundle.putInt("mode", 0);
        C8107h.m31048c(this, EditorForTaskFragment.class, bundle, 34817);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public void m49367H5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164714T2(), this.f43717b.f23564id, "", AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I5 */
    public void m49368I5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164722V2(), this.f43717b.f23564id, "", 0, AccountManager.m97946E().m97969F().getPuid(), ""));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public void m49369J5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164816p1(), this.f43717b.f23564id, "", AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 0, 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m49370K5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        Intent intent = new Intent(this, (Class<?>) PersonalMissionLibrary.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("course", this.f43717b);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m49389u5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164830s0(), this.f43717b.f23564id, "", 0, AccountManager.m97946E().m97969F().getPuid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m49390v5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164850w0(), this.f43717b.f23564id, "", AccountManager.m97946E().m97969F().getPuid(), 2, "", 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m49391w5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164672J0(), this.f43717b.f23564id, "", 0, AccountManager.m97946E().m97969F().getPuid(), "", 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m49392x5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164704R0(), this.f43717b.f23564id, "", AccountManager.m97946E().m97969F().getPuid(), 1));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m49393y5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164746b1(), this.f43717b.f23564id, "", AccountManager.m97946E().m97969F().getPuid(), 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m49394z5() {
        getSupportFragmentManager().beginTransaction().remove(this.f43716a).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87036e5(this.f43717b.f23564id, "", AccountManager.m97946E().m97969F().getPuid(), 0));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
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
        setContentView(C8207R.layout.course_mission_activity);
        this.f43716a = new MissionOperationFragment();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f43717b = (Course) extras.getParcelable("course");
            extras.putInt("type", 0);
        }
        this.f43716a.setArguments(extras);
        this.f43716a.m49904o9(new C12751c());
        ((LinearLayout) findViewById(C8207R.id.mission_add)).setOnClickListener(new ViewOnClickListenerC12749a());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.beginTransaction().add(C8207R.id.flMission, CourseMissionFragment.m49396B9(extras)).commitAllowingStateLoss();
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
