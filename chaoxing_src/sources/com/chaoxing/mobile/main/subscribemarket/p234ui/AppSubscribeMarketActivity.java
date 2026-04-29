package com.chaoxing.mobile.main.subscribemarket.p234ui;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.coverFlow.CoverFlowFragment;
import com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketActivity;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AppSubscribeMarketActivity extends SubscribeMarketActivity implements CoverFlowFragment.InterfaceC12022c {

    /* renamed from: h */
    public String f60483h;

    /* renamed from: i */
    public Context f60484i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.AppSubscribeMarketActivity$a */
    public class C16988a extends SubscribeMarketActivity.AbstractPagerAdapter<ContentCenterResourceFragment> {

        /* renamed from: e */
        public ArrayList<ContentCenterResourceFragment> f60485e;

        public C16988a(FragmentManager fm2) {
            super(fm2);
            this.f60485e = new ArrayList<>();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            ContentCenterResourceFragment contentCenterResourceFragment = new ContentCenterResourceFragment();
            Bundle bundle = new Bundle();
            bundle.putString("url", C21883s.m87293v7(AppSubscribeMarketActivity.this.f60484i, AppSubscribeMarketActivity.this.f60483h));
            bundle.putInt("resType", 15);
            bundle.putInt("isCata", 0);
            contentCenterResourceFragment.setArguments(bundle);
            this.f60485e.add(0, contentCenterResourceFragment);
            return contentCenterResourceFragment;
        }
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        JniLib.m107279cV(AppSubscribeMarketActivity.class, this, bundle, 57);
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketActivity
    /* renamed from: T4 */
    public SubscribeMarketActivity.AbstractPagerAdapter<?> mo65865T4(FragmentManager fm2) {
        return new C16988a(fm2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketActivity
    public void injectViews() {
        super.injectViews();
        this.f60484i = this;
        this.f60483h = getString(C8207R.string.app_cataid_app);
        this.f60593a.setText("应用市场");
        this.f60598f.setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment.InterfaceC12022c
    /* renamed from: X1 */
    public void mo43985X1(Object obj) {
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment.InterfaceC12022c
    /* renamed from: T */
    public void mo43984T() {
    }
}
