package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24173f;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonGroup;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.widget.DeptItemChatGroupView;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.chaoxing.study.contacts.widget.PersonItemView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p584ft.C33147g;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.ui.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24493t extends BaseExpandableListAdapter {

    /* renamed from: Q */
    public static final String f92981Q = "ContactsPersonAdapter";

    /* renamed from: B */
    public int f92983B;

    /* renamed from: D */
    public int f92985D;

    /* renamed from: E */
    public boolean f92986E;

    /* renamed from: K */
    public Map<Integer, Integer> f92992K;

    /* renamed from: O */
    public int f92996O;

    /* renamed from: a */
    public Context f92998a;

    /* renamed from: b */
    public List<ContactPersonGroup> f92999b;

    /* renamed from: c */
    public List<ContactsDepartmentInfo> f93000c;

    /* renamed from: d */
    public ContactPersonInfo f93001d;

    /* renamed from: e */
    public boolean f93002e;

    /* renamed from: g */
    public int f93004g;

    /* renamed from: h */
    public int f93005h;

    /* renamed from: l */
    public q f93009l;

    /* renamed from: m */
    public p f93010m;

    /* renamed from: q */
    public C24207u f93014q;

    /* renamed from: s */
    public String f93016s;

    /* renamed from: w */
    public C24183b f93020w;

    /* renamed from: f */
    public boolean f93003f = false;

    /* renamed from: i */
    public int f93006i = 0;

    /* renamed from: j */
    public int f93007j = 0;

    /* renamed from: k */
    public Object[] f93008k = new Object[2];

    /* renamed from: n */
    public ArrayList<ContactPersonInfo> f93011n = new ArrayList<>();

    /* renamed from: o */
    public ArrayList<ContactsDepartmentInfo> f93012o = new ArrayList<>();

    /* renamed from: p */
    public ArrayList<ContactsDepartmentInfo> f93013p = new ArrayList<>();

    /* renamed from: r */
    public boolean f93015r = false;

    /* renamed from: t */
    public boolean f93017t = true;

    /* renamed from: u */
    public boolean f93018u = true;

    /* renamed from: v */
    public boolean f93019v = false;

    /* renamed from: x */
    public boolean f93021x = false;

    /* renamed from: y */
    public boolean f93022y = false;

    /* renamed from: z */
    public String f93023z = "";

    /* renamed from: A */
    public int f92982A = 0;

    /* renamed from: C */
    public int f92984C = 16119544;

    /* renamed from: F */
    public Map<String, DeptItemView> f92987F = new HashMap();

    /* renamed from: G */
    public int f92988G = 0;

    /* renamed from: H */
    public int f92989H = 0;

    /* renamed from: I */
    public int f92990I = 0;

    /* renamed from: J */
    public boolean f92991J = false;

    /* renamed from: L */
    public int f92993L = 0;

    /* renamed from: M */
    public int f92994M = 0;

    /* renamed from: N */
    public boolean f92995N = false;

    /* renamed from: P */
    public ArrayList<ContactPersonInfo> f92997P = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C24493t c24493t = C24493t.this;
            p pVar = c24493t.f93010m;
            if (pVar != null) {
                pVar.mo99086E5(c24493t.f93000c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f93025a;

        public b(final ContactsDepartmentInfo val$dept) {
            this.f93025a = val$dept;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99112l3(this.f93025a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f93027a;

        public c(final ContactsDepartmentInfo val$dept) {
            this.f93027a = val$dept;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99089H4(this.f93027a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DeptItemView f93029a;

        public d(final DeptItemView val$deptItemView) {
            this.f93029a = val$deptItemView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99106b6(this.f93029a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f93031a;

        public e(final ContactsDepartmentInfo val$dept) {
            this.f93031a = val$dept;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99092N7(this.f93031a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactsDepartmentInfo f93033a;

        public f(final ContactsDepartmentInfo val$dept) {
            this.f93033a = val$dept;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99102Y5(this.f93033a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.t$g */
    public class g implements DeptItemChatGroupView.InterfaceC24519a {
        public g() {
        }

        @Override // com.chaoxing.study.contacts.widget.DeptItemChatGroupView.InterfaceC24519a
        /* renamed from: a1 */
        public void mo100156a1() {
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99105a1();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DeptItemView f93036a;

        public h(final DeptItemView val$deptItemView) {
            this.f93036a = val$deptItemView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99106b6(this.f93036a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.t$i */
    public class i implements PersonItemView.InterfaceC24527a {
        @Override // com.chaoxing.study.contacts.widget.PersonItemView.InterfaceC24527a
        /* renamed from: a */
        public void mo100157a(ContactPersonInfo item, boolean selected) {
            ArrayList<ContactPersonInfo> arrayList;
            int i11 = 0;
            if (item != null || !C26117w.m106867s(item.getPuid()) || C24493t.this.f93011n != null) {
                if (!selected) {
                    while (true) {
                        if (i11 >= C24493t.this.f93011n.size()) {
                            break;
                        }
                        if (TextUtils.equals(item.getPuid(), C24493t.this.f93011n.get(i11).getPuid())) {
                            C24493t.this.f93011n.remove(i11);
                            break;
                        }
                        i11++;
                    }
                } else {
                    C24493t.this.f93011n.add(item);
                }
            } else if (!C26117w.m106867s(item.getUid()) && (arrayList = C24493t.this.f93011n) != null) {
                if (!selected) {
                    while (true) {
                        if (i11 >= C24493t.this.f93011n.size()) {
                            break;
                        }
                        if (item.getUid().equals(C24493t.this.f93011n.get(i11).getUid())) {
                            C24493t.this.f93011n.remove(i11);
                            break;
                        }
                        i11++;
                    }
                } else {
                    arrayList.add(item);
                }
            } else {
                return;
            }
            C24493t c24493t = C24493t.this;
            q qVar = c24493t.f93009l;
            if (qVar != null) {
                qVar.mo100158a(c24493t.f93011n);
            }
        }

        public i() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93039a;

        public j(final ContactPersonInfo val$personInfo) {
            this.f93039a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134601b(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f93039a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93041a;

        public k(final ContactPersonInfo val$personInfo) {
            this.f93041a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33147g.m134601b(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f93041a, false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93043a;

        public l(final ContactPersonInfo val$personInfo) {
            this.f93043a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f93043a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93045a;

        public m(final ContactPersonInfo val$personInfo) {
            this.f93045a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99107c(this.f93045a, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$n */
    public class n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93047a;

        public n(final ContactPersonInfo val$personInfo) {
            this.f93047a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99097V7(this.f93047a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.t$o */
    public class o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f93049a;

        public o(final ContactPersonInfo val$personInfo) {
            this.f93049a = val$personInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            p pVar = C24493t.this.f93010m;
            if (pVar != null) {
                pVar.mo99083C3(this.f93049a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.t$p */
    public interface p {
        /* renamed from: C3 */
        void mo99083C3(final ContactPersonInfo personInfo);

        /* renamed from: E5 */
        void mo99086E5(final List<ContactsDepartmentInfo> departmentInfoLists);

        /* renamed from: H4 */
        void mo99089H4(final ContactsDepartmentInfo departmentInfo);

        /* renamed from: N7 */
        void mo99092N7(ContactsDepartmentInfo departmentInfo);

        /* renamed from: V7 */
        void mo99097V7(final ContactPersonInfo personInfo);

        /* renamed from: X7 */
        void mo99100X7(ContactsDepartmentInfo departmentInfo);

        /* renamed from: Y5 */
        void mo99102Y5(ContactsDepartmentInfo departmentInfo);

        /* renamed from: a1 */
        void mo99105a1();

        /* renamed from: b6 */
        void mo99106b6(DeptItemView deptItemView);

        /* renamed from: c */
        void mo99107c(ContactPersonInfo personInfo, boolean add);

        /* renamed from: e4 */
        void mo99110e4(ContactPersonInfo personInfo);

        /* renamed from: l3 */
        void mo99112l3(final ContactsDepartmentInfo departmentInfo);

        /* renamed from: n3 */
        void mo99113n3(ContactPersonInfo personInfo, boolean add);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.t$q */
    public interface q {
        /* renamed from: a */
        void mo100158a(List<ContactPersonInfo> selectedList);
    }

    /* renamed from: b0 */
    public void m100133b0(PersonItemView itemView, final ContactPersonInfo personInfo, int followStatus) {
        if (followStatus == 2 || followStatus == 3) {
            if (followStatus == 2) {
                itemView.f93309h.setText(this.f92998a.getString(C25727R.string.pcenter_message_addfirend_Added));
            } else {
                itemView.f93309h.setText(C25727R.string.persioninfo_added_friend);
            }
            itemView.f93309h.setOnClickListener(new j(personInfo));
            itemView.f93314m.setOnClickListener(new k(personInfo));
            itemView.f93309h.setBackgroundResource(C24133R.drawable.gray_btn_border_5);
            itemView.f93309h.setTextColor(this.f92998a.getResources().getColor(C24133R.color.account_gray));
        } else {
            itemView.f93309h.setText(this.f92998a.getString(C25727R.string.pcenter_message_addfirend_addFriend));
            itemView.f93309h.setOnClickListener(new l(personInfo));
            itemView.f93314m.setOnClickListener(new m(personInfo));
            itemView.f93309h.setBackgroundResource(C24133R.drawable.blue_btn_border_5);
            itemView.f93309h.setTextColor(this.f92998a.getResources().getColor(C24133R.color.normal_blue));
        }
        if (followStatus == 1) {
            itemView.f93313l.setVisibility(0);
        } else {
            itemView.f93313l.setVisibility(8);
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int groupPosition) {
        return groupPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int groupPosition, int childPosition) {
        return true;
    }

    /* renamed from: j */
    public final void m100140j() {
        boolean z11 = false;
        this.f93007j = 0;
        int i11 = 0;
        while (true) {
            Object[] objArr = this.f93008k;
            if (i11 >= objArr.length) {
                break;
            }
            objArr[i11] = null;
            i11++;
        }
        List<ContactsDepartmentInfo> list = this.f93000c;
        if (list != null && !list.isEmpty()) {
            Object[] objArr2 = this.f93008k;
            int i12 = this.f93007j;
            objArr2[i12] = this.f93000c;
            this.f93007j = i12 + 1;
            List<ContactPersonGroup> list2 = this.f92999b;
            if (list2 != null && !list2.isEmpty()) {
                z11 = true;
            }
            this.f93015r = z11;
        }
        ContactPersonInfo contactPersonInfo = this.f93001d;
        if (contactPersonInfo != null) {
            Object[] objArr3 = this.f93008k;
            int i13 = this.f93007j;
            objArr3[i13] = contactPersonInfo;
            this.f93007j = i13 + 1;
        }
    }

    /* renamed from: l */
    public boolean m100142l(String deptId, int falg) {
        ArrayList<ContactsDepartmentInfo> arrayList;
        ArrayList<ContactsDepartmentInfo> arrayList2;
        if (falg == 0) {
            if (TextUtils.isEmpty(deptId) || (arrayList2 = this.f93012o) == null) {
                return false;
            }
            Iterator<ContactsDepartmentInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (deptId.equals(it.next().getId())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(deptId) && (arrayList = this.f93013p) != null) {
            Iterator<ContactsDepartmentInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (deptId.equals(it2.next().getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean mo100104m(String puid, int falg) {
        ArrayList<ContactPersonInfo> arrayList;
        ArrayList<ContactPersonInfo> arrayList2;
        if (falg == 0) {
            if (TextUtils.isEmpty(puid) || (arrayList2 = this.f93011n) == null) {
                return false;
            }
            Iterator<ContactPersonInfo> it = arrayList2.iterator();
            while (it.hasNext()) {
                if (puid.equals(it.next().getPuid())) {
                    return true;
                }
            }
        } else if (!TextUtils.isEmpty(puid) && (arrayList = this.f92997P) != null) {
            Iterator<ContactPersonInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (puid.equals(it2.next().getPuid())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public boolean m100145p() {
        return m100146q(false);
    }

    /* renamed from: A */
    public void m100106A(int from3) {
        this.f93005h = from3;
    }

    /* renamed from: B */
    public void m100107B(int fromMemberMode) {
        this.f92983B = fromMemberMode;
    }

    /* renamed from: C */
    public void m100108C(int fromnt) {
        this.f93006i = fromnt;
    }

    /* renamed from: D */
    public void m100109D(int from_customized) {
        this.f92982A = from_customized;
    }

    /* renamed from: E */
    public void m100110E(boolean pHasSearch) {
        this.f92991J = pHasSearch;
    }

    /* renamed from: F */
    public void m100111F(int selectable) {
        this.f92994M = selectable;
    }

    /* renamed from: G */
    public void m100112G(int selectable) {
        this.f92996O = selectable;
    }

    /* renamed from: H */
    public void m100113H(List<ContactsDepartmentInfo> list_dept) {
        this.f93000c = list_dept;
        m100140j();
    }

    /* renamed from: I */
    public void m100114I(List<ContactPersonGroup> list_group) {
        this.f92999b = list_group;
    }

    /* renamed from: J */
    public final void m100115J(final DeptItemView deptItemView, final ContactsDepartmentInfo dept) {
        deptItemView.f93174j.setOnClickListener(new a());
        deptItemView.f93172h.setOnClickListener(new b(dept));
        deptItemView.f93173i.setOnClickListener(new c(dept));
        deptItemView.f93177m.setOnClickListener(new d(deptItemView));
        deptItemView.f93175k.setOnClickListener(new e(dept));
        deptItemView.f93176l.setOnClickListener(new f(dept));
    }

    /* renamed from: K */
    public final void m100116K(PersonItemView itemView, final ContactPersonInfo personInfo) {
        itemView.f93324w.setOnClickListener(new n(personInfo));
        itemView.f93323v.setOnClickListener(new o(personInfo));
    }

    /* renamed from: L */
    public void m100117L(boolean pMultilevel) {
        this.f92995N = pMultilevel;
    }

    /* renamed from: M */
    public void m100118M(int stype) {
        this.f92989H = stype;
    }

    /* renamed from: N */
    public void m100119N(boolean noticeSelAll) {
        this.f92986E = noticeSelAll;
    }

    /* renamed from: O */
    public void m100120O(q onSelectedItemChanged) {
        this.f93009l = onSelectedItemChanged;
    }

    /* renamed from: P */
    public void m100121P(boolean onlyChoicePerson) {
        this.f93003f = onlyChoicePerson;
    }

    /* renamed from: Q */
    public void m100122Q(ContactPersonInfo personCreator) {
        this.f93001d = personCreator;
        m100140j();
    }

    /* renamed from: R */
    public void m100123R(int pinyinLabelBg) {
        this.f92984C = pinyinLabelBg;
    }

    /* renamed from: S */
    public void m100124S(boolean selectable) {
        this.f93002e = selectable;
    }

    /* renamed from: T */
    public void m100125T(ArrayList<ContactsDepartmentInfo> pSelectedDeptItemListall) {
        this.f93012o = pSelectedDeptItemListall;
    }

    /* renamed from: U */
    public void m100126U(ArrayList<ContactsDepartmentInfo> mSelectedDeptItemIdList) {
        this.f93013p = mSelectedDeptItemIdList;
    }

    /* renamed from: V */
    public void mo100100V(ArrayList<ContactPersonInfo> mSelectedFixedItemList) {
        this.f92997P = mSelectedFixedItemList;
    }

    /* renamed from: W */
    public void m100127W(ArrayList<ContactPersonInfo> selectedItems) {
        this.f93011n = selectedItems;
    }

    /* renamed from: X */
    public void m100128X(boolean showDeptLabel) {
        this.f93017t = showDeptLabel;
    }

    /* renamed from: Y */
    public void m100129Y(boolean showPersonLabel) {
        this.f93018u = showPersonLabel;
    }

    /* renamed from: Z */
    public void m100130Z(int stype) {
        this.f92988G = stype;
    }

    /* renamed from: a0 */
    public void m100131a0(boolean usedInFriend) {
        this.f93019v = usedInFriend;
    }

    /* renamed from: b */
    public void m100132b() {
        List<ContactsDepartmentInfo> list = this.f93000c;
        if (list != null && !list.isEmpty()) {
            for (ContactsDepartmentInfo contactsDepartmentInfo : this.f93000c) {
                Iterator<ContactsDepartmentInfo> it = (this.f92986E ? this.f93012o : this.f93013p).iterator();
                while (true) {
                    if (it.hasNext()) {
                        ContactsDepartmentInfo next = it.next();
                        if ((next.getId() + "").equals(contactsDepartmentInfo.getId())) {
                            (this.f92986E ? this.f93012o : this.f93013p).remove(next);
                        }
                    }
                }
            }
        }
        List<ContactPersonInfo> listM98388b = C24173f.m98388b(this.f92999b);
        ContactPersonInfo contactPersonInfo = this.f93001d;
        if (contactPersonInfo != null) {
            listM98388b.add(contactPersonInfo);
        }
        if (!listM98388b.isEmpty()) {
            for (ContactPersonInfo contactPersonInfo2 : listM98388b) {
                Iterator<ContactPersonInfo> it2 = this.f93011n.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ContactPersonInfo next2 = it2.next();
                        if (TextUtils.equals(next2.getUid(), contactPersonInfo2.getUid())) {
                            this.f93011n.remove(next2);
                            break;
                        }
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public String m100134c() {
        return this.f93023z;
    }

    /* renamed from: d */
    public Map<String, DeptItemView> m100135d() {
        return this.f92987F;
    }

    /* renamed from: e */
    public int m100136e() {
        return this.f93007j;
    }

    /* renamed from: f */
    public List<ContactsDepartmentInfo> m100137f() {
        return this.f93000c;
    }

    /* renamed from: g */
    public List<ContactPersonGroup> m100138g() {
        return this.f92999b;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int groupPosition, int childPosition) {
        ArrayList<ContactPersonInfo> personList;
        if (groupPosition < this.f93007j) {
            Object obj = this.f93008k[groupPosition];
            List<ContactsDepartmentInfo> list = this.f93000c;
            if (obj != list) {
                return this.f93001d;
            }
            if (list == null || list.size() <= 0) {
                C6335d.m22919d().m23008u().mo22911w(f92981Q, "getChild 1 may empty");
                return new ArrayList();
            }
            List<ContactsDepartmentInfo> list2 = this.f93000c;
            return list2.get(childPosition % list2.size());
        }
        List<ContactPersonGroup> list3 = this.f92999b;
        if (list3 == null || list3.size() <= 0) {
            personList = null;
        } else {
            personList = this.f92999b.get((groupPosition - this.f93007j) % this.f92999b.size()).getPersonList();
        }
        if (personList != null && personList.size() > 0) {
            return personList.get(childPosition % personList.size());
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        C6335d.m22919d().m23008u().mo22911w(f92981Q, "getChild 2 may empty");
        return contactPersonInfo;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int groupPosition, int childPosition) {
        return (groupPosition * 1000) + childPosition;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        int i11 = this.f93007j;
        if (groupPosition >= i11) {
            return this.f92999b.get((groupPosition - i11) % this.f92999b.size()).getPersonList().size();
        }
        Object obj = this.f93008k[groupPosition];
        List<ContactsDepartmentInfo> list = this.f93000c;
        if (obj == list) {
            return list.size();
        }
        return 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int groupPosition) {
        if (groupPosition < this.f93007j) {
            return this.f93008k[groupPosition];
        }
        List<ContactPersonGroup> list = this.f92999b;
        return this.f92999b.get((list == null || list.size() <= 0) ? 0 : (groupPosition - this.f93007j) % this.f92999b.size());
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f92999b.size() + this.f93007j;
    }

    /* renamed from: h */
    public Map<Integer, Integer> m100139h() {
        return this.f92992K;
    }

    /* renamed from: i */
    public View mo72667i(final ContactPersonInfo personInfo, View convertView) {
        if (convertView == null || !(convertView instanceof PersonItemView)) {
            convertView = LayoutInflater.from(this.f92998a).inflate(C24133R.layout.item_person, (ViewGroup) null);
        }
        PersonItemView personItemView = (PersonItemView) convertView;
        personItemView.setContactMark(this.f92985D);
        if ((this.f92993L + "").equals(this.f93016s)) {
            this.f93022y = true;
            if (TextUtils.equals(this.f92993L + "", personInfo.getUid())) {
                this.f93022y = false;
            }
        }
        if (!this.f92995N && this.f92991J && this.f93005h == C10883e.f36889x) {
            personItemView.m100297i(false, this.f93022y);
        } else {
            personItemView.m100297i(false, this.f92991J ? false : personInfo.isCanDel());
        }
        m100116K(personItemView, personInfo);
        personItemView.f93309h.setVisibility(8);
        personItemView.f93314m.setVisibility(8);
        if (this.f93004g == C10883e.f36859i) {
            personItemView.m100297i(false, false);
            personItemView.f93309h.setVisibility(8);
            personItemView.f93314m.setVisibility(8);
        }
        personItemView.setPersonItemListener(new i());
        if ("contrast".equals(this.f93023z)) {
            personItemView.setSelect(false);
        } else {
            personItemView.setSelect(this.f93002e);
        }
        if (this.f93006i == 5) {
            personItemView.f93305d.setVisibility(8);
        }
        personItemView.setHasSearch(this.f92991J);
        personItemView.m100296h(personInfo, 0, this.f92993L, this.f93021x);
        personItemView.m100292d(false);
        if (!this.f93002e) {
            personItemView.f93316o.setVisibility(8);
            personItemView.f93317p.setVisibility(0);
            return personItemView;
        }
        personItemView.f93316o.setVisibility(0);
        personItemView.f93317p.setVisibility(8);
        if (this.f92983B == 1 && TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), personInfo.getPuid())) {
            personItemView.f93305d.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
            return personItemView;
        }
        if (mo100104m(personInfo.getPuid(), 1)) {
            personItemView.f93305d.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
            return personItemView;
        }
        if (mo100104m(personInfo.getPuid(), 0)) {
            personItemView.f93305d.setChecked(true);
            personItemView.f93305d.setButtonDrawable(C25727R.drawable.group_member_checked);
            return personItemView;
        }
        personItemView.f93305d.setChecked(false);
        personItemView.f93305d.setButtonDrawable(C25727R.drawable.state_unchecked);
        return personItemView;
    }

    /* renamed from: k */
    public boolean m100141k() {
        List<ContactPersonInfo> listM98388b = C24173f.m98388b(this.f92999b);
        ContactPersonInfo contactPersonInfo = this.f93001d;
        if (contactPersonInfo != null) {
            listM98388b.add(contactPersonInfo);
        }
        if (!listM98388b.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listM98388b);
            arrayList.removeAll(this.f92997P);
            return arrayList.size() > 0;
        }
        if (!this.f92986E) {
            return false;
        }
        List<ContactsDepartmentInfo> list = this.f93000c;
        boolean z11 = (list == null || list.isEmpty()) ? false : true;
        if (z11) {
            for (ContactsDepartmentInfo contactsDepartmentInfo : this.f93000c) {
                if (contactsDepartmentInfo != null && C26117w.m106852d(contactsDepartmentInfo.getFid(), "-1")) {
                    return false;
                }
            }
        }
        return z11;
    }

    /* renamed from: n */
    public final boolean m100143n() {
        return this.f92982A == ChooseContactsPersonnelActivity.f91771b;
    }

    /* renamed from: o */
    public boolean m100144o() {
        return this.f92986E;
    }

    /* renamed from: q */
    public boolean m100146q(boolean removeFixed) {
        ArrayList<ContactPersonInfo> arrayList;
        List<ContactsDepartmentInfo> list = this.f93000c;
        if (list != null && !list.isEmpty()) {
            if (m100143n() || this.f92986E) {
                ArrayList<ContactsDepartmentInfo> arrayList2 = this.f93012o;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    for (ContactsDepartmentInfo contactsDepartmentInfo : this.f93000c) {
                        Iterator<ContactsDepartmentInfo> it = this.f93012o.iterator();
                        while (it.hasNext()) {
                            if ((it.next().getId() + "").equals(contactsDepartmentInfo.getId())) {
                                break;
                            }
                        }
                    }
                }
                return false;
            }
            ArrayList<ContactsDepartmentInfo> arrayList3 = this.f93013p;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (ContactsDepartmentInfo contactsDepartmentInfo2 : this.f93000c) {
                    Iterator<ContactsDepartmentInfo> it2 = this.f93013p.iterator();
                    while (it2.hasNext()) {
                        if ((it2.next().getId() + "").equals(contactsDepartmentInfo2.getId())) {
                            break;
                        }
                    }
                }
            }
            return false;
        }
        List<ContactPersonInfo> listM98388b = C24173f.m98388b(this.f92999b);
        ContactPersonInfo contactPersonInfo = this.f93001d;
        if (contactPersonInfo != null) {
            listM98388b.add(contactPersonInfo);
        }
        if (listM98388b.isEmpty()) {
            return true;
        }
        ArrayList<ContactPersonInfo> arrayList4 = this.f93011n;
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            ArrayList<ContactPersonInfo> arrayList5 = new ArrayList();
            arrayList5.addAll(listM98388b);
            if (removeFixed && (arrayList = this.f92997P) != null) {
                arrayList5.removeAll(arrayList);
            }
            for (ContactPersonInfo contactPersonInfo2 : arrayList5) {
                Iterator<ContactPersonInfo> it3 = this.f93011n.iterator();
                while (it3.hasNext()) {
                    ContactPersonInfo next = it3.next();
                    if (!C26117w.m106867s(next.getPuid()) && !C26117w.m106867s(contactPersonInfo2.getPuid())) {
                        if (TextUtils.equals(next.getPuid(), contactPersonInfo2.getPuid())) {
                            break;
                        }
                    } else {
                        if (TextUtils.equals(next.getUid(), contactPersonInfo2.getUid())) {
                            break;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: r */
    public void m100147r() {
        List<ContactsDepartmentInfo> list = this.f93000c;
        if (list != null && !list.isEmpty()) {
            for (ContactsDepartmentInfo contactsDepartmentInfo : this.f93000c) {
                Iterator<ContactsDepartmentInfo> it = (this.f92986E ? this.f93012o : this.f93013p).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if ((it.next().getId() + "").equals(contactsDepartmentInfo.getId())) {
                            break;
                        }
                    } else {
                        (this.f92986E ? this.f93012o : this.f93013p).add(contactsDepartmentInfo);
                    }
                }
            }
        }
        List<ContactPersonInfo> listM98388b = C24173f.m98388b(this.f92999b);
        ContactPersonInfo contactPersonInfo = this.f93001d;
        if (contactPersonInfo != null) {
            listM98388b.add(contactPersonInfo);
        }
        if (!listM98388b.isEmpty()) {
            ArrayList<ContactPersonInfo> arrayList = new ArrayList();
            arrayList.addAll(listM98388b);
            ArrayList<ContactPersonInfo> arrayList2 = this.f92997P;
            if (arrayList2 != null) {
                arrayList.removeAll(arrayList2);
            }
            for (ContactPersonInfo contactPersonInfo2 : arrayList) {
                Iterator<ContactPersonInfo> it2 = this.f93011n.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        this.f93011n.add(contactPersonInfo2);
                        break;
                    }
                    ContactPersonInfo next = it2.next();
                    if (!TextUtils.isEmpty(next.getPuid()) && !TextUtils.isEmpty(contactPersonInfo2.getPuid())) {
                        if (next.getPuid().equals(contactPersonInfo2.getPuid())) {
                            break;
                        }
                    } else {
                        if (TextUtils.equals(next.getUid(), contactPersonInfo2.getUid())) {
                            break;
                        }
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m100148s(int contactMark) {
        this.f92985D = contactMark;
    }

    /* renamed from: t */
    public void m100149t(String pContrastFrom) {
        this.f93023z = pContrastFrom;
    }

    /* renamed from: u */
    public void m100150u(int id2) {
        this.f92993L = id2;
    }

    /* renamed from: v */
    public void m100151v(p deleteItemListener) {
        this.f93010m = deleteItemListener;
    }

    /* renamed from: w */
    public void m100152w(Map<Integer, Integer> map) {
        this.f92992K = map;
    }

    /* renamed from: x */
    public void m100153x(int stype) {
        this.f92990I = stype;
    }

    /* renamed from: y */
    public void m100154y(C24183b mFollowStatusManager) {
        this.f93020w = mFollowStatusManager;
    }

    /* renamed from: z */
    public void m100155z(int from) {
        this.f93004g = from;
    }

    public C24493t(Context mContext) {
        this.f92998a = mContext;
        this.f93014q = C24207u.m98746M(mContext);
        try {
            this.f93016s = AccountManager.m97946E().m97969F().getUid();
        } catch (NumberFormatException unused) {
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent) {
        int i11;
        int i12;
        Object child = getChild(groupPosition, childPosition);
        if (child instanceof ContactsDepartmentInfo) {
            ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) child;
            if (C26117w.m106852d(contactsDepartmentInfo.getFid(), "-1000")) {
                if (convertView == null || !(convertView instanceof DeptItemChatGroupView)) {
                    convertView = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.item_dept_chat_group, (ViewGroup) null);
                }
                DeptItemChatGroupView deptItemChatGroupView = (DeptItemChatGroupView) convertView;
                deptItemChatGroupView.setDepartmentInfo(contactsDepartmentInfo);
                deptItemChatGroupView.setOnOpenChatGroupListener(new g());
                return convertView;
            }
            if (convertView == null || !(convertView instanceof DeptItemView)) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.item_contacts_dept, (ViewGroup) null);
            }
            DeptItemView deptItemView = (DeptItemView) convertView;
            deptItemView.m100246d(contactsDepartmentInfo, this.f93002e);
            this.f93021x = true;
            if (isLastChild) {
                deptItemView.f93180p.setVisibility(0);
            } else {
                deptItemView.f93180p.setVisibility(0);
            }
            if (contactsDepartmentInfo.getLevel() == 1) {
                if (this.f92989H == 2 && this.f93005h == C10883e.f36889x) {
                    if (this.f93002e || this.f92994M == 11 || C39327a.f143047y) {
                        deptItemView.f93179o.setVisibility(0);
                    }
                } else if (this.f93002e || this.f92994M == 11 || C39327a.f143047y) {
                    deptItemView.f93179o.setVisibility(0);
                }
            } else if (this.f93005h == C10883e.f36889x || this.f93002e || this.f92994M == 11 || C39327a.f143047y) {
                deptItemView.f93179o.setVisibility(0);
            }
            if (this.f93006i == 5) {
                if (m100139h() != null && m100139h().get(Integer.valueOf(childPosition)).intValue() == 1) {
                    deptItemView.f93179o.setText("");
                    deptItemView.f93179o.setVisibility(8);
                } else {
                    deptItemView.f93179o.setText("");
                    deptItemView.f93179o.setVisibility(0);
                }
            }
            m100115J(deptItemView, contactsDepartmentInfo);
            if (this.f93002e && (i12 = this.f93004g) != C10883e.f36863k && i12 != C10883e.f36869n) {
                deptItemView.f93178n.setOnClickListener(new h(deptItemView));
            }
            if (this.f93004g == C10883e.f36865l) {
                deptItemView.f93179o.setVisibility(8);
            }
            if (contactsDepartmentInfo.isCanDel()) {
                deptItemView.m100247e(true, true, true, true);
                deptItemView.f93173i.setText(C25727R.string.common_delete);
            } else if (contactsDepartmentInfo.getCustom() == 1) {
                deptItemView.m100247e(false, true, true, true);
                deptItemView.f93173i.setText(C25727R.string.grouplist_Quit);
            } else {
                deptItemView.m100247e(false, false, true, false);
            }
            if (this.f93004g == C10883e.f36859i) {
                deptItemView.m100247e(false, false, true, false);
            }
            if (this.f93019v) {
                deptItemView.m100247e(true, true, false, true);
                deptItemView.f93173i.setText(C25727R.string.common_delete);
            }
            if (this.f92989H == 2 && this.f93005h == C10883e.f36889x) {
                if (contactsDepartmentInfo.getDeptConfig() != null && !TextUtils.isEmpty(contactsDepartmentInfo.getDeptConfig().getCircleid())) {
                    deptItemView.f93176l.setText("小组");
                }
                if (contactsDepartmentInfo.getCustom() == 1 && contactsDepartmentInfo.getCreatorid() == deptItemView.f93170f) {
                    boolean z11 = this.f92991J;
                    deptItemView.m100248f(true, !z11, false, 1, !z11);
                } else if (m100143n()) {
                    deptItemView.m100248f(false, false, false, 1, false);
                } else {
                    boolean z12 = this.f92991J;
                    deptItemView.m100248f(false, !z12, false, 1, !z12);
                }
            } else if (this.f93005h != C10883e.f36889x) {
                deptItemView.m100248f(false, false, false, 1, false);
            }
            if (this.f93002e && !this.f93003f && (i11 = this.f93004g) != C10883e.f36863k && i11 != C10883e.f36869n) {
                deptItemView.setSelect(true);
                if (m100142l(contactsDepartmentInfo.getId(), 1)) {
                    deptItemView.f93177m.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                    deptItemView.f93177m.setClickable(false);
                } else if (m100142l(contactsDepartmentInfo.getId(), 0)) {
                    deptItemView.m100245c(true);
                    deptItemView.f93177m.setButtonDrawable(C25727R.drawable.group_member_checked);
                } else {
                    deptItemView.m100245c(false);
                    deptItemView.f93177m.setButtonDrawable(C25727R.drawable.state_unchecked);
                }
            } else {
                deptItemView.setSelect(false);
            }
            this.f92987F.put(contactsDepartmentInfo.getName(), deptItemView);
            return deptItemView;
        }
        return mo72667i((ContactPersonInfo) child, convertView);
    }

    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
        Object group = getGroup(groupPosition);
        if (group instanceof ContactPersonGroup) {
            ContactPersonGroup contactPersonGroup = (ContactPersonGroup) group;
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.item_person_group, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(C24133R.id.itemContainer);
            if (m100143n()) {
                viewFindViewById.setVisibility(8);
                return viewInflate;
            }
            viewFindViewById.setVisibility(0);
            TextView textView = (TextView) viewInflate.findViewById(C24133R.id.tv_label);
            textView.setFocusable(false);
            textView.setFocusableInTouchMode(false);
            textView.setImportantForAccessibility(2);
            View viewFindViewById2 = viewInflate.findViewById(C24133R.id.v_line);
            if (contactPersonGroup.getPersonList() != null && contactPersonGroup.getPersonList().size() == 0) {
                viewFindViewById.setVisibility(8);
            } else {
                viewFindViewById.setVisibility(0);
            }
            textView.setText(contactPersonGroup.getHeadPinyin());
            textView.setBackgroundColor(this.f92984C);
            View viewFindViewById3 = viewInflate.findViewById(C24133R.id.ll_label0);
            viewFindViewById3.setFocusable(false);
            viewFindViewById3.setFocusableInTouchMode(false);
            viewFindViewById3.setImportantForAccessibility(2);
            if (this.f93015r && this.f93018u && groupPosition == this.f93007j) {
                if (C26117w.m106867s(contactPersonGroup.getHeadPinyin())) {
                    textView.setVisibility(8);
                    viewFindViewById2.setVisibility(8);
                    viewFindViewById3.setVisibility(8);
                    return viewInflate;
                }
                viewFindViewById3.setVisibility(8);
                return viewInflate;
            }
            if (C26117w.m106867s(contactPersonGroup.getHeadPinyin())) {
                viewFindViewById.setVisibility(8);
                return viewInflate;
            }
            viewFindViewById3.setVisibility(8);
            return viewInflate;
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(C24133R.layout.item_dept_group, (ViewGroup) null);
        viewInflate2.findViewById(C24133R.id.itemContainer).setVisibility(8);
        if (this.f93005h == C10883e.f36889x) {
        }
        if ((!this.f93017t || !this.f93015r || this.f93008k[groupPosition] != this.f93000c) && this.f93018u && this.f93015r) {
            Object obj = this.f93008k[groupPosition];
        }
        return viewInflate2;
    }

    @Override // android.widget.BaseExpandableListAdapter
    public void notifyDataSetChanged() {
        m100140j();
        super.notifyDataSetChanged();
    }
}
