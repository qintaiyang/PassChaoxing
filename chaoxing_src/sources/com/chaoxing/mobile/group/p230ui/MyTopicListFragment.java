package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.p230ui.C15884i2;
import com.chaoxing.mobile.group.p230ui.ViewMyTopicListFooter;
import com.chaoxing.mobile.note.p238ui.MyReplyListFragment;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MyTopicListFragment extends DefaultFragment {

    /* renamed from: J */
    public static final int f53156J = 65281;

    /* renamed from: K */
    public static final int f53157K = 65282;

    /* renamed from: L */
    public static final int f53158L = 65283;

    /* renamed from: M */
    public static final int f53159M = 1;

    /* renamed from: N */
    public static final int f53160N = 2;

    /* renamed from: O */
    public static final int f53161O = 3;

    /* renamed from: P */
    public static final int f53162P = 20;

    /* renamed from: Q */
    public static final int f53163Q = 1;

    /* renamed from: B */
    public boolean f53165B;

    /* renamed from: C */
    public int f53166C;

    /* renamed from: D */
    public String f53167D;

    /* renamed from: E */
    public View f53168E;

    /* renamed from: F */
    public TextView f53169F;

    /* renamed from: G */
    public Handler f53170G;

    /* renamed from: H */
    public int f53171H;

    /* renamed from: I */
    public Account f53172I;

    /* renamed from: g */
    public Activity f53173g;

    /* renamed from: h */
    public LoaderManager f53174h;

    /* renamed from: i */
    public Account f53175i;

    /* renamed from: j */
    public Button f53176j;

    /* renamed from: k */
    public TextView f53177k;

    /* renamed from: l */
    public View f53178l;

    /* renamed from: m */
    public ListView f53179m;

    /* renamed from: n */
    public View f53180n;

    /* renamed from: o */
    public View f53181o;

    /* renamed from: p */
    public TextView f53182p;

    /* renamed from: q */
    public String f53183q;

    /* renamed from: r */
    public RelativeLayout f53184r;

    /* renamed from: s */
    public TextView f53185s;

    /* renamed from: t */
    public ViewMyTopicListFooter f53186t;

    /* renamed from: u */
    public int f53187u;

    /* renamed from: w */
    public C15884i2 f53189w;

    /* renamed from: x */
    public int f53190x;

    /* renamed from: v */
    public List<Topic> f53188v = new ArrayList();

    /* renamed from: y */
    public ArrayList<Topic> f53191y = new ArrayList<>();

    /* renamed from: z */
    public ArrayList<Topic> f53192z = new ArrayList<>();

    /* renamed from: A */
    public List<Topic> f53164A = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$a */
    public class ViewOnClickListenerC15225a implements View.OnClickListener {
        public ViewOnClickListenerC15225a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(MyTopicListFragment.this.f53173g, (Class<?>) MyTopicSearchActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(Constants.KEY_USER_ID, MyTopicListFragment.this.f53175i);
            intent.putExtra("args", bundle);
            MyTopicListFragment.this.startActivityForResult(intent, 65283);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$b */
    public class ViewOnClickListenerC15226b implements View.OnClickListener {
        public ViewOnClickListenerC15226b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(MyTopicListFragment.this.f53173g, (Class<?>) ContainerFragmentActivity.class);
            intent.putExtra("class", MyReplyListFragment.class.getName());
            MyTopicListFragment.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$c */
    public class C15227c implements AbsListView.OnScrollListener {
        public C15227c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && MyTopicListFragment.this.f53186t.getState() == 0 && MyTopicListFragment.this.f53186t.m60985e()) {
                MyTopicListFragment.this.f53186t.m60988h();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$d */
    public class C15228d implements AdapterView.OnItemClickListener {
        public C15228d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long l11) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (position < MyTopicListFragment.this.f53179m.getHeaderViewsCount()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            Topic topic = (Topic) parent.getItemAtPosition(position);
            Group group = new Group();
            group.setId(topic.getCircle().getcId() + "");
            group.setName(topic.getCircle().getcName());
            C14108f0.m54197h().m54217p(MyTopicListFragment.this.getActivity(), new TopicArgsBean(group, topic, 1));
            Topic topic2 = (Topic) parent.getItemAtPosition(position);
            Bundle bundle = new Bundle();
            C12265d.m47318b().m47322e("topic", topic2);
            Group group2 = new Group();
            group2.setId(topic2.getCircle().getcId() + "");
            group2.setName(topic2.getCircle().getcName());
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, group2);
            bundle.putInt("from", 1);
            Intent intent = new Intent(MyTopicListFragment.this.f53173g, (Class<?>) TopicBodyActivity.class);
            intent.putExtra("args", bundle);
            MyTopicListFragment.this.startActivityForResult(intent, 65281);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$e */
    public class C15229e implements ViewMyTopicListFooter.InterfaceC15788c {
        public C15229e() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewMyTopicListFooter.InterfaceC15788c
        /* renamed from: i */
        public void mo58817i() {
            MyTopicListFragment.this.m58803V9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$f */
    public class C15230f implements C15884i2.j {
        public C15230f() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15884i2.j
        /* renamed from: a */
        public void mo58818a(int uId) {
            MyTopicListFragment.this.m58814X9(uId);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15884i2.j
        /* renamed from: b */
        public void mo58819b(Topic topic) {
            MyTopicListFragment.this.m58816aa(topic);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15884i2.j
        /* renamed from: c */
        public void mo58820c(Topic topic) {
            MyTopicListFragment.this.m58805Z9(topic);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$g */
    public class RunnableC15231g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15231g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MyTopicListFragment.this.f53184r.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$h */
    public final class ViewOnClickListenerC15232h implements View.OnClickListener {
        public ViewOnClickListenerC15232h() {
        }

        public /* synthetic */ ViewOnClickListenerC15232h(MyTopicListFragment myTopicListFragment, ViewOnClickListenerC15225a viewOnClickListenerC15225a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C8207R.id.btnLeft) {
                MyTopicListFragment.this.f53173g.onBackPressed();
            } else if (id2 == C8207R.id.viewLoading) {
                MyTopicListFragment.this.f53181o.setVisibility(8);
                MyTopicListFragment.this.m58803V9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$i */
    public class C15233i implements LoaderManager.LoaderCallbacks<TMsg<UserProfile>> {
        public C15233i() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<UserProfile>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 3) {
                return new MsgLoader(MyTopicListFragment.this.f53173g, args, UserProfile.class);
            }
            return null;
        }

        public /* synthetic */ C15233i(MyTopicListFragment myTopicListFragment, ViewOnClickListenerC15225a viewOnClickListenerC15225a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<UserProfile>> loader, TMsg<UserProfile> data) {
            MyTopicListFragment.this.f53174h.destroyLoader(3);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(MyTopicListFragment.this.f53173g, errorMsg).m23623s();
                return;
            }
            UserProfile msg = data.getMsg();
            if (msg != null) {
                MyTopicListFragment.this.f53169F.setText(msg.getMyReplyCount() + " >");
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<UserProfile>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$j */
    public final class C15234j implements LoaderManager.LoaderCallbacks<TDataList<Topic>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$j$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                MyTopicListFragment.this.m58803V9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C15234j() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<Topic>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 1) {
                return new DataListLoader(MyTopicListFragment.this.f53173g, args, Topic.class, false);
            }
            return null;
        }

        public /* synthetic */ C15234j(MyTopicListFragment myTopicListFragment, ViewOnClickListenerC15225a viewOnClickListenerC15225a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<Topic>> loader, TDataList<Topic> data) {
            MyTopicListFragment.this.f53174h.destroyLoader(1);
            MyTopicListFragment.this.f53180n.setVisibility(8);
            MyTopicListFragment.this.f53186t.m60986f();
            if (data.getResult() == 1) {
                MyTopicListFragment.this.f53190x = data.getData().getAllCount();
                if (MyTopicListFragment.this.f53188v.isEmpty() && MyTopicListFragment.this.f53166C != 1) {
                    MyTopicListFragment.this.f53177k.setText(MyTopicListFragment.this.f53183q + "(" + data.getData().getAllCount() + ")");
                }
                MyTopicListFragment.this.f53188v.addAll(data.getData().getList());
                MyTopicListFragment.this.f53189w.notifyDataSetChanged();
                if (MyTopicListFragment.this.f53188v.size() >= MyTopicListFragment.this.f53190x) {
                    MyTopicListFragment.this.f53186t.m60987g(false, true);
                } else {
                    MyTopicListFragment.this.f53186t.m60987g(true, false);
                }
                if (MyTopicListFragment.this.f53188v.isEmpty()) {
                    MyTopicListFragment.this.f53186t.m60987g(false, false);
                    MyTopicListFragment.this.f53182p.setVisibility(0);
                }
                for (Topic topic : MyTopicListFragment.this.f53188v) {
                    UserAuth userAuth = new UserAuth();
                    userAuth.setGroupAuth(new GroupAuth());
                    userAuth.setOperationAuth(new OperationAuth());
                    topic.setUserAuth(userAuth);
                }
            } else {
                if (MyTopicListFragment.this.f53188v.isEmpty()) {
                    MyTopicListFragment.this.f53181o.setVisibility(0);
                    MyTopicListFragment.this.f53181o.setOnClickListener(new a());
                }
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(MyTopicListFragment.this.f53173g, errorMsg).m23623s();
            }
            MyTopicListFragment.this.m58815Y9();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<Topic>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.MyTopicListFragment$k */
    public class C15235k implements LoaderManager.LoaderCallbacks<TData<PraiseResult>> {

        /* renamed from: a */
        public Topic f53203a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<PraiseResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new DepDataLoader(MyTopicListFragment.this.f53173g, args, PraiseResult.class);
            }
            return null;
        }

        public C15235k(Topic topic) {
            this.f53203a = topic;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<PraiseResult>> loader, TData<PraiseResult> data) {
            MyTopicListFragment.this.f53174h.destroyLoader(2);
            int i11 = 0;
            while (true) {
                if (i11 >= MyTopicListFragment.this.f53164A.size()) {
                    break;
                }
                if (this.f53203a.getId() == ((Topic) MyTopicListFragment.this.f53164A.get(i11)).getId()) {
                    MyTopicListFragment.this.f53164A.remove(i11);
                    break;
                }
                i11++;
            }
            if (data.getResult() == 1) {
                MyTopicListFragment.this.m58802R9(this.f53203a);
                return;
            }
            if (this.f53203a.getIsPraise() == 0) {
                this.f53203a.setIsPraise(1);
                Topic topic = this.f53203a;
                topic.setPraise_count(topic.getPraise_count() + 1);
                this.f53203a.addS_praisecount(1);
            } else {
                this.f53203a.setIsPraise(0);
                Topic topic2 = this.f53203a;
                topic2.setPraise_count(topic2.getPraise_count() - 1);
                this.f53203a.addS_praisecount(-1);
            }
            MyTopicListFragment.this.f53189w.notifyDataSetChanged();
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "点赞失败";
            }
            C6518a.m23606k(MyTopicListFragment.this.f53173g, errorMsg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<PraiseResult>> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m58802R9(Topic topic) {
        for (int i11 = 0; i11 < this.f53191y.size(); i11++) {
            if (this.f53191y.get(i11).getId() == topic.getId()) {
                this.f53191y.set(i11, topic);
                return;
            }
        }
        this.f53191y.add(topic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public synchronized void m58805Z9(Topic topic) {
        String strM86858S;
        Iterator<Topic> it = this.f53164A.iterator();
        while (it.hasNext()) {
            if (topic.getId() == it.next().getId()) {
                return;
            }
        }
        this.f53164A.add(topic);
        if (topic.getIsPraise() == 0) {
            topic.setIsPraise(1);
            topic.setPraise_count(topic.getPraise_count() + 1);
            topic.addS_praisecount(1);
            strM86858S = C21883s.m86883Ta(topic.getUuid(), AccountManager.m97946E().m97969F().getUid(), topic.getBbsid());
        } else {
            topic.setIsPraise(0);
            topic.setPraise_count(topic.getPraise_count() - 1);
            topic.addS_praisecount(-1);
            strM86858S = C21883s.m86858S(topic.getUuid(), AccountManager.m97946E().m97969F().getUid(), topic.getBbsid());
        }
        this.f53189w.notifyDataSetChanged();
        this.f53174h.destroyLoader(2);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86858S);
        this.f53174h.initLoader(2, bundle, new C15235k(topic));
    }

    private void initView(View view) {
        this.f53165B = true;
        boolean zEquals = AccountManager.m97946E().m97969F().getUid().equals(this.f53175i.getUid());
        this.f53184r = (RelativeLayout) view.findViewById(C8207R.id.rlPersonnalTopic);
        this.f53185s = (TextView) view.findViewById(C8207R.id.tvPersonnalTopic);
        this.f53179m = (ListView) view.findViewById(C8207R.id.lvTopic);
        ViewOnClickListenerC15225a viewOnClickListenerC15225a = null;
        if (this.f53166C == 1) {
            view.findViewById(C8207R.id.viewTitleBar).setVisibility(8);
        } else {
            View viewInflate = LayoutInflater.from(this.f53173g).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            this.f53178l = viewInflate;
            viewInflate.setOnClickListener(new ViewOnClickListenerC15225a());
            this.f53179m.addHeaderView(this.f53178l);
            if (zEquals) {
                View viewInflate2 = LayoutInflater.from(this.f53173g).inflate(C8207R.layout.layout_mytopiclist_answerme, (ViewGroup) null);
                this.f53168E = viewInflate2;
                this.f53169F = (TextView) viewInflate2.findViewById(C8207R.id.tv_replay_num);
                this.f53168E.setOnClickListener(new ViewOnClickListenerC15226b());
                this.f53179m.addHeaderView(this.f53168E);
            }
            Button button = (Button) view.findViewById(C8207R.id.btnLeft);
            this.f53176j = button;
            button.setOnClickListener(new ViewOnClickListenerC15232h(this, viewOnClickListenerC15225a));
            TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
            this.f53177k = textView;
            textView.setText(this.f53183q);
        }
        this.f53179m.setOnScrollListener(new C15227c());
        this.f53179m.setOnItemClickListener(new C15228d());
        View viewFindViewById = view.findViewById(C8207R.id.viewLoading);
        this.f53180n = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC15232h(this, viewOnClickListenerC15225a));
        this.f53181o = view.findViewById(C8207R.id.viewReload);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f53182p = textView2;
        textView2.setVisibility(8);
        ViewMyTopicListFooter viewMyTopicListFooter = new ViewMyTopicListFooter(this.f53173g);
        this.f53186t = viewMyTopicListFooter;
        viewMyTopicListFooter.setTopicListFooterListener(new C15229e());
        this.f53179m.addFooterView(this.f53186t);
        C15884i2 c15884i2 = new C15884i2(this.f53173g, this.f53188v);
        this.f53189w = c15884i2;
        c15884i2.m61300k(new C15230f());
        this.f53179m.setAdapter((ListAdapter) this.f53189w);
        m58803V9();
        if (zEquals) {
            if (this.f53166C != 1) {
                m58813U9();
            }
            this.f53182p.setText("没有话题");
        } else if (this.f53166C == 1) {
            this.f53182p.setText("没有搜索到话题！");
        } else {
            this.f53182p.setText("此人很懒，没有发过话题！");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m58803V9() {
        this.f53174h.destroyLoader(1);
        if (this.f53188v.isEmpty()) {
            this.f53180n.setVisibility(0);
        }
        this.f53181o.setVisibility(8);
        ViewOnClickListenerC15225a viewOnClickListenerC15225a = null;
        this.f53181o.setOnClickListener(null);
        int size = (this.f53188v.size() / 20) + 1;
        String strM87281ua = this.f53166C == 1 ? AccountManager.m97946E().m97969F().getUid().equals(this.f53175i.getUid()) ? C21883s.m87281ua(this.f53175i.getUid(), this.f53187u, 0, size, 20, C26117w.m106846B(this.f53167D)) : C21883s.m86771La(this.f53175i.getUid(), AccountManager.m97946E().m97969F().getUid(), this.f53187u, 0, size, 20, C26117w.m106846B(this.f53167D)) : AccountManager.m97946E().m97969F().getUid().equals(this.f53175i.getUid()) ? C21883s.m87281ua(this.f53175i.getUid(), this.f53187u, 0, size, 20, "") : C21883s.m86771La(this.f53175i.getUid(), AccountManager.m97946E().m97969F().getUid(), this.f53187u, 0, size, 20, "");
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87281ua);
        this.f53174h.initLoader(1, bundle, new C15234j(this, viewOnClickListenerC15225a));
    }

    /* renamed from: W9 */
    public static MyTopicListFragment m58804W9(Bundle args) {
        MyTopicListFragment myTopicListFragment = new MyTopicListFragment();
        myTopicListFragment.setArguments(args);
        return myTopicListFragment;
    }

    /* renamed from: S9 */
    public ArrayList<Topic> m58811S9() {
        return this.f53191y;
    }

    /* renamed from: T9 */
    public ArrayList<Topic> m58812T9() {
        return this.f53192z;
    }

    /* renamed from: U9 */
    public final void m58813U9() {
        this.f53174h.destroyLoader(3);
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        String strM86764L3 = C21883s.m86764L3(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getPuid());
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86764L3);
        this.f53174h.initLoader(3, bundle, new C15233i(this, null));
    }

    /* renamed from: Y9 */
    public void m58815Y9() {
        int i11;
        if (this.f53165B && (i11 = this.f53173g.getIntent().getBundleExtra("args").getInt("topicAllCount")) > 0 && i11 - this.f53190x > 0 && !this.f53172I.getUid().equals(this.f53175i.getUid())) {
            this.f53184r.setVisibility(0);
            SpannableString spannableString = new SpannableString("其中有" + (i11 - this.f53190x) + "个话题您无权限看到哦");
            spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), 3, String.valueOf(i11).length() + 4, 33);
            this.f53185s.append(spannableString);
            this.f53170G.postDelayed(new RunnableC15231g(), 5000L);
        }
        this.f53165B = false;
    }

    /* renamed from: aa */
    public final void m58816aa(Topic topic) {
        Group group = new Group();
        group.setId(topic.getCircle().getcId() + "");
        group.setName(topic.getCircle().getcName());
        TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 1);
        topicArgsBean.setReplyOrder(0);
        C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("topic", topic);
        Group group2 = new Group();
        group2.setId(topic.getCircle().getcId() + "");
        group2.setName(topic.getCircle().getcName());
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group2);
        bundle.putInt("replyOrder", 0);
        bundle.putInt("from", 1);
        bundle.putBoolean("edit", true);
        Intent intent = new Intent(this.f53173g, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65281);
    }

    /* renamed from: X9 */
    public void m58814X9(int uId) {
        startActivityForResult(C24702w.m101055b(getContext(), null, uId + ""), 65282);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        int i11;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65281 && data != null && (bundleExtra = data.getBundleExtra("args")) != null) {
            Topic topic = (Topic) bundleExtra.getParcelable("topic");
            boolean z11 = bundleExtra.getBoolean("isDeleted");
            if (topic != null) {
                int i12 = 0;
                if (z11) {
                    this.f53192z.add(topic);
                    for (int i13 = 0; i13 < this.f53188v.size(); i13++) {
                        if (this.f53188v.get(i13).getId() == topic.getId()) {
                            this.f53190x--;
                            this.f53188v.remove(i13);
                            this.f53189w.notifyDataSetChanged();
                            if (this.f53188v.isEmpty()) {
                                this.f53186t.m60987g(false, false);
                                this.f53182p.setVisibility(0);
                                return;
                            }
                            return;
                        }
                    }
                }
                Iterator<Topic> it = this.f53188v.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Topic next = it.next();
                    if (next.getId() == topic.getId()) {
                        if (next.getReply_count() != topic.getReply_count()) {
                            i11 = 1;
                        } else {
                            i11 = 0;
                        }
                        if (next.getPraise_count() != topic.getPraise_count()) {
                            i11 = 1;
                        }
                        if (next.getIsPraise() != topic.getIsPraise()) {
                            i11 = 1;
                        }
                        next.setReply_count(topic.getReply_count());
                        if (next.getIsPraise() == 0 && topic.getIsPraise() == 1) {
                            next.setPraise_count(next.getPraise_count() + 1);
                            next.addS_praisecount(1);
                        } else if (next.getIsPraise() == 1 && topic.getIsPraise() == 0) {
                            int praise_count = next.getPraise_count() - 1;
                            if (praise_count >= 0) {
                                i12 = praise_count;
                            }
                            next.setPraise_count(i12);
                            next.addS_praisecount(i12);
                        }
                        next.setIsPraise(topic.getIsPraise());
                        i12 = i11;
                    }
                }
                if (i12 != 0) {
                    this.f53189w.notifyDataSetChanged();
                    m58802R9(topic);
                }
            }
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f53173g = activity;
        this.f53174h = getLoaderManager();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f53166C = arguments.getInt("from");
            this.f53167D = arguments.getString("searchContent");
            this.f53175i = (Account) arguments.getParcelable(Constants.KEY_USER_ID);
            this.f53183q = arguments.getString("title");
        }
        if (this.f53173g.getIntent().getBundleExtra("args") != null) {
            this.f53172I = (Account) arguments.getParcelable("curUser");
        }
        if (this.f53175i == null) {
            this.f53175i = AccountManager.m97946E().m97969F();
        }
        if (C26117w.m106867s(this.f53183q)) {
            this.f53183q = getString(C8207R.string.personcenter_myTopic);
        }
        this.f53187u = (int) ((C6515e.m23596a(this.f53173g).getWidth() - C6514d.m23592a(this.f53173g, 36.0f)) / 3.0f);
        this.f53170G = new Handler();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_my_topic_list, container, false);
        initView(viewInflate);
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
