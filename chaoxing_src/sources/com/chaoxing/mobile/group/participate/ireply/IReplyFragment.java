package com.chaoxing.mobile.group.participate.ireply;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.C15961w;
import com.chaoxing.mobile.group.Circle4ReplyMe;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.ReplyMe;
import com.chaoxing.mobile.group.SubjectReplyMe;
import com.chaoxing.mobile.group.Topic4ReplyMe;
import com.chaoxing.mobile.group.WebComment;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.C15915p2;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.group.viewmodel.TopicReleasedModel;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import hk.C33668q;
import java.util.ArrayList;
import java.util.List;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IReplyFragment extends BaseFragment {

    /* renamed from: D */
    public static final int f49068D = 17;

    /* renamed from: E */
    public static final int f49069E = 20;

    /* renamed from: e */
    public Group f49073e;

    /* renamed from: f */
    public Context f49074f;

    /* renamed from: g */
    public PullToRefreshListView f49075g;

    /* renamed from: h */
    public View f49076h;

    /* renamed from: i */
    public RelativeLayout f49077i;

    /* renamed from: j */
    public ImageView f49078j;

    /* renamed from: k */
    public TextView f49079k;

    /* renamed from: l */
    public View f49080l;

    /* renamed from: m */
    public TextView f49081m;

    /* renamed from: n */
    public C15961w f49082n;

    /* renamed from: o */
    public String f49083o;

    /* renamed from: p */
    public ViewTopicListFooter f49084p;

    /* renamed from: r */
    public boolean f49086r;

    /* renamed from: u */
    public TopicReleasedModel f49089u;

    /* renamed from: v */
    public String f49090v;

    /* renamed from: q */
    public long f49085q = 0;

    /* renamed from: s */
    public int f49087s = 0;

    /* renamed from: t */
    public ArrayList<ReplyMe> f49088t = new ArrayList<>();

    /* renamed from: w */
    public int f49091w = 0;

    /* renamed from: x */
    public boolean f49092x = false;

    /* renamed from: y */
    public Handler f49093y = new Handler();

    /* renamed from: z */
    public AdapterView.OnItemClickListener f49094z = new C14219a();

    /* renamed from: A */
    public AbsListView.OnScrollListener f49070A = new C14220b();

    /* renamed from: B */
    public ViewTopicListFooter.InterfaceC15833c f49071B = new C14221c();

    /* renamed from: C */
    public C15961w.o f49072C = new C14222d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.IReplyFragment$a */
    public class C14219a implements AdapterView.OnItemClickListener {
        public C14219a() {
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
                IReplyFragment.this.m54931E9(replyMe);
                NBSActionInstrumentation.onItemClickExit();
            } else {
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.IReplyFragment$b */
    public class C14220b implements AbsListView.OnScrollListener {
        public C14220b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (IReplyFragment.this.f49084p.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                IReplyFragment.this.f49084p.m61059h(false, true);
            } else {
                IReplyFragment.this.f49084p.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && IReplyFragment.this.f49084p.getState() == 0 && IReplyFragment.this.f49084p.m61057f()) {
                IReplyFragment.this.f49084p.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.IReplyFragment$c */
    public class C14221c implements ViewTopicListFooter.InterfaceC15833c {
        public C14221c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            IReplyFragment.this.m54934H9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.IReplyFragment$d */
    public class C14222d implements C15961w.o {
        public C14222d() {
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: a */
        public void mo52235a(ReplyMe replyMe) {
            IReplyFragment.this.m54931E9(replyMe);
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: c */
        public void mo52237c(int uid) {
            IReplyFragment.this.m54938L9(uid);
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: d */
        public void mo52238d(ReplyMe item) {
            int replyType = item.getReplyType();
            if (replyType == 1) {
                C14125v.m54296k(IReplyFragment.this.getContext(), item.getCircle().getcId() + "", null, item.getCircle().getcName());
                return;
            }
            if (replyType == 2) {
                Intent intent = new Intent(IReplyFragment.this.f49074f, (Class<?>) ShareNoteListActivity.class);
                intent.putExtra("noteBookCid", item.getNotebook().getCid());
                intent.putExtra("noteBookName", item.getNotebook().getName());
                IReplyFragment.this.f49074f.startActivity(intent);
                return;
            }
            if (replyType == 3) {
                IReplyFragment.this.f49074f.startActivity(new Intent(IReplyFragment.this.f49074f, (Class<?>) NoticeListActivity.class));
            } else if (replyType == 4) {
                C14125v.m54296k(IReplyFragment.this.f49074f, item.getCircle().getcId() + "", null, item.getCircle().getcName());
            }
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: b */
        public void mo52236b(int puid) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.IReplyFragment$e */
    public class C14223e implements Observer<C32518b<TData<TopicListReply>>> {
        public C14223e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<TopicListReply>> tDataApiResponse) {
            IReplyFragment.this.f49084p.m61058g();
            if (tDataApiResponse.m132375f()) {
                return;
            }
            if (tDataApiResponse.f125855c.getResult() == 1) {
                IReplyFragment.this.f49091w = tDataApiResponse.f125855c.getData().getLastPage();
                IReplyFragment.this.f49090v = tDataApiResponse.f125855c.getData().getLastValue();
                if (C26117w.m106867s(IReplyFragment.this.f49090v)) {
                    IReplyFragment.this.f49088t.clear();
                }
                List<TopicIReply> list = tDataApiResponse.f125855c.getData().getList();
                if (list != null && !list.isEmpty()) {
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        TopicIReply topicIReply = list.get(i11);
                        ReplyMe replyMe = new ReplyMe();
                        replyMe.setCreate_time(topicIReply.getReplyCreate_time());
                        replyMe.setImg_data(topicIReply.getReplyImg_data());
                        replyMe.setReplyCon(topicIReply.getReplyCon());
                        replyMe.setLogo(AccountManager.m97946E().m97969F().getPic());
                        replyMe.setReplyName(AccountManager.m97946E().m97969F().getName());
                        replyMe.setReplyUid(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
                        replyMe.setReplyId(topicIReply.getReplyId());
                        Circle4ReplyMe circle4ReplyMe = new Circle4ReplyMe();
                        circle4ReplyMe.setBbsid(topicIReply.getCircle().getBbsId());
                        circle4ReplyMe.setcName(topicIReply.getCircle().getName());
                        circle4ReplyMe.setcId(topicIReply.getCircle().getCircleId());
                        circle4ReplyMe.setShowCircleLink(1);
                        replyMe.setCircle(circle4ReplyMe);
                        Topic4ReplyMe topic4ReplyMe = new Topic4ReplyMe();
                        if (topicIReply.getTopic() != null) {
                            topic4ReplyMe.setContent(topicIReply.getTopic().getContent());
                            topic4ReplyMe.setCreate_time(topicIReply.getTopic().getCreate_time());
                            topic4ReplyMe.setImg_data(topicIReply.getTopic().getImg_data());
                            if (topicIReply.getTopic().getUser() != null) {
                                topic4ReplyMe.setName(topicIReply.getTopic().getUser().getName());
                                topic4ReplyMe.setLogo(topicIReply.getTopic().getUser().getPic());
                                topic4ReplyMe.setCreater_id(topicIReply.getTopic().getUser().getUid());
                            }
                            topic4ReplyMe.settId(topicIReply.getTopic().getTopicId());
                            topic4ReplyMe.settTitle(topicIReply.getTopic().getTitle());
                        }
                        replyMe.setTopic(topic4ReplyMe);
                        replyMe.setType(6);
                        IReplyFragment.this.f49088t.add(replyMe);
                    }
                    IReplyFragment.this.f49082n.notifyDataSetChanged();
                }
                if (IReplyFragment.this.f49091w == 1) {
                    IReplyFragment.this.f49087s = 0;
                    if (IReplyFragment.this.f49088t.isEmpty()) {
                        IReplyFragment.this.f49084p.m61059h(false, false);
                    } else {
                        IReplyFragment.this.f49084p.m61059h(false, true);
                    }
                } else {
                    IReplyFragment.m54953w9(IReplyFragment.this);
                    IReplyFragment.this.f49084p.m61059h(true, false);
                }
                if (IReplyFragment.this.f49088t.size() > 0) {
                    IReplyFragment.this.f49077i.setVisibility(8);
                } else {
                    IReplyFragment.this.f49077i.setVisibility(0);
                    IReplyFragment.this.f49084p.m61059h(false, false);
                }
            } else {
                IReplyFragment.this.f49076h.setVisibility(0);
                String errorMsg = tDataApiResponse.f125855c.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = IReplyFragment.this.f49074f.getString(C25727R.string.exception_data_get_error);
                }
                C6518a.m23606k(IReplyFragment.this.getActivity(), errorMsg).m23623s();
            }
            if (IReplyFragment.this.f49075g.m107122f()) {
                IReplyFragment.this.f49086r = false;
                IReplyFragment.this.f49075g.m107125i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.IReplyFragment$f */
    public class C14224f implements C15915p2.b {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f49100a;

        public C14224f(final ReplyMe val$item) {
            this.f49100a = val$item;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15915p2.b
        /* renamed from: a */
        public void mo52239a(int msgId) {
            if (!IReplyFragment.this.isAdded() || IReplyFragment.this.isDetached()) {
                return;
            }
            this.f49100a.setIsRead(1);
            IReplyFragment.this.f49082n.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.IReplyFragment$g */
    public class RunnableC14225g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$replyId;

        public RunnableC14225g(final String val$replyId) {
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
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.IReplyFragment$h */
    public final class ViewOnClickListenerC14226h implements View.OnClickListener {
        public ViewOnClickListenerC14226h() {
        }

        public /* synthetic */ ViewOnClickListenerC14226h(IReplyFragment iReplyFragment, C14219a c14219a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.viewReload) {
                IReplyFragment.this.f49076h.setVisibility(8);
                IReplyFragment.this.f49075g.m107127k();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.IReplyFragment$i */
    public final class C14227i implements PullToRefreshListView.InterfaceC26152c {
        public C14227i() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            IReplyFragment.this.f49086r = true;
            IReplyFragment.this.f49087s = 0;
            IReplyFragment.this.m54934H9();
        }
    }

    /* renamed from: B9 */
    private void m54928B9(String msgId) {
        for (int i11 = 0; i11 < this.f49088t.size(); i11++) {
            ReplyMe replyMe = this.f49088t.get(i11);
            if (C26117w.m106852d(replyMe.getMsgId(), msgId)) {
                this.f49088t.remove(i11);
                m54933G9(replyMe.getMsgId());
                this.f49082n.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: A9 */
    private void m54927A9(Bundle bundle) {
        if (bundle.getBoolean("isDelete", false)) {
            m54928B9(bundle.getString(RemoteMessageConst.MSGID));
        }
    }

    /* renamed from: C9 */
    private void m54929C9() {
        this.f49075g.mo107119c();
        C15961w c15961w = new C15961w(this.f49074f, this.f49088t);
        this.f49082n = c15961w;
        c15961w.m61716D(false);
        this.f49082n.m61715C(this.f49083o);
        this.f49075g.setAdapter((BaseAdapter) this.f49082n);
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this.f49074f);
        this.f49084p = viewTopicListFooter;
        viewTopicListFooter.m61055d(getString(C8207R.string.public_list_no_more_hint));
        this.f49075g.addFooterView(this.f49084p);
    }

    /* renamed from: D9 */
    private void m54930D9() {
        this.f49076h.setOnClickListener(new ViewOnClickListenerC14226h(this, null));
        this.f49075g.setOnItemClickListener(this.f49094z);
        this.f49075g.setOnScrollListener(this.f49070A);
        this.f49084p.setTopicListFooterListener(this.f49071B);
        this.f49082n.m61740v(this.f49072C);
    }

    /* renamed from: F9 */
    public static IReplyFragment m54932F9(Bundle args) {
        IReplyFragment iReplyFragment = new IReplyFragment();
        iReplyFragment.setArguments(args);
        return iReplyFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m54934H9() {
        this.f49089u.m61707a(AccountManager.m97946E().m97969F().getPuid(), 100, this.f49073e.getBbsid(), this.f49090v).observe(this, new C14223e());
    }

    private void initView(View rootView) {
        this.f49075g = (PullToRefreshListView) rootView.findViewById(C8207R.id.lvReply);
        View viewFindViewById = rootView.findViewById(C8207R.id.viewReload);
        this.f49076h = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f49077i = (RelativeLayout) rootView.findViewById(C8207R.id.rl_no_list_tip);
        this.f49078j = (ImageView) rootView.findViewById(C8207R.id.iv_no_data_tip);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tv_no_data_tip);
        this.f49079k = textView;
        textView.setText(getString(C8207R.string.no_conversation_message));
        this.f49078j.setVisibility(8);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.viewLoading);
        this.f49080l = viewFindViewById2;
        this.f49081m = (TextView) viewFindViewById2.findViewById(C8207R.id.tvLoading);
    }

    /* renamed from: w9 */
    public static /* synthetic */ int m54953w9(IReplyFragment iReplyFragment) {
        int i11 = iReplyFragment.f49087s;
        iReplyFragment.f49087s = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m54931E9(final ReplyMe item) {
        if (item.getIsRead() == 0) {
            new C15915p2().m61434d(new C14224f(item));
        }
        if (item.getBizType() == 1) {
            if (!item.getWebUrl().isEmpty()) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(item.getWebUrl());
                webViewerParams.setUseClientTool(3);
                Intent intent = new Intent(this.f49074f, (Class<?>) WebAppViewerActivity.class);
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
            if (!url.isEmpty()) {
                WebViewerParams webViewerParams2 = new WebViewerParams();
                if (url.startsWith("www.")) {
                    url = "http://" + url;
                }
                webViewerParams2.setUrl(url);
                if (!TextUtils.isEmpty(title)) {
                    webViewerParams2.setTitle(title);
                }
                webViewerParams2.setToolbarType(Integer.parseInt(webComment.getToolbarType()));
                Intent intent2 = new Intent(this.f49074f, (Class<?>) WebAppViewerActivity.class);
                intent2.putExtra("webViewerParams", webViewerParams2);
                startActivity(intent2);
                return;
            }
            return;
        }
        int replyType = item.getReplyType();
        if (replyType == 0) {
            replyType = 1;
        }
        if (replyType == 1) {
            m54935I9(item);
        } else if (replyType == 4) {
            m54937K9(item);
        } else if (replyType == 5) {
            m54936J9(item);
        }
    }

    /* renamed from: G9 */
    private void m54933G9(String replyId) {
        if (C26117w.m106867s(replyId)) {
            return;
        }
        new Thread(new RunnableC14225g(replyId)).start();
    }

    /* renamed from: I9 */
    private void m54935I9(ReplyMe replyMe) {
        if (replyMe.getCircle() == null) {
            return;
        }
        com.chaoxing.mobile.group.Topic topic = new com.chaoxing.mobile.group.Topic();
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
        Intent intent = new Intent(this.f49074f, (Class<?>) TopicBodyActivity.class);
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

    /* renamed from: J9 */
    private void m54936J9(ReplyMe item) {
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
        Intent intent = new Intent(this.f49074f, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 20);
    }

    /* renamed from: K9 */
    private void m54937K9(ReplyMe replyMe) {
        if (replyMe.getCircle() == null) {
            return;
        }
        com.chaoxing.mobile.group.Topic topic = new com.chaoxing.mobile.group.Topic();
        topic.setId(replyMe.getTopic().gettId());
        Group group = new Group();
        group.setId(replyMe.getCircle().getcId() + "");
        group.setName(replyMe.getCircle().getcName() + "");
        group.setBbsid(replyMe.getCircle().getBbsid());
        TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 6);
        topicArgsBean.setShowFrom(true);
        topicArgsBean.setMsgId(replyMe.getMsgId());
        C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
        Intent intent = new Intent(this.f49074f, (Class<?>) TopicBodyActivity.class);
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
    /* renamed from: L9 */
    public void m54938L9(int uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId + "");
        if (!Activity.class.isInstance(this.f49074f)) {
            intentM101055b.addFlags(268435456);
        }
        this.f49074f.startActivity(intentM101055b);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if ((requestCode == 17 || requestCode == 20) && resultCode == -1 && data != null && (extras = data.getExtras()) != null) {
            m54927A9(extras);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f49074f = context;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.f49073e = (Group) getArguments().getParcelable("group");
        }
        this.f49089u = (TopicReleasedModel) new ViewModelProvider(this).get(TopicReleasedModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_reply_me_i_list, container, false);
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
        m54929C9();
        m54939M9();
        m54930D9();
        m54934H9();
    }

    /* renamed from: M9 */
    private void m54939M9() {
    }
}
