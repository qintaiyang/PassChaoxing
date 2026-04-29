package com.chaoxing.mobile.intelligentclassroom;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroom.bean.PushParams;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ga.C33328b;
import java.util.ArrayList;
import java.util.List;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StudentShowActivity extends BaseActivity {

    /* renamed from: d */
    public static final String f57626d = "push_params";

    /* renamed from: e */
    public static final int f57627e = 16439;

    /* renamed from: f */
    public static final int f57628f = 1002;

    /* renamed from: g */
    public static final int f57629g = 1;

    /* renamed from: a */
    public int f57630a;

    /* renamed from: b */
    public Intent f57631b;

    /* renamed from: c */
    public PushParams f57632c;

    /* renamed from: X4 */
    private void m62392X4() {
        final ArrayList arrayList = new ArrayList(2);
        new C38876c(this).m158744r("android.permission.CAMERA", "android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.intelligentclassroom.u1
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                StudentShowActivity.m62391U4(this.f57784a, arrayList, (C38875b) obj);
            }
        });
    }

    /* renamed from: W4 */
    public final void m62393W4() {
        MediaProjectionManager mediaProjectionManager;
        if (this.f57630a == 0 && this.f57631b == null && (mediaProjectionManager = (MediaProjectionManager) getApplicationContext().getSystemService("media_projection")) != null) {
            startActivityForResult(mediaProjectionManager.createScreenCaptureIntent(), 1002);
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62390T4(StudentShowActivity studentShowActivity, DialogInterface dialogInterface, int i11) {
        studentShowActivity.getClass();
        studentShowActivity.startActivity(C33328b.m135102b(studentShowActivity));
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62391U4(StudentShowActivity studentShowActivity, List list, C38875b c38875b) {
        studentShowActivity.getClass();
        list.add(Boolean.valueOf(c38875b.f141759b));
        if (list.size() == 2) {
            if (((Boolean) list.get(0)).booleanValue() && ((Boolean) list.get(1)).booleanValue()) {
                if (studentShowActivity.f57630a == 0 && studentShowActivity.f57631b == null) {
                    studentShowActivity.m62393W4();
                }
            } else {
                if ("android.permission.RECORD_AUDIO".equals(c38875b.f141758a)) {
                    C6518a.m23605j(studentShowActivity, C8207R.string.public_permission_record_audio).m23623s();
                }
                if ("android.permission.CAMERA".equals(c38875b.f141758a)) {
                    C6518a.m23605j(studentShowActivity, C8207R.string.public_permission_camera).m23623s();
                }
            }
            list.clear();
        }
    }

    private void init() {
        this.f57632c = (PushParams) getIntent().getParcelableExtra("push_params");
    }

    /* renamed from: a5 */
    public final void m62394a5() {
        if (C33328b.m135101a(this)) {
            C16096a2.m62402c(this).m62407h(this, this.f57631b, this.f57630a, this.f57632c);
        } else {
            new AlertDialog.Builder(this).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.v1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    StudentShowActivity.m62390T4(this.f57788a, dialogInterface, i11);
                }
            }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
        }
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1002) {
            if (resultCode == -1) {
                this.f57630a = resultCode;
                this.f57631b = data;
                m62394a5();
            } else {
                this.f57630a = -1;
                this.f57631b = null;
                finish();
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_launch_live);
        C8121c.m31110c(this).m31129n(false);
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f57631b = null;
        this.f57630a = 0;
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
        m62392X4();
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
