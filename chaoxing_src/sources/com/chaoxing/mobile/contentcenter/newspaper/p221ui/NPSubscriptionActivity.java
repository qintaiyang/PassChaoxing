package com.chaoxing.mobile.contentcenter.newspaper.p221ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.newspaper.p221ui.NPExpandableListFragmentActivity;
import com.chaoxing.mobile.contentcenter.p222ui.ContentSearchActivity;
import com.chaoxing.mobile.coverFlow.CoverFlowFragment;
import com.chaoxing.mobile.coverFlow.NpCoverFlowFragment;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentActivity;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26112r;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NPSubscriptionActivity extends DefaultFragmentActivity implements View.OnClickListener, CoverFlowFragment.InterfaceC12022c {
    /* renamed from: T4 */
    private void m43982T4() {
        findViewById(C8207R.id.btnBack).setOnClickListener(this);
        findViewById(C8207R.id.btnSearch).setVisibility(0);
        findViewById(C8207R.id.btnSearch).setOnClickListener(this);
        ((TextView) findViewById(C8207R.id.title)).setText(C25727R.string.newspaper);
    }

    @Override // com.chaoxing.mobile.coverFlow.CoverFlowFragment.InterfaceC12022c
    /* renamed from: X1 */
    public void mo43985X1(Object obj) {
        if (obj instanceof RssChannelInfo) {
            Intent intent = new Intent(this, (Class<?>) RssChannelContentActivity.class);
            intent.putExtra("channelInfo", (RssChannelInfo) obj);
            startActivity(intent);
            C26112r.m106722I0(this);
        }
    }

    /* renamed from: Q4 */
    public final void m43983Q4() {
        getSupportFragmentManager().beginTransaction().add(C8207R.id.frangment_npcoverflow, NpCoverFlowFragment.m46351p9()).commit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnBack) {
            finish();
        } else if (v11.getId() == C8207R.id.btnSearch) {
            Intent intent = new Intent(this, (Class<?>) ContentSearchActivity.class);
            intent.putExtra("channel", 8);
            startActivity(intent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.np_sub_layout);
        m43982T4();
        m43983Q4();
        NPExpandableListFragmentActivity.NPExpandableListFragment nPExpandableListFragment = new NPExpandableListFragmentActivity.NPExpandableListFragment();
        Bundle bundle = new Bundle();
        bundle.putString(NPExpandableListFragmentActivity.f39115f, C21883s.m86753K7(2));
        nPExpandableListFragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fragmentPro, nPExpandableListFragment).commit();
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
    /* renamed from: T */
    public void mo43984T() {
    }
}
