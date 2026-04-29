package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0165e;
import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity;
import com.chaoxing.mobile.note.p238ui.NoteHeJiInfoListSearchFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiInfoSearchActivity extends SwipeBackSearchForChoiceModelActivity implements NoteHeJiInfoListSearchFragment.InterfaceC17970l {

    /* renamed from: r */
    public NoteHeJiInfoListSearchFragment f64704r;

    /* renamed from: s */
    public boolean f64705s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoSearchActivity$a */
    public class ViewOnClickListenerC17972a implements View.OnClickListener {
        public ViewOnClickListenerC17972a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteHeJiInfoSearchActivity.this.m70441l5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity
    /* renamed from: b5 */
    public InterfaceC0165e mo31736b5() {
        NoteHeJiInfoListSearchFragment noteHeJiInfoListSearchFragment = new NoteHeJiInfoListSearchFragment();
        this.f64704r = noteHeJiInfoListSearchFragment;
        noteHeJiInfoListSearchFragment.m70406Da(this);
        return this.f64704r;
    }

    @Override // com.chaoxing.mobile.note.p238ui.NoteHeJiInfoListSearchFragment.InterfaceC17970l
    /* renamed from: e */
    public void mo70436e(boolean has) {
        this.f64705s = has;
        NoteHeJiInfoListSearchFragment noteHeJiInfoListSearchFragment = this.f64704r;
        if (noteHeJiInfoListSearchFragment == null || noteHeJiInfoListSearchFragment.m70421ka()) {
            return;
        }
        if (has) {
            this.f27064e.setVisibility(0);
        } else {
            this.f27064e.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.app.SwipeBackSearchForChoiceModelActivity, com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        NoteHeJiInfoListSearchFragment noteHeJiInfoListSearchFragment = this.f64704r;
        if (noteHeJiInfoListSearchFragment != null && !noteHeJiInfoListSearchFragment.m70418ba().isEmpty()) {
            Intent intent = new Intent();
            intent.putExtra("cooperateCids", this.f64704r.m70418ba());
            setResult(-1, intent);
        }
        super.finish();
    }

    /* renamed from: l5 */
    public final void m70441l5() {
        NoteHeJiInfoListSearchFragment noteHeJiInfoListSearchFragment = this.f64704r;
        if (noteHeJiInfoListSearchFragment != null) {
            noteHeJiInfoListSearchFragment.m70404Aa(true);
            this.f27064e.setVisibility(8);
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
        m31740g5(true);
        super.onCreate(savedInstanceState);
        this.f27064e.setVisibility(8);
        this.f27064e.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        this.f27064e.setText(C8207R.string.pcenter_notes_my_reorder);
        this.f27064e.setOnClickListener(new ViewOnClickListenerC17972a());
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

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
        super.setStatusBarColor();
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), getResources().getColor(R.color.transparent), false);
        } else {
            C8163b.m31317j(getWindow(), getResources().getColor(R.color.transparent), false);
        }
    }
}
