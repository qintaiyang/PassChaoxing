package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.android.common.content.AsyncLoader;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.p230ui.ViewGroupInfoFooter;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37777n;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONObject;
import p1135yv.C41781h;
import p624he.C33627c;
import p723ks.C37262g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NotePraiseUserActivity extends BaseActivity implements AdapterView.OnItemClickListener {

    /* renamed from: u */
    public static final int f65149u = 40;

    /* renamed from: a */
    public Context f65150a;

    /* renamed from: b */
    public Button f65151b;

    /* renamed from: c */
    public TextView f65152c;

    /* renamed from: d */
    public Button f65153d;

    /* renamed from: e */
    public ListView f65154e;

    /* renamed from: f */
    public View f65155f;

    /* renamed from: g */
    public View f65156g;

    /* renamed from: h */
    public View f65157h;

    /* renamed from: i */
    public C18117d f65158i;

    /* renamed from: j */
    public ViewGroupInfoFooter f65159j;

    /* renamed from: k */
    public String f65160k;

    /* renamed from: l */
    public int f65161l;

    /* renamed from: m */
    public int f65162m;

    /* renamed from: n */
    public int f65163n = 1;

    /* renamed from: o */
    public int f65164o;

    /* renamed from: p */
    public ArrayList<PraiseUser> f65165p;

    /* renamed from: q */
    public ArrayList<ContactPersonInfo> f65166q;

    /* renamed from: r */
    public String f65167r;

    /* renamed from: s */
    public C18490a1 f65168s;

    /* renamed from: t */
    public C24179l f65169t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NotePraiseUserActivity$a */
    public class ViewOnClickListenerC18114a implements View.OnClickListener {
        public ViewOnClickListenerC18114a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NotePraiseUserActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NotePraiseUserActivity$b */
    public class ViewOnClickListenerC18115b implements View.OnClickListener {
        public ViewOnClickListenerC18115b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NotePraiseUserActivity.this.f65157h.setVisibility(8);
            NotePraiseUserActivity.this.m70938u5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NotePraiseUserActivity$c */
    public class C18116c implements ViewGroupInfoFooter.InterfaceC15772g {
        public C18116c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoFooter.InterfaceC15772g
        /* renamed from: b */
        public void mo57484b() {
            NotePraiseUserActivity.this.m70938u5();
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoFooter.InterfaceC15772g
        /* renamed from: a */
        public void mo57483a() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewGroupInfoFooter.InterfaceC15772g
        /* renamed from: c */
        public void mo57485c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NotePraiseUserActivity$d */
    public class C18117d extends AsyncLoader<String, Void, String> {
        public C18117d() {
        }

        public /* synthetic */ C18117d(NotePraiseUserActivity notePraiseUserActivity, ViewOnClickListenerC18114a viewOnClickListenerC18114a) {
            this();
        }

        @Override // com.android.common.content.AsyncLoader
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String result) {
            NotePraiseUserActivity.this.f65158i = null;
            NotePraiseUserActivity.this.f65155f.setVisibility(8);
            if (!"success".equals(result)) {
                if ("error".equals(result)) {
                    C6518a.m23606k(NotePraiseUserActivity.this.f65150a, NotePraiseUserActivity.this.f65167r).m23623s();
                    return;
                } else {
                    C6518a.m23606k(NotePraiseUserActivity.this.f65150a, "获取信息失败").m23623s();
                    return;
                }
            }
            NotePraiseUserActivity.this.m70939n5();
            NotePraiseUserActivity.this.f65168s.notifyDataSetChanged();
            NotePraiseUserActivity.this.m70942t5();
            if (NotePraiseUserActivity.this.f65165p.isEmpty()) {
                NotePraiseUserActivity.this.f65159j.m60958d(false);
                NotePraiseUserActivity.this.f65159j.m60965k();
            } else if (NotePraiseUserActivity.this.f65165p.size() >= NotePraiseUserActivity.this.f65164o) {
                NotePraiseUserActivity.this.f65159j.m60958d(false);
            } else {
                NotePraiseUserActivity.this.f65159j.m60958d(true);
            }
        }

        @Override // com.android.common.content.AsyncLoader
        public boolean onPreExecute() {
            if (NotePraiseUserActivity.this.isFinishing()) {
                C6335d.m22919d().mo22952m("isFinishing()");
                return false;
            }
            if (isRunning()) {
                C6335d.m22919d().mo22952m("isRunning");
                return false;
            }
            if (NetworkUtils.isNetworkAvailable(NotePraiseUserActivity.this.f65150a)) {
                return true;
            }
            C6335d.m22919d().mo22952m("无网络");
            onPostExecute(null);
            return false;
        }

        /* renamed from: a */
        public String m70944a(String... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                JSONObject jSONObject = new JSONObject(C33627c.m135959g(params[0]));
                if (jSONObject.optInt("result") == 1) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    NotePraiseUserActivity.this.f65164o = jSONObjectOptJSONObject.optInt("allCount");
                    NotePraiseUserActivity.this.f65163n = jSONObjectOptJSONObject.optInt("pageCount");
                    JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("list");
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        PraiseUser praiseUser = new PraiseUser();
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        praiseUser.setUid(jSONObject2.optInt("createrUserId"));
                        praiseUser.setUname(jSONObject2.optString("createUserName"));
                        praiseUser.setUphoto(jSONObject2.optString("uphoto"));
                        praiseUser.setInsertTime(jSONObject2.optLong("insertTime"));
                        praiseUser.setPuid(jSONObject2.optInt("createrPuid"));
                        NotePraiseUserActivity.this.f65165p.add(praiseUser);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return "success";
                }
                NotePraiseUserActivity.this.f65167r = jSONObject.optString("errorMsg");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return "error";
            } catch (Exception e11) {
                C6335d.m22919d().mo22954v(e11.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // com.android.common.content.AsyncLoader
        public /* bridge */ /* synthetic */ String doInBackground(String[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM70944a = m70944a(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM70944a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m70938u5() {
        int size = ((this.f65165p.size() + 39) / 40) + 1;
        this.f65162m = size;
        if (size == 1) {
            this.f65155f.setVisibility(0);
        }
        if (this.f65162m > this.f65163n) {
            this.f65159j.m60958d(false);
            return;
        }
        String strM86841Qa = C21883s.m86841Qa(this.f65160k + "", this.f65162m, 40);
        C18117d c18117d = new C18117d(this, null);
        this.f65158i = c18117d;
        c18117d.execute(strM86841Qa);
    }

    /* renamed from: n5 */
    public final void m70939n5() {
        ArrayList arrayList = new ArrayList();
        Iterator<PraiseUser> it = this.f65165p.iterator();
        while (it.hasNext()) {
            arrayList.add(ContactPersonInfo.fromPraiseUser(it.next()));
        }
        this.f65166q.clear();
        this.f65166q.addAll(arrayList);
    }

    /* renamed from: q5 */
    public final ViewGroupInfoFooter m70940q5() {
        ViewGroupInfoFooter viewGroupInfoFooter = new ViewGroupInfoFooter(this.f65150a);
        viewGroupInfoFooter.setGroupInfoFooterListener(new C18116c());
        return viewGroupInfoFooter;
    }

    /* renamed from: s5 */
    public final List<ContactPersonInfo> m70941s5() {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : new ArrayList(this.f65166q)) {
            if (contactPersonInfo.getUserFlowerData() == null) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    @Subscribe
    public void updateFriendInfo(C37262g updateMyFriendEvent) {
        C18490a1 c18490a1 = this.f65168s;
        if (c18490a1 != null) {
            c18490a1.notifyDataSetChanged();
        }
    }

    /* renamed from: v5 */
    public final void m70943v5(List<UserFlower> listFlowerData) {
        ArrayList<ContactPersonInfo> arrayList = new ArrayList(this.f65166q);
        for (UserFlower userFlower : listFlowerData) {
            for (ContactPersonInfo contactPersonInfo : arrayList) {
                if (C26117w.m106852d(contactPersonInfo.getUid(), userFlower.getUid()) || C26117w.m106852d(contactPersonInfo.getPuid(), userFlower.getPuid())) {
                    if (C26117w.m106865q(contactPersonInfo.getPuid())) {
                        contactPersonInfo.setPuid(userFlower.getPuid());
                    }
                    contactPersonInfo.setUserFlowerData(userFlower.getCount());
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_praise_user);
        this.f65150a = this;
        this.f65169t = new C24179l(this);
        Intent intent = getIntent();
        this.f65160k = intent.getStringExtra("noteId");
        this.f65161l = intent.getIntExtra(C37777n.f139416o, -1);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f65151b = button;
        button.setOnClickListener(new ViewOnClickListenerC18114a());
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f65152c = textView;
        textView.setText(this.f65161l + "人觉得这个笔记很赞");
        this.f65153d = (Button) findViewById(C8207R.id.btnRight);
        ListView listView = (ListView) findViewById(C8207R.id.lvPraiseUser);
        this.f65154e = listView;
        listView.setOnScrollListener(new C41781h(C25836a.m105597h(), false, true));
        this.f65154e.setOnItemClickListener(this);
        this.f65166q = new ArrayList<>();
        this.f65168s = new C18490a1(this.f65150a, this.f65166q);
        this.f65155f = findViewById(C8207R.id.viewLoading);
        this.f65156g = findViewById(C8207R.id.viewLoading1);
        this.f65157h = findViewById(C8207R.id.viewReload);
        ViewGroupInfoFooter viewGroupInfoFooterM70940q5 = m70940q5();
        this.f65159j = viewGroupInfoFooterM70940q5;
        this.f65154e.addFooterView(viewGroupInfoFooterM70940q5);
        this.f65154e.setAdapter((ListAdapter) this.f65168s);
        this.f65157h.setOnClickListener(new ViewOnClickListenerC18115b());
        this.f65165p = new ArrayList<>();
        m70938u5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
        startActivity(C24702w.m101055b(this, contactPersonInfo.getPuid(), contactPersonInfo.getUid()));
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

    /* renamed from: t5 */
    public void m70942t5() {
    }
}
