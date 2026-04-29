package com.chaoxing.mobile.group.participate.replyme;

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
import com.chaoxing.android.log.C6335d;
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
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.group.viewmodel.TopicReleasedModel;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.statistic.C24204b;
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
public class ReplyMeFragment extends BaseFragment {

    /* renamed from: D */
    public static final int f49104D = 17;

    /* renamed from: E */
    public static final int f49105E = 20;

    /* renamed from: e */
    public Group f49109e;

    /* renamed from: f */
    public Context f49110f;

    /* renamed from: g */
    public PullToRefreshListView f49111g;

    /* renamed from: h */
    public View f49112h;

    /* renamed from: i */
    public RelativeLayout f49113i;

    /* renamed from: j */
    public ImageView f49114j;

    /* renamed from: k */
    public TextView f49115k;

    /* renamed from: l */
    public View f49116l;

    /* renamed from: m */
    public TextView f49117m;

    /* renamed from: n */
    public C15961w f49118n;

    /* renamed from: o */
    public String f49119o;

    /* renamed from: p */
    public ViewTopicListFooter f49120p;

    /* renamed from: r */
    public boolean f49122r;

    /* renamed from: t */
    public TopicReleasedModel f49124t;

    /* renamed from: q */
    public long f49121q = 0;

    /* renamed from: s */
    public int f49123s = 0;

    /* renamed from: u */
    public long f49125u = 0;

    /* renamed from: v */
    public ArrayList<ReplyMe> f49126v = new ArrayList<>();

    /* renamed from: w */
    public int f49127w = 0;

    /* renamed from: x */
    public boolean f49128x = false;

    /* renamed from: y */
    public Handler f49129y = new Handler();

    /* renamed from: z */
    public C15961w.o f49130z = new C14232a();

    /* renamed from: A */
    public ViewTopicListFooter.InterfaceC15833c f49106A = new C14234c();

    /* renamed from: B */
    public AbsListView.OnScrollListener f49107B = new C14235d();

    /* renamed from: C */
    public AdapterView.OnItemClickListener f49108C = new C14236e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment$a */
    public class C14232a implements C15961w.o {
        public C14232a() {
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: a */
        public void mo52235a(ReplyMe replyMe) {
            if (replyMe == null) {
                return;
            }
            if (replyMe.getReplyType() == 5) {
                ReplyMeFragment.this.m54979N9(replyMe);
            } else {
                ReplyMeFragment.this.m54974I9(replyMe);
            }
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: b */
        public void mo52236b(int puid) {
            ReplyMeFragment.this.m54984S9(puid);
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: c */
        public void mo52237c(int uid) {
            ReplyMeFragment.this.m54983R9(uid);
        }

        @Override // com.chaoxing.mobile.group.C15961w.o
        /* renamed from: d */
        public void mo52238d(ReplyMe item) {
            int replyType = item.getReplyType();
            if (replyType == 1) {
                C14125v.m54296k(ReplyMeFragment.this.getContext(), item.getCircle().getcId() + "", null, item.getCircle().getcName());
                return;
            }
            if (replyType == 2) {
                Intent intent = new Intent(ReplyMeFragment.this.f49110f, (Class<?>) ShareNoteListActivity.class);
                intent.putExtra("noteBookCid", item.getNotebook().getCid());
                intent.putExtra("noteBookName", item.getNotebook().getName());
                ReplyMeFragment.this.f49110f.startActivity(intent);
                return;
            }
            if (replyType == 3) {
                ReplyMeFragment.this.f49110f.startActivity(new Intent(ReplyMeFragment.this.f49110f, (Class<?>) NoticeListActivity.class));
            } else if (replyType == 4) {
                C14125v.m54296k(ReplyMeFragment.this.f49110f, item.getCircle().getcId() + "", null, item.getCircle().getcName());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment$b */
    public class C14233b implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ ReplyMe f49132a;

        public C14233b(final ReplyMe val$item) {
            this.f49132a = val$item;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ReplyMeFragment.this.m54971F9(this.f49132a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment$c */
    public class C14234c implements ViewTopicListFooter.InterfaceC15833c {
        public C14234c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            ReplyMeFragment.this.m54977L9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment$d */
    public class C14235d implements AbsListView.OnScrollListener {
        public C14235d() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (ReplyMeFragment.this.f49120p.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                ReplyMeFragment.this.f49120p.m61059h(false, true);
            } else {
                ReplyMeFragment.this.f49120p.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && ReplyMeFragment.this.f49120p.getState() == 0 && ReplyMeFragment.this.f49120p.m61057f()) {
                ReplyMeFragment.this.f49120p.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment$e */
    public class C14236e implements AdapterView.OnItemClickListener {
        public C14236e() {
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
                ReplyMeFragment.this.m54974I9(replyMe);
                NBSActionInstrumentation.onItemClickExit();
            } else {
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment$f */
    public class C14237f implements Observer<C32518b<TData<TopicListReplyMe>>> {
        public C14237f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<TopicListReplyMe>> tDataApiResponse) {
            ReplyMeFragment.this.f49120p.m61058g();
            if (tDataApiResponse.m132375f()) {
                return;
            }
            if (tDataApiResponse.f125855c.getResult() == 1) {
                C6335d.m22919d().mo22905d("ReplyMeFragment", tDataApiResponse.f125855c.getData().getList().toString());
                ReplyMeFragment.this.f49127w = tDataApiResponse.f125855c.getData().getLastPage();
                ReplyMeFragment.this.f49125u = tDataApiResponse.f125855c.getData().getLastValue();
                List<TopicReplyMe> list = tDataApiResponse.f125855c.getData().getList();
                if (ReplyMeFragment.this.f49125u == 0) {
                    ReplyMeFragment.this.f49126v.clear();
                }
                if (list != null && !list.isEmpty()) {
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        TopicReplyMe topicReplyMe = list.get(i11);
                        ReplyMe replyMe = new ReplyMe();
                        replyMe.setCreate_time(topicReplyMe.getCreate_time());
                        replyMe.setLogo(topicReplyMe.getLogo());
                        replyMe.setReplyId(topicReplyMe.getReplyId());
                        replyMe.setReplyCon(topicReplyMe.getReplyCon());
                        replyMe.setReplyName(topicReplyMe.getReplyName());
                        replyMe.setReplyPuid(topicReplyMe.getReplyUid());
                        replyMe.setImg_data(topicReplyMe.getImg_data());
                        Circle4ReplyMe circle4ReplyMe = new Circle4ReplyMe();
                        circle4ReplyMe.setBbsid(topicReplyMe.getCircle().getcBbsid());
                        circle4ReplyMe.setcId(topicReplyMe.getCircle().getcId());
                        circle4ReplyMe.setcName(topicReplyMe.getCircle().getcName());
                        circle4ReplyMe.setShowCircleLink(1);
                        replyMe.setCircle(circle4ReplyMe);
                        Topic4ReplyMe topic4ReplyMe = new Topic4ReplyMe();
                        topic4ReplyMe.setContent(topicReplyMe.getTopic().getContent());
                        topic4ReplyMe.setCreate_time(topicReplyMe.getTopic().getCreate_time());
                        topic4ReplyMe.setCreater_id(topicReplyMe.getTopic().getCreater_id());
                        topic4ReplyMe.setImg_data(topicReplyMe.getTopic().getImg_data());
                        topic4ReplyMe.setLogo(topicReplyMe.getTopic().getLogo());
                        topic4ReplyMe.setName(topicReplyMe.getTopic().getName());
                        topic4ReplyMe.settTitle(topicReplyMe.getTopic().gettTitle());
                        topic4ReplyMe.settId(topicReplyMe.getTopic().gettId());
                        replyMe.setTopic(topic4ReplyMe);
                        replyMe.setType(6);
                        ReplyMeFragment.this.f49126v.add(replyMe);
                    }
                    ReplyMeFragment.this.f49118n.notifyDataSetChanged();
                }
                if (ReplyMeFragment.this.f49126v.size() > 0) {
                    ReplyMeFragment.this.f49113i.setVisibility(8);
                } else {
                    ReplyMeFragment.this.f49113i.setVisibility(0);
                }
                if (ReplyMeFragment.this.f49127w == 1) {
                    ReplyMeFragment.this.f49123s = 0;
                    if (ReplyMeFragment.this.f49126v.isEmpty()) {
                        ReplyMeFragment.this.f49120p.m61059h(false, false);
                    } else {
                        ReplyMeFragment.this.f49120p.m61059h(false, true);
                    }
                } else {
                    ReplyMeFragment.this.f49123s = 5;
                    ReplyMeFragment.this.f49120p.m61059h(true, false);
                }
            } else {
                ReplyMeFragment.this.f49112h.setVisibility(0);
                String errorMsg = tDataApiResponse.f125855c.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = ReplyMeFragment.this.f49110f.getString(C25727R.string.exception_data_get_error);
                }
                C6518a.m23606k(ReplyMeFragment.this.getActivity(), errorMsg).m23623s();
            }
            if (ReplyMeFragment.this.f49111g.m107122f()) {
                ReplyMeFragment.this.f49122r = false;
                ReplyMeFragment.this.f49111g.m107125i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment$g */
    public class RunnableC14238g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$replyId;

        public RunnableC14238g(final String val$replyId) {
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
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment$h */
    public final class ViewOnClickListenerC14239h implements View.OnClickListener {
        public ViewOnClickListenerC14239h() {
        }

        public /* synthetic */ ViewOnClickListenerC14239h(ReplyMeFragment replyMeFragment, C14232a c14232a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.viewReload) {
                ReplyMeFragment.this.f49112h.setVisibility(8);
                ReplyMeFragment.this.f49111g.m107127k();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.ReplyMeFragment$i */
    public final class C14240i implements PullToRefreshListView.InterfaceC26152c {
        public C14240i() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            ReplyMeFragment.this.m54978M9(true);
        }
    }

    /* renamed from: E9 */
    private void m54970E9(String msgId) {
        for (int i11 = 0; i11 < this.f49126v.size(); i11++) {
            ReplyMe replyMe = this.f49126v.get(i11);
            if (C26117w.m106852d(replyMe.getMsgId(), msgId)) {
                this.f49126v.remove(i11);
                m54976K9(replyMe.getMsgId());
                this.f49118n.notifyDataSetChanged();
                return;
            }
        }
    }

    /* renamed from: D9 */
    private void m54969D9(Bundle bundle) {
        if (bundle.getBoolean("isDelete", false)) {
            m54970E9(bundle.getString(RemoteMessageConst.MSGID));
        }
    }

    /* renamed from: G9 */
    private void m54972G9() {
        C15961w c15961w = new C15961w(this.f49110f, this.f49126v);
        this.f49118n = c15961w;
        c15961w.m61716D(true);
        this.f49118n.m61743y(this.f49121q);
        this.f49118n.m61715C(this.f49119o);
        this.f49111g.setAdapter((BaseAdapter) this.f49118n);
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this.f49110f);
        this.f49120p = viewTopicListFooter;
        viewTopicListFooter.m61055d(getString(C8207R.string.public_list_no_more_hint));
        this.f49111g.addFooterView(this.f49120p);
    }

    /* renamed from: H9 */
    private void m54973H9() {
        this.f49112h.setOnClickListener(new ViewOnClickListenerC14239h(this, null));
        this.f49111g.setOnItemClickListener(this.f49108C);
        this.f49111g.setOnScrollListener(this.f49107B);
        this.f49120p.setTopicListFooterListener(this.f49106A);
        this.f49118n.m61740v(this.f49130z);
    }

    /* renamed from: J9 */
    public static ReplyMeFragment m54975J9(Bundle args) {
        ReplyMeFragment replyMeFragment = new ReplyMeFragment();
        replyMeFragment.setArguments(args);
        return replyMeFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m54977L9() {
        this.f49124t.m61708b(AccountManager.m97946E().m97969F().getPuid(), this.f49109e.getBbsid(), this.f49125u).observe(this, new C14237f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m54978M9(boolean pIsRefresh) {
        this.f49122r = pIsRefresh;
        this.f49123s = 0;
        m54977L9();
    }

    private void initView(View rootView) {
        this.f49111g = (PullToRefreshListView) rootView.findViewById(C8207R.id.lvReply);
        View viewFindViewById = rootView.findViewById(C8207R.id.viewReload);
        this.f49112h = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f49113i = (RelativeLayout) rootView.findViewById(C8207R.id.rl_no_list_tip);
        this.f49114j = (ImageView) rootView.findViewById(C8207R.id.iv_no_data_tip);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tv_no_data_tip);
        this.f49115k = textView;
        textView.setText(getString(C8207R.string.no_conversation_message));
        this.f49114j.setVisibility(8);
        View viewFindViewById2 = rootView.findViewById(C8207R.id.viewLoading);
        this.f49116l = viewFindViewById2;
        this.f49117m = (TextView) viewFindViewById2.findViewById(C8207R.id.tvLoading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m54971F9(final ReplyMe item) {
        if (item.getInsert_time() > this.f49121q && isAdded() && !isDetached()) {
            item.setIsRead(1);
            this.f49118n.notifyDataSetChanged();
        }
        if (item.getBizType() == 1) {
            if (!item.getWebUrl().isEmpty()) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(item.getWebUrl());
                webViewerParams.setUseClientTool(3);
                Intent intent = new Intent(this.f49110f, (Class<?>) WebAppViewerActivity.class);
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
                Intent intent2 = new Intent(this.f49110f, (Class<?>) WebAppViewerActivity.class);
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
            m54980O9(item);
        } else if (replyType == 4) {
            m54982Q9(item);
        } else if (replyType == 5) {
            m54981P9(item);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m54974I9(final ReplyMe item) {
        AccountManager.m97946E().m98008Y0(this, new C14233b(item));
    }

    /* renamed from: K9 */
    private void m54976K9(String replyId) {
        if (C26117w.m106867s(replyId)) {
            return;
        }
        new Thread(new RunnableC14238g(replyId)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m54979N9(ReplyMe replyMe) {
        SubjectReplyMe special = replyMe.getSpecial();
        if (special == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(special.getOpenUrl());
        webViewerParams.setTitle(special.getCourseName());
        webViewerParams.setUseClientTool(2);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f49110f, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: O9 */
    private void m54980O9(ReplyMe replyMe) {
        C24204b.m98710c0();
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
        topicArgsBean.setMsgId(replyMe.getMsgId());
        topicArgsBean.setReplyId(replyMe.getReplyId());
        topicArgsBean.setShowFrom(true);
        C14108f0.m54197h().m54222u(getActivity(), topicArgsBean, 17);
        Intent intent = new Intent(this.f49110f, (Class<?>) TopicBodyActivity.class);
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

    /* renamed from: P9 */
    private void m54981P9(ReplyMe item) {
        if (item.getSpecial() == null) {
            return;
        }
        SubjectReplyMe special = item.getSpecial();
        com.chaoxing.mobile.group.Topic topic = new com.chaoxing.mobile.group.Topic();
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
        Intent intent = new Intent(this.f49110f, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 20);
    }

    /* renamed from: Q9 */
    private void m54982Q9(ReplyMe replyMe) {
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
        topicArgsBean.setMsgId(replyMe.getMsgId());
        topicArgsBean.setShowFrom(true);
        C14108f0.m54197h().m54222u(getActivity(), topicArgsBean, 20);
        Intent intent = new Intent(this.f49110f, (Class<?>) TopicBodyActivity.class);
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
    /* renamed from: R9 */
    public void m54983R9(int uId) {
        getContext().startActivity(C24702w.m101055b(getContext(), null, uId + ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m54984S9(int puid) {
        getContext().startActivity(C24702w.m101055b(getContext(), puid + "", ""));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if ((requestCode == 17 || requestCode == 20) && resultCode == -1 && data != null && (extras = data.getExtras()) != null) {
            m54969D9(extras);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f49110f = context;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.f49109e = (Group) getArguments().getParcelable("group");
            this.f49119o = getArguments().getString("searchContent");
        }
        this.f49124t = (TopicReleasedModel) new ViewModelProvider(this).get(TopicReleasedModel.class);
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
        m54972G9();
        m54985T9();
        m54973H9();
        m54977L9();
    }

    /* renamed from: T9 */
    private void m54985T9() {
    }
}
