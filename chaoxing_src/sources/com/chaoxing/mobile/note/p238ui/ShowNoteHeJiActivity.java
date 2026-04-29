package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShowNoteHeJiActivity extends BaseActivity {

    /* renamed from: a */
    public ShowNoteHeJiParentFragment f66366a;

    /* renamed from: b */
    public float f66367b = 0.0f;

    /* renamed from: c */
    public float f66368c = 0.0f;

    /* renamed from: d */
    public boolean f66369d = false;

    /* renamed from: T4 */
    private void m72322T4() {
        ShowNoteHeJiParentFragment showNoteHeJiParentFragment = this.f66366a;
        if (showNoteHeJiParentFragment == null) {
            super.onBackPressed();
        } else {
            if (!showNoteHeJiParentFragment.onBackPressed()) {
                return;
            }
            this.f66366a.m72398m9();
            if (this.f66366a.m72400o9()) {
                Intent intentM72396k9 = this.f66366a.m72396k9();
                if (intentM72396k9 != null) {
                    setResult(-1, intentM72396k9);
                }
            } else if (!this.f66366a.m72401p9()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("isDeleted", this.f66366a.m72399n9());
                bundle.putBoolean("isUpdate", this.f66366a.m72403r9());
                bundle.putBoolean("isStrik", this.f66366a.m72402q9());
                Intent intent = new Intent();
                intent.putExtra("args", bundle);
                setResult(-1, intent);
            }
        }
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent event) {
        NBSGestureInstrument.dispatchTouchEvent(event);
        ShowNoteHeJiParentFragment showNoteHeJiParentFragment = this.f66366a;
        if (showNoteHeJiParentFragment != null && showNoteHeJiParentFragment.m72404s9()) {
            if (event.getAction() == 0) {
                this.f66367b = event.getRawX();
                this.f66368c = event.getRawY();
                this.f66369d = false;
            } else if (event.getAction() == 2) {
                float rawX = event.getRawX();
                float fAbs = Math.abs(event.getRawY() - this.f66368c);
                if (!this.f66369d) {
                    if (rawX - this.f66367b >= 60.0f && fAbs < 20.0f && this.f66366a.m72397l9() == 0) {
                        C6518a.m23606k(this, "当前为第一篇").m23623s();
                        this.f66369d = true;
                    } else if (this.f66367b - rawX >= 60.0f && fAbs < 20.0f && this.f66366a.m72397l9() == this.f66366a.m72395j9() - 1) {
                        C6518a.m23606k(this, "当前为最后一篇").m23623s();
                        this.f66369d = true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m72322T4();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
        setContentView(C25727R.layout.activity_common_fragment);
        this.f66366a = ShowNoteHeJiParentFragment.m72394t9(getIntent().getExtras());
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.flContainer, this.f66366a).commitAllowingStateLoss();
        MobclickAgent.onEvent(this, "openNote");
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

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        return super.onTouchEvent(event);
    }
}
