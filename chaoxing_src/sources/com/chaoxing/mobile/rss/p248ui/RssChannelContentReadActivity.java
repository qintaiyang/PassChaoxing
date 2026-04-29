package com.chaoxing.mobile.rss.p248ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.RssCloudService;
import com.chaoxing.mobile.rss.p248ui.NewRssArticleFragment;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fanzhou.task.C26058b;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import p1126yl.C41653i;
import p1126yl.C41663s;
import p1126yl.C41664t;
import p1161zl.C41950c;
import p1161zl.C41952e;
import p1161zl.C41954g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssChannelContentReadActivity extends DefaultFragmentActivity implements View.OnClickListener, ViewPager.OnPageChangeListener, NewRssArticleFragment.OnAddRssSubscriptionListener, ServiceConnection {

    /* renamed from: a */
    public Context f80694a;

    /* renamed from: b */
    public C41954g f80695b;

    /* renamed from: c */
    public C41952e f80696c;

    /* renamed from: d */
    public ViewPager f80697d;

    /* renamed from: e */
    public ArrayList<RssChannelItemInfo> f80698e;

    /* renamed from: f */
    public RssViewPagerFragmentAdapter f80699f;

    /* renamed from: g */
    public View f80700g;

    /* renamed from: j */
    public C41664t f80703j;

    /* renamed from: m */
    public String f80706m;

    /* renamed from: n */
    public RssCloudService.BinderC21835c f80707n;

    /* renamed from: p */
    public int f80709p;

    /* renamed from: q */
    public int f80710q;

    /* renamed from: s */
    public View f80712s;

    /* renamed from: h */
    public int f80701h = 1;

    /* renamed from: i */
    public boolean f80702i = true;

    /* renamed from: k */
    public String f80704k = RssChannelContentReadActivity.class.getSimpleName();

    /* renamed from: l */
    public boolean f80705l = true;

    /* renamed from: o */
    public boolean f80708o = false;

    /* renamed from: r */
    public int f80711r = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentReadActivity$a */
    public class C21879a extends C26058b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentReadActivity$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SystemClock.sleep(500L);
                RssChannelContentReadActivity.this.f80712s.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C21879a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C41663s c41663s = (C41663s) obj;
            if (!RssChannelContentReadActivity.this.f80708o) {
                RssChannelContentReadActivity.this.f80708o = true;
            }
            new a().run();
            if (c41663s.m168784e() > RssChannelContentReadActivity.this.f80701h) {
                RssChannelContentReadActivity.this.f80702i = false;
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            RssChannelContentReadActivity.this.f80712s.setVisibility(0);
            RssChannelContentReadActivity.this.f80699f.m86580e();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) throws Resources.NotFoundException {
            RssChannelContentReadActivity.this.m86569b5(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.ui.RssChannelContentReadActivity$b */
    public class C21880b extends C26058b {
        public C21880b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) throws Resources.NotFoundException {
            RssChannelContentReadActivity.this.m86569b5(obj);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(RssChannelContentReadActivity.class, this, savedInstanceState, 100);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int arg0) {
        if (arg0 == 1) {
            this.f80705l = true;
        } else if (arg0 == 2) {
            this.f80705l = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b5 */
    public void m86569b5(Object obj) throws Resources.NotFoundException {
        RssChannelItemInfo rssChannelItemInfo = (RssChannelItemInfo) obj;
        this.f80699f.m86578c(rssChannelItemInfo);
        this.f80699f.notifyDataSetChanged();
        if (rssChannelItemInfo.getId().equals(this.f80706m)) {
            this.f80697d.setCurrentItem(this.f80711r);
        }
        this.f80711r++;
    }

    /* renamed from: e5 */
    public final void m86571e5() {
        C41653i c41653i = new C41653i(this);
        c41653i.m168686A(this.f80696c);
        c41653i.mo890t(new C21879a());
        c41653i.m168688C(this.f80701h);
        c41653i.m106456f(new String[0]);
    }

    /* renamed from: f5 */
    public final void m86572f5() {
        this.f80701h++;
        C41653i c41653i = new C41653i(this);
        c41653i.mo890t(new C21880b());
        c41653i.m168686A(this.f80696c);
        c41653i.m168688C(this.f80701h);
        c41653i.m106456f(new String[0]);
    }

    @Override // com.chaoxing.mobile.rss.ui.NewRssArticleFragment.OnAddRssSubscriptionListener
    public int getOnItemClickPosition() {
        return this.f80709p;
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Throwable {
        Fragment fragment = (Fragment) this.f80699f.instantiateItem((ViewGroup) this.f80697d, this.f80710q);
        if (fragment instanceof BookDetailActivity.BookDetailFragment) {
            ((BookDetailActivity.BookDetailFragment) fragment).onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.chaoxing.mobile.rss.ui.NewRssArticleFragment.OnAddRssSubscriptionListener
    public void onAddChannel(RssChannelInfo channelInfo, String cataId, int position, long folderId) {
        C41950c.m169864r(this.f80694a, System.currentTimeMillis());
        RssCloudService.BinderC21835c binderC21835c = this.f80707n;
        if (binderC21835c != null) {
            binderC21835c.m86338b(cataId, channelInfo.getUuid(), channelInfo.getChannel(), channelInfo.getResourceType());
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        if (this.f80708o) {
            if (position == 0 && positionOffsetPixels == 0 && this.f80705l) {
                C6518a.m23606k(this, getString(C8207R.string.message_fisrt_article)).m23623s();
            } else if (position == this.f80698e.size() - 1 && positionOffsetPixels == 0 && this.f80702i && this.f80705l) {
                C6518a.m23605j(this.f80694a, C8207R.string.message_last_article).m23623s();
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        this.f80710q = position;
        String id2 = this.f80698e.get(position).getId();
        C41954g c41954g = this.f80695b;
        if (c41954g == null || c41954g.m169921i(id2).getAlreadyReadedUsers().contains(AccountManager.m97946E().m97969F().getUid())) {
            return;
        }
        this.f80695b.m169928p(id2, AccountManager.m97946E().m97969F().getUid());
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName arg0, IBinder arg1) {
        this.f80707n = (RssCloudService.BinderC21835c) arg1;
    }

    private void injectViews() {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.rss_channel_content_viewpager, (ViewGroup) null);
        this.f80700g = viewInflate;
        setContentView(viewInflate);
        this.f80697d = (ViewPager) this.f80700g.findViewById(C8207R.id.vpReadContent);
        this.f80712s = this.f80700g.findViewById(C8207R.id.pbRssReadWait);
    }

    /* renamed from: c5 */
    public final void m86570c5() {
        this.f80701h = ((getIntent().getIntExtra("position", 0) - 1) / 20) + 1;
        m86571e5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g5 */
    public final void m86573g5() throws Resources.NotFoundException {
        this.f80696c = C41952e.m169891h(getApplicationContext(), AccountManager.m97946E().m97969F().getUid());
        this.f80698e = new ArrayList<>();
        RssViewPagerFragmentAdapter rssViewPagerFragmentAdapter = new RssViewPagerFragmentAdapter(getSupportFragmentManager(), this.f80698e, this);
        this.f80699f = rssViewPagerFragmentAdapter;
        rssViewPagerFragmentAdapter.m86582g(1);
        this.f80697d.setOnPageChangeListener(this);
        this.f80697d.setAdapter(this.f80699f);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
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

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName arg0) {
    }
}
