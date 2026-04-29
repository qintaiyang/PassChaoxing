package com.chaoxing.mobile.main.home.p233ui;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.GridView;
import com.chaoxing.core.widget.GLViewSwitcher;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.main.home.p233ui.C16986e;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p295ui.RightFlingFinishActivity;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import me.C37736a;
import p1126yl.C41651g;
import p1126yl.C41665u;
import p1161zl.C41950c;
import p1161zl.C41951d;
import p740le.C37437b;
import p740le.C37438c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class MySubscriptionActivity extends RightFlingFinishActivity implements View.OnClickListener, C16986e.d, ServiceConnection, C16986e.e {

    /* renamed from: x */
    public static final String f60417x = "MySubscriptionActivity";

    /* renamed from: b */
    public GridView f60418b;

    /* renamed from: c */
    public View f60419c;

    /* renamed from: d */
    public GLViewSwitcher f60420d;

    /* renamed from: e */
    public C16986e f60421e;

    /* renamed from: f */
    public List<IResourceInfo> f60422f;

    /* renamed from: g */
    public C41665u f60423g;

    /* renamed from: h */
    public C37438c f60424h;

    /* renamed from: i */
    public C41951d f60425i;

    /* renamed from: j */
    public C37736a f60426j;

    /* renamed from: l */
    public Button f60428l;

    /* renamed from: m */
    public Button f60429m;

    /* renamed from: n */
    public Button f60430n;

    /* renamed from: o */
    public Button f60431o;

    /* renamed from: p */
    public TextView f60432p;

    /* renamed from: r */
    public ResourceCloudService.BinderC20952c f60434r;

    /* renamed from: s */
    public ResourceCloudService.InterfaceC20953d f60435s;

    /* renamed from: t */
    public boolean f60436t;

    /* renamed from: u */
    public RelativeLayout f60437u;

    /* renamed from: v */
    public TextView f60438v;

    /* renamed from: w */
    public boolean f60439w;

    /* renamed from: k */
    public long f60427k = 0;

    /* renamed from: q */
    public int f60433q = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.MySubscriptionActivity$a */
    public class C16978a implements GridView.InterfaceC6580d {
        public C16978a() {
        }

        @Override // com.chaoxing.bookshelf.GridView.InterfaceC6580d
        /* renamed from: a */
        public void mo23928a(int startPostion, int stopPosition) {
            MySubscriptionActivity.this.f60421e.m65857c(startPostion, stopPosition);
            MySubscriptionActivity.this.m65838z5();
        }

        @Override // com.chaoxing.bookshelf.GridView.InterfaceC6580d
        /* renamed from: c */
        public void mo23930c(int startPosition) {
            if (MySubscriptionActivity.this.f60421e.m65859f()) {
                return;
            }
            MySubscriptionActivity.this.m65827x5(true);
        }

        @Override // com.chaoxing.bookshelf.GridView.InterfaceC6580d
        /* renamed from: b */
        public void mo23929b(int moveX, int moveY) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.MySubscriptionActivity$b */
    public class C16979b implements C37437b.a {
        public C16979b() {
        }

        @Override // p740le.C37437b.a
        /* renamed from: a */
        public void mo65839a(Boolean result) {
            if (result.booleanValue() && !MySubscriptionActivity.this.isFinishing()) {
                MySubscriptionActivity.this.mo65801u5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.MySubscriptionActivity$c */
    public class C16980c implements ResourceCloudService.InterfaceC20953d {
        public C16980c() {
        }

        @Override // com.chaoxing.mobile.resource.ResourceCloudService.InterfaceC20953d
        /* renamed from: a */
        public void mo65840a() {
            MySubscriptionActivity.this.mo65801u5();
        }

        @Override // com.chaoxing.mobile.resource.ResourceCloudService.InterfaceC20953d
        /* renamed from: b */
        public void mo65841b() {
            MySubscriptionActivity mySubscriptionActivity = MySubscriptionActivity.this;
            mySubscriptionActivity.f60434r.m82745k(false, mySubscriptionActivity.mo65810f5());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.MySubscriptionActivity$d */
    public class C16981d implements InterfaceC26057a {
        public C16981d() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MySubscriptionActivity mySubscriptionActivity = MySubscriptionActivity.this;
            if (mySubscriptionActivity.f60436t) {
                if (mySubscriptionActivity.f60422f.size() == 0) {
                    MySubscriptionActivity.this.mo65803y5();
                }
                MySubscriptionActivity.this.f60436t = false;
            }
            MySubscriptionActivity.this.m65829a5();
            MySubscriptionActivity.this.m65834q5();
            MySubscriptionActivity.this.f60421e.notifyDataSetChanged();
            MySubscriptionActivity.this.f60418b.requestLayout();
            MySubscriptionActivity mySubscriptionActivity2 = MySubscriptionActivity.this;
            mySubscriptionActivity2.f60418b.setUndragablePositions(mySubscriptionActivity2.mo65802v5());
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MySubscriptionActivity.this.f60422f.clear();
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            if (obj instanceof AppInfo) {
                MySubscriptionActivity.this.f60422f.add((AppInfo) obj);
            } else if (obj instanceof RssCollectionsInfo) {
                RssChannelInfo rssChannelInfoM168668g = C41651g.m168668g((RssCollectionsInfo) obj);
                rssChannelInfoM168668g.setAddState(2);
                MySubscriptionActivity.this.f60422f.add(rssChannelInfoM168668g);
            }
            MySubscriptionActivity.this.f60421e.notifyDataSetChanged();
            MySubscriptionActivity.this.f60418b.requestLayout();
        }
    }

    /* renamed from: f5 */
    public int mo65810f5() {
        return -1;
    }

    /* renamed from: i5 */
    public abstract void mo65797i5();

    /* renamed from: j5 */
    public abstract void mo65798j5(IResourceInfo resourceInfo);

    /* renamed from: n5 */
    public abstract void mo65799n5();

    /* renamed from: s5 */
    public abstract boolean mo65800s5();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m65827x5(boolean editMode) {
        this.f60421e.m65860i(editMode);
        this.f60428l.setVisibility(editMode ? 8 : 0);
        this.f60429m.setVisibility(editMode ? 0 : 8);
        this.f60431o.setVisibility(editMode ? 8 : 0);
        this.f60430n.setVisibility(editMode ? 0 : 8);
    }

    /* renamed from: A5 */
    public final void m65828A5(int num) {
        this.f60429m.setText(String.format(getResources().getString(C25727R.string.delete_num), Integer.valueOf(num)));
    }

    /* renamed from: b5 */
    public void m65830b5() {
        String aid;
        String logoUrl;
        Set<IResourceInfo> setM65858d = this.f60421e.m65858d();
        for (IResourceInfo iResourceInfo : setM65858d) {
            this.f60422f.remove(iResourceInfo);
            if (iResourceInfo instanceof RssChannelInfo) {
                RssChannelInfo rssChannelInfo = (RssChannelInfo) iResourceInfo;
                aid = rssChannelInfo.getUuid();
                logoUrl = rssChannelInfo.getImgUrl();
            } else if (iResourceInfo instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) iResourceInfo;
                aid = appInfo.getAid();
                logoUrl = appInfo.getLogoUrl();
            } else {
                aid = "";
                logoUrl = "";
            }
            if (mo65800s5()) {
                this.f60426j.m155213h(aid, AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid());
            } else {
                this.f60425i.m169868c(aid, AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
            }
            ResourceCloudService.BinderC20952c binderC20952c = this.f60434r;
            if (binderC20952c != null) {
                binderC20952c.m82740f(iResourceInfo);
            }
            String strM4697f = C3030c.m4697f(logoUrl);
            if (!C26117w.m106867s(strM4697f)) {
                File file = new File(strM4697f);
                if (file.exists()) {
                    file.delete();
                }
            }
        }
        setM65858d.clear();
        this.f60421e.notifyDataSetChanged();
        m65834q5();
    }

    /* renamed from: c5 */
    public String mo65795c5() {
        return "";
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e.d
    /* renamed from: i1 */
    public void mo65833i1(int position, boolean isControl) {
        if (this.f60422f.size() < position) {
            return;
        }
        IResourceInfo iResourceInfo = this.f60422f.get(position);
        if (iResourceInfo == null) {
            mo65797i5();
            return;
        }
        if (isControl) {
            mo65811l5((RssChannelInfo) iResourceInfo);
        } else {
            mo65798j5(iResourceInfo);
        }
        this.f60433q = position;
    }

    public void injectViews() {
        ((ImageView) findViewById(C8207R.id.btnDone)).setVisibility(8);
        Button button = (Button) findViewById(C8207R.id.btnSubmit);
        this.f60428l = button;
        button.setText("");
        this.f60428l.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C25727R.drawable.icon_group_add), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f60428l.setBackgroundResource(0);
        this.f60428l.setPadding(0, 0, 0, 0);
        this.f60429m = (Button) findViewById(C8207R.id.btnRight2);
        m65828A5(0);
        Button button2 = (Button) findViewById(C8207R.id.btnCancel);
        this.f60430n = button2;
        button2.setText("完成");
        this.f60431o = (Button) findViewById(C8207R.id.btnBack);
        this.f60432p = (TextView) findViewById(C8207R.id.tvTitle);
        this.f60437u = (RelativeLayout) findViewById(C8207R.id.rl_no_list_tip);
        TextView textView = (TextView) findViewById(C8207R.id.tv_no_data_tip);
        this.f60438v = textView;
        textView.setText(mo65796e5());
        this.f60428l.setOnClickListener(this);
        this.f60429m.setOnClickListener(this);
        this.f60430n.setOnClickListener(this);
        this.f60431o.setOnClickListener(this);
    }

    @Override // com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f60421e.m65859f()) {
            m65827x5(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C41665u c41665u = this.f60423g;
        if (c41665u != null) {
            c41665u.m106455d(true);
            this.f60423g = null;
        }
        m65837w5();
        unbindService(this);
        super.onDestroy();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        ResourceCloudService.BinderC20952c binderC20952c = (ResourceCloudService.BinderC20952c) service;
        this.f60434r = binderC20952c;
        if (binderC20952c == null || mo65810f5() <= 0) {
            return;
        }
        C16980c c16980c = new C16980c();
        this.f60435s = c16980c;
        this.f60434r.m82735a(c16980c);
        if (AccountManager.m97946E().m98012c0() || mo65810f5() < 0) {
            return;
        }
        this.f60434r.m82744j(mo65810f5());
    }

    /* renamed from: q5 */
    public final void m65834q5() {
        if (this.f60422f.isEmpty()) {
            this.f60437u.setVisibility(0);
        } else {
            this.f60437u.setVisibility(8);
        }
    }

    /* renamed from: t5 */
    public final void m65835t5() {
        C37437b c37437b = new C37437b(this);
        c37437b.m153774w(new C16979b());
        c37437b.m106456f(mo65795c5());
    }

    /* renamed from: u5 */
    public void mo65801u5() {
        C41665u c41665u = this.f60423g;
        if (c41665u != null && !c41665u.m106461l() && !this.f60423g.m106460k()) {
            this.f60423g.m106455d(true);
        }
        C41665u c41665u2 = new C41665u(this);
        this.f60423g = c41665u2;
        c41665u2.mo890t(new C16981d());
        this.f60423g.m168800C(this.f60425i);
        this.f60423g.m106456f(2);
    }

    /* renamed from: v5 */
    public int[] mo65802v5() {
        return new int[]{this.f60421e.getCount() - 1};
    }

    /* renamed from: w5 */
    public final void m65837w5() {
        ResourceCloudService.InterfaceC20953d interfaceC20953d;
        ResourceCloudService.BinderC20952c binderC20952c = this.f60434r;
        if (binderC20952c == null || (interfaceC20953d = this.f60435s) == null) {
            return;
        }
        binderC20952c.m82743i(interfaceC20953d);
        this.f60434r = null;
        this.f60435s = null;
    }

    /* renamed from: z5 */
    public final void m65838z5() {
        ArrayList arrayList = new ArrayList();
        if (this.f60439w) {
            for (int size = this.f60422f.size() - 1; size >= 0; size--) {
                arrayList.add(this.f60422f.get(size).mySiteId());
            }
        } else {
            for (int i11 = 0; i11 < this.f60422f.size(); i11++) {
                arrayList.add(this.f60422f.get(i11).mySiteId());
            }
        }
        if (mo65800s5()) {
            this.f60426j.m155226v(arrayList, AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
            return;
        }
        C41951d c41951d = this.f60425i;
        if (c41951d != null) {
            c41951d.m169889y(arrayList, AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
        }
    }

    /* renamed from: e5 */
    public String mo65796e5() {
        return getResources().getString(C8207R.string.tip_app_no_data);
    }

    /* renamed from: g5 */
    public String m65831g5() {
        return AccountManager.m97946E().m97969F().getUid();
    }

    /* renamed from: h5 */
    public String m65832h5() {
        return AccountManager.m97946E().m97969F().getFid();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f60428l)) {
            mo65797i5();
        } else if (v11.equals(this.f60429m)) {
            m65830b5();
            m65827x5(false);
        } else if (v11.equals(this.f60431o) || v11.equals(this.f60430n)) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.channel_shelf);
        injectViews();
        this.f60422f = new ArrayList();
        mo65799n5();
        this.f60418b.setOnDragListener(new C16978a());
        this.f60418b.setAdapter((ListAdapter) this.f60421e);
        this.f60421e.m65861l(this);
        this.f60421e.m65862m(this);
        this.f60420d.m24906w(this.f60419c);
        this.f60425i = C41951d.m169865o(getApplicationContext());
        this.f60427k = C41950c.m169852f(this);
        this.f60436t = true;
        m65827x5(false);
        if (mo65800s5()) {
            this.f60426j = C37736a.m155211o(getApplicationContext(), mo65795c5());
            m65835t5();
        }
        bindService(new Intent(this, (Class<?>) ResourceCloudService.class), this, 0);
        mo65801u5();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        long jM169852f = C41950c.m169852f(this);
        if (jM169852f != this.f60427k) {
            mo65801u5();
            this.f60427k = jM169852f;
        }
        super.onResume();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        C6335d.m22919d().mo22909i(f60417x, "onServiceDisconnected");
        m65837w5();
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.C16986e.e
    /* renamed from: v4 */
    public void mo65836v4(int num) {
        m65828A5(num);
        this.f60429m.setText(String.format(getResources().getString(C25727R.string.delete_num), Integer.valueOf(num)));
    }

    /* renamed from: l5 */
    public void mo65811l5(RssChannelInfo channelInfo) {
    }

    /* renamed from: a5 */
    public void m65829a5() {
    }

    /* renamed from: y5 */
    public void mo65803y5() {
    }
}
