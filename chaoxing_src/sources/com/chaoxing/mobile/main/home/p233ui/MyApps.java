package com.chaoxing.mobile.main.home.p233ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.GridView;
import com.chaoxing.core.widget.GLViewSwitcher;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity;
import com.chaoxing.mobile.main.subscribemarket.p234ui.AppSubscribeMarketActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import p740le.C37438c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyApps extends MySubscriptionActivity {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.MyApps$a */
    public class C16971a extends MySubscriptionActivity.C16981d {
        @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity.C16981d, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            AppInfo appInfo = (AppInfo) obj;
            if (C26117w.m106867s(appInfo.getCataId()) || !appInfo.getCataId().equals(MyApps.this.mo65795c5())) {
                return;
            }
            super.onUpdateProgress(obj);
        }

        public C16971a() {
            super();
        }
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity, com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(MyApps.class, this, savedInstanceState, 49);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: s5 */
    public boolean mo65800s5() {
        return true;
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: c5 */
    public String mo65795c5() {
        return getString(C8207R.string.app_cataid_app);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: j5 */
    public void mo65798j5(IResourceInfo resourceInfo) {
        if (resourceInfo instanceof AppInfo) {
            new C21234p().m83858j(this, (AppInfo) resourceInfo);
        }
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: n5 */
    public void mo65799n5() {
        this.f60421e = new C16985d(this, this.f60422f);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: u5 */
    public void mo65801u5() {
        C37438c c37438c = this.f60424h;
        if (c37438c != null && !c37438c.m106461l() && !this.f60424h.m106460k()) {
            this.f60424h.m106455d(true);
        }
        C37438c c37438c2 = new C37438c(this);
        this.f60424h = c37438c2;
        c37438c2.mo890t(new C16971a());
        this.f60424h.m153778x(this.f60426j);
        this.f60424h.m106456f(10, 0);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: v5 */
    public int[] mo65802v5() {
        return new int[]{this.f60421e.getCount()};
    }

    @Override // com.fanzhou.p295ui.RightFlingFinishActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: e5 */
    public String mo65796e5() {
        return getResources().getString(C8207R.string.tip_app_no_data);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: i5 */
    public void mo65797i5() {
        if (!C33960f.m137136l(this)) {
            C6518a.m23605j(this, C25727R.string.message_no_network).m23623s();
        } else {
            startActivity(new Intent(this, (Class<?>) AppSubscribeMarketActivity.class));
        }
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    public void injectViews() {
        super.injectViews();
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.my_subject_grid, (ViewGroup) null);
        this.f60419c = viewInflate;
        this.f60418b = (GridView) viewInflate.findViewById(C8207R.id.gvSubject);
        this.f60420d = (GLViewSwitcher) findViewById(C8207R.id.bookSwitcher);
        this.f60432p.setText("应 用");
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

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: y5 */
    public void mo65803y5() {
        if (AccountManager.m97946E().m98012c0()) {
            C6518a.m23605j(this, C8207R.string.loading_content_please_wait).m23623s();
        }
    }
}
