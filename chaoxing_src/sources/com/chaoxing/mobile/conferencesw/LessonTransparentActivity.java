package com.chaoxing.mobile.conferencesw;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import ga.C33328b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonTransparentActivity extends BaseActivity {

    /* renamed from: b */
    public static String f37546b = "type_screen";

    /* renamed from: c */
    public static final int f37547c = 101;

    /* renamed from: d */
    public static final int f37548d = 102;

    /* renamed from: e */
    public static int f37549e = 1;

    /* renamed from: f */
    public static int f37550f = 2;

    /* renamed from: a */
    public int f37551a = 0;

    /* renamed from: T4 */
    public static /* synthetic */ void m42330T4(LessonTransparentActivity lessonTransparentActivity, DialogInterface dialogInterface, int i11) {
        lessonTransparentActivity.getClass();
        lessonTransparentActivity.startActivityForResult(C33328b.m135102b(lessonTransparentActivity), 102);
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m42331U4(LessonTransparentActivity lessonTransparentActivity, DialogInterface dialogInterface, int i11) {
        lessonTransparentActivity.getClass();
        LessonOnlineManager.m41732W3(lessonTransparentActivity).m41997V9(lessonTransparentActivity);
    }

    /* renamed from: W4 */
    public final void m42332W4(boolean cancelToFinish) {
        if (!C33328b.m135101a(this)) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24883z(C8207R.string.alert_message_float_window_permission_lesson).m24862G(C8207R.string.alert_cancel_float_window_permission_lesson, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.i0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LessonTransparentActivity.m42331U4(this.f38270a, dialogInterface, i11);
                }
            }).m24867L(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.j0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    LessonTransparentActivity.m42330T4(this.f38274a, dialogInterface, i11);
                }
            }).setCancelable(false);
            customerDialog.show();
            return;
        }
        LessonOnlineManager.m41732W3(this).m41997V9(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        boolean z11;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 102 && Build.VERSION.SDK_INT >= 23) {
            if (C33328b.m135101a(this)) {
                LessonOnlineManager.m41732W3(this).m41997V9(this);
                return;
            } else {
                LessonOnlineManager.m41732W3(this).m41997V9(this);
                C6518a.m23606k(this, getString(C8207R.string.alert_window_permission_denied)).m23623s();
                return;
            }
        }
        if (requestCode == 10086) {
            if (data == null) {
                C11312j1.m43298M(getApplicationContext()).m43341K0(this);
                if (LessonOnlineManager.m41732W3(getApplicationContext()).f37283s == LessonOnlineManager.f37147e2) {
                    LessonOnlineManager.m41732W3(getApplicationContext()).f37283s = LessonOnlineManager.f37148f2;
                }
                LessonOnlineManager.m41729V3().m41823A5();
            } else {
                if (this.f37551a == f37550f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                RKConfErrorCode rKConfErrorCodeM41974T2 = LessonOnlineManager.m41729V3().m41974T2(true, data, z11);
                if (rKConfErrorCodeM41974T2 != null && rKConfErrorCodeM41974T2.getCode() == RKConfErrorCode.SUCCESS.getCode()) {
                    LessonOnlineManager.m41732W3(getApplicationContext()).f37283s = LessonOnlineManager.f37149g2;
                } else {
                    C6518a.m23606k(this, getString(C8207R.string.control_failed)).m23623s();
                    C11312j1.m43298M(getApplicationContext()).m43341K0(this);
                    LessonOnlineManager.m41732W3(getApplicationContext()).f37283s = LessonOnlineManager.f37150h2;
                }
            }
        }
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        if (getIntent() != null) {
            this.f37551a = getIntent().getIntExtra(f37546b, 0);
        }
        if (ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 101);
        } else {
            m42332W4(false);
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101) {
            if (grantResults.length > 0 && grantResults[0] == 0) {
                m42332W4(false);
            } else {
                C6335d.m22919d().m23008u().mo22909i("LessonTransparentActivity", "audio record perm not grant");
                m42332W4(false);
            }
        }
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
