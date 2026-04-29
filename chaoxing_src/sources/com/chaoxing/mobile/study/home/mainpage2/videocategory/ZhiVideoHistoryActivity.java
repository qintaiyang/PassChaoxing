package com.chaoxing.mobile.study.home.mainpage2.videocategory;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.videocategory.ZhiVideoHistoryActivity;
import com.chaoxing.mobile.study.home.mainpage2.videocategory.adapter.ZhiVideoHistoryAdapter;
import com.chaoxing.mobile.study.home.mainpage2.videocategory.viewmodel.ZhiVideoHistoryViewModel;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.ZhiVideoDetailActivity;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.Param4History;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.ZhiVideoDetailParams;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView;
import com.fanzhou.loader.Result;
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
public class ZhiVideoHistoryActivity extends BaseActivity implements InterfaceC37621c, CToolbar.InterfaceC8173c, SwipeRecyclerView.InterfaceC32249g {

    /* renamed from: a */
    public CToolbar f83095a;

    /* renamed from: b */
    public LoadMoreFooter f83096b;

    /* renamed from: c */
    public MainSwipeRecyclerView f83097c;

    /* renamed from: d */
    public LinearLayoutManager f83098d;

    /* renamed from: e */
    public ZhiVideoHistoryAdapter f83099e;

    /* renamed from: f */
    public ZhiVideoHistoryViewModel f83100f;

    /* renamed from: g */
    public TextView f83101g;

    /* renamed from: h */
    public final RecyclerView.OnScrollListener f83102h = new C22523a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videocategory.ZhiVideoHistoryActivity$a */
    public class C22523a extends RecyclerView.OnScrollListener {
        public C22523a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            ZhiVideoHistoryActivity.this.m89957a5();
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m89952T4(ZhiVideoHistoryActivity zhiVideoHistoryActivity, boolean z11, Result result) {
        if (result != null) {
            zhiVideoHistoryActivity.getClass();
            if (result.getResult() == 1) {
                zhiVideoHistoryActivity.f83101g.setVisibility((z11 || !(result.getData() == null || ((List) result.getData()).isEmpty())) ? 8 : 0);
                zhiVideoHistoryActivity.f83099e.m89965p((List) result.getData(), z11);
                zhiVideoHistoryActivity.f83097c.m90303L(false, !zhiVideoHistoryActivity.f83100f.m89969c());
                zhiVideoHistoryActivity.f83097c.stopScroll();
                return;
            }
        }
        zhiVideoHistoryActivity.f83097c.m90302K();
        zhiVideoHistoryActivity.m89957a5();
        if ((!z11) && (result != null)) {
            C6518a.m23606k(zhiVideoHistoryActivity, result.getMessage()).m23623s();
        }
    }

    private void initData() {
        m89956W4(false);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m89956W4(true);
    }

    /* renamed from: X4 */
    private void m89954X4() {
        this.f83095a.setOnActionClickListener(this);
        this.f83096b.mo31679a(this);
        this.f83097c.setLoadMoreListener(this);
        this.f83097c.addOnScrollListener(this.f83102h);
    }

    /* renamed from: b5 */
    public static void m89955b5(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ZhiVideoHistoryActivity.class));
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f83095a = cToolbar;
        cToolbar.setTitle("观看历史");
        TextView textView = (TextView) findViewById(C8207R.id.tv_empty);
        this.f83101g = textView;
        textView.setText("暂无播放记录");
        MainSwipeRecyclerView mainSwipeRecyclerView = (MainSwipeRecyclerView) findViewById(C8207R.id.rv_history);
        this.f83097c = mainSwipeRecyclerView;
        mainSwipeRecyclerView.m90304M();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        this.f83098d = linearLayoutManager;
        this.f83097c.setLayoutManager(linearLayoutManager);
        this.f83097c.setOnItemClickListener(this);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f83096b = loadMoreFooter;
        loadMoreFooter.setContentColor(Color.parseColor("#FFFFFF"));
        this.f83097c.m131438b(this.f83096b);
        this.f83097c.setLoadMoreView(this.f83096b);
        this.f83097c.setAutoLoadMore(true);
        this.f83096b.m31681c();
        ZhiVideoHistoryAdapter zhiVideoHistoryAdapter = new ZhiVideoHistoryAdapter(this);
        this.f83099e = zhiVideoHistoryAdapter;
        this.f83097c.setAdapter(zhiVideoHistoryAdapter);
    }

    /* renamed from: W4 */
    public final void m89956W4(final boolean isLoadMore) {
        this.f83100f.m89968b().observe(this, new Observer() { // from class: sn.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ZhiVideoHistoryActivity.m89952T4(this.f146074a, isLoadMore, (Result) obj);
            }
        });
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        VideoItem videoItemM89964o = this.f83099e.m89964o(adapterPosition);
        if (videoItemM89964o != null) {
            m89958c5(videoItemM89964o, adapterPosition);
        }
    }

    /* renamed from: a5 */
    public final void m89957a5() {
        if (this.f83099e.getItemCount() == 0) {
            this.f83096b.m31681c();
            return;
        }
        if (this.f83097c.getAdapter() != null) {
            int itemCount = this.f83097c.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = this.f83098d.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - this.f83098d.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f83096b.m31681c();
            } else {
                this.f83096b.m31683e();
            }
        }
    }

    /* renamed from: c5 */
    public final void m89958c5(VideoItem videoItem, int position) {
        ZhiVideoDetailParams zhiVideoDetailParams = new ZhiVideoDetailParams();
        zhiVideoDetailParams.setUuid(videoItem.getUuid());
        zhiVideoDetailParams.setLastPage(this.f83100f.f83118a);
        zhiVideoDetailParams.setLastValue(this.f83100f.f83119b);
        float aspectRatio = videoItem.getAspectRatio();
        if (aspectRatio > 0.0f) {
            zhiVideoDetailParams.setAspectRatio(aspectRatio);
        }
        zhiVideoDetailParams.setParam4History(new Param4History());
        ZhiVideoDetailActivity.m89976Y5(this, zhiVideoDetailParams, this.f83099e.m89963n(position));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activitiy_main_video_history);
        this.f83100f = (ZhiVideoHistoryViewModel) new ViewModelProvider(this).get(ZhiVideoHistoryViewModel.class);
        initView();
        m89954X4();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
