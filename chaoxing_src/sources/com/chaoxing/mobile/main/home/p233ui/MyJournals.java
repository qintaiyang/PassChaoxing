package com.chaoxing.mobile.main.home.p233ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.bookshelf.GridView;
import com.chaoxing.core.widget.GLViewSwitcher;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p740le.C37438c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyJournals extends MySubscriptionActivity {

    /* renamed from: y */
    public String f60409y = "http://mguide.chaoxing.com/views/guide/zhizhen/mobiletransferpage.jsp?turntype=link";

    /* renamed from: z */
    public View.OnClickListener f60410z = new ViewOnClickListenerC16974a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.home.ui.MyJournals$a */
    public class ViewOnClickListenerC16974a implements View.OnClickListener {
        public ViewOnClickListenerC16974a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.searchBar) {
                MyJournals.this.m65822E5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.MyJournals$b */
    public class C16975b extends MySubscriptionActivity.C16981d {
        @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity.C16981d, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            AppInfo appInfo = (AppInfo) obj;
            if (C26117w.m106867s(appInfo.getCataId()) || !appInfo.getCataId().equals(MyJournals.this.mo65795c5())) {
                return;
            }
            super.onUpdateProgress(obj);
        }

        public C16975b() {
            super();
        }
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity, com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(MyJournals.class, this, savedInstanceState, 51);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: s5 */
    public boolean mo65800s5() {
        return true;
    }

    /* renamed from: E5 */
    public final void m65822E5() {
        startActivity(new Intent(this, (Class<?>) JournalSearchActivity.class));
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: c5 */
    public String mo65795c5() {
        return getString(C8207R.string.app_cataid_journal);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: i5 */
    public void mo65797i5() {
        AppInfo appInfo = new AppInfo();
        appInfo.setResourceType(10);
        appInfo.setUrl(this.f60409y);
        appInfo.setAppId(C26104j.m106658d(appInfo.getUrl()));
        appInfo.setUseClientTool(2);
        appInfo.setName("期刊");
        appInfo.setAvailable(1);
        appInfo.setCataId(mo65795c5());
        new C21234p().m83858j(this, appInfo);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: j5 */
    public void mo65798j5(IResourceInfo resourceInfo) {
        new C21234p().m83858j(this, (AppInfo) resourceInfo);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: n5 */
    public void mo65799n5() {
        this.f60421e = new C16983b(this, this.f60422f);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: u5 */
    public void mo65801u5() {
        C37438c c37438c = this.f60424h;
        if (c37438c != null && !c37438c.m106461l() && !this.f60424h.m106460k()) {
            this.f60424h.m106455d(true);
        }
        C37438c c37438c2 = new C37438c(this);
        this.f60424h = c37438c2;
        c37438c2.mo890t(new C16975b());
        this.f60424h.m153778x(this.f60426j);
        this.f60424h.m153779y(this.f60439w);
        this.f60424h.m106456f(10, 0);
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
        return getResources().getString(C8207R.string.tip_journal_no_data);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    public void injectViews() {
        super.injectViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.my_newspaper_grid, (ViewGroup) null);
        this.f60419c = viewInflate;
        this.f60418b = (GridView) viewInflate.findViewById(C8207R.id.gvNewspaper);
        this.f60420d = (GLViewSwitcher) findViewById(C8207R.id.bookSwitcher);
        this.f60432p.setText("期 刊");
        SearchBar searchBar = (SearchBar) layoutInflaterFrom.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        searchBar.setPadding(0, 0, 0, 0);
        searchBar.setBackgroundResource(0);
        searchBar.setSearchText(C8207R.string.journal_search);
        searchBar.setOnClickListener(this.f60410z);
        this.f60418b.m23934a(searchBar);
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
}
