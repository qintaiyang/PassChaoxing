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
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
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
public class TopicCheckListFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: F */
    public static final int f49643F = 65280;

    /* renamed from: G */
    public static final int f49644G = 65281;

    /* renamed from: H */
    public static final int f49645H = 65282;

    /* renamed from: I */
    public static final int f49646I = 65280;

    /* renamed from: J */
    public static final int f49647J = 65281;

    /* renamed from: K */
    public static final String f49648K = "fromType";

    /* renamed from: L */
    public static final int f49649L = 0;

    /* renamed from: M */
    public static final int f49650M = 1;

    /* renamed from: N */
    public static final int f49651N = 20;

    /* renamed from: A */
    public boolean f49652A;

    /* renamed from: D */
    public C21127j f49655D;

    /* renamed from: e */
    public Group f49657e;

    /* renamed from: f */
    public View f49658f;

    /* renamed from: g */
    public TextView f49659g;

    /* renamed from: h */
    public View f49660h;

    /* renamed from: i */
    public RecyclerView f49661i;

    /* renamed from: j */
    public int f49662j;

    /* renamed from: k */
    public CourseGroupClassItem f49663k;

    /* renamed from: n */
    public TopicCheckListAdapter f49666n;

    /* renamed from: o */
    public Activity f49667o;

    /* renamed from: p */
    public ListFooter f49668p;

    /* renamed from: r */
    public SmartRefreshLayout f49670r;

    /* renamed from: t */
    public int f49672t;

    /* renamed from: u */
    public View f49673u;

    /* renamed from: w */
    public View f49675w;

    /* renamed from: x */
    public View f49676x;

    /* renamed from: y */
    public View f49677y;

    /* renamed from: z */
    public View f49678z;

    /* renamed from: l */
    public String f49664l = "";

    /* renamed from: m */
    public List<TopicCheck> f49665m = new ArrayList();

    /* renamed from: q */
    public Handler f49669q = new Handler();

    /* renamed from: s */
    public String f49671s = "";

    /* renamed from: v */
    public boolean f49674v = false;

    /* renamed from: B */
    public BaseArrayRecyclerViewAdapter.InterfaceC12227c f49653B = new C14381k();

    /* renamed from: C */
    public TopicCheckListAdapter.InterfaceC14370s f49654C = new C14382l();

    /* renamed from: E */
    public DataLoader.OnCompleteListener f49656E = new C14373c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$a */
    public class DialogInterfaceOnClickListenerC14371a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49679a;

        public DialogInterfaceOnClickListenerC14371a(final TopicCheck val$topic) {
            this.f49679a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicCheckListFragment.this.m55512D9(this.f49679a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$b */
    public class C14372b implements C21127j.b {
        public C14372b() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TopicCheckListFragment.this.f49666n.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$c */
    public class C14373c implements DataLoader.OnCompleteListener {
        public C14373c() {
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
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$d */
    public class C14374d extends RecyclerView.OnScrollListener {
        public C14374d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            TopicCheckListFragment.this.m55525U9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$e */
    public class C14375e implements InterfaceC33815h {
        public C14375e() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            TopicCheckListFragment.this.m55527W9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$f */
    public class ViewOnClickListenerC14376f implements View.OnClickListener {
        public ViewOnClickListenerC14376f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicCheckListFragment.this.m55515G9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$g */
    public class C14377g implements ListFooter.InterfaceC26135b {
        public C14377g() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            TopicCheckListFragment.this.m55549P9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$h */
    public class RunnableC14378h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14378h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicCheckListFragment.this.m55525U9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$i */
    public class RunnableC14379i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14379i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicCheckListFragment.this.m55525U9();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$j */
    public class ViewOnClickListenerC14380j implements View.OnClickListener {
        public ViewOnClickListenerC14380j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicCheckListFragment.this.m55549P9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$k */
    public class C14381k implements BaseArrayRecyclerViewAdapter.InterfaceC12227c {
        public C14381k() {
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
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$l */
    public class C14382l implements TopicCheckListAdapter.InterfaceC14370s {
        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: a */
        public CourseGroupClassItem mo55503a() {
            return null;
        }

        public C14382l() {
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: e */
        public void mo55504e(String puid) {
            TopicCheckListFragment.this.m55551j8(puid);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: g */
        public void mo55506g(TopicCheck topic) {
            TopicCheckListFragment.this.m55526V9(topic);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: h */
        public void mo55507h(TopicCheck topic) {
            TopicCheckListFragment.this.m55528X9(topic);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: i */
        public void mo55508i(TopicCheck item) {
            TopicCheckListFragment.this.m55550T9(item);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: j */
        public UserFlower mo55509j(TopicCheck topic) {
            if (topic == null) {
                return null;
            }
            return TopicCheckListFragment.this.m55514F9(topic.getCreate_puid());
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
            TopicCheckListFragment.this.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.topic.TopicCheckListAdapter.InterfaceC14370s
        /* renamed from: f */
        public void mo55505f(TopicCheck item) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$m */
    public class ViewOnClickListenerC14383m implements View.OnClickListener {
        public ViewOnClickListenerC14383m() {
        }

        public /* synthetic */ ViewOnClickListenerC14383m(TopicCheckListFragment topicCheckListFragment, C14374d c14374d) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.btnLeft) {
                TopicCheckListFragment.this.f49667o.onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListFragment$n */
    public class C14384n implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public TopicCheck f49691a;

        public C14384n() {
        }

        public C14384n(TopicCheck mTopic) {
            this.f49691a = mTopic;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        @NonNull
        public Loader<Result> onCreateLoader(int id2, @Nullable Bundle args) {
            DataLoader dataLoader = new DataLoader(TopicCheckListFragment.this.f49667o, args);
            dataLoader.setOnCompleteListener(TopicCheckListFragment.this.f49656E);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(@NonNull Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            TopicCheckListFragment.this.getLoaderManager().destroyLoader(id2);
            TopicCheckListFragment.this.f49676x.setVisibility(8);
            if (id2 == 65280) {
                TopicCheckListFragment.this.m55548I9(data);
            } else if (id2 == 65281 || id2 == 65282) {
                TopicCheckListFragment.this.f49674v = true;
                TopicCheckListFragment.this.m55547H9(data, this.f49691a);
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

    /* renamed from: A9 */
    private void m55511A9() {
        if (!this.f49665m.isEmpty()) {
            View view = this.f49678z;
            if (view != null) {
                view.setVisibility(0);
            }
            this.f49675w.setVisibility(8);
            return;
        }
        this.f49675w.setVisibility(0);
        View view2 = this.f49678z;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m55512D9(TopicCheck topic) {
        if (topic == null) {
            return;
        }
        getLoaderManager().destroyLoader(65281);
        String strM86862S3 = C21883s.m86862S3(AccountManager.m97946E().m97969F().getPuid(), topic.getUuid(), topic.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86862S3);
        this.f49676x.setVisibility(0);
        getLoaderManager().initLoader(65281, bundle, new C14384n(topic));
    }

    /* renamed from: E9 */
    private List<String> m55513E9() {
        ArrayList arrayList = new ArrayList();
        Iterator<TopicCheck> it = this.f49665m.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCreate_puid() + "");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public UserFlower m55514F9(String puid) {
        C21127j c21127j = this.f49655D;
        if (c21127j == null) {
            return null;
        }
        return c21127j.m83497d(puid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m55515G9() {
        Intent intent = new Intent(this.f49667o, (Class<?>) TopicCheckSearchActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("fromType", 1);
        bundle.putParcelable("group", this.f49657e);
        bundle.putParcelable("courseGroupItem", this.f49663k);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65281);
    }

    /* renamed from: J9 */
    private void m55516J9() {
        this.f49662j = (int) ((C6515e.m23596a(this.f49667o).getWidth() - C6514d.m23592a(this.f49667o, 36.0f)) / 2.0f);
        this.f49666n = new TopicCheckListAdapter(this.f49665m, this.f49667o);
        this.f49661i.setLayoutManager(new LinearLayoutManager(this.f49667o));
        if (this.f49672t != 1) {
            m55518L9();
        }
        m55517K9();
        this.f49661i.setAdapter(this.f49666n);
    }

    /* renamed from: K9 */
    private void m55517K9() {
        ListFooter listFooter = new ListFooter(this.f49667o);
        this.f49668p = listFooter;
        listFooter.setOnLoadMoreListener(new C14377g());
        this.f49668p.setLoadEnable(false);
        this.f49666n.m47209p(this.f49668p);
    }

    /* renamed from: L9 */
    private void m55518L9() {
        this.f49678z = LayoutInflater.from(this.f49667o).inflate(C8207R.layout.search_bar_normal_parent, (ViewGroup) null);
        this.f49678z.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.f49678z.setOnClickListener(new ViewOnClickListenerC14376f());
        this.f49666n.m47210q(this.f49678z);
    }

    /* renamed from: M9 */
    private void m55519M9() {
        C14374d c14374d = null;
        this.f49658f.setOnClickListener(new ViewOnClickListenerC14383m(this, c14374d));
        this.f49660h.setOnClickListener(new ViewOnClickListenerC14383m(this, c14374d));
        this.f49666n.m55497P(this.f49654C);
        this.f49666n.m47215z(this.f49653B);
        this.f49661i.addOnScrollListener(new C14374d());
        this.f49670r.mo121848U(new C14375e());
    }

    /* renamed from: O9 */
    private void m55521O9(View rootView) {
        this.f49658f = rootView.findViewById(C8207R.id.btnLeft);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f49659g = textView;
        textView.setVisibility(0);
        this.f49659g.setText(C8207R.string.topiccheck_list_title);
        this.f49660h = rootView.findViewById(C8207R.id.btnRight);
        this.f49661i = (RecyclerView) rootView.findViewById(C8207R.id.rvList);
        this.f49670r = (SmartRefreshLayout) rootView.findViewById(C8207R.id.refresh_layout);
        this.f49673u = rootView.findViewById(C8207R.id.toolbar);
        this.f49675w = rootView.findViewById(C8207R.id.tvEmptyMessage);
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f49676x = viewFindViewById;
        viewFindViewById.setVisibility(0);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.reload);
        this.f49677y = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        if (this.f49672t == 1 || this.f49652A) {
            this.f49673u.setVisibility(8);
        } else {
            this.f49673u.setVisibility(0);
        }
    }

    /* renamed from: Q9 */
    private void m55522Q9() {
        if (this.f49655D == null) {
            C21127j c21127j = new C21127j(getActivity(), getLoaderManager());
            this.f49655D = c21127j;
            c21127j.m83501h(new C14372b());
        }
    }

    /* renamed from: R9 */
    public static TopicCheckListFragment m55523R9(Bundle data) {
        TopicCheckListFragment topicCheckListFragment = new TopicCheckListFragment();
        topicCheckListFragment.setArguments(data);
        return topicCheckListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m55525U9() {
        if (this.f49668p.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f49661i.getLayoutManager();
            if (this.f49666n.mo26338r() <= linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f49668p.setLoadEnable(false);
            } else {
                this.f49668p.setLoadEnable(true);
                this.f49668p.m107019e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m55526V9(TopicCheck topic) {
        if (topic == null) {
            return;
        }
        getLoaderManager().destroyLoader(65282);
        String strM87128k7 = C21883s.m87128k7(AccountManager.m97946E().m97969F().getPuid(), topic.getUuid(), topic.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM87128k7);
        this.f49676x.setVisibility(0);
        getLoaderManager().initLoader(65282, bundle, new C14384n(topic));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m55527W9() {
        this.f49664l = "";
        m55549P9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m55528X9(TopicCheck topic) {
        CustomerDialog customerDialog = new CustomerDialog(this.f49667o);
        customerDialog.m24858C(getString(C8207R.string.common_delete_message));
        customerDialog.m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC14371a(topic)).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: B9 */
    public final Topic m55545B9(TopicCheck item) {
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

    /* renamed from: C9 */
    public final void m55546C9(TopicCheck topic) {
        if (topic == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f49665m.size(); i11++) {
            if (topic.getId() == this.f49665m.get(i11).getId()) {
                this.f49665m.remove(i11);
                return;
            }
        }
    }

    /* renamed from: I9 */
    public final void m55548I9(Result data) {
        this.f49670r.mo121849V();
        if (data.getStatus() != 1) {
            this.f49677y.setVisibility(0);
            this.f49677y.setOnClickListener(new ViewOnClickListenerC14380j());
            C6518a.m23606k(this.f49667o, data.getMessage()).m23623s();
            return;
        }
        TopicOffsetData topicOffsetData = (TopicOffsetData) data.getData();
        if (topicOffsetData == null) {
            return;
        }
        if (C26117w.m106867s(this.f49664l)) {
            this.f49665m.clear();
        }
        this.f49664l = topicOffsetData.getLastValue();
        List list = topicOffsetData.getList();
        if (list != null && !list.isEmpty()) {
            this.f49665m.addAll(list);
        }
        m55522Q9();
        this.f49666n.notifyDataSetChanged();
        m55511A9();
        if (topicOffsetData.getLastPage() == 0) {
            this.f49668p.setLoadEnable(true);
            this.f49668p.m107021g();
        } else {
            this.f49668p.setLoadEnable(true);
            this.f49668p.m107019e();
            this.f49669q.postDelayed(new RunnableC14379i(), 100L);
        }
    }

    /* renamed from: P9 */
    public final void m55549P9() {
        this.f49677y.setVisibility(8);
        getLoaderManager().destroyLoader(65280);
        CourseGroupClassItem courseGroupClassItem = this.f49663k;
        String strM86649D8 = C21883s.m86649D8(this.f49657e.getBbsid(), AccountManager.m97946E().m97969F().getPuid(), this.f49662j, courseGroupClassItem != null ? C14531c.m56036i(courseGroupClassItem, 1) : "", this.f49671s, 20, this.f49664l);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86649D8);
        getLoaderManager().initLoader(65280, bundle, new C14384n());
    }

    public void notifyDataSetChanged() {
        TopicCheckListAdapter topicCheckListAdapter = this.f49666n;
        if (topicCheckListAdapter != null) {
            topicCheckListAdapter.notifyDataSetChanged();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (!this.f49674v) {
            m55524S9();
            return false;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putBoolean("change", this.f49674v);
        intent.putExtras(bundle);
        getActivity().setResult(-1, intent);
        getActivity().finish();
        return true;
    }

    /* renamed from: N9 */
    private boolean m55520N9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f49652A = arguments.getBoolean(TopicCheckAndReplyTabActivity.f49523m, false);
        Group group = (Group) arguments.getParcelable("group");
        this.f49657e = group;
        if (group == null) {
            return false;
        }
        this.f49663k = (CourseGroupClassItem) arguments.getParcelable("courseGroupItem");
        this.f49672t = arguments.getInt("fromType", 0);
        return true;
    }

    /* renamed from: S9 */
    private void m55524S9() {
        EventBus.getDefault().post(new C40753p("topicCheckList"));
    }

    /* renamed from: H9 */
    public final void m55547H9(Result data, TopicCheck topic) {
        if (data.getStatus() == 1) {
            m55546C9(topic);
            m55511A9();
            m55524S9();
            this.f49669q.postDelayed(new RunnableC14378h(), 100L);
            this.f49666n.notifyDataSetChanged();
        }
        C6518a.m23606k(this.f49667o, data.getMessage()).m23623s();
    }

    /* renamed from: T9 */
    public final void m55550T9(TopicCheck item) {
        if (!isAdded() || item == null) {
            return;
        }
        C14108f0.m54197h().m54219r(this.f49667o, this.f49657e, m55545B9(item), new ArrayList<>(), 0, true, C10883e.f36890x0, this.f49663k, null);
    }

    /* renamed from: j8 */
    public void m55551j8(String userPuId) {
        startActivity(C24702w.m101054a(getContext(), userPuId));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TopicCheck topicCheck;
        if (requestCode == 65280) {
            if (resultCode == -1 && data != null && (topicCheck = (TopicCheck) data.getExtras().getParcelable("topic")) != null) {
                m55546C9(topicCheck);
                this.f49666n.notifyDataSetChanged();
                this.f49674v = true;
                return;
            }
            return;
        }
        if (requestCode == 65281 && resultCode == -1 && data != null && data.getExtras().getBoolean("change")) {
            m55527W9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f49667o = activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (!m55520N9()) {
            this.f49667o.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_check_list, (ViewGroup) null);
        EventBus.getDefault().register(this);
        m55521O9(viewInflate);
        m55516J9();
        m55519M9();
        m55549P9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe
    public void onRefreshData(C40753p event) {
        Topic topicM165601d;
        if (event.m165598a().equals(C40753p.f148411j) && (topicM165601d = event.m165601d()) != null) {
            TopicCheck topicCheck = new TopicCheck();
            topicCheck.setId(topicM165601d.getId());
            m55546C9(topicCheck);
            this.f49666n.notifyDataSetChanged();
            this.f49674v = true;
        }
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

    /* renamed from: z9 */
    public void m55552z9(String kw2) {
        if (C26117w.m106867s(kw2)) {
            return;
        }
        this.f49671s = kw2;
        this.f49664l = "";
        TopicCheckListAdapter topicCheckListAdapter = this.f49666n;
        if (topicCheckListAdapter != null) {
            topicCheckListAdapter.m55494M(kw2);
        }
        m55549P9();
    }
}
