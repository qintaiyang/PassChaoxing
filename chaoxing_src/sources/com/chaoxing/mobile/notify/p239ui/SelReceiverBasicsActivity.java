package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.p229ui.SelClazzReceiverActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.NotifyHistory;
import com.chaoxing.mobile.notify.NotifyHistoryAdapter;
import com.chaoxing.mobile.notify.widget.SelReceiverHeader;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.AddGroupMemberActivity;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment;
import com.chaoxing.study.contacts.p267ui.AttentionMemberActivity;
import com.chaoxing.study.contacts.p267ui.MyAttentionMember2OneFragment;
import com.chaoxing.study.contacts.p267ui.PersonGroupFragment;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import hk.C33653b;
import hk.C33665n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.message.MessageService;
import p1063wv.C41243d;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelReceiverBasicsActivity extends BaseActivity implements View.OnClickListener, NotifyHistoryAdapter.InterfaceC19017d {

    /* renamed from: o */
    public static final int f71469o = 1;

    /* renamed from: p */
    public static final int f71470p = 2;

    /* renamed from: q */
    public static final int f71471q = 3;

    /* renamed from: r */
    public static final int f71472r = 4;

    /* renamed from: s */
    public static final int f71473s = 5;

    /* renamed from: t */
    public static final int f71474t = 6;

    /* renamed from: u */
    public static final int f71475u = 7;

    /* renamed from: v */
    public static final int f71476v = 8;

    /* renamed from: w */
    public static final int f71477w = 9;

    /* renamed from: x */
    public static final int f71478x = 10;

    /* renamed from: b */
    public String[] f71480b;

    /* renamed from: c */
    public SwipeListView f71481c;

    /* renamed from: d */
    public ArrayList f71482d;

    /* renamed from: e */
    public NotifyHistoryAdapter f71483e;

    /* renamed from: f */
    public C33653b f71484f;

    /* renamed from: g */
    public SelReceiverHeader f71485g;

    /* renamed from: h */
    public SearchBar f71486h;

    /* renamed from: j */
    public String f71488j;

    /* renamed from: k */
    public boolean f71489k;

    /* renamed from: a */
    public int f71479a = 0;

    /* renamed from: i */
    public Handler f71487i = new Handler();

    /* renamed from: l */
    public boolean f71490l = false;

    /* renamed from: m */
    public boolean f71491m = false;

    /* renamed from: n */
    public SelPersonInfo f71492n = new SelPersonInfo();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverBasicsActivity$a */
    public class ViewOnClickListenerC19499a implements View.OnClickListener {
        public ViewOnClickListenerC19499a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelReceiverBasicsActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverBasicsActivity$b */
    public class C19500b implements SelReceiverHeader.InterfaceC19681d {
        public C19500b() {
        }

        @Override // com.chaoxing.mobile.notify.widget.SelReceiverHeader.InterfaceC19681d
        /* renamed from: a */
        public void mo76916a(String s11) {
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_contents_myGroup), s11)) {
                SelReceiverBasicsActivity.this.m76941v5();
                return;
            }
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_OrganizationContacts), s11)) {
                SelReceiverBasicsActivity.this.m76939t5();
                return;
            }
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_MyContacts), s11)) {
                SelReceiverBasicsActivity.this.m76920C5();
                return;
            }
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_myclass), s11)) {
                SelReceiverBasicsActivity.this.m76938s5();
                return;
            }
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_MyFriends), s11)) {
                return;
            }
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_contents_myChat), s11)) {
                SelReceiverBasicsActivity.this.m76940u5();
                return;
            }
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_message_my_Persongroup), s11)) {
                SelReceiverBasicsActivity.this.m76945z5();
                return;
            }
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_message_my_attention), s11)) {
                SelReceiverBasicsActivity.this.m76944y5();
                return;
            }
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_message_attention_my), s11)) {
                SelReceiverBasicsActivity.this.m76937q5();
                return;
            }
            if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), s11)) {
                SelReceiverBasicsActivity.this.m76943x5();
            } else if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_contents_myCourse), s11)) {
                SelReceiverBasicsActivity.this.m76942w5();
            } else if (C26117w.m106852d(SelReceiverBasicsActivity.this.getString(C8207R.string.pcenter_message_root_contacts), s11)) {
                SelReceiverBasicsActivity.this.m76919A5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverBasicsActivity$c */
    public class C19501c implements InterfaceC40499d<Boolean> {
        public C19501c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            SelReceiverBasicsActivity.this.f71483e.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverBasicsActivity$d */
    public class C19502d implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ int f71496a;

        public C19502d(final int val$notifyType) {
            this.f71496a = val$notifyType;
        }

        /* renamed from: a */
        public Boolean m76947a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NotifyHistory> listM136022d = SelReceiverBasicsActivity.this.f71484f.m136022d(AccountManager.m97946E().m97969F().getUid(), this.f71496a);
            ArrayList arrayList = new ArrayList();
            List arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < listM136022d.size() - 1; i11++) {
                int i12 = 0;
                while (i12 < (listM136022d.size() - 1) - i11) {
                    NotifyHistory notifyHistory = listM136022d.get(i12);
                    int i13 = i12 + 1;
                    NotifyHistory notifyHistory2 = listM136022d.get(i13);
                    if (notifyHistory.getUpdateTime() < notifyHistory2.getUpdateTime()) {
                        listM136022d.set(i12, notifyHistory2);
                        listM136022d.set(i13, notifyHistory);
                    }
                    i12 = i13;
                }
            }
            for (int i14 = 0; i14 < listM136022d.size(); i14++) {
                NotifyHistory notifyHistory3 = listM136022d.get(i14);
                if (notifyHistory3.getTop() == 1) {
                    arrayList.add(notifyHistory3);
                } else {
                    arrayList2.add(notifyHistory3);
                }
            }
            if (arrayList.size() > 0) {
                SelReceiverBasicsActivity.this.f71482d.add(SelReceiverBasicsActivity.this.getString(C8207R.string.message_commonly_used));
                SelReceiverBasicsActivity.this.f71482d.addAll(arrayList);
            }
            if (arrayList2.size() > 30) {
                arrayList2 = arrayList2.subList(0, 30);
            }
            if (arrayList2.size() > 0) {
                SelReceiverBasicsActivity.this.f71482d.add(SelReceiverBasicsActivity.this.getString(C8207R.string.mine_recentread));
                SelReceiverBasicsActivity.this.f71482d.addAll(arrayList2);
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM76947a = m76947a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM76947a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverBasicsActivity$e */
    public class C19503e implements AdapterView.OnItemClickListener {
        public C19503e() {
        }

        public /* synthetic */ C19503e(SelReceiverBasicsActivity selReceiverBasicsActivity, ViewOnClickListenerC19499a viewOnClickListenerC19499a) {
            this();
        }

        /* renamed from: a */
        public final void m76948a(NotifyHistory history) {
            if (history == null) {
                return;
            }
            int targetType = history.getTargetType();
            if (targetType == 2) {
                String json = history.getJson();
                if (C26117w.m106867s(json)) {
                    return;
                }
                Group group = (Group) C41243d.m166798a().m107935r(json, Group.class);
                Iterator<Group> it = SelReceiverBasicsActivity.this.f71492n.list_group.iterator();
                while (it.hasNext()) {
                    if (it.next().getId().equals(group.getId())) {
                        return;
                    }
                }
                SelReceiverBasicsActivity.this.f71492n.addItem(group);
                return;
            }
            if (targetType == 1) {
                String json2 = history.getJson();
                if (C26117w.m106867s(json2)) {
                    return;
                }
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) C41243d.m166798a().m107935r(json2, ContactPersonInfo.class);
                Iterator<ContactPersonInfo> it2 = SelReceiverBasicsActivity.this.f71492n.list_person.iterator();
                while (it2.hasNext()) {
                    if (contactPersonInfo.equals(it2.next())) {
                        return;
                    }
                }
                SelReceiverBasicsActivity.this.f71492n.addItem(contactPersonInfo);
                return;
            }
            if (targetType == 3) {
                String json3 = history.getJson();
                if (C26117w.m106867s(json3)) {
                    return;
                }
                ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) C41243d.m166798a().m107935r(json3, ContactsDepartmentInfo.class);
                Iterator<ContactsDepartmentInfo> it3 = SelReceiverBasicsActivity.this.f71492n.list_dept.iterator();
                while (it3.hasNext()) {
                    if (it3.next().getId().equals(contactsDepartmentInfo.getId())) {
                        return;
                    }
                }
                SelReceiverBasicsActivity.this.f71492n.addItem(contactsDepartmentInfo);
                return;
            }
            if (targetType == 6) {
                String json4 = history.getJson();
                if (C26117w.m106867s(json4)) {
                    return;
                }
                AttChatGroup attChatGroup = (AttChatGroup) C41243d.m166798a().m107935r(json4, AttChatGroup.class);
                Iterator<AttChatGroup> it4 = SelReceiverBasicsActivity.this.f71492n.list_chat_group.iterator();
                while (it4.hasNext()) {
                    if (it4.next().getGroupId().equals(attChatGroup.getGroupId())) {
                        return;
                    }
                }
                SelReceiverBasicsActivity.this.f71492n.addItem(attChatGroup);
                return;
            }
            if (targetType != 4) {
                if (targetType != 7 || C26117w.m106867s(history.getJson())) {
                    return;
                }
                Iterator<NotifyHistory> it5 = history.getListReceverGroup().iterator();
                while (it5.hasNext()) {
                    m76948a(it5.next());
                }
                return;
            }
            String json5 = history.getJson();
            if (C26117w.m106867s(json5)) {
                return;
            }
            Clazz clazz = (Clazz) C41243d.m166798a().m107935r(json5, Clazz.class);
            Iterator<Clazz> it6 = SelReceiverBasicsActivity.this.f71492n.list_clazz.iterator();
            while (it6.hasNext()) {
                if (it6.next().courseid.equals(clazz.courseid)) {
                    C6518a.m23606k(SelReceiverBasicsActivity.this, "已添加过").m23623s();
                    return;
                }
            }
            SelReceiverBasicsActivity.this.f71492n.addItem(clazz);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long l11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            Object itemAtPosition = adapterView.getItemAtPosition(i11);
            if (itemAtPosition instanceof NotifyHistory) {
                m76948a((NotifyHistory) itemAtPosition);
                SelReceiverBasicsActivity.this.finish();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m76919A5() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f71492n.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71492n.getDepartmentList(false));
        bundle.putBoolean("onlyChoicePerson", false);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("functionalDept", 1);
        if (AccountManager.m97946E().m97969F().getFid().equals(C10882d.f36811a)) {
            bundle.putInt("fromType", 0);
        } else {
            bundle.putInt("fromType", 0);
        }
        C8107h.m31048c(this, AllContactNewFragment.class, bundle, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m76920C5() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f71492n.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71492n.getDepartmentList(false));
        bundle.putBoolean("onlyChoicePerson", false);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        intent.putExtras(bundle);
        startActivityForResult(intent, 4);
    }

    /* renamed from: E5 */
    private void m76921E5() {
        C40496a.m164886b().mo31222a(new C19502d(!MessageService.MSG_DB_COMPLETE.equals(this.f71488j) ? 1 : 0)).mo31205b(new C19501c());
    }

    private void injectViews() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        button.setVisibility(0);
        button.setOnClickListener(new ViewOnClickListenerC19499a());
        textView.setText(getString(C8207R.string.pcenter_contents_selBasice));
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.lvHistory);
        this.f71481c = swipeListView;
        swipeListView.m107217F(SwipeListView.f100641V0);
        SelReceiverHeader selReceiverHeader = new SelReceiverHeader(this);
        this.f71485g = selReceiverHeader;
        selReceiverHeader.setData2(this.f71480b);
        this.f71485g.setOnHeaderClickListener(new C19500b());
        if (this.f71491m) {
            this.f71486h.setOnClickListener(this);
            this.f71481c.addHeaderView(this.f71486h);
        }
        this.f71481c.addHeaderView(this.f71485g);
        this.f71482d = new ArrayList();
        NotifyHistoryAdapter notifyHistoryAdapter = new NotifyHistoryAdapter(this, this.f71482d, this);
        this.f71483e = notifyHistoryAdapter;
        this.f71481c.setAdapter((BaseAdapter) notifyHistoryAdapter);
        this.f71481c.setOnItemClickListener(new C19503e(this, null));
        if (this.f71490l) {
            m76921E5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m76937q5() {
        Intent intent = new Intent(this, (Class<?>) AttentionMemberActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra("choiceModel", true);
        intent.putExtra("isfollower", 0);
        ArrayList<ContactPersonInfo> personList = this.f71492n.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        intent.putParcelableArrayListExtra("selectedItems", personList);
        startActivityForResult(intent, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m76938s5() {
        Intent intent = new Intent(this, (Class<?>) SelClazzReceiverActivity.class);
        intent.putExtra("selectedClazzItems", this.f71492n.list_clazz);
        intent.putParcelableArrayListExtra("selectedItems", this.f71492n.getPersonList(0));
        startActivityForResult(intent, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m76939t5() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f71492n.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71492n.getDepartmentList(true));
        bundle.putBoolean("onlyChoicePerson", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m76940u5() {
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra("choiceModel", true);
        intent.putExtra("onlyChoicePerson", false);
        intent.putParcelableArrayListExtra("selectedPersonItems", this.f71492n.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        startActivityForResult(intent, 7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m76941v5() {
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f71492n.list_group);
        intent.putParcelableArrayListExtra("selectedItems", this.f71492n.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m76942w5() {
        Intent intent = new Intent(this, (Class<?>) SelMyCoursesActivity.class);
        intent.putExtra("selectedClazzItems", this.f71492n.list_clazz);
        intent.putParcelableArrayListExtra("selectedItems", this.f71492n.getPersonList(0));
        startActivityForResult(intent, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m76943x5() {
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f71492n.list_group);
        intent.putParcelableArrayListExtra("selectedItems", this.f71492n.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m76944y5() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36822F);
        bundle.putBoolean("choiceModel", true);
        bundle.putInt("isfollower", 1);
        bundle.putInt("checkAll", 1);
        ArrayList<ContactPersonInfo> personList = this.f71492n.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        bundle.putParcelableArrayList("selectedItems", personList);
        C8107h.m31048c(this, MyAttentionMember2OneFragment.class, bundle, 9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m76945z5() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36822F);
        bundle.putBoolean("isAddMember", true);
        bundle.putBoolean("showSearchHeader", true);
        ArrayList<ContactPersonInfo> personList = this.f71492n.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        bundle.putParcelableArrayList("selectedItems", personList);
        C8107h.m31048c(this, PersonGroupFragment.class, bundle, 8);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(C33665n.f128666z, this.f71492n);
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.chaoxing.mobile.notify.NotifyHistoryAdapter.InterfaceC19017d
    /* renamed from: g2 */
    public void mo74801g2(NotifyHistory history) {
        this.f71481c.m107220N();
        this.f71484f.m136025g(history);
        this.f71482d.clear();
        m76921E5();
    }

    @Override // com.chaoxing.mobile.notify.NotifyHistoryAdapter.InterfaceC19017d
    /* renamed from: i4 */
    public void mo74802i4(NotifyHistory notifyHistory) {
        this.f71481c.m107220N();
        this.f71482d.clear();
        m76921E5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        int size;
        int size2;
        int size3;
        int size4;
        super.onActivityResult(requestCode, resultCode, data);
        int size5 = 0;
        if (requestCode == 2 && data != null && resultCode == -1) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra != null || parcelableArrayListExtra2 != null) {
                if (parcelableArrayListExtra != null) {
                    this.f71492n.setPersonList(parcelableArrayListExtra, 0);
                    size5 = parcelableArrayListExtra.size();
                }
                if (parcelableArrayListExtra2 != null) {
                    this.f71492n.setDepartmentInfoList(parcelableArrayListExtra2, true);
                    size5 += parcelableArrayListExtra2.size();
                }
                if (size5 != 0) {
                    finish();
                    return;
                } else {
                    this.f71485g.m77575e();
                    return;
                }
            }
            return;
        }
        if (requestCode == 4 && data != null && resultCode == -1) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra3 == null) {
                parcelableArrayListExtra3 = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra3 != null || parcelableArrayListExtra4 != null) {
                if (parcelableArrayListExtra3 != null) {
                    this.f71492n.setPersonList(parcelableArrayListExtra3, 0);
                    size4 = parcelableArrayListExtra3.size();
                } else {
                    size4 = 0;
                }
                if (parcelableArrayListExtra4 != null) {
                    this.f71492n.setDepartmentInfoList(parcelableArrayListExtra4, false);
                    size4 += parcelableArrayListExtra4.size();
                }
                if (size4 != 0) {
                    finish();
                    return;
                } else {
                    this.f71485g.m77575e();
                    return;
                }
            }
            return;
        }
        if (requestCode == 1 && data != null && resultCode == -1) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra5 == null) {
                parcelableArrayListExtra5 = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (parcelableArrayListExtra6 != null) {
                this.f71492n.list_group.clear();
                this.f71492n.list_group.addAll(parcelableArrayListExtra6);
                size3 = parcelableArrayListExtra6.size();
            } else {
                size3 = 0;
            }
            if (parcelableArrayListExtra5 != null) {
                this.f71492n.setPersonList(parcelableArrayListExtra5, 0);
                size3 += parcelableArrayListExtra5.size();
            }
            if (size3 != 0) {
                finish();
                return;
            } else {
                this.f71485g.m77575e();
                return;
            }
        }
        if (requestCode == 3 && data != null) {
            ArrayList parcelableArrayListExtra7 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra8 = data.getParcelableArrayListExtra("selectedClazzItems");
            if (parcelableArrayListExtra8 != null) {
                this.f71492n.list_clazz.clear();
                this.f71492n.list_clazz.addAll(parcelableArrayListExtra8);
                size2 = parcelableArrayListExtra8.size();
            } else {
                size2 = 0;
            }
            if (parcelableArrayListExtra7 != null) {
                this.f71492n.setPersonList(parcelableArrayListExtra7, 0);
                size2 += parcelableArrayListExtra7.size();
            }
            if (size2 != 0) {
                finish();
                return;
            } else {
                this.f71485g.m77575e();
                return;
            }
        }
        if (requestCode == 5 && data != null) {
            ArrayList parcelableArrayListExtra9 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra9 != null) {
                this.f71492n.setPersonList(parcelableArrayListExtra9, 0);
                size5 = parcelableArrayListExtra9.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71485g.m77575e();
                return;
            }
        }
        if (requestCode == 6 && data != null && resultCode == -1) {
            ArrayList parcelableArrayListExtra10 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra11 = data.getParcelableArrayListExtra("selectedDeptItems");
            ArrayList parcelableArrayListExtra12 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (parcelableArrayListExtra10 != null || parcelableArrayListExtra12 != null) {
                if (parcelableArrayListExtra10 != null) {
                    this.f71492n.setPersonList(parcelableArrayListExtra10, 0);
                    size = parcelableArrayListExtra10.size();
                } else {
                    size = 0;
                }
                if (parcelableArrayListExtra11 != null) {
                    this.f71492n.setDepartmentInfoList(parcelableArrayListExtra11, false);
                    size += parcelableArrayListExtra11.size();
                }
                if (parcelableArrayListExtra12 != null) {
                    this.f71492n.list_group.clear();
                    this.f71492n.list_group.addAll(parcelableArrayListExtra12);
                    size += parcelableArrayListExtra12.size();
                }
                if (size != 0) {
                    finish();
                    return;
                } else {
                    this.f71485g.m77575e();
                    return;
                }
            }
            return;
        }
        if (requestCode == 7 && resultCode == -1 && data != null) {
            ArrayList parcelableArrayListExtra13 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra14 = data.getParcelableArrayListExtra("selectedPersonItems");
            if (parcelableArrayListExtra14 != null && parcelableArrayListExtra14.size() > 0) {
                this.f71492n.setPersonList(parcelableArrayListExtra14, 0);
                size5 = parcelableArrayListExtra14.size();
            }
            if (parcelableArrayListExtra13 != null && parcelableArrayListExtra13.size() > 0) {
                size5 = parcelableArrayListExtra13.size();
                Iterator it = parcelableArrayListExtra13.iterator();
                while (it.hasNext()) {
                    ConversationInfo conversationInfo = (ConversationInfo) it.next();
                    AttChatGroup attChatGroup = new AttChatGroup();
                    if (conversationInfo.getId() != null && conversationInfo.getId().length() != 0) {
                        attChatGroup.setGroupId(conversationInfo.getId());
                    }
                    if (conversationInfo.getTitle() != null && conversationInfo.getTitle().length() != 0) {
                        attChatGroup.setGroupName(conversationInfo.getTitle());
                    }
                    if (conversationInfo.getListPic() != null && !conversationInfo.getListPic().isEmpty()) {
                        attChatGroup.setListPic(new ArrayList<>(conversationInfo.getListPic()));
                    }
                    this.f71492n.addItem(attChatGroup);
                }
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71485g.m77575e();
                return;
            }
        }
        if (requestCode == 8 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            if (arrayListM156580b != null) {
                this.f71492n.setPersonList(arrayListM156580b, 0);
                size5 = arrayListM156580b.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71485g.m77575e();
                return;
            }
        }
        if (requestCode == 9 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b2 = C38006a.m156580b(true);
            if (arrayListM156580b2 != null) {
                this.f71492n.setPersonList(arrayListM156580b2, 0);
                size5 = arrayListM156580b2.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71485g.m77575e();
                return;
            }
        }
        if (requestCode == 10 && data != null) {
            ArrayList parcelableArrayListExtra15 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra15 != null) {
                this.f71492n.setPersonList(parcelableArrayListExtra15, 0);
                size5 = parcelableArrayListExtra15.size();
            }
            if (size5 != 0) {
                finish();
            } else {
                this.f71485g.m77575e();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f71486h) {
            Intent intent = new Intent(this, (Class<?>) SearchReceiverActivity.class);
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            ArrayList<ContactPersonInfo> personList = this.f71492n.getPersonList(0);
            extras.putInt("selCount", personList.size());
            C38006a.m156581c(personList);
            extras.putInt(C10883e.f36843a, C10883e.f36825I);
            extras.putBoolean("showContacts", true);
            extras.putBoolean("choiceModel", true);
            extras.putInt("fromNotice", 1);
            extras.putBoolean("isManagerGroup", this.f71489k);
            intent.putExtras(extras);
            intent.putParcelableArrayListExtra("selectedGroupItems", this.f71492n.list_group);
            intent.putParcelableArrayListExtra("selectedDeptItems", this.f71492n.list_dept);
            startActivityForResult(intent, 6);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_sel_receiver);
        Parcelable parcelableExtra = getIntent().getParcelableExtra(C33665n.f128666z);
        if (parcelableExtra != null) {
            this.f71492n = (SelPersonInfo) parcelableExtra;
        }
        this.f71486h = (SearchBar) getLayoutInflater().inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f71479a = getIntent().getIntExtra("mFrom", 0);
        this.f71488j = C22775j0.m91367f(getBaseContext(), "sendCandidate_xr", "0");
        if (this.f71479a == 0) {
            this.f71480b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_contents_myCourse), getString(C8207R.string.pcenter_contents_myGroup), getString(C8207R.string.pcenter_contents_myChat)};
        }
        this.f71484f = new C33653b(this);
        injectViews();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
