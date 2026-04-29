package com.chaoxing.mobile.notify.p239ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.notify.bean.DataInfo;
import com.chaoxing.mobile.notify.bean.ExternalReadDetailsInfo;
import com.chaoxing.mobile.notify.bean.PageInfo;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.mobile.notify.viewmodel.ExternalReadViewModel;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ExternalReadActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: r */
    public static final int f70191r = 20;

    /* renamed from: a */
    public ViewTopicListFooter f70192a;

    /* renamed from: b */
    public View f70193b;

    /* renamed from: c */
    public TextView f70194c;

    /* renamed from: d */
    public TextView f70195d;

    /* renamed from: e */
    public PullToRefreshListView f70196e;

    /* renamed from: f */
    public C19613i f70197f;

    /* renamed from: g */
    public ExternalReadViewModel f70198g;

    /* renamed from: h */
    public LiveData<TListNewData<ExternalReadDetailsInfo>> f70199h;

    /* renamed from: i */
    public List<ExternalReadDetailsInfo> f70200i;

    /* renamed from: j */
    public String f70201j = "";

    /* renamed from: k */
    public String f70202k = "";

    /* renamed from: l */
    public String f70203l = "";

    /* renamed from: m */
    public boolean f70204m = false;

    /* renamed from: n */
    public int f70205n = 0;

    /* renamed from: o */
    public String f70206o = "";

    /* renamed from: p */
    public ViewTopicListFooter.InterfaceC15833c f70207p = new C19195b();

    /* renamed from: q */
    public AbsListView.OnScrollListener f70208q = new C19196c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ExternalReadActivity$a */
    public class C19194a implements Observer<TListNewData<ExternalReadDetailsInfo>> {
        public C19194a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TListNewData<ExternalReadDetailsInfo> pExternalReadListInfoTData) {
            if (pExternalReadListInfoTData.getResult() == 1) {
                ExternalReadActivity.this.f70193b.setVisibility(8);
                ExternalReadActivity.this.f70192a.m61058g();
                DataInfo data = pExternalReadListInfoTData.getData();
                if (data != null) {
                    List list = data.getList();
                    PageInfo poff = data.getPoff();
                    if (ExternalReadActivity.this.f70204m) {
                        ExternalReadActivity.this.f70200i.clear();
                    }
                    if (list != null) {
                        ExternalReadActivity.this.f70200i.addAll(list);
                    }
                    if (ExternalReadActivity.this.f70197f != null) {
                        ExternalReadActivity.this.f70197f.notifyDataSetChanged();
                    }
                    if (poff != null) {
                        int lastPage = poff.getLastPage();
                        ExternalReadActivity.this.f70206o = poff.getLastValue() + "";
                        if (lastPage == 1) {
                            ExternalReadActivity.this.f70205n = 0;
                            if (list != null && !list.isEmpty()) {
                                ExternalReadActivity.this.f70192a.m61059h(false, true);
                            } else {
                                ExternalReadActivity.this.f70192a.m61059h(false, false);
                            }
                        } else {
                            ExternalReadActivity.this.f70205n = 5;
                            ExternalReadActivity.this.f70192a.m61059h(true, false);
                        }
                    }
                }
                if (ExternalReadActivity.this.f70196e.m107122f()) {
                    ExternalReadActivity.this.f70204m = false;
                    ExternalReadActivity.this.f70196e.m107125i();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ExternalReadActivity$b */
    public class C19195b implements ViewTopicListFooter.InterfaceC15833c {
        public C19195b() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            ExternalReadActivity externalReadActivity = ExternalReadActivity.this;
            externalReadActivity.m75620i5(3, externalReadActivity.f70201j);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ExternalReadActivity$c */
    public class C19196c implements AbsListView.OnScrollListener {
        public C19196c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (ExternalReadActivity.this.f70192a.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                ExternalReadActivity.this.f70192a.m61059h(false, true);
            } else {
                ExternalReadActivity.this.f70192a.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && ExternalReadActivity.this.f70192a.getState() == 0 && ExternalReadActivity.this.f70192a.m61057f()) {
                ExternalReadActivity.this.f70192a.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.ExternalReadActivity$d */
    public final class C19197d implements PullToRefreshListView.InterfaceC26152c {
        public C19197d() {
        }

        public /* synthetic */ C19197d(ExternalReadActivity externalReadActivity, C19194a c19194a) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            ExternalReadActivity.this.f70204m = true;
            ExternalReadActivity.this.f70205n = 0;
            ExternalReadActivity externalReadActivity = ExternalReadActivity.this;
            externalReadActivity.m75620i5(3, externalReadActivity.f70201j);
        }
    }

    private void initView() {
        this.f70193b = findViewById(C8207R.id.viewLoading);
        TextView textView = (TextView) findViewById(C8207R.id.btnLeft);
        this.f70194c = textView;
        textView.setVisibility(0);
        this.f70194c.setOnClickListener(this);
        this.f70195d = (TextView) findViewById(C8207R.id.tvTitle);
        this.f70196e = (PullToRefreshListView) findViewById(C8207R.id.lv_external);
        this.f70197f = new C19613i(this);
    }

    /* renamed from: j5 */
    private void m75619j5() {
        this.f70196e.setOnScrollListener(this.f70208q);
        this.f70192a.setTopicListFooterListener(this.f70207p);
        this.f70196e.setOnRefreshListener(new C19197d(this, null));
    }

    /* renamed from: i5 */
    public final void m75620i5(int type, String pSid) {
        ExternalReadActivity externalReadActivity;
        this.f70193b.setVisibility(0);
        if (this.f70205n <= 0) {
            this.f70199h = this.f70198g.m77443a(this, type + "", pSid, this.f70203l, "", "20");
            externalReadActivity = this;
        } else {
            externalReadActivity = this;
            externalReadActivity.f70199h = this.f70198g.m77443a(externalReadActivity, type + "", pSid, this.f70203l, externalReadActivity.f70206o, "20");
        }
        externalReadActivity.f70199h.observe(this, new C19194a());
    }

    private void initData() {
        Bundle extras = getIntent().getExtras();
        this.f70201j = extras.getString("sid", "");
        this.f70202k = extras.getString("sName", "");
        this.f70203l = extras.getString("browserType", "");
        this.f70200i = new ArrayList();
        this.f70195d.setText(this.f70202k + "");
        this.f70196e.mo107119c();
        this.f70197f.m77393a(this.f70200i);
        this.f70196e.setAdapter((BaseAdapter) this.f70197f);
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this);
        this.f70192a = viewTopicListFooter;
        viewTopicListFooter.m61055d(getString(C8207R.string.public_list_no_more_hint));
        this.f70196e.addFooterView(this.f70192a);
        m75620i5(3, this.f70201j);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View pView) {
        NBSActionInstrumentation.onClickEventEnter(pView);
        finish();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f70198g = (ExternalReadViewModel) new ViewModelProvider(this).get(ExternalReadViewModel.class);
        setContentView(C8207R.layout.activity_externalread);
        initView();
        initData();
        m75619j5();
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
}
