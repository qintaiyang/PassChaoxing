package com.chaoxing.mobile.live;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ga.C33328b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OpenLiveActivity extends BaseActivity {
    /* renamed from: T4 */
    public static /* synthetic */ void m64502T4(OpenLiveActivity openLiveActivity, View view) {
        openLiveActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        openLiveActivity.finish();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m64504W4(OpenLiveActivity openLiveActivity, DialogInterface dialogInterface, int i11) {
        openLiveActivity.getClass();
        openLiveActivity.startActivity(C33328b.m135102b(openLiveActivity));
        openLiveActivity.finish();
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
        setContentView(C8207R.layout.activity_open_live);
        C8121c.m31110c(this).m31129n(false);
        findViewById(C8207R.id.root).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.live.v3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OpenLiveActivity.m64502T4(this.f59524a, view);
            }
        });
        new AlertDialog.Builder(this).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.w3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                OpenLiveActivity.m64504W4(this.f59595a, dialogInterface, i11);
            }
        }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.live.x3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f59612a.finish();
            }
        }).setCancelable(false).show();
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
