package com.chaoxing.mobile.office;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.widget.PunchTimeSettingLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AutoPunchSettingActivity extends BaseActivity {

    /* renamed from: a */
    public static final String f72758a = "attendanceRules";

    /* renamed from: U4 */
    private void m77969U4() {
        findViewById(C8207R.id.btnLeft).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutoPunchSettingActivity.m77968T4(this.f74621a, view);
            }
        });
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m77968T4(AutoPunchSettingActivity autoPunchSettingActivity, View view) {
        autoPunchSettingActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        autoPunchSettingActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: W4 */
    private void m77970W4() {
        boolean booleanExtra = getIntent().getBooleanExtra("attendanceRules", false);
        PunchTimeSettingLayout punchTimeSettingLayout = (PunchTimeSettingLayout) findViewById(C8207R.id.punchCardLayout);
        PunchTimeSettingLayout punchTimeSettingLayout2 = (PunchTimeSettingLayout) findViewById(C8207R.id.punchAfterWorkLayout);
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(getResources().getString(C8207R.string.setting));
        punchTimeSettingLayout.m79904q(booleanExtra).m79903p(true).m79897j();
        punchTimeSettingLayout2.m79904q(booleanExtra).m79903p(false).m79896i();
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
        setContentView(C8207R.layout.activity_autopunch_settings);
        m77970W4();
        m77969U4();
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
