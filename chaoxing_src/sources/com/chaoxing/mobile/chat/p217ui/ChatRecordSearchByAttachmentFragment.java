package com.chaoxing.mobile.chat.p217ui;

import af.C0136c;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.chat.bean.ChatRecordSearchByAttachmentBean;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import ne.C37914j;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchByAttachmentFragment extends DefaultListFragment {

    /* renamed from: u */
    public static Executor f29830u = C10881c.m41487g();

    /* renamed from: v */
    public static String f29831v = "yyyy年M月";

    /* renamed from: o */
    public List<ChatRecordSearchByAttachmentBean> f29832o;

    /* renamed from: p */
    public List<ChatRecordSearchByAttachmentBean> f29833p;

    /* renamed from: q */
    public C9932o f29834q;

    /* renamed from: r */
    public EMConversation f29835r;

    /* renamed from: s */
    public long f29836s = System.currentTimeMillis() + 10000;

    /* renamed from: t */
    public TextView f29837t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByAttachmentFragment$a */
    public class C8855a implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C8855a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            ChatRecordSearchByAttachmentFragment chatRecordSearchByAttachmentFragment = ChatRecordSearchByAttachmentFragment.this;
            chatRecordSearchByAttachmentFragment.m34626K9(chatRecordSearchByAttachmentFragment.f36744m);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByAttachmentFragment$b */
    public class ViewOnClickListenerC8856b implements View.OnClickListener {
        public ViewOnClickListenerC8856b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(ChatRecordSearchByAttachmentFragment.this.f36745n, (Class<?>) ChatRecordSearchAttachmentActivity.class);
            intent.putExtras(ChatRecordSearchByAttachmentFragment.this.getArguments());
            ChatRecordSearchByAttachmentFragment.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByAttachmentFragment$c */
    public class C8857c implements InterfaceC40499d<List<ChatRecordSearchByAttachmentBean>> {

        /* renamed from: a */
        public final /* synthetic */ List f29840a;

        public C8857c(final List val$listUid) {
            this.f29840a = val$listUid;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ChatRecordSearchByAttachmentBean> chatRecordSearchByPicItemBeans) {
            if (C26119y.m106919e0(ChatRecordSearchByAttachmentFragment.this.getContext())) {
                return;
            }
            ChatRecordSearchByAttachmentFragment.this.f36738g.setVisibility(8);
            if (chatRecordSearchByPicItemBeans == null) {
                if (ChatRecordSearchByAttachmentFragment.this.f29832o.isEmpty()) {
                    ChatRecordSearchByAttachmentFragment.this.f36740i.setVisibility(0);
                    return;
                } else {
                    ChatRecordSearchByAttachmentFragment.this.f36737f.m107075z(true, null);
                    return;
                }
            }
            ChatRecordSearchByAttachmentFragment.this.f36740i.setVisibility(8);
            ChatRecordSearchByAttachmentFragment.this.f29832o.clear();
            ChatRecordSearchByAttachmentFragment.this.f29832o.addAll(chatRecordSearchByPicItemBeans);
            ChatRecordSearchByAttachmentFragment.this.f29834q.notifyDataSetChanged();
            ChatRecordSearchByAttachmentFragment.this.f36737f.m107074y();
            ChatRecordSearchByAttachmentFragment.this.m34627L9(this.f29840a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRecordSearchByAttachmentFragment.this.f36738g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByAttachmentFragment$d */
    public class C8858d implements InterfaceC40498c<List<ChatRecordSearchByAttachmentBean>> {

        /* renamed from: a */
        public final /* synthetic */ List f29842a;

        /* renamed from: b */
        public final /* synthetic */ String f29843b;

        public C8858d(final List val$listUid, final String val$keyword) {
            this.f29842a = val$listUid;
            this.f29843b = val$keyword;
        }

        /* renamed from: a */
        public List<ChatRecordSearchByAttachmentBean> m34650a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<EMMessage> listM34644M9 = ChatRecordSearchByAttachmentFragment.this.m34644M9();
            if (listM34644M9 != null && !listM34644M9.isEmpty()) {
                ChatRecordSearchByAttachmentFragment.this.f29836s = listM34644M9.get(listM34644M9.size() - 1).getMsgTime() - 1;
                ArrayList arrayList = new ArrayList();
                for (EMMessage eMMessage : listM34644M9) {
                    long msgTime = eMMessage.getMsgTime();
                    ChatRecordSearchByAttachmentFragment chatRecordSearchByAttachmentFragment = ChatRecordSearchByAttachmentFragment.this;
                    if (msgTime < chatRecordSearchByAttachmentFragment.f29836s) {
                        chatRecordSearchByAttachmentFragment.f29836s = msgTime;
                    }
                    ChatRecordSearchByAttachmentBean chatRecordSearchByAttachmentBeanM34641H9 = chatRecordSearchByAttachmentFragment.m34641H9(eMMessage, this.f29842a, this.f29843b);
                    if (chatRecordSearchByAttachmentBeanM34641H9 != null) {
                        arrayList.add(chatRecordSearchByAttachmentBeanM34641H9);
                    }
                }
                ChatRecordSearchByAttachmentFragment.this.f29836s--;
                Collections.sort(arrayList);
                ChatRecordSearchByAttachmentFragment.this.f29833p.addAll(arrayList);
                ChatRecordSearchByAttachmentFragment.this.f36737f.setHasMoreData(true);
                ChatRecordSearchByAttachmentFragment chatRecordSearchByAttachmentFragment2 = ChatRecordSearchByAttachmentFragment.this;
                List<ChatRecordSearchByAttachmentBean> listM34643J9 = chatRecordSearchByAttachmentFragment2.m34643J9(chatRecordSearchByAttachmentFragment2.f29833p);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return listM34643J9;
            }
            ChatRecordSearchByAttachmentFragment.this.f36737f.setHasMoreData(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ChatRecordSearchByAttachmentBean> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ChatRecordSearchByAttachmentBean> listM34650a = m34650a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM34650a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByAttachmentFragment$e */
    public class C8859e implements AbsListView.OnScrollListener {
        public C8859e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            int headerViewsCount = firstVisibleItem - ChatRecordSearchByAttachmentFragment.this.f36737f.getHeaderViewsCount();
            if (headerViewsCount < 0 || headerViewsCount >= ChatRecordSearchByAttachmentFragment.this.f29832o.size()) {
                return;
            }
            ChatRecordSearchByAttachmentFragment.this.f29837t.setText(((ChatRecordSearchByAttachmentBean) ChatRecordSearchByAttachmentFragment.this.f29832o.get(headerViewsCount)).m32363e());
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 || ChatRecordSearchByAttachmentFragment.this.f29832o.isEmpty()) {
                ChatRecordSearchByAttachmentFragment.this.f29837t.setVisibility(8);
            } else {
                ChatRecordSearchByAttachmentFragment.this.f29837t.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByAttachmentFragment$f */
    public class C8860f extends C26058b {
        public C8860f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null || C26119y.m106919e0(ChatRecordSearchByAttachmentFragment.this.getContext())) {
                return;
            }
            ChatRecordSearchByAttachmentFragment.this.m34646O9();
        }
    }

    /* renamed from: J9 */
    public final List<ChatRecordSearchByAttachmentBean> m34643J9(List<ChatRecordSearchByAttachmentBean> list1) {
        C0136c c0136cM34642I9 = null;
        if (list1 == null) {
            return null;
        }
        ArrayList<C0136c> arrayList = new ArrayList();
        for (ChatRecordSearchByAttachmentBean chatRecordSearchByAttachmentBean : list1) {
            if (c0136cM34642I9 == null || !c0136cM34642I9.m663a(chatRecordSearchByAttachmentBean)) {
                c0136cM34642I9 = m34642I9(chatRecordSearchByAttachmentBean);
                arrayList.add(c0136cM34642I9);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (C0136c c0136c : arrayList) {
            ChatRecordSearchByAttachmentBean chatRecordSearchByAttachmentBean2 = new ChatRecordSearchByAttachmentBean();
            chatRecordSearchByAttachmentBean2.m32370o(c0136c.m665c());
            chatRecordSearchByAttachmentBean2.m32369n(ChatRecordSearchByAttachmentBean.ItemType.TYPE_LABEL);
            arrayList2.add(chatRecordSearchByAttachmentBean2);
            Iterator<ChatRecordSearchByAttachmentBean> it = c0136c.m666d().iterator();
            while (it.hasNext()) {
                it.next().m32370o(c0136c.m665c());
            }
            arrayList2.addAll(c0136c.m666d());
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m34626K9(String keyword) {
        ArrayList arrayList = new ArrayList();
        C40496a.m164887c().m31224b(new C8858d(arrayList, keyword), f29830u).mo31205b(new C8857c(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m34627L9(List<String> listContactid) {
        if (listContactid == null || listContactid.isEmpty()) {
            return;
        }
        C24197p.m98584k(getContext()).m98591p(InterfaceC24198n.f91149d, listContactid, new C8860f());
    }

    /* renamed from: H9 */
    public final ChatRecordSearchByAttachmentBean m34641H9(EMMessage emMessage, List<String> listUid, String kw2) {
        Attachment attachmentM156009a;
        ContactPersonInfo contactPersonInfoM139874Q = null;
        String stringAttribute = emMessage.getStringAttribute("attachment", null);
        if (TextUtils.isEmpty(stringAttribute) || (attachmentM156009a = C37914j.m156009a(stringAttribute)) == null || attachmentM156009a.getAtt_video() != null) {
            return null;
        }
        if (!TextUtils.isEmpty(kw2)) {
            String strM31747b = C8280a.m31747b(attachmentM156009a);
            if (TextUtils.isEmpty(strM31747b) || !strM31747b.contains(kw2)) {
                return null;
            }
        }
        ChatRecordSearchByAttachmentBean chatRecordSearchByAttachmentBean = new ChatRecordSearchByAttachmentBean();
        chatRecordSearchByAttachmentBean.m32369n(ChatRecordSearchByAttachmentBean.ItemType.TYPE_ATTACHMENT);
        chatRecordSearchByAttachmentBean.m32368m(emMessage);
        chatRecordSearchByAttachmentBean.m32371p(emMessage.getMsgTime());
        chatRecordSearchByAttachmentBean.m32367k(attachmentM156009a);
        chatRecordSearchByAttachmentBean.m32373r(emMessage.getFrom());
        try {
            contactPersonInfoM139874Q = C35189c.m139842N(getContext()).m139874Q(chatRecordSearchByAttachmentBean.m32366j());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (contactPersonInfoM139874Q != null) {
            chatRecordSearchByAttachmentBean.m32372q(contactPersonInfoM139874Q);
        } else if (listUid != null) {
            listUid.add(chatRecordSearchByAttachmentBean.m32366j());
        }
        return chatRecordSearchByAttachmentBean;
    }

    /* renamed from: M9 */
    public List<EMMessage> m34644M9() {
        return this.f29835r.searchMsgFromDB("\"attachment\":", this.f29836s, 10, (String) null, EMConversation.EMSearchDirection.UP);
    }

    /* renamed from: N9 */
    public final void m34645N9() {
        this.f36737f.setOnScrollListener(new C8859e());
    }

    /* renamed from: O9 */
    public final void m34646O9() {
        ContactPersonInfo contactPersonInfoM139874Q;
        for (ChatRecordSearchByAttachmentBean chatRecordSearchByAttachmentBean : this.f29832o) {
            if (chatRecordSearchByAttachmentBean.m32362d() == ChatRecordSearchByAttachmentBean.ItemType.TYPE_ATTACHMENT) {
                try {
                    contactPersonInfoM139874Q = C35189c.m139842N(getContext()).m139874Q(chatRecordSearchByAttachmentBean.m32366j());
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    contactPersonInfoM139874Q = null;
                }
                if (contactPersonInfoM139874Q != null) {
                    chatRecordSearchByAttachmentBean.m32372q(contactPersonInfoM139874Q);
                }
            }
        }
        this.f29834q.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment
    /* renamed from: m9 */
    public int mo34647m9() {
        return C8207R.layout.fragment_data_list_chat_search;
    }

    /* renamed from: I9 */
    public final C0136c m34642I9(ChatRecordSearchByAttachmentBean itemBean) {
        long jM32364h = itemBean.m32364h();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jM32364h);
        String string = DateFormat.format(f29831v, calendar).toString();
        C0136c c0136c = new C0136c();
        c0136c.m669g(string);
        calendar.set(5, 1);
        calendar.set(10, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        c0136c.m671i(calendar.getTimeInMillis());
        calendar.add(2, 1);
        c0136c.m668f(calendar.getTimeInMillis());
        c0136c.m666d().add(itemBean);
        return c0136c;
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        this.f36744m = keyword;
        this.f29836s = System.currentTimeMillis();
        this.f29832o.clear();
        this.f29833p.clear();
        this.f29834q.notifyDataSetChanged();
        this.f36737f.setHasMoreData(true);
        m34626K9(keyword);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        f29831v = getString(C8207R.string.chat_search_date_format);
        this.f36736e.f36796a.setVisibility(0);
        this.f36736e.f36798c.setText(C8207R.string.attachment);
        this.f36740i.setTipText(getString(C8207R.string.groupinfo_noresult_message));
        String string = getArguments().getString("conversationId");
        if (!TextUtils.isEmpty(string)) {
            this.f29835r = EMClient.getInstance().chatManager().getConversation(string);
        }
        if (this.f29835r == null) {
            getActivity().finish();
            return;
        }
        this.f29832o = new ArrayList();
        this.f29833p = new ArrayList();
        C9932o c9932o = new C9932o(this.f29832o);
        this.f29834q = c9932o;
        this.f36737f.setAdapter((BaseAdapter) c9932o);
        this.f36737f.setLoadNextPageListener(new C8855a());
        if (this.f36742k == null) {
            m41443j9();
            this.f36741j.setOnClickListener(new ViewOnClickListenerC8856b());
        }
        m34626K9(this.f36744m);
        m34645N9();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        TextView textView = (TextView) viewOnCreateView.findViewById(C8207R.id.tvTopLabel);
        this.f29837t = textView;
        textView.setBackgroundColor(-1595217426);
        this.f29837t.setVisibility(8);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
