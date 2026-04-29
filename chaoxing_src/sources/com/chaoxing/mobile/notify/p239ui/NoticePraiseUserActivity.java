package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import bi.C2979d;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NotePraiseUser;
import com.chaoxing.mobile.note.p238ui.C18490a1;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import hk.C33668q;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import ml.C37777n;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1135yv.C41781h;
import p723ks.C37257b;
import p723ks.C37262g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticePraiseUserActivity extends BaseActivity implements C24467d0.f {

    /* renamed from: A */
    public static final int f70777A = 20;

    /* renamed from: z */
    public static final int f70778z = 65303;

    /* renamed from: a */
    public Context f70779a;

    /* renamed from: b */
    public Button f70780b;

    /* renamed from: c */
    public TextView f70781c;

    /* renamed from: d */
    public Button f70782d;

    /* renamed from: e */
    public PullToRefreshAndLoadListView f70783e;

    /* renamed from: f */
    public View f70784f;

    /* renamed from: g */
    public View f70785g;

    /* renamed from: h */
    public TextView f70786h;

    /* renamed from: i */
    public int f70787i;

    /* renamed from: j */
    public int f70788j;

    /* renamed from: m */
    public int f70791m;

    /* renamed from: o */
    public int f70793o;

    /* renamed from: p */
    public boolean f70794p;

    /* renamed from: q */
    public boolean f70795q;

    /* renamed from: s */
    public ArrayList<NotePraiseUser> f70797s;

    /* renamed from: t */
    public C18490a1 f70798t;

    /* renamed from: u */
    public LoaderManager f70799u;

    /* renamed from: v */
    public C24183b f70800v;

    /* renamed from: w */
    public C24179l f70801w;

    /* renamed from: x */
    public NoticeViewModel f70802x;

    /* renamed from: y */
    public String f70803y;

    /* renamed from: k */
    public String f70789k = "";

    /* renamed from: l */
    public int f70790l = 0;

    /* renamed from: n */
    public int f70792n = 1;

    /* renamed from: r */
    public Handler f70796r = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticePraiseUserActivity$a */
    public class ViewOnClickListenerC19355a implements View.OnClickListener {
        public ViewOnClickListenerC19355a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticePraiseUserActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticePraiseUserActivity$b */
    public class C19356b implements AdapterView.OnItemClickListener {
        public C19356b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            NotePraiseUser notePraiseUser = (NotePraiseUser) NoticePraiseUserActivity.this.f70783e.getItemAtPosition(position);
            if (notePraiseUser != null) {
                NoticePraiseUserActivity.this.m76212A5(notePraiseUser.getUid(), notePraiseUser.getPuid());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticePraiseUserActivity$c */
    public class C19357c implements PullToRefreshListView.InterfaceC26152c {
        public C19357c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoticePraiseUserActivity.this.f70794p = true;
            NoticePraiseUserActivity.this.m76235z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticePraiseUserActivity$d */
    public class C19358d implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C19358d() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            NoticePraiseUserActivity.this.m76235z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticePraiseUserActivity$e */
    public class ViewOnClickListenerC19359e implements View.OnClickListener {
        public ViewOnClickListenerC19359e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticePraiseUserActivity.this.f70785g.setVisibility(8);
            NoticePraiseUserActivity.this.m76235z5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticePraiseUserActivity$f */
    public class C19360f implements Observer<C32518b<TDataList<NotePraiseUser>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticePraiseUserActivity$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticePraiseUserActivity.this.f70783e.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticePraiseUserActivity$f$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoticePraiseUserActivity.this.f70783e.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19360f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<NotePraiseUser>> response) {
            if (response.m132376g()) {
                NoticePraiseUserActivity.this.f70795q = false;
                NoticePraiseUserActivity.this.f70784f.setVisibility(8);
                if (NoticePraiseUserActivity.this.f70794p) {
                    NoticePraiseUserActivity.this.f70783e.m107125i();
                }
                TDataList<NotePraiseUser> tDataList = response.f125855c;
                if (tDataList == null) {
                    NoticePraiseUserActivity.this.m76236x5();
                    return;
                }
                if (tDataList.getResult() == 1) {
                    if (NoticePraiseUserActivity.this.f70794p) {
                        NoticePraiseUserActivity.this.f70797s.clear();
                    }
                    if (C33960f.m137141q(tDataList.getData().getList())) {
                        NoticePraiseUserActivity.this.f70797s.addAll(tDataList.getData().getList());
                    }
                    NoticePraiseUserActivity.this.f70793o = tDataList.getData().getAllCount();
                    NoticePraiseUserActivity.this.f70789k = tDataList.getData().getLastValue();
                    NoticePraiseUserActivity.this.f70791m = tDataList.getData().getLastPage();
                    String s_praisecount = tDataList.getData().getS_praisecount();
                    NoticePraiseUserActivity.this.f70792n++;
                    if (NoticePraiseUserActivity.this.f70793o > 0) {
                        NoticePraiseUserActivity.this.f70781c.setText(C2979d.m4413d(NoticePraiseUserActivity.this.f70793o, s_praisecount) + NoticePraiseUserActivity.this.getString(C8207R.string.notice_liked_list1));
                    }
                    NoticePraiseUserActivity.this.m76237y5();
                    NoticePraiseUserActivity.this.f70798t.notifyDataSetChanged();
                    if (NoticePraiseUserActivity.this.f70797s.isEmpty()) {
                        NoticePraiseUserActivity.this.f70786h.setVisibility(0);
                        NoticePraiseUserActivity.this.f70783e.setHasMoreData(false);
                        NoticePraiseUserActivity.this.f70783e.m107073x(false);
                    } else {
                        if (NoticePraiseUserActivity.this.f70797s.size() >= NoticePraiseUserActivity.this.f70793o) {
                            NoticePraiseUserActivity.this.f70783e.setHasMoreData(false);
                        } else {
                            NoticePraiseUserActivity.this.f70783e.setHasMoreData(true);
                        }
                        NoticePraiseUserActivity.this.f70796r.postDelayed(new a(), 10L);
                    }
                } else if (NoticePraiseUserActivity.this.f70797s != null && !NoticePraiseUserActivity.this.f70797s.isEmpty()) {
                    if (!TextUtils.isEmpty(tDataList.getErrorMsg())) {
                        C6518a.m23606k(NoticePraiseUserActivity.this.f70779a, tDataList.getErrorMsg()).m23623s();
                    } else {
                        C6518a.m23606k(NoticePraiseUserActivity.this.f70779a, "获取信息失败").m23623s();
                    }
                    if (tDataList.getResult() == 0 && tDataList.getErrorCode() == -1) {
                        NoticePraiseUserActivity.this.f70783e.setHasMoreData(false);
                        NoticePraiseUserActivity.this.f70796r.postDelayed(new b(), 10L);
                    }
                } else {
                    NoticePraiseUserActivity.this.f70785g.setVisibility(0);
                }
                NoticePraiseUserActivity.this.f70794p = false;
                return;
            }
            if (response.m132373d()) {
                NoticePraiseUserActivity.this.f70795q = false;
                NoticePraiseUserActivity.this.f70784f.setVisibility(8);
                if (NoticePraiseUserActivity.this.f70794p) {
                    NoticePraiseUserActivity.this.f70783e.m107125i();
                }
                NoticePraiseUserActivity.this.m76236x5();
            }
        }
    }

    /* renamed from: C5 */
    private void m76213C5(List<UserFlower> listFlowerData) {
        ArrayList<NotePraiseUser> arrayList = new ArrayList(this.f70797s);
        for (UserFlower userFlower : listFlowerData) {
            for (NotePraiseUser notePraiseUser : arrayList) {
                if (C26117w.m106852d(notePraiseUser.getUid(), userFlower.getUid()) || C26117w.m106852d(notePraiseUser.getPuid(), userFlower.getPuid())) {
                    if (C26117w.m106865q(notePraiseUser.getPuid())) {
                        notePraiseUser.setPuid(userFlower.getPuid());
                    }
                    notePraiseUser.setUserFlowerData(userFlower.getCount());
                }
            }
        }
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f70780b = button;
        button.setOnClickListener(new ViewOnClickListenerC19355a());
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f70781c = textView;
        if (this.f70788j == 1) {
            textView.setText(this.f70788j + getString(C8207R.string.notice_liked_list1));
        } else {
            textView.setText(C2979d.m4413d(this.f70788j, this.f70803y) + getString(C8207R.string.notice_liked_list));
        }
        this.f70782d = (Button) findViewById(C8207R.id.btnRight);
        PullToRefreshAndLoadListView pullToRefreshAndLoadListView = (PullToRefreshAndLoadListView) findViewById(C8207R.id.lvPraiseUser);
        this.f70783e = pullToRefreshAndLoadListView;
        pullToRefreshAndLoadListView.setOnScrollListener(new C41781h(C25836a.m105597h(), false, true));
        this.f70797s = new ArrayList<>();
        C18490a1 c18490a1 = new C18490a1(this, this.f70797s);
        this.f70798t = c18490a1;
        c18490a1.m100064i(this);
        this.f70798t.m100062g(this.f70800v);
        this.f70783e.setAdapter((BaseAdapter) this.f70798t);
        this.f70783e.setOnItemClickListener(new C19356b());
        this.f70783e.mo107119c();
        this.f70783e.setOnRefreshListener(new C19357c());
        this.f70783e.setLoadNextPageListener(new C19358d());
        this.f70784f = findViewById(C8207R.id.viewLoading);
        this.f70785g = findViewById(C8207R.id.viewReload);
        this.f70786h = (TextView) findViewById(C8207R.id.tvNoData);
        this.f70785g.setOnClickListener(new ViewOnClickListenerC19359e());
    }

    /* renamed from: w5 */
    private List<ContactPersonInfo> m76234w5() {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : new ArrayList(this.f70798t.m100058c())) {
            if (contactPersonInfo.getUserFlowerData() == null) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m76235z5() {
        if (!NetworkUtils.isNetworkAvailable(this.f70779a)) {
            m76236x5();
            return;
        }
        if (this.f70795q) {
            return;
        }
        this.f70795q = true;
        if (TextUtils.isEmpty(this.f70789k)) {
            this.f70784f.setVisibility(0);
        }
        if (this.f70794p) {
            this.f70792n = 1;
        }
        NoticeViewModel noticeViewModel = this.f70802x;
        String str = this.f70787i + "";
        String str2 = this.f70794p ? "" : this.f70789k;
        noticeViewModel.m77489x(str, str2, "20", this.f70790l + "", this.f70792n + "").observe(this, new C19360f());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f70800v.m98438q();
        super.onDestroy();
    }

    @Subscribe
    public void updateFriendInfo(C37262g updateMyFriendEvent) {
        C18490a1 c18490a1 = this.f70798t;
        if (c18490a1 != null) {
            c18490a1.notifyDataSetChanged();
        }
    }

    @Subscribe
    public void updateFriendList(C37257b followStatusUpdateEvent) {
        C18490a1 c18490a1 = this.f70798t;
        if (c18490a1 != null) {
            c18490a1.notifyDataSetChanged();
        }
    }

    /* renamed from: x5 */
    public final void m76236x5() {
        ArrayList<NotePraiseUser> arrayList = this.f70797s;
        if (arrayList == null || arrayList.isEmpty()) {
            this.f70785g.setVisibility(0);
        }
        C6518a.m23606k(this.f70779a, "数据加载失败了").m23623s();
        this.f70794p = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m76212A5(String uId, String puid) {
        startActivity(C24702w.m101055b(this, puid, uId));
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100024t5(this, 65303, personInfo.getUid(), personInfo.getPuid(), !add);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65303 && resultCode == -1) {
            this.f70798t.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_notice_praise_user);
        this.f70779a = this;
        this.f70802x = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        this.f70801w = new C24179l(this);
        this.f70800v = new C24183b(this);
        this.f70799u = getSupportLoaderManager();
        Intent intent = getIntent();
        this.f70787i = intent.getIntExtra(C33668q.f128738h, -1);
        this.f70788j = intent.getIntExtra(C37777n.f139416o, -1);
        this.f70803y = intent.getStringExtra("s_praisecount");
        initView();
        m76235z5();
        m76237y5();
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
        EventBus.getDefault().register(this);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        EventBus.getDefault().unregister(this);
        super.onStop();
    }

    /* renamed from: y5 */
    public void m76237y5() {
    }
}
