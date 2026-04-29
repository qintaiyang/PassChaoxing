package com.chaoxing.mobile.chat.p217ui;

import ae.C0133a;
import af.C0139f;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import ax.C2815a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.ViewOnClickListenerC9957r3;
import com.chaoxing.mobile.chat.util.C10008c0;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p1063wv.C41243d;
import p624he.C33627c;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupMsgUnReadersRemindFragment extends DefaultListFragment implements AdapterView.OnItemClickListener, C24467d0.f, View.OnClickListener {

    /* renamed from: B */
    public static final int f32286B = 65091;

    /* renamed from: C */
    public static final int f32287C = 65092;

    /* renamed from: D */
    public static final int f32288D = 65093;

    /* renamed from: o */
    public String f32290o;

    /* renamed from: p */
    public String f32291p;

    /* renamed from: q */
    public ArrayList<ContactPersonInfo> f32292q;

    /* renamed from: r */
    public ArrayList<ContactPersonInfo> f32293r;

    /* renamed from: s */
    public C9867c3 f32294s;

    /* renamed from: t */
    public C0139f f32295t;

    /* renamed from: u */
    public String f32296u;

    /* renamed from: v */
    public C24179l f32297v;

    /* renamed from: w */
    public C24183b f32298w;

    /* renamed from: y */
    public ViewOnClickListenerC9957r3 f32300y;

    /* renamed from: x */
    public boolean f32299x = true;

    /* renamed from: z */
    public ArrayList<ContactPersonInfo> f32301z = new ArrayList<>();

    /* renamed from: A */
    public Handler f32289A = new HandlerC9678c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$a */
    public class C9676a implements InterfaceC40499d<TData<String>> {
        public C9676a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<String> tData) {
            if (tData == null) {
                return;
            }
            if (tData.getResult() != 1) {
                C6518a.m23606k(GroupMsgUnReadersRemindFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                return;
            }
            C6518a.m23606k(GroupMsgUnReadersRemindFragment.this.getContext(), tData.getMsg()).m23623s();
            GroupMsgUnReadersRemindFragment.this.getActivity().setResult(-1);
            GroupMsgUnReadersRemindFragment.this.getActivity().finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$b */
    public class C9677b implements InterfaceC40498c<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f32303a;

        /* renamed from: b */
        public final /* synthetic */ HashMap f32304b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$b$a */
        public class a extends C2815a<TData<String>> {
            public a() {
            }
        }

        public C9677b(final String val$url, final HashMap val$postParms) {
            this.f32303a = val$url;
            this.f32304b = val$postParms;
        }

        /* renamed from: a */
        public TData<String> m37280a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                TData<String> tData = (TData) C0133a.m638c(C33627c.m135960h(this.f32303a, this.f32304b), new a().m2969g());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tData;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<String> tDataM37280a = m37280a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM37280a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$c */
    public class HandlerC9678c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9678c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 65092) {
                GroupMsgUnReadersRemindFragment.this.m37246A9();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$d */
    public class ViewOnClickListenerC9679d implements View.OnClickListener {
        public ViewOnClickListenerC9679d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupMsgUnReadersRemindFragment.this.f36739h.setVisibility(8);
            GroupMsgUnReadersRemindFragment.this.f36738g.setVisibility(0);
            GroupMsgUnReadersRemindFragment.this.m37247C9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$e */
    public class C9680e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32308a;

        public C9680e(final List val$listUnReadUser) {
            this.f32308a = val$listUnReadUser;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(GroupMsgUnReadersRemindFragment.this.getActivity())) {
                return;
            }
            GroupMsgUnReadersRemindFragment.this.m37273H9(this.f32308a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$f */
    public class C9681f implements InterfaceC40499d<List<ContactPersonInfo>> {
        public C9681f() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactPersonInfo> list) {
            GroupMsgUnReadersRemindFragment.this.m37274I9(list);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            GroupMsgUnReadersRemindFragment.this.m37250F9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$g */
    public class C9682g implements ViewOnClickListenerC9957r3.a {
        public C9682g() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ViewOnClickListenerC9957r3.a
        /* renamed from: a */
        public void mo37282a() {
            GroupMsgUnReadersRemindFragment.this.m37278R9();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ViewOnClickListenerC9957r3.a
        /* renamed from: b */
        public void mo37283b() {
            GroupMsgUnReadersRemindFragment.this.m37255O9();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ViewOnClickListenerC9957r3.a
        /* renamed from: c */
        public void mo37284c() {
            GroupMsgUnReadersRemindFragment.this.m37277Q9();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ViewOnClickListenerC9957r3.a
        /* renamed from: d */
        public void mo37285d() {
            GroupMsgUnReadersRemindFragment.this.m37276P9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$h */
    public class DialogInterfaceOnClickListenerC9683h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9683h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupMsgUnReadersRemindFragment.this.m37252L9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$i */
    public class DialogInterfaceOnClickListenerC9684i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9684i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupMsgUnReadersRemindFragment.this.m37253M9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$j */
    public class DialogInterfaceOnClickListenerC9685j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9685j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupMsgUnReadersRemindFragment.this.m37254N9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersRemindFragment$k */
    public class DialogInterfaceOnClickListenerC9686k implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9686k() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupMsgUnReadersRemindFragment.this.m37251K9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m37246A9() {
        if (this.f36738g.getVisibility() == 0 || this.f36737f.m107122f()) {
            m37250F9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m37250F9() {
        this.f36738g.setVisibility(8);
        this.f36737f.m107125i();
        this.f36739h.setVisibility(0);
        this.f36740i.setVisibility(8);
        this.f36741j.m87452b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m37251K9() {
        m37275J9("4");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m37252L9() {
        m37275J9("3");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m37253M9() {
        m37275J9("1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m37254N9() {
        m37275J9("2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m37255O9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getString(C8207R.string.message_notice_UnreadCallReminder) + this.f32301z.size() + getString(C8207R.string.message_notice_Unread));
        customerDialog.m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC9683h());
        customerDialog.show();
    }

    /* renamed from: S9 */
    private void m37256S9() {
        if (this.f32300y == null) {
            ViewOnClickListenerC9957r3 viewOnClickListenerC9957r3 = new ViewOnClickListenerC9957r3(getContext(), this);
            this.f32300y = viewOnClickListenerC9957r3;
            viewOnClickListenerC9957r3.m38071c(new C9682g());
        }
        this.f32300y.showAtLocation(getView(), 80, 0, 0);
    }

    /* renamed from: T9 */
    private void m37257T9() {
        m41444k4(this.f32301z.size());
    }

    /* renamed from: B9 */
    public final HashMap<String, String> m37271B9(boolean addAttachment) {
        Attachment attachmentM51844e;
        HashMap<String, String> map = new HashMap<>();
        ArrayList<ContactPersonInfo> arrayList = this.f32301z;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f32301z.size(); i11++) {
            sb2.append(this.f32301z.get(i11).getUid());
            sb2.append(",");
        }
        map.put("tuids", sb2.toString());
        AttChatGroup attChatGroup = new AttChatGroup();
        attChatGroup.setGroupId(this.f32295t.m693e());
        attChatGroup.setGroupName(C8768q1.m33733O0(getContext()).m33799E0(this.f32295t));
        attChatGroup.setListPic((ArrayList) C8768q1.m33733O0(getContext()).m33813I0(this.f32295t, new ArrayList()));
        if (addAttachment && (attachmentM51844e = C13449m.m51844e(attChatGroup)) != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(attachmentM51844e);
            map.put("attachment", C41243d.m166798a().m107913D(arrayList2));
        }
        return map;
    }

    /* renamed from: I9 */
    public final void m37274I9(List<ContactPersonInfo> list1) {
        this.f36738g.setVisibility(8);
        this.f36740i.setVisibility(8);
        this.f36737f.m107125i();
        this.f32292q.clear();
        if (list1 == null || list1.isEmpty()) {
            m37250F9();
        } else {
            HashMap map = new HashMap();
            for (ContactPersonInfo contactPersonInfo : list1) {
                if (contactPersonInfo != null && !C26117w.m106867s(contactPersonInfo.getUid())) {
                    map.put(contactPersonInfo.getUid(), contactPersonInfo);
                }
            }
            ArrayList arrayList = new ArrayList(map.values());
            this.f32292q.addAll(arrayList);
            this.f32301z.clear();
            this.f32301z.addAll(arrayList);
            m37257T9();
            this.f36741j.m87455e();
        }
        this.f32294s.notifyDataSetChanged();
    }

    /* renamed from: P9 */
    public void m37276P9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getString(C8207R.string.message_notice_UnreadEmailReminder) + this.f32301z.size() + getString(C8207R.string.message_notice_Unread));
        customerDialog.m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC9684i());
        customerDialog.show();
    }

    /* renamed from: Q9 */
    public void m37277Q9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getString(C8207R.string.message_notice_UnreadInAppReminder) + this.f32301z.size() + getString(C8207R.string.message_notice_Unread));
        customerDialog.m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC9686k());
        customerDialog.show();
    }

    /* renamed from: R9 */
    public void m37278R9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getString(C8207R.string.message_notice_UnreadSmsReminder) + this.f32301z.size() + getString(C8207R.string.message_notice_Unread));
        customerDialog.m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.comment_ok, new DialogInterfaceOnClickListenerC9685j());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m37247C9() {
        m37249E9();
        this.f32289A.removeMessages(f32287C);
        this.f32289A.sendEmptyMessageDelayed(f32287C, 20000L);
    }

    /* renamed from: D9 */
    private void m37248D9(String keyword) {
        ArrayList<ContactPersonInfo> arrayList;
        if (!C26117w.m106867s(keyword) && (arrayList = this.f32293r) != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < this.f32293r.size(); i11++) {
                ContactPersonInfo contactPersonInfo = this.f32293r.get(i11);
                if (contactPersonInfo.isSearchResult(keyword)) {
                    arrayList2.add(contactPersonInfo);
                }
            }
            this.f32292q.clear();
            this.f32292q.addAll(arrayList2);
            this.f32294s.notifyDataSetChanged();
            if (arrayList2.isEmpty()) {
                this.f36740i.setVisibility(0);
            } else {
                this.f36740i.setVisibility(8);
            }
        }
    }

    /* renamed from: E9 */
    private void m37249E9() {
        ArrayList<String> unReadUserIds = C10008c0.m38184i().m38188k(this.f32291p).getUnReadUserIds();
        if (getContext() instanceof GroupMsgReadersActivity) {
            ((GroupMsgReadersActivity) getContext()).m37201f5(unReadUserIds.size());
        }
        if (unReadUserIds.isEmpty()) {
            this.f32292q.clear();
            this.f32294s.notifyDataSetChanged();
            this.f36740i.setVisibility(0);
            this.f36738g.setVisibility(8);
            this.f36737f.m107125i();
            this.f36741j.m87452b();
            return;
        }
        if (!C33960f.m137136l(getContext())) {
            C6518a.m23605j(getContext(), C25727R.string.exception_connect_timeout).m23623s();
            m37250F9();
        } else {
            C24197p.m98584k(getContext()).m98591p(InterfaceC24198n.f91156k, unReadUserIds, new C9680e(unReadUserIds));
        }
    }

    /* renamed from: H9 */
    public final void m37273H9(final List<String> listUnReadUser) {
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.e3
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C35189c.m139842N(this.f33032a.getContext()).m139879V(listUnReadUser);
            }
        }).mo31205b(new C9681f());
    }

    /* renamed from: J9 */
    public final void m37275J9(String sendRemindType) {
        if (C26117w.m106867s(sendRemindType)) {
            return;
        }
        if (!C33960f.m137136l(getContext())) {
            C6518a.m23605j(getContext(), C25727R.string.message_no_network).m23623s();
            return;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        HashMap<String, String> mapM37271B9 = m37271B9(sendRemindType.contains("4"));
        if (mapM37271B9 != null && !mapM37271B9.isEmpty()) {
            C40496a.m164887c().mo31222a(new C9677b(C21883s.m86800Nb(getContext(), 1, this.f32296u, C8768q1.m33733O0(getContext()).m33799E0(this.f32295t), sendRemindType), mapM37271B9)).mo31205b(new C9676a());
            return;
        }
        C6518a.m23606k(getContext(), "没有需要提醒的人员").m23623s();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        m37248D9(keyword);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100023s5(getActivity(), 65091, personInfo.getPuid(), !add);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f32297v = new C24179l(getActivity());
        this.f32298w = new C24183b(getActivity());
        this.f32292q = new ArrayList<>();
        C9867c3 c9867c3 = new C9867c3(getContext(), this.f32292q);
        this.f32294s = c9867c3;
        c9867c3.m100068m(this.f32301z);
        this.f32294s.m100060e(true);
        this.f32294s.m100062g(this.f32298w);
        this.f32294s.m100064i(this);
        this.f36737f.setAdapter((BaseAdapter) this.f32294s);
        this.f36737f.setOnItemClickListener(this);
        this.f32295t = C8717g0.m33295m0(this.f32290o);
        this.f36738g.setVisibility(8);
        C0139f c0139f = this.f32295t;
        if (c0139f != null && (c0139f.m696h() <= 1 || !this.f32295t.m689a().isEmpty() || !this.f32295t.m697i().isEmpty())) {
            this.f36739h.setOnClickListener(new ViewOnClickListenerC9679d());
            if (this.f36742k == null) {
                this.f36736e.f36797b.setVisibility(0);
                this.f36736e.f36797b.setText(C25727R.string.public_cancel_select_all);
                this.f36736e.f36797b.setTextColor(-16737793);
                this.f36736e.f36797b.setOnClickListener(this);
                this.f36736e.f36798c.setText("未读人员");
                this.f36736e.f36801f.setVisibility(0);
                this.f36736e.f36801f.setOnClickListener(this);
                m37257T9();
                m41445k9(true);
                this.f36741j.setOnClickListener(this);
                m37247C9();
                return;
            }
            this.f36736e.setVisibility(8);
            return;
        }
        C6518a.m23606k(getContext(), getString(C8207R.string.fail_to_get_group_chat_info)).m23623s();
        this.f36745n.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65091) {
            if (resultCode == -1) {
                this.f32294s.notifyDataSetChanged();
            }
        } else if (requestCode == 65093) {
            if (resultCode == 0 && data != null) {
                ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra != null) {
                    this.f32301z.clear();
                    this.f32301z.addAll(parcelableArrayListExtra);
                }
                m37257T9();
                this.f32294s.notifyDataSetChanged();
                return;
            }
            if (resultCode == -1) {
                getActivity().finish();
            }
        }
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        Bundle arguments = getArguments();
        this.f32290o = arguments.getString("groupId");
        this.f32291p = arguments.getString(RemoteMessageConst.MSGID);
        this.f32293r = arguments.getParcelableArrayList("allData");
        this.f32296u = this.f32290o + "_" + this.f32291p;
        ArrayList<ContactPersonInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
        if (parcelableArrayList != null) {
            this.f32301z = parcelableArrayList;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        TitleBarView titleBarView = this.f36736e;
        if (v11 == titleBarView.f36797b) {
            if (this.f32299x) {
                this.f32301z.clear();
                this.f32299x = false;
                this.f36736e.f36797b.setText(C25727R.string.public_select_all);
            } else {
                this.f32301z.clear();
                this.f32301z.addAll(this.f32292q);
                this.f32299x = true;
                this.f36736e.f36797b.setText(C25727R.string.public_cancel_select_all);
            }
            this.f32294s.notifyDataSetChanged();
            m37257T9();
        } else if (v11 == this.f36741j) {
            Intent intent = new Intent(getActivity(), (Class<?>) GroupMsgUnReadersRemindSearchActivity.class);
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putParcelableArrayList("allData", this.f32292q);
                arguments.putBoolean("choiceModel", true);
                arguments.putInt("selCount", this.f32301z.size());
                arguments.putParcelableArrayList("selectedItems", this.f32301z);
                intent.putExtras(arguments);
            }
            startActivityForResult(intent, f32288D);
        } else if (v11 == titleBarView.f36801f) {
            mo927t0();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
        if (contactPersonInfo != null) {
            if (this.f32301z.contains(contactPersonInfo)) {
                this.f32301z.remove(contactPersonInfo);
            } else {
                this.f32301z.add(contactPersonInfo);
            }
            this.f32294s.notifyDataSetChanged();
            m37257T9();
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        C8162a.m31301a(getActivity().getCurrentFocus());
        m37256S9();
    }

    /* renamed from: G9 */
    public void m37272G9() {
    }
}
