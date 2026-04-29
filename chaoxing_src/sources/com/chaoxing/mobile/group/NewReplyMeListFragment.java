package com.chaoxing.mobile.group;

import am.C0163c;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bm.C2994b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.C15961w;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.C15869f2;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.PariseListActivity;
import com.chaoxing.mobile.group.p230ui.ReplyMeSearcherActivity;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.NewListData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import hk.C33668q;
import java.util.ArrayList;
import java.util.List;
import p624he.C33627c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NewReplyMeListFragment extends BaseFragment {

    /* renamed from: K */
    public static final int f46620K = 1;

    /* renamed from: L */
    public static final int f46621L = 20;

    /* renamed from: M */
    public static final int f46622M = 1;

    /* renamed from: N */
    public static final int f46623N = 17;

    /* renamed from: O */
    public static final int f46624O = 18;

    /* renamed from: P */
    public static final int f46625P = 19;

    /* renamed from: Q */
    public static final int f46626Q = 20;

    /* renamed from: A */
    public TextView f46627A;

    /* renamed from: B */
    public C15961w f46628B;

    /* renamed from: C */
    public View f46629C;

    /* renamed from: e */
    public boolean f46637e;

    /* renamed from: f */
    public int f46638f;

    /* renamed from: g */
    public String f46639g;

    /* renamed from: h */
    public Context f46640h;

    /* renamed from: j */
    public Button f46642j;

    /* renamed from: k */
    public TextView f46643k;

    /* renamed from: l */
    public Button f46644l;

    /* renamed from: m */
    public Button f46645m;

    /* renamed from: n */
    public PullToRefreshListView f46646n;

    /* renamed from: o */
    public View f46647o;

    /* renamed from: p */
    public ViewTopicListFooter f46648p;

    /* renamed from: q */
    public View f46649q;

    /* renamed from: r */
    public RelativeLayout f46650r;

    /* renamed from: s */
    public ImageView f46651s;

    /* renamed from: t */
    public TextView f46652t;

    /* renamed from: u */
    public View f46653u;

    /* renamed from: v */
    public TextView f46654v;

    /* renamed from: x */
    public LoaderManager f46656x;

    /* renamed from: z */
    public View f46658z;

    /* renamed from: i */
    public boolean f46641i = true;

    /* renamed from: w */
    public ArrayList<ReplyMe> f46655w = new ArrayList<>();

    /* renamed from: y */
    public int f46657y = 0;

    /* renamed from: D */
    public String f46630D = "";

    /* renamed from: E */
    public long f46631E = 0;

    /* renamed from: F */
    public C15961w.o f46632F = new C13571d();

    /* renamed from: G */
    public DataLoader.OnCompleteListener f46633G = new C13574g();

    /* renamed from: H */
    public ViewTopicListFooter.InterfaceC15833c f46634H = new C13575h();

    /* renamed from: I */
    public AbsListView.OnScrollListener f46635I = new C13576i();

    /* renamed from: J */
    public AdapterView.OnItemClickListener f46636J = new C13577j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$a */
    public class RunnableC13568a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$replyId;

        public RunnableC13568a(final String val$replyId) {
            this.val$replyId = val$replyId;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135959g(C21883s.m87152m1(AccountManager.m97946E().m97969F().getPuid(), this.val$replyId));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$b */
    public class C13569b implements C15869f2.c {
        public C13569b() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15869f2.c
        /* renamed from: a */
        public void mo52283a(int count) {
            if (!NewReplyMeListFragment.this.isAdded() || count <= 0 || NewReplyMeListFragment.this.f46627A == null) {
                return;
            }
            NewReplyMeListFragment.this.f46627A.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15869f2.c
        public void onError(String str) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15869f2.c
        /* renamed from: b */
        public void mo52284b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$c */
    public class C13570c implements InterfaceC40499d {
        public C13570c() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object pO) {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$d */
    public class C13571d implements C15961w.o {
        public C13571d() {
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: a */
        public void mo52235a(ReplyMe replyMe) {
            if (replyMe == null) {
                return;
            }
            if (replyMe.getReplyType() == 5) {
                NewReplyMeListFragment.this.m52281T9(replyMe);
            } else {
                NewReplyMeListFragment.this.m52251M9(replyMe);
            }
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: b */
        public void mo52236b(int puid) {
            NewReplyMeListFragment.this.m52282Y9(puid);
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: c */
        public void mo52237c(int uid) {
            NewReplyMeListFragment.this.m52259X9(uid);
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: d */
        public void mo52238d(ReplyMe item) {
            int replyType = item.getReplyType();
            if (replyType == 1) {
                C14125v.m54296k(NewReplyMeListFragment.this.getContext(), item.getCircle().getcId() + "", null, item.getCircle().getcName());
                return;
            }
            if (replyType == 2) {
                Intent intent = new Intent(NewReplyMeListFragment.this.f46640h, (Class<?>) ShareNoteListActivity.class);
                intent.putExtra("noteBookCid", item.getNotebook().getCid());
                intent.putExtra("noteBookName", item.getNotebook().getName());
                NewReplyMeListFragment.this.f46640h.startActivity(intent);
                return;
            }
            if (replyType == 3) {
                NewReplyMeListFragment.this.f46640h.startActivity(new Intent(NewReplyMeListFragment.this.f46640h, (Class<?>) NoticeListActivity.class));
            } else if (replyType == 4) {
                C14125v.m54296k(NewReplyMeListFragment.this.f46640h, item.getCircle().getcId() + "", null, item.getCircle().getcName());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$e */
    public class C13572e implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f46662a;

        public C13572e(final ReplyMe val$item) {
            this.f46662a = val$item;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            NewReplyMeListFragment.this.m52277E9(this.f46662a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$f */
    public class RunnableC13573f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$applicationContext;
        final /* synthetic */ int val$type;

        public RunnableC13573f(final Context val$applicationContext, final int val$type) {
            this.val$applicationContext = val$applicationContext;
            this.val$type = val$type;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C2994b c2994bM4529l = C2994b.m4529l(this.val$applicationContext);
            C0163c c0163cM4533j = c2994bM4529l.m4533j(this.val$type, NewReplyMeListFragment.this.f46639g);
            if (c0163cM4533j != null) {
                c0163cM4533j.m920f(c0163cM4533j.m915a() + 1);
                c0163cM4533j.m923i(System.currentTimeMillis());
                c2994bM4529l.m4538p(c0163cM4533j);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(NewReplyMeListFragment.this.f46639g);
            c0163c.m924j(this.val$type);
            c2994bM4529l.m4536n(c0163c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$g */
    public class C13574g implements DataLoader.OnCompleteListener {
        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (loaderId != 1) {
                return;
            }
            DataParser.newParseList(applicationContext, result, ReplyMe.class);
        }

        public C13574g() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$h */
    public class C13575h implements ViewTopicListFooter.InterfaceC15833c {
        public C13575h() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            NewReplyMeListFragment.this.m52250K9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$i */
    public class C13576i implements AbsListView.OnScrollListener {
        public C13576i() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (NewReplyMeListFragment.this.f46648p.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                NewReplyMeListFragment.this.f46648p.m61059h(false, true);
            } else {
                NewReplyMeListFragment.this.f46648p.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && NewReplyMeListFragment.this.f46648p.getState() == 0 && NewReplyMeListFragment.this.f46648p.m61057f()) {
                NewReplyMeListFragment.this.f46648p.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$j */
    public class C13577j implements AdapterView.OnItemClickListener {
        public C13577j() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            ReplyMe replyMe = (ReplyMe) parent.getItemAtPosition(position);
            if (replyMe != null) {
                NewReplyMeListFragment.this.m52251M9(replyMe);
                NBSActionInstrumentation.onItemClickExit();
            } else {
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$k */
    public final class ViewOnClickListenerC13578k implements View.OnClickListener {
        public ViewOnClickListenerC13578k() {
        }

        public /* synthetic */ ViewOnClickListenerC13578k(NewReplyMeListFragment newReplyMeListFragment, C13569b c13569b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                NewReplyMeListFragment.this.getActivity().onBackPressed();
            } else if (id2 == C8207R.id.viewReload) {
                NewReplyMeListFragment.this.f46649q.setVisibility(8);
                NewReplyMeListFragment.this.f46646n.m107127k();
            } else if (id2 == C8207R.id.searchBar) {
                NewReplyMeListFragment.this.m52245F9();
            } else if (id2 == C8207R.id.rlContener) {
                NewReplyMeListFragment.this.m52280S9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$l */
    public class C13579l implements LoaderManager.LoaderCallbacks<Result> {
        public C13579l() {
        }

        public /* synthetic */ C13579l(NewReplyMeListFragment newReplyMeListFragment, C13569b c13569b) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(NewReplyMeListFragment.this.f46640h, args);
            dataLoader.setOnCompleteListener(NewReplyMeListFragment.this.f46633G);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            NewReplyMeListFragment.this.f46656x.destroyLoader(id2);
            if (id2 == 1) {
                NewReplyMeListFragment.this.m52246G9(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewReplyMeListFragment$m */
    public final class C13580m implements PullToRefreshListView.InterfaceC26152c {
        public C13580m() {
        }

        public /* synthetic */ C13580m(NewReplyMeListFragment newReplyMeListFragment, C13569b c13569b) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NewReplyMeListFragment.this.m52279P9(true);
        }
    }

    /* renamed from: D9 */
    private void m52244D9(String msgId) {
        for (int i11 = 0; i11 < this.f46655w.size(); i11++) {
            ReplyMe replyMe = this.f46655w.get(i11);
            if (C26117w.m106852d(msgId, replyMe.getMsgId())) {
                this.f46655w.remove(i11);
                m52253O9(replyMe.getMsgId());
                this.f46628B.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: B9 */
    private void m52242B9(final int type) {
        if (C26117w.m106867s(this.f46639g) || this.f46638f != 1) {
            return;
        }
        new Thread(new RunnableC13573f(this.f46640h.getApplicationContext(), type)).start();
    }

    /* renamed from: C9 */
    private void m52243C9(Bundle bundle) {
        if (bundle.getBoolean("isDelete", false)) {
            m52244D9(bundle.getString(RemoteMessageConst.MSGID));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m52245F9() {
        Intent intent = new Intent(this.f46640h, (Class<?>) ReplyMeSearcherActivity.class);
        intent.putExtra("args", new Bundle());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m52246G9(Result result) {
        View view;
        this.f46648p.m61058g();
        this.f46653u.setVisibility(8);
        if (result.getResult() == 1) {
            NewListData newListData = (NewListData) result.getData();
            int lastPage = newListData.getLastPage();
            this.f46630D = newListData.getLastValue();
            if (this.f46657y <= 0) {
                this.f46631E = newListData.getLastGetMsgListTime();
            }
            if (this.f46638f != 1 && (view = this.f46658z) != null) {
                view.setVisibility(0);
            }
            List list = newListData.getList();
            if (this.f46637e) {
                this.f46655w.clear();
            }
            if (list != null) {
                this.f46655w.addAll(list);
                if (this.f46657y <= 0) {
                    this.f46628B.m61743y(this.f46631E);
                }
                this.f46628B.notifyDataSetChanged();
            }
            if (this.f46655w.size() > 0) {
                this.f46650r.setVisibility(8);
            } else {
                this.f46650r.setVisibility(0);
            }
            if (lastPage == 1) {
                this.f46657y = 0;
                if (this.f46655w.isEmpty()) {
                    this.f46648p.m61059h(false, false);
                } else {
                    this.f46648p.m61059h(false, true);
                }
            } else {
                this.f46657y = 5;
                this.f46648p.m61059h(true, false);
            }
        } else {
            this.f46649q.setVisibility(0);
            String message = result.getMessage();
            if (C26117w.m106865q(message)) {
                message = this.f46640h.getString(C25727R.string.exception_data_get_error);
            }
            C6518a.m23606k(getActivity(), message).m23623s();
        }
        if (this.f46646n.m107122f()) {
            this.f46637e = false;
            this.f46646n.m107125i();
        }
    }

    /* renamed from: H9 */
    private void m52247H9() {
        this.f46646n.mo107119c();
        C15961w c15961w = new C15961w(this.f46640h, this.f46655w);
        this.f46628B = c15961w;
        c15961w.m61716D(true);
        this.f46628B.m61743y(this.f46631E);
        if (this.f46638f != 1) {
            View viewInflate = LayoutInflater.from(this.f46640h).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            this.f46647o = viewInflate;
            this.f46647o.setOnClickListener(new ViewOnClickListenerC13578k(this, null));
            this.f46646n.addHeaderView(this.f46647o);
            this.f46646n.addHeaderView(this.f46658z);
            m52278L9();
        } else {
            this.f46628B.m61715C(this.f46639g);
        }
        this.f46646n.setAdapter((BaseAdapter) this.f46628B);
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this.f46640h);
        this.f46648p = viewTopicListFooter;
        viewTopicListFooter.m61055d(getString(C8207R.string.public_list_no_more_hint));
        this.f46646n.addFooterView(this.f46648p);
    }

    /* renamed from: I9 */
    private void m52248I9() {
        C13569b c13569b = null;
        this.f46649q.setOnClickListener(new ViewOnClickListenerC13578k(this, c13569b));
        this.f46658z.setOnClickListener(new ViewOnClickListenerC13578k(this, c13569b));
        this.f46629C.setOnClickListener(new ViewOnClickListenerC13578k(this, c13569b));
        this.f46646n.setOnItemClickListener(this.f46636J);
        this.f46646n.setOnScrollListener(this.f46635I);
        this.f46646n.setOnRefreshListener(new C13580m(this, c13569b));
        this.f46648p.setTopicListFooterListener(this.f46634H);
        this.f46628B.m61740v(this.f46632F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m52250K9() {
        this.f46656x.destroyLoader(1);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", this.f46657y <= 0 ? C21883s.m87326xa(AccountManager.m97946E().m97969F().getPuid(), 6, this.f46639g, 320, 20, "") : C21883s.m87326xa(AccountManager.m97946E().m97969F().getPuid(), 6, this.f46639g, 320, 20, this.f46630D));
        this.f46649q.setVisibility(8);
        this.f46650r.setVisibility(8);
        this.f46656x.initLoader(1, bundle, new C13579l(this, null));
    }

    /* renamed from: N9 */
    public static NewReplyMeListFragment m52252N9(Bundle data) {
        NewReplyMeListFragment newReplyMeListFragment = new NewReplyMeListFragment();
        newReplyMeListFragment.setArguments(data);
        return newReplyMeListFragment;
    }

    private void initView(View rootView) {
        C13569b c13569b = null;
        if (this.f46641i) {
            if (this.f46638f != 1) {
                rootView.findViewById(C8207R.id.viewTitleBar).setVisibility(0);
            } else {
                rootView.findViewById(C8207R.id.viewTitleBar).setVisibility(8);
            }
            this.f46642j = (Button) rootView.findViewById(C8207R.id.btnLeft);
            TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTitle);
            this.f46643k = textView;
            textView.setText(getResources().getString(C8207R.string.message_reply));
            Button button = (Button) rootView.findViewById(C8207R.id.btnRight2);
            this.f46644l = button;
            button.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_go_group_info), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f46645m = (Button) rootView.findViewById(C8207R.id.btnRight);
            this.f46644l.setVisibility(8);
            this.f46645m.setVisibility(8);
            this.f46642j.setOnClickListener(new ViewOnClickListenerC13578k(this, c13569b));
            this.f46644l.setOnClickListener(new ViewOnClickListenerC13578k(this, c13569b));
            this.f46645m.setOnClickListener(new ViewOnClickListenerC13578k(this, c13569b));
        } else {
            rootView.findViewById(C8207R.id.viewTitleBar).setVisibility(8);
        }
        this.f46646n = (PullToRefreshListView) rootView.findViewById(C8207R.id.lvReply);
        View viewFindViewById = rootView.findViewById(C8207R.id.viewReload);
        this.f46649q = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f46650r = (RelativeLayout) rootView.findViewById(C8207R.id.rl_no_list_tip);
        this.f46651s = (ImageView) rootView.findViewById(C8207R.id.iv_no_data_tip);
        TextView textView2 = (TextView) rootView.findViewById(C8207R.id.tv_no_data_tip);
        this.f46652t = textView2;
        if (this.f46638f == 1) {
            textView2.setText(C25727R.string.common_no_search_result);
        } else {
            textView2.setText(getString(C8207R.string.no_conversation_message));
        }
        this.f46651s.setVisibility(8);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.viewLoading);
        this.f46653u = viewFindViewById2;
        this.f46654v = (TextView) viewFindViewById2.findViewById(C8207R.id.tvLoading);
        View viewInflate = LayoutInflater.from(this.f46640h).inflate(C8207R.layout.view_valudate_s_new_attachhead, (ViewGroup) null);
        this.f46658z = viewInflate;
        this.f46627A = (TextView) viewInflate.findViewById(C8207R.id.tvReadCount);
        this.f46629C = this.f46658z.findViewById(C8207R.id.rlContener);
        ((TextView) this.f46658z.findViewById(C8207R.id.tvTag)).setText(getString(C8207R.string.pcenter_myreply_receive_like));
        this.f46627A.setVisibility(8);
        this.f46658z.setVisibility(8);
    }

    /* renamed from: P9 */
    public final void m52279P9(boolean pIsRefresh) {
        this.f46637e = pIsRefresh;
        this.f46657y = 0;
        m52250K9();
    }

    /* renamed from: J9 */
    private boolean m52249J9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f46638f = arguments.getInt("from");
        this.f46639g = arguments.getString("searchContent");
        this.f46641i = getArguments().getBoolean("isShowTopBar", true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m52251M9(final ReplyMe item) {
        AccountManager.m97946E().m98008Y0(this, new C13572e(item));
    }

    /* renamed from: O9 */
    private void m52253O9(String replyId) {
        if (C26117w.m106867s(replyId)) {
            return;
        }
        new Thread(new RunnableC13568a(replyId)).start();
    }

    /* renamed from: Q9 */
    private void m52254Q9(ReplyMe item) {
        if (item.getNote() == null) {
            return;
        }
        Intent intent = new Intent(this.f46640h, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("uId", AccountManager.m97946E().m97969F().getUid());
        intent.putExtra("noteId", item.getNoteCid());
        intent.putExtra(C33668q.f128739i, item.getId());
        intent.putExtra(RemoteMessageConst.MSGID, item.getMsgId());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, item.getNote().isCooperateNote());
        intent.putExtra("isPartComment", C26117w.m106852d(item.getProductName(), "notepart"));
        intent.putExtra("from", C10883e.f36823G);
        startActivityForResult(intent, 18);
        C24204b.m98708b0();
    }

    /* renamed from: R9 */
    private void m52255R9(ReplyMe item) {
        if (item.getNotice() == null) {
            return;
        }
        Intent intent = new Intent(this.f46640h, (Class<?>) NoticeBodyActivity.class);
        intent.putExtra(C33668q.f128738h, item.getNoticeId());
        intent.putExtra("idCode", item.getNoticeIdCode());
        intent.putExtra(C33668q.f128739i, item.getId());
        intent.putExtra(RemoteMessageConst.MSGID, item.getMsgId());
        intent.putExtra(C10883e.f36843a, C10883e.f36823G);
        startActivityForResult(intent, 19);
    }

    /* renamed from: U9 */
    private void m52256U9(ReplyMe replyMe) {
        C24204b.m98710c0();
        if (replyMe.getCircle() == null) {
            return;
        }
        Topic topic = new Topic();
        topic.setId(replyMe.getTopic().gettId());
        Group group = new Group();
        group.setId(replyMe.getCircle().getcId() + "");
        group.setBbsid(replyMe.getCircle().getBbsid());
        group.setName(replyMe.getCircle().getcName());
        TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 3);
        topicArgsBean.setMsgId(replyMe.getMsgId());
        topicArgsBean.setReplyId(replyMe.getReplyId());
        topicArgsBean.setShowFrom(true);
        C14108f0.m54197h().m54222u(getActivity(), topicArgsBean, 17);
        Intent intent = new Intent(this.f46640h, (Class<?>) TopicBodyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putInt("from", 3);
        bundle.putString("groupId", replyMe.getCircle().getcId() + "");
        bundle.putLong("topicId", replyMe.getTopic().gettId());
        bundle.putLong(C33668q.f128739i, replyMe.getReplyId());
        bundle.putString(RemoteMessageConst.MSGID, replyMe.getMsgId());
        bundle.putBoolean("showFrom", true);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 17);
    }

    /* renamed from: V9 */
    private void m52257V9(ReplyMe item) {
        if (item.getSpecial() == null) {
            return;
        }
        SubjectReplyMe special = item.getSpecial();
        Topic topic = new Topic();
        topic.setId(item.getReplyId());
        Group group = new Group();
        group.setId(special.getCircleId() + "");
        if (item.getCircle() != null) {
            group.setBbsid(item.getCircle().getBbsid());
            group.setName(item.getCircle().getcName());
        }
        TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 10);
        topicArgsBean.setMsgId(item.getMsgId());
        topicArgsBean.setReplyId(item.getReplyId());
        C14108f0.m54197h().m54222u(getActivity(), topicArgsBean, 20);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putString("groupId", special.getCircleId() + "");
        bundle.putLong("topicId", item.getReplyId());
        bundle.putLong(C33668q.f128739i, item.getReplyId());
        bundle.putString(RemoteMessageConst.MSGID, item.getMsgId());
        bundle.putInt("from", 10);
        Intent intent = new Intent(this.f46640h, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 20);
    }

    /* renamed from: W9 */
    private void m52258W9(ReplyMe replyMe) {
        if (replyMe.getCircle() == null) {
            return;
        }
        Topic topic = new Topic();
        topic.setId(replyMe.getTopic().gettId());
        Group group = new Group();
        group.setId(replyMe.getCircle().getcId() + "");
        group.setName(replyMe.getCircle().getcName() + "");
        group.setBbsid(replyMe.getCircle().getBbsid());
        TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 6);
        topicArgsBean.setMsgId(replyMe.getMsgId());
        topicArgsBean.setShowFrom(true);
        C14108f0.m54197h().m54222u(getActivity(), topicArgsBean, 20);
        Intent intent = new Intent(this.f46640h, (Class<?>) TopicBodyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putInt("from", 6);
        bundle.putString("groupId", replyMe.getCircle().getcId() + "");
        bundle.putString(C14164z.f48667f, replyMe.getCircle().getcName() + "");
        bundle.putLong("topicId", replyMe.getTopic().gettId());
        bundle.putString(RemoteMessageConst.MSGID, replyMe.getMsgId());
        bundle.putBoolean("showFrom", true);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m52259X9(int uId) {
        getContext().startActivity(C24702w.m101055b(getContext(), null, uId + ""));
    }

    /* renamed from: E9 */
    public final void m52277E9(final ReplyMe item) {
        if (item.getInsert_time() > this.f46631E && isAdded() && !isDetached()) {
            item.setIsRead(1);
            this.f46628B.notifyDataSetChanged();
        }
        if (item.getBizType() == 1) {
            if (!item.getWebUrl().isEmpty()) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(item.getWebUrl());
                webViewerParams.setUseClientTool(3);
                Intent intent = new Intent(this.f46640h, (Class<?>) WebAppViewerActivity.class);
                intent.putExtra("webViewerParams", webViewerParams);
                startActivity(intent);
                return;
            }
            return;
        }
        WebComment webComment = item.getWebComment();
        if (webComment != null) {
            String url = webComment.getUrl();
            String title = webComment.getTitle();
            if (url.isEmpty()) {
                return;
            }
            WebViewerParams webViewerParams2 = new WebViewerParams();
            if (url.startsWith("www.")) {
                url = "http://" + url;
            }
            webViewerParams2.setUrl(url);
            if (!TextUtils.isEmpty(title)) {
                webViewerParams2.setTitle(title);
            }
            webViewerParams2.setToolbarType(Integer.parseInt(webComment.getToolbarType()));
            Intent intent2 = new Intent(this.f46640h, (Class<?>) WebAppViewerActivity.class);
            intent2.putExtra("webViewerParams", webViewerParams2);
            startActivity(intent2);
            return;
        }
        int replyType = item.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        if (replyType == 1) {
            m52256U9(item);
        } else if (replyType == 2) {
            m52254Q9(item);
        } else if (replyType == 3) {
            m52255R9(item);
        } else if (replyType == 4) {
            m52258W9(item);
        } else if (replyType == 5) {
            m52257V9(item);
        }
        m52242B9(15);
    }

    /* renamed from: L9 */
    public final void m52278L9() {
        C15869f2 c15869f2 = new C15869f2(C21883s.m87188o7(AccountManager.m97946E().m97969F().getPuid()), this.f46640h);
        c15869f2.m61164d(new C13569b());
        c15869f2.m61163c(this, new C13570c());
    }

    /* renamed from: S9 */
    public final void m52280S9() {
        C24204b.m98712d0();
        startActivity(new Intent(this.f46640h, (Class<?>) PariseListActivity.class));
        TextView textView = this.f46627A;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: T9 */
    public final void m52281T9(ReplyMe replyMe) {
        SubjectReplyMe special = replyMe.getSpecial();
        if (special == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(special.getOpenUrl());
        webViewerParams.setTitle(special.getCourseName());
        webViewerParams.setUseClientTool(2);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f46640h, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Y9 */
    public final void m52282Y9(int puid) {
        getContext().startActivity(C24702w.m101055b(getContext(), puid + "", ""));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        if (isAdded()) {
            super.onActivityResult(requestCode, resultCode, data);
            if ((requestCode == 17 || requestCode == 18 || requestCode == 19 || requestCode == 20) && resultCode == -1 && data != null && (extras = data.getExtras()) != null) {
                m52243C9(extras);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f46640h = context;
        this.f46656x = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        m52249J9();
        View viewInflate = inflater.inflate(C8207R.layout.fragment_replyme_list, (ViewGroup) null);
        initView(viewInflate);
        m52247H9();
        m52248I9();
        this.f46653u.setVisibility(0);
        m52279P9(false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
