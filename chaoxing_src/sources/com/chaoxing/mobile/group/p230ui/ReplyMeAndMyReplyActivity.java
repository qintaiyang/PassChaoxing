package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.NewMyReplyListFragment;
import com.chaoxing.mobile.group.NewReplyMeListFragment;
import com.chaoxing.mobile.group.p230ui.C15879h2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplyMeAndMyReplyActivity extends BaseActivity {

    /* renamed from: i */
    public static final String f53491i = "replyme";

    /* renamed from: j */
    public static final String f53492j = "myreply";

    /* renamed from: a */
    public NewReplyMeListFragment f53493a;

    /* renamed from: b */
    public NewMyReplyListFragment f53494b;

    /* renamed from: c */
    public TextView f53495c;

    /* renamed from: d */
    public Button f53496d;

    /* renamed from: e */
    public C15879h2 f53497e;

    /* renamed from: g */
    public CToolbar f53499g;

    /* renamed from: f */
    public boolean f53498f = true;

    /* renamed from: h */
    public C15879h2.e f53500h = new C15299b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReplyMeAndMyReplyActivity$a */
    public class C15298a implements CToolbar.InterfaceC8173c {
        public C15298a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == ReplyMeAndMyReplyActivity.this.f53499g.getLeftAction()) {
                ReplyMeAndMyReplyActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ReplyMeAndMyReplyActivity$b */
    public class C15299b implements C15879h2.e {
        public C15299b() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15879h2.e
        /* renamed from: a */
        public void mo52331a() {
            ReplyMeAndMyReplyActivity.this.f53495c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15879h2.e
        /* renamed from: b */
        public void mo52332b() {
            ReplyMeAndMyReplyActivity.this.m59103a5();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15879h2.e
        /* renamed from: c */
        public void mo52333c() {
            ReplyMeAndMyReplyActivity.this.m59104b5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.ReplyMeAndMyReplyActivity$c */
    public class ViewOnClickListenerC15300c implements View.OnClickListener {
        public ViewOnClickListenerC15300c() {
        }

        public /* synthetic */ ViewOnClickListenerC15300c(ReplyMeAndMyReplyActivity replyMeAndMyReplyActivity, C15298a c15298a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.titleBar) {
                if (ReplyMeAndMyReplyActivity.this.f53497e.m61286d()) {
                    ReplyMeAndMyReplyActivity.this.f53497e.m61285c();
                    ReplyMeAndMyReplyActivity.this.f53495c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
                }
            } else if (v11 == ReplyMeAndMyReplyActivity.this.f53499g.getTitleView()) {
                ReplyMeAndMyReplyActivity.this.m59106g5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: a5 */
    public void m59103a5() {
        this.f53498f = false;
        this.f53495c.setText(getString(C8207R.string.pcenter_myreply_title));
        this.f53495c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f53495c.setCompoundDrawablePadding((int) C6514d.m23592a(this, 4.0f));
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.rlContainer, this.f53494b, "myreply").commit();
    }

    /* renamed from: e5 */
    private void m59101e5() {
        C15298a c15298a = null;
        this.f53499g.setOnClickListener(new ViewOnClickListenerC15300c(this, c15298a));
        this.f53499g.getTitleView().setOnClickListener(new ViewOnClickListenerC15300c(this, c15298a));
    }

    /* renamed from: f5 */
    private void m59102f5() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f53499g = cToolbar;
        cToolbar.setOnActionClickListener(new C15298a());
        AppCompatTextView titleView = this.f53499g.getTitleView();
        this.f53495c = titleView;
        titleView.setVisibility(0);
        this.f53497e = new C15879h2(this, this.f53499g);
    }

    /* renamed from: b5 */
    public void m59104b5() {
        this.f53495c.setText(getString(C8207R.string.pcenter_replyme_title));
        this.f53498f = true;
        this.f53495c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f53495c.setCompoundDrawablePadding((int) C6514d.m23592a(this, 4.0f));
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.rlContainer, this.f53493a, "replyme").commit();
    }

    /* renamed from: c5 */
    public void m59105c5() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShowTopBar", false);
        this.f53493a = NewReplyMeListFragment.m52252N9(bundle);
        this.f53494b = NewMyReplyListFragment.m52205I9(bundle);
        m59104b5();
    }

    /* renamed from: g5 */
    public final void m59106g5() {
        if (this.f53498f) {
            m59107h5(0);
        } else {
            m59107h5(1);
        }
    }

    /* renamed from: h5 */
    public final void m59107h5(int type) {
        int i11;
        this.f53497e.m61287e(this.f53500h);
        if (this.f53497e.m61286d()) {
            i11 = C8207R.drawable.blue_ic_down;
            this.f53497e.m61285c();
        } else {
            int i12 = C8207R.drawable.blue_ic_up;
            this.f53497e.m61289g(type);
            i11 = i12;
        }
        this.f53495c.setCompoundDrawablesWithIntrinsicBounds(0, 0, i11, 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        NewReplyMeListFragment newReplyMeListFragment = this.f53493a;
        if (newReplyMeListFragment != null && newReplyMeListFragment.isAdded()) {
            this.f53493a.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.fragment_replyme_myreply);
        m59102f5();
        m59101e5();
        m59105c5();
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
