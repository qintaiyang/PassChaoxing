package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.MessageDataListLoader;
import com.chaoxing.mobile.chat.MessageItem;
import com.chaoxing.mobile.chat.MessageSpecies;
import com.chaoxing.mobile.chat.MessageTDataList;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.chat.p217ui.C9936o3;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageListFragment extends BaseFragment implements View.OnClickListener, C9936o3.a, InterfaceC0165e {

    /* renamed from: A */
    public static final int f32461A = 20;

    /* renamed from: B */
    public static final int f32462B = 69;

    /* renamed from: e */
    public Activity f32463e;

    /* renamed from: f */
    public View f32464f;

    /* renamed from: g */
    public Button f32465g;

    /* renamed from: h */
    public Button f32466h;

    /* renamed from: i */
    public TextView f32467i;

    /* renamed from: j */
    public View f32468j;

    /* renamed from: k */
    public SwipeListView f32469k;

    /* renamed from: l */
    public ViewGroup f32470l;

    /* renamed from: m */
    public View f32471m;

    /* renamed from: n */
    public TextView f32472n;

    /* renamed from: o */
    public View f32473o;

    /* renamed from: p */
    public TextView f32474p;

    /* renamed from: q */
    public View f32475q;

    /* renamed from: r */
    public String f32476r;

    /* renamed from: s */
    public List<MessageItem> f32477s;

    /* renamed from: t */
    public String f32478t;

    /* renamed from: u */
    public String f32479u;

    /* renamed from: v */
    public LoaderManager f32480v;

    /* renamed from: w */
    public C9936o3 f32481w;

    /* renamed from: x */
    public int f32482x;

    /* renamed from: y */
    public C8814z2 f32483y;

    /* renamed from: z */
    public MessageSpecies f32484z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MessageListFragment$a */
    public class C9726a implements PullToRefreshListView.InterfaceC26152c {
        public C9726a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            MessageListFragment.this.f32477s = new ArrayList();
            MessageListFragment.this.m37396D9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MessageListFragment$b */
    public class C9727b implements AdapterView.OnItemClickListener {
        public C9727b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            MessageItem messageItem = (MessageItem) parent.getItemAtPosition(position);
            if ((messageItem.getDesType() == 1 || messageItem.getDesType() == 2) && !C26117w.m106867s(messageItem.getDesUrl())) {
                if (messageItem.getDesType() == 1) {
                    C22799v0.m91520b(MessageListFragment.this.f32463e, messageItem.getTitle(), messageItem.getDesUrl());
                } else {
                    WebViewerParams webViewerParams = new WebViewerParams();
                    webViewerParams.setUrl(messageItem.getDesUrl());
                    webViewerParams.setUseClientTool(3);
                    webViewerParams.setCanPull(true);
                    Intent intent = new Intent(MessageListFragment.this.f32463e, (Class<?>) WebAppViewerActivity.class);
                    intent.putExtra("webViewerParams", webViewerParams);
                    MessageListFragment.this.f32463e.startActivity(intent);
                }
                if (messageItem.getIsRead() == 0) {
                    messageItem.setIsRead(1);
                    MessageListFragment.this.f32483y.m34275I(MessageListFragment.this.f32478t);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MessageListFragment$c */
    public class DialogInterfaceOnClickListenerC9728c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ MessageItem f32487a;

        public DialogInterfaceOnClickListenerC9728c(final MessageItem val$messageItem) {
            this.f32487a = val$messageItem;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MessageListFragment.this.m37415B9(this.f32487a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MessageListFragment$d */
    public class C9729d implements InterfaceC40499d<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ MessageItem f32489a;

        public C9729d(final MessageItem val$messageItem) {
            this.f32489a = val$messageItem;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TMsg<String> tMsg) {
            if (tMsg == null) {
                C6518a.m23606k(MessageListFragment.this.f32463e, "操作失败").m23623s();
                return;
            }
            if (tMsg.getResult() != 1) {
                C6518a.m23606k(MessageListFragment.this.f32463e, tMsg.getErrorMsg()).m23623s();
                return;
            }
            if (MessageListFragment.this.f32477s != null) {
                MessageListFragment.this.f32477s.remove(this.f32489a);
                MessageListFragment.this.f32481w.notifyDataSetChanged();
                MessageListFragment.this.f32483y.m34289r(MessageListFragment.this.f32478t, this.f32489a.getIsRead() == 1);
            }
            C6518a.m23606k(MessageListFragment.this.f32463e, tMsg.getMsg()).m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(MessageListFragment.this.f32463e, "操作失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MessageListFragment$e */
    public class C9730e implements InterfaceC40498c<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ MessageItem f32491a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.MessageListFragment$e$a */
        public class a extends C2815a<TMsg<String>> {
            public a() {
            }
        }

        public C9730e(final MessageItem val$messageItem) {
            this.f32491a = val$messageItem;
        }

        /* renamed from: a */
        public TMsg<String> m37418a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TMsg<String> tMsg = (TMsg) C0133a.m638c(C33627c.m135959g(this.f32491a.getDeleteUrl()), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tMsg;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TMsg<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TMsg<String> tMsgM37418a = m37418a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tMsgM37418a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MessageListFragment$f */
    public final class C9731f implements LoaderManager.LoaderCallbacks<MessageTDataList> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.MessageListFragment$f$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                MessageListFragment.this.m37396D9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C9731f() {
        }

        public /* synthetic */ C9731f(MessageListFragment messageListFragment, C9726a c9726a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<MessageTDataList> loader, MessageTDataList data) {
            MessageListFragment.this.f32480v.destroyLoader(69);
            MessageListFragment.this.f32473o.setVisibility(8);
            MessageListFragment.this.f32469k.m107074y();
            MessageListFragment.this.f32469k.m107125i();
            MessageListFragment.this.f32470l.setVisibility(8);
            if (data.getResult() != 1) {
                if (MessageListFragment.this.f32477s.isEmpty()) {
                    MessageListFragment.this.f32475q.setVisibility(0);
                    MessageListFragment.this.f32475q.setOnClickListener(new a());
                }
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(MessageListFragment.this.f32463e, errorMsg).m23623s();
                return;
            }
            MessageListFragment.this.f32482x = data.getData().getAllCount();
            MessageListFragment.this.f32484z.setAllCount(MessageListFragment.this.f32482x);
            MessageListFragment.this.f32484z.setNoRead(data.getData().getNoRead());
            MessageListFragment.this.f32484z.setUpdateTime(data.getData().getUpdateTime());
            if (MessageListFragment.this.f32477s.isEmpty()) {
                MessageListFragment.this.f32481w.m38031e(MessageListFragment.this.f32477s);
            }
            MessageListFragment messageListFragment = MessageListFragment.this;
            messageListFragment.m37414A9(messageListFragment.f32477s, data.getData().getList());
            MessageListFragment.this.f32481w.notifyDataSetChanged();
            if (MessageListFragment.this.f32477s.size() >= MessageListFragment.this.f32482x) {
                MessageListFragment.this.f32469k.setHasMoreData(false);
            } else {
                MessageListFragment.this.f32469k.setHasMoreData(true);
            }
            if (MessageListFragment.this.f32477s.isEmpty()) {
                MessageListFragment.this.f32470l.setVisibility(0);
                if (C26117w.m106867s(data.getMsg())) {
                    MessageListFragment.this.f32472n.setText(C8207R.string.has_no_data);
                } else {
                    MessageListFragment.this.f32472n.setText(data.getMsg());
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<MessageTDataList> onCreateLoader(int id2, Bundle args) {
            if (id2 == 69) {
                return new MessageDataListLoader(MessageListFragment.this.f32463e, args, MessageItem.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<MessageTDataList> loader) {
        }
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* renamed from: C9 */
    private void m37395C9(View view) {
        this.f32467i = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f32468j = view.findViewById(C8207R.id.f152666top);
        this.f32469k = (SwipeListView) view.findViewById(C8207R.id.listView);
        this.f32470l = (ViewGroup) view.findViewById(C8207R.id.vg_no_list_tip);
        View viewFindViewById = view.findViewById(C8207R.id.v_no_data_arrow);
        this.f32471m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_no_data_tip);
        this.f32472n = textView;
        textView.setText(C8207R.string.has_no_data);
        this.f32469k.m107073x(false);
        this.f32473o = view.findViewById(C8207R.id.viewLoading);
        this.f32474p = (TextView) view.findViewById(C8207R.id.tvLoading);
        this.f32475q = view.findViewById(C8207R.id.viewReload);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f32465g = button;
        button.setVisibility(0);
        this.f32465g.setOnClickListener(this);
        this.f32464f.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m37396D9() {
        if (this.f32484z == null) {
            return;
        }
        this.f32480v.destroyLoader(69);
        if (this.f32481w.getCount() == 0) {
            this.f32473o.setVisibility(0);
        }
        this.f32475q.setVisibility(8);
        this.f32475q.setOnClickListener(null);
        String strM87336y5 = C21883s.m87336y5(this.f32463e, this.f32484z.getId(), this.f32484z.getExtend_param(), this.f32476r, (this.f32477s.size() / 20) + 1, 20);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87336y5);
        this.f32480v.initLoader(69, bundle, new C9731f(this, null));
    }

    /* renamed from: A9 */
    public final void m37414A9(List<MessageItem> list1, List<MessageItem> list2) {
        if (list1 == null || list2 == null) {
            return;
        }
        for (MessageItem messageItem : list2) {
            int size = list1.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (list1.get(size).equals(messageItem)) {
                    list1.remove(size);
                    break;
                }
                size--;
            }
        }
        list1.addAll(list2);
    }

    /* renamed from: B9 */
    public void m37415B9(final MessageItem messageItem) {
        this.f32469k.m107220N();
        C40496a.m164887c().mo31222a(new C9730e(messageItem)).mo31205b(new C9729d(messageItem));
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9936o3.a
    /* renamed from: a5 */
    public void mo37416a5(final MessageItem messageItem) {
        new CustomerDialog(getActivity()).m24858C("您确定要删除该消息？").m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9728c(messageItem)).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f32477s = new ArrayList();
        this.f32469k.mo107119c();
        if (!TextUtils.isEmpty(this.f32476r)) {
            this.f32468j.setVisibility(8);
        } else {
            this.f32467i.setText(this.f32479u);
            this.f32469k.addHeaderView(this.f32464f);
        }
        C9936o3 c9936o3 = new C9936o3(this.f32463e, this.f32477s);
        this.f32481w = c9936o3;
        c9936o3.m38030d(this);
        this.f32469k.setAdapter((BaseAdapter) this.f32481w);
        this.f32469k.m107217F(SwipeListView.f100641V0);
        this.f32469k.setOnRefreshListener(new C9726a());
        this.f32469k.setOnItemClickListener(new C9727b());
        m37396D9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f32463e = getActivity();
        this.f32480v = getLoaderManager();
        this.f32483y = new C8814z2(activity);
        Bundle arguments = getArguments();
        this.f32478t = arguments.getString("messageSpeciesId");
        this.f32479u = arguments.getString("title");
        this.f32476r = arguments.getString("kw");
        this.f32484z = this.f32483y.m34291u(this.f32478t);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f32465g) {
            this.f32463e.finish();
        } else if (v11 == this.f32464f) {
            Intent intent = new Intent(this.f32463e, (Class<?>) MessageSearchActivity.class);
            intent.putExtras(getArguments());
            startActivity(intent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_message_merge, (ViewGroup) null);
        this.f32464f = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        m37395C9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f32481w.notifyDataSetChanged();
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
