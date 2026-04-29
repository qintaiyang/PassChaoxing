package com.chaoxing.mobile.group.topic;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.SmileFragment;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1122yh.C41637d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelectSmailAndTransBgActivity extends BaseActivity {

    /* renamed from: a */
    public SmileFragment f49519a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.SelectSmailAndTransBgActivity$a */
    public class C14334a extends C41637d {
        public C14334a() {
        }

        @Override // p1122yh.C41637d, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: N3 */
        public void mo29768N3(SmileUtils.C10002a smileData) {
            SelectSmailAndTransBgActivity.this.m55429U4(smileData.f33456b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.SelectSmailAndTransBgActivity$b */
    public class ViewOnClickListenerC14335b implements View.OnClickListener {
        public ViewOnClickListenerC14335b() {
        }

        public /* synthetic */ ViewOnClickListenerC14335b(SelectSmailAndTransBgActivity selectSmailAndTransBgActivity, C14334a c14334a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.tvBack || id2 == C8207R.id.mainContainer) {
                SelectSmailAndTransBgActivity.this.onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
    }

    /* renamed from: W4 */
    private void m55428W4() {
        Bundle bundle = new Bundle();
        bundle.putInt(SmileFragment.f32877k, 1);
        SmileFragment smileFragmentM37890n9 = SmileFragment.m37890n9(bundle);
        this.f49519a = smileFragmentM37890n9;
        smileFragmentM37890n9.m37896q9(new C14334a());
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.rlContainer, this.f49519a).commit();
    }

    /* renamed from: U4 */
    public final void m55429U4(int resId) {
        Intent intent = new Intent();
        intent.putExtra("rid", resId);
        setResult(-1, intent);
        finish();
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
        setContentView(C8207R.layout.activity_select_smail_and_transbg);
        C14334a c14334a = null;
        findViewById(C8207R.id.tvBack).setOnClickListener(new ViewOnClickListenerC14335b(this, c14334a));
        findViewById(C8207R.id.mainContainer).setOnClickListener(new ViewOnClickListenerC14335b(this, c14334a));
        m55428W4();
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
