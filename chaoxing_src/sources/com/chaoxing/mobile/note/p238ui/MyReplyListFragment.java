package com.chaoxing.mobile.note.p238ui;

import am.C0163c;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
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
import androidx.fragment.app.FragmentManager;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bm.C2994b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.ReplyMe;
import com.chaoxing.mobile.group.SubjectReplyMe;
import com.chaoxing.mobile.group.TTopicDataList;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicListDataLoader;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.C15915p2;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import hk.C33668q;
import java.util.ArrayList;
import java.util.List;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyReplyListFragment extends BaseFragment {

    /* renamed from: B */
    public static final int f64188B = 1;

    /* renamed from: C */
    public static final int f64189C = 17;

    /* renamed from: D */
    public static final int f64190D = 18;

    /* renamed from: E */
    public static final int f64191E = 19;

    /* renamed from: F */
    public static final String f64192F = "MyReplyListFragment";

    /* renamed from: G */
    public static final int f64193G = 1;

    /* renamed from: H */
    public static final int f64194H = 20;

    /* renamed from: A */
    public int f64195A;

    /* renamed from: e */
    public Activity f64196e;

    /* renamed from: f */
    public LoaderManager f64197f;

    /* renamed from: g */
    public Button f64198g;

    /* renamed from: h */
    public TextView f64199h;

    /* renamed from: i */
    public Button f64200i;

    /* renamed from: j */
    public Button f64201j;

    /* renamed from: k */
    public ViewTopicListFooter f64202k;

    /* renamed from: l */
    public PullToRefreshListView f64203l;

    /* renamed from: m */
    public C18509f0 f64204m;

    /* renamed from: n */
    public RelativeLayout f64205n;

    /* renamed from: o */
    public ImageView f64206o;

    /* renamed from: p */
    public TextView f64207p;

    /* renamed from: q */
    public View f64208q;

    /* renamed from: r */
    public View f64209r;

    /* renamed from: s */
    public TextView f64210s;

    /* renamed from: t */
    public List<ReplyMe> f64211t;

    /* renamed from: u */
    public boolean f64212u;

    /* renamed from: v */
    public int f64213v;

    /* renamed from: w */
    public boolean f64214w = false;

    /* renamed from: x */
    public View f64215x;

    /* renamed from: y */
    public int f64216y;

    /* renamed from: z */
    public String f64217z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MyReplyListFragment$a */
    public class C17865a implements AdapterView.OnItemClickListener {
        public C17865a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            ReplyMe replyMe = (ReplyMe) parent.getItemAtPosition(position);
            replyMe.setIsRead(1);
            MyReplyListFragment.this.f64204m.notifyDataSetChanged();
            MyReplyListFragment.this.m69888H9(replyMe);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MyReplyListFragment$b */
    public class C17866b implements AbsListView.OnScrollListener {
        public C17866b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (MyReplyListFragment.this.f64202k.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                MyReplyListFragment.this.f64202k.m61059h(false, true);
            } else {
                MyReplyListFragment.this.f64202k.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && MyReplyListFragment.this.f64202k.getState() == 0 && MyReplyListFragment.this.f64202k.m61057f()) {
                MyReplyListFragment.this.f64202k.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MyReplyListFragment$c */
    public class C17867c implements ViewTopicListFooter.InterfaceC15833c {
        public C17867c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            MyReplyListFragment.this.m69887G9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MyReplyListFragment$d */
    public class C17868d implements C15915p2.b {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f64221a;

        public C17868d(final ReplyMe val$item) {
            this.f64221a = val$item;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15915p2.b
        /* renamed from: a */
        public void mo52239a(int msgId) {
            if (!MyReplyListFragment.this.isAdded() || MyReplyListFragment.this.isDetached()) {
                return;
            }
            this.f64221a.setIsRead(1);
            MyReplyListFragment.this.f64204m.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MyReplyListFragment$e */
    public class RunnableC17869e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$type;

        public RunnableC17869e(final int val$type) {
            this.val$type = val$type;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C2994b c2994bM4529l = C2994b.m4529l(MyReplyListFragment.this.f64196e.getApplicationContext());
            C0163c c0163cM4533j = c2994bM4529l.m4533j(this.val$type, MyReplyListFragment.this.f64217z);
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
            c0163c.m921g(MyReplyListFragment.this.f64217z);
            c0163c.m924j(this.val$type);
            c2994bM4529l.m4536n(c0163c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MyReplyListFragment$f */
    public class RunnableC17870f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$replyId;

        public RunnableC17870f(final String val$replyId) {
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
    /* renamed from: com.chaoxing.mobile.note.ui.MyReplyListFragment$g */
    public final class ViewOnClickListenerC17871g implements View.OnClickListener {
        public ViewOnClickListenerC17871g() {
        }

        public /* synthetic */ ViewOnClickListenerC17871g(MyReplyListFragment myReplyListFragment, C17865a c17865a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                MyReplyListFragment.this.getActivity().onBackPressed();
            } else if (id2 == C8207R.id.viewReload) {
                MyReplyListFragment.this.f64208q.setVisibility(8);
                MyReplyListFragment.this.f64203l.m107127k();
            } else if (id2 == C8207R.id.searchBar) {
                MyReplyListFragment.this.m69886F9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MyReplyListFragment$h */
    public class C17872h implements LoaderManager.LoaderCallbacks<TTopicDataList<ReplyMe>> {
        public C17872h() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TTopicDataList<ReplyMe>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 1) {
                return new TopicListDataLoader(MyReplyListFragment.this.getActivity(), args, ReplyMe.class);
            }
            return null;
        }

        public /* synthetic */ C17872h(MyReplyListFragment myReplyListFragment, C17865a c17865a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TTopicDataList<ReplyMe>> loader, TTopicDataList<ReplyMe> data) {
            MyReplyListFragment.this.f64197f.destroyLoader(1);
            MyReplyListFragment.this.f64202k.m61058g();
            if (data == null || data.getResult() != 1) {
                if (MyReplyListFragment.this.f64211t == null || MyReplyListFragment.this.f64211t.size() <= 0) {
                    MyReplyListFragment.this.f64208q.setVisibility(0);
                }
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = MyReplyListFragment.this.f64196e.getString(C25727R.string.exception_data_get_error);
                }
                C6518a.m23606k(MyReplyListFragment.this.getActivity(), errorMsg).m23623s();
            } else {
                MyReplyListFragment.this.f64195A = data.getData().getPage();
                if (MyReplyListFragment.this.f64211t == null || MyReplyListFragment.this.f64212u) {
                    MyReplyListFragment.this.f64213v = data.getData().getAllCount();
                    MyReplyListFragment.this.f64211t = new ArrayList();
                    MyReplyListFragment.this.f64204m = new C18509f0(MyReplyListFragment.this.f64196e, MyReplyListFragment.this.f64211t);
                    if (MyReplyListFragment.this.f64216y == 1) {
                        MyReplyListFragment.this.f64204m.m72662q(MyReplyListFragment.this.f64217z);
                    }
                    MyReplyListFragment.this.f64203l.setAdapter((BaseAdapter) MyReplyListFragment.this.f64204m);
                }
                List<ReplyMe> list = data.getData().getList();
                if (list != null) {
                    if (MyReplyListFragment.this.f64212u) {
                        MyReplyListFragment.this.f64211t.clear();
                    }
                    MyReplyListFragment.this.f64211t.addAll(list);
                    MyReplyListFragment.this.f64204m.notifyDataSetChanged();
                }
                if (MyReplyListFragment.this.f64211t.size() > 0) {
                    MyReplyListFragment.this.f64205n.setVisibility(8);
                } else {
                    MyReplyListFragment.this.f64205n.setVisibility(0);
                }
                if (data.getData().getPage() < data.getData().getPageCount()) {
                    MyReplyListFragment.this.f64202k.m61059h(true, false);
                } else if (MyReplyListFragment.this.f64211t.isEmpty()) {
                    MyReplyListFragment.this.f64202k.m61059h(false, false);
                } else {
                    MyReplyListFragment.this.f64202k.m61059h(false, true);
                }
            }
            MyReplyListFragment.this.f64212u = false;
            if (MyReplyListFragment.this.f64203l.m107122f()) {
                MyReplyListFragment.this.f64203l.m107125i();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TTopicDataList<ReplyMe>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MyReplyListFragment$i */
    public final class C17873i implements PullToRefreshListView.InterfaceC26152c {
        public C17873i() {
        }

        public /* synthetic */ C17873i(MyReplyListFragment myReplyListFragment, C17865a c17865a) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            MyReplyListFragment.this.f64212u = true;
            MyReplyListFragment.this.f64195A = 0;
            MyReplyListFragment.this.m69887G9();
        }
    }

    /* renamed from: E9 */
    public final void m69911E9(long replyId) {
        for (int i11 = 0; i11 < this.f64211t.size(); i11++) {
            ReplyMe replyMe = this.f64211t.get(i11);
            if (replyMe.getId() == replyId) {
                this.f64211t.remove(i11);
                m69890J9(replyMe.getMsgId());
                this.f64204m.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: C9 */
    private void m69884C9(final int type) {
        if (C26117w.m106867s(this.f64217z) || this.f64216y != 1) {
            return;
        }
        new Thread(new RunnableC17869e(type)).start();
    }

    /* renamed from: D9 */
    private void m69885D9(Bundle bundle) {
        if (bundle.getBoolean("isDelete", false)) {
            m69911E9(bundle.getLong(C33668q.f128739i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m69886F9() {
        Intent intent = new Intent(this.f64196e, (Class<?>) MyReplySearcherActivity.class);
        intent.putExtra("args", new Bundle());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m69887G9() {
        this.f64197f.destroyLoader(1);
        Bundle bundle = new Bundle();
        int i11 = this.f64195A;
        if (i11 <= 0) {
            this.f64195A = 1;
        } else {
            this.f64195A = i11 + 1;
        }
        bundle.putString("url", C21883s.m87251sa(AccountManager.m97946E().m97969F().getPuid(), this.f64217z, this.f64195A, 20, 320));
        this.f64208q.setVisibility(8);
        this.f64205n.setVisibility(8);
        this.f64197f.initLoader(1, bundle, new C17872h(this, null));
    }

    /* renamed from: I9 */
    public static MyReplyListFragment m69889I9(Bundle args) {
        MyReplyListFragment myReplyListFragment = new MyReplyListFragment();
        myReplyListFragment.setArguments(args);
        return myReplyListFragment;
    }

    /* renamed from: N9 */
    private static List<Integer> m69893N9(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m69893N9(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m69888H9(final ReplyMe item) {
        if (item.getIsRead() == 0) {
            new C15915p2().m61434d(new C17868d(item));
        }
        int replyType = item.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        if (replyType == 1) {
            m69891K9(item);
        } else if (replyType == 2) {
            if (item.getNote() != null) {
                Intent intent = new Intent(this.f64196e, (Class<?>) ShowNoteActivity.class);
                intent.putExtra("uId", AccountManager.m97946E().m97969F().getUid());
                intent.putExtra("noteId", item.getNoteCid());
                intent.putExtra(C33668q.f128739i, item.getId());
                intent.putExtra("from", C10883e.f36823G);
                startActivityForResult(intent, 18);
            } else {
                return;
            }
        } else if (replyType == 3) {
            if (item.getNotice() != null) {
                Intent intent2 = new Intent(this.f64196e, (Class<?>) NoticeBodyActivity.class);
                intent2.putExtra(C33668q.f128738h, item.getNoticeId());
                intent2.putExtra(C33668q.f128739i, item.getId());
                intent2.putExtra("idCode", item.getNoticeIdCode());
                intent2.putExtra(C10883e.f36843a, C10883e.f36823G);
                startActivityForResult(intent2, 19);
            } else {
                return;
            }
        } else if (replyType == 4) {
            m69892L9(item);
        } else if (replyType == 5) {
            if (item.getSpecial() == null) {
                return;
            }
            SubjectReplyMe special = item.getSpecial();
            Topic topic = new Topic();
            topic.setId(item.getTopic().gettId());
            Group group = new Group();
            group.setId(special.getCircleId() + "");
            TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 10);
            topicArgsBean.setReplyId(item.getReplyId());
            C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
            Bundle bundle = new Bundle();
            bundle.putString("groupId", special.getCircleId() + "");
            bundle.putLong("topicId", item.getTopic().gettId());
            bundle.putLong(C33668q.f128739i, item.getReplyId());
            bundle.putInt("from", 10);
            Intent intent3 = new Intent(this.f64196e, (Class<?>) TopicBodyActivity.class);
            intent3.putExtra("args", bundle);
            startActivityForResult(intent3, 17);
        }
        m69884C9(22);
    }

    /* renamed from: J9 */
    private void m69890J9(String replyId) {
        if (C26117w.m106867s(replyId)) {
            return;
        }
        new Thread(new RunnableC17870f(replyId)).start();
    }

    /* renamed from: K9 */
    private void m69891K9(ReplyMe replyMe) {
        C6335d.m22919d().m23008u().mo22909i(f64192F, "openTopicBody...");
        if (replyMe.getCircle() == null) {
            return;
        }
        Topic topic = new Topic();
        topic.setId(replyMe.getTopic().gettId());
        Group group = new Group();
        group.setId(replyMe.getCircle().getcId() + "");
        TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 3);
        topicArgsBean.setShowFrom(true);
        topicArgsBean.setReplyId(replyMe.getReplyId());
        C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
        Intent intent = new Intent(this.f64196e, (Class<?>) TopicBodyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 3);
        bundle.putString("groupId", replyMe.getCircle().getcId() + "");
        bundle.putString("groupBBSId", replyMe.getCircle().getBbsid());
        bundle.putLong("topicId", replyMe.getTopic().gettId());
        bundle.putLong(C33668q.f128739i, replyMe.getReplyId());
        bundle.putBoolean("showFrom", true);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 17);
    }

    /* renamed from: L9 */
    private void m69892L9(ReplyMe replyMe) {
        if (replyMe.getCircle() == null) {
            return;
        }
        Topic topic = new Topic();
        topic.setId(replyMe.getTopic().gettId());
        Group group = new Group();
        group.setId(replyMe.getCircle().getcId() + "");
        group.setName(replyMe.getCircle().getcName() + "");
        TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 6);
        topicArgsBean.setShowFrom(true);
        topicArgsBean.setReplyId(replyMe.getReplyId());
        C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
        Intent intent = new Intent(this.f64196e, (Class<?>) TopicBodyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 6);
        bundle.putString("groupId", replyMe.getCircle().getcId() + "");
        bundle.putString(C14164z.f48667f, replyMe.getCircle().getcName() + "");
        bundle.putLong("topicId", replyMe.getTopic().gettId());
        bundle.putLong(C33668q.f128739i, replyMe.getReplyId());
        bundle.putBoolean("showFrom", true);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    private void initView(View view) {
        boolean z11;
        if (getArguments() != null) {
            z11 = getArguments().getBoolean("isShowTopBar");
        } else {
            z11 = true;
        }
        C17865a c17865a = null;
        if (z11) {
            view.findViewById(C8207R.id.viewTitleBar).setVisibility(0);
            Button button = (Button) view.findViewById(C8207R.id.btnLeft);
            this.f64198g = button;
            button.setOnClickListener(new ViewOnClickListenerC17871g(this, c17865a));
            TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
            this.f64199h = textView;
            textView.setText("我的回复");
            Button button2 = (Button) view.findViewById(C8207R.id.btnRight2);
            this.f64200i = button2;
            button2.setOnClickListener(new ViewOnClickListenerC17871g(this, c17865a));
            this.f64200i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_go_group_info), (Drawable) null, (Drawable) null, (Drawable) null);
            Button button3 = (Button) view.findViewById(C8207R.id.btnRight);
            this.f64201j = button3;
            button3.setOnClickListener(new ViewOnClickListenerC17871g(this, c17865a));
            this.f64200i.setVisibility(8);
            this.f64201j.setVisibility(8);
        } else {
            view.findViewById(C8207R.id.viewTitleBar).setVisibility(8);
        }
        PullToRefreshListView pullToRefreshListView = (PullToRefreshListView) view.findViewById(C8207R.id.lvReply);
        this.f64203l = pullToRefreshListView;
        pullToRefreshListView.mo107119c();
        this.f64203l.setOnItemClickListener(new C17865a());
        if (this.f64216y != 1) {
            View viewInflate = LayoutInflater.from(this.f64196e).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            this.f64215x = viewInflate;
            SearchBar searchBar = (SearchBar) viewInflate.findViewById(C8207R.id.searchBar);
            searchBar.setContainerColor(Color.parseColor("#f9f9f9"));
            searchBar.setCenterContainerResource(C8207R.drawable.search_bg_night_bg_write);
            this.f64215x.setOnClickListener(new ViewOnClickListenerC17871g(this, c17865a));
            this.f64203l.addHeaderView(this.f64215x);
        }
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this.f64196e);
        this.f64202k = viewTopicListFooter;
        viewTopicListFooter.m61055d(getString(C8207R.string.public_list_no_more_hint));
        this.f64203l.addFooterView(this.f64202k);
        this.f64203l.setOnRefreshListener(new C17873i(this, c17865a));
        this.f64203l.setOnScrollListener(new C17866b());
        this.f64202k.setTopicListFooterListener(new C17867c());
        View viewFindViewById = view.findViewById(C8207R.id.viewReload);
        this.f64208q = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f64208q.setOnClickListener(new ViewOnClickListenerC17871g(this, c17865a));
        this.f64211t = new ArrayList();
        C18509f0 c18509f0 = new C18509f0(this.f64196e, this.f64211t);
        this.f64204m = c18509f0;
        if (this.f64216y == 1) {
            c18509f0.m72662q(this.f64217z);
        }
        this.f64203l.setAdapter((BaseAdapter) this.f64204m);
        this.f64205n = (RelativeLayout) view.findViewById(C8207R.id.rl_no_list_tip);
        this.f64206o = (ImageView) view.findViewById(C8207R.id.iv_no_data_tip);
        this.f64207p = (TextView) view.findViewById(C8207R.id.tv_no_data_tip);
        this.f64206o.setVisibility(8);
        this.f64207p.setText(getString(C8207R.string.no_conversation_message));
        this.f64203l.m107127k();
        View viewFindViewById2 = view.findViewById(C8207R.id.viewLoading);
        this.f64209r = viewFindViewById2;
        this.f64210s = (TextView) viewFindViewById2.findViewById(C8207R.id.tvLoading);
    }

    /* renamed from: M9 */
    public void m69912M9(int uId) {
        startActivity(C24702w.m101055b(getContext(), null, uId + ""));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 17 && resultCode == -1) {
            if (data != null && (extras3 = data.getExtras()) != null) {
                if (extras3.getBoolean("isDelete", false)) {
                    long j11 = extras3.getLong(C33668q.f128739i);
                    for (int i11 = 0; i11 < this.f64211t.size(); i11++) {
                        ReplyMe replyMe = this.f64211t.get(i11);
                        if (replyMe.getReplyId() == j11) {
                            this.f64211t.remove(i11);
                            m69890J9(replyMe.getMsgId());
                            this.f64204m.notifyDataSetChanged();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 18 && resultCode == -1) {
            if (data != null && (extras2 = data.getExtras()) != null) {
                m69885D9(extras2);
                return;
            }
            return;
        }
        if (requestCode == 19 && resultCode == -1 && data != null && (extras = data.getExtras()) != null) {
            m69885D9(extras);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f64196e = activity;
        this.f64197f = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            this.f64196e.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f64216y = arguments.getInt("from");
            this.f64217z = arguments.getString("searchContent");
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_replyme_list, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f64214w) {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager.getBackStackEntryCount() > 0) {
                fragmentManager.popBackStack();
            }
            this.f64214w = false;
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
