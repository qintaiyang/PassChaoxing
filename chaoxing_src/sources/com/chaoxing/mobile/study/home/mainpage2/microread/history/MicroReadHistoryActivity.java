package com.chaoxing.mobile.study.home.mainpage2.microread.history;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage2.microread.history.adapter.MicroReadHistoryAdapter;
import com.chaoxing.mobile.study.home.mainpage2.microread.history.viewmodel.MicroReadHistoryViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroReadHistoryActivity extends BaseActivity implements SwipeRecyclerView.InterfaceC32249g {

    /* renamed from: a */
    public CToolbar f82800a;

    /* renamed from: b */
    public SwipeRecyclerView f82801b;

    /* renamed from: c */
    public LoadMoreFooter f82802c;

    /* renamed from: d */
    public View f82803d;

    /* renamed from: e */
    public MicroReadHistoryAdapter f82804e;

    /* renamed from: f */
    public MicroReadHistoryViewModel f82805f;

    /* renamed from: g */
    public final Observer<DataModel<List<RecommendData>>> f82806g = new C22457a();

    /* renamed from: h */
    public final CToolbar.InterfaceC8173c f82807h = new C22458b();

    /* renamed from: i */
    public final InterfaceC37621c f82808i = new C22459c();

    /* renamed from: j */
    public final RecyclerView.OnScrollListener f82809j = new C22460d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.history.MicroReadHistoryActivity$a */
    public class C22457a implements Observer<DataModel<List<RecommendData>>> {
        public C22457a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DataModel<List<RecommendData>> dataModel) {
            MicroReadHistoryActivity.this.f82803d.setVisibility(8);
            if (dataModel != null && dataModel.getResult() == 1) {
                MicroReadHistoryActivity.this.f82804e.notifyDataSetChanged();
            }
            MicroReadHistoryActivity.this.f82802c.mo31685g(false, !MicroReadHistoryActivity.this.f82805f.m89614e());
            MicroReadHistoryActivity.this.f82801b.m131417o(false, true ^ MicroReadHistoryActivity.this.f82805f.m89614e());
            MicroReadHistoryActivity.this.m89604g5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.history.MicroReadHistoryActivity$b */
    public class C22458b implements CToolbar.InterfaceC8173c {
        public C22458b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                MicroReadHistoryActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.history.MicroReadHistoryActivity$c */
    public class C22459c implements InterfaceC37621c {
        public C22459c() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            MicroReadHistoryActivity.this.m89606f5(MicroReadHistoryActivity.this.f82805f.m89611b(adapterPosition));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.history.MicroReadHistoryActivity$d */
    public class C22460d extends RecyclerView.OnScrollListener {
        public C22460d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            MicroReadHistoryActivity.this.m89604g5();
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m89605e5(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m89604g5() {
        if (this.f82802c == null) {
            return;
        }
        if (this.f82804e.getItemCount() == 0) {
            this.f82802c.m31681c();
            return;
        }
        MicroReadHistoryAdapter microReadHistoryAdapter = this.f82804e;
        if (microReadHistoryAdapter != null) {
            int itemCount = microReadHistoryAdapter.getItemCount();
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f82801b.getLayoutManager();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f82802c.m31681c();
            } else {
                this.f82802c.m31683e();
            }
        }
    }

    private void init() {
        this.f82800a.setTitle(C8207R.string.string_home_history_label);
        this.f82801b.setLayoutManager(new LinearLayoutManager(this));
        this.f82801b.setLoadMoreListener(this);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f82802c = loadMoreFooter;
        this.f82801b.m131409b(loadMoreFooter);
        this.f82801b.setLoadMoreView(this.f82802c);
        this.f82801b.setAutoLoadMore(true);
        this.f82802c.m31681c();
        MicroReadHistoryAdapter microReadHistoryAdapter = new MicroReadHistoryAdapter(this.f82805f.m89612c());
        this.f82804e = microReadHistoryAdapter;
        this.f82801b.setAdapter(microReadHistoryAdapter);
        this.f82805f.m89613d().observe(this, this.f82806g);
        m89605e5(false);
    }

    private void initView() {
        this.f82800a = (CToolbar) findViewById(C8207R.id.cb_top);
        this.f82801b = (SwipeRecyclerView) findViewById(C8207R.id.rv_list);
        this.f82803d = findViewById(C8207R.id.v_loading);
        this.f82800a.setOnActionClickListener(this.f82807h);
        this.f82801b.setOnItemClickListener(this.f82808i);
        this.f82801b.addOnScrollListener(this.f82809j);
    }

    /* renamed from: e5 */
    public void m89605e5(boolean isLoadMore) {
        if (!isLoadMore) {
            this.f82803d.setVisibility(0);
        }
        this.f82805f.m89615f();
    }

    /* renamed from: f5 */
    public final void m89606f5(RecommendData data) {
        Resource resource;
        if (data == null || (resource = data.getResource()) == null) {
            return;
        }
        C22300b.m88748d().m88759m(this, this, resource);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_mainpage_history);
        this.f82805f = (MicroReadHistoryViewModel) new ViewModelProvider(this).get(MicroReadHistoryViewModel.class);
        initView();
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C22300b.m88747c();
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
