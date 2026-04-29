package com.chaoxing.mobile.study.home.mainpage2.videodetail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ci.C3193a;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.group.p230ui.TopicVideoReplyEditorFragment;
import com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment;
import com.chaoxing.mobile.group.zhi.bean.ReplyInfoBean;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.MainZhiVideoFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.ZhiVideoListViewModel;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.ZhiVideoDetailActivity;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.Param4Main;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.bean.ZhiVideoDetailParams;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.player.ZhiVideoView;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.viewmodel.ZhiVideoDetailViewModel;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.widget.VideoCollapsingToolbarLayout;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.widget.VideoOptionButton;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.webkit.layer.data.VideoData;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.google.android.material.appbar.AppBarLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import ie.C33962h;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import m30.InterfaceC37621c;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p20.C38876c;
import p770mj.C37762k;
import p927rn.DialogC39589a;
import r40.InterfaceC39432g;
import vn.C40773h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoDetailActivity extends BaseActivity implements View.OnClickListener, SwipeRecyclerView.InterfaceC32249g, InterfaceC22551a {

    /* renamed from: M */
    public static final int f83120M = 64001;

    /* renamed from: A */
    public ZhiVideoListViewModel f83121A;

    /* renamed from: B */
    public ZhiVideoDetailParams f83122B;

    /* renamed from: C */
    public VideoItem f83123C;

    /* renamed from: D */
    public ZhiVideoCommentFragment f83124D;

    /* renamed from: E */
    public ReplyInfoBean f83125E;

    /* renamed from: F */
    public int f83126F;

    /* renamed from: G */
    public int f83127G = 1;

    /* renamed from: H */
    public final AppBarLayout.OnOffsetChangedListener f83128H = new C22527b();

    /* renamed from: I */
    @SuppressLint({"SimpleDateFormat"})
    public final SimpleDateFormat f83129I = new SimpleDateFormat("MM-dd HH:mm");

    /* renamed from: J */
    public final InterfaceC37621c f83130J = new C22529d();

    /* renamed from: K */
    public final ZhiVideoListAdapter.InterfaceC22500a f83131K = new C22530e();

    /* renamed from: L */
    public final RecyclerView.OnScrollListener f83132L = new C22531f();

    /* renamed from: a */
    public AppBarLayout f83133a;

    /* renamed from: b */
    public VideoCollapsingToolbarLayout f83134b;

    /* renamed from: c */
    public ZhiVideoView f83135c;

    /* renamed from: d */
    public RelativeLayout f83136d;

    /* renamed from: e */
    public ImageView f83137e;

    /* renamed from: f */
    public TextView f83138f;

    /* renamed from: g */
    public TextView f83139g;

    /* renamed from: h */
    public TextView f83140h;

    /* renamed from: i */
    public TextView f83141i;

    /* renamed from: j */
    public ImageView f83142j;

    /* renamed from: k */
    public TextView f83143k;

    /* renamed from: l */
    public TextView f83144l;

    /* renamed from: m */
    public View f83145m;

    /* renamed from: n */
    public VideoOptionButton f83146n;

    /* renamed from: o */
    public VideoOptionButton f83147o;

    /* renamed from: p */
    public VideoOptionButton f83148p;

    /* renamed from: q */
    public VideoOptionButton f83149q;

    /* renamed from: r */
    public TextView f83150r;

    /* renamed from: s */
    public ImageView f83151s;

    /* renamed from: t */
    public ImageView f83152t;

    /* renamed from: u */
    public TextView f83153u;

    /* renamed from: v */
    public MainSwipeRecyclerView f83154v;

    /* renamed from: w */
    public LinearLayoutManager f83155w;

    /* renamed from: x */
    public LoadMoreFooter f83156x;

    /* renamed from: y */
    public ZhiVideoListAdapter f83157y;

    /* renamed from: z */
    public ZhiVideoDetailViewModel f83158z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.ZhiVideoDetailActivity$a */
    public class C22526a extends AppBarLayout.Behavior.DragCallback {
        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
        public boolean canDrag(@NonNull AppBarLayout appBarLayout) {
            return false;
        }

        public C22526a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.ZhiVideoDetailActivity$b */
    public class C22527b implements AppBarLayout.OnOffsetChangedListener {
        public C22527b() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
            if (ZhiVideoDetailActivity.this.f83127G > 0 || ZhiVideoDetailActivity.this.f83127G != verticalOffset) {
                ZhiVideoDetailActivity.this.f83127G = verticalOffset;
                ViewGroup.LayoutParams layoutParams = ZhiVideoDetailActivity.this.f83135c.getLayoutParams();
                layoutParams.height = appBarLayout.getMeasuredHeight() + verticalOffset;
                ZhiVideoDetailActivity.this.f83135c.setLayoutParams(layoutParams);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.ZhiVideoDetailActivity$c */
    public class C22528c implements ZhiVideoCommentFragment.InterfaceC16055q {

        /* renamed from: a */
        public final /* synthetic */ ZhiVideoCommentFragment f83161a;

        @Override // com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment.InterfaceC16055q
        /* renamed from: d */
        public void mo62149d(int show) {
            if (show == 1) {
                ZhiVideoDetailActivity.this.f83145m.setVisibility(8);
            } else {
                ZhiVideoDetailActivity.this.f83145m.setVisibility(0);
            }
        }

        public C22528c(final ZhiVideoCommentFragment val$fragment) {
            this.f83161a = val$fragment;
        }

        @Override // com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment.InterfaceC16055q
        /* renamed from: a */
        public void mo62146a(ReplyInfoBean replyInfoBean, int count) {
            ZhiVideoDetailActivity.this.f83125E = replyInfoBean;
            ZhiVideoDetailActivity.this.f83126F = count;
            ZhiVideoDetailActivity.this.m89998I5(2, false);
        }

        @Override // com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment.InterfaceC16055q
        /* renamed from: b */
        public void mo62147b() {
            ZhiVideoDetailActivity.this.getSupportFragmentManager().beginTransaction().remove(this.f83161a).commitAllowingStateLoss();
        }

        @Override // com.chaoxing.mobile.group.zhi.ZhiVideoCommentFragment.InterfaceC16055q
        /* renamed from: c */
        public void mo62148c() {
            ZhiVideoDetailActivity.this.getSupportFragmentManager().beginTransaction().remove(this.f83161a).commitAllowingStateLoss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.ZhiVideoDetailActivity$d */
    public class C22529d implements InterfaceC37621c {
        public C22529d() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            VideoItem videoItemM89841o = ZhiVideoDetailActivity.this.f83157y.m89841o(adapterPosition);
            if (videoItemM89841o != null) {
                C40773h.m165641c(ZhiVideoDetailActivity.this.f83157y.m89840n(adapterPosition));
                ZhiVideoDetailActivity.this.m89992C5(videoItemM89841o.getUuid());
                ZhiVideoDetailActivity.this.m90010X5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.ZhiVideoDetailActivity$e */
    public class C22530e implements ZhiVideoListAdapter.InterfaceC22500a {
        public C22530e() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m90023a(C22530e c22530e, VideoItem videoItem, int i11) {
            if (i11 == 0) {
                ZhiVideoDetailActivity.this.mo90003P3(videoItem);
                return;
            }
            if (i11 == 1) {
                ZhiVideoDetailActivity.this.m90022z5(videoItem);
            } else if (i11 == 2) {
                ZhiVideoDetailActivity.this.mo89997I0(videoItem);
            } else {
                c22530e.getClass();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter.InterfaceC22500a
        /* renamed from: Z5 */
        public void mo89833Z5(final VideoItem videoItem) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new DialogC39589a.c(C8207R.drawable.ic_main_option_forward, ResourceSelectorFragment.f79085W0));
            arrayList.add(new DialogC39589a.c(C8207R.drawable.ic_main_option_collect, "收藏"));
            arrayList.add(new DialogC39589a.c(C8207R.drawable.ic_main_option_report, "举报"));
            DialogC39589a dialogC39589a = new DialogC39589a(ZhiVideoDetailActivity.this);
            dialogC39589a.m160579f(new DialogC39589a.a() { // from class: vn.g
                @Override // p927rn.DialogC39589a.a
                /* renamed from: a */
                public final void mo160016a(int i11) {
                    ZhiVideoDetailActivity.C22530e.m90023a(this.f148461a, videoItem, i11);
                }
            });
            dialogC39589a.m160580g(arrayList);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter.InterfaceC22500a
        /* renamed from: j4 */
        public void mo89835j4(VideoItem videoItem) {
            if (videoItem != null) {
                C37762k.m155294d(ZhiVideoDetailActivity.this, videoItem.getCreatorPuid());
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.video.adapter.ZhiVideoListAdapter.InterfaceC22500a
        /* renamed from: c9 */
        public void mo89834c9(VideoItem videoItem) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.videodetail.ZhiVideoDetailActivity$f */
    public class C22531f extends RecyclerView.OnScrollListener {
        public C22531f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            ZhiVideoDetailActivity.this.m89971R5();
        }
    }

    /* renamed from: G5 */
    private void m89970G5() {
        this.f83135c.setPlayerEventCallback(this);
        this.f83145m.setOnClickListener(this);
        this.f83136d.setOnClickListener(this);
        this.f83140h.setOnClickListener(this);
        this.f83142j.setOnClickListener(this);
        this.f83146n.setOnClickListener(this);
        this.f83148p.setOnClickListener(this);
        this.f83149q.setOnClickListener(this);
        this.f83152t.setOnClickListener(this);
        this.f83151s.setOnClickListener(this);
        this.f83153u.setOnClickListener(this);
        this.f83154v.setLoadMoreListener(this);
        this.f83154v.addOnScrollListener(this.f83132L);
        this.f83156x.mo31679a(this);
        this.f83157y.m89845s(this.f83131K);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R5 */
    public void m89971R5() {
        if (this.f83157y.getItemCount() == 0) {
            this.f83156x.m31681c();
            return;
        }
        if (this.f83154v.getAdapter() != null) {
            int itemCount = this.f83154v.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = this.f83155w.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - this.f83155w.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f83156x.m31681c();
            } else {
                this.f83156x.m31683e();
            }
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m89973U4(ZhiVideoDetailActivity zhiVideoDetailActivity, Result result) {
        if (result != null) {
            zhiVideoDetailActivity.getClass();
            if (result.getResult() == 1) {
                zhiVideoDetailActivity.f83157y.m89844r((List) result.getData(), true);
                zhiVideoDetailActivity.f83154v.m90303L(false, !zhiVideoDetailActivity.f83121A.m89941h());
                zhiVideoDetailActivity.f83154v.stopScroll();
                return;
            }
        }
        zhiVideoDetailActivity.f83154v.m90302K();
        zhiVideoDetailActivity.m89971R5();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m89974W4(ZhiVideoDetailActivity zhiVideoDetailActivity, Boolean bool) {
        if (Boolean.TRUE == bool) {
            C6518a.m23606k(zhiVideoDetailActivity, zhiVideoDetailActivity.getString(C8207R.string.shot_image_save)).m23623s();
        } else {
            zhiVideoDetailActivity.getClass();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m89975X4(ZhiVideoDetailActivity zhiVideoDetailActivity, VideoData videoData) {
        if (videoData == null) {
            zhiVideoDetailActivity.getClass();
            return;
        }
        zhiVideoDetailActivity.f83135c.m90143t(videoData);
        if (videoData.getResult() == 1) {
            zhiVideoDetailActivity.m90011Z5(zhiVideoDetailActivity.f83123C.getUuid());
        }
    }

    /* renamed from: Y5 */
    public static void m89976Y5(Context context, ZhiVideoDetailParams params, List<VideoItem> afterList) {
        Intent intent = new Intent(context, (Class<?>) ZhiVideoDetailActivity.class);
        intent.putExtra("params", params);
        C40773h.m165641c(afterList);
        context.startActivity(intent);
    }

    private void init() {
        this.f83158z = (ZhiVideoDetailViewModel) new ViewModelProvider(this).get(ZhiVideoDetailViewModel.class);
        this.f83121A = (ZhiVideoListViewModel) new ViewModelProvider(this).get(ZhiVideoListViewModel.class);
        EventBus.getDefault().register(this);
        ZhiVideoDetailParams zhiVideoDetailParams = (ZhiVideoDetailParams) getIntent().getParcelableExtra("params");
        this.f83122B = zhiVideoDetailParams;
        if (zhiVideoDetailParams == null) {
            zhiVideoDetailParams = new ZhiVideoDetailParams();
        }
        this.f83122B = zhiVideoDetailParams;
        this.f83121A.f83075a = zhiVideoDetailParams.getLastPage();
        this.f83121A.f83076b = this.f83122B.getLastValue();
    }

    private void initData() {
        m89992C5(this.f83122B.getUuid());
        m90010X5();
    }

    private void initView() {
        this.f83133a = (AppBarLayout) findViewById(C8207R.id.appbarLayout);
        this.f83134b = (VideoCollapsingToolbarLayout) findViewById(C8207R.id.collapsing_toolbar);
        this.f83135c = (ZhiVideoView) findViewById(C8207R.id.view_video);
        this.f83145m = findViewById(C8207R.id.reply_bg);
        View viewM89991A5 = m89991A5();
        MainSwipeRecyclerView mainSwipeRecyclerView = (MainSwipeRecyclerView) findViewById(C8207R.id.rv_video);
        this.f83154v = mainSwipeRecyclerView;
        mainSwipeRecyclerView.m90304M();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        this.f83155w = linearLayoutManager;
        this.f83154v.setLayoutManager(linearLayoutManager);
        this.f83154v.setOnItemClickListener(this.f83130J);
        this.f83154v.m131439c(viewM89991A5);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f83156x = loadMoreFooter;
        loadMoreFooter.setContentColor(Color.parseColor("#FFFFFF"));
        this.f83154v.m131438b(this.f83156x);
        this.f83154v.setLoadMoreView(this.f83156x);
        this.f83154v.setAutoLoadMore(true);
        this.f83156x.m31681c();
        ZhiVideoListAdapter zhiVideoListAdapter = new ZhiVideoListAdapter(this);
        this.f83157y = zhiVideoListAdapter;
        this.f83154v.setAdapter(zhiVideoListAdapter);
        m90001L5();
        m90002O5(this.f83122B.getAspectRatio());
    }

    /* renamed from: E5 */
    public final void m89993E5() {
        LiveData<Result<List<VideoItem>>> liveDataM89937d;
        if (this.f83121A.m89941h()) {
            return;
        }
        if (this.f83122B.getParam4Main() != null) {
            Param4Main param4Main = this.f83122B.getParam4Main();
            liveDataM89937d = this.f83121A.m89939f(param4Main.getBbsId(), param4Main.getLabelUuid());
        } else if (this.f83122B.getParam4History() != null) {
            liveDataM89937d = this.f83121A.m89938e();
        } else if (this.f83122B.getParam4PersonInfo() != null) {
            liveDataM89937d = this.f83121A.m89937d(this.f83122B.getParam4PersonInfo().getOtherPuid());
        } else {
            liveDataM89937d = null;
        }
        if (liveDataM89937d != null) {
            liveDataM89937d.observe(this, new Observer() { // from class: vn.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ZhiVideoDetailActivity.m89973U4(this.f148456a, (Result) obj);
                }
            });
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a
    /* renamed from: F3 */
    public void mo89994F3(final Bitmap bitmap) {
        new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: vn.e
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ZhiVideoDetailActivity.m89972T4(this.f148459a, bitmap, (Boolean) obj);
            }
        }, new InterfaceC39432g() { // from class: vn.f
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ZhiVideoDetailActivity.m89978b5((Throwable) obj);
            }
        });
    }

    /* renamed from: F5 */
    public final void m89995F5() {
        ZhiVideoCommentFragment zhiVideoCommentFragment = this.f83124D;
        if (zhiVideoCommentFragment == null || !zhiVideoCommentFragment.isAdded()) {
            return;
        }
        this.f83145m.setVisibility(8);
        TopicVideoReplyEditorFragment topicVideoReplyEditorFragment = this.f83124D.f57337D;
        if (topicVideoReplyEditorFragment != null) {
            topicVideoReplyEditorFragment.onBackPressed();
        }
        getSupportFragmentManager().beginTransaction().remove(this.f83124D).commitAllowingStateLoss();
    }

    /* renamed from: H5 */
    public final void m89996H5() {
        ZhiVideoView zhiVideoView = this.f83135c;
        if (zhiVideoView != null) {
            zhiVideoView.m90140q();
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a
    /* renamed from: I0 */
    public void mo89997I0(VideoItem videoItem) {
        Intent intent = new Intent(this, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", "webURL");
        bundle.putString("sourceIdstr", videoItem.getUuid());
        bundle.putString("sourceContent", videoItem.getWebUrl());
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: I5 */
    public final void m89998I5(int type, boolean directReply) {
        if (this.f83123C == null) {
            return;
        }
        findViewById(C8207R.id.fl_container).setVisibility(0);
        Bundle bundle = new Bundle();
        if (type == 2) {
            bundle.putParcelable("replyInfoBean", (Parcelable) C22765e0.m91329a(this.f83125E));
            bundle.putInt("subReplyCount", this.f83126F);
        }
        bundle.putBoolean("direct_reply", directReply);
        bundle.putParcelable("videoItemBean", this.f83123C);
        this.f83124D = ZhiVideoCommentFragment.m62089qa(bundle);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f83124D).commitAllowingStateLoss();
        m90005T5(this.f83124D);
    }

    /* renamed from: J5 */
    public final void m89999J5() {
        float f11;
        if (this.f83123C.getAttVideoInfo() != null) {
            int videoWidth = this.f83123C.getAttVideoInfo().getVideoWidth();
            int videoHeight = this.f83123C.getAttVideoInfo().getVideoHeight();
            f11 = (videoWidth <= 0 || videoHeight <= videoWidth) ? 1.7777778f : (videoWidth * 1.0f) / videoHeight;
        } else {
            f11 = 0.0f;
        }
        m90002O5(f11);
        this.f83135c.setVideoInfo(this.f83123C);
        if (C33960f.m137142r(this)) {
            mo90013g0();
        }
    }

    /* renamed from: K5 */
    public final void m90000K5() {
        if (this.f83123C == null) {
            this.f83140h.setVisibility(8);
            return;
        }
        boolean zM98822j0 = C24207u.m98746M(this).m98822j0(this.f83123C.getCreatorPuid());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(zM98822j0 ? "#CCCCCC" : WheelView.f45509w));
        gradientDrawable.setCornerRadius(C6514d.m23592a(this, 13.0f));
        gradientDrawable.setShape(0);
        this.f83140h.setBackground(gradientDrawable);
        this.f83140h.setText(zM98822j0 ? "已关注" : "+ 关注");
        this.f83140h.setVisibility(0);
    }

    /* renamed from: L5 */
    public final void m90001L5() {
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) this.f83133a.getLayoutParams();
        AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) layoutParams.getBehavior();
        if (behavior == null) {
            behavior = new AppBarLayout.Behavior();
            layoutParams.setBehavior(behavior);
            this.f83133a.setLayoutParams(layoutParams);
        }
        behavior.setDragCallback(new C22526a());
    }

    /* renamed from: O5 */
    public final void m90002O5(float aspectRatio) {
        ViewGroup.LayoutParams layoutParams = this.f83135c.getLayoutParams();
        layoutParams.height = -1;
        this.f83135c.setLayoutParams(layoutParams);
        this.f83133a.removeOnOffsetChangedListener(this.f83128H);
        this.f83127G = 1;
        if (aspectRatio <= 0.0f || aspectRatio > 1.0f) {
            this.f83134b.setAspectRatio(aspectRatio);
        } else {
            this.f83134b.setAspectRatio(aspectRatio);
            this.f83133a.addOnOffsetChangedListener(this.f83128H);
        }
    }

    /* renamed from: T5 */
    public final void m90005T5(ZhiVideoCommentFragment fragment) {
        fragment.m62102Aa(new C22528c(fragment));
    }

    /* renamed from: V5 */
    public final void m90008V5() {
        VideoItem videoItem = this.f83123C;
        if (videoItem != null) {
            this.f83146n.setImage(videoItem.getIsPraise() == 1 ? C8207R.drawable.ic_main_video_has_praise : C8207R.drawable.ic_main_video_praise);
            this.f83146n.m90151b(this.f83123C.getPraiseCount() + "", Color.parseColor(this.f83123C.getIsPraise() == 1 ? WheelView.f45509w : "#999999"));
            this.f83146n.setVisibility(0);
        }
    }

    /* renamed from: W5 */
    public final void m90009W5() {
        VideoItem videoItem = this.f83123C;
        if (videoItem != null) {
            C33962h.m137153b(this, videoItem.getCreatorPhoto(), this.f83137e, C25727R.drawable.icon_user_head_portrait);
            this.f83138f.setText(this.f83123C.getCreatorName());
            this.f83139g.setText("粉丝");
            this.f83141i.setText(this.f83123C.getTitle());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f83123C.getUsageCount());
            sb2.append("次观看");
            if (this.f83123C.getInsertTime() > 0) {
                sb2.append(" · ");
                sb2.append(this.f83129I.format(new Date(this.f83123C.getUpdateTime())));
                sb2.append("发布");
            }
            this.f83143k.setText(sb2.toString());
            this.f83144l.setText(this.f83123C.getIntroduce());
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a
    /* renamed from: g0 */
    public void mo90013g0() {
        VideoItem videoItem = this.f83123C;
        if (videoItem == null || videoItem.getAttVideoInfo() == null) {
            return;
        }
        this.f83121A.m89940g(this.f83123C.getAttVideoInfo().getObjectId2()).observe(this, new Observer() { // from class: vn.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ZhiVideoDetailActivity.m89975X4(this.f148457a, (VideoData) obj);
            }
        });
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return Color.parseColor("#000000");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ZhiVideoView zhiVideoView = this.f83135c;
        if (zhiVideoView == null || !zhiVideoView.m90134k()) {
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a
    /* renamed from: r1 */
    public VideoItem mo90016r1() {
        ZhiVideoListAdapter zhiVideoListAdapter = this.f83157y;
        if (zhiVideoListAdapter != null) {
            return zhiVideoListAdapter.m89841o(0);
        }
        return null;
    }

    /* renamed from: u5 */
    public final void m90017u5() {
        VideoItem videoItem = this.f83123C;
        if (videoItem != null) {
            C37762k.m155294d(this, videoItem.getCreatorPuid());
        }
    }

    /* renamed from: v5 */
    public final void m90018v5() {
        boolean z11 = this.f83142j.getRotation() == 0.0f || this.f83142j.getRotation() == 360.0f;
        this.f83142j.setRotation(z11 ? 180.0f : 360.0f);
        this.f83144l.setVisibility(z11 ? 0 : 8);
    }

    /* renamed from: w5 */
    public final void m90019w5() {
        String creatorPuid = this.f83123C.getCreatorPuid();
        ValidateFriendActivity.m100023s5(this, 64001, creatorPuid, C24207u.m98746M(this).m98822j0(creatorPuid));
    }

    /* renamed from: y5 */
    public final void m90021y5() {
        VideoItem videoItem = this.f83123C;
        if (videoItem != null) {
            if (videoItem.getIsPraise() == 1) {
                this.f83123C.setIsPraise(0);
                VideoItem videoItem2 = this.f83123C;
                videoItem2.setPraiseCount(videoItem2.getPraiseCount() - 1);
                m90008V5();
                this.f83158z.m90146c(this.f83123C.getUuid()).observe(this, new EmptyObserver());
                return;
            }
            this.f83123C.setIsPraise(1);
            VideoItem videoItem3 = this.f83123C;
            videoItem3.setPraiseCount(videoItem3.getPraiseCount() + 1);
            m90008V5();
            this.f83158z.m90148e(this.f83123C.getUuid()).observe(this, new EmptyObserver());
            C6518a.m23606k(this, "已收到你的点赞，谢谢!").m23623s();
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m89972T4(final ZhiVideoDetailActivity zhiVideoDetailActivity, Bitmap bitmap, Boolean bool) {
        zhiVideoDetailActivity.getClass();
        if (bool.booleanValue()) {
            zhiVideoDetailActivity.f83158z.m90149f(bitmap).observe(zhiVideoDetailActivity, new Observer() { // from class: vn.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ZhiVideoDetailActivity.m89974W4(this.f148455a, (Boolean) obj);
                }
            });
        } else {
            C6518a.m23606k(zhiVideoDetailActivity, zhiVideoDetailActivity.getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m89977a5(ZhiVideoDetailActivity zhiVideoDetailActivity, DataModel dataModel) {
        zhiVideoDetailActivity.getClass();
        if (dataModel == null) {
            return;
        }
        if (dataModel.getResult() == 1) {
            zhiVideoDetailActivity.f83123C = (VideoItem) dataModel.getData();
            zhiVideoDetailActivity.m89999J5();
            zhiVideoDetailActivity.m90007U5();
            return;
        }
        C6518a.m23606k(zhiVideoDetailActivity, dataModel.getErrorMsg()).m23623s();
    }

    /* renamed from: A5 */
    public final View m89991A5() {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.view_main_video_detail_header, (ViewGroup) null);
        this.f83136d = (RelativeLayout) viewInflate.findViewById(C8207R.id.rl_anchor_info);
        this.f83137e = (ImageView) viewInflate.findViewById(C8207R.id.iv_anchor_avatar);
        this.f83138f = (TextView) viewInflate.findViewById(C8207R.id.tv_anchor);
        this.f83139g = (TextView) viewInflate.findViewById(C8207R.id.tv_anchor_fans);
        this.f83140h = (TextView) viewInflate.findViewById(C8207R.id.tv_attention);
        this.f83141i = (TextView) viewInflate.findViewById(C8207R.id.tv_video_title);
        this.f83142j = (ImageView) viewInflate.findViewById(C8207R.id.iv_detail_arrow);
        this.f83143k = (TextView) viewInflate.findViewById(C8207R.id.tv_video_desc);
        this.f83144l = (TextView) viewInflate.findViewById(C8207R.id.tv_video_desc2);
        VideoOptionButton videoOptionButton = (VideoOptionButton) viewInflate.findViewById(C8207R.id.bt_zan);
        this.f83146n = videoOptionButton;
        videoOptionButton.setVisibility(8);
        VideoOptionButton videoOptionButton2 = (VideoOptionButton) viewInflate.findViewById(C8207R.id.bt_cai);
        this.f83147o = videoOptionButton2;
        videoOptionButton2.setVisibility(8);
        VideoOptionButton videoOptionButton3 = (VideoOptionButton) viewInflate.findViewById(C8207R.id.bt_collect);
        this.f83148p = videoOptionButton3;
        videoOptionButton3.setImage(C8207R.drawable.ic_main_video_collect);
        this.f83148p.setDesc("收藏");
        VideoOptionButton videoOptionButton4 = (VideoOptionButton) viewInflate.findViewById(C8207R.id.bt_forward);
        this.f83149q = videoOptionButton4;
        videoOptionButton4.setImage(C8207R.drawable.ic_main_video_forward);
        this.f83149q.setDesc(ResourceSelectorFragment.f79085W0);
        this.f83150r = (TextView) viewInflate.findViewById(C8207R.id.tv_comment_num);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.iv_comment_arrow);
        this.f83151s = imageView;
        imageView.setVisibility(8);
        this.f83152t = (ImageView) viewInflate.findViewById(C8207R.id.iv_me_avatar);
        this.f83153u = (TextView) viewInflate.findViewById(C8207R.id.bt_comment);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F4F4F4"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(this, 4.0f));
        gradientDrawable.setShape(0);
        this.f83153u.setBackground(gradientDrawable);
        return viewInflate;
    }

    /* renamed from: C5 */
    public final void m89992C5(String uuid) {
        if (C33960f.m137127c(uuid)) {
            return;
        }
        this.f83158z.m90147d(MainZhiVideoFragment.f82983s, uuid).observe(this, new Observer() { // from class: vn.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ZhiVideoDetailActivity.m89977a5(this.f148458a, (DataModel) obj);
            }
        });
    }

    /* renamed from: P5 */
    public final void m90004P5() {
        int i11;
        C33962h.m137153b(this, AccountManager.m97946E().m97969F().getPic(), this.f83152t, C25727R.drawable.icon_user_head_portrait);
        VideoItem videoItem = this.f83123C;
        if (videoItem != null) {
            this.f83150r.setText(String.valueOf(videoItem.getCommentCount()));
            ImageView imageView = this.f83151s;
            if (this.f83123C.getCommentCount() > 0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            imageView.setVisibility(i11);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a
    /* renamed from: U3 */
    public void mo90006U3() {
        m89995F5();
    }

    /* renamed from: U5 */
    public final void m90007U5() {
        m90009W5();
        m90000K5();
        m90008V5();
        m90004P5();
    }

    /* renamed from: X5 */
    public final void m90010X5() {
        List<VideoItem> listM165640b = C40773h.m165640b();
        this.f83157y.m89844r(listM165640b, false);
        this.f83154v.m90303L(false, !this.f83121A.m89941h());
        if (listM165640b != null && listM165640b.size() < 5) {
            m89993E5();
        }
    }

    /* renamed from: Z5 */
    public final void m90011Z5(String uuid) {
        if (C33960f.m137137m(uuid)) {
            this.f83121A.m89942i(uuid).observe(this, new EmptyObserver());
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m89993E5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a
    /* renamed from: e0 */
    public void mo90012e0() {
        m89995F5();
        VideoItem videoItemMo90016r1 = mo90016r1();
        if (videoItemMo90016r1 != null) {
            C40773h.m165641c(this.f83157y.m89840n(0));
            this.f83123C = videoItemMo90016r1;
            m89999J5();
            m90007U5();
            m90010X5();
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a
    /* renamed from: j */
    public void mo90015j() {
        onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 64001 && resultCode == -1) {
            m90000K5();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        ZhiVideoCommentFragment zhiVideoCommentFragment;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137133i()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f83136d) {
            m90017u5();
        } else if (v11 == this.f83140h) {
            m90019w5();
        } else if (v11 == this.f83142j) {
            m90018v5();
        } else if (v11 == this.f83146n) {
            m90021y5();
        } else if (v11 == this.f83148p) {
            m90022z5(this.f83123C);
        } else if (v11 == this.f83149q) {
            mo90003P3(this.f83123C);
        } else if (v11 == this.f83152t) {
            m90020x5();
        } else if (v11 == this.f83153u) {
            m89998I5(1, true);
        } else if (v11 == this.f83151s) {
            m89998I5(1, false);
        } else {
            View view = this.f83145m;
            if (v11 == view && (zhiVideoCommentFragment = this.f83124D) != null && zhiVideoCommentFragment.f57337D != null) {
                view.setVisibility(8);
                this.f83124D.f57337D.onBackPressed();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_main_page_video_detail);
        init();
        initView();
        m89970G5();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        m89996H5();
        C40773h.m165639a();
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ZhiVideoView zhiVideoView = this.f83135c;
        if (zhiVideoView != null) {
            zhiVideoView.m90137n();
        }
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
        ZhiVideoView zhiVideoView = this.f83135c;
        if (zhiVideoView != null) {
            zhiVideoView.m90138o();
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void syncCommentNum(C3193a event) {
        if (event.m5542a() >= 0) {
            this.f83123C.setCommentCount(event.m5542a());
            m90004P5();
        }
    }

    /* renamed from: x5 */
    public final void m90020x5() {
        C37762k.m155294d(this, AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m89978b5(Throwable th2) {
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a
    /* renamed from: P3 */
    public void mo90003P3(VideoItem videoItem) {
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.videodetail.player.InterfaceC22551a
    /* renamed from: h3 */
    public void mo90014h3(VideoItem videoItem) {
    }

    /* renamed from: z5 */
    public final void m90022z5(VideoItem videoItem) {
    }
}
