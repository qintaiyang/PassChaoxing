package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0165e;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.Button;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity;
import com.chaoxing.mobile.note.p238ui.NoteHeJiListFragment;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ne.InterfaceC37917m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHejiSearchActivity extends SwipeBackSearchForChoiceModelActivity implements InterfaceC37917m, NoteHeJiListFragment.InterfaceC17998v {

    /* renamed from: r */
    public NoteHeJiListFragment f64837r;

    /* renamed from: s */
    public boolean f64838s;

    @Override // ne.InterfaceC37917m
    /* renamed from: e4 */
    public boolean mo60523e4() {
        return true;
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(NoteHejiSearchActivity.class, this, savedInstanceState, 71);
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: b5 */
    public InterfaceC0165e mo31736b5() {
        NoteHeJiListFragment noteHeJiListFragment = new NoteHeJiListFragment();
        this.f64837r = noteHeJiListFragment;
        noteHeJiListFragment.m70527la(this);
        return this.f64837r;
    }

    @Override // com.chaoxing.mobile.note.p238ui.NoteHeJiListFragment.InterfaceC17998v
    /* renamed from: e */
    public void mo70540e(boolean has) {
        this.f64838s = has;
        NoteHeJiListFragment noteHeJiListFragment = this.f64837r;
        if (noteHeJiListFragment == null || noteHeJiListFragment.m70525Z9() || this.f27074o.booleanValue()) {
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
        Button button;
        NoteHeJiListFragment noteHeJiListFragment = this.f64837r;
        if ((noteHeJiListFragment == null || !noteHeJiListFragment.m70525Z9()) && (button = this.f27064e) != null) {
            if (selCount == 0) {
                button.setTextColor(Color.parseColor("#999999"));
                this.f27064e.setText(getString(C8207R.string.comment_done));
                this.f27064e.setClickable(false);
            } else {
                button.setTextColor(Color.parseColor("#0099ff"));
                this.f27064e.setText(getString(C8207R.string.comment_done));
                this.f27064e.setClickable(true);
            }
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        NoteHeJiListFragment noteHeJiListFragment = this.f64837r;
        if (noteHeJiListFragment != null && noteHeJiListFragment.m70525Z9() && this.f64838s) {
            this.f64837r.m70526ja(false);
            this.f27064e.setVisibility(0);
        } else {
            if (this.f64837r != null && this.f27074o.booleanValue()) {
                this.f64837r.m70517J9();
            }
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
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
