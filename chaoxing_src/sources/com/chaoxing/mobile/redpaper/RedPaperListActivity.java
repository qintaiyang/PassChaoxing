package com.chaoxing.mobile.redpaper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.BaseFooter;
import com.chaoxing.mobile.redpaper.C20769a;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RedPaperListActivity extends BaseActivity implements DataLoader.OnCompleteListener {

    /* renamed from: q */
    public static final int f76232q = 61702;

    /* renamed from: r */
    public static final int f76233r = 61703;

    /* renamed from: s */
    public static final int f76234s = 20;

    /* renamed from: a */
    public Button f76235a;

    /* renamed from: b */
    public TextView f76236b;

    /* renamed from: c */
    public ListView f76237c;

    /* renamed from: d */
    public BaseFooter f76238d;

    /* renamed from: e */
    public View f76239e;

    /* renamed from: f */
    public View f76240f;

    /* renamed from: g */
    public TextView f76241g;

    /* renamed from: h */
    public String f76242h;

    /* renamed from: i */
    public String f76243i;

    /* renamed from: j */
    public int f76244j;

    /* renamed from: k */
    public String f76245k;

    /* renamed from: l */
    public int f76246l;

    /* renamed from: n */
    public C20769a f76248n;

    /* renamed from: p */
    public C21127j f76250p;

    /* renamed from: m */
    public List<RedPaper> f76247m = new ArrayList();

    /* renamed from: o */
    public int f76249o = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.RedPaperListActivity$a */
    public class ViewOnClickListenerC20755a implements View.OnClickListener {
        public ViewOnClickListenerC20755a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RedPaperListActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.redpaper.RedPaperListActivity$b */
    public class C20756b implements BaseFooter.InterfaceC10856d {
        public C20756b() {
        }

        @Override // com.chaoxing.mobile.common.BaseFooter.InterfaceC10856d
        /* renamed from: b */
        public void mo41397b() {
            RedPaperListActivity.this.m82129q5(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.redpaper.RedPaperListActivity$c */
    public class C20757c implements AbsListView.OnScrollListener {
        public C20757c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && RedPaperListActivity.this.f76237c.getLastVisiblePosition() == RedPaperListActivity.this.f76237c.getCount() - 1) {
                RedPaperListActivity.this.f76238d.m41395k();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.redpaper.RedPaperListActivity$d */
    public class C20758d implements C20769a.b {
        public C20758d() {
        }

        @Override // com.chaoxing.mobile.redpaper.C20769a.b
        /* renamed from: a */
        public void mo82131a(RedPaper redPaper) {
            RedPaperListActivity.this.m82127i5(redPaper, false);
        }

        @Override // com.chaoxing.mobile.redpaper.C20769a.b
        /* renamed from: c */
        public UserFlower mo82133c(RedPaper redPaper) {
            if (RedPaperListActivity.this.f76250p == null) {
                return null;
            }
            return RedPaperListActivity.this.f76250p.m83497d(redPaper.getPuid());
        }

        @Override // com.chaoxing.mobile.redpaper.C20769a.b
        /* renamed from: d */
        public void mo82134d(RedPaper redPaper) {
            RedPaperListActivity.this.m82130s5(redPaper);
        }

        @Override // com.chaoxing.mobile.redpaper.C20769a.b
        /* renamed from: e */
        public void mo82135e(RedPaper redPaper) {
            RedPaperListActivity.this.m82127i5(redPaper, true);
        }

        @Override // com.chaoxing.mobile.redpaper.C20769a.b
        /* renamed from: b */
        public boolean mo82132b(RedPaper redPaper) {
            boolean z11;
            if (!C26117w.m106865q(redPaper.getUid()) && C26117w.m106852d(redPaper.getUid(), AccountManager.m97946E().m97969F().getUid())) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                if (!C26117w.m106865q(redPaper.getUid()) && C26117w.m106852d(redPaper.getUid(), RedPaperListActivity.this.f76242h)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            if (!z11) {
                if (!C26117w.m106865q(redPaper.getPuid()) || !C26117w.m106852d(redPaper.getPuid(), RedPaperListActivity.this.f76243i)) {
                    return false;
                }
                return true;
            }
            return z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.redpaper.RedPaperListActivity$e */
    public class ViewOnClickListenerC20759e implements View.OnClickListener {
        public ViewOnClickListenerC20759e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RedPaperListActivity.this.m82129q5(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.redpaper.RedPaperListActivity$f */
    public class C20760f implements C21127j.b {
        public C20760f() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            RedPaperListActivity.this.f76248n.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.redpaper.RedPaperListActivity$g */
    public final class C20761g implements LoaderManager.LoaderCallbacks<Result> {
        public C20761g() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(RedPaperListActivity.this, args);
            dataLoader.setOnCompleteListener(RedPaperListActivity.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            RedPaperListActivity.this.getSupportLoaderManager().destroyLoader(id2);
            RedPaperListActivity.this.f76239e.setVisibility(8);
            RedPaperListActivity.this.m82125l5(id2, data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f76235a = button;
        button.setOnClickListener(new ViewOnClickListenerC20755a());
        this.f76236b = (TextView) findViewById(C8207R.id.tvTitle);
        String string = getString(C8207R.string.user_reward);
        this.f76236b.setText(this.f76246l + string);
        this.f76237c = (ListView) findViewById(C8207R.id.lv_red_paper);
        BaseFooter baseFooter = new BaseFooter(this);
        this.f76238d = baseFooter;
        baseFooter.setLoadEnable(false);
        this.f76238d.setOnLoadMoreListener(new C20756b());
        this.f76237c.addFooterView(this.f76238d);
        this.f76237c.setOnScrollListener(new C20757c());
        C20769a c20769a = new C20769a(this, this.f76247m);
        this.f76248n = c20769a;
        c20769a.m82156b(new C20758d());
        this.f76237c.setAdapter((ListAdapter) this.f76248n);
        this.f76239e = findViewById(C8207R.id.loading);
        this.f76240f = findViewById(C8207R.id.reload);
        TextView textView = (TextView) findViewById(C8207R.id.tv_empty);
        this.f76241g = textView;
        textView.setVisibility(8);
    }

    /* renamed from: n5 */
    private void m82126n5() {
        if (this.f76250p == null) {
            C21127j c21127j = new C21127j(this, getSupportLoaderManager());
            this.f76250p = c21127j;
            c21127j.m83501h(new C20760f());
        }
    }

    /* renamed from: j5 */
    public final List<String> m82128j5() {
        ArrayList arrayList = new ArrayList();
        Iterator<RedPaper> it = this.f76247m.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPuid());
        }
        return arrayList;
    }

    /* renamed from: q5 */
    public final void m82129q5(boolean pull) {
        this.f76240f.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m82125l5(int loaderId, Result result) {
        if (loaderId != 61702) {
            return;
        }
        if (result.getStatus() == 1) {
            ListData listData = (ListData) result.getData();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listData.getList());
            if (arrayList.size() == 0) {
                this.f76237c.setVisibility(8);
                this.f76241g.setVisibility(0);
                return;
            }
            this.f76237c.setVisibility(0);
            this.f76241g.setVisibility(8);
            this.f76247m.addAll(arrayList);
            this.f76248n.notifyDataSetChanged();
            int pageCount = listData.getPageCount();
            if (pageCount == 1) {
                this.f76238d.setLoadEnable(false);
            } else {
                this.f76238d.setLoadEnable(true);
            }
            if (this.f76249o >= pageCount) {
                this.f76238d.m41390f();
                if (this.f76247m.isEmpty()) {
                    this.f76238d.setLoadEnable(false);
                }
            } else {
                this.f76238d.m41392h();
            }
        } else {
            if (this.f76247m.isEmpty()) {
                this.f76240f.setVisibility(0);
                this.f76240f.setOnClickListener(new ViewOnClickListenerC20759e());
            } else {
                this.f76238d.m41392h();
            }
            C6518a.m23606k(this, result.getMessage()).m23623s();
        }
        m82126n5();
        this.f76249o++;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final void m82127i5(RedPaper redPaper, boolean remove) {
        ValidateFriendActivity.m100022q5(this, f76233r, redPaper.getUid(), remove);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61703 && resultCode == -1) {
            this.f76248n.notifyDataSetChanged();
        }
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (loaderId != 61702) {
            return;
        }
        DataParser.parseList(context, result, RedPaper.class);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_red_paper_list);
        Bundle extras = getIntent().getExtras();
        this.f76242h = extras.getString("byUid");
        this.f76243i = extras.getString("byPuid");
        this.f76244j = extras.getInt("category");
        this.f76245k = extras.getString("sid");
        this.f76246l = extras.getInt("redPaperCount");
        initView();
        m82129q5(false);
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

    /* renamed from: s5 */
    public final void m82130s5(RedPaper redPaper) {
        C37762k.m155293c(this, redPaper.getUid(), redPaper.getPuid());
    }
}
