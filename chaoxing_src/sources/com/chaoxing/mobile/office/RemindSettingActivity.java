package com.chaoxing.mobile.office;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.utils.C20089e1;
import com.chaoxing.pickerview.TimePickerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Date;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RemindSettingActivity extends BaseActivity implements TimePickerView.InterfaceC23491b {

    /* renamed from: c */
    public static final String f72910c = "attendanceRules";

    /* renamed from: a */
    public boolean f72911a;

    /* renamed from: b */
    public ImageView f72912b;

    /* renamed from: c5 */
    private void m78207c5() {
        findViewById(C8207R.id.btnLeft).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RemindSettingActivity.m78203U4(this.f74619a, view);
            }
        });
        findViewById(C8207R.id.remindSettingLayout).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.z1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RemindSettingActivity.m78204W4(this.f74624a, view);
            }
        });
        findViewById(C8207R.id.autoPunchSettingLayout).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RemindSettingActivity.m78202T4(this.f73100a, view);
            }
        });
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78202T4(RemindSettingActivity remindSettingActivity, View view) {
        remindSettingActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        Intent intent = new Intent(remindSettingActivity.m78206b5(), (Class<?>) AutoPunchSettingActivity.class);
        intent.putExtra("attendanceRules", remindSettingActivity.f72911a);
        remindSettingActivity.startActivity(intent);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m78203U4(RemindSettingActivity remindSettingActivity, View view) {
        remindSettingActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        remindSettingActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m78204W4(RemindSettingActivity remindSettingActivity, View view) {
        remindSettingActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        remindSettingActivity.startActivity(new Intent(remindSettingActivity.m78206b5(), (Class<?>) WiFiRemindActivity.class));
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e5 */
    private void m78208e5() {
        int i11 = 0;
        this.f72911a = getIntent().getBooleanExtra("attendanceRules", false);
        this.f72912b = (ImageView) findViewById(C8207R.id.redDotIv);
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(getResources().getString(C8207R.string.setting));
        if (C20089e1.m79285l(this)) {
            this.f72912b.setVisibility(8);
        } else {
            ImageView imageView = this.f72912b;
            if (C20089e1.m79283j(getApplicationContext())) {
                i11 = 8;
            }
            imageView.setVisibility(i11);
        }
        m78209a5();
    }

    /* renamed from: a5 */
    public final void m78209a5() {
        if (!C20089e1.m79293t(this)) {
            new Handler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.b2
                @Override // java.lang.Runnable
                public final void run() {
                    EventBus.getDefault().post(new C20159w1(true));
                }
            }, 500L);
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
        setContentView(C8207R.layout.activity_remind_settings);
        m78208e5();
        m78207c5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f72912b.setVisibility(8);
        C20089e1.m79261B(m78206b5(), true);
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

    /* renamed from: b5 */
    private Context m78206b5() {
        return this;
    }

    @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
    /* renamed from: M */
    public void mo56619M(Date date, View v11) {
    }
}
