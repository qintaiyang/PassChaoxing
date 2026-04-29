package com.chaoxing.mobile.fanya.p229ui.task;

import am.C0164d;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchActivity;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.ClassTaskFragment;
import com.chaoxing.mobile.fanya.p229ui.task.ClassTaskSearchActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class ClassTaskSearchActivity extends BaseSearchActivity {

    /* renamed from: q */
    @Nullable
    public ClassTaskFragment f45290q;

    /* renamed from: t5 */
    public static final void m50847t5(ClassTaskSearchActivity classTaskSearchActivity) {
        C8162a.m31305e(classTaskSearchActivity.f26994e);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    @Nullable
    /* renamed from: e5 */
    public Fragment mo26016e5() {
        if (this.f45290q == null) {
            this.f45290q = ClassTaskFragment.m49091va(new Bundle());
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
                extras.putInt("from", ClassTaskFragment.f43399c0);
            }
            Object objM47320c = C12265d.m47318b().m47320c("clazz");
            Object objM47320c2 = C12265d.m47318b().m47320c("course");
            if (objM47320c != null) {
                ClassTaskFragment classTaskFragment = this.f45290q;
                C35645f0.m144273m(classTaskFragment);
                classTaskFragment.m49125yb((Clazz) objM47320c);
            }
            if (objM47320c2 != null) {
                ClassTaskFragment classTaskFragment2 = this.f45290q;
                C35645f0.m144273m(classTaskFragment2);
                classTaskFragment2.m49126zb((Course) objM47320c2);
            }
            ClassTaskFragment classTaskFragment3 = this.f45290q;
            C35645f0.m144273m(classTaskFragment3);
            classTaskFragment3.setArguments(extras);
        }
        return this.f45290q;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity
    /* renamed from: g5 */
    public void mo26017g5(@Nullable String str) {
        ClassTaskFragment classTaskFragment = this.f45290q;
        if (classTaskFragment != null) {
            C35645f0.m144273m(classTaskFragment);
            if (classTaskFragment.isAdded()) {
                ClassTaskFragment classTaskFragment2 = this.f45290q;
                C35645f0.m144273m(classTaskFragment2);
                classTaskFragment2.m49107Gb(str);
            }
        }
    }

    /* renamed from: s5 */
    public static final void m50846s5(ClassTaskSearchActivity classTaskSearchActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        classTaskSearchActivity.m31672h5();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        this.f26990a = getIntent().getIntExtra(C0164d.f693a, 46);
        super.onCreate(bundle);
        this.f26994e.setHint(getString(C8207R.string.search_clazz));
        this.f26994e.setTextColor(Color.parseColor("#333333"));
        this.f26996g.setOnClickListener(new View.OnClickListener() { // from class: ph.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClassTaskSearchActivity.m50846s5(this.f141967a, view);
            }
        });
        this.f26996g.setVisibility(8);
        this.f27002m.m31722u9(true);
        this.f26994e.requestFocus();
        this.f26994e.postDelayed(new Runnable() { // from class: ph.b
            @Override // java.lang.Runnable
            public final void run() {
                ClassTaskSearchActivity.m50847t5(this.f141968a);
            }
        }, 100L);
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
