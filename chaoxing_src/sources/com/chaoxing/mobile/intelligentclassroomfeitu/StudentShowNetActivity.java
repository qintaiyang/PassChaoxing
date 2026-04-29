package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import si.C40058d;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StudentShowNetActivity extends BaseActivity {
    /* renamed from: U4 */
    private void m62667U4() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24878u(C8207R.string.common_dialog_title);
        customerDialog.m24883z(C8207R.string.ic_network_teacher_not_same);
        customerDialog.setCancelable(false);
        customerDialog.m24869N(C7649b.f24733I, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.g2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                StudentShowNetActivity.m62666T4(this.f58273a, dialogInterface, i11);
            }
        });
        customerDialog.show();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m62666T4(StudentShowNetActivity studentShowNetActivity, DialogInterface dialogInterface, int i11) {
        studentShowNetActivity.getClass();
        dialogInterface.dismiss();
        C41515b.m167933g().m167958Y();
        C16221b0.m62769b(studentShowNetActivity).m62771d();
        EventBus.getDefault().post(new C40058d(true));
        studentShowNetActivity.finish();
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
        setContentView(C8207R.layout.activity_feitu_blank);
        C8121c.m31110c(this).m31129n(false);
        m62667U4();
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
