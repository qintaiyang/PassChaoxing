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
import com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity;
import com.chaoxing.mobile.main.subscribemarket.p234ui.RssSubscribeMarketActivity;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26112r;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import p1126yl.C41665u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyRss extends MySubscriptionActivity {
    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: f5 */
    public int mo65810f5() {
        return 5;
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity, com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        JniLib.m107279cV(MyRss.class, this, bundle, 54);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: s5 */
    public boolean mo65800s5() {
        return false;
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: i5 */
    public void mo65797i5() {
        startActivity(new Intent(this, (Class<?>) RssSubscribeMarketActivity.class));
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: j5 */
    public void mo65798j5(IResourceInfo resourceInfo) {
        Intent intent = new Intent(this, (Class<?>) RssChannelContentActivity.class);
        intent.putExtra("channelInfo", resourceInfo);
        startActivity(intent);
        overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        C26112r.m106722I0(this);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: n5 */
    public void mo65799n5() {
        this.f60421e = new C16984c(this, this.f60422f);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: u5 */
    public void mo65801u5() {
        C41665u c41665u = this.f60423g;
        if (c41665u != null && !c41665u.m106461l() && !this.f60423g.m106460k()) {
            this.f60423g.m106455d(true);
        }
        C41665u c41665u2 = new C41665u(this);
        this.f60423g = c41665u2;
        c41665u2.mo890t(new MySubscriptionActivity.C16981d());
        this.f60423g.m168800C(this.f60425i);
        this.f60423g.m106456f(5);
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
        return getResources().getString(C8207R.string.tip_rss_no_data);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    public void injectViews() {
        super.injectViews();
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.my_rss_grid, (ViewGroup) null);
        this.f60419c = viewInflate;
        this.f60418b = (GridView) viewInflate.findViewById(C8207R.id.gvRss);
        this.f60420d = (GLViewSwitcher) findViewById(C8207R.id.bookSwitcher);
        this.f60432p.setText("网络阅读");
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
