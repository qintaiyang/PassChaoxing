package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0165e;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ne.InterfaceC37917m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteSearchActivity extends SwipeBackSearchForChoiceModelActivity implements NoteListResultFragment.InterfaceC18052i1, InterfaceC37917m {

    /* renamed from: r */
    public NoteListResultFragment f65199r;

    /* renamed from: s */
    public boolean f65200s;

    /* renamed from: t */
    public String f65201t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteSearchActivity$a */
    public class ViewOnClickListenerC18122a implements View.OnClickListener {
        public ViewOnClickListenerC18122a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteSearchActivity.this.m70966l5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // ne.InterfaceC37917m
    /* renamed from: e4 */
    public boolean mo60523e4() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m70966l5() {
        NoteListResultFragment noteListResultFragment = this.f65199r;
        if (noteListResultFragment != null) {
            noteListResultFragment.m70812lb(true);
            this.f27064e.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: b5 */
    public InterfaceC0165e mo31736b5() {
        this.f65199r = new NoteListResultFragment();
        if (!TextUtils.isEmpty(this.f65201t)) {
            this.f65199r.m70815nb(this.f65201t);
            this.f65201t = "";
        }
        this.f65199r.m70818pb(this);
        return this.f65199r;
    }

    @Override // com.chaoxing.mobile.note.p238ui.NoteListResultFragment.InterfaceC18052i1
    /* renamed from: e */
    public void mo70839e(boolean has) {
        this.f65200s = has;
        NoteListResultFragment noteListResultFragment = this.f65199r;
        if (noteListResultFragment == null || noteListResultFragment.m70798Oa() || this.f27074o.booleanValue()) {
            return;
        }
        if (has) {
            this.f27064e.setVisibility(0);
        } else {
            this.f27064e.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, am.InterfaceC0162b
    /* renamed from: k4 */
    public void mo913k4(int selCount) {
        NoteListResultFragment noteListResultFragment = this.f65199r;
        if (noteListResultFragment == null || !noteListResultFragment.m70798Oa()) {
            super.mo913k4(selCount);
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        NoteListResultFragment noteListResultFragment = this.f65199r;
        if (noteListResultFragment != null && noteListResultFragment.m70798Oa() && this.f65200s) {
            this.f65199r.m70812lb(false);
            this.f27064e.setVisibility(0);
        } else {
            if (this.f65199r != null && this.f27074o.booleanValue()) {
                this.f65199r.m70808ja();
            }
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        this.f27060a = 5;
        m31740g5(true);
        this.f65201t = getIntent().getStringExtra("keyword");
        super.onCreate(savedInstanceState);
        if (!this.f27074o.booleanValue()) {
            this.f27064e.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f27064e.setText(C8207R.string.pcenter_notes_my_reorder);
            this.f27064e.setOnClickListener(new ViewOnClickListenerC18122a());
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
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
