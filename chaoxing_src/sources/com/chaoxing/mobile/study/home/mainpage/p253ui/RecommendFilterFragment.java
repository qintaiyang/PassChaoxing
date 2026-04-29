package com.chaoxing.mobile.study.home.mainpage.p253ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.C15859d2;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.chaoxing.mobile.study.home.mainpage.adapter.MainPageListAdapter;
import com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelSortType;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelTypes;
import com.chaoxing.mobile.study.home.mainpage.bean.ColumnData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse;
import com.chaoxing.mobile.study.home.mainpage.bean.ResponseData;
import com.chaoxing.mobile.study.home.mainpage.jsprotocal.C22256b;
import com.chaoxing.mobile.study.home.mainpage.jsprotocal.C22257c;
import com.chaoxing.mobile.study.home.mainpage.jsprotocal.C22258d;
import com.chaoxing.mobile.study.home.mainpage.jsprotocal.C22259e;
import com.chaoxing.mobile.study.home.mainpage.jsprotocal.C22260f;
import com.chaoxing.mobile.study.home.mainpage.p253ui.ViewOnClickListenerC22302d;
import com.chaoxing.mobile.study.home.mainpage.view.HomePageFloatButton;
import com.chaoxing.mobile.study.home.mainpage.view.HomePageSwipeRecyclerView;
import com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.RecommendViewModel;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import m30.InterfaceC37621c;
import p1021vm.InterfaceC40762a;
import p1021vm.InterfaceC40764c;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendFilterFragment extends BaseFragment implements SwipeRecyclerView.InterfaceC32249g, InterfaceC37621c, View.OnClickListener {

    /* renamed from: G */
    public static final int f82097G = 65284;

    /* renamed from: e */
    public Activity f82104e;

    /* renamed from: f */
    public CToolbar f82105f;

    /* renamed from: g */
    public HomePageFloatButton f82106g;

    /* renamed from: h */
    public HomePageSwipeRecyclerView f82107h;

    /* renamed from: i */
    public RecommendViewModel f82108i;

    /* renamed from: j */
    public MainPageListAdapter f82109j;

    /* renamed from: k */
    public LinearLayoutManager f82110k;

    /* renamed from: l */
    public LoadMoreFooter f82111l;

    /* renamed from: m */
    public RelativeLayout f82112m;

    /* renamed from: n */
    public TextView f82113n;

    /* renamed from: o */
    public RecommendFilterView f82114o;

    /* renamed from: p */
    public FrameLayout f82115p;

    /* renamed from: q */
    public RelativeLayout f82116q;

    /* renamed from: r */
    public TextView f82117r;

    /* renamed from: s */
    public RecommendFilterView f82118s;

    /* renamed from: u */
    public int f82120u;

    /* renamed from: v */
    public ViewOnClickListenerC22302d f82121v;

    /* renamed from: w */
    public RecommendData f82122w;

    /* renamed from: y */
    public Timer f82124y;

    /* renamed from: z */
    public C22298r f82125z;

    /* renamed from: t */
    public Handler f82119t = new Handler(Looper.getMainLooper());

    /* renamed from: x */
    public String[] f82123x = new String[3];

    /* renamed from: A */
    public Observer<RecommendResponse> f82098A = new C22292l();

    /* renamed from: B */
    public RecyclerView.OnScrollListener f82099B = new C22293m();

    /* renamed from: C */
    public InterfaceC40762a f82100C = new C22295o();

    /* renamed from: D */
    public InterfaceC40764c f82101D = new C22296p();

    /* renamed from: E */
    public ViewOnClickListenerC22302d.a f82102E = new C22283c();

    /* renamed from: F */
    public RecommmendWebHolder.InterfaceC22224e f82103F = new C22287g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$a */
    public class C22281a implements Observer<C32518b<TData<PraiseResult>>> {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f82126a;

        public C22281a(final RecommendData val$data) {
            this.f82126a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PraiseResult>> response) {
            TData<PraiseResult> tData;
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                RecommendFilterFragment.this.f82108i.m89044q(this.f82126a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$b */
    public class C22282b implements Observer<C32518b<TData<PraiseResult>>> {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f82128a;

        public C22282b(final RecommendData val$data) {
            this.f82128a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PraiseResult>> response) {
            TData<PraiseResult> tData;
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                RecommendFilterFragment.this.f82108i.m89034g(this.f82128a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$c */
    public class C22283c implements ViewOnClickListenerC22302d.a {
        public C22283c() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.ViewOnClickListenerC22302d.a
        /* renamed from: a */
        public void mo88665a() {
            if (RecommendFilterFragment.this.f82122w != null && RecommendType.InterfaceC22189g.f81785d.equals(RecommendFilterFragment.this.f82122w.getResourceType())) {
                Intent intent = new Intent(RecommendFilterFragment.this.getContext(), (Class<?>) GroupReportActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
                bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
                bundle.putString("type", "note");
                bundle.putString("sourceIdstr", RecommendFilterFragment.this.f82122w.getResourceId());
                intent.putExtra("args", bundle);
                RecommendFilterFragment.this.startActivity(intent);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.ViewOnClickListenerC22302d.a
        /* renamed from: b */
        public void mo88666b(int uninterestType) {
            RecommendFilterFragment recommendFilterFragment = RecommendFilterFragment.this;
            recommendFilterFragment.m88704R9(uninterestType, recommendFilterFragment.f82122w);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$d */
    public class C22284d implements Observer<C32518b<ResponseData>> {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f82131a;

        public C22284d(final RecommendData val$data) {
            this.f82131a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseData> response) {
            if (response.m132376g()) {
                ResponseData responseData = response.f125855c;
                if (responseData != null && responseData.isStatus()) {
                    RecommendFilterFragment.this.f82108i.m89037j().m88788m(this.f82131a);
                    RecommendFilterFragment.this.m88702O9();
                }
                RecommendFilterFragment.this.f82122w = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$e */
    public class C22285e implements Observer<C32518b<String>> {
        public C22285e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132376g()) {
                C6335d.m22919d().mo22952m("click dot" + response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$f */
    public class C22286f implements Observer<C32518b<String>> {
        public C22286f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132376g()) {
                C6335d.m22919d().mo22905d("dot", response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$g */
    public class C22287g implements RecommmendWebHolder.InterfaceC22224e {
        public C22287g() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder.InterfaceC22224e
        /* renamed from: a */
        public void mo88496a(WebView webView, List<InterfaceC23018e> jsExecutors) {
            jsExecutors.add(new C22256b(RecommendFilterFragment.this.getActivity(), RecommendFilterFragment.this, webView));
            jsExecutors.add(new C22257c(RecommendFilterFragment.this, webView));
            jsExecutors.add(new C22258d(RecommendFilterFragment.this, webView));
            jsExecutors.add(new C22259e(RecommendFilterFragment.this.getActivity(), RecommendFilterFragment.this, webView));
            jsExecutors.add(new C22260f(RecommendFilterFragment.this.getActivity(), webView));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$h */
    public class C22288h implements CToolbar.InterfaceC8173c {
        public C22288h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                RecommendFilterFragment.this.getActivity().finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$i */
    public class RunnableC22289i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC22289i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            RecommendFilterFragment.this.f82109j.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$j */
    public class C22290j implements C21593y.n {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f82137a;

        public C22290j(final ColumnData val$data) {
            this.f82137a = val$data;
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: a */
        public void mo85397a(String raw, Result result) {
            if (RecommendFilterFragment.this.isAdded() && result.getStatus() == 1) {
                C6518a.m23606k(RecommendFilterFragment.this.f82104e, result.getMessage()).m23623s();
                this.f82137a.setStatus(1);
                RecommendFilterFragment.this.m88702O9();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: b */
        public void mo85398b(String raw, String loading) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$k */
    public class C22291k implements C21593y.n {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f82139a;

        public C22291k(final ColumnData val$columnData) {
            this.f82139a = val$columnData;
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: a */
        public void mo85397a(String raw, Result result) {
            if (RecommendFilterFragment.this.isAdded() && result != null && result.getStatus() == 1) {
                C6518a.m23606k(RecommendFilterFragment.this.f82104e, result.getMessage()).m23623s();
                this.f82139a.setStatus(0);
                RecommendFilterFragment.this.m88702O9();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: b */
        public void mo85398b(String raw, String loading) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$l */
    public class C22292l implements Observer<RecommendResponse> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable RecommendResponse recommendData) {
            if (recommendData == null || recommendData.getData() == null) {
                if (!RecommendFilterFragment.this.f82108i.m89046s()) {
                    RecommendFilterFragment.this.f82108i.m89037j().m88790o(new ArrayList(), RecommendFilterFragment.this.f82108i.m89046s(), false);
                    RecommendFilterFragment.this.m88702O9();
                }
                RecommendFilterFragment.this.f82107h.m88820K();
                RecommendFilterFragment.this.m88713ca();
            } else {
                RecommendFilterFragment.this.f82108i.m89037j().m88790o(recommendData.getData(), RecommendFilterFragment.this.f82108i.m89046s(), false);
                RecommendFilterFragment.this.f82107h.m88821L(false, !RecommendFilterFragment.this.f82108i.m89045r());
                RecommendFilterFragment.this.m88702O9();
            }
            if (RecommendFilterFragment.this.f82108i.m89037j().m88779d() == 0) {
                RecommendFilterFragment.this.f82113n.setVisibility(0);
            } else {
                RecommendFilterFragment.this.f82113n.setVisibility(8);
            }
        }

        public C22292l() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$m */
    public class C22293m extends RecyclerView.OnScrollListener {
        public C22293m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            RecommendFilterFragment.this.m88713ca();
            RecommendFilterFragment.this.m88714da();
            RecommendFilterFragment.this.m88736ba();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$n */
    public class C22294n extends AbstractC22299a {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f82143a;

        public C22294n(final ColumnData val$data) {
            this.f82143a = val$data;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: f */
        public void mo59953f(String msg) {
            if (RecommendFilterFragment.this.isAdded()) {
                if (!C33960f.m137129e(msg)) {
                    C6518a.m23606k(RecommendFilterFragment.this.f82104e, msg).m23623s();
                }
                if (msg.equals("已加入过该小组") && this.f82143a.getStatus() == 0) {
                    this.f82143a.setStatus(1);
                    RecommendFilterFragment.this.m88702O9();
                }
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: g */
        public void mo59954g() {
            if (RecommendFilterFragment.this.isAdded()) {
                this.f82143a.setStatus(1);
                C6518a.m23606k(RecommendFilterFragment.this.f82104e, "欢迎加入" + this.f82143a.getInfo().getTitle() + "小组，快去留下你的足迹吧").m23623s();
                RecommendFilterFragment.this.m88702O9();
                GroupManager.m53092I(RecommendFilterFragment.this.f82104e).m53128Y(RecommendFilterFragment.this.f82104e, GroupManager.LoadMode.REFRESH);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: h */
        public void mo59955h(String msg) {
            if (RecommendFilterFragment.this.isAdded()) {
                if (C33960f.m137127c(msg)) {
                    msg = "请求发送失败";
                }
                C6518a.m23606k(RecommendFilterFragment.this.f82104e, msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: i */
        public void mo59956i(Group group, String msg) {
            if (RecommendFilterFragment.this.isAdded()) {
                if (C33960f.m137127c(msg)) {
                    msg = "您的申请已发送成功";
                }
                C6518a.m23606k(RecommendFilterFragment.this.f82104e, msg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$o */
    public class C22295o implements InterfaceC40762a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$o$a */
        public class a implements C10365p.a {

            /* renamed from: a */
            public final /* synthetic */ ColumnData f82146a;

            public a(final ColumnData val$data) {
                this.f82146a = val$data;
            }

            @Override // com.chaoxing.mobile.clouddisk.C10365p.a
            /* renamed from: a */
            public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
                RecommendFilterFragment.this.m88710Y9(this.f82146a, chooseFolder);
            }

            @Override // com.chaoxing.mobile.clouddisk.C10365p.a
            public void onCancel() {
            }
        }

        public C22295o() {
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: c */
        public void mo88674c(RecommendData data) {
            C22674c.m90873d(RecommendFilterFragment.this, "", data.getMoreLink());
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: d */
        public void mo88675d(ColumnData columnData) {
            RecommendFilterFragment.this.m88700M9(columnData);
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: e */
        public void mo88676e(ColumnData columnData) {
            RecommendFilterFragment.this.m88708W9(columnData);
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: a */
        public void mo88672a(ColumnData data) {
            RecommendFilterFragment.this.m88703P9(data.getResource());
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: b */
        public void mo88673b(ColumnData data) {
            if (C33960f.m137137m(data.getSourceData())) {
                if (data.getStatus() == 1) {
                    RecommendFilterFragment.this.m88712aa(data);
                } else {
                    C10365p.m39541a(RecommendFilterFragment.this.f82104e, new a(data));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$p */
    public class C22296p implements InterfaceC40764c {
        public C22296p() {
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: b */
        public void mo88678b(RecommendData data) {
            C22303e.m88772a(RecommendFilterFragment.this.getContext(), data);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: c */
        public void mo88679c(RecommendData data) {
            RecommendFilterFragment.this.m88701N9(data);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: d */
        public void mo88680d(String puid) {
            C37762k.m155294d(RecommendFilterFragment.this.getActivity(), puid);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: e */
        public void mo88681e(RecommendData data) {
            C22303e.m88775d(RecommendFilterFragment.this.getContext(), data);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: f */
        public void mo88682f(RecommendData data, int status) {
            RecommendFilterFragment.this.m88705T9(data.getCreatorPuid() + "", status == 0);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: g */
        public void mo88683g(View view, RecommendData data) {
            RecommendFilterFragment.this.f82122w = data;
            RecommendFilterFragment.this.m88706U9(view);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: a */
        public void mo88677a(RecommendData data) {
            Resource resource;
            SourceConfig sourceConfig;
            String sourceUrl = data.getSourceUrl();
            if (data.getScholarStyle() == 1) {
                sourceUrl = data.getOther() == null ? "" : data.getOther().getAvatarUrl();
            } else if (TextUtils.equals(RecommendType.InterfaceC22189g.f81787f, data.getResourceType()) && (resource = data.getResource()) != null) {
                Object contents = resource.getContents();
                if ((contents instanceof ResWeb) && (sourceConfig = ((ResWeb) contents).getSourceConfig()) != null) {
                    sourceUrl = sourceConfig.getSubjectLink();
                }
            }
            if (C33960f.m137127c(sourceUrl)) {
                return;
            }
            C22674c.m90873d(RecommendFilterFragment.this, "", sourceUrl);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$q */
    public class C22297q implements RecommendFilterView.InterfaceC22316e {

        /* renamed from: a */
        public RecommendFilterView f82149a;

        public C22297q() {
        }

        /* renamed from: d */
        public final void m88746d(ChannelItem channel, int level) {
            if (level == 1) {
                RecommendFilterFragment.this.f82123x[0] = channel.getChannel();
                RecommendFilterFragment.this.f82123x[1] = "";
                RecommendFilterFragment.this.f82123x[2] = "";
            } else if (level == 2) {
                if (channel.getId() == -100) {
                    RecommendFilterFragment.this.f82123x[1] = "";
                } else {
                    RecommendFilterFragment.this.f82123x[1] = channel.getChannel() == null ? "" : channel.getChannel();
                }
                RecommendFilterFragment.this.f82123x[2] = "";
            } else if (level == 3) {
                if (channel.getId() == -100) {
                    RecommendFilterFragment.this.f82123x[2] = "";
                } else {
                    RecommendFilterFragment.this.f82123x[2] = channel.getChannel() != null ? channel.getChannel() : "";
                }
            }
            String str = RecommendFilterFragment.this.f82123x[0];
            if (!C33960f.m137127c(RecommendFilterFragment.this.f82123x[1])) {
                String str2 = str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + RecommendFilterFragment.this.f82123x[1];
                if (C33960f.m137127c(RecommendFilterFragment.this.f82123x[2])) {
                    str = str2;
                } else {
                    str = str2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + RecommendFilterFragment.this.f82123x[2];
                }
            }
            RecommendFilterFragment.this.f82117r.setText(str);
        }

        public C22297q(RecommendFilterView filterView) {
            this.f82149a = filterView;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView.InterfaceC22316e
        /* renamed from: a */
        public void mo88743a(int positon, ChannelItem channel, ChannelSortType sortType) {
            RecommendFilterFragment.this.m88734Q9(channel, sortType);
            this.f82149a.m88861x(positon, sortType);
            RecommendFilterFragment.this.m88735S9(false);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.RecommendFilterView.InterfaceC22316e
        /* renamed from: b */
        public void mo88744b(int position, ChannelItem channel, ChannelSortType sortType, int level) {
            RecommendFilterFragment.this.m88734Q9(channel, sortType);
            this.f82149a.m88860w(level, position, channel);
            RecommendFilterFragment.this.m88735S9(false);
            m88746d(channel, level);
        }

        /* renamed from: c */
        public void m88745c(RecommendFilterView changeView) {
            this.f82149a = changeView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$r */
    public class C22298r extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.RecommendFilterFragment$r$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$list;

            public a(final List val$list) {
                this.val$list = val$list;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                RecommendFilterFragment.this.m88715ea(this.val$list);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private C22298r() {
        }

        public /* synthetic */ C22298r(RecommendFilterFragment recommendFilterFragment, C22288h c22288h) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (RecommendFilterFragment.this.f82109j == null) {
                return;
            }
            List<RecommendData> listM89038k = RecommendFilterFragment.this.f82108i.m89038k(RecommendFilterFragment.this.f82109j.m88343q(), RecommendFilterFragment.this.f82109j.m88342p());
            if (listM89038k.isEmpty()) {
                return;
            }
            RecommendFilterFragment.this.f82119t.post(new a(listM89038k));
        }
    }

    /* renamed from: S9 */
    public void m88735S9(boolean withAnim) {
        if (withAnim) {
            this.f82107h.smoothScrollToPosition(0);
        } else {
            this.f82107h.scrollToPosition(0);
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m88733I9(true);
    }

    /* renamed from: H9 */
    private void m88696H9(RecommendData data) {
        this.f82108i.m89033f(data).observe(this, new C22285e());
    }

    /* renamed from: J9 */
    private void m88697J9() {
        this.f82108i = (RecommendViewModel) new ViewModelProvider(this).get(RecommendViewModel.class);
        this.f82120u = C6515e.m23596a(requireActivity()).getHeight() * 2;
    }

    /* renamed from: L9 */
    private void m88699L9() {
        this.f82106g.setOnClickListener(this);
        this.f82107h.setLoadMoreListener(this);
        this.f82111l.mo31679a(this);
        this.f82109j.m88344r(this.f82100C);
        this.f82109j.m88347u(this.f82101D);
        this.f82107h.addOnScrollListener(this.f82099B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m88701N9(RecommendData data) {
        if (RecommendType.InterfaceC22189g.f81785d.equals(data.getResourceType())) {
            ResNote resNote = (ResNote) ResourceClassBridge.m82675A(data.getResource());
            if (data.getIsPraise() == RecommendData.PRAISE_NO) {
                data.setIsPraise(RecommendData.PRAISE_YES);
                data.setPraiseCount(data.getPraiseCount() + 1);
                m88702O9();
                this.f82108i.m89049v(resNote).observe(this, new C22281a(data));
                return;
            }
            if (data.getIsPraise() == RecommendData.PRAISE_YES) {
                data.setIsPraise(RecommendData.PRAISE_NO);
                data.setPraiseCount(data.getPraiseCount() - 1);
                m88702O9();
                this.f82108i.m89048u(resNote).observe(this, new C22282b(data));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m88702O9() {
        if (this.f82107h.isComputingLayout()) {
            this.f82107h.post(new RunnableC22289i());
        } else {
            this.f82109j.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m88703P9(Resource resource) {
        if (resource != null) {
            C22300b.m88748d().m88759m(getActivity(), this, resource);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m88704R9(int uninterestedType, RecommendData data) {
        if (data == null) {
            return;
        }
        this.f82108i.m89042o(uninterestedType, data).observe(this, new C22284d(data));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m88706U9(View view) {
        if (this.f82121v == null) {
            ViewOnClickListenerC22302d viewOnClickListenerC22302d = new ViewOnClickListenerC22302d();
            this.f82121v = viewOnClickListenerC22302d;
            viewOnClickListenerC22302d.m88766f(view.getContext());
            this.f82121v.m88769i(this.f82102E);
        }
        this.f82121v.m88771k(view);
    }

    /* renamed from: X9 */
    private void m88709X9() {
        Timer timer = this.f82124y;
        if (timer != null) {
            timer.cancel();
            this.f82124y = null;
        }
        C22298r c22298r = this.f82125z;
        if (c22298r != null) {
            c22298r.cancel();
            this.f82125z = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m88710Y9(ColumnData data, CloudDiskFile1 folder) {
        C21593y.m85391q(this.f82104e, data.getSourceData(), folder, new C22290j(data));
    }

    /* renamed from: Z9 */
    private void m88711Z9() {
        this.f82108i.m89040m().observe(getViewLifecycleOwner(), this.f82098A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m88712aa(ColumnData columnData) {
        C21593y.m85395u(this.f82104e, columnData.getSourceData(), new C22291k(columnData));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m88713ca() {
        if (this.f82111l == null) {
            return;
        }
        if (this.f82108i.m89037j().m88786k()) {
            this.f82111l.m31681c();
            return;
        }
        if (this.f82107h.getAdapter() != null) {
            int itemCount = this.f82107h.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = this.f82110k.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - this.f82110k.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f82111l.m31681c();
            } else {
                this.f82111l.m31683e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m88714da() {
        int iFindFirstVisibleItemPosition = this.f82110k.findFirstVisibleItemPosition();
        View viewFindViewByPosition = this.f82110k.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            this.f82106g.m88799a();
            return;
        }
        int height = (iFindFirstVisibleItemPosition * viewFindViewByPosition.getHeight()) - viewFindViewByPosition.getTop();
        if (height >= this.f82120u) {
            this.f82106g.m88800c();
        } else if (height == 0) {
            this.f82106g.m88799a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m88715ea(List<RecommendData> list) {
        this.f82108i.m89032B(list).observe(this, new C22286f());
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.tb_top);
        this.f82105f = cToolbar;
        cToolbar.setTitle(C8207R.string.string_home_channel_filter);
        this.f82105f.setOnActionClickListener(new C22288h());
        this.f82106g = (HomePageFloatButton) view.findViewById(C8207R.id.iv_to_top);
        this.f82112m = (RelativeLayout) view.findViewById(C8207R.id.rl_container);
        this.f82107h = (HomePageSwipeRecyclerView) view.findViewById(C8207R.id.rv_home_page);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.f82110k = linearLayoutManager;
        this.f82107h.setLayoutManager(linearLayoutManager);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f82111l = loadMoreFooter;
        this.f82107h.m131438b(loadMoreFooter);
        this.f82107h.setLoadMoreView(this.f82111l);
        this.f82107h.setAutoLoadMore(true);
        this.f82111l.m31681c();
        this.f82107h.setOnItemClickListener(this);
        if (this.f82107h.getItemAnimator() != null) {
            this.f82107h.getItemAnimator().setChangeDuration(0L);
            this.f82107h.getItemAnimator().setRemoveDuration(0L);
            this.f82107h.getItemAnimator().setAddDuration(0L);
        }
        this.f82114o = new RecommendFilterView(getContext());
        C22297q c22297q = new C22297q();
        this.f82114o.setListener(c22297q);
        this.f82107h.m131439c(this.f82114o);
        MainPageListAdapter mainPageListAdapter = new MainPageListAdapter(getContext(), this.f82108i.m89037j());
        this.f82109j = mainPageListAdapter;
        mainPageListAdapter.m88345s(this.f82103F);
        this.f82107h.setAdapter(this.f82109j);
        this.f82113n = (TextView) view.findViewById(C8207R.id.tv_noData);
        this.f82115p = (FrameLayout) view.findViewById(C8207R.id.fl_scroll);
        this.f82116q = (RelativeLayout) view.findViewById(C8207R.id.rl_packup);
        this.f82117r = (TextView) view.findViewById(C8207R.id.tv_current_channel);
        RecommendFilterView recommendFilterView = (RecommendFilterView) view.findViewById(C8207R.id.v_expand);
        this.f82118s = recommendFilterView;
        recommendFilterView.setListener(new C22297q(this.f82114o));
        c22297q.m88745c(this.f82118s);
        this.f82117r.setOnClickListener(this);
    }

    /* renamed from: I9 */
    public final void m88733I9(boolean isLoadMore) {
        this.f82108i.m89041n(isLoadMore);
    }

    /* renamed from: Q9 */
    public void m88734Q9(ChannelItem channel, ChannelSortType sortType) {
        MainPageListAdapter mainPageListAdapter = this.f82109j;
        if (mainPageListAdapter != null) {
            mainPageListAdapter.m88341o();
        }
        this.f82108i.m89053z(channel);
        this.f82108i.m89031A(sortType);
        m88733I9(false);
    }

    /* renamed from: ba */
    public final void m88736ba() {
        if (this.f82110k.findFirstVisibleItemPosition() <= 0) {
            this.f82115p.setVisibility(8);
            return;
        }
        this.f82115p.setVisibility(0);
        this.f82116q.setVisibility(0);
        this.f82118s.setVisibility(8);
    }

    /* renamed from: K9 */
    private void m88698K9() {
        String channel;
        Bundle arguments = getArguments();
        if (arguments != null) {
            ChannelTypes channelTypes = (ChannelTypes) arguments.getParcelable("channelTypes");
            int i11 = arguments.getInt("selectedPosition");
            ChannelItem channelItem = (ChannelItem) arguments.getParcelable("selectedChannel");
            if (channelTypes != null) {
                List<ChannelItem> channels = channelTypes.getChannels();
                List<ChannelSortType> sorts = channelTypes.getSorts();
                if (channels != null) {
                    this.f82114o.setChannelList(channels);
                    this.f82118s.setChannelList(channels);
                }
                if (sorts != null) {
                    this.f82114o.setSortTypeList(sorts);
                    this.f82118s.setSortTypeList(sorts);
                }
                this.f82114o.m88860w(1, i11, channelItem);
                this.f82118s.m88860w(1, i11, channelItem);
                if (channelItem == null) {
                    channel = "";
                } else {
                    channel = channelItem.getChannel();
                }
                this.f82117r.setText(channel);
                this.f82123x[0] = channel;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m88700M9(ColumnData data) {
        Resource resource = data.getResource();
        if (resource == null) {
            return;
        }
        C15859d2 c15859d2M61111h = C15859d2.m61111h(this.f82104e, (Group) resource.getContents(), getLoaderManager(), 1);
        C22294n c22294n = new C22294n(data);
        c15859d2M61111h.m61116j(c22294n);
        c15859d2M61111h.m61114f(this.f82112m, c22294n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m88705T9(String puid, boolean add) {
        ValidateFriendActivity.m100023s5(getActivity(), 65284, puid, !add);
    }

    /* renamed from: V9 */
    private void m88707V9() {
        m88709X9();
        this.f82124y = new Timer();
        C22298r c22298r = new C22298r(this, null);
        this.f82125z = c22298r;
        this.f82124y.schedule(c22298r, 5000L, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m88708W9(ColumnData data) {
        m88703P9(data.getResource());
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        if (!CommonUtils.isFastClick()) {
            Object objM88778c = this.f82108i.m89037j().m88778c(adapterPosition);
            if (objM88778c instanceof RecommendData) {
                RecommendData recommendData = (RecommendData) objM88778c;
                if (RecommendType.InterfaceC22186d.f81771b.equals(recommendData.getDataType())) {
                    m88703P9(recommendData.getResource());
                    this.f82108i.m89037j().m88787l(recommendData);
                    this.f82109j.notifyItemChanged(adapterPosition);
                    m88696H9(recommendData);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65284 && resultCode == -1) {
            m88702O9();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f82104e = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.iv_to_top) {
            m88735S9(false);
        } else if (id2 == C8207R.id.tv_current_channel) {
            this.f82115p.setVisibility(0);
            this.f82118s.setVisibility(0);
            this.f82116q.setVisibility(8);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m88697J9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.layout_fragment_channels_filter, container, false);
        initView(viewInflate);
        m88711Z9();
        m88699L9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m88709X9();
        C22300b.m88747c();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m88709X9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m88707V9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        m88698K9();
        RecommendFilterView recommendFilterView = this.f82114o;
        if (recommendFilterView != null) {
            m88734Q9(recommendFilterView.getSelectedChannel(), this.f82114o.getSortType());
        }
    }
}
