package com.chaoxing.mobile.group.p230ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8739k2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.C9983w3;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ShareToChatActivity;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupManagerList;
import com.chaoxing.mobile.group.GroupMember;
import com.chaoxing.mobile.group.branch.TopicParseList;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.contacts.widget.ViewGropChatSwipeListItem;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p1063wv.C41240a;
import p509d9.InterfaceC32467c;
import p693js.C35189c;
import p790ns.C38006a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMangeDetailFragment extends DefaultListFragment implements InterfaceC32467c, View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: G */
    public static final int f51858G = 5;

    /* renamed from: H */
    public static final int f51859H = 3;

    /* renamed from: I */
    public static final int f51860I = 1;

    /* renamed from: J */
    public static int f51861J = 66;

    /* renamed from: K */
    public static final int f51862K = 3;

    /* renamed from: L */
    public static final int f51863L = 6;

    /* renamed from: M */
    public static final int f51864M = 65281;

    /* renamed from: N */
    public static final int f51865N = 58;

    /* renamed from: A */
    public boolean f51866A;

    /* renamed from: B */
    public ConversationInfo f51867B;

    /* renamed from: C */
    public Group f51868C;

    /* renamed from: E */
    public TopicDetailViewModel f51870E;

    /* renamed from: o */
    public ArrayList<ContactPersonInfo> f51872o;

    /* renamed from: p */
    public ArrayList<ContactPersonInfo> f51873p;

    /* renamed from: q */
    public C35189c f51874q;

    /* renamed from: r */
    public C15909o0 f51875r;

    /* renamed from: s */
    public String f51876s;

    /* renamed from: x */
    public C24183b f51881x;

    /* renamed from: t */
    public ArrayList<ConversationInfo> f51877t = new ArrayList<>();

    /* renamed from: u */
    public ArrayList<ContactPersonInfo> f51878u = new ArrayList<>();

    /* renamed from: v */
    public ArrayList<ContactPersonInfo> f51879v = new ArrayList<>();

    /* renamed from: w */
    public List<UserFlower> f51880w = new ArrayList();

    /* renamed from: y */
    public int f51882y = 0;

    /* renamed from: z */
    public int f51883z = 0;

    /* renamed from: D */
    public boolean f51869D = false;

    /* renamed from: F */
    public List<GroupMember> f51871F = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMangeDetailFragment$a */
    public class C14884a implements C9983w3.a {
        public C14884a() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9983w3.a
        /* renamed from: c */
        public void mo37741c(ContactPersonInfo personInfo, boolean add) {
            ValidateFriendActivity.m100022q5(GroupMangeDetailFragment.this.f36745n, 3, personInfo.getUid(), !add);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMangeDetailFragment$b */
    public class C14885b implements Observer<TData<TopicParseList<GroupManagerList>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.GroupMangeDetailFragment$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GroupMangeDetailFragment.this.f36737f.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14885b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicParseList<GroupManagerList>> tDataListNew) {
            GroupMangeDetailFragment.this.f36738g.setVisibility(8);
            if (tDataListNew.getResult() != 1) {
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, tDataListNew.getErrorMsg()).m23623s();
                return;
            }
            if (tDataListNew.getData() != null) {
                List<GroupManagerList> list = tDataListNew.getData().getList();
                ArrayList arrayList = new ArrayList();
                if (list != null && !list.isEmpty() && !list.isEmpty()) {
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        GroupManagerList groupManagerList = list.get(i11);
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setUid(groupManagerList.getUid());
                        contactPersonInfo.setPuid(groupManagerList.getPuid());
                        contactPersonInfo.setName(groupManagerList.getPersonName());
                        contactPersonInfo.setPic(groupManagerList.getPic());
                        arrayList.add(contactPersonInfo);
                    }
                }
                GroupMangeDetailFragment.this.f51873p.clear();
                GroupMangeDetailFragment.this.f51873p.addAll(arrayList);
                GroupMangeDetailFragment.this.f36737f.setHasMoreData(false);
                GroupMangeDetailFragment.this.m57664qa();
                GroupMangeDetailFragment.this.f36737f.postDelayed(new a(), 1000L);
                GroupMangeDetailFragment groupMangeDetailFragment = GroupMangeDetailFragment.this;
                groupMangeDetailFragment.m57675ga(groupMangeDetailFragment.f51873p);
                if (!GroupMangeDetailFragment.this.f51866A || GroupMangeDetailFragment.this.f51872o.isEmpty()) {
                    return;
                }
                Iterator it = GroupMangeDetailFragment.this.f51879v.iterator();
                while (it.hasNext()) {
                    GroupMangeDetailFragment.this.f51872o.contains((ContactPersonInfo) it.next());
                }
                GroupMangeDetailFragment.this.f36736e.f36803h.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMangeDetailFragment$c */
    public class DialogInterfaceOnClickListenerC14886c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f51886a;

        public DialogInterfaceOnClickListenerC14886c(final CustomerDialog val$cd) {
            this.f51886a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f51886a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMangeDetailFragment$d */
    public class DialogInterfaceOnClickListenerC14887d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f51888a;

        /* renamed from: b */
        public final /* synthetic */ ConversationInfo f51889b;

        public DialogInterfaceOnClickListenerC14887d(final CustomerDialog val$cd, final ConversationInfo val$conversationInfo) {
            this.f51888a = val$cd;
            this.f51889b = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f51888a.dismiss();
            GroupMangeDetailFragment.this.m57646aa(this.f51889b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMangeDetailFragment$e */
    public class C14888e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f51891a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f51891a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(GroupMangeDetailFragment.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, GroupMangeDetailFragment.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, GroupMangeDetailFragment.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, "该群聊已禁言").m23623s();
            }
            GroupMangeDetailFragment.this.f36745n.setResult(-1);
            GroupMangeDetailFragment.this.f36745n.finish();
        }

        public C14888e(final List val$list_selected) {
            this.f51891a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMangeDetailFragment$f */
    public class C14889f extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f51893a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f51893a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(GroupMangeDetailFragment.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, GroupMangeDetailFragment.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, GroupMangeDetailFragment.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, "该群聊已禁言").m23623s();
            }
            GroupMangeDetailFragment.this.f36745n.setResult(-1);
            GroupMangeDetailFragment.this.f36745n.finish();
        }

        public C14889f(final List val$list_selected) {
            this.f51893a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMangeDetailFragment$g */
    public class C14890g extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f51895a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f51895a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(GroupMangeDetailFragment.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, GroupMangeDetailFragment.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, GroupMangeDetailFragment.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(GroupMangeDetailFragment.this.f36745n, "不能跟自己聊天").m23623s();
            }
            GroupMangeDetailFragment.this.f36745n.setResult(-1);
            GroupMangeDetailFragment.this.f36745n.finish();
        }

        public C14890g(final List val$list_selected) {
            this.f51895a = val$list_selected;
        }
    }

    /* renamed from: ga */
    public void m57675ga(List<ContactPersonInfo> lists) {
        if (lists == null || lists.size() != 0) {
            this.f36740i.setVisibility(8);
        } else {
            this.f36740i.setTipText(getString(TextUtils.isEmpty(this.f51876s) ? C8207R.string.has_no_data : C25727R.string.common_no_search_result));
            this.f36740i.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < lists.size(); i11++) {
            ContactPersonInfo contactPersonInfo = lists.get(i11);
            Iterator<UserFlower> it = this.f51880w.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (TextUtils.equals(contactPersonInfo.getPuid(), it.next().getPuid())) {
                        break;
                    }
                } else {
                    arrayList.add(contactPersonInfo);
                    break;
                }
            }
        }
        arrayList.isEmpty();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C15909o0 c15909o0;
        if (requestCode == 1) {
            if (resultCode == -1) {
                this.f36745n.setResult(resultCode, data);
                this.f36745n.finish();
                return;
            }
            int i11 = this.f51882y;
            if (i11 == C10883e.f36835S || i11 == C10883e.f36874p0) {
                return;
            }
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedPersonItems");
            if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0) {
                this.f51877t.clear();
                this.f51877t.addAll(parcelableArrayListExtra);
            }
            if (parcelableArrayListExtra2 != null && parcelableArrayListExtra2.size() > 0) {
                this.f51878u.clear();
                this.f51878u.addAll(parcelableArrayListExtra2);
            }
            this.f51875r.notifyDataSetChanged();
            m57662pa();
            return;
        }
        if (requestCode == 5) {
            if (resultCode == -1) {
                this.f36745n.setResult(resultCode, data);
                this.f36745n.finish();
                return;
            }
            return;
        }
        if (requestCode == 3) {
            if (resultCode == 2) {
                this.f36745n.finish();
                return;
            }
            return;
        }
        if (requestCode == 3) {
            if (resultCode != -1 || (c15909o0 = this.f51875r) == null) {
                return;
            }
            c15909o0.notifyDataSetChanged();
            return;
        }
        if (requestCode == f51861J) {
            C15909o0 c15909o02 = this.f51875r;
            if (c15909o02 != null) {
                c15909o02.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 6) {
            if (resultCode == -1) {
                this.f36745n.setResult(-1, new Intent());
                this.f36745n.finish();
                return;
            }
            return;
        }
        if (requestCode == 65281) {
            if (resultCode == -1) {
                C40307a.m163716j().mo63289a(requestCode, resultCode, data);
            }
        } else if (requestCode == 58 && resultCode == -1 && data != null) {
            m57647ba(this.f51867B, data.getParcelableArrayListExtra("content"), data.getParcelableArrayListExtra(C41240a.f149751n));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m57646aa(final ConversationInfo conversationInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversationInfo);
        m57648ca(arrayList);
    }

    /* renamed from: ba */
    private void m57647ba(final ConversationInfo conversationInfo, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversationInfo);
        m57649da(arrayList, content, listPic);
    }

    /* renamed from: ca */
    private void m57648ca(final List<ConversationInfo> list_selected) {
        this.f36738g.setVisibility(0);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("chatMessageBodyList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f36745n);
            c8739k2.m33499e(list_selected);
            c8739k2.m33507m(parcelableArrayList, new C14888e(list_selected));
        }
        ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("attachmentList");
        if (parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
            return;
        }
        C8739k2 c8739k22 = new C8739k2(this.f36745n);
        c8739k22.m33499e(list_selected);
        c8739k22.m33503i(parcelableArrayList2, new C14889f(list_selected));
    }

    /* renamed from: da */
    private void m57649da(final List<ConversationInfo> list_selected, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        this.f36738g.setVisibility(0);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("attachmentList");
        ArrayList arrayList = new ArrayList();
        if (content != null && !content.isEmpty()) {
            Iterator<SourceData.ContentInfo> it = content.iterator();
            while (it.hasNext()) {
                arrayList.add(C13449m.m51819I(it.next()));
            }
        }
        if (listPic != null && !listPic.isEmpty()) {
            Iterator<AlbumItem> it2 = listPic.iterator();
            while (it2.hasNext()) {
                ChatMessageBody chatMessageBodyM51817G = C13449m.m51817G(it2.next());
                if (chatMessageBodyM51817G != null) {
                    arrayList.add(chatMessageBodyM51817G);
                }
            }
        }
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f36745n);
            c8739k2.m33499e(list_selected);
            c8739k2.m33504j(parcelableArrayList, arrayList, m57655la(list_selected));
        } else if (arrayList.size() > 0) {
            C8739k2 c8739k22 = new C8739k2(this.f36745n);
            c8739k22.m33499e(list_selected);
            c8739k22.m33507m(arrayList, m57655la(list_selected));
        }
    }

    /* renamed from: ea */
    private ArrayList<ContactPersonInfo> m57650ea(String kw2, List<String> listMemeber) {
        List<ContactPersonInfo> listM139849C = this.f51874q.m139849C(kw2);
        ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
        for (ContactPersonInfo contactPersonInfo : listM139849C) {
            if (listMemeber.contains(contactPersonInfo.getUid())) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: ha */
    private void m57651ha() {
        if (this.f51877t.isEmpty() && this.f51878u.isEmpty()) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtras(getArguments());
        C38006a.m156581c(this.f51878u);
        this.f36745n.setResult(-1, intent);
        this.f36745n.finish();
    }

    /* renamed from: ia */
    private void m57652ia() {
        Intent intent = new Intent(this.f36745n, (Class<?>) CourseChatActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36883u);
        intent.putExtra("imGroupName", this.f51867B.getId() + "");
        startActivityForResult(intent, 3);
    }

    /* renamed from: la */
    private C26058b m57655la(final List<ConversationInfo> list_selected) {
        return new C14890g(list_selected);
    }

    /* renamed from: ma */
    private void m57656ma() {
        if (this.f36736e.f36803h.isChecked()) {
            this.f51878u.clear();
            m57658na(true);
        } else {
            ArrayList<ContactPersonInfo> arrayList = this.f51872o;
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f51878u.clear();
                this.f51878u.addAll(this.f51872o);
                m57658na(false);
            }
        }
        m57662pa();
        this.f51875r.notifyDataSetChanged();
    }

    /* renamed from: na */
    private void m57658na(boolean selAll) {
        if (selAll) {
            this.f36736e.f36803h.setChecked(true);
            this.f36736e.f36803h.setText(getString(C8207R.string.bookCollections_SelectAll));
        } else {
            this.f36736e.f36803h.setChecked(false);
            this.f36736e.f36803h.setText(getString(C8207R.string.bookCollections_canselSelectAll));
        }
    }

    /* renamed from: oa */
    private void m57660oa(final String kw2) {
        if ((this.f36742k == null || !TextUtils.isEmpty(kw2)) && this.f51868C != null) {
            this.f36738g.setVisibility(0);
            HashMap map = new HashMap();
            map.put("bbsid", this.f51868C.getBbsid());
            this.f51870E.m61632C(map, this.f51868C.getBbsid()).observe(this, new C14885b());
        }
    }

    /* renamed from: pa */
    private void m57662pa() {
        int i11 = this.f51882y;
        if (i11 == C10883e.f36835S || i11 == C10883e.f36874p0 || this.f51883z == C10883e.f36889x) {
            return;
        }
        m41444k4(this.f51877t.size() + this.f51878u.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: qa */
    public void m57664qa() {
        this.f51872o.clear();
        this.f51872o.addAll(this.f51873p);
        ArrayList<ContactPersonInfo> arrayList = this.f51872o;
        if (arrayList != null && this.f51878u != null) {
            if (arrayList.size() == this.f51878u.size()) {
                m57658na(false);
            } else {
                m57658na(true);
            }
            if (!this.f51878u.isEmpty()) {
                for (int i11 = 0; i11 < this.f51872o.size(); i11++) {
                    String puid = this.f51872o.get(i11).getPuid();
                    String name = this.f51872o.get(i11).getName();
                    for (int i12 = 0; i12 < this.f51878u.size(); i12++) {
                        if (TextUtils.equals(puid, this.f51878u.get(i12).getPuid())) {
                            this.f51878u.get(i12).setName(name);
                        }
                    }
                }
            }
        }
        C15909o0 c15909o0 = this.f51875r;
        if (c15909o0 != null) {
            c15909o0.notifyDataSetChanged();
        }
    }

    /* renamed from: fa */
    public void m57674fa() {
        if (this.f36742k == null) {
            m57660oa(null);
        }
        this.f36736e.f36801f.setOnClickListener(this);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        Intent intent = new Intent();
        ArrayList<ContactPersonInfo> arrayList = this.f51873p;
        if (arrayList != null) {
            intent.putExtra("chatPersonCount", arrayList.size());
        }
        this.f36745n.setResult(0, intent);
        this.f36745n.finish();
        return true;
    }

    /* renamed from: Z9 */
    private ContactPersonInfo m57645Z9(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(uid);
        return contactPersonInfo;
    }

    /* renamed from: ja */
    private void m57653ja(final ConversationInfo conversationInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        String title = conversationInfo.getTitle();
        ArrayList<? extends Parcelable> parcelableArrayList = arguments.getParcelableArrayList("attachmentList");
        ArrayList<? extends Parcelable> parcelableArrayList2 = arguments.getParcelableArrayList("pictureList");
        ArrayList<? extends Parcelable> parcelableArrayList3 = arguments.getParcelableArrayList("textContent");
        if (parcelableArrayList == null && parcelableArrayList2 == null && parcelableArrayList3 == null) {
            CustomerDialog customerDialog = new CustomerDialog(this.f36745n);
            if (conversationInfo.getType() == 2) {
                EMGroup group = EMClient.getInstance().groupManager().getGroup(conversationInfo.getId());
                int iM33289k0 = C8717g0.m33289k0(group);
                if (group != null && iM33289k0 > 0) {
                    title = title + "(" + iM33289k0 + "人)";
                } else {
                    title = title + "(群聊)";
                }
            }
            customerDialog.m24858C("确定转发给：\n\n" + title);
            customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC14886c(customerDialog));
            customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC14887d(customerDialog, conversationInfo));
            customerDialog.show();
            return;
        }
        Intent intent = new Intent(this.f36745n, (Class<?>) ShareToChatActivity.class);
        intent.putExtra("title", getString(C8207R.string.comment_send_to) + title);
        intent.putExtra("conversationInfo", conversationInfo);
        intent.putParcelableArrayListExtra("attachment", parcelableArrayList);
        intent.putParcelableArrayListExtra("pictureList", parcelableArrayList2);
        intent.putParcelableArrayListExtra("textContent", parcelableArrayList3);
        startActivityForResult(intent, 58);
    }

    /* renamed from: ka */
    private void m57654ka(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 6);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        this.f51876s = keyword;
        m57660oa(keyword);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        String string;
        super.onActivityCreated(savedInstanceState);
        this.f51881x = new C24183b(getActivity());
        this.f51874q = C35189c.m139842N(this.f36745n);
        this.f51870E = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        boolean zEquals = Locale.getDefault().getLanguage().equals(SocializeProtocolConstants.PROTOCOL_KEY_EN);
        TextView textView = this.f36736e.f36798c;
        if (zEquals) {
            string = "";
        } else {
            string = getString(C8207R.string.select_administrator);
        }
        textView.setText(string);
        this.f51872o = new ArrayList<>();
        this.f51873p = new ArrayList<>();
        Bundle arguments = getArguments();
        this.f51867B = (ConversationInfo) arguments.getParcelable("conversationInfo");
        this.f51868C = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        this.f51866A = arguments.getBoolean("showSelectAll");
        this.f51869D = arguments.getBoolean("choiceModel", false);
        this.f51877t = arguments.getParcelableArrayList("selectedItems");
        this.f51878u = arguments.getParcelableArrayList("selectedPersonItems");
        this.f51882y = arguments.getInt(C10883e.f36843a, 0);
        this.f51883z = arguments.getInt(C10883e.f36847c, 0);
        if (this.f51877t == null) {
            this.f51877t = new ArrayList<>();
        }
        if (this.f51878u == null) {
            this.f51878u = new ArrayList<>();
        }
        ArrayList<ContactPersonInfo> arrayList = this.f51878u;
        if (arrayList != null && arrayList.size() > 0) {
            this.f51879v.addAll(this.f51878u);
        }
        this.f36736e.f36801f.setVisibility(0);
        m57662pa();
        C15909o0 c15909o0 = new C15909o0(this.f36745n, this.f51872o, false);
        this.f51875r = c15909o0;
        c15909o0.m38109l(this.f51878u);
        this.f51875r.m38107j(this.f51879v);
        this.f36736e.f36803h.setOnClickListener(this);
        m57658na(true);
        this.f51875r.m38102e(this.f51869D);
        this.f51875r.m38103f(this.f51881x);
        this.f51875r.m38104g(this.f51882y);
        this.f51875r.m38105h(this.f51883z);
        this.f51875r.m38106i(new C14884a());
        this.f36737f.setOnItemClickListener(this);
        m57674fa();
        this.f36737f.setAdapter((BaseAdapter) this.f51875r);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        TitleBarView titleBarView = this.f36736e;
        if (v11 == titleBarView.f36801f) {
            if (this.f51883z == C10883e.f36889x) {
                if (this.f51882y == C10883e.f36861j) {
                    m57653ja(this.f51867B);
                } else if (this.f51867B.getType() == 11) {
                    m57652ia();
                } else if (C8768q1.m33773s1(C8717g0.m33295m0(this.f51867B.getId()))) {
                    m57652ia();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else {
                    Intent intent = new Intent(this.f36745n, (Class<?>) ChattingActivity.class);
                    intent.putExtra(C10883e.f36843a, C10883e.f36883u);
                    startActivityForResult(intent, 3);
                }
            } else {
                m57651ha();
            }
        } else if (v11 == titleBarView.f36803h) {
            m57656ma();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ViewGropChatSwipeListItem viewGropChatSwipeListItem = (ViewGropChatSwipeListItem) view;
        ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
        if (contactPersonInfo == null) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        if (this.f51883z == C10883e.f36889x) {
            if (this.f51882y == C10883e.f36861j) {
                m57654ka(contactPersonInfo);
            } else {
                C40307a.m163727u().mo63344b(getActivity(), this, contactPersonInfo.getUid(), contactPersonInfo.getPuid(), f51861J);
            }
        } else {
            int i11 = this.f51882y;
            if (i11 == C10883e.f36835S) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (i11 == C10883e.f36874p0) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            boolean z11 = false;
            if (!viewGropChatSwipeListItem.m100305b()) {
                this.f51878u.add(contactPersonInfo);
            } else {
                int i12 = 0;
                while (true) {
                    if (i12 >= this.f51878u.size()) {
                        break;
                    }
                    if (TextUtils.equals(this.f51878u.get(i12).getPuid(), contactPersonInfo.getPuid())) {
                        this.f51878u.remove(i12);
                        break;
                    }
                    i12++;
                }
            }
            if (viewGropChatSwipeListItem.f93339a.isChecked()) {
                viewGropChatSwipeListItem.f93339a.setChecked(false);
                viewGropChatSwipeListItem.f93339a.setButtonDrawable(C25727R.drawable.state_unchecked);
            } else {
                viewGropChatSwipeListItem.f93339a.setChecked(true);
                viewGropChatSwipeListItem.f93339a.setButtonDrawable(C25727R.drawable.group_member_checked);
            }
            Iterator<ContactPersonInfo> it = this.f51872o.iterator();
            int i13 = 0;
            while (it.hasNext()) {
                if (this.f51878u.contains(it.next())) {
                    i13++;
                }
            }
            if (this.f51872o.size() > i13) {
                z11 = true;
            }
            m57658na(z11);
            m57662pa();
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m57651ha();
    }
}
