package com.chaoxing.mobile.main.home.p233ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.p222ui.ContentCenterResourceActivity;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyLibrary extends MyApps {
    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity, com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(MyLibrary.class, this, savedInstanceState, 52);
    }

    /* renamed from: C5 */
    public final int[] m65823C5() {
        int count = this.f60421e.getCount();
        int[] iArr = new int[count];
        for (int i11 = 0; i11 < count; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: c5 */
    public String mo65795c5() {
        return getString(C8207R.string.app_cataid_library);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: i5 */
    public void mo65797i5() {
        Intent intent = new Intent(this, (Class<?>) ContentCenterResourceActivity.class);
        intent.putExtra("url", C21883s.m87293v7(this, mo65795c5()));
        intent.putExtra("title", "应用市场");
        intent.putExtra("resType", 15);
        intent.putExtra("isCata", 0);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, com.fanzhou.p295ui.RightFlingFinishActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    public void injectViews() {
        super.injectViews();
        this.f60432p.setText("图书馆");
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MyApps, com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: v5 */
    public int[] mo65802v5() {
        return m65823C5();
    }
}
