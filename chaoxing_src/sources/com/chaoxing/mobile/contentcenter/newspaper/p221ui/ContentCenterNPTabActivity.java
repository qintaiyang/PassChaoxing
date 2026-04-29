package com.chaoxing.mobile.contentcenter.newspaper.p221ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.PagerTitleStrip;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.contentcenter.newspaper.p221ui.NPCommonListFragmentActivity;
import com.chaoxing.mobile.contentcenter.newspaper.p221ui.NPExpandableListFragmentActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ContentCenterNPTabActivity extends DefaultFragmentActivity implements View.OnClickListener {

    /* renamed from: a */
    public final String f39075a = "热门";

    /* renamed from: b */
    public final String f39076b = "全部";

    /* renamed from: c */
    public final String f39077c = "地区";

    /* renamed from: d */
    public ViewPager f39078d;

    /* renamed from: e */
    public NPTabsAdapter f39079e;

    /* renamed from: f */
    public PagerTitleStrip f39080f;

    /* renamed from: g */
    public Context f39081g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.ContentCenterNPTabActivity$a */
    public class RunnableC11449a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11449a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentCenterNPTabActivity.this.f39080f.setBackgroundResource(C8207R.drawable.tab_indicator_holo);
            for (int i11 = 0; i11 < ContentCenterNPTabActivity.this.f39080f.getChildCount(); i11++) {
                TextView textView = (TextView) ContentCenterNPTabActivity.this.f39080f.getChildAt(i11);
                if (i11 == 1) {
                    textView.setWidth(C6515e.m23596a(ContentCenterNPTabActivity.this).getWidth() / 2);
                    textView.setSelected(true);
                    textView.setBackgroundResource(C8207R.drawable.tab_indicator_holo);
                }
                textView.setGravity(17);
                textView.setTextSize(16.0f);
                textView.setTextColor(Color.parseColor("#0488BE"));
                int iM23592a = (int) C6514d.m23592a(ContentCenterNPTabActivity.this, 10.0f);
                textView.setPadding(iM23592a, iM23592a, iM23592a, iM23592a + 5);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: T4 */
    public final void m43959T4() {
        Bundle bundle = new Bundle();
        bundle.putString(NPExpandableListFragmentActivity.f39115f, C8510b0.f27900V);
        this.f39079e.m43986c(NPCommonListFragmentActivity.NPCommonListFragment.class, bundle, "全部");
    }

    /* renamed from: U4 */
    public final void m43960U4() {
        Bundle bundle = new Bundle();
        bundle.putString(NPExpandableListFragmentActivity.f39115f, C8510b0.f27902W);
        this.f39079e.m43986c(NPCommonListFragmentActivity.NPCommonListFragment.class, bundle, "热门");
    }

    /* renamed from: W4 */
    public final void m43961W4() {
        Bundle bundle = new Bundle();
        bundle.putString(NPExpandableListFragmentActivity.f39115f, C21883s.m86753K7(2));
        this.f39079e.m43986c(NPExpandableListFragmentActivity.NPExpandableListFragment.class, bundle, "地区");
    }

    /* renamed from: X4 */
    public final void m43962X4() {
        this.f39078d.post(new RunnableC11449a());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        finish();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f39081g = this;
        setContentView(C8207R.layout.content_center_fragment_tabs);
        findViewById(C8207R.id.btnDone).setOnClickListener(this);
        this.f39080f = (PagerTitleStrip) findViewById(C8207R.id.pagerTitle);
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(C25727R.string.newspaper);
        this.f39078d = (ViewPager) findViewById(C8207R.id.pager);
        m43962X4();
        NPTabsAdapter nPTabsAdapter = new NPTabsAdapter(this);
        this.f39079e = nPTabsAdapter;
        this.f39078d.setAdapter(nPTabsAdapter);
        m43959T4();
        m43961W4();
        m43960U4();
        this.f39078d.setCurrentItem(NPTabsAdapter.f39131c / 2);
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
}
