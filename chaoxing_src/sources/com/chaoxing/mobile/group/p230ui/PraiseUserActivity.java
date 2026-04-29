package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.p230ui.C15903m2;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37777n;
import org.json.JSONArray;
import org.json.JSONObject;
import p1135yv.C41781h;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PraiseUserActivity extends BaseActivity {

    /* renamed from: B */
    public static final int f53416B = 65303;

    /* renamed from: C */
    public static final int f53417C = 20;

    /* renamed from: A */
    public String f53418A;

    /* renamed from: a */
    public Context f53419a;

    /* renamed from: b */
    public Button f53420b;

    /* renamed from: c */
    public TextView f53421c;

    /* renamed from: d */
    public Button f53422d;

    /* renamed from: e */
    public PullToRefreshAndLoadListView f53423e;

    /* renamed from: f */
    public View f53424f;

    /* renamed from: g */
    public View f53425g;

    /* renamed from: h */
    public TextView f53426h;

    /* renamed from: j */
    public long f53428j;

    /* renamed from: k */
    public int f53429k;

    /* renamed from: l */
    public String f53430l;

    /* renamed from: n */
    public int f53432n;

    /* renamed from: o */
    public ArrayList<PraiseUser> f53433o;

    /* renamed from: p */
    public C15903m2 f53434p;

    /* renamed from: q */
    public C21120c f53435q;

    /* renamed from: r */
    public LoaderManager f53436r;

    /* renamed from: s */
    public List<UserFlower> f53437s;

    /* renamed from: u */
    public C24183b f53439u;

    /* renamed from: w */
    public int f53441w;

    /* renamed from: x */
    public String f53442x;

    /* renamed from: z */
    public InterfaceC40497b f53444z;

    /* renamed from: i */
    public int f53427i = 0;

    /* renamed from: m */
    public int f53431m = 1;

    /* renamed from: t */
    public int f53438t = 0;

    /* renamed from: v */
    public String f53440v = "";

    /* renamed from: y */
    public int f53443y = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.PraiseUserActivity$a */
    public class ViewOnClickListenerC15281a implements View.OnClickListener {
        public ViewOnClickListenerC15281a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PraiseUserActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PraiseUserActivity$b */
    public class C15282b implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C15282b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(PraiseUserActivity.this)) {
                return;
            }
            PraiseUserActivity.this.m59051w5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PraiseUserActivity$c */
    public class C15283c implements C15903m2.d {
        public C15283c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15903m2.d
        /* renamed from: a */
        public void mo59053a(PraiseUser praiseUser) {
            PraiseUserActivity.this.m59052x5(praiseUser.getUid());
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15903m2.d
        /* renamed from: b */
        public void mo59054b(PraiseUser praiseUser) {
            PraiseUserActivity.this.m59048t5(praiseUser.getUid() + "", false);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15903m2.d
        /* renamed from: c */
        public void mo59055c(PraiseUser praiseUser) {
            PraiseUserActivity.this.m59048t5(praiseUser.getUid() + "", true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.PraiseUserActivity$d */
    public class ViewOnClickListenerC15284d implements View.OnClickListener {
        public ViewOnClickListenerC15284d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PraiseUserActivity.this.f53425g.setVisibility(8);
            PraiseUserActivity.this.m59051w5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.PraiseUserActivity$e */
    public class C15285e implements InterfaceC40498c<TDataList<PraiseUser>> {

        /* renamed from: a */
        public final /* synthetic */ String f53449a;

        public C15285e(final String val$url) {
            this.f53449a = val$url;
        }

        /* renamed from: a */
        public TDataList<PraiseUser> m59056a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (TextUtils.isEmpty(this.f53449a)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                String strM135959g = C33627c.m135959g(this.f53449a);
                TDataList<PraiseUser> tDataList = new TDataList<>();
                if (C26117w.m106865q(strM135959g)) {
                    tDataList.setResult(0);
                    tDataList.setErrorMsg("数据加载失败了");
                } else {
                    JSONObject jSONObject = new JSONObject(strM135959g);
                    int iOptInt = jSONObject.optInt("result");
                    tDataList.setResult(iOptInt);
                    tDataList.setErrorCode(jSONObject.optInt(Constants.KEY_ERROR_CODE));
                    if (iOptInt == 1) {
                        TList<PraiseUser> tList = new TList<>();
                        ArrayList arrayList = new ArrayList();
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        PraiseUserActivity.this.f53440v = jSONObjectOptJSONObject.optString("lastValue");
                        PraiseUserActivity.this.f53442x = jSONObjectOptJSONObject.optString("offsetValue");
                        tList.setAllCount(jSONObjectOptJSONObject.optInt("allCount"));
                        PraiseUserActivity.this.f53441w = jSONObjectOptJSONObject.optInt("lastPage");
                        tList.setPageCount(jSONObjectOptJSONObject.optInt("pageCount"));
                        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("list");
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            PraiseUser praiseUser = new PraiseUser();
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                            praiseUser.setUid(jSONObject2.optInt("uid"));
                            praiseUser.setUname(jSONObject2.optString("name"));
                            praiseUser.setUphoto(jSONObject2.optString("pic"));
                            praiseUser.setInsertTime(jSONObject2.optLong("insertTime"));
                            praiseUser.setSchoolName(jSONObject2.optString("schoolname"));
                            praiseUser.setPuid(jSONObject2.optInt("puid"));
                            arrayList.add(praiseUser);
                        }
                        tList.setList(arrayList);
                        tDataList.setData(tList);
                    } else {
                        tDataList.setErrorMsg(jSONObject.optString("errorMsg"));
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataList;
            } catch (Exception e11) {
                C6335d.m22919d().mo22954v(e11.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<PraiseUser> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<PraiseUser> tDataListM59056a = m59056a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM59056a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PraiseUserActivity$f */
    public class C15286f implements InterfaceC40499d<TDataList<PraiseUser>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.PraiseUserActivity$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PraiseUserActivity.this.f53423e.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.PraiseUserActivity$f$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PraiseUserActivity.this.f53423e.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.PraiseUserActivity$f$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PraiseUserActivity.this.f53423e.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15286f() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataList<PraiseUser> result) {
            if (result == null) {
                C6518a.m23606k(PraiseUserActivity.this.f53419a, "数据加载失败了").m23623s();
                return;
            }
            PraiseUserActivity.this.f53424f.setVisibility(8);
            PraiseUserActivity.this.f53423e.m107125i();
            if (result.getResult() != 1) {
                if (PraiseUserActivity.this.f53433o == null || PraiseUserActivity.this.f53433o.isEmpty()) {
                    PraiseUserActivity.this.f53425g.setVisibility(0);
                } else if (C26117w.m106865q(result.getErrorMsg())) {
                    C6518a.m23606k(PraiseUserActivity.this.f53419a, "获取信息失败").m23623s();
                } else {
                    C6518a.m23606k(PraiseUserActivity.this.f53419a, result.getErrorMsg()).m23623s();
                }
                if (result.getResult() == 0 && result.getErrorCode() == -1) {
                    PraiseUserActivity.this.f53423e.setHasMoreData(false);
                    PraiseUserActivity.this.getWeakHandler().postDelayed(new c(), 10L);
                    return;
                }
                return;
            }
            PraiseUserActivity.m59047s5(PraiseUserActivity.this);
            PraiseUserActivity.this.f53433o.addAll(result.getData().getList());
            PraiseUserActivity.this.f53434p.notifyDataSetChanged();
            PraiseUserActivity.this.m59050v5(result.getData().getList());
            PraiseUserActivity.this.f53432n = result.getData().getAllCount();
            PraiseUserActivity.this.f53431m = result.getData().getPageCount();
            if (PraiseUserActivity.this.f53433o.isEmpty()) {
                PraiseUserActivity.this.f53423e.m107073x(false);
                PraiseUserActivity.this.f53423e.setHasMoreData(false);
                PraiseUserActivity.this.f53426h.setVisibility(0);
            } else if (PraiseUserActivity.this.f53441w == 1) {
                PraiseUserActivity.this.f53423e.setHasMoreData(false);
                PraiseUserActivity.this.getWeakHandler().postDelayed(new a(), 10L);
            } else {
                PraiseUserActivity.this.f53423e.setHasMoreData(true);
                PraiseUserActivity.this.getWeakHandler().postDelayed(new b(), 10L);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            PraiseUserActivity.this.f53424f.setVisibility(8);
        }
    }

    /* renamed from: s5 */
    public static /* synthetic */ int m59047s5(PraiseUserActivity praiseUserActivity) {
        int i11 = praiseUserActivity.f53443y;
        praiseUserActivity.f53443y = i11 + 1;
        return i11;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f53439u.m98438q();
        InterfaceC40497b interfaceC40497b = this.f53444z;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f53444z.cancel();
        }
        super.onDestroy();
    }

    /* renamed from: u5 */
    public final String m59049u5(List<PraiseUser> praiseUsers) {
        String str = "";
        if (praiseUsers == null) {
            return "";
        }
        Iterator<PraiseUser> it = praiseUsers.iterator();
        while (it.hasNext()) {
            str = str + it.next().getPuid() + ",";
        }
        return !C33960f.m137127c(str) ? str.substring(0, str.length() - 1) : str;
    }

    /* renamed from: w5 */
    public final void m59051w5() {
        if (C26117w.m106867s(this.f53440v)) {
            this.f53424f.setVisibility(0);
            this.f53443y = 1;
        }
        if (!NetworkUtils.isNetworkAvailable(this.f53419a)) {
            C6335d.m22919d().mo22952m("无网络");
            this.f53424f.setVisibility(8);
            C6518a.m23606k(this.f53419a, "网络已断开").m23623s();
            return;
        }
        InterfaceC40497b interfaceC40497b = this.f53444z;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f53444z.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164887c().mo31222a(new C15285e(C21883s.m86897Ua(this.f53428j, this.f53440v, 20, this.f53427i, this.f53443y, this.f53418A)));
        this.f53444z = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31205b(new C15286f());
    }

    /* renamed from: x5 */
    public void m59052x5(int uId) {
        startActivity(C24702w.m101055b(this, null, uId + ""));
    }

    private void initView() {
        this.f53435q = C21120c.m83426a();
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f53420b = button;
        button.setOnClickListener(new ViewOnClickListenerC15281a());
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f53421c = textView;
        textView.setText(this.f53430l + getString(C8207R.string.topic_person_praise1));
        this.f53422d = (Button) findViewById(C8207R.id.btnRight);
        PullToRefreshAndLoadListView pullToRefreshAndLoadListView = (PullToRefreshAndLoadListView) findViewById(C8207R.id.lvPraiseUser);
        this.f53423e = pullToRefreshAndLoadListView;
        pullToRefreshAndLoadListView.setOnScrollListener(new C41781h(C25836a.m105597h(), false, true));
        this.f53424f = findViewById(C8207R.id.viewLoading);
        this.f53425g = findViewById(C8207R.id.viewReload);
        this.f53426h = (TextView) findViewById(C8207R.id.tvNoData);
        this.f53423e.setLoadNextPageListener(new C15282b());
        this.f53433o = new ArrayList<>();
        this.f53437s = new ArrayList();
        C15903m2 c15903m2 = new C15903m2(this.f53419a, this.f53433o, this.f53437s);
        this.f53434p = c15903m2;
        c15903m2.m61411f(this.f53439u);
        this.f53434p.m61413h(new C15283c());
        this.f53423e.setAdapter((BaseAdapter) this.f53434p);
        this.f53425g.setOnClickListener(new ViewOnClickListenerC15284d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m59048t5(String uid, boolean remove) {
        ValidateFriendActivity.m100022q5(this, 65303, uid, remove);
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
            this.f53434p.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_praise_user);
        this.f53439u = new C24183b(this);
        this.f53436r = getSupportLoaderManager();
        this.f53419a = this;
        Intent intent = getIntent();
        this.f53428j = intent.getLongExtra("topicId", -1L);
        this.f53429k = intent.getIntExtra(C37777n.f139416o, -1);
        this.f53430l = intent.getStringExtra("s_praiseCount");
        this.f53418A = intent.getStringExtra("bbsid");
        initView();
        m59051w5();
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
        C15903m2 c15903m2 = this.f53434p;
        if (c15903m2 != null) {
            c15903m2.notifyDataSetChanged();
        }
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

    /* renamed from: v5 */
    public final void m59050v5(List<PraiseUser> praiseUsers) {
    }
}
