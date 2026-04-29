package com.chaoxing.mobile.study.home.mainpage.p253ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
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
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import ie.C33960f;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import jm.C35165e;
import m30.InterfaceC37621c;
import org.greenrobot.eventbus.EventBus;
import p1021vm.InterfaceC40762a;
import p1021vm.InterfaceC40764c;
import p1021vm.InterfaceC40765d;
import p551en.C32856b;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageRecommendFragment extends MainPageBaseFragment implements SwipeRecyclerView.InterfaceC32249g, InterfaceC37621c, View.OnClickListener {

    /* renamed from: E */
    public static final int f82047E = 65284;

    /* renamed from: F */
    public static final int f82048F = 65285;

    /* renamed from: i */
    public Activity f82053i;

    /* renamed from: j */
    public HomePageFloatButton f82054j;

    /* renamed from: k */
    public HomePageSwipeRecyclerView f82055k;

    /* renamed from: l */
    public RecommendViewModel f82056l;

    /* renamed from: m */
    public MainPageListAdapter f82057m;

    /* renamed from: n */
    public LinearLayoutManager f82058n;

    /* renamed from: o */
    public LoadMoreFooter f82059o;

    /* renamed from: p */
    public RelativeLayout f82060p;

    /* renamed from: r */
    public int f82062r;

    /* renamed from: s */
    public ViewOnClickListenerC22302d f82063s;

    /* renamed from: t */
    public RecommendData f82064t;

    /* renamed from: u */
    public Timer f82065u;

    /* renamed from: v */
    public C22280q f82066v;

    /* renamed from: w */
    public InterfaceC40765d f82067w;

    /* renamed from: x */
    public int f82068x;

    /* renamed from: q */
    public Handler f82061q = new Handler(Looper.getMainLooper());

    /* renamed from: y */
    public Observer<RecommendResponse> f82069y = new C22275l();

    /* renamed from: z */
    public RecyclerView.OnScrollListener f82070z = new C22276m();

    /* renamed from: A */
    public InterfaceC40762a f82049A = new C22278o();

    /* renamed from: B */
    public InterfaceC40764c f82050B = new C22279p();

    /* renamed from: C */
    public ViewOnClickListenerC22302d.a f82051C = new C22266c();

    /* renamed from: D */
    public RecommmendWebHolder.InterfaceC22224e f82052D = new C22270g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$a */
    public class C22264a implements Observer<C32518b<TData<PraiseResult>>> {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f82071a;

        public C22264a(final RecommendData val$data) {
            this.f82071a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PraiseResult>> response) {
            TData<PraiseResult> tData;
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                MainPageRecommendFragment.this.f82056l.m89044q(this.f82071a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$b */
    public class C22265b implements Observer<C32518b<TData<PraiseResult>>> {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f82073a;

        public C22265b(final RecommendData val$data) {
            this.f82073a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PraiseResult>> response) {
            TData<PraiseResult> tData;
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                MainPageRecommendFragment.this.f82056l.m89034g(this.f82073a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$c */
    public class C22266c implements ViewOnClickListenerC22302d.a {
        public C22266c() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.ViewOnClickListenerC22302d.a
        /* renamed from: a */
        public void mo88665a() {
            if (MainPageRecommendFragment.this.f82064t != null && RecommendType.InterfaceC22189g.f81785d.equals(MainPageRecommendFragment.this.f82064t.getResourceType())) {
                Intent intent = new Intent(MainPageRecommendFragment.this.getContext(), (Class<?>) GroupReportActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
                bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
                bundle.putString("type", "note");
                bundle.putString("sourceIdstr", MainPageRecommendFragment.this.f82064t.getResourceId());
                intent.putExtra("args", bundle);
                MainPageRecommendFragment.this.startActivity(intent);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.ViewOnClickListenerC22302d.a
        /* renamed from: b */
        public void mo88666b(int uninterestType) {
            MainPageRecommendFragment mainPageRecommendFragment = MainPageRecommendFragment.this;
            mainPageRecommendFragment.m88650ca(uninterestType, mainPageRecommendFragment.f82064t);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$d */
    public class C22267d implements Observer<C32518b<ResponseData>> {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f82076a;

        public C22267d(final RecommendData val$data) {
            this.f82076a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseData> response) {
            if (response.m132376g()) {
                ResponseData responseData = response.f125855c;
                if (responseData != null && responseData.isStatus()) {
                    MainPageRecommendFragment.this.f82056l.m89037j().m88788m(this.f82076a);
                    MainPageRecommendFragment.this.m88645W9();
                }
                MainPageRecommendFragment.this.f82064t = null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$e */
    public class C22268e implements Observer<C32518b<String>> {
        public C22268e() {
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
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$f */
    public class C22269f implements Observer<C32518b<String>> {
        public C22269f() {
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
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$g */
    public class C22270g implements RecommmendWebHolder.InterfaceC22224e {
        public C22270g() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder.InterfaceC22224e
        /* renamed from: a */
        public void mo88496a(WebView webView, List<InterfaceC23018e> jsExecutors) {
            jsExecutors.add(new C22256b(MainPageRecommendFragment.this.getActivity(), MainPageRecommendFragment.this, webView));
            jsExecutors.add(new C22257c(MainPageRecommendFragment.this, webView));
            jsExecutors.add(new C22258d(MainPageRecommendFragment.this, webView));
            jsExecutors.add(new C22259e(MainPageRecommendFragment.this.getActivity(), MainPageRecommendFragment.this, webView));
            jsExecutors.add(new C22260f(MainPageRecommendFragment.this.getActivity(), webView));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$h */
    public class C22271h implements Observer<RecommendResponse> {
        public C22271h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable RecommendResponse recommendResponse) {
            if (recommendResponse.getData() != null) {
                MainPageRecommendFragment.this.f82056l.m89037j().m88790o(recommendResponse.getData(), false, false);
                MainPageRecommendFragment.this.f82057m.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$i */
    public class RunnableC22272i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC22272i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainPageRecommendFragment.this.f82057m.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$j */
    public class C22273j implements C21593y.n {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f82082a;

        public C22273j(final ColumnData val$data) {
            this.f82082a = val$data;
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: a */
        public void mo85397a(String raw, Result result) {
            if (MainPageRecommendFragment.this.isAdded() && result.getStatus() == 1) {
                C6518a.m23606k(MainPageRecommendFragment.this.f82053i, result.getMessage()).m23623s();
                this.f82082a.setStatus(1);
                MainPageRecommendFragment.this.m88645W9();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: b */
        public void mo85398b(String raw, String loading) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$k */
    public class C22274k implements C21593y.n {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f82084a;

        public C22274k(final ColumnData val$columnData) {
            this.f82084a = val$columnData;
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: a */
        public void mo85397a(String raw, Result result) {
            if (MainPageRecommendFragment.this.isAdded() && result != null && result.getStatus() == 1) {
                C6518a.m23606k(MainPageRecommendFragment.this.f82053i, result.getMessage()).m23623s();
                this.f82084a.setStatus(0);
                MainPageRecommendFragment.this.m88645W9();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.n
        /* renamed from: b */
        public void mo85398b(String raw, String loading) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$l */
    public class C22275l implements Observer<RecommendResponse> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable RecommendResponse recommendData) {
            if (recommendData != null && recommendData.getData() != null) {
                MainPageRecommendFragment.this.f82056l.m89037j().m88790o(recommendData.getData(), MainPageRecommendFragment.this.f82056l.m89046s(), MainPageRecommendFragment.this.f82056l.m89035h() == null || MainPageRecommendFragment.this.f82056l.m89035h().getId() == 0);
                if (!MainPageRecommendFragment.this.f82056l.m89046s() && MainPageRecommendFragment.this.f82067w != null) {
                    MainPageRecommendFragment.this.f82067w.mo89099b(true);
                }
                MainPageRecommendFragment.this.f82055k.m88821L(false, !MainPageRecommendFragment.this.f82056l.m89045r());
                MainPageRecommendFragment.this.m88645W9();
                return;
            }
            if (!MainPageRecommendFragment.this.f82056l.m89046s() && MainPageRecommendFragment.this.f82067w != null) {
                MainPageRecommendFragment.this.f82067w.mo89099b(false);
            }
            MainPageRecommendFragment.this.f82055k.m88820K();
            MainPageRecommendFragment.this.m88631oa();
            if (MainPageRecommendFragment.this.f82056l.m89037j().m88779d() <= 0) {
                MainPageRecommendFragment.this.m88611r9(false);
            }
        }

        public C22275l() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$m */
    public class C22276m extends RecyclerView.OnScrollListener {
        public C22276m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            MainPageRecommendFragment.this.m88631oa();
            MainPageRecommendFragment.this.m88661pa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$n */
    public class C22277n extends AbstractC22299a {

        /* renamed from: a */
        public final /* synthetic */ ColumnData f82088a;

        public C22277n(final ColumnData val$data) {
            this.f82088a = val$data;
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: f */
        public void mo59953f(String msg) {
            if (MainPageRecommendFragment.this.isAdded()) {
                if (!C33960f.m137129e(msg)) {
                    C6518a.m23606k(MainPageRecommendFragment.this.f82053i, msg).m23623s();
                }
                if (msg.equals("已加入过该小组") && this.f82088a.getStatus() == 0) {
                    this.f82088a.setStatus(1);
                    MainPageRecommendFragment.this.m88645W9();
                }
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: g */
        public void mo59954g() {
            if (MainPageRecommendFragment.this.isAdded()) {
                this.f82088a.setStatus(1);
                C6518a.m23606k(MainPageRecommendFragment.this.f82053i, "欢迎加入" + this.f82088a.getInfo().getTitle() + "小组，快去留下你的足迹吧").m23623s();
                MainPageRecommendFragment.this.m88645W9();
                GroupManager.m53092I(MainPageRecommendFragment.this.f82053i).m53128Y(MainPageRecommendFragment.this.f82053i, GroupManager.LoadMode.REFRESH);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: h */
        public void mo59955h(String msg) {
            if (MainPageRecommendFragment.this.isAdded()) {
                if (C33960f.m137127c(msg)) {
                    msg = "请求发送失败";
                }
                C6518a.m23606k(MainPageRecommendFragment.this.f82053i, msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.AbstractC22299a
        /* renamed from: i */
        public void mo59956i(Group group, String msg) {
            if (MainPageRecommendFragment.this.isAdded()) {
                if (C33960f.m137127c(msg)) {
                    msg = "您的申请已发送成功";
                }
                C6518a.m23606k(MainPageRecommendFragment.this.f82053i, msg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$o */
    public class C22278o implements InterfaceC40762a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$o$a */
        public class a implements C10365p.a {

            /* renamed from: a */
            public final /* synthetic */ ColumnData f82091a;

            public a(final ColumnData val$data) {
                this.f82091a = val$data;
            }

            @Override // com.chaoxing.mobile.clouddisk.C10365p.a
            /* renamed from: a */
            public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
                MainPageRecommendFragment.this.m88658ka(this.f82091a, chooseFolder);
            }

            @Override // com.chaoxing.mobile.clouddisk.C10365p.a
            public void onCancel() {
            }
        }

        public C22278o() {
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: c */
        public void mo88674c(RecommendData data) {
            C22674c.m90873d(MainPageRecommendFragment.this, "", data.getMoreLink());
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: d */
        public void mo88675d(ColumnData columnData) {
            MainPageRecommendFragment.this.m88643U9(columnData);
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: e */
        public void mo88676e(ColumnData columnData) {
            MainPageRecommendFragment.this.m88656ia(columnData);
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: a */
        public void mo88672a(ColumnData data) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            MainPageRecommendFragment.this.m88629ba(data.getResource());
        }

        @Override // p1021vm.InterfaceC40762a
        /* renamed from: b */
        public void mo88673b(ColumnData data) {
            if (C33960f.m137137m(data.getSourceData())) {
                if (data.getStatus() == 1) {
                    MainPageRecommendFragment.this.m88660na(data);
                } else {
                    C10365p.m39541a(MainPageRecommendFragment.this.f82053i, new a(data));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$p */
    public class C22279p implements InterfaceC40764c {
        public C22279p() {
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: b */
        public void mo88678b(RecommendData data) {
            C22303e.m88772a(MainPageRecommendFragment.this.getContext(), data);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: c */
        public void mo88679c(RecommendData data) {
            MainPageRecommendFragment.this.m88644V9(data);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: d */
        public void mo88680d(String puid) {
            C37762k.m155295e(MainPageRecommendFragment.this, puid, 65285);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: e */
        public void mo88681e(RecommendData data) {
            C22303e.m88775d(MainPageRecommendFragment.this.getContext(), data);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: f */
        public void mo88682f(RecommendData data, int status) {
            if (status == 0) {
                C35165e.m139683t();
            }
            MainPageRecommendFragment.this.m88652ea(data.getCreatorPuid() + "", status == 0);
        }

        @Override // p1021vm.InterfaceC40764c
        /* renamed from: g */
        public void mo88683g(View view, RecommendData data) {
            MainPageRecommendFragment.this.f82064t = data;
            MainPageRecommendFragment.this.m88654ga(view);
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
            C22674c.m90873d(MainPageRecommendFragment.this, "", sourceUrl);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$q */
    public class C22280q extends TimerTask {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.MainPageRecommendFragment$q$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$list;

            public a(final List val$list) {
                this.val$list = val$list;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MainPageRecommendFragment.this.m88662qa(this.val$list);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        private C22280q() {
        }

        public /* synthetic */ C22280q(MainPageRecommendFragment mainPageRecommendFragment, C22271h c22271h) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (MainPageRecommendFragment.this.f82057m == null) {
                return;
            }
            List<RecommendData> listM89038k = MainPageRecommendFragment.this.f82056l.m89038k(MainPageRecommendFragment.this.f82057m.m88343q(), MainPageRecommendFragment.this.f82057m.m88342p());
            if (listM89038k.isEmpty()) {
                return;
            }
            MainPageRecommendFragment.this.f82061q.post(new a(listM89038k));
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m88642Q9(true, false);
    }

    /* renamed from: ma */
    public void m88659ma(boolean withAnim) {
        if (withAnim) {
            this.f82055k.smoothScrollToPosition(0);
        } else {
            this.f82055k.scrollToPosition(0);
        }
    }

    /* renamed from: O9 */
    public static MainPageRecommendFragment m88625O9(ChannelItem channel) {
        MainPageRecommendFragment mainPageRecommendFragment = new MainPageRecommendFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("channelInfo", channel);
        mainPageRecommendFragment.setArguments(bundle);
        return mainPageRecommendFragment;
    }

    /* renamed from: R9 */
    private void m88626R9() {
        this.f82056l = (RecommendViewModel) new ViewModelProvider(this).get(RecommendViewModel.class);
        this.f82062r = C6515e.m23596a(requireActivity()).getHeight() * 2;
    }

    /* renamed from: T9 */
    private void m88628T9() {
        this.f82054j.setOnClickListener(this);
        this.f82055k.setLoadMoreListener(this);
        this.f82059o.mo31679a(this);
        this.f82057m.m88344r(this.f82049A);
        this.f82057m.m88347u(this.f82050B);
        this.f82055k.addOnScrollListener(this.f82070z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m88629ba(Resource resource) {
        if (resource != null) {
            if ("100000021".equals(resource.getCataid())) {
                C35165e.m139684u();
            }
            C22300b.m88748d().m88759m(getActivity(), this, resource);
        }
    }

    private void initView(View view) {
        this.f82054j = (HomePageFloatButton) view.findViewById(C8207R.id.iv_to_top);
        this.f82060p = (RelativeLayout) view.findViewById(C8207R.id.rl_container);
        this.f82055k = (HomePageSwipeRecyclerView) view.findViewById(C8207R.id.rv_home_page);
        View view2 = new View(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 8.0f);
        view2.setBackgroundColor(Color.parseColor("#f5f6f8"));
        view2.setLayoutParams(layoutParams);
        this.f82055k.m131439c(view2);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.f82058n = linearLayoutManager;
        this.f82055k.setLayoutManager(linearLayoutManager);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f82059o = loadMoreFooter;
        this.f82055k.m131438b(loadMoreFooter);
        this.f82055k.setLoadMoreView(this.f82059o);
        this.f82055k.setAutoLoadMore(true);
        this.f82059o.m31681c();
        this.f82055k.setOnItemClickListener(this);
        if (this.f82055k.getItemAnimator() != null) {
            this.f82055k.getItemAnimator().setChangeDuration(0L);
            this.f82055k.getItemAnimator().setRemoveDuration(0L);
            this.f82055k.getItemAnimator().setAddDuration(0L);
        }
        MainPageListAdapter mainPageListAdapter = new MainPageListAdapter(getContext(), this.f82056l.m89037j());
        this.f82057m = mainPageListAdapter;
        mainPageListAdapter.m88345s(this.f82052D);
        this.f82055k.setAdapter(this.f82057m);
    }

    /* renamed from: la */
    private void m88630la() {
        this.f82056l.m89040m().observe(getViewLifecycleOwner(), this.f82069y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m88631oa() {
        if (this.f82059o == null) {
            return;
        }
        if (this.f82056l.m89037j().m88786k()) {
            this.f82059o.m31681c();
            return;
        }
        if (this.f82055k.getAdapter() != null) {
            int itemCount = this.f82055k.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = this.f82058n.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - this.f82058n.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f82059o.m31681c();
            } else {
                this.f82059o.m31683e();
            }
        }
    }

    /* renamed from: N9 */
    public final void m88640N9(RecommendData data) {
        this.f82056l.m89033f(data).observe(this, new C22268e());
    }

    /* renamed from: P9 */
    public final void m88641P9() {
        this.f82056l.m89047t().observe(this, new C22271h());
    }

    /* renamed from: Q9 */
    public final void m88642Q9(boolean isLoadMore, boolean isRefresh) {
        this.f82056l.m89039l(isLoadMore, isRefresh);
    }

    /* renamed from: V9 */
    public final void m88644V9(RecommendData data) {
        if (RecommendType.InterfaceC22189g.f81785d.equals(data.getResourceType())) {
            ResNote resNote = (ResNote) ResourceClassBridge.m82675A(data.getResource());
            if (data.getIsPraise() == RecommendData.PRAISE_NO) {
                data.setIsPraise(RecommendData.PRAISE_YES);
                data.setPraiseCount(data.getPraiseCount() + 1);
                m88645W9();
                this.f82056l.m89049v(resNote).observe(this, new C22264a(data));
                return;
            }
            if (data.getIsPraise() == RecommendData.PRAISE_YES) {
                data.setIsPraise(RecommendData.PRAISE_NO);
                data.setPraiseCount(data.getPraiseCount() - 1);
                m88645W9();
                this.f82056l.m89048u(resNote).observe(this, new C22265b(data));
            }
        }
    }

    /* renamed from: W9 */
    public final void m88645W9() {
        if (this.f82055k.isComputingLayout()) {
            this.f82055k.post(new RunnableC22272i());
        } else {
            this.f82057m.notifyDataSetChanged();
        }
    }

    /* renamed from: ca */
    public final void m88650ca(int uninterestedType, RecommendData data) {
        if (data == null) {
            return;
        }
        this.f82056l.m89042o(uninterestedType, data).observe(this, new C22267d(data));
    }

    /* renamed from: ea */
    public final void m88652ea(String puid, boolean add) {
        ValidateFriendActivity.m100025u5(this, 65284, "", puid, !add);
    }

    /* renamed from: fa */
    public void m88653fa(InterfaceC40765d refreshFinishListener) {
        this.f82067w = refreshFinishListener;
    }

    /* renamed from: ga */
    public final void m88654ga(View view) {
        if (this.f82063s == null) {
            ViewOnClickListenerC22302d viewOnClickListenerC22302d = new ViewOnClickListenerC22302d();
            this.f82063s = viewOnClickListenerC22302d;
            viewOnClickListenerC22302d.m88766f(view.getContext());
            this.f82063s.m88769i(this.f82051C);
        }
        this.f82063s.m88771k(view);
    }

    /* renamed from: ja */
    public final void m88657ja() {
        Timer timer = this.f82065u;
        if (timer != null) {
            timer.cancel();
            this.f82065u = null;
        }
        C22280q c22280q = this.f82066v;
        if (c22280q != null) {
            c22280q.cancel();
            this.f82066v = null;
        }
    }

    /* renamed from: ka */
    public final void m88658ka(ColumnData data, CloudDiskFile1 folder) {
        C21593y.m85391q(this.f82053i, data.getSourceData(), folder, new C22273j(data));
    }

    /* renamed from: na */
    public final void m88660na(ColumnData columnData) {
        C21593y.m85395u(this.f82053i, columnData.getSourceData(), new C22274k(columnData));
    }

    /* renamed from: pa */
    public final void m88661pa() {
        int iFindFirstVisibleItemPosition = this.f82058n.findFirstVisibleItemPosition();
        View viewFindViewByPosition = this.f82058n.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            if (this.f82068x == 1) {
                this.f82068x = 0;
                EventBus.getDefault().post(new C32856b(false));
                return;
            }
            return;
        }
        int height = (iFindFirstVisibleItemPosition * viewFindViewByPosition.getHeight()) - viewFindViewByPosition.getTop();
        if (height >= this.f82062r) {
            if (this.f82068x == 0) {
                this.f82068x = 1;
                EventBus.getDefault().post(new C32856b(true));
                return;
            }
            return;
        }
        if (height == 0 && this.f82068x == 1) {
            this.f82068x = 0;
            EventBus.getDefault().post(new C32856b(false));
        }
    }

    /* renamed from: qa */
    public final void m88662qa(List<RecommendData> list) {
        this.f82056l.m89032B(list).observeForever(new C22269f());
    }

    /* renamed from: S9 */
    private void m88627S9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f82056l.m89053z((ChannelItem) arguments.getParcelable("channelInfo"));
        }
        this.f82057m.m88341o();
    }

    /* renamed from: U9 */
    public final void m88643U9(ColumnData data) {
        Resource resource = data.getResource();
        if (resource == null) {
            return;
        }
        C15859d2 c15859d2M61111h = C15859d2.m61111h(this.f82053i, (Group) resource.getContents(), getLoaderManager(), 1);
        C22277n c22277n = new C22277n(data);
        c15859d2M61111h.m61116j(c22277n);
        c15859d2M61111h.m61114f(this.f82060p, c22277n);
    }

    /* renamed from: X9 */
    public void m88646X9(Activity activity) {
        m88657ja();
    }

    /* renamed from: Y9 */
    public void m88647Y9(Activity activity) {
        if (getUserVisibleHint()) {
            m88655ha();
        }
    }

    /* renamed from: Z9 */
    public void m88648Z9() {
        if (isAdded()) {
            m88651da(false);
            m88627S9();
            m88609p9();
        }
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        if (!CommonUtils.isFastClick()) {
            Object objM88778c = this.f82056l.m89037j().m88778c(adapterPosition);
            if (objM88778c instanceof RecommendData) {
                RecommendData recommendData = (RecommendData) objM88778c;
                if (RecommendType.InterfaceC22186d.f81771b.equals(recommendData.getDataType())) {
                    m88629ba(recommendData.getResource());
                    this.f82056l.m89037j().m88787l(recommendData);
                    this.f82057m.notifyItemChanged(adapterPosition);
                    m88640N9(recommendData);
                }
            }
        }
    }

    /* renamed from: aa */
    public void m88649aa() {
        if (isAdded()) {
            this.f82056l.m89037j().m88777b();
            m88645W9();
            m88611r9(false);
        }
    }

    /* renamed from: da */
    public void m88651da(boolean withAnim) {
        m88659ma(withAnim);
        InterfaceC40765d interfaceC40765d = this.f82067w;
        if (interfaceC40765d != null) {
            interfaceC40765d.mo89098a();
        }
    }

    /* renamed from: ha */
    public final void m88655ha() {
        m88657ja();
        this.f82065u = new Timer();
        C22280q c22280q = new C22280q(this, null);
        this.f82066v = c22280q;
        this.f82065u.schedule(c22280q, 5000L, 5000L);
    }

    /* renamed from: ia */
    public final void m88656ia(ColumnData data) {
        m88629ba(data.getResource());
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        m88641P9();
        this.f82056l.m89043p();
        m88642Q9(false, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65284 && resultCode == -1) {
            m88645W9();
        } else if (requestCode == 65285 && resultCode == -1 && data != null) {
            m88645W9();
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f82053i = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11.getId() == C8207R.id.iv_to_top) {
            m88651da(false);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m88626R9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_recommend, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m88657ja();
        C22300b.m88747c();
    }

    public void onRefresh() {
        if (!isAdded()) {
            return;
        }
        MainPageListAdapter mainPageListAdapter = this.f82057m;
        if (mainPageListAdapter != null) {
            mainPageListAdapter.m88341o();
        }
        this.f82056l.m89043p();
        m88642Q9(false, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        m88630la();
        m88628T9();
        m88627S9();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            m88655ha();
        } else {
            m88657ja();
        }
    }
}
