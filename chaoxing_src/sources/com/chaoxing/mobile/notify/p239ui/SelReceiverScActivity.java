package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.os.Bundle;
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
import com.chaoxing.study.contacts.C24169d;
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
import p693js.C35187a;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelReceiverScActivity extends BaseActivity implements View.OnClickListener, NotifyHistoryAdapter.InterfaceC19017d {

    /* renamed from: m */
    public static final int f71586m = 1;

    /* renamed from: n */
    public static final int f71587n = 2;

    /* renamed from: o */
    public static final int f71588o = 3;

    /* renamed from: p */
    public static final int f71589p = 4;

    /* renamed from: q */
    public static final int f71590q = 5;

    /* renamed from: r */
    public static final int f71591r = 6;

    /* renamed from: s */
    public static final int f71592s = 7;

    /* renamed from: t */
    public static final int f71593t = 8;

    /* renamed from: u */
    public static final int f71594u = 9;

    /* renamed from: v */
    public static final int f71595v = 10;

    /* renamed from: a */
    public int f71596a;

    /* renamed from: b */
    public String[] f71597b;

    /* renamed from: c */
    public SwipeListView f71598c;

    /* renamed from: d */
    public ArrayList f71599d;

    /* renamed from: e */
    public NotifyHistoryAdapter f71600e;

    /* renamed from: f */
    public C33653b f71601f;

    /* renamed from: g */
    public SelReceiverHeader f71602g;

    /* renamed from: h */
    public SearchBar f71603h;

    /* renamed from: i */
    public String f71604i;

    /* renamed from: j */
    public String f71605j;

    /* renamed from: k */
    public boolean f71606k;

    /* renamed from: l */
    public SelPersonInfo f71607l = new SelPersonInfo();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverScActivity$a */
    public class ViewOnClickListenerC19516a implements View.OnClickListener {
        public ViewOnClickListenerC19516a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelReceiverScActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverScActivity$b */
    public class C19517b implements SelReceiverHeader.InterfaceC19681d {
        public C19517b() {
        }

        @Override // com.chaoxing.mobile.notify.widget.SelReceiverHeader.InterfaceC19681d
        /* renamed from: a */
        public void mo76916a(String s11) {
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), s11)) {
                SelReceiverScActivity.this.m77025w5();
                return;
            }
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_OrganizationContacts), s11)) {
                SelReceiverScActivity.this.m77023u5();
                return;
            }
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_MyContacts), s11)) {
                SelReceiverScActivity.this.m77003E5();
                return;
            }
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_myclass), s11)) {
                SelReceiverScActivity.this.m77022t5();
                return;
            }
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_MyFriends), s11)) {
                return;
            }
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat), s11)) {
                SelReceiverScActivity.this.m77024v5();
                return;
            }
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_my_Persongroup), s11)) {
                SelReceiverScActivity.this.m77001A5();
                return;
            }
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_my_attention), s11)) {
                SelReceiverScActivity.this.m77028z5();
                return;
            }
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_attention_my), s11)) {
                SelReceiverScActivity.this.m77021s5();
                return;
            }
            if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), s11)) {
                SelReceiverScActivity.this.m77027y5();
            } else if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_myclass_gl), s11)) {
                SelReceiverScActivity.this.m77026x5();
            } else if (C26117w.m106852d(SelReceiverScActivity.this.getString(C8207R.string.pcenter_message_root_contacts), s11)) {
                SelReceiverScActivity.this.m77002C5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverScActivity$c */
    public class C19518c implements InterfaceC40499d<Boolean> {
        public C19518c() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            SelReceiverScActivity.this.f71600e.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverScActivity$d */
    public class C19519d implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ int f71611a;

        public C19519d(final int val$notifyType) {
            this.f71611a = val$notifyType;
        }

        /* renamed from: a */
        public Boolean m77030a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NotifyHistory> listM136022d = SelReceiverScActivity.this.f71601f.m136022d(AccountManager.m97946E().m97969F().getUid(), this.f71611a);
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
                SelReceiverScActivity.this.f71599d.add(SelReceiverScActivity.this.getString(C8207R.string.message_commonly_used));
                SelReceiverScActivity.this.f71599d.addAll(arrayList);
            }
            if (arrayList2.size() > 30) {
                arrayList2 = arrayList2.subList(0, 30);
            }
            if (arrayList2.size() > 0) {
                SelReceiverScActivity.this.f71599d.add(SelReceiverScActivity.this.getString(C8207R.string.mine_recentread));
                SelReceiverScActivity.this.f71599d.addAll(arrayList2);
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM77030a = m77030a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM77030a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverScActivity$e */
    public class C19520e implements AdapterView.OnItemClickListener {
        public C19520e() {
        }

        public /* synthetic */ C19520e(SelReceiverScActivity selReceiverScActivity, ViewOnClickListenerC19516a viewOnClickListenerC19516a) {
            this();
        }

        /* renamed from: a */
        public final void m77031a(NotifyHistory history) {
            if (history == null) {
                return;
            }
            int targetType = history.getTargetType();
            if (targetType == 2) {
                String json = history.getJson();
                if (!C26117w.m106867s(json)) {
                    Group group = (Group) C41243d.m166798a().m107935r(json, Group.class);
                    Iterator<Group> it = SelReceiverScActivity.this.f71607l.list_group.iterator();
                    while (it.hasNext()) {
                        if (it.next().getId().equals(group.getId())) {
                            C6518a.m23606k(SelReceiverScActivity.this, "已添加过").m23623s();
                            return;
                        }
                    }
                    SelReceiverScActivity.this.f71607l.addItem(group);
                }
            } else if (targetType == 1) {
                String json2 = history.getJson();
                if (!C26117w.m106867s(json2)) {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) C41243d.m166798a().m107935r(json2, ContactPersonInfo.class);
                    Iterator<ContactPersonInfo> it2 = SelReceiverScActivity.this.f71607l.list_person.iterator();
                    while (it2.hasNext()) {
                        if (contactPersonInfo.equals(it2.next())) {
                            C6518a.m23606k(SelReceiverScActivity.this, "已添加过").m23623s();
                            return;
                        }
                    }
                    SelReceiverScActivity.this.f71607l.addItem(contactPersonInfo);
                }
            } else if (targetType == 3) {
                String json3 = history.getJson();
                if (!C26117w.m106867s(json3)) {
                    ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) C41243d.m166798a().m107935r(json3, ContactsDepartmentInfo.class);
                    ContactsDepartmentInfo contactsDepartmentInfoM139821q = C35187a.m139803v(SelReceiverScActivity.this).m139821q(contactsDepartmentInfo.getId());
                    Iterator<ContactsDepartmentInfo> it3 = SelReceiverScActivity.this.f71607l.list_dept.iterator();
                    while (it3.hasNext()) {
                        if (it3.next().getId().equals(contactsDepartmentInfo.getId())) {
                            C6518a.m23606k(SelReceiverScActivity.this, "已添加过").m23623s();
                            return;
                        }
                    }
                    if (contactsDepartmentInfoM139821q == null) {
                        SelReceiverScActivity.this.f71601f.m136020b(history.getPuid(), history.getId(), history.getUuid(), history.getSourceType());
                        C6518a.m23606k(SelReceiverScActivity.this, "部门已被删除").m23623s();
                        SelReceiverScActivity.this.f71599d.clear();
                        SelReceiverScActivity.this.m77004F5();
                        return;
                    }
                    SelReceiverScActivity.this.f71607l.addItem(contactsDepartmentInfo);
                }
            } else if (targetType == 6) {
                String json4 = history.getJson();
                if (!C26117w.m106867s(json4)) {
                    AttChatGroup attChatGroup = (AttChatGroup) C41243d.m166798a().m107935r(json4, AttChatGroup.class);
                    Iterator<AttChatGroup> it4 = SelReceiverScActivity.this.f71607l.list_chat_group.iterator();
                    while (it4.hasNext()) {
                        if (it4.next().getGroupId().equals(attChatGroup.getGroupId())) {
                            C6518a.m23606k(SelReceiverScActivity.this, "已添加过").m23623s();
                            return;
                        }
                    }
                    SelReceiverScActivity.this.f71607l.addItem(attChatGroup);
                }
            } else if (targetType == 4) {
                String json5 = history.getJson();
                if (!C26117w.m106867s(json5)) {
                    Clazz clazz = (Clazz) C41243d.m166798a().m107935r(json5, Clazz.class);
                    Iterator<Clazz> it5 = SelReceiverScActivity.this.f71607l.list_clazz.iterator();
                    while (it5.hasNext()) {
                        if (it5.next().courseid.equals(clazz.courseid)) {
                            C6518a.m23606k(SelReceiverScActivity.this, "已添加过").m23623s();
                            return;
                        }
                    }
                    SelReceiverScActivity.this.f71607l.addItem(clazz);
                }
            } else if (targetType == 7 && !C26117w.m106867s(history.getJson())) {
                Iterator<NotifyHistory> it6 = history.getListReceverGroup().iterator();
                while (it6.hasNext()) {
                    m77031a(it6.next());
                }
            }
            SelReceiverScActivity.this.finish();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long l11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            Object itemAtPosition = adapterView.getItemAtPosition(i11);
            if (itemAtPosition instanceof NotifyHistory) {
                m77031a((NotifyHistory) itemAtPosition);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m77001A5() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36822F);
        bundle.putBoolean("isAddMember", true);
        bundle.putBoolean("showSearchHeader", true);
        ArrayList<ContactPersonInfo> personList = this.f71607l.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        bundle.putParcelableArrayList("selectedItems", personList);
        C8107h.m31048c(this, PersonGroupFragment.class, bundle, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m77002C5() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f71607l.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71607l.getDepartmentList(false));
        if (this.f71596a == C10883e.f36870n0) {
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putInt("functionalDept", 0);
        } else {
            bundle.putBoolean("onlyChoicePerson", false);
            bundle.putInt("functionalDept", 1);
        }
        bundle.putInt("fromNotice", 1);
        if (AccountManager.m97946E().m97969F().getFid().equals(C10882d.f36811a)) {
            bundle.putInt("fromType", 0);
        } else {
            bundle.putInt("fromType", 0);
        }
        C8107h.m31048c(this, AllContactNewFragment.class, bundle, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m77003E5() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f71607l.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71607l.getDepartmentList(false));
        bundle.putBoolean("onlyChoicePerson", false);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        intent.putExtras(bundle);
        startActivityForResult(intent, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F5 */
    public void m77004F5() {
        C40496a.m164886b().mo31222a(new C19519d(!MessageService.MSG_DB_COMPLETE.equals(this.f71605j) ? 1 : 0)).mo31205b(new C19518c());
    }

    private void injectViews() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        button.setVisibility(0);
        button.setOnClickListener(new ViewOnClickListenerC19516a());
        textView.setText(getString(C8207R.string.pcenter_contents_selectReceiver));
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.lvHistory);
        this.f71598c = swipeListView;
        swipeListView.m107217F(SwipeListView.f100641V0);
        SelReceiverHeader selReceiverHeader = new SelReceiverHeader(this);
        this.f71602g = selReceiverHeader;
        selReceiverHeader.setData(this.f71597b);
        this.f71602g.setOnHeaderClickListener(new C19517b());
        this.f71603h.setOnClickListener(this);
        this.f71598c.addHeaderView(this.f71603h);
        this.f71598c.addHeaderView(this.f71602g);
        this.f71599d = new ArrayList();
        NotifyHistoryAdapter notifyHistoryAdapter = new NotifyHistoryAdapter(this, this.f71599d, this);
        this.f71600e = notifyHistoryAdapter;
        this.f71598c.setAdapter((BaseAdapter) notifyHistoryAdapter);
        this.f71598c.setOnItemClickListener(new C19520e(this, null));
        if (this.f71596a != C10883e.f36870n0) {
            m77004F5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m77021s5() {
        Intent intent = new Intent(this, (Class<?>) AttentionMemberActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra("choiceModel", true);
        intent.putExtra("isfollower", 0);
        ArrayList<ContactPersonInfo> personList = this.f71607l.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        intent.putParcelableArrayListExtra("selectedItems", personList);
        startActivityForResult(intent, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m77022t5() {
        Intent intent = new Intent(this, (Class<?>) SelClazzReceiverActivity.class);
        intent.putExtra("selectedClazzItems", this.f71607l.list_clazz);
        intent.putParcelableArrayListExtra("selectedItems", this.f71607l.getPersonList(0));
        startActivityForResult(intent, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m77023u5() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f71607l.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71607l.getDepartmentList(true));
        bundle.putBoolean("onlyChoicePerson", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m77024v5() {
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsActivity.class);
        ArrayList arrayList = new ArrayList();
        Iterator<AttChatGroup> it = this.f71607l.list_chat_group.iterator();
        while (it.hasNext()) {
            AttChatGroup next = it.next();
            ConversationInfo conversationInfo = new ConversationInfo();
            conversationInfo.setId(next.getGroupId());
            conversationInfo.setTitle(next.getGroupName());
            conversationInfo.setType(2);
            arrayList.add(conversationInfo);
        }
        intent.putExtra("choiceModel", true);
        if (this.f71596a == C10883e.f36870n0) {
            intent.putExtra("onlyChoicePerson", true);
        } else {
            intent.putExtra("onlyChoicePerson", false);
        }
        intent.putExtra("showSelectAll", true);
        intent.putExtra("selectedItems", arrayList);
        intent.putParcelableArrayListExtra("selectedPersonItems", this.f71607l.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        startActivityForResult(intent, 7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m77025w5() {
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f71607l.list_group);
        intent.putParcelableArrayListExtra("selectedItems", this.f71607l.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra(C10883e.f36845b, this.f71596a);
        startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m77026x5() {
        Intent intent = new Intent(this, (Class<?>) SelMyCoursesActivity.class);
        intent.putExtra("selectedClazzItems", this.f71607l.list_clazz);
        intent.putParcelableArrayListExtra("selectedItems", this.f71607l.getPersonList(0));
        startActivityForResult(intent, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m77027y5() {
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f71607l.list_group);
        intent.putParcelableArrayListExtra("selectedItems", this.f71607l.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra(C10883e.f36845b, this.f71596a);
        startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m77028z5() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36822F);
        bundle.putBoolean("choiceModel", true);
        bundle.putInt("isfollower", 1);
        bundle.putInt("checkAll", 1);
        ArrayList<ContactPersonInfo> personList = this.f71607l.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        bundle.putParcelableArrayList("selectedItems", personList);
        C8107h.m31048c(this, MyAttentionMember2OneFragment.class, bundle, 9);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(C33665n.f128625A, this.f71607l);
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.chaoxing.mobile.notify.NotifyHistoryAdapter.InterfaceC19017d
    /* renamed from: g2 */
    public void mo74801g2(NotifyHistory history) {
        this.f71598c.m107220N();
        this.f71601f.m136025g(history);
        this.f71599d.clear();
        m77004F5();
    }

    @Override // com.chaoxing.mobile.notify.NotifyHistoryAdapter.InterfaceC19017d
    /* renamed from: i4 */
    public void mo74802i4(NotifyHistory notifyHistory) {
        this.f71598c.m107220N();
        this.f71601f.m136020b(notifyHistory.getPuid(), notifyHistory.getId(), notifyHistory.getUuid(), notifyHistory.getSourceType());
        this.f71599d.clear();
        m77004F5();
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
                    this.f71607l.setPersonList(parcelableArrayListExtra, 0);
                    size5 = parcelableArrayListExtra.size();
                }
                if (parcelableArrayListExtra2 != null) {
                    this.f71607l.setDepartmentInfoList(parcelableArrayListExtra2, true);
                    size5 += parcelableArrayListExtra2.size();
                }
                if (size5 != 0) {
                    finish();
                    return;
                } else {
                    this.f71602g.m77575e();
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
                    this.f71607l.setPersonList(parcelableArrayListExtra3, 0);
                    size4 = parcelableArrayListExtra3.size();
                } else {
                    size4 = 0;
                }
                if (parcelableArrayListExtra4 != null) {
                    this.f71607l.setDepartmentInfoList(parcelableArrayListExtra4, false);
                    size4 += parcelableArrayListExtra4.size();
                }
                if (size4 != 0) {
                    finish();
                    return;
                } else {
                    this.f71602g.m77575e();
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
                this.f71607l.list_group.clear();
                this.f71607l.list_group.addAll(parcelableArrayListExtra6);
                size3 = parcelableArrayListExtra6.size();
            } else {
                size3 = 0;
            }
            if (parcelableArrayListExtra5 != null) {
                this.f71607l.setPersonList(parcelableArrayListExtra5, 0);
                size3 += parcelableArrayListExtra5.size();
            }
            if (size3 != 0) {
                finish();
                return;
            } else {
                this.f71602g.m77575e();
                return;
            }
        }
        if (requestCode == 3 && data != null) {
            ArrayList parcelableArrayListExtra7 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra8 = data.getParcelableArrayListExtra("selectedClazzItems");
            if (parcelableArrayListExtra8 != null) {
                this.f71607l.list_clazz.clear();
                this.f71607l.list_clazz.addAll(parcelableArrayListExtra8);
                size2 = parcelableArrayListExtra8.size();
            } else {
                size2 = 0;
            }
            if (parcelableArrayListExtra7 != null) {
                this.f71607l.setPersonList(parcelableArrayListExtra7, 0);
                size2 += parcelableArrayListExtra7.size();
            }
            if (size2 != 0) {
                finish();
                return;
            } else {
                this.f71602g.m77575e();
                return;
            }
        }
        if (requestCode == 5 && data != null) {
            ArrayList parcelableArrayListExtra9 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra9 != null) {
                this.f71607l.setPersonList(parcelableArrayListExtra9, 0);
                size5 = parcelableArrayListExtra9.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71602g.m77575e();
                return;
            }
        }
        if (requestCode == 6 && data != null && resultCode == -1) {
            ArrayList parcelableArrayListExtra10 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra11 = data.getParcelableArrayListExtra("selectedDeptItems");
            ArrayList parcelableArrayListExtra12 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (parcelableArrayListExtra10 != null || parcelableArrayListExtra12 != null) {
                if (parcelableArrayListExtra10 != null) {
                    this.f71607l.setPersonList(parcelableArrayListExtra10, 0);
                    size = parcelableArrayListExtra10.size();
                } else {
                    size = 0;
                }
                if (parcelableArrayListExtra11 != null) {
                    this.f71607l.setDepartmentInfoList(parcelableArrayListExtra11, false);
                    size += parcelableArrayListExtra11.size();
                }
                if (parcelableArrayListExtra12 != null) {
                    this.f71607l.list_group.clear();
                    this.f71607l.list_group.addAll(parcelableArrayListExtra12);
                    size += parcelableArrayListExtra12.size();
                }
                if (size != 0) {
                    finish();
                    return;
                } else {
                    this.f71602g.m77575e();
                    return;
                }
            }
            return;
        }
        if (requestCode == 7 && resultCode == -1 && data != null) {
            ArrayList parcelableArrayListExtra13 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra14 = data.getParcelableArrayListExtra("selectedPersonItems");
            if (parcelableArrayListExtra14 != null && parcelableArrayListExtra14.size() > 0) {
                this.f71607l.setPersonList(parcelableArrayListExtra14, 0);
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
                    this.f71607l.addItem(attChatGroup);
                }
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71602g.m77575e();
                return;
            }
        }
        if (requestCode == 8 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            if (arrayListM156580b != null) {
                this.f71607l.setPersonList(arrayListM156580b, 0);
                size5 = arrayListM156580b.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71602g.m77575e();
                return;
            }
        }
        if (requestCode == 9 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b2 = C38006a.m156580b(true);
            if (arrayListM156580b2 != null) {
                this.f71607l.setPersonList(arrayListM156580b2, 0);
                size5 = arrayListM156580b2.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71602g.m77575e();
                return;
            }
        }
        if (requestCode == 10 && data != null) {
            ArrayList parcelableArrayListExtra15 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra15 != null) {
                this.f71607l.setPersonList(parcelableArrayListExtra15, 0);
                size5 = parcelableArrayListExtra15.size();
            }
            if (size5 != 0) {
                finish();
            } else {
                this.f71602g.m77575e();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f71603h) {
            Intent intent = new Intent(this, (Class<?>) SearchReceiverActivity.class);
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            ArrayList<ContactPersonInfo> personList = this.f71607l.getPersonList(0);
            extras.putInt("selCount", personList.size());
            C38006a.m156581c(personList);
            extras.putInt(C10883e.f36843a, C10883e.f36825I);
            extras.putBoolean("showContacts", true);
            extras.putBoolean("choiceModel", true);
            extras.putInt("mFrom", this.f71596a);
            extras.putInt("fromNotice", 1);
            extras.putBoolean("isManagerGroup", this.f71606k);
            intent.putExtras(extras);
            intent.putParcelableArrayListExtra("selectedGroupItems", this.f71607l.list_group);
            intent.putParcelableArrayListExtra("selectedDeptItems", this.f71607l.list_dept);
            startActivityForResult(intent, 6);
            C24169d.m98307S(this).m98365h0(null);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_sel_receiver);
        Parcelable parcelableExtra = getIntent().getParcelableExtra(C33665n.f128625A);
        if (parcelableExtra != null) {
            this.f71607l = (SelPersonInfo) parcelableExtra;
        }
        this.f71603h = (SearchBar) getLayoutInflater().inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f71596a = getIntent().getIntExtra("mFrom", 0);
        this.f71604i = C22775j0.m91367f(getBaseContext(), "rights", "500");
        String strM91367f = C22775j0.m91367f(getBaseContext(), "sendCandidate_xr", "0");
        this.f71605j = strM91367f;
        if (this.f71596a == 1) {
            if (MessageService.MSG_DB_COMPLETE.equals(strM91367f)) {
                this.f71597b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat)};
            } else {
                this.f71597b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat)};
            }
        } else if (AccountManager.m97946E().m97969F().getFid().equals(C10882d.f36811a)) {
            if (MessageService.MSG_DB_COMPLETE.equals(this.f71605j)) {
                this.f71597b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat)};
            } else {
                this.f71597b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat)};
            }
        } else {
            if (AccountManager.m97946E().m97969F().getCopyRight() >= Integer.parseInt(this.f71604i)) {
                this.f71597b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), getString(C8207R.string.pcenter_message_SendWeChat_myclass_gl)};
            } else {
                this.f71597b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), getString(C8207R.string.pcenter_message_SendWeChat_myclass_gl)};
            }
            this.f71606k = true;
        }
        this.f71601f = new C33653b(this);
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
