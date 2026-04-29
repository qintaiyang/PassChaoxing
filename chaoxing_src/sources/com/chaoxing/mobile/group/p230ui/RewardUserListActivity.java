package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.bean.RewardListUserBean;
import com.chaoxing.mobile.group.p230ui.C15931t2;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p1135yv.C41781h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RewardUserListActivity extends BaseActivity {

    /* renamed from: w */
    public static final int f53575w = 65303;

    /* renamed from: x */
    public static final int f53576x = 20;

    /* renamed from: a */
    public Context f53577a;

    /* renamed from: b */
    public Button f53578b;

    /* renamed from: c */
    public TextView f53579c;

    /* renamed from: d */
    public Button f53580d;

    /* renamed from: e */
    public PullToRefreshAndLoadListView f53581e;

    /* renamed from: f */
    public View f53582f;

    /* renamed from: g */
    public View f53583g;

    /* renamed from: h */
    public TextView f53584h;

    /* renamed from: j */
    public String f53586j;

    /* renamed from: k */
    public int f53587k;

    /* renamed from: m */
    public int f53589m;

    /* renamed from: n */
    public ArrayList<RewardListUserBean> f53590n;

    /* renamed from: o */
    public C15931t2 f53591o;

    /* renamed from: p */
    public C21120c f53592p;

    /* renamed from: q */
    public LoaderManager f53593q;

    /* renamed from: r */
    public List<UserFlower> f53594r;

    /* renamed from: t */
    public String f53596t;

    /* renamed from: u */
    public String f53597u;

    /* renamed from: v */
    public C24183b f53598v;

    /* renamed from: i */
    public int f53585i = 0;

    /* renamed from: l */
    public int f53588l = 1;

    /* renamed from: s */
    public int f53595s = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.RewardUserListActivity$a */
    public class ViewOnClickListenerC15315a implements View.OnClickListener {
        public ViewOnClickListenerC15315a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RewardUserListActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.RewardUserListActivity$b */
    public class C15316b implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C15316b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            RewardUserListActivity.this.m59169c5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.RewardUserListActivity$c */
    public class C15317c implements C15931t2.d {
        public C15317c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15931t2.d
        /* renamed from: a */
        public void mo59171a(RewardListUserBean praiseUser) {
            RewardUserListActivity.this.m59166X4(praiseUser.getUid() + "", true);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15931t2.d
        /* renamed from: b */
        public void mo59172b(RewardListUserBean praiseUser) {
            RewardUserListActivity.this.m59166X4(praiseUser.getUid() + "", false);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15931t2.d
        /* renamed from: c */
        public void mo59173c(RewardListUserBean praiseUser) {
            RewardUserListActivity.this.m59170e5(praiseUser.getUid());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.RewardUserListActivity$d */
    public class ViewOnClickListenerC15318d implements View.OnClickListener {
        public ViewOnClickListenerC15318d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RewardUserListActivity.this.f53583g.setVisibility(8);
            RewardUserListActivity.this.m59169c5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: e5 */
    public void m59170e5(int uId) {
        startActivity(C24702w.m101055b(this, null, uId + ""));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f53598v.m98438q();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X4 */
    public void m59166X4(String uid, boolean remove) {
        ValidateFriendActivity.m100022q5(this, 65303, uid, remove);
    }

    /* renamed from: a5 */
    private String m59167a5(List<RewardListUserBean> praiseUsers) {
        int size = praiseUsers.size();
        String str = "";
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 == size - 1) {
                str = str + praiseUsers.get(i11).getPuid();
            } else {
                str = str + praiseUsers.get(i11).getPuid() + ",";
            }
        }
        return str;
    }

    private void initView() {
        this.f53592p = C21120c.m83426a();
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f53578b = button;
        button.setOnClickListener(new ViewOnClickListenerC15315a());
        this.f53579c = (TextView) findViewById(C8207R.id.tvTitle);
        String string = getString(C8207R.string.user_reward);
        this.f53579c.setText(this.f53587k + string);
        this.f53580d = (Button) findViewById(C8207R.id.btnRight);
        PullToRefreshAndLoadListView pullToRefreshAndLoadListView = (PullToRefreshAndLoadListView) findViewById(C8207R.id.lvPraiseUser);
        this.f53581e = pullToRefreshAndLoadListView;
        pullToRefreshAndLoadListView.setOnScrollListener(new C41781h(C25836a.m105597h(), false, true));
        this.f53582f = findViewById(C8207R.id.viewLoading);
        this.f53583g = findViewById(C8207R.id.viewReload);
        this.f53584h = (TextView) findViewById(C8207R.id.tvNoData);
        this.f53581e.setLoadNextPageListener(new C15316b());
        this.f53590n = new ArrayList<>();
        this.f53594r = new ArrayList();
        C15931t2 c15931t2 = new C15931t2(this.f53577a, this.f53590n, this.f53594r, this.f53597u);
        this.f53591o = c15931t2;
        c15931t2.m61530g(this.f53598v);
        this.f53591o.m61532i(new C15317c());
        this.f53581e.setAdapter((BaseAdapter) this.f53591o);
        this.f53583g.setOnClickListener(new ViewOnClickListenerC15318d());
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
            this.f53591o.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_rewarduserlist);
        this.f53598v = new C24183b(this);
        this.f53593q = getSupportLoaderManager();
        this.f53577a = this;
        Intent intent = getIntent();
        this.f53596t = intent.getStringExtra("category");
        this.f53586j = intent.getStringExtra("id");
        this.f53587k = intent.getIntExtra("rewardCount", -1);
        this.f53597u = intent.getStringExtra("createid");
        initView();
        m59169c5();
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

    /* renamed from: b5 */
    private void m59168b5(List<RewardListUserBean> praiseUsers) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c5 */
    public void m59169c5() {
    }
}
