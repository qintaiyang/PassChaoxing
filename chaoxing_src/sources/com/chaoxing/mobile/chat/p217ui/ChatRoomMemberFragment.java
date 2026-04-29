package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.p217ui.C9885f3;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeListView;
import com.hyphenate.chat.EMChatRoom;
import com.hyphenate.chat.EMClient;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Executor;
import p693js.C35189c;
import p784nh.C37957e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRoomMemberFragment extends BaseSearchFragment implements View.OnClickListener {

    /* renamed from: C */
    public static final int f30139C = 45052;

    /* renamed from: D */
    public static final int f30140D = 43777;

    /* renamed from: E */
    public static final int f30141E = 43778;

    /* renamed from: F */
    public static final int f30142F = 65287;

    /* renamed from: G */
    public static Executor f30143G = C10881c.m41487g();

    /* renamed from: A */
    public ChatCourseInfo f30144A;

    /* renamed from: B */
    public C24183b f30145B;

    /* renamed from: h */
    public TextView f30146h;

    /* renamed from: i */
    public Button f30147i;

    /* renamed from: j */
    public SwipeListView f30148j;

    /* renamed from: k */
    public C9885f3 f30149k;

    /* renamed from: l */
    public View f30150l;

    /* renamed from: m */
    public TextView f30151m;

    /* renamed from: n */
    public View f30152n;

    /* renamed from: o */
    public Button f30153o;

    /* renamed from: p */
    public LoaderManager f30154p;

    /* renamed from: q */
    public Activity f30155q;

    /* renamed from: t */
    public ContactPersonInfo f30158t;

    /* renamed from: u */
    public String f30159u;

    /* renamed from: v */
    public EMChatRoom f30160v;

    /* renamed from: w */
    public C35189c f30161w;

    /* renamed from: y */
    public int f30163y;

    /* renamed from: z */
    public C37957e f30164z;

    /* renamed from: r */
    public ArrayList<ContactPersonInfo> f30156r = new ArrayList<>();

    /* renamed from: s */
    public ArrayList<ContactPersonInfo> f30157s = new ArrayList<>();

    /* renamed from: x */
    public List<UserFlower> f30162x = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$a */
    public class C8954a implements InterfaceC40499d<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f30165a;

        public C8954a(final String val$kw) {
            this.f30165a = val$kw;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactPersonInfo> contactPersonInfos) {
            if (C26119y.m106919e0(ChatRoomMemberFragment.this.getContext()) || contactPersonInfos == null || !C26117w.m106852d(this.f30165a, ChatRoomMemberFragment.this.f27011g)) {
                return;
            }
            ChatRoomMemberFragment.this.f30150l.setVisibility(8);
            ChatRoomMemberFragment.this.f30157s.clear();
            ChatRoomMemberFragment.this.f30157s.addAll(contactPersonInfos);
            ChatRoomMemberFragment.this.m34991L9(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ChatRoomMemberFragment.this.f30150l.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$b */
    public class C8955b implements InterfaceC40498c<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f30167a;

        public C8955b(final String val$kw) {
            this.f30167a = val$kw;
        }

        /* renamed from: a */
        public List<ContactPersonInfo> m34994a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26117w.m106852d(this.f30167a, ChatRoomMemberFragment.this.f27011g)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            ArrayList arrayList = new ArrayList();
            List<ContactPersonInfo> listM139849C = C35189c.m139842N(ChatRoomMemberFragment.this.getContext()).m139849C(this.f30167a);
            if (listM139849C != null && !listM139849C.isEmpty()) {
                List<String> memberList = ChatRoomMemberFragment.this.f30160v.getMemberList();
                memberList.add(ChatRoomMemberFragment.this.f30160v.getOwner());
                for (ContactPersonInfo contactPersonInfo : listM139849C) {
                    int iIndexOf = memberList.indexOf(contactPersonInfo.getUid());
                    if (iIndexOf > -1) {
                        arrayList.add(contactPersonInfo);
                        memberList.remove(iIndexOf);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonInfo> listM34994a = m34994a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM34994a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$c */
    public class C8956c implements C37957e.c {
        public C8956c() {
        }

        @Override // p784nh.C37957e.c
        /* renamed from: a */
        public void mo34995a() {
            if (ChatRoomMemberFragment.this.f30149k != null) {
                ChatRoomMemberFragment.this.f30149k.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$d */
    public class C8957d implements AdapterView.OnItemClickListener {
        public C8957d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
            if (contactPersonInfo == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (contactPersonInfo.getMemberType() == 0) {
                ChatRoomMemberFragment.this.m31678w8();
                if (ChatRoomMemberFragment.this.f30163y == C10883e.f36835S) {
                    ChatRoomMemberFragment.this.m34988I9(contactPersonInfo);
                } else {
                    ChatRoomMemberFragment.this.m34992j8(contactPersonInfo.getUid());
                }
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$e */
    public class C8958e implements C9885f3.i {
        public C8958e() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: a */
        public void mo34783a(ContactPersonInfo delMember) {
            ChatRoomMemberFragment.this.f30148j.m107220N();
            if (delMember == null) {
                return;
            }
            ChatRoomMemberFragment.this.m34970H9(delMember);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: b */
        public void mo34784b(ContactPersonInfo member) {
            ChatRoomMemberFragment.this.f30158t = member;
            ChatRoomMemberFragment.this.m34966B9(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: c */
        public void mo34785c(ContactPersonInfo member) {
            ChatRoomMemberFragment.this.f30158t = member;
            ChatRoomMemberFragment.this.m34966B9(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: d */
        public void mo34786d(ContactPersonInfo member) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: e */
        public void mo34787e(ContactPersonInfo member) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: f */
        public void mo34788f(ContactPersonInfo member) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: g */
        public void mo34789g(ContactPersonInfo member) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$f */
    public class DialogInterfaceOnClickListenerC8959f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8959f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$g */
    public class DialogInterfaceOnClickListenerC8960g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f30173a;

        public DialogInterfaceOnClickListenerC8960g(final ContactPersonInfo val$member) {
            this.f30173a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatRoomMemberFragment.this.m34990K9(this.f30173a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$h */
    public class DialogInterfaceOnClickListenerC8961h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f30175a;

        public DialogInterfaceOnClickListenerC8961h(final CustomerDialog val$cd) {
            this.f30175a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f30175a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$i */
    public class DialogInterfaceOnClickListenerC8962i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f30177a;

        public DialogInterfaceOnClickListenerC8962i(final ContactPersonInfo val$member) {
            this.f30177a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatRoomMemberFragment.this.m34967C9(this.f30177a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$j */
    public class RunnableC8963j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8963j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatRoomMemberFragment.this.f30148j.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomMemberFragment$k */
    public class C8964k implements Comparator<ContactPersonInfo> {
        public C8964k() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo lhs, ContactPersonInfo rhs) {
            if (lhs.getMemberType() == 4) {
                return -1;
            }
            if (rhs.getMemberType() == 4) {
                return 1;
            }
            if (lhs.getManager() == 5) {
                return -1;
            }
            if (rhs.getManager() == 3) {
                return 1;
            }
            if (lhs.getMemberType() != rhs.getMemberType()) {
                return rhs.getMemberType() - lhs.getMemberType();
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m34966B9(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this.f30155q, 65287, uid, !add);
    }

    /* renamed from: D9 */
    public static ChatRoomMemberFragment m34968D9(Bundle args) {
        ChatRoomMemberFragment chatRoomMemberFragment = new ChatRoomMemberFragment();
        chatRoomMemberFragment.setArguments(args);
        return chatRoomMemberFragment;
    }

    /* renamed from: F9 */
    private void m34969F9() {
        if (!TextUtils.isEmpty(this.f30159u)) {
            this.f30160v = EMClient.getInstance().chatroomManager().getChatRoom(this.f30159u);
        }
        if (this.f30160v == null) {
            C6518a.m23606k(this.f30155q, "获取聊天室详情失败!").m23623s();
            this.f30155q.finish();
            return;
        }
        if (this.f30163y == C10883e.f36835S) {
            this.f30146h.setText(C8207R.string.message_chatinfo_select_new);
        } else {
            this.f30146h.setText("聊天室成员");
        }
        this.f30147i.setVisibility(0);
        GroupAuth groupAuth = new GroupAuth();
        if (this.f30163y != C10883e.f36873p) {
            this.f30160v.getOwner().equals(AccountManager.m97946E().m97969F().getUid());
        }
        if (this.f30163y != C10883e.f36873p) {
            this.f30149k = new C9885f3(this.f30155q, this.f30156r, groupAuth, this.f30162x);
            this.f30153o.setVisibility(0);
        } else {
            C9885f3 c9885f3 = new C9885f3(this.f30155q, this.f30156r, groupAuth, this.f30164z, this.f30144A);
            this.f30149k = c9885f3;
            c9885f3.m37984o(this.f30162x);
        }
        this.f30149k.m37979j(this.f30145B);
        this.f30148j.setOnItemClickListener(new C8957d());
        this.f30149k.m37981l(new C8958e());
        this.f30148j.setAdapter((BaseAdapter) this.f30149k);
        this.f30148j.m107075z(true, this.f30155q.getResources().getString(C8207R.string.list_end));
        if (this.f30160v != null) {
            new ArrayList(this.f30160v.getMemberList()).add(0, this.f30160v.getOwner());
            m34991L9(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m34970H9(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f30155q);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        customerDialog.m24858C(getString(C8207R.string.message_chat_delete_member_tag1) + name + getString(C8207R.string.message_chat_delete_member_tag2));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC8961h(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_done), new DialogInterfaceOnClickListenerC8962i(member));
        customerDialog.show();
    }

    private void initView(View rootView) {
        this.f30152n = rootView.findViewById(C8207R.id.viewTitleBar);
        this.f30146h = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f30147i = (Button) rootView.findViewById(C8207R.id.btnLeft);
        Button button = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f30153o = button;
        button.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C25727R.drawable.icon_group_add), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f30153o.setVisibility(8);
        SwipeListView swipeListView = (SwipeListView) rootView.findViewById(C8207R.id.lvGroupMember);
        this.f30148j = swipeListView;
        swipeListView.setFooterDividersEnabled(false);
        this.f30148j.m107217F(SwipeListView.f100641V0);
        this.f30148j.m107074y();
        SearchBar searchBar = (SearchBar) LayoutInflater.from(this.f30155q).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        searchBar.setSearchText(C8207R.string.chaoxing_finding);
        this.f30150l = rootView.findViewById(C8207R.id.viewLoading);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.noDataTip);
        this.f30151m = textView;
        textView.setText(C25727R.string.common_no_search_result);
        if (this.f27009e) {
            this.f30152n.setVisibility(8);
        } else {
            this.f30148j.addHeaderView(searchBar);
        }
        this.f30153o.setOnClickListener(this);
        this.f30147i.setOnClickListener(this);
        searchBar.setOnClickListener(this);
        this.f30164z.m156379h(new C8956c());
    }

    /* renamed from: E9 */
    public final void m34986E9() {
        Intent intent = new Intent(this.f30155q, (Class<?>) SearchImGroupMemberActivity.class);
        intent.putExtras(getArguments());
        startActivityForResult(intent, 43777);
    }

    /* renamed from: I9 */
    public final void m34988I9(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f30155q);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        customerDialog.m24858C(getString(C8207R.string.message_chatinfo_select_new_tag1) + name + getString(C8207R.string.message_chatinfo_select_new_tag2));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC8959f());
        customerDialog.m24869N(getString(C8207R.string.comment_done), new DialogInterfaceOnClickListenerC8960g(member));
        customerDialog.show();
    }

    /* renamed from: J9 */
    public final void m34989J9(ArrayList<ContactPersonInfo> list_member) {
        if (list_member == null) {
            return;
        }
        Collections.sort(list_member, new C8964k());
    }

    /* renamed from: L9 */
    public final void m34991L9(boolean reLoadMemberFromWeb) {
        if (C26117w.m106867s(this.f27011g)) {
            return;
        }
        this.f30156r.clear();
        if (this.f30160v != null) {
            this.f30156r.addAll(this.f30157s);
            List<UserFlower> list = this.f30162x;
            if (list == null || list.isEmpty()) {
                m34987G9(this.f30156r);
            }
        }
        m34989J9(this.f30156r);
        this.f30149k.notifyDataSetChanged();
        if (this.f30156r.isEmpty()) {
            this.f30148j.m107074y();
            this.f30151m.setVisibility(0);
        } else {
            this.f30151m.setVisibility(8);
            this.f30148j.postDelayed(new RunnableC8963j(), 50L);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(final String kw2) {
        super.mo925N8(this.f27011g);
        this.f27011g = kw2;
        if (this.f30157s.isEmpty()) {
            this.f30150l.setVisibility(0);
        }
        C40496a.m164887c().m31224b(new C8955b(kw2), f30143G).mo31205b(new C8954a(kw2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f30145B.m98438q();
        super.onDestroy();
    }

    /* renamed from: j8 */
    public void m34992j8(String uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId);
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101055b.putExtra("clazzData", chatCourseInfo);
        }
        this.f30155q.startActivity(intentM101055b);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f30155q = activity;
        this.f30145B = new C24183b(this.f30155q);
        this.f30154p = getLoaderManager();
        this.f30161w = C35189c.m139842N(activity);
        this.f30164z = new C37957e(this.f30155q, this.f30154p);
        this.f30162x = new ArrayList();
        Bundle arguments = getArguments();
        if (arguments == null) {
            getActivity().finish();
            return;
        }
        this.f30159u = arguments.getString("chatRoomId");
        this.f30163y = arguments.getInt(C10883e.f36843a);
        this.f30144A = (ChatCourseInfo) arguments.getParcelable("courseInfo");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f30147i) {
            onBackPressed();
            this.f30155q.finish();
        } else if (v11.getId() == C8207R.id.searchBar) {
            m34986E9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_im_group_member, container, false);
        initView(viewInflate);
        m34969F9();
        m34991L9(true);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m34967C9(ContactPersonInfo member) {
    }

    /* renamed from: G9 */
    public final void m34987G9(final List<ContactPersonInfo> personInfos) {
    }

    /* renamed from: K9 */
    public final void m34990K9(final ContactPersonInfo member) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
    }
}
