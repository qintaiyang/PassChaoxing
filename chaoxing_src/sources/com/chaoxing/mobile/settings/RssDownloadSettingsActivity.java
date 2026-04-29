package com.chaoxing.mobile.settings;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.mobile.rss.RssDownloadCollectionsInfo;
import com.chaoxing.mobile.rss.RssDownloadService;
import com.chaoxing.mobile.settings.C22005r;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.Switch;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p1126yl.C41666v;
import p1161zl.C41950c;
import p1161zl.C41951d;
import p1161zl.C41955h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RssDownloadSettingsActivity extends DefaultActivity implements View.OnClickListener, AdapterView.OnItemClickListener, CompoundButton.OnCheckedChangeListener, ServiceConnection {

    /* renamed from: a */
    public ListView f81011a;

    /* renamed from: b */
    public Switch f81012b;

    /* renamed from: c */
    public Switch f81013c;

    /* renamed from: d */
    public Button f81014d;

    /* renamed from: e */
    public TextView f81015e;

    /* renamed from: f */
    public TextView f81016f;

    /* renamed from: g */
    public CheckBox f81017g;

    /* renamed from: h */
    public List<RssCollectionsInfo> f81018h;

    /* renamed from: i */
    public C22005r f81019i;

    /* renamed from: j */
    public C41951d f81020j;

    /* renamed from: k */
    public C41955h f81021k;

    /* renamed from: l */
    public C41666v f81022l;

    /* renamed from: m */
    public Context f81023m;

    /* renamed from: n */
    public long f81024n = 0;

    /* renamed from: o */
    public int f81025o = 0;

    /* renamed from: p */
    public RssDownloadService.BinderC21841b f81026p;

    /* renamed from: q */
    public RssDownloadService.C21840a f81027q;

    /* renamed from: r */
    public GestureDetector f81028r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.RssDownloadSettingsActivity$a */
    public class C21935a extends GestureDetectorOnGestureListenerC26105k {
        public C21935a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            RssDownloadSettingsActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.RssDownloadSettingsActivity$b */
    public class C21936b implements C22005r.b {
        public C21936b() {
        }

        @Override // com.chaoxing.mobile.settings.C22005r.b
        /* renamed from: a */
        public void mo87583a(RssCollectionsInfo collectionInfo, boolean checked) {
            RssDownloadSettingsActivity.this.m87582T4(collectionInfo, checked);
        }
    }

    /* renamed from: U4 */
    private void m87580U4() {
        this.f81028r = new GestureDetector(this, new C21935a(this));
    }

    private void injectViews() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f81015e = textView;
        textView.setText("离线管理");
        Button button = (Button) findViewById(C8207R.id.btnBack);
        this.f81014d = button;
        button.setVisibility(0);
        this.f81014d.setOnClickListener(this);
        findViewById(C8207R.id.btnDone).setVisibility(8);
        this.f81011a = (ListView) findViewById(C8207R.id.lv_downLoadSettingList);
        this.f81012b = (Switch) findViewById(C8207R.id.swh_OnlyWifi);
        this.f81013c = (Switch) findViewById(C8207R.id.swh_AllOnline);
        this.f81017g = (CheckBox) findViewById(C8207R.id.cbSelecteAll);
        this.f81016f = (TextView) findViewById(C8207R.id.tvSelectedCount);
    }

    /* renamed from: Q4 */
    public void m87581Q4() {
        List<RssCollectionsInfo> listM169872g = this.f81020j.m169872g(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
        this.f81018h.clear();
        if (listM169872g != null) {
            for (RssCollectionsInfo rssCollectionsInfo : listM169872g) {
                if (!rssCollectionsInfo.getSiteId().startsWith(getString(C8207R.string.fixed_site_id_header)) && (rssCollectionsInfo.getResourceType() == 5 || rssCollectionsInfo.getResourceType() == 2)) {
                    this.f81018h.add(rssCollectionsInfo);
                    if (rssCollectionsInfo.getReadOffline() == 1) {
                        this.f81025o++;
                    }
                }
            }
        }
        if (this.f81025o == this.f81018h.size()) {
            this.f81013c.setChecked(true);
            this.f81017g.setChecked(true);
        }
        this.f81016f.setText(getString(C8207R.string.selected_count) + this.f81025o + "/" + this.f81018h.size());
    }

    /* renamed from: T4 */
    public void m87582T4(RssCollectionsInfo collectionInfo, boolean checked) {
        RssDownloadCollectionsInfo rssDownloadCollectionsInfo = new RssDownloadCollectionsInfo(collectionInfo);
        if (checked) {
            RssDownloadService.BinderC21841b binderC21841b = this.f81026p;
            if (binderC21841b != null) {
                binderC21841b.m86399a(rssDownloadCollectionsInfo);
            }
            this.f81020j.m169890z(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), collectionInfo.getSiteId());
            int i11 = this.f81025o + 1;
            this.f81025o = i11;
            if (i11 == this.f81018h.size()) {
                this.f81013c.setChecked(true);
                this.f81017g.setChecked(true);
            }
        } else {
            this.f81020j.m169884t(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), collectionInfo.getSiteId());
            this.f81025o--;
            this.f81013c.setChecked(false);
            this.f81017g.setChecked(false);
            RssDownloadService.BinderC21841b binderC21841b2 = this.f81026p;
            if (binderC21841b2 != null) {
                binderC21841b2.m86406h(rssDownloadCollectionsInfo);
            }
        }
        this.f81016f.setText(getString(C8207R.string.selected_count) + this.f81025o + "/" + this.f81018h.size());
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        RssDownloadService.BinderC21841b binderC21841b = (RssDownloadService.BinderC21841b) service;
        this.f81026p = binderC21841b;
        if (binderC21841b != null) {
            binderC21841b.m86408j(this.f81022l);
            this.f81027q = this.f81026p.m86401c();
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        this.f81028r.onTouchEvent(event);
        return super.onTouchEvent(event);
    }

    private void initData() {
        this.f81020j = C41951d.m169865o(getApplicationContext());
        this.f81018h = new ArrayList();
        m87581Q4();
        C22005r c22005r = new C22005r(this, this.f81018h);
        this.f81019i = c22005r;
        c22005r.m87802d(new C21936b());
        this.f81011a.setAdapter((ListAdapter) this.f81019i);
        this.f81011a.setOnItemClickListener(this);
        String uid = AccountManager.m97946E().m97969F().getUid();
        C41955h c41955hM169929d = C41955h.m169929d(getApplicationContext());
        this.f81021k = c41955hM169929d;
        C41666v c41666vM169932c = c41955hM169929d.m169932c(uid);
        this.f81022l = c41666vM169932c;
        boolean z11 = false;
        if (c41666vM169932c == null) {
            C41666v c41666v = new C41666v();
            this.f81022l = c41666v;
            c41666v.m168814g(uid);
            this.f81022l.m168815h(0);
        }
        Switch r02 = this.f81012b;
        if (this.f81022l.m168811d() == 1) {
            z11 = true;
        }
        r02.setChecked(z11);
        this.f81012b.setOnCheckedChangeListener(this);
        this.f81013c.setOnCheckedChangeListener(this);
        this.f81017g.setOnCheckedChangeListener(this);
        this.f81024n = C41950c.m169852f(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        RssDownloadService.C21840a c21840a;
        if (compoundButton.getId() == C8207R.id.swh_OnlyWifi) {
            this.f81022l.m168815h(z11 ? 1 : 0);
            this.f81021k.m169934f(this.f81022l);
            if (!z11 && (c21840a = this.f81027q) != null && !c21840a.m86395w() && !this.f81027q.m86394v()) {
                this.f81027q.m86380A(true);
                this.f81027q.m86381B();
                return;
            }
            return;
        }
        if (compoundButton.getId() == C8207R.id.cbSelecteAll) {
            if (z11) {
                for (RssCollectionsInfo rssCollectionsInfo : this.f81018h) {
                    if (rssCollectionsInfo.getReadOffline() == 0) {
                        rssCollectionsInfo.setReadOffline(1);
                        RssDownloadCollectionsInfo rssDownloadCollectionsInfo = new RssDownloadCollectionsInfo(rssCollectionsInfo);
                        RssDownloadService.BinderC21841b binderC21841b = this.f81026p;
                        if (binderC21841b != null) {
                            binderC21841b.m86399a(rssDownloadCollectionsInfo);
                        }
                        this.f81020j.m169890z(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), rssCollectionsInfo.getSiteId());
                    }
                }
                this.f81025o = this.f81018h.size();
                this.f81019i.notifyDataSetChanged();
            } else if (this.f81025o >= this.f81018h.size()) {
                for (RssCollectionsInfo rssCollectionsInfo2 : this.f81018h) {
                    rssCollectionsInfo2.setReadOffline(0);
                    this.f81020j.m169884t(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), rssCollectionsInfo2.getSiteId());
                }
                RssDownloadService.BinderC21841b binderC21841b2 = this.f81026p;
                if (binderC21841b2 != null) {
                    binderC21841b2.m86405g();
                }
                this.f81025o = 0;
                this.f81019i.notifyDataSetChanged();
            } else {
                return;
            }
            this.f81016f.setText(getString(C8207R.string.selected_count) + this.f81025o + "/" + this.f81018h.size());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f81014d)) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.rss_download_settings);
        this.f81023m = this;
        injectViews();
        m87580U4();
        initData();
        bindService(new Intent(this, (Class<?>) RssDownloadService.class), this, 0);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        unbindService(this);
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (position >= 0 && position < this.f81018h.size()) {
            RssCollectionsInfo rssCollectionsInfo = this.f81018h.get(position);
            if (rssCollectionsInfo.getReadOffline() == 1) {
                rssCollectionsInfo.setReadOffline(0);
                m87582T4(rssCollectionsInfo, false);
            } else {
                rssCollectionsInfo.setReadOffline(1);
                m87582T4(rssCollectionsInfo, true);
            }
            this.f81019i.notifyDataSetChanged();
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        NBSActionInstrumentation.onItemClickExit();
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
        long jM169852f = C41950c.m169852f(this);
        if (jM169852f != this.f81024n) {
            this.f81024n = jM169852f;
            m87581Q4();
            this.f81019i.notifyDataSetChanged();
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

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
    }
}
