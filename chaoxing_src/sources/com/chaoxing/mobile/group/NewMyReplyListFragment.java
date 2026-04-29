package com.chaoxing.mobile.group;

import am.C0163c;
import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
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
import com.chaoxing.mobile.group.p230ui.C15915p2;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.MyReplySearcherActivity;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.ListData;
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
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NewMyReplyListFragment extends BaseFragment implements InterfaceC0165e {

    /* renamed from: G */
    public static final int f46575G = 1;

    /* renamed from: H */
    public static final int f46576H = 20;

    /* renamed from: I */
    public static final int f46577I = 1;

    /* renamed from: J */
    public static final int f46578J = 17;

    /* renamed from: K */
    public static final int f46579K = 18;

    /* renamed from: L */
    public static final int f46580L = 19;

    /* renamed from: M */
    public static final int f46581M = 20;

    /* renamed from: e */
    public boolean f46588e;

    /* renamed from: f */
    public int f46589f;

    /* renamed from: g */
    public String f46590g;

    /* renamed from: h */
    public Context f46591h;

    /* renamed from: j */
    public Button f46593j;

    /* renamed from: k */
    public TextView f46594k;

    /* renamed from: l */
    public Button f46595l;

    /* renamed from: m */
    public Button f46596m;

    /* renamed from: n */
    public PullToRefreshListView f46597n;

    /* renamed from: o */
    public View f46598o;

    /* renamed from: p */
    public ViewTopicListFooter f46599p;

    /* renamed from: q */
    public View f46600q;

    /* renamed from: r */
    public RelativeLayout f46601r;

    /* renamed from: s */
    public ImageView f46602s;

    /* renamed from: t */
    public TextView f46603t;

    /* renamed from: u */
    public View f46604u;

    /* renamed from: v */
    public TextView f46605v;

    /* renamed from: x */
    public LoaderManager f46607x;

    /* renamed from: z */
    public C15961w f46609z;

    /* renamed from: i */
    public boolean f46592i = true;

    /* renamed from: w */
    public ArrayList<ReplyMe> f46606w = new ArrayList<>();

    /* renamed from: y */
    public int f46608y = 0;

    /* renamed from: A */
    public long f46582A = 0;

    /* renamed from: B */
    public C15961w.o f46583B = new C13557a();

    /* renamed from: C */
    public DataLoader.OnCompleteListener f46584C = new C13560d();

    /* renamed from: D */
    public ViewTopicListFooter.InterfaceC15833c f46585D = new C13561e();

    /* renamed from: E */
    public AbsListView.OnScrollListener f46586E = new C13562f();

    /* renamed from: F */
    public AdapterView.OnItemClickListener f46587F = new C13563g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$a */
    public class C13557a implements C15961w.o {
        public C13557a() {
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: a */
        public void mo52235a(ReplyMe replyMe) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            NewMyReplyListFragment.this.m52226H9(replyMe);
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: c */
        public void mo52237c(int uid) {
            NewMyReplyListFragment.this.m52206P9(uid);
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: d */
        public void mo52238d(ReplyMe item) {
            int replyType = item.getReplyType();
            if (replyType == 1) {
                C14125v.m54296k(NewMyReplyListFragment.this.getContext(), item.getCircle().getcId() + "", null, item.getCircle().getcName());
                return;
            }
            if (replyType == 2) {
                Intent intent = new Intent(NewMyReplyListFragment.this.f46591h, (Class<?>) ShareNoteListActivity.class);
                intent.putExtra("noteBookCid", item.getNotebook().getCid());
                intent.putExtra("noteBookName", item.getNotebook().getName());
                NewMyReplyListFragment.this.f46591h.startActivity(intent);
                return;
            }
            if (replyType == 3) {
                NewMyReplyListFragment.this.f46591h.startActivity(new Intent(NewMyReplyListFragment.this.f46591h, (Class<?>) NoticeListActivity.class));
            } else if (replyType == 4) {
                C14125v.m54296k(NewMyReplyListFragment.this.f46591h, item.getCircle().getcId() + "", null, item.getCircle().getcName());
            }
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: b */
        public void mo52236b(int puid) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$b */
    public class C13558b implements C15915p2.b {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f46611a;

        public C13558b(final ReplyMe val$item) {
            this.f46611a = val$item;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15915p2.b
        /* renamed from: a */
        public void mo52239a(int msgId) {
            if (!NewMyReplyListFragment.this.isAdded() || NewMyReplyListFragment.this.isDetached()) {
                return;
            }
            this.f46611a.setIsRead(1);
            NewMyReplyListFragment.this.f46609z.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$c */
    public class RunnableC13559c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$applicationContext;
        final /* synthetic */ int val$type;

        public RunnableC13559c(final Context val$applicationContext, final int val$type) {
            this.val$applicationContext = val$applicationContext;
            this.val$type = val$type;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C2994b c2994bM4529l = C2994b.m4529l(this.val$applicationContext);
            C0163c c0163cM4533j = c2994bM4529l.m4533j(this.val$type, NewMyReplyListFragment.this.f46590g);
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
            c0163c.m921g(NewMyReplyListFragment.this.f46590g);
            c0163c.m924j(this.val$type);
            c2994bM4529l.m4536n(c0163c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$d */
    public class C13560d implements DataLoader.OnCompleteListener {
        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (loaderId != 1) {
                return;
            }
            DataParser.parseList(applicationContext, result, ReplyMe.class);
        }

        public C13560d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$e */
    public class C13561e implements ViewTopicListFooter.InterfaceC15833c {
        public C13561e() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            NewMyReplyListFragment.this.m52225G9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$f */
    public class C13562f implements AbsListView.OnScrollListener {
        public C13562f() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (NewMyReplyListFragment.this.f46599p.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                NewMyReplyListFragment.this.f46599p.m61059h(false, true);
            } else {
                NewMyReplyListFragment.this.f46599p.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && NewMyReplyListFragment.this.f46599p.getState() == 0 && NewMyReplyListFragment.this.f46599p.m61057f()) {
                NewMyReplyListFragment.this.f46599p.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$g */
    public class C13563g implements AdapterView.OnItemClickListener {
        public C13563g() {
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
                NewMyReplyListFragment.this.m52226H9(replyMe);
                NBSActionInstrumentation.onItemClickExit();
            } else {
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$h */
    public class RunnableC13564h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$replyId;

        public RunnableC13564h(final String val$replyId) {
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$i */
    public final class ViewOnClickListenerC13565i implements View.OnClickListener {
        public ViewOnClickListenerC13565i() {
        }

        public /* synthetic */ ViewOnClickListenerC13565i(NewMyReplyListFragment newMyReplyListFragment, C13557a c13557a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                NewMyReplyListFragment.this.getActivity().onBackPressed();
            } else if (id2 == C8207R.id.viewReload) {
                NewMyReplyListFragment.this.f46600q.setVisibility(8);
                NewMyReplyListFragment.this.f46597n.m107127k();
            } else if (id2 == C8207R.id.searchBar) {
                NewMyReplyListFragment.this.m52223B9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$j */
    public class C13566j implements LoaderManager.LoaderCallbacks<Result> {
        public C13566j() {
        }

        public /* synthetic */ C13566j(NewMyReplyListFragment newMyReplyListFragment, C13557a c13557a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(NewMyReplyListFragment.this.f46591h, args);
            dataLoader.setOnCompleteListener(NewMyReplyListFragment.this.f46584C);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            NewMyReplyListFragment.this.f46607x.destroyLoader(id2);
            if (id2 == 1) {
                NewMyReplyListFragment.this.m52224C9(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.NewMyReplyListFragment$k */
    public final class C13567k implements PullToRefreshListView.InterfaceC26152c {
        public C13567k() {
        }

        public /* synthetic */ C13567k(NewMyReplyListFragment newMyReplyListFragment, C13557a c13557a) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NewMyReplyListFragment.this.f46588e = true;
            NewMyReplyListFragment.this.f46608y = 0;
            NewMyReplyListFragment.this.m52225G9();
        }
    }

    /* renamed from: A9 */
    public final void m52222A9(String msgId) {
        for (int i11 = 0; i11 < this.f46606w.size(); i11++) {
            ReplyMe replyMe = this.f46606w.get(i11);
            if (msgId.equals(replyMe.getMsgId())) {
                this.f46606w.remove(i11);
                m52227J9(replyMe.getMsgId());
                this.f46609z.notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* renamed from: D9 */
    private void m52202D9() {
        this.f46597n.mo107119c();
        C15961w c15961w = new C15961w(this.f46591h, this.f46606w);
        this.f46609z = c15961w;
        c15961w.m61716D(false);
        if (this.f46589f != 1) {
            View viewInflate = LayoutInflater.from(this.f46591h).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            this.f46598o = viewInflate;
            SearchBar searchBar = (SearchBar) viewInflate.findViewById(C8207R.id.searchBar);
            searchBar.setContainerColor(Color.parseColor("#f9f9f9"));
            searchBar.setCenterContainerResource(C8207R.drawable.search_bg_night_bg_write);
            this.f46598o.setOnClickListener(new ViewOnClickListenerC13565i(this, null));
            this.f46597n.addHeaderView(this.f46598o);
        } else {
            this.f46609z.m61715C(this.f46590g);
        }
        this.f46597n.setAdapter((BaseAdapter) this.f46609z);
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this.f46591h);
        this.f46599p = viewTopicListFooter;
        viewTopicListFooter.m61055d(getString(C8207R.string.public_list_no_more_hint));
        this.f46597n.addFooterView(this.f46599p);
    }

    /* renamed from: E9 */
    private void m52203E9() {
        C13557a c13557a = null;
        this.f46600q.setOnClickListener(new ViewOnClickListenerC13565i(this, c13557a));
        this.f46597n.setOnItemClickListener(this.f46587F);
        this.f46597n.setOnScrollListener(this.f46586E);
        this.f46597n.setOnRefreshListener(new C13567k(this, c13557a));
        this.f46599p.setTopicListFooterListener(this.f46585D);
        this.f46609z.m61740v(this.f46583B);
    }

    /* renamed from: I9 */
    public static NewMyReplyListFragment m52205I9(Bundle data) {
        NewMyReplyListFragment newMyReplyListFragment = new NewMyReplyListFragment();
        newMyReplyListFragment.setArguments(data);
        return newMyReplyListFragment;
    }

    private void initView(View rootView) throws Resources.NotFoundException {
        if (this.f46592i) {
            if (this.f46589f != 1) {
                rootView.findViewById(C8207R.id.viewTitleBar).setVisibility(0);
            } else {
                rootView.findViewById(C8207R.id.viewTitleBar).setVisibility(8);
            }
            this.f46593j = (Button) rootView.findViewById(C8207R.id.btnLeft);
            TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTitle);
            this.f46594k = textView;
            textView.setText("我的回复");
            Button button = (Button) rootView.findViewById(C8207R.id.btnRight2);
            this.f46595l = button;
            C13557a c13557a = null;
            button.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_go_group_info), (Drawable) null, (Drawable) null, (Drawable) null);
            this.f46596m = (Button) rootView.findViewById(C8207R.id.btnRight);
            this.f46595l.setVisibility(8);
            this.f46596m.setVisibility(8);
            this.f46593j.setOnClickListener(new ViewOnClickListenerC13565i(this, c13557a));
            this.f46595l.setOnClickListener(new ViewOnClickListenerC13565i(this, c13557a));
            this.f46596m.setOnClickListener(new ViewOnClickListenerC13565i(this, c13557a));
        } else {
            rootView.findViewById(C8207R.id.viewTitleBar).setVisibility(8);
        }
        this.f46597n = (PullToRefreshListView) rootView.findViewById(C8207R.id.lvReply);
        View viewFindViewById = rootView.findViewById(C8207R.id.viewReload);
        this.f46600q = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f46601r = (RelativeLayout) rootView.findViewById(C8207R.id.rl_no_list_tip);
        this.f46602s = (ImageView) rootView.findViewById(C8207R.id.iv_no_data_tip);
        TextView textView2 = (TextView) rootView.findViewById(C8207R.id.tv_no_data_tip);
        this.f46603t = textView2;
        if (this.f46589f == 1) {
            textView2.setText(getString(C25727R.string.common_no_search_result));
        } else {
            textView2.setText(getString(C8207R.string.no_conversation_message));
        }
        this.f46602s.setVisibility(8);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.viewLoading);
        this.f46604u = viewFindViewById2;
        this.f46605v = (TextView) viewFindViewById2.findViewById(C8207R.id.tvLoading);
    }

    /* renamed from: B9 */
    public final void m52223B9() {
        Intent intent = new Intent(this.f46591h, (Class<?>) MyReplySearcherActivity.class);
        intent.putExtra("args", new Bundle());
        startActivity(intent);
    }

    /* renamed from: C9 */
    public final void m52224C9(Result result) {
        this.f46599p.m61058g();
        if (result.getStatus() == 1) {
            ListData listData = (ListData) result.getData();
            this.f46582A = listData.getLastValue();
            int lastPage = listData.getLastPage();
            List list = listData.getList();
            if (this.f46588e) {
                this.f46606w.clear();
            }
            if (list != null) {
                this.f46606w.addAll(list);
                if (this.f46608y <= 0) {
                    this.f46609z.m61743y(listData.getLastGetMsgListTime());
                }
                this.f46609z.notifyDataSetChanged();
            }
            if (lastPage == 1) {
                this.f46608y = 0;
                if (this.f46606w.isEmpty()) {
                    this.f46599p.m61059h(false, false);
                } else {
                    this.f46599p.m61059h(false, true);
                }
            } else {
                this.f46608y++;
                this.f46599p.m61059h(true, false);
            }
            if (this.f46606w.size() > 0) {
                this.f46601r.setVisibility(8);
            } else {
                this.f46601r.setVisibility(0);
                this.f46599p.m61059h(false, false);
            }
        } else {
            this.f46600q.setVisibility(0);
            String message = result.getMessage();
            if (C26117w.m106865q(message)) {
                message = this.f46591h.getString(C25727R.string.exception_data_get_error);
            }
            C6518a.m23606k(getActivity(), message).m23623s();
        }
        if (this.f46597n.m107122f()) {
            this.f46588e = false;
            this.f46597n.m107125i();
        }
    }

    /* renamed from: G9 */
    public final void m52225G9() {
        String strM87266ta;
        this.f46607x.destroyLoader(1);
        Bundle bundle = new Bundle();
        if (this.f46608y <= 0) {
            strM87266ta = C21883s.m87266ta(AccountManager.m97946E().m97969F().getPuid(), this.f46590g, "", 20, 320);
        } else {
            strM87266ta = C21883s.m87266ta(AccountManager.m97946E().m97969F().getPuid(), this.f46590g, this.f46582A + "", 20, 320);
        }
        bundle.putString("apiUrl", strM87266ta);
        this.f46600q.setVisibility(8);
        this.f46601r.setVisibility(8);
        this.f46607x.initLoader(1, bundle, new C13566j(this, null));
    }

    /* renamed from: y9 */
    public final void m52233y9(final int type) {
        if (C26117w.m106867s(this.f46590g) || this.f46589f != 1) {
            return;
        }
        new Thread(new RunnableC13559c(this.f46591h.getApplicationContext(), type)).start();
    }

    /* renamed from: z9 */
    public final void m52234z9(Bundle bundle) {
        if (bundle.getBoolean("isDelete", false)) {
            m52222A9(bundle.getString(RemoteMessageConst.MSGID));
        }
    }

    /* renamed from: F9 */
    private boolean m52204F9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f46589f = arguments.getInt("from");
        this.f46590g = arguments.getString("searchContent");
        this.f46592i = getArguments().getBoolean("isShowTopBar", true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m52206P9(int uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId + "");
        if (!Activity.class.isInstance(this.f46591h)) {
            intentM101055b.addFlags(268435456);
        }
        this.f46591h.startActivity(intentM101055b);
    }

    /* renamed from: H9 */
    public final void m52226H9(final ReplyMe item) {
        if (item.getIsRead() == 0) {
            new C15915p2().m61434d(new C13558b(item));
        }
        if (item.getBizType() == 1) {
            if (!item.getWebUrl().isEmpty()) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(item.getWebUrl());
                webViewerParams.setUseClientTool(3);
                Intent intent = new Intent(this.f46591h, (Class<?>) WebAppViewerActivity.class);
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
            Intent intent2 = new Intent(this.f46591h, (Class<?>) WebAppViewerActivity.class);
            intent2.putExtra("webViewerParams", webViewerParams2);
            startActivity(intent2);
            return;
        }
        int replyType = item.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        if (replyType == 1) {
            m52230M9(item);
        } else if (replyType == 2) {
            m52228K9(item);
        } else if (replyType == 3) {
            m52229L9(item);
        } else if (replyType == 4) {
            m52232O9(item);
        } else if (replyType == 5) {
            m52231N9(item);
        }
        m52233y9(15);
    }

    /* renamed from: J9 */
    public final void m52227J9(String replyId) {
        if (C26117w.m106867s(replyId)) {
            return;
        }
        new Thread(new RunnableC13564h(replyId)).start();
    }

    /* renamed from: K9 */
    public final void m52228K9(ReplyMe item) {
        if (item.getNote() == null) {
            return;
        }
        Intent intent = new Intent(this.f46591h, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("uId", AccountManager.m97946E().m97969F().getUid());
        intent.putExtra("noteId", item.getNoteCid());
        intent.putExtra(C33668q.f128739i, item.getId());
        intent.putExtra(RemoteMessageConst.MSGID, item.getMsgId());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, item.getNote().isCooperateNote());
        intent.putExtra("from", C10883e.f36823G);
        startActivityForResult(intent, 18);
    }

    /* renamed from: L9 */
    public final void m52229L9(ReplyMe item) {
        if (item.getNotice() == null) {
            return;
        }
        Intent intent = new Intent(this.f46591h, (Class<?>) NoticeBodyActivity.class);
        intent.putExtra(C33668q.f128738h, item.getNoticeId());
        intent.putExtra("idCode", item.getNoticeIdCode());
        intent.putExtra(C33668q.f128739i, item.getId());
        intent.putExtra(RemoteMessageConst.MSGID, item.getMsgId());
        intent.putExtra(C10883e.f36843a, C10883e.f36823G);
        startActivityForResult(intent, 19);
    }

    /* renamed from: M9 */
    public final void m52230M9(ReplyMe replyMe) {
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
        topicArgsBean.setShowFrom(true);
        topicArgsBean.setMsgId(replyMe.getMsgId());
        topicArgsBean.setReplyId(replyMe.getReplyId());
        C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
        Intent intent = new Intent(this.f46591h, (Class<?>) TopicBodyActivity.class);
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

    /* renamed from: N9 */
    public final void m52231N9(ReplyMe item) {
        if (item.getSpecial() == null) {
            return;
        }
        SubjectReplyMe special = item.getSpecial();
        Group group = new Group();
        group.setId(special.getCircleId() + "");
        if (item.getCircle() != null) {
            group.setBbsid(item.getCircle().getBbsid());
            group.setName(item.getCircle().getcName());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putString("groupId", special.getCircleId() + "");
        bundle.putLong("topicId", item.getReplyId());
        bundle.putLong(C33668q.f128739i, item.getReplyId());
        bundle.putString(RemoteMessageConst.MSGID, item.getMsgId());
        bundle.putInt("from", 10);
        Intent intent = new Intent(this.f46591h, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 20);
    }

    /* renamed from: O9 */
    public final void m52232O9(ReplyMe replyMe) {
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
        topicArgsBean.setShowFrom(true);
        topicArgsBean.setMsgId(replyMe.getMsgId());
        C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
        Intent intent = new Intent(this.f46591h, (Class<?>) TopicBodyActivity.class);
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

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if ((requestCode == 17 || requestCode == 18 || requestCode == 19 || requestCode == 20) && resultCode == -1 && data != null && (extras = data.getExtras()) != null) {
            m52234z9(extras);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f46591h = context;
        this.f46607x = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        m52204F9();
        View viewInflate = inflater.inflate(C8207R.layout.fragment_replyme_list, (ViewGroup) null);
        initView(viewInflate);
        m52202D9();
        m52203E9();
        this.f46597n.m107127k();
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

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
