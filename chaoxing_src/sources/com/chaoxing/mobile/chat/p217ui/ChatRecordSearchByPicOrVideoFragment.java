package com.chaoxing.mobile.chat.p217ui;

import af.C0137d;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ChatRecordSearchByPicItemBean;
import com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicAdapter;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.DefaultListRecyclerFragment;
import com.chaoxing.mobile.group.TopicImage;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class ChatRecordSearchByPicOrVideoFragment extends DefaultListRecyclerFragment implements ChatRecordSearchByPicAdapter.InterfaceC8861a {

    /* renamed from: x */
    public static Executor f29861x = C10881c.m41487g();

    /* renamed from: y */
    public static String f29862y = "yyyy年M月";

    /* renamed from: n */
    public GridLayoutManager f29863n;

    /* renamed from: o */
    public List<ChatRecordSearchByPicItemBean> f29864o;

    /* renamed from: p */
    public List<ChatRecordSearchByPicItemBean> f29865p;

    /* renamed from: q */
    public ArrayList<TopicImage> f29866q;

    /* renamed from: r */
    public ChatRecordSearchByPicAdapter f29867r;

    /* renamed from: s */
    public EMConversation f29868s;

    /* renamed from: t */
    public long f29869t = System.currentTimeMillis() + 10000;

    /* renamed from: u */
    public boolean f29870u = true;

    /* renamed from: v */
    public boolean f29871v = false;

    /* renamed from: w */
    public TextView f29872w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByPicOrVideoFragment$a */
    public class C8862a extends GridLayoutManager.SpanSizeLookup {
        public C8862a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            return ((ChatRecordSearchByPicItemBean) ChatRecordSearchByPicOrVideoFragment.this.f29864o.get(position)).m32377d() == ChatRecordSearchByPicItemBean.ItemType.TYPE_LABEL ? 4 : 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByPicOrVideoFragment$b */
    public class C8863b extends RecyclerView.OnScrollListener {
        public C8863b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0 || ChatRecordSearchByPicOrVideoFragment.this.f29864o.isEmpty()) {
                ChatRecordSearchByPicOrVideoFragment.this.f29872w.setVisibility(8);
            } else {
                ChatRecordSearchByPicOrVideoFragment.this.f29872w.setVisibility(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            if (ChatRecordSearchByPicOrVideoFragment.this.m34681z9()) {
                ChatRecordSearchByPicOrVideoFragment.this.m34662D9();
            }
            ChatRecordSearchByPicOrVideoFragment.this.m34679G9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByPicOrVideoFragment$c */
    public class C8864c implements InterfaceC40499d<List<ChatRecordSearchByPicItemBean>> {
        public C8864c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ChatRecordSearchByPicItemBean> chatRecordSearchByPicItemBeans) {
            if (C26119y.m106919e0(ChatRecordSearchByPicOrVideoFragment.this.getContext())) {
                return;
            }
            ChatRecordSearchByPicOrVideoFragment.this.f36749g.setVisibility(8);
            ChatRecordSearchByPicOrVideoFragment.this.f29871v = false;
            if (chatRecordSearchByPicItemBeans == null) {
                if (ChatRecordSearchByPicOrVideoFragment.this.f29864o.isEmpty()) {
                    ChatRecordSearchByPicOrVideoFragment.this.f36751i.setVisibility(0);
                    return;
                }
                return;
            }
            ChatRecordSearchByPicOrVideoFragment.this.f36751i.setVisibility(8);
            ChatRecordSearchByPicOrVideoFragment.this.f29864o.clear();
            ChatRecordSearchByPicOrVideoFragment.this.f29864o.addAll(chatRecordSearchByPicItemBeans);
            ChatRecordSearchByPicOrVideoFragment.this.f29867r.notifyDataSetChanged();
            if (ChatRecordSearchByPicOrVideoFragment.this.m34681z9()) {
                ChatRecordSearchByPicOrVideoFragment.this.m34662D9();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRecordSearchByPicOrVideoFragment.this.f29871v = false;
            ChatRecordSearchByPicOrVideoFragment.this.f36749g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRecordSearchByPicOrVideoFragment$d */
    public class C8865d implements InterfaceC40498c<List<ChatRecordSearchByPicItemBean>> {
        public C8865d() {
        }

        /* renamed from: a */
        public List<ChatRecordSearchByPicItemBean> m34683a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<EMMessage> listMo34660E9 = ChatRecordSearchByPicOrVideoFragment.this.mo34660E9();
            if (listMo34660E9 == null || listMo34660E9.isEmpty()) {
                ChatRecordSearchByPicOrVideoFragment.this.f29870u = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            ChatRecordSearchByPicOrVideoFragment.this.f29869t = listMo34660E9.get(listMo34660E9.size() - 1).getMsgTime() - 1;
            ArrayList<ChatRecordSearchByPicItemBean> arrayList = new ArrayList();
            for (EMMessage eMMessage : listMo34660E9) {
                long msgTime = eMMessage.getMsgTime();
                ChatRecordSearchByPicOrVideoFragment chatRecordSearchByPicOrVideoFragment = ChatRecordSearchByPicOrVideoFragment.this;
                if (msgTime < chatRecordSearchByPicOrVideoFragment.f29869t) {
                    chatRecordSearchByPicOrVideoFragment.f29869t = msgTime;
                }
                ChatRecordSearchByPicItemBean chatRecordSearchByPicItemBeanMo34659A9 = chatRecordSearchByPicOrVideoFragment.mo34659A9(eMMessage);
                if (chatRecordSearchByPicItemBeanMo34659A9 != null) {
                    arrayList.add(chatRecordSearchByPicItemBeanMo34659A9);
                }
            }
            ChatRecordSearchByPicOrVideoFragment.this.f29869t--;
            Collections.sort(arrayList);
            for (ChatRecordSearchByPicItemBean chatRecordSearchByPicItemBean : arrayList) {
                if (chatRecordSearchByPicItemBean.m32376c() != null) {
                    ChatRecordSearchByPicOrVideoFragment.this.f29866q.add(chatRecordSearchByPicItemBean.m32376c());
                }
            }
            ChatRecordSearchByPicOrVideoFragment.this.f29865p.addAll(arrayList);
            ChatRecordSearchByPicOrVideoFragment chatRecordSearchByPicOrVideoFragment2 = ChatRecordSearchByPicOrVideoFragment.this;
            List<ChatRecordSearchByPicItemBean> listM34661C9 = chatRecordSearchByPicOrVideoFragment2.m34661C9(chatRecordSearchByPicOrVideoFragment2.f29865p);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM34661C9;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ChatRecordSearchByPicItemBean> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ChatRecordSearchByPicItemBean> listM34683a = m34683a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM34683a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public List<ChatRecordSearchByPicItemBean> m34661C9(List<ChatRecordSearchByPicItemBean> list1) {
        C0137d c0137dM34678B9 = null;
        if (list1 == null) {
            return null;
        }
        ArrayList<C0137d> arrayList = new ArrayList();
        for (ChatRecordSearchByPicItemBean chatRecordSearchByPicItemBean : list1) {
            if (c0137dM34678B9 == null || !c0137dM34678B9.m672a(chatRecordSearchByPicItemBean)) {
                c0137dM34678B9 = m34678B9(chatRecordSearchByPicItemBean);
                arrayList.add(c0137dM34678B9);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (C0137d c0137d : arrayList) {
            ChatRecordSearchByPicItemBean chatRecordSearchByPicItemBean2 = new ChatRecordSearchByPicItemBean();
            chatRecordSearchByPicItemBean2.m32384n(c0137d.m674c());
            arrayList2.add(chatRecordSearchByPicItemBean2);
            chatRecordSearchByPicItemBean2.m32383m(ChatRecordSearchByPicItemBean.ItemType.TYPE_LABEL);
            Iterator<ChatRecordSearchByPicItemBean> it = c0137d.m675d().iterator();
            while (it.hasNext()) {
                it.next().m32384n(c0137d.m674c());
            }
            arrayList2.addAll(c0137d.m675d());
        }
        return arrayList2;
    }

    /* renamed from: A9 */
    public abstract ChatRecordSearchByPicItemBean mo34659A9(EMMessage emMessage);

    /* renamed from: E9 */
    public abstract List<EMMessage> mo34660E9();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m34662D9() {
        if (this.f29871v || !this.f29870u) {
            return;
        }
        this.f29871v = true;
        C40496a.m164887c().m31224b(new C8865d(), f29861x).mo31205b(new C8864c());
    }

    /* renamed from: F9 */
    private void m34663F9() {
        this.f36748f.addOnScrollListener(new C8863b());
    }

    /* renamed from: G9 */
    public final void m34679G9() {
        if (this.f29864o.isEmpty()) {
            this.f29872w.setVisibility(8);
            return;
        }
        this.f29872w.setText(this.f29864o.get(this.f29863n.findFirstVisibleItemPosition()).m32378e());
    }

    @Override // com.chaoxing.mobile.common.DefaultListRecyclerFragment
    /* renamed from: k9 */
    public int mo34680k9() {
        return C8207R.layout.fragment_data_list_recyler_chat_search;
    }

    /* renamed from: z9 */
    public final boolean m34681z9() {
        if (!this.f29871v && this.f29870u) {
            if (this.f29864o.size() - this.f29863n.findLastVisibleItemPosition() < 13) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B9 */
    public final C0137d m34678B9(ChatRecordSearchByPicItemBean itemBean) {
        long jM32379h = itemBean.m32379h();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jM32379h);
        String string = DateFormat.format(f29862y, calendar).toString();
        C0137d c0137d = new C0137d();
        c0137d.m678g(string);
        calendar.set(5, 1);
        calendar.set(10, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        c0137d.m680i(calendar.getTimeInMillis());
        calendar.add(2, 1);
        c0137d.m677f(calendar.getTimeInMillis());
        c0137d.m675d().add(itemBean);
        return c0137d;
    }

    @Override // com.chaoxing.mobile.common.DefaultListRecyclerFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        f29862y = getString(C8207R.string.chat_search_date_format);
        this.f36747e.f36798c.setText(C8207R.string.attach_picture);
        this.f36747e.f36796a.setVisibility(0);
        this.f36751i.setTipText(getString(C8207R.string.groupinfo_noresult_message));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        this.f29863n = gridLayoutManager;
        this.f36748f.setLayoutManager(gridLayoutManager);
        this.f29864o = new ArrayList();
        this.f29865p = new ArrayList();
        this.f29866q = new ArrayList<>();
        ChatRecordSearchByPicAdapter chatRecordSearchByPicAdapter = new ChatRecordSearchByPicAdapter(this.f29864o, this);
        this.f29867r = chatRecordSearchByPicAdapter;
        this.f36748f.setAdapter(chatRecordSearchByPicAdapter);
        String string = getArguments().getString("conversationId");
        if (!TextUtils.isEmpty(string)) {
            this.f29868s = EMClient.getInstance().chatManager().getConversation(string);
        }
        if (this.f29868s == null) {
            getActivity().finish();
            return;
        }
        m34663F9();
        this.f29863n.setSpanSizeLookup(new C8862a());
        m34662D9();
    }

    @Override // com.chaoxing.mobile.common.DefaultListRecyclerFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        getActivity().finish();
        return true;
    }

    @Override // com.chaoxing.mobile.common.DefaultListRecyclerFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        TextView textView = (TextView) viewOnCreateView.findViewById(C8207R.id.tvTopLabel);
        this.f29872w = textView;
        textView.setBackgroundColor(-1595217426);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.mobile.common.DefaultListRecyclerFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.common.DefaultListRecyclerFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: E6 */
    public void mo34658E6(View view, ChatRecordSearchByPicItemBean itemBean) {
    }
}
