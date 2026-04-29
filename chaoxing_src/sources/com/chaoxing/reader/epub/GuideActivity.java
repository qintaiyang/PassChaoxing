package com.chaoxing.reader.epub;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.util.C23896u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GuideActivity extends AppCompatActivity {

    /* renamed from: a */
    public LinearLayout f87836a;

    /* renamed from: b */
    public LinearLayout f87837b;

    /* renamed from: T4 */
    private void m95328T4() {
        this.f87836a = (LinearLayout) findViewById(C23502R.id.topMarkContainer);
        LinearLayout linearLayout = (LinearLayout) findViewById(C23502R.id.menuContainer);
        this.f87837b = linearLayout;
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.reader.epub.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuideActivity.m95327Q4(this.f88136a, view);
            }
        });
        this.f87836a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.reader.epub.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuideActivity.m95326O4(this.f88144a, view);
            }
        });
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m95326O4(GuideActivity guideActivity, View view) {
        guideActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C23896u.m97242b(guideActivity);
        guideActivity.onBackPressed();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m95327Q4(GuideActivity guideActivity, View view) {
        guideActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        guideActivity.f87837b.setVisibility(8);
        guideActivity.f87836a.setVisibility(0);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C23502R.layout.lib_reader_activity_guide);
        m95328T4();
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
