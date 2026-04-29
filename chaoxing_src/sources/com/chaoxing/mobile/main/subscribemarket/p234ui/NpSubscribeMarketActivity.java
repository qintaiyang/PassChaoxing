package com.chaoxing.mobile.main.subscribemarket.p234ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.contentcenter.newspaper.p221ui.NPExpandableListFragmentActivity;
import com.chaoxing.mobile.coverFlow.CoverFlowFragment;
import com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketActivity;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NpSubscribeMarketActivity extends SubscribeMarketActivity implements CoverFlowFragment.InterfaceC12022c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.NpSubscribeMarketActivity$a */
    public class C17001a extends SubscribeMarketActivity.AbstractPagerAdapter<Objects> {
        public C17001a(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            NPExpandableListFragmentActivity.NPExpandableListFragment nPExpandableListFragment = new NPExpandableListFragmentActivity.NPExpandableListFragment();
            Bundle bundle = new Bundle();
            bundle.putString(NPExpandableListFragmentActivity.f39115f, C21883s.m86753K7(2));
            nPExpandableListFragment.setArguments(bundle);
            return nPExpandableListFragment;
        }
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(NpSubscribeMarketActivity.class, this, savedInstanceState, 58);
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketActivity
    /* renamed from: T4 */
    public SubscribeMarketActivity.AbstractPagerAdapter<?> mo65865T4(FragmentManager fm2) {
        return new C17001a(fm2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.main.subscribemarket.p234ui.SubscribeMarketActivity
    public void injectViews() {
        super.injectViews();
        this.f60593a.setText("报纸市场");
        this.f60598f.setVisibility(8);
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
