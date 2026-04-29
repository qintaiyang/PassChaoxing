package com.chaoxing.mobile.resource.p246ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.search.p249ui.BaseSearchActivity;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SearchHisSubscripeActivity extends BaseSearchActivity {

    /* renamed from: o */
    public String f79160o;

    /* renamed from: p */
    public String f79161p;

    /* renamed from: q */
    public SearchHisSubscripeFragment f79162q;

    /* renamed from: r */
    public String f79163r;

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(SearchHisSubscripeActivity.class, this, savedInstanceState, 98);
    }

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity, com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (this.f79162q != null) {
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putSerializable("dataChange", Boolean.valueOf(this.f79162q.m84968v9()));
            intent.putExtra("args", bundle);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // com.chaoxing.mobile.search.p249ui.BaseSearchActivity
    /* renamed from: n5 */
    public void mo37420n5(String kw2) {
        if (this.f79162q == null) {
            Bundle bundle = new Bundle();
            bundle.putString("uid", this.f79160o);
            bundle.putString("puid", this.f79161p);
            this.f79162q = SearchHisSubscripeFragment.m84965t9(bundle);
        }
        if (C26117w.m106867s(kw2)) {
            if (!this.f80849g.isAdded()) {
                getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment_search, this.f80849g);
            }
        } else if (!this.f79162q.isAdded()) {
            this.f79162q.m84967s9();
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment_search, this.f79162q).commit();
        }
        this.f79162q.m84970x9(kw2);
        this.f79162q.m84969w9();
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
