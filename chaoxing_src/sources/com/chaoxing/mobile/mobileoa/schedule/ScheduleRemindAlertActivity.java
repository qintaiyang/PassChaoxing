package com.chaoxing.mobile.mobileoa.schedule;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleRemindAlertActivity extends BaseActivity {

    /* renamed from: a */
    public ScheduleInfo f61614a;

    /* renamed from: b */
    public MediaPlayer f61615b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleRemindAlertActivity$a */
    public class DialogInterfaceOnClickListenerC17242a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17242a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleRemindAlertActivity$b */
    public class DialogInterfaceOnClickListenerC17243b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ScheduleInfo f61617a;

        public DialogInterfaceOnClickListenerC17243b(final ScheduleInfo val$info) {
            this.f61617a = val$info;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f61617a.setDonestate(1);
            C17266r.m66897e(ScheduleRemindAlertActivity.this).m66905i(this.f61617a);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleRemindAlertActivity$c */
    public class ViewOnClickListenerC17244c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ScheduleInfo f61619a;

        /* renamed from: b */
        public final /* synthetic */ CustomerDialog f61620b;

        public ViewOnClickListenerC17244c(final ScheduleInfo val$info, final CustomerDialog val$dialog) {
            this.f61619a = val$info;
            this.f61620b = val$dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f61619a != null) {
                Intent intent = new Intent(ScheduleRemindAlertActivity.this, (Class<?>) ScheduleDetailActivity.class);
                intent.putExtra("scheduleID", this.f61619a.getCid());
                ScheduleRemindAlertActivity.this.startActivity(intent);
            }
            this.f61620b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleRemindAlertActivity$d */
    public class DialogInterfaceOnDismissListenerC17245d implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC17245d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            ScheduleRemindAlertActivity.this.finish();
        }
    }

    /* renamed from: T4 */
    public void m66764T4(Context context, ScheduleInfo info) {
        CustomerDialog customerDialog = new CustomerDialog(context);
        customerDialog.m24879v("待办事项");
        customerDialog.m24858C(info.getTitle());
        customerDialog.setCancelable(false);
        customerDialog.m24864I(EditorForHtmlFragment.f41743O1, new DialogInterfaceOnClickListenerC17242a());
        customerDialog.m24869N("标记完成", new DialogInterfaceOnClickListenerC17243b(info)).show();
        customerDialog.m24876r().setOnClickListener(new ViewOnClickListenerC17244c(info, customerDialog));
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC17245d());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IllegalStateException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        ScheduleInfo scheduleInfo = (ScheduleInfo) getIntent().getParcelableExtra("scheduleInfo");
        this.f61614a = scheduleInfo;
        if (scheduleInfo != null) {
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this, C8207R.raw.schedule_remind_ring);
            this.f61615b = mediaPlayerCreate;
            mediaPlayerCreate.start();
            m66764T4(this, this.f61614a);
        } else {
            finish();
        }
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
    public void onStop() throws IllegalStateException {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        MediaPlayer mediaPlayer = this.f61615b;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.f61615b.stop();
        }
    }
}
