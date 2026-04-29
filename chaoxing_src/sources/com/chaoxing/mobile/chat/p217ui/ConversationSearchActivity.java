package com.chaoxing.mobile.chat.p217ui;

import am.C0164d;
import am.InterfaceC0165e;
import am.InterfaceC0166f;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationSearchActivity extends SwipeBackSearchForChoiceModelActivity {

    /* renamed from: r */
    public String f31530r;

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(ConversationSearchActivity.class, this, savedInstanceState, 13);
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: X4 */
    public String mo31735X4() {
        return !TextUtils.isEmpty(this.f31530r) ? this.f31530r : m36287j5(this.f27060a);
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: b5 */
    public InterfaceC0165e mo31736b5() {
        return this.f27060a == 60 ? new ConversationListFragment() : new ConversationSearchFragment();
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: e5 */
    public void mo31738e5(String keyword) {
        InterfaceC0165e interfaceC0165e = this.f27071l;
        if (interfaceC0165e instanceof InterfaceC0166f) {
            ((InterfaceC0166f) interfaceC0165e).mo928I1(keyword.trim(), this.f27060a);
        } else if (interfaceC0165e != null) {
            interfaceC0165e.mo925N8(keyword.trim());
        }
    }

    /* renamed from: j5 */
    public final String m36287j5(int range) {
        return range == 61 ? getString(C8207R.string.pcenter_contents_contants) : range == 62 ? getString(C8207R.string.pcenter_wechat_groupchatname) : range == 63 ? getString(C8207R.string.message_chat_history) : range == 64 ? getString(C8207R.string.in_box) : getString(C8207R.string.comment_serarch);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m36288l5() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f27060a = intent.getIntExtra(C0164d.f693a, 60);
            this.f31530r = intent.getStringExtra(C0164d.f695b);
        }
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
