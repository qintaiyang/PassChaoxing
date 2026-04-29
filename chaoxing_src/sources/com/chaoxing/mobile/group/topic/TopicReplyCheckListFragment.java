package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.module.TopicOffsetData;
import com.chaoxing.mobile.group.topic.TopicCheckListAdapter;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import e20.InterfaceC32703g;
import i20.InterfaceC33815h;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1017vh.C40753p;
import p1122yh.C41639f;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReplyCheckListFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: H */
    public static final int f49966H = 65280;

    /* renamed from: I */
    public static final int f49967I = 65281;

    /* renamed from: J */
    public static final int f49968J = 65282;

    /* renamed from: K */
    public static final int f49969K = 65280;

    /* renamed from: L */
    public static final int f49970L = 65281;

    /* renamed from: M */
    public static final String f49971M = "fromType";

    /* renamed from: N */
    public static final int f49972N = 0;

    /* renamed from: O */
    public static final int f49973O = 1;

    /* renamed from: P */
    public static final int f49974P = 20;

    /* renamed from: A */
    public boolean f49975A;

    /* renamed from: C */
    public CourseGroupClassItem f49977C;

    /* renamed from: F */
    public C21127j f49980F;

    /* renamed from: e */
    public Group f49982e;

    /* renamed from: f */
    public View f49983f;

    /* renamed from: g */
    public TextView f49984g;

    /* renamed from: h */
    public View f49985h;

    /* renamed from: i */
    public RecyclerView f49986i;

    /* renamed from: j */
    public int f49987j;

    /* renamed from: k */
    public CourseGroupClassItem f49988k;

    /* renamed from: n */
    public TopicCheckListAdapter f49991n;

    /* renamed from: o */
    public Activity f49992o;

    /* renamed from: p */
    public ListFooter f49993p;

    /* renamed from: r */
    public SmartRefreshLayout f49995r;

    /* renamed from: t */
    public int f49997t;

    /* renamed from: u */
    public View f49998u;

    /* renamed from: w */
    public TextView f50000w;

    /* renamed from: x */
    public View f50001x;

    /* renamed from: y */
    public View f50002y;

    /* renamed from: z */
    public View f50003z;

    /* renamed from: l */
    public String f49989l = "";

    /* renamed from: m */
    public List<TopicCheck> f49990m = new ArrayList();

    /* renamed from: q */
    public Handler f49994q = new Handler();

    /* renamed from: s */
    public String f49996s = "";

    /* renamed from: v */
    public boolean f49999v = false;

    /* renamed from: B */
    public BaseArrayRecyclerViewAdapter.InterfaceC12227c f49976B = new C14484k();

    /* renamed from: D */
    public ArrayList<TopicFolder> f49978D = new ArrayList<>();

    /* renamed from: E */
    public TopicCheckListAdapter.InterfaceC14370s f49979E = new C14485l();

    /* renamed from: G */
    public DataLoader.OnCompleteListener f49981G = new C14476c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$a */
    public class DialogInterfaceOnClickListenerC14474a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f50004a;

        public DialogInterfaceOnClickListenerC14474a(final TopicCheck val$topic) {
            this.f50004a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicReplyCheckListFragment.this.m55854G9(this.f50004a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$b */
    public class C14475b implements C21127j.b {
        public C14475b() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TopicReplyCheckListFragment.this.f49991n.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$c */
    public class C14476c implements DataLoader.OnCompleteListener {
        public C14476c() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (loaderId == 65280) {
                C41639f.m168617a(applicationContext, result, TopicCheck.class);
            } else {
                if (loaderId != 65281 && loaderId != 65282) {
                    return;
                }
                DataParser.parseResultStatus(applicationContext, result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$d */
    public class C14477d extends RecyclerView.OnScrollListener {
        public C14477d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            TopicReplyCheckListFragment.this.m55871X9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$e */
    public class C14478e implements InterfaceC33815h {
        public C14478e() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            TopicReplyCheckListFragment.this.m55873Z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$f */
    public class ViewOnClickListenerC14479f implements View.OnClickListener {
        public ViewOnClickListenerC14479f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicReplyCheckListFragment.this.m55857J9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$g */
    public class C14480g implements ListFooter.InterfaceC26135b {
        public C14480g() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            TopicReplyCheckListFragment.this.m55866S9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$h */
    public class RunnableC14481h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14481h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicReplyCheckListFragment.this.m55871X9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$i */
    public class RunnableC14482i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14482i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicReplyCheckListFragment.this.m55871X9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$j */
    public class ViewOnClickListenerC14483j implements View.OnClickListener {
        public ViewOnClickListenerC14483j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicReplyCheckListFragment.this.m55866S9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$k */
    public class C14484k implements BaseArrayRecyclerViewAdapter.InterfaceC12227c {
        public C14484k() {
        }

        @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter.InterfaceC12227c
        /* renamed from: a */
        public void mo26403a(View view) {
            if (view == null || !(view instanceof ListFooter)) {
                return;
            }
            ((ListFooter) view).m107024j();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$l */
    public class C14485l implements TopicCheckListAdapter.InterfaceC14370s {
        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: a */
        public CourseGroupClassItem mo55503a() {
            return null;
        }

        public C14485l() {
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: e */
        public void mo55504e(String puid) {
            TopicReplyCheckListFragment.this.m55893j8(puid);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: g */
        public void mo55506g(TopicCheck topic) {
            TopicReplyCheckListFragment.this.m55872Y9(topic);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: h */
        public void mo55507h(TopicCheck topic) {
            TopicReplyCheckListFragment.this.m55874aa(topic);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: i */
        public void mo55508i(TopicCheck item) {
            TopicReplyCheckListFragment.this.m55870W9(item);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: j */
        public UserFlower mo55509j(TopicCheck topic) {
            if (topic == null) {
                return null;
            }
            return TopicReplyCheckListFragment.this.m55856I9(topic.getCreate_puid());
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: f */
        public void mo55505f(TopicCheck item) {
            if (!C33960f.m137133i() && item != null) {
                ChatCourseInfo chatCourseInfo = (ChatCourseInfo) TopicReplyCheckListFragment.this.getArguments().getParcelable("clazzData");
                Topic topic = new Topic();
                topic.setBbsid(item.getBbsid());
                topic.setId(item.getTopic_id());
                C14108f0.m54197h().m54219r(TopicReplyCheckListFragment.this.f49992o, TopicReplyCheckListFragment.this.f49982e, topic, TopicReplyCheckListFragment.this.f49978D, 0, true, 0, TopicReplyCheckListFragment.this.f49977C, chatCourseInfo);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: k */
        public void mo55510k(TopicCheck topic) {
            int i11;
            if (topic.getIsAttachmentFold() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            topic.setIsAttachmentFold(i11);
            TopicReplyCheckListFragment.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$m */
    public class ViewOnClickListenerC14486m implements View.OnClickListener {
        public ViewOnClickListenerC14486m() {
        }

        public /* synthetic */ ViewOnClickListenerC14486m(TopicReplyCheckListFragment topicReplyCheckListFragment, C14477d c14477d) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.btnLeft) {
                TopicReplyCheckListFragment.this.f49992o.onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicReplyCheckListFragment$n */
    public class C14487n implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public TopicCheck f50016a;

        public C14487n() {
        }

        public C14487n(TopicCheck mTopic) {
            this.f50016a = mTopic;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        @NonNull
        public Loader<Result> onCreateLoader(int id2, @Nullable Bundle args) {
            DataLoader dataLoader = new DataLoader(TopicReplyCheckListFragment.this.f49992o, args);
            dataLoader.setOnCompleteListener(TopicReplyCheckListFragment.this.f49981G);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(@NonNull Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            TopicReplyCheckListFragment.this.getLoaderManager().destroyLoader(id2);
            TopicReplyCheckListFragment.this.f50001x.setVisibility(8);
            if (id2 == 65280) {
                TopicReplyCheckListFragment.this.m55859L9(data);
            } else if (id2 == 65281 || id2 == 65282) {
                TopicReplyCheckListFragment.this.f49999v = true;
                TopicReplyCheckListFragment.this.m55858K9(data, this.f50016a);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(@NonNull Loader<Result> loader) {
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: D9 */
    private void m55851D9() {
        if (!this.f49990m.isEmpty()) {
            View view = this.f50003z;
            if (view != null) {
                view.setVisibility(0);
            }
            this.f50000w.setVisibility(8);
            return;
        }
        this.f50000w.setVisibility(0);
        View view2 = this.f50003z;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    /* renamed from: E9 */
    private Topic m55852E9(TopicCheck item) {
        Topic topic = new Topic();
        topic.setGroup(item.getGroup());
        topic.setTopicBody(item.getTopicBody());
        topic.setChoice(item.getChoice());
        topic.setContent(item.getContent());
        topic.setContent_imgs(item.getContent_imgs());
        topic.setCreaterId(item.getCreaterId());
        topic.setCreaterName(item.getCreaterName());
        topic.setCreate_time(item.getCreate_time());
        topic.setId(item.getId());
        topic.setIsPraise(item.getIsPraise());
        topic.setLastReply(item.getLastReply());
        topic.setPhoto(item.getPhoto());
        topic.setPraise_count(item.getPraise_count());
        topic.setReply_count(item.getReply_count());
        topic.setTitle(item.getTitle());
        topic.setUpdate_time(item.getUpdate_time());
        topic.setUserAuth(item.getUserAuth());
        topic.setCreaterFacility(item.getCreaterFacility());
        topic.setFolderId(item.getFolderId());
        topic.setCircle(item.getCircle());
        topic.setScore(item.getScore());
        topic.setTop(item.getTop());
        topic.setIsRepost(item.getIsRepost());
        topic.setType(item.getType());
        topic.setAttachment(item.getAttachment());
        topic.setReadPersonCount(item.getReadPersonCount());
        topic.setShareUrl(item.getShareUrl());
        topic.setAlreadlyRead(item.getAlreadlyRead());
        topic.setUuid(item.getUuid());
        topic.setBbsid(item.getBbsid());
        topic.setCreate_puid(item.getCreate_puid());
        topic.setRemind(item.getRemind());
        topic.setPrefix(item.getPrefix());
        return topic;
    }

    /* renamed from: F9 */
    private void m55853F9(TopicCheck topic) {
        if (topic == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f49990m.size(); i11++) {
            if (topic.getId() == this.f49990m.get(i11).getId()) {
                this.f49990m.remove(i11);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m55854G9(TopicCheck topic) {
        if (topic == null) {
            return;
        }
        getLoaderManager().destroyLoader(65281);
        String strM87182o1 = C21883s.m87182o1(AccountManager.m97946E().m97969F().getPuid(), topic.getUuid(), topic.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87182o1);
        this.f50001x.setVisibility(0);
        getLoaderManager().initLoader(65281, bundle, new C14487n(topic));
    }

    /* renamed from: H9 */
    private List<String> m55855H9() {
        ArrayList arrayList = new ArrayList();
        Iterator<TopicCheck> it = this.f49990m.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCreate_puid() + "");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public UserFlower m55856I9(String puid) {
        C21127j c21127j = this.f49980F;
        if (c21127j == null) {
            return null;
        }
        return c21127j.m83497d(puid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m55857J9() {
        Intent intent = new Intent(this.f49992o, (Class<?>) TopicReplyCheckSearchActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("fromType", 1);
        bundle.putParcelable("group", this.f49982e);
        bundle.putParcelable("courseGroupItem", this.f49988k);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65281);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m55859L9(Result data) {
        this.f49995r.mo121849V();
        if (data.getStatus() != 1) {
            this.f50002y.setVisibility(0);
            this.f50002y.setOnClickListener(new ViewOnClickListenerC14483j());
            C6518a.m23606k(this.f49992o, data.getMessage()).m23623s();
            return;
        }
        TopicOffsetData topicOffsetData = (TopicOffsetData) data.getData();
        if (topicOffsetData == null) {
            return;
        }
        if (C26117w.m106867s(this.f49989l)) {
            this.f49990m.clear();
        }
        this.f49989l = topicOffsetData.getLastValue();
        List list = topicOffsetData.getList();
        if (list != null && !list.isEmpty()) {
            this.f49990m.addAll(list);
        }
        m55867T9();
        this.f49991n.notifyDataSetChanged();
        m55851D9();
        if (topicOffsetData.getLastPage() == 0) {
            this.f49993p.setLoadEnable(true);
            this.f49993p.m107021g();
        } else {
            this.f49993p.setLoadEnable(true);
            this.f49993p.m107019e();
            this.f49994q.postDelayed(new RunnableC14482i(), 20L);
        }
    }

    /* renamed from: M9 */
    private void m55860M9() {
        this.f50000w.setText(getString(C8207R.string.topicreply_list_nullhint));
        this.f49987j = (int) ((C6515e.m23597b(C6515e.m23600e(this.f49992o)).getWidth() - C6514d.m23592a(this.f49992o, 36.0f)) / 2.0f);
        TopicCheckListAdapter topicCheckListAdapter = new TopicCheckListAdapter(this.f49990m, this.f49992o);
        this.f49991n = topicCheckListAdapter;
        topicCheckListAdapter.m55495N(1);
        this.f49986i.setLayoutManager(new LinearLayoutManager(this.f49992o));
        if (this.f49997t != 1) {
            m55862O9();
        }
        m55861N9();
        this.f49986i.setAdapter(this.f49991n);
    }

    /* renamed from: N9 */
    private void m55861N9() {
        ListFooter listFooter = new ListFooter(this.f49992o);
        this.f49993p = listFooter;
        listFooter.setOnLoadMoreListener(new C14480g());
        this.f49993p.setLoadEnable(false);
        this.f49991n.m47209p(this.f49993p);
    }

    /* renamed from: O9 */
    private void m55862O9() {
        this.f50003z = LayoutInflater.from(this.f49992o).inflate(C8207R.layout.search_bar_normal_parent, (ViewGroup) null);
        this.f50003z.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.f50003z.setOnClickListener(new ViewOnClickListenerC14479f());
        this.f49991n.m47210q(this.f50003z);
    }

    /* renamed from: P9 */
    private void m55863P9() {
        C14477d c14477d = null;
        this.f49983f.setOnClickListener(new ViewOnClickListenerC14486m(this, c14477d));
        this.f49985h.setOnClickListener(new ViewOnClickListenerC14486m(this, c14477d));
        this.f49991n.m55497P(this.f49979E);
        this.f49991n.m47215z(this.f49976B);
        this.f49986i.addOnScrollListener(new C14477d());
        this.f49995r.mo121848U(new C14478e());
    }

    /* renamed from: R9 */
    private void m55865R9(View rootView) {
        this.f49983f = rootView.findViewById(C8207R.id.btnLeft);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f49984g = textView;
        textView.setVisibility(0);
        this.f49984g.setText(getString(C8207R.string.comment_review_tab));
        this.f49985h = rootView.findViewById(C8207R.id.btnRight);
        this.f49986i = (RecyclerView) rootView.findViewById(C8207R.id.rvList);
        this.f49995r = (SmartRefreshLayout) rootView.findViewById(C8207R.id.refresh_layout);
        this.f49998u = rootView.findViewById(C8207R.id.toolbar);
        this.f50000w = (TextView) rootView.findViewById(C8207R.id.tvEmptyMessage);
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f50001x = viewFindViewById;
        viewFindViewById.setVisibility(0);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.reload);
        this.f50002y = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        if (this.f49997t == 1 || this.f49975A) {
            this.f49998u.setVisibility(8);
        } else {
            this.f49998u.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m55866S9() {
        this.f50002y.setVisibility(8);
        getLoaderManager().destroyLoader(65280);
        String strM87173n7 = C21883s.m87173n7(AccountManager.m97946E().m97969F().getPuid(), this.f49982e.getBbsid(), this.f49989l, this.f49996s, 20);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87173n7);
        getLoaderManager().initLoader(65280, bundle, new C14487n());
    }

    /* renamed from: T9 */
    private void m55867T9() {
        if (this.f49980F == null) {
            C21127j c21127j = new C21127j(getActivity(), getLoaderManager());
            this.f49980F = c21127j;
            c21127j.m83501h(new C14475b());
        }
    }

    /* renamed from: U9 */
    public static TopicReplyCheckListFragment m55868U9(Bundle data) {
        TopicReplyCheckListFragment topicReplyCheckListFragment = new TopicReplyCheckListFragment();
        topicReplyCheckListFragment.setArguments(data);
        return topicReplyCheckListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m55871X9() {
        if (this.f49993p.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f49986i.getLayoutManager();
            if (this.f49991n.mo26338r() <= linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f49993p.setLoadEnable(false);
            } else {
                this.f49993p.setLoadEnable(true);
                this.f49993p.m107019e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m55872Y9(TopicCheck topic) {
        if (topic == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22935D("releaseTopic..");
        getLoaderManager().destroyLoader(65282);
        String strM87240s = C21883s.m87240s(AccountManager.m97946E().m97969F().getPuid(), topic.getUuid(), topic.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87240s);
        this.f50001x.setVisibility(0);
        getLoaderManager().initLoader(65282, bundle, new C14487n(topic));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m55873Z9() {
        this.f49989l = "";
        m55866S9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m55874aa(TopicCheck topic) {
        CustomerDialog customerDialog = new CustomerDialog(this.f49992o);
        customerDialog.m24858C(getString(C8207R.string.common_delete_message));
        customerDialog.m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC14474a(topic)).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    public void notifyDataSetChanged() {
        TopicCheckListAdapter topicCheckListAdapter = this.f49991n;
        if (topicCheckListAdapter != null) {
            topicCheckListAdapter.notifyDataSetChanged();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (!this.f49999v) {
            m55869V9();
            return false;
        }
        m55869V9();
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putBoolean("change", this.f49999v);
        intent.putExtras(bundle);
        getActivity().setResult(-1, intent);
        getActivity().finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m55858K9(Result data, TopicCheck topic) {
        if (data.getStatus() == 1) {
            m55853F9(topic);
            m55851D9();
            this.f49994q.postDelayed(new RunnableC14481h(), 100L);
            this.f49991n.notifyDataSetChanged();
        }
        C6518a.m23606k(this.f49992o, data.getMessage()).m23623s();
    }

    /* renamed from: Q9 */
    private boolean m55864Q9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f49975A = arguments.getBoolean(TopicCheckAndReplyTabActivity.f49523m, false);
        Group group = (Group) arguments.getParcelable("group");
        this.f49982e = group;
        if (group == null) {
            return false;
        }
        this.f49988k = (CourseGroupClassItem) arguments.getParcelable("courseGroupItem");
        this.f49997t = arguments.getInt("fromType", 0);
        return true;
    }

    /* renamed from: V9 */
    private void m55869V9() {
        EventBus.getDefault().post(new C40753p("topicCheckList"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m55870W9(TopicCheck item) {
        isAdded();
    }

    /* renamed from: C9 */
    public void m55892C9(String kw2) {
        if (C26117w.m106867s(kw2)) {
            return;
        }
        this.f49996s = kw2;
        this.f49989l = "";
        TopicCheckListAdapter topicCheckListAdapter = this.f49991n;
        if (topicCheckListAdapter != null) {
            topicCheckListAdapter.m55494M(kw2);
        }
        m55866S9();
    }

    /* renamed from: j8 */
    public void m55893j8(String userPuId) {
        startActivity(C24702w.m101054a(getContext(), userPuId));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TopicCheck topicCheck;
        if (requestCode == 65280) {
            if (resultCode == -1 && data != null && (topicCheck = (TopicCheck) data.getExtras().getParcelable("topic")) != null) {
                m55853F9(topicCheck);
                this.f49991n.notifyDataSetChanged();
                this.f49999v = true;
                return;
            }
            return;
        }
        if (requestCode == 65281 && resultCode == -1 && data != null && data.getExtras().getBoolean("change")) {
            m55873Z9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f49992o = activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (!m55864Q9()) {
            this.f49992o.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_check_list, (ViewGroup) null);
        m55865R9(viewInflate);
        m55860M9();
        m55863P9();
        m55866S9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Subscribe
    public void onRefreshData(C40753p event) {
        event.m165598a().equals(C40753p.f148411j);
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
