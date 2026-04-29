package com.chaoxing.mobile.chat.p217ui;

import af.C0139f;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.MsgReadUserInfo;
import com.chaoxing.mobile.chat.bean.MsgReadUsers;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.util.C10008c0;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.contacts.p267ui.C24467d0;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p693js.C35189c;
import p723ks.C37257b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupMsgReadersFragment extends DefaultListFragment implements AdapterView.OnItemClickListener, C24467d0.f {

    /* renamed from: A */
    public static final int f32263A = 65091;

    /* renamed from: B */
    public static final int f32264B = 65091;

    /* renamed from: o */
    public String f32265o;

    /* renamed from: p */
    public String f32266p;

    /* renamed from: q */
    public boolean f32267q;

    /* renamed from: r */
    public ArrayList<ContactPersonInfo> f32268r;

    /* renamed from: s */
    public ArrayList<ContactPersonInfo> f32269s;

    /* renamed from: t */
    public C9867c3 f32270t;

    /* renamed from: u */
    public C0139f f32271u;

    /* renamed from: v */
    public C24179l f32272v;

    /* renamed from: w */
    public C24183b f32273w;

    /* renamed from: x */
    public Handler f32274x = new HandlerC9667a();

    /* renamed from: y */
    public List<MsgReadUserInfo> f32275y;

    /* renamed from: z */
    public List<String> f32276z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$a */
    public class HandlerC9667a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9667a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 65091) {
                GroupMsgReadersFragment.this.m37231M9();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$b */
    public class C9668b implements PullToRefreshListView.InterfaceC26152c {
        public C9668b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            GroupMsgReadersFragment.this.m37214O9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$c */
    public class ViewOnClickListenerC9669c implements View.OnClickListener {
        public ViewOnClickListenerC9669c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupMsgReadersFragment.this.f36739h.setVisibility(8);
            GroupMsgReadersFragment.this.f36738g.setVisibility(0);
            GroupMsgReadersFragment.this.m37214O9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$d */
    public class ViewOnClickListenerC9670d implements View.OnClickListener {
        public ViewOnClickListenerC9670d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(GroupMsgReadersFragment.this.getActivity(), (Class<?>) GroupMsgReadersSearchActivity.class);
            Bundle arguments = GroupMsgReadersFragment.this.getArguments();
            if (arguments != null) {
                arguments.putParcelableArrayList("allData", GroupMsgReadersFragment.this.f32268r);
                intent.putExtras(arguments);
            }
            GroupMsgReadersFragment.this.startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$e */
    public class RunnableC9671e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$e$a */
        public class a implements Comparator<ContactPersonInfo> {
            public a() {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(ContactPersonInfo o12, ContactPersonInfo o22) {
                if (o12.getReaderTime() == o22.getReaderTime()) {
                    return 0;
                }
                if (o12.getReaderTime() > o22.getReaderTime()) {
                    return -1;
                }
                return 1;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$e$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GroupMsgReadersFragment.this.f36737f.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC9671e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (GroupMsgReadersFragment.this.f32275y == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList<ContactPersonInfo> arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < GroupMsgReadersFragment.this.f32275y.size(); i11++) {
                MsgReadUserInfo msgReadUserInfo = (MsgReadUserInfo) GroupMsgReadersFragment.this.f32275y.get(i11);
                if (msgReadUserInfo != null) {
                    ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(msgReadUserInfo.getFromUid());
                    if (contactPersonInfoM98629e == null) {
                        contactPersonInfoM98629e = new ContactPersonInfo();
                        contactPersonInfoM98629e.setUid(msgReadUserInfo.getFromUid());
                        arrayList.add(msgReadUserInfo.getFromUid());
                    }
                    arrayList2.add(contactPersonInfoM98629e);
                }
            }
            GroupMsgReadersFragment.this.m37232N9(arrayList);
            GroupMsgReadersFragment.this.f36738g.setVisibility(8);
            GroupMsgReadersFragment.this.f36740i.setVisibility(8);
            GroupMsgReadersFragment.this.f36737f.m107125i();
            GroupMsgReadersFragment.this.f32268r.clear();
            if (arrayList2.isEmpty()) {
                GroupMsgReadersFragment.this.m37235S9();
            } else {
                for (ContactPersonInfo contactPersonInfo : arrayList2) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < GroupMsgReadersFragment.this.f32275y.size()) {
                            MsgReadUserInfo msgReadUserInfo2 = (MsgReadUserInfo) GroupMsgReadersFragment.this.f32275y.get(i12);
                            if (C26117w.m106852d(contactPersonInfo.getUid(), msgReadUserInfo2.getFromUid())) {
                                contactPersonInfo.setReaderTime(msgReadUserInfo2.getTime());
                                GroupMsgReadersFragment.this.f32275y.remove(i12);
                                break;
                            }
                            i12++;
                        }
                    }
                }
                Collections.sort(arrayList2, new a());
                GroupMsgReadersFragment.this.f32268r.addAll(arrayList2);
                GroupMsgReadersFragment.this.f36741j.m87455e();
            }
            GroupMsgReadersFragment.this.f32270t.notifyDataSetChanged();
            GroupMsgReadersFragment.this.f32274x.postDelayed(new b(), 100L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$f */
    public class C9672f extends C26058b {
        public C9672f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj != null) {
                C6335d.m22919d().mo22935D("loadUsersFromWeb onPostExecute");
                if (GroupMsgReadersFragment.this.f32267q) {
                    GroupMsgReadersFragment.this.m37237V9();
                } else {
                    GroupMsgReadersFragment.this.m37238W9();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$g */
    public class RunnableC9673g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgReadersFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GroupMsgReadersFragment.this.f36737f.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC9673g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (GroupMsgReadersFragment.this.f32276z == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < GroupMsgReadersFragment.this.f32276z.size(); i11++) {
                String str = GroupMsgReadersFragment.this.f32276z.get(i11);
                ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(str);
                if (contactPersonInfoM98629e == null) {
                    contactPersonInfoM98629e = new ContactPersonInfo();
                    contactPersonInfoM98629e.setUid(str);
                    arrayList.add(str);
                }
                contactPersonInfoM98629e.setReaderTime(0L);
                arrayList2.add(contactPersonInfoM98629e);
            }
            GroupMsgReadersFragment.this.m37232N9(arrayList);
            GroupMsgReadersFragment.this.f36738g.setVisibility(8);
            GroupMsgReadersFragment.this.f36740i.setVisibility(8);
            GroupMsgReadersFragment.this.f36737f.m107125i();
            GroupMsgReadersFragment.this.f32268r.clear();
            if (arrayList2.isEmpty()) {
                GroupMsgReadersFragment.this.m37235S9();
            } else {
                GroupMsgReadersFragment.this.f32268r.addAll(arrayList2);
                GroupMsgReadersFragment.this.f36741j.m87455e();
            }
            GroupMsgReadersFragment.this.f32270t.notifyDataSetChanged();
            GroupMsgReadersFragment.this.f36737f.setHasMoreData(false);
            GroupMsgReadersFragment.this.f32274x.postDelayed(new a(), 100L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m37214O9() {
        if (this.f32267q) {
            m37233Q9();
        } else {
            m37234R9();
        }
        this.f32274x.removeMessages(65091);
        this.f32274x.sendEmptyMessageDelayed(65091, 20000L);
    }

    /* renamed from: U9 */
    private void m37216U9(final List<String> listUid) {
        if (listUid == null || listUid.size() == 0) {
            return;
        }
        if (!C33960f.m137136l(getContext())) {
            C6518a.m23605j(getContext(), C25727R.string.exception_connect_timeout).m23623s();
            return;
        }
        C6335d.m22919d().mo22935D("loadUsersFromWeb = " + listUid.size());
        C24197p.m98584k(getContext()).m98593r(listUid, new C9672f());
    }

    /* renamed from: M9 */
    public final void m37231M9() {
        if (this.f36738g.getVisibility() == 0 || this.f36737f.m107122f()) {
            m37235S9();
        }
    }

    /* renamed from: N9 */
    public final void m37232N9(final List<String> needLoadDB) {
        if (needLoadDB != null && needLoadDB.size() > 0) {
            C6335d.m22919d().mo22935D("needLoadDB = " + needLoadDB.size());
            C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.d3
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return GroupMsgReadersFragment.m37218n9(this.f33022a, needLoadDB);
                }
            }).execute();
        }
    }

    /* renamed from: S9 */
    public final void m37235S9() {
        this.f36738g.setVisibility(8);
        this.f36737f.m107125i();
        this.f36739h.setVisibility(0);
        this.f36740i.setVisibility(8);
        this.f36741j.m87452b();
    }

    @Subscribe
    public void onFollowStatusUpdate(C37257b event) {
        C9867c3 c9867c3 = this.f32270t;
        if (c9867c3 != null) {
            c9867c3.notifyDataSetChanged();
        }
    }

    /* renamed from: P9 */
    private void m37215P9(String keyword) {
        ArrayList<ContactPersonInfo> arrayList;
        if (!C26117w.m106867s(keyword) && (arrayList = this.f32269s) != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < this.f32269s.size(); i11++) {
                ContactPersonInfo contactPersonInfo = this.f32269s.get(i11);
                if (contactPersonInfo.isSearchResult(keyword)) {
                    arrayList2.add(contactPersonInfo);
                }
            }
            this.f32268r.clear();
            this.f32268r.addAll(arrayList2);
            this.f32270t.notifyDataSetChanged();
            if (arrayList2.isEmpty()) {
                this.f36740i.setVisibility(0);
            } else {
                this.f36740i.setVisibility(8);
            }
        }
    }

    /* renamed from: X9 */
    private void m37217X9(ContactPersonInfo personInfo) {
        startActivity(C24702w.m101055b(getContext(), null, personInfo.getUid()));
    }

    /* renamed from: n9 */
    public static /* synthetic */ Void m37218n9(GroupMsgReadersFragment groupMsgReadersFragment, List list) {
        boolean zContainsKey;
        groupMsgReadersFragment.getClass();
        Map<String, ContactPersonInfo> mapM139880W = C35189c.m139842N(C8104e.m30969l().m30979m()).m139880W(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (mapM139880W != null) {
                zContainsKey = mapM139880W.containsKey(str);
            } else {
                zContainsKey = false;
            }
            if (!zContainsKey) {
                arrayList.add(str);
            } else {
                C24201q.m98625c().m98633i(mapM139880W.get(str));
            }
        }
        if (mapM139880W != null && mapM139880W.size() > 0) {
            groupMsgReadersFragment.m37237V9();
        }
        groupMsgReadersFragment.m37216U9(arrayList);
        return null;
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        m37215P9(keyword);
    }

    /* renamed from: Q9 */
    public final void m37233Q9() {
        MsgReadUsers msgReadUsersM38188k = C10008c0.m38184i().m38188k(this.f32266p);
        if (msgReadUsersM38188k != null && msgReadUsersM38188k.getReadUsers() != null) {
            this.f32275y = msgReadUsersM38188k.getReadUsers();
            if (getContext() instanceof GroupMsgReadersActivity) {
                ((GroupMsgReadersActivity) getContext()).m37200e5(this.f32275y.size());
            }
            if (this.f32275y.isEmpty()) {
                this.f32268r.clear();
                this.f32270t.notifyDataSetChanged();
                this.f36740i.setVisibility(0);
                this.f36738g.setVisibility(8);
                this.f36737f.m107125i();
                this.f36741j.m87452b();
                return;
            }
            m37237V9();
            return;
        }
        m37235S9();
    }

    /* renamed from: R9 */
    public final void m37234R9() {
        MsgReadUsers msgReadUsersM38188k = C10008c0.m38184i().m38188k(this.f32266p);
        if (msgReadUsersM38188k != null && msgReadUsersM38188k.getUnReadUserIds() != null) {
            this.f32276z = msgReadUsersM38188k.getUnReadUserIds();
            if (getContext() instanceof GroupMsgReadersActivity) {
                ((GroupMsgReadersActivity) getContext()).m37201f5(this.f32276z.size());
            }
            if (this.f32276z.isEmpty()) {
                this.f32268r.clear();
                this.f32270t.notifyDataSetChanged();
                this.f36740i.setVisibility(0);
                this.f36738g.setVisibility(8);
                this.f36737f.m107125i();
                this.f36741j.m87452b();
                return;
            }
            m37238W9();
            return;
        }
        m37235S9();
    }

    /* renamed from: V9 */
    public final void m37237V9() {
        getActivity().runOnUiThread(new RunnableC9671e());
    }

    /* renamed from: W9 */
    public final void m37238W9() {
        getActivity().runOnUiThread(new RunnableC9673g());
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24467d0.f
    /* renamed from: c */
    public void mo37239c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100023s5(getActivity(), 65091, personInfo.getPuid(), !add);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f32272v = new C24179l(getActivity());
        this.f32273w = new C24183b(getActivity());
        this.f36736e.setVisibility(8);
        this.f32268r = new ArrayList<>();
        C9867c3 c9867c3 = new C9867c3(getContext(), this.f32268r);
        this.f32270t = c9867c3;
        c9867c3.m100062g(this.f32273w);
        this.f32270t.m100064i(this);
        this.f36737f.setAdapter((BaseAdapter) this.f32270t);
        this.f36737f.setOnItemClickListener(this);
        this.f32271u = C8717g0.m33295m0(this.f32265o);
        this.f36738g.setVisibility(8);
        C0139f c0139f = this.f32271u;
        if (c0139f != null && (c0139f.m696h() <= 1 || !this.f32271u.m689a().isEmpty() || !this.f32271u.m697i().isEmpty())) {
            this.f36737f.mo107119c();
            this.f36737f.setOnRefreshListener(new C9668b());
            this.f36739h.setOnClickListener(new ViewOnClickListenerC9669c());
            if (this.f36742k == null) {
                m41445k9(true);
                this.f36741j.setOnClickListener(new ViewOnClickListenerC9670d());
                m37214O9();
                return;
            }
            return;
        }
        C6518a.m23606k(getContext(), getString(C8207R.string.fail_to_get_group_chat_info)).m23623s();
        this.f36745n.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65091 && resultCode == -1) {
            this.f32270t.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        Bundle arguments = getArguments();
        this.f32265o = arguments.getString("groupId");
        this.f32266p = arguments.getString(RemoteMessageConst.MSGID);
        this.f32267q = arguments.getBoolean("read");
        this.f32269s = arguments.getParcelableArrayList("allData");
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
        if (contactPersonInfo != null) {
            m37217X9(contactPersonInfo);
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    /* renamed from: T9 */
    public void m37236T9() {
    }
}
