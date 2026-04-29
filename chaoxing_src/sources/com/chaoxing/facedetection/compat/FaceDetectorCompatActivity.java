package com.chaoxing.facedetection.compat;

import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.facedetection.CollectResult;
import com.chaoxing.facedetection.FaceCollector;
import com.chaoxing.facedetection.bean.CollectConfig;
import com.chaoxing.facedetection.p211rw.activity.RwFaceFragment;
import com.chaoxing.facedetection.p211rw.activity.RwFaceViewModel;
import com.chaoxing.facedetection.sensetime.activity.SenseFaceFragment;
import com.chaoxing.facedetection.sensetime.activity.SenseFaceViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceDetectorCompatActivity extends AppCompatActivity {

    /* renamed from: a */
    public CollectConfig f21555a;

    /* renamed from: b */
    public SenseFaceViewModel f21556b;

    /* renamed from: c */
    public RwFaceViewModel f21557c;

    /* renamed from: Q4 */
    public final void m25197Q4(boolean z11) {
        if (z11) {
            m25199U4();
        }
    }

    /* renamed from: T4 */
    public final void m25198T4() {
        CollectResult collectResult = new CollectResult();
        collectResult.setCollectType(this.f21555a.getCollectType());
        collectResult.setLiveDetectionStatus(-3);
        FaceCollector.m25174g().m25180i(collectResult);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f21556b.m25451d() || this.f21557c.m25258a()) {
            return;
        }
        m25198T4();
        super.onBackPressed();
    }

    private void init() {
        CollectConfig collectConfig = (CollectConfig) getIntent().getParcelableExtra(CollectConfig.TAG);
        this.f21555a = collectConfig;
        if (collectConfig == null) {
            this.f21555a = new CollectConfig();
        }
        if (this.f21555a.getModel() == 1) {
            m25200W4();
        } else {
            m25199U4();
        }
    }

    /* renamed from: U4 */
    public final void m25199U4() {
        getSupportFragmentManager().beginTransaction().replace(C6877R.id.fl_container, RwFaceFragment.m25213I9(this.f21555a)).commitAllowingStateLoss();
    }

    /* renamed from: W4 */
    public final void m25200W4() {
        getSupportFragmentManager().beginTransaction().replace(C6877R.id.fl_container, SenseFaceFragment.m25399I9(this.f21555a)).commitAllowingStateLoss();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        EdgeToEdge.enable(this);
        setContentView(C6877R.layout.face_activity_detection_compat);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        this.f21556b = (SenseFaceViewModel) new ViewModelProvider(this).get(SenseFaceViewModel.class);
        this.f21557c = (RwFaceViewModel) new ViewModelProvider(this).get(RwFaceViewModel.class);
        this.f21556b.m25448a().observe(this, new Observer() { // from class: db.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f125843a.m25197Q4(((Boolean) obj).booleanValue());
            }
        });
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
