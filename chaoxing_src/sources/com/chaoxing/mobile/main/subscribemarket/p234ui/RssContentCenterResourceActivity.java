package com.chaoxing.mobile.main.subscribemarket.p234ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.contentcenter.p222ui.C11484a;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentActivity;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1126yl.C41663s;
import p1135yv.InterfaceC41779f;
import p1161zl.C41951d;
import p577fg.C33059c;
import sj.C40060a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RssContentCenterResourceActivity extends DefaultActivity implements View.OnClickListener, AdapterView.OnItemClickListener, AbsListView.OnScrollListener, ServiceConnection, C11484a.c {

    /* renamed from: a */
    public Context f60555a;

    /* renamed from: b */
    public View f60556b;

    /* renamed from: c */
    public TextView f60557c;

    /* renamed from: d */
    public ImageView f60558d;

    /* renamed from: e */
    public Button f60559e;

    /* renamed from: f */
    public ListView f60560f;

    /* renamed from: g */
    public View f60561g;

    /* renamed from: h */
    public C11484a f60562h;

    /* renamed from: i */
    public List<IResourceInfo> f60563i;

    /* renamed from: j */
    public C41951d f60564j;

    /* renamed from: l */
    public ResourceCloudService.BinderC20952c f60566l;

    /* renamed from: m */
    public ArrayList<View> f60567m;

    /* renamed from: n */
    public GestureRelativeLayout f60568n;

    /* renamed from: p */
    public C33059c f60570p;

    /* renamed from: r */
    public View f60572r;

    /* renamed from: s */
    public int f60573s;

    /* renamed from: u */
    public String f60575u;

    /* renamed from: v */
    public int f60576v;

    /* renamed from: w */
    public int f60577w;

    /* renamed from: k */
    public final int f60565k = 0;

    /* renamed from: o */
    public C25836a f60569o = C25836a.m105597h();

    /* renamed from: q */
    public boolean f60571q = false;

    /* renamed from: t */
    public int f60574t = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.RssContentCenterResourceActivity$a */
    public class C17002a extends C26058b {
        public C17002a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            RssContentCenterResourceActivity.this.f60562h.notifyDataSetChanged();
            C41663s c41663s = (C41663s) obj;
            if (c41663s != null) {
                if (RssContentCenterResourceActivity.this.f60561g != null) {
                    RssContentCenterResourceActivity.this.f60561g.setVisibility(8);
                }
                if (c41663s.m168784e() == -1) {
                    if (C33960f.m137136l(RssContentCenterResourceActivity.this.f60555a)) {
                        C6518a.m23605j(RssContentCenterResourceActivity.this.f60555a, C25727R.string.message_no_network).m23623s();
                    } else {
                        C6518a.m23605j(RssContentCenterResourceActivity.this.f60555a, C25727R.string.exception_data_get_error).m23623s();
                    }
                }
                if (c41663s.m168784e() > RssContentCenterResourceActivity.this.f60574t) {
                    RssContentCenterResourceActivity.this.f60571q = true;
                    RssContentCenterResourceActivity.m65897T4(RssContentCenterResourceActivity.this);
                } else {
                    RssContentCenterResourceActivity.this.f60560f.removeFooterView(RssContentCenterResourceActivity.this.f60572r);
                    RssContentCenterResourceActivity.this.f60571q = false;
                }
                RssContentCenterResourceActivity.this.f60573s = c41663s.m168784e();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            if (RssContentCenterResourceActivity.this.f60574t == 1) {
                RssContentCenterResourceActivity.this.f60561g.setVisibility(0);
            } else {
                RssContentCenterResourceActivity.this.f60561g.setVisibility(8);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            RssContentCenterResourceActivity.this.m65910j5(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.RssContentCenterResourceActivity$b */
    public class C17003b implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f60579a;

        public C17003b(final String val$path) {
            this.f60579a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f60579a);
                RssContentCenterResourceActivity.this.f60562h.notifyDataSetChanged();
            }
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ int m65897T4(RssContentCenterResourceActivity rssContentCenterResourceActivity) {
        int i11 = rssContentCenterResourceActivity.f60574t;
        rssContentCenterResourceActivity.f60574t = i11 + 1;
        return i11;
    }

    private void injectViews() {
        this.f60568n = (GestureRelativeLayout) findViewById(C8207R.id.subscriptionContentConter);
        this.f60556b = findViewById(C8207R.id.llContentCenter);
        this.f60557c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f60560f = (ListView) findViewById(C8207R.id.lvContent);
        this.f60558d = (ImageView) findViewById(C8207R.id.btnDone);
        this.f60561g = findViewById(C8207R.id.pbContentWait);
        Button button = (Button) findViewById(C8207R.id.btnBack);
        this.f60559e = button;
        button.setVisibility(0);
        this.f60558d.setVisibility(8);
        View viewInflate = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f60572r = viewInflate;
        viewInflate.setVisibility(8);
        this.f60560f.addFooterView(this.f60572r);
        this.f60560f.setFooterDividersEnabled(true);
        this.f60560f.setOnScrollListener(this);
    }

    /* renamed from: l5 */
    private String m65906l5(String url, int curpage) {
        return url.replace("p_a_g_e", "" + curpage);
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11484a.c
    /* renamed from: C0 */
    public void mo44055C0(String cataId, IResourceInfo resource) {
        String strM4697f = null;
        if (resource instanceof RssChannelInfo) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) resource;
            ResourceCloudService.BinderC20952c binderC20952c = this.f60566l;
            if (binderC20952c != null) {
                binderC20952c.m82740f(resource);
                strM4697f = C3030c.m4697f(rssChannelInfo.getImgUrl());
            }
        } else if (resource instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) resource;
            ResourceCloudService.BinderC20952c binderC20952c2 = this.f60566l;
            if (binderC20952c2 != null) {
                binderC20952c2.m82740f(resource);
                strM4697f = C3030c.m4697f(appInfo.getLogoUrl());
            }
        }
        C40060a.m162805a().m162807c(resource);
        if (C26117w.m106867s(strM4697f)) {
            return;
        }
        File file = new File(strM4697f);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11484a.c
    /* renamed from: G1 */
    public void mo44056G1(String cataId, final IResourceInfo resource, long folderId) throws Throwable {
        ResourceCloudService.BinderC20952c binderC20952c = this.f60566l;
        if (binderC20952c != null) {
            binderC20952c.m82737c(resource, folderId);
        }
        C40060a.m162805a().m162807c(resource);
        C26112r.m106749c(this.f60555a);
    }

    /* renamed from: g5 */
    public final void m65907g5(int position, IResourceInfo resource) {
        RssChannelInfo rssChannelInfo = (RssChannelInfo) resource;
        Intent intent = new Intent(this.f60555a, (Class<?>) RssChannelContentActivity.class);
        intent.putExtra("channelInfo", rssChannelInfo);
        intent.putExtra("from", "contentCenter");
        intent.putExtra("position", position);
        intent.putExtra("cataId", rssChannelInfo.getCataId());
        startActivityForResult(intent, 0);
        overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
    }

    /* renamed from: h5 */
    public final void m65908h5() {
        C33059c c33059c = new C33059c(this.f60555a);
        c33059c.m134327y(this.f60564j);
        c33059c.mo890t(new C17002a());
        c33059c.m106456f(m65906l5(this.f60575u, this.f60574t), "" + this.f60576v, "" + this.f60577w);
    }

    /* renamed from: i5 */
    public boolean m65909i5() {
        boolean zM137136l = C33960f.m137136l(this.f60555a);
        if (!zM137136l) {
            C6518a.m23605j(this.f60555a, C25727R.string.message_no_network).m23623s();
        }
        return !zM137136l;
    }

    /* renamed from: j5 */
    public final void m65910j5(Object obj) {
        IResourceInfo iResourceInfo = (IResourceInfo) obj;
        this.f60562h.m44077d(iResourceInfo);
        RssChannelInfo rssChannelInfo = (RssChannelInfo) iResourceInfo;
        if (C26117w.m106865q(rssChannelInfo.getLogoUrl()) || C26117w.m106865q(rssChannelInfo.getUuid())) {
            return;
        }
        String strM4694c = C3030c.m4694c(rssChannelInfo.getLogoUrl());
        if (C26117w.m106865q(strM4694c) || new File(strM4694c).exists()) {
            return;
        }
        this.f60569o.m105607l(rssChannelInfo.getLogoUrl(), new C17003b(strM4694c));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount > 0 && visibleItemCount + firstVisibleItem == totalItemCount && this.f60571q) {
            this.f60571q = false;
            this.f60572r.setVisibility(0);
            m65908h5();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f60566l = (ResourceCloudService.BinderC20952c) service;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 0 && data != null) {
            boolean booleanExtra = data.getBooleanExtra("isAdded", false);
            int intExtra = data.getIntExtra("position", -1);
            RssChannelInfo rssChannelInfo = (RssChannelInfo) data.getParcelableExtra("channelInfo");
            if (booleanExtra) {
                List<IResourceInfo> listM44081i = this.f60562h.m44081i();
                if (intExtra > -1) {
                    ((RssChannelInfo) listM44081i.get(intExtra)).setAddState(2);
                } else if (rssChannelInfo != null) {
                    String uuid = rssChannelInfo.getUuid();
                    Iterator<IResourceInfo> it = listM44081i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        IResourceInfo next = it.next();
                        if (next instanceof RssChannelInfo) {
                            RssChannelInfo rssChannelInfo2 = (RssChannelInfo) next;
                            if (rssChannelInfo2.getUuid().equals(uuid)) {
                                rssChannelInfo2.setAddState(2);
                                break;
                            }
                        }
                    }
                }
                this.f60562h.notifyDataSetChanged();
            }
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnDone || id2 == C8207R.id.btnBack) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.content_center_main);
        this.f60555a = this;
        injectViews();
        this.f60564j = C41951d.m169865o(getApplicationContext());
        this.f60558d.setOnClickListener(this);
        this.f60559e.setOnClickListener(this);
        ArrayList<View> arrayList = new ArrayList<>();
        this.f60567m = arrayList;
        arrayList.add(this.f60556b);
        this.f60563i = new ArrayList();
        C11484a c11484a = new C11484a(this, this.f60563i);
        this.f60562h = c11484a;
        c11484a.m44087o(this.f60564j);
        this.f60562h.m44089q(this);
        this.f60560f.setAdapter((ListAdapter) this.f60562h);
        this.f60560f.setOnItemClickListener(this);
        this.f60575u = getIntent().getStringExtra("url");
        String stringExtra = getIntent().getStringExtra("title");
        if (C26117w.m106867s(this.f60575u)) {
            this.f60575u = C21883s.m87323x7(this.f60555a);
        }
        if (C26117w.m106867s(stringExtra)) {
            this.f60557c.setText("域市场");
        } else {
            this.f60557c.setText(stringExtra);
        }
        this.f60576v = getIntent().getIntExtra("resType", -1);
        this.f60577w = getIntent().getIntExtra("isCata", 1);
        m65908h5();
        bindService(new Intent(this, (Class<?>) ResourceCloudService.class), this, 0);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unbindService(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (m65909i5()) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        IResourceInfo iResourceInfo = (IResourceInfo) this.f60562h.getItem(position);
        if (iResourceInfo instanceof RssChannelInfo) {
            m65907g5(position, iResourceInfo);
        } else if (iResourceInfo instanceof AppInfo) {
            ((AppInfo) iResourceInfo).getAvailable();
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this.f60555a);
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
        C26112r.m106774o0(this.f60555a);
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

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
