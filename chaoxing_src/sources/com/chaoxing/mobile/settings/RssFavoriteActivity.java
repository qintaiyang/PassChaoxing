package com.chaoxing.mobile.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C22703t;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.rss.p248ui.C21882a;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentReadActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1126yl.C41652h;
import p1126yl.C41663s;
import p1161zl.C41948a;
import p1161zl.C41950c;
import p1161zl.C41952e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RssFavoriteActivity extends DefaultActivity implements View.OnClickListener, C21882a.b, AbsListView.OnScrollListener {

    /* renamed from: a */
    public View f81045a;

    /* renamed from: b */
    public RelativeLayout f81046b;

    /* renamed from: c */
    public Button f81047c;

    /* renamed from: d */
    public TextView f81048d;

    /* renamed from: e */
    public ListView f81049e;

    /* renamed from: f */
    public View f81050f;

    /* renamed from: g */
    public View f81051g;

    /* renamed from: h */
    public C21882a f81052h;

    /* renamed from: i */
    public List<RssChannelItemInfo> f81053i;

    /* renamed from: j */
    public C41652h f81054j;

    /* renamed from: k */
    public C41952e f81055k;

    /* renamed from: l */
    public long f81056l = 0;

    /* renamed from: m */
    public int f81057m = 1;

    /* renamed from: n */
    public GestureDetector f81058n;

    /* renamed from: o */
    public GestureRelativeLayout f81059o;

    /* renamed from: p */
    public ArrayList<RssChannelItemInfo> f81060p;

    /* renamed from: q */
    public boolean f81061q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.RssFavoriteActivity$a */
    public class C21938a extends GestureDetectorOnGestureListenerC26105k {
        public C21938a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: b */
        public boolean mo65944b() {
            return super.mo65944b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.RssFavoriteActivity$b */
    public class C21939b extends C26058b {
        public C21939b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            RssFavoriteActivity.this.m87594b5();
            C41663s c41663s = (C41663s) obj;
            if ((RssFavoriteActivity.this.f81053i.size() <= 0 || c41663s.m168784e() <= RssFavoriteActivity.this.f81057m) && RssFavoriteActivity.this.f81053i.size() <= 0 && c41663s.m168780a() <= 0) {
                RssFavoriteActivity.this.findViewById(C8207R.id.view_no_content).setVisibility(0);
                C6518a.m23605j(RssFavoriteActivity.this, C8207R.string.message_no_favorite).m23623s();
            }
            RssFavoriteActivity.this.f81051g.setVisibility(8);
            RssFavoriteActivity.this.f81061q = false;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            RssFavoriteActivity rssFavoriteActivity = RssFavoriteActivity.this;
            rssFavoriteActivity.f81061q = true;
            rssFavoriteActivity.f81052h.m86588d();
            RssFavoriteActivity.this.f81060p = new ArrayList<>();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssFavoriteActivity.this.m87595c5(obj);
            RssFavoriteActivity.this.f81051g.setVisibility(8);
        }
    }

    private void injectViews() {
        View viewFindViewById = findViewById(C8207R.id.activityTitle);
        this.f81045a = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f81049e = (ListView) findViewById(C8207R.id.lvRssChannelContent);
        this.f81051g = findViewById(C8207R.id.pbRssChannelContentWait);
        this.f81059o = (GestureRelativeLayout) findViewById(C8207R.id.mrlContainer);
        this.f81048d = (TextView) findViewById(C8207R.id.tvTitle);
        View viewFindViewById2 = findViewById(C8207R.id.btnDone);
        this.f81050f = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f81049e.setHeaderDividersEnabled(false);
        this.f81049e.setFooterDividersEnabled(false);
        this.f81049e.setOnScrollListener(this);
    }

    @Override // com.chaoxing.mobile.rss.p248ui.C21882a.b
    /* renamed from: J2 */
    public void mo86528J2(RssChannelItemInfo itemInfo, int position) {
        if (position < 0 || position >= this.f81053i.size() || itemInfo == null) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) RssChannelContentReadActivity.class);
        intent.putExtra("position", position + 1);
        intent.putExtra("id", itemInfo.getId());
        intent.putExtra(C41948a.a.f152322d, true);
        startActivity(intent);
        overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
    }

    /* renamed from: b5 */
    public final void m87594b5() {
        Iterator<RssChannelItemInfo> it = this.f81060p.iterator();
        while (it.hasNext()) {
            this.f81052h.m86586b(it.next());
        }
        this.f81052h.notifyDataSetChanged();
        this.f81060p.clear();
    }

    /* renamed from: c5 */
    public final void m87595c5(Object obj) {
        RssChannelItemInfo rssChannelItemInfo = (RssChannelItemInfo) obj;
        this.f81060p.add(rssChannelItemInfo);
        if (rssChannelItemInfo.getResourceType() == 11) {
            return;
        }
        String iphCover = rssChannelItemInfo.getIphCover();
        String strM4696e = C3030c.m4696e(rssChannelItemInfo.getId());
        File file = new File(strM4696e);
        if (iphCover == null || strM4696e == null || !C26117w.m106871w(iphCover) || file.exists()) {
            return;
        }
        new C22703t().m106456f(iphCover, strM4696e);
    }

    /* renamed from: e5 */
    public final void m87596e5() {
        C41652h c41652h = new C41652h(this);
        this.f81054j = c41652h;
        c41652h.m168676A(this.f81055k);
        this.f81054j.mo890t(new C21939b());
        this.f81054j.m168678C(this.f81057m);
        this.f81054j.m106456f(new String[0]);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount == 0) {
            this.f81049e.setFooterDividersEnabled(false);
        } else {
            this.f81049e.setFooterDividersEnabled(true);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        if (this.f81058n.onTouchEvent(ev2)) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnDone) {
            finish();
        } else if (id2 == C8207R.id.btnBack) {
            finish();
            overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.rss_channel_content);
        injectViews();
        this.f81053i = new ArrayList();
        C21882a c21882a = new C21882a(this, this.f81053i);
        this.f81052h = c21882a;
        c21882a.m86591g(true);
        this.f81052h.m86592h(this);
        this.f81055k = C41952e.m169891h(getApplicationContext(), AccountManager.m97946E().m97969F().getUid());
        this.f81049e.setAdapter((ListAdapter) this.f81052h);
        this.f81049e.setOnScrollListener(this);
        this.f81048d.setText(C8207R.string.my_favorites);
        Button button = (Button) findViewById(C8207R.id.btnBack);
        button.setVisibility(0);
        button.setOnClickListener(this);
        m87596e5();
        this.f81056l = C41950c.m169847a(this);
        button.setOnClickListener(this);
        this.f81058n = new GestureDetector(this, new C21938a(this));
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        long jM169847a = C41950c.m169847a(this);
        if (jM169847a != this.f81056l) {
            this.f81056l = jM169847a;
            m87596e5();
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
