package com.chaoxing.mobile.office;

import android.content.Context;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.RemindInfo;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ReminderDialogActivity extends BaseActivity {

    /* renamed from: a */
    public MediaPlayer f72913a;

    /* renamed from: c5 */
    public final void m78216c5() throws IllegalStateException {
        try {
            MediaPlayer mediaPlayer = this.f72913a;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                return;
            }
            this.f72913a.stop();
            this.f72913a.release();
            this.f72913a = null;
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(ReminderDialogActivity.class.getSimpleName(), (String) null, e11);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(ReminderDialogActivity.class, this, savedInstanceState, 88);
    }

    /* renamed from: b5 */
    public final void m78215b5() throws IllegalStateException {
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(this, C8207R.raw.schedule_remind_ring);
        this.f72913a = mediaPlayerCreate;
        mediaPlayerCreate.start();
    }

    /* renamed from: e5 */
    public void m78217e5(Context context, RemindInfo info) {
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24858C(info.getTitle());
        customerDialog.setCancelable(false);
        customerDialog.m24864I(getResources().getString(C8207R.string.pcenter_contents_cancel), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.c2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                dialogInterface.dismiss();
            }
        });
        customerDialog.m24869N(getResources().getString(C8207R.string.go_to_punch_card), new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.office.d2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                ReminderDialogActivity.m78212W4(this.f73563a, dialogInterface, i11);
            }
        }).show();
        customerDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.chaoxing.mobile.office.e2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) throws IllegalStateException {
                ReminderDialogActivity.m78210T4(this.f73574a, dialogInterface);
            }
        });
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m78210T4(ReminderDialogActivity reminderDialogActivity, DialogInterface dialogInterface) throws IllegalStateException {
        reminderDialogActivity.m78216c5();
        reminderDialogActivity.finish();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m78212W4(ReminderDialogActivity reminderDialogActivity, DialogInterface dialogInterface, int i11) {
        reminderDialogActivity.getClass();
        dialogInterface.dismiss();
        reminderDialogActivity.m78214a5();
    }

    /* renamed from: a5 */
    public final void m78214a5() {
        C20077a2.m79224L(m78213X4());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IllegalStateException {
        super.onDestroy();
        m78216c5();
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

    /* renamed from: X4 */
    private Context m78213X4() {
        return this;
    }
}
