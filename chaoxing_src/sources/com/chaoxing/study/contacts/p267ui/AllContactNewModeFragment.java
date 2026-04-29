package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.contacts.widget.ContactsPersonList;
import com.chaoxing.study.contacts.widget.DeptItemHomeView;
import com.chaoxing.study.contacts.widget.PersonItemView;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import is.C34957c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p584ft.C33147g;
import p693js.C35187a;
import p693js.C35188b;
import p693js.C35189c;
import p790ns.C38006a;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AllContactNewModeFragment extends ContactPersonFragment implements AbsListView.OnScrollListener {

    /* renamed from: H3 */
    public static final String f91493H3 = "AllContactNewModeFragment";

    /* renamed from: B3 */
    public ContactsDepartmentInfo f91495B3;

    /* renamed from: p3 */
    public ViewGroup f91501p3;

    /* renamed from: r3 */
    public List<MultipleUnitsInfo> f91503r3;

    /* renamed from: s3 */
    public View f91504s3;

    /* renamed from: t3 */
    public View f91505t3;

    /* renamed from: u3 */
    public DeptItemHomeView f91506u3;

    /* renamed from: v3 */
    public DeptItemHomeView f91507v3;

    /* renamed from: w3 */
    public View f91508w3;

    /* renamed from: x3 */
    public View f91509x3;

    /* renamed from: y3 */
    public View f91510y3;

    /* renamed from: z3 */
    public View f91511z3;

    /* renamed from: q3 */
    public boolean f91502q3 = false;

    /* renamed from: A3 */
    public boolean f91494A3 = false;

    /* renamed from: C3 */
    public boolean f91496C3 = false;

    /* renamed from: D3 */
    public boolean f91497D3 = false;

    /* renamed from: E3 */
    public boolean f91498E3 = false;

    /* renamed from: F3 */
    public List<ContactPersonInfo> f91499F3 = Collections.synchronizedList(new ArrayList());

    /* renamed from: G3 */
    public int f91500G3 = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$a */
    public class C24235a extends C26058b {
        public C24235a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(AllContactNewModeFragment.this.f91875b0) || AllContactNewModeFragment.this.getActivity() == null) {
                return;
            }
            AllContactNewModeFragment allContactNewModeFragment = AllContactNewModeFragment.this;
            allContactNewModeFragment.f91494A3 = true;
            allContactNewModeFragment.f91883e.m107113g();
            AllContactNewModeFragment.this.m99043Wd();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$b */
    public class C24236b extends C26058b {
        public C24236b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(AllContactNewModeFragment.this.f91875b0) || AllContactNewModeFragment.this.getActivity() == null) {
                return;
            }
            AllContactNewModeFragment allContactNewModeFragment = AllContactNewModeFragment.this;
            allContactNewModeFragment.f91494A3 = true;
            allContactNewModeFragment.f91883e.m107113g();
            AllContactNewModeFragment.this.m99043Wd();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            AllContactNewModeFragment.this.f91889g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$c */
    public class C24237c implements InterfaceC24110v {
        public C24237c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            AllContactNewModeFragment.this.m99036Jd();
            AllContactNewModeFragment.this.m99042Vd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$d */
    public class C24238d implements InterfaceC40499d<List<ContactsDepartmentInfo>> {
        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactsDepartmentInfo> contactsDepartmentInfos) {
            AllContactNewModeFragment allContactNewModeFragment;
            ContactsPersonList contactsPersonList;
            if (contactsDepartmentInfos == null || contactsDepartmentInfos.isEmpty()) {
                C6335d.m22919d().m23008u().mo22909i(AllContactNewModeFragment.f91493H3, "loadContactDepartment contactsDepartmentInfos is empty");
                if (AllContactNewModeFragment.this.f91504s3 == null || !AllContactNewModeFragment.this.f91497D3 || (contactsPersonList = (allContactNewModeFragment = AllContactNewModeFragment.this).f91883e) == null) {
                    return;
                }
                contactsPersonList.removeHeaderView(allContactNewModeFragment.f91504s3);
                AllContactNewModeFragment.this.f91497D3 = false;
                AllContactNewModeFragment.this.f91504s3.setVisibility(8);
                return;
            }
            if (AllContactNewModeFragment.this.f91504s3 != null && !AllContactNewModeFragment.this.f91497D3) {
                AllContactNewModeFragment allContactNewModeFragment2 = AllContactNewModeFragment.this;
                allContactNewModeFragment2.f91883e.addHeaderView(allContactNewModeFragment2.f91504s3);
                AllContactNewModeFragment.this.f91497D3 = true;
                AllContactNewModeFragment.this.f91504s3.setFocusable(false);
                AllContactNewModeFragment.this.f91504s3.setFocusableInTouchMode(false);
                AllContactNewModeFragment.this.f91504s3.setImportantForAccessibility(2);
            }
            AllContactNewModeFragment.this.f91504s3.setVisibility(0);
        }

        public C24238d() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$e */
    public class C24239e implements InterfaceC40498c<List<ContactsDepartmentInfo>> {
        public C24239e() {
        }

        /* renamed from: a */
        public List<ContactsDepartmentInfo> m99048a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactsDepartmentInfo> listM139826w = C35187a.m139803v(AllContactNewModeFragment.this.getContext()).m139826w(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM139826w;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactsDepartmentInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactsDepartmentInfo> listM99048a = m99048a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM99048a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$f */
    public class RunnableC24240f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24240f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(AllContactNewModeFragment.f91493H3, "onResume delay updateRootListView.");
            AllContactNewModeFragment.this.mo98919od(true);
            ContactPersonFragment.f91800n3 = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$g */
    public class C24241g implements InterfaceC40499d<List<MultipleUnitsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f91517a;

        public C24241g(final InterfaceC24110v val$operable) {
            this.f91517a = val$operable;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<MultipleUnitsInfo> multipleUnitsInfos) {
            AllContactNewModeFragment.this.f91503r3 = multipleUnitsInfos;
            AllContactNewModeFragment.this.f91501p3.removeAllViews();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (AllContactNewModeFragment.this.f91503r3 == null || AllContactNewModeFragment.this.f91503r3.size() <= 0) {
                C6335d.m22919d().m23008u().mo22911w(AllContactNewModeFragment.f91493H3, "initViewGroup list_mu is empty");
            } else {
                AllContactNewModeFragment.this.f91501p3.addView(AllContactNewModeFragment.this.f91508w3);
                AllContactNewModeFragment.this.f91502q3 = true;
                for (int i11 = 0; i11 < AllContactNewModeFragment.this.f91503r3.size(); i11++) {
                    AllContactNewModeFragment allContactNewModeFragment = AllContactNewModeFragment.this;
                    AllContactNewModeFragment.this.f91501p3.addView(allContactNewModeFragment.m99040Qd(((MultipleUnitsInfo) allContactNewModeFragment.f91503r3.get(i11)).getName(), ((MultipleUnitsInfo) AllContactNewModeFragment.this.f91503r3.get(i11)).getFid()), layoutParams);
                }
            }
            InterfaceC24110v interfaceC24110v = this.f91517a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$h */
    public class C24242h implements InterfaceC40498c<List<MultipleUnitsInfo>> {
        public C24242h() {
        }

        /* renamed from: a */
        public List<MultipleUnitsInfo> m99050a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MultipleUnitsInfo> listM139835j = C35188b.m139832k(AllContactNewModeFragment.this.getContext()).m139835j();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM139835j;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<MultipleUnitsInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MultipleUnitsInfo> listM99050a = m99050a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM99050a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$i */
    public class ViewOnClickListenerC24243i implements View.OnClickListener {
        public ViewOnClickListenerC24243i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AllContactNewModeFragment.this.m99018Kd((DeptItemHomeView) v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$j */
    public class C24244j implements InterfaceC24110v {
        public C24244j() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            AllContactNewModeFragment.this.m99036Jd();
            AllContactNewModeFragment.this.m99042Vd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$k */
    public class C24245k extends C26058b {
        public C24245k() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            super.onPostExecute(obj);
            AllContactNewModeFragment.this.mo98947Hb(1);
            View view = AllContactNewModeFragment.this.f91889g;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$l */
    public class C24246l extends C26058b {
        public C24246l() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            AllContactNewModeFragment.this.f91857V.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$m */
    public class C24247m implements InterfaceC40499d<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f91524a;

        public C24247m(final List val$personInfoList) {
            this.f91524a = val$personInfoList;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactPersonInfo> contactPersonInfos) {
            if (contactPersonInfos != null && !contactPersonInfos.isEmpty()) {
                C6335d.m22919d().m23008u().mo22909i(AllContactNewModeFragment.f91493H3, "-----loadSameUnitPersonFromChat-----" + contactPersonInfos.size());
                for (ContactPersonInfo contactPersonInfo : contactPersonInfos) {
                    Iterator it = this.f91524a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            this.f91524a.add(contactPersonInfo);
                            break;
                        }
                        ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) it.next();
                        if (TextUtils.equals(contactPersonInfo.getPuid(), contactPersonInfo2.getPuid()) || TextUtils.equals(contactPersonInfo.getUid(), contactPersonInfo2.getUid())) {
                            break;
                        }
                    }
                }
            }
            if (this.f91524a.isEmpty()) {
                AllContactNewModeFragment.this.f91495B3.setShowContact(false);
            } else {
                AllContactNewModeFragment.this.f91495B3.setShowContact(true);
            }
            AllContactNewModeFragment.this.f91883e.setListPerson(this.f91524a);
            AllContactNewModeFragment.this.f91499F3.clear();
            AllContactNewModeFragment.this.f91499F3.addAll(this.f91524a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewModeFragment$n */
    public class C24248n implements InterfaceC40498c<List<ContactPersonInfo>> {
        public C24248n() {
        }

        /* renamed from: a */
        public List<ContactPersonInfo> m99052a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Map<String, EMConversation> allConversations = EMClient.getInstance().chatManager().getAllConversations();
            if (allConversations != null) {
                Set<String> setKeySet = allConversations.keySet();
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = setKeySet.iterator();
                while (it.hasNext()) {
                    EMConversation eMConversation = allConversations.get(it.next());
                    if (!eMConversation.isGroup() && !arrayList.contains(eMConversation.conversationId())) {
                        arrayList.add(eMConversation.conversationId());
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(AllContactNewModeFragment.this.f91875b0).m139874Q((String) it2.next());
                    if (contactPersonInfoM139874Q != null) {
                        arrayList2.add(contactPersonInfoM139874Q);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList2;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonInfo> listM99052a = m99052a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM99052a;
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Fc */
    public void mo99034Fc() {
        this.f91496C3 = false;
        m99024Xd();
    }

    /* renamed from: Nd */
    public final View m99038Nd(int visibleItemCount) {
        for (int i11 = 0; i11 < visibleItemCount && i11 < this.f91883e.getChildCount(); i11++) {
            View childAt = this.f91883e.getChildAt(i11);
            if (childAt != null && (childAt instanceof PersonItemView)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kd */
    public void m99018Kd(DeptItemHomeView deptItemView) {
        if (C33147g.m134601b(500L)) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (deptItemView == this.f91506u3) {
            m99017Id();
        } else if (deptItemView == this.f91507v3) {
            arguments.putString("title", mo98915Vb(C24133R.string.pcenter_message_courses_metaken));
            C8107h.m31050e(this, MyCourseFragment.class, arguments, 1);
        }
    }

    /* renamed from: Md */
    private void m99019Md() {
        if (this.f91818F == C10883e.f36861j || this.f91887f1 == 11) {
            this.f91847Q.setVisibility(8);
            return;
        }
        if (this.f91907m) {
            this.f91847Q.setVisibility(0);
        } else if (C39327a.f143048z) {
            this.f91847Q.setVisibility(0);
        } else {
            this.f91847Q.setVisibility(8);
        }
    }

    /* renamed from: Rd */
    private LinearLayout m99021Rd() {
        LinearLayout linearLayout = new LinearLayout(this.f91875b0);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    /* renamed from: Sd */
    private LinearLayout m99022Sd(LayoutInflater inflater, boolean isAdd) {
        LinearLayout linearLayout = new LinearLayout(this.f91875b0);
        linearLayout.setOrientation(1);
        this.f91507v3 = m99020Pd(mo98915Vb(C24133R.string.pcenter_message_courses_metaken));
        this.f91506u3 = m99020Pd(mo98915Vb(C24133R.string.pcenter_message_SendWeChat_SelectGroupme));
        View viewInflate = inflater.inflate(C24133R.layout.item_dept_group, (ViewGroup) null);
        this.f91510y3 = viewInflate;
        this.f91511z3 = inflater.inflate(C24133R.layout.item_dept_group_line, (ViewGroup) null);
        new LinearLayout.LayoutParams(-1, -2);
        return linearLayout;
    }

    /* renamed from: Xd */
    private void m99024Xd() {
        C24207u.m98746M(this.f91875b0).m98828p0(new C24236b());
    }

    /* renamed from: Zd */
    public static AllContactNewModeFragment m99025Zd(Bundle args) {
        AllContactNewModeFragment allContactNewModeFragment = new AllContactNewModeFragment();
        allContactNewModeFragment.setArguments(args);
        return allContactNewModeFragment;
    }

    /* renamed from: Jd */
    public final void m99036Jd() {
        if (this.f91501p3 == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "addUnitHeaderView...");
        List<MultipleUnitsInfo> list = this.f91503r3;
        if (list == null || list.size() <= 0) {
            C6335d.m22919d().m23008u().mo22909i(f91493H3, "list_mu is empty");
            if (this.f91498E3) {
                this.f91498E3 = false;
                this.f91883e.removeHeaderView(this.f91501p3);
                return;
            }
            return;
        }
        if (!this.f91498E3) {
            this.f91883e.addHeaderView(this.f91501p3);
            this.f91498E3 = true;
        }
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "list_mu = " + this.f91503r3.size());
        this.f91501p3.setVisibility(0);
    }

    /* renamed from: Ld */
    public final void m99037Ld(DeptItemHomeView deptItemView, String fid) {
        if (C33147g.m134601b(500L)) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "clickHeaderItem fid=" + fid);
        if (TextUtils.equals(fid, "-1")) {
            Bundle arguments = getArguments();
            Bundle bundle = arguments == null ? new Bundle() : new Bundle(arguments);
            bundle.putBoolean("showDeptList", true);
            bundle.putBoolean("showSearchHeader", true);
            bundle.remove("dept");
            bundle.remove(C10883e.f36847c);
            bundle.remove("newTeamDept");
            C38006a.m156581c(ContactPersonFragment.f91794h3);
            C8107h.m31050e(this, ContactPersonFragment.class, bundle, 1);
            return;
        }
        Bundle arguments2 = getArguments();
        Bundle bundle2 = arguments2 == null ? new Bundle() : new Bundle(arguments2);
        bundle2.putBoolean("showDeptList", true);
        bundle2.putBoolean("showSearchHeader", true);
        bundle2.remove("dept");
        bundle2.remove(C10883e.f36847c);
        bundle2.remove("newTeamDept");
        bundle2.putString("topTitle", deptItemView.f93155b.getText().toString());
        bundle2.putString("fid_mu", fid);
        C38006a.m156581c(ContactPersonFragment.f91794h3);
        C8107h.m31050e(this, ContactPersonFragment.class, bundle2, 1);
    }

    /* renamed from: Od */
    public final void m99039Od() {
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        this.f91495B3 = contactsDepartmentInfo;
        contactsDepartmentInfo.setFid("-1000");
        this.f91495B3.setName(getString(C24133R.string.pcenter_notes_group_addmember_MyGrouChatme));
    }

    /* renamed from: Ud */
    public final boolean m99041Ud(String unitFid) {
        List<MultipleUnitsInfo> list = this.f91503r3;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<MultipleUnitsInfo> it = this.f91503r3.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().getFid(), unitFid)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Wd */
    public void m99043Wd() {
        List<ContactPersonInfo> listM98793N = C24207u.m98746M(this.f91875b0).m98793N(1);
        if (listM98793N.isEmpty() && !this.f91494A3) {
            m99045ae();
            return;
        }
        if (!listM98793N.isEmpty()) {
            for (int size = listM98793N.size() - 1; size >= 0; size--) {
                ContactPersonInfo contactPersonInfo = listM98793N.get(size);
                if (contactPersonInfo.getEachother() != 1) {
                    listM98793N.remove(contactPersonInfo);
                }
            }
        }
        C24183b.m98425j(this.f91875b0).m98435n(listM98793N, new C24246l());
        if (listM98793N.isEmpty()) {
            this.f91495B3.setShowContact(false);
        } else {
            this.f91495B3.setShowContact(true);
        }
        this.f91883e.setListPerson(listM98793N);
        this.f91499F3.clear();
        this.f91499F3.addAll(listM98793N);
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "-----loadListData-----" + listM98793N.size());
        m99044Yd(listM98793N);
    }

    /* renamed from: ae */
    public void m99045ae() {
        C24207u.m98746M(this.f91875b0).m98826n0(new C24235a());
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: bd */
    public void mo98916bd(boolean isShow) {
        this.f91836L.setVisibility(8);
        if (isShow) {
            if (this.f91907m) {
                if (this.f91937w) {
                    this.f91847Q.setVisibility(8);
                    return;
                } else {
                    m99019Md();
                    return;
                }
            }
            m99019Md();
            this.f91847Q.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f91847Q.setText(mo98915Vb(C24133R.string.pcenter_new_team));
            this.f91847Q.setTextSize(15.0f);
            if (isAdded()) {
                this.f91847Q.setTextColor(getResources().getColor(C24133R.color.blue_0099ff));
            }
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (this.f91865X1.getVisibility() != 0 || this.f91865X1.getParent() == null) {
            return;
        }
        View viewM99038Nd = m99038Nd(visibleItemCount);
        View view2 = (View) this.f91865X1.getParent();
        if (this.f91500G3 <= 0) {
            this.f91500G3 = this.f91865X1.getHeight();
        }
        if (viewM99038Nd == null) {
            this.f91865X1.setPadding(0, view2.getHeight(), 0, 0);
            return;
        }
        int top2 = viewM99038Nd.getTop();
        if (top2 >= 0 && top2 <= view2.getHeight()) {
            this.f91865X1.setPadding(0, top2, 0, 0);
        } else if (top2 < 0) {
            this.f91865X1.setPadding(0, 0, 0, 0);
        } else if (top2 > view2.getHeight()) {
            this.f91865X1.setPadding(0, view2.getHeight(), 0, 0);
        }
    }

    /* renamed from: Id */
    private void m99017Id() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putParcelableArrayList("selectedItems", new ArrayList<>());
        arguments.putString("title", mo98915Vb(C24133R.string.pcenter_message_SendWeChat_SelectGroupme));
        arguments.putBoolean("choiceModel", false);
        C40307a.m163717k().mo63312a(this.f91875b0, this, arguments, 1);
    }

    /* renamed from: Pd */
    private DeptItemHomeView m99020Pd(String text) {
        DeptItemHomeView deptItemHomeView = (DeptItemHomeView) LayoutInflater.from(getContext()).inflate(C24133R.layout.item_contacts_new_allmode, (ViewGroup) null);
        deptItemHomeView.m100240e(false, false, false);
        deptItemHomeView.setOnClickListener(new ViewOnClickListenerC24243i());
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setUsercount(-1);
        contactsDepartmentInfo.setName(text);
        deptItemHomeView.setDepartmentInfo(contactsDepartmentInfo);
        return deptItemHomeView;
    }

    /* renamed from: Td */
    private void m99023Td(InterfaceC24110v operable) {
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "initViewGroup");
        C40496a.m164886b().mo31222a(new C24242h()).mo31204a(this, new C24241g(operable));
    }

    /* renamed from: sd */
    public static /* synthetic */ void m99026sd(AllContactNewModeFragment allContactNewModeFragment, String str, View view) {
        allContactNewModeFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        allContactNewModeFragment.m99037Ld((DeptItemHomeView) view, str);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Hb */
    public void mo98947Hb(int pFromType) {
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "drawHeadView = " + pFromType + " ; fromNotice = " + this.f91870Z0 + ",fromType=" + this.f91873a1);
        super.mo98947Hb(pFromType);
        if (!isAdded()) {
            C6335d.m22919d().m23008u().mo22907e(f91493H3, "drawHeadView eee= isAdded");
        } else {
            if (this.f91870Z0 == 1 && this.f91873a1 == 1) {
                return;
            }
            m99023Td(new C24237c());
        }
    }

    /* renamed from: Hd */
    public final void m99035Hd() {
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "addChatDept..");
        if (this.f91866Y == null) {
            this.f91866Y = new ArrayList();
        }
        List<ContactPersonInfo> list = this.f91499F3;
        if (list != null && !list.isEmpty()) {
            this.f91495B3.setShowContact(true);
        } else {
            this.f91495B3.setShowContact(false);
        }
        if (!this.f91866Y.contains(this.f91495B3)) {
            this.f91866Y.add(this.f91495B3);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Oc */
    public void mo98951Oc(List<ContactsDepartmentInfo> list) {
        super.mo98951Oc(list);
        if (list != null && list.size() > 0) {
            this.f91853T.setVisibility(8);
            this.f91504s3.setVisibility(0);
            return;
        }
        this.f91836L.setBackground(null);
        this.f91836L.setVisibility(0);
        this.f91838M.setVisibility(8);
        this.f91853T.setText(mo98915Vb(C24133R.string.no_team_and_create));
        this.f91853T.setVisibility(8);
        this.f91504s3.setVisibility(8);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Pc */
    public void mo98914Pc(List<ContactPersonInfo> list) {
        super.mo98914Pc(list);
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "setListPersonData...");
        if (this.f91863X == 0) {
            if (this.f91501p3.getVisibility() == 8) {
                m99036Jd();
            }
        } else if (this.f91501p3.getVisibility() == 0) {
            this.f91501p3.setVisibility(8);
            this.f91883e.removeHeaderView(this.f91501p3);
        }
    }

    /* renamed from: Qd */
    public final DeptItemHomeView m99040Qd(String text, final String fid) {
        DeptItemHomeView deptItemHomeView = (DeptItemHomeView) LayoutInflater.from(getContext()).inflate(C24133R.layout.item_contacts_new_allmode, (ViewGroup) null);
        deptItemHomeView.m100240e(false, false, false);
        deptItemHomeView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AllContactNewModeFragment.m99026sd(this.f92898a, fid, view);
            }
        });
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setUsercount(-1);
        contactsDepartmentInfo.setName(text);
        deptItemHomeView.setDepartmentInfo(contactsDepartmentInfo);
        return deptItemHomeView;
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Vb */
    public String mo98915Vb(int id2) {
        if (isAdded()) {
            return this.f91875b0.getString(id2);
        }
        return "";
    }

    /* renamed from: Vd */
    public final void m99042Vd() {
        C40496a.m164886b().mo31222a(new C24239e()).mo31204a(this, new C24238d());
    }

    /* renamed from: Yd */
    public final void m99044Yd(List<ContactPersonInfo> personInfoList) {
        C40496a.m164886b().mo31222a(new C24248n()).mo31204a(this, new C24247m(personInfoList));
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: cd */
    public void mo98953cd(List<ContactsDepartmentInfo> list_depts) {
        super.mo98953cd(list_depts);
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "showNoDataView2..");
        View view = this.f91889g;
        if (view != null) {
            view.setVisibility(8);
        }
        if (list_depts != null && list_depts.size() > 0) {
            this.f91504s3.setVisibility(0);
        } else {
            this.f91504s3.setVisibility(8);
        }
        if (list_depts == null) {
            list_depts = new ArrayList<>();
        }
        m99035Hd();
        if (!this.f91496C3) {
            this.f91857V.m100113H(list_depts);
            this.f91857V.notifyDataSetChanged();
            this.f91496C3 = true;
            mo99046rc();
        } else {
            this.f91857V.m100113H(list_depts);
            this.f91883e.setListPerson(this.f91499F3);
            this.f91857V.notifyDataSetChanged();
        }
        List<ContactsDepartmentInfo> list = this.f91866Y;
        if (list != null && list.size() > 0) {
            return;
        }
        this.f91836L.setBackground(null);
        this.f91836L.setVisibility(0);
        this.f91838M.setVisibility(8);
        this.f91853T.setText(mo98915Vb(C24133R.string.no_team_and_create));
        this.f91853T.setVisibility(8);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: ic */
    public void mo98917ic() {
        super.mo98917ic();
        if (this.f91907m) {
            this.f91844P.setText(mo98915Vb(C24133R.string.myfriend_addmember));
        } else {
            this.f91844P.setText(mo98915Vb(C25727R.string.pcenter_message_Contacts));
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: mb */
    public void mo98918mb() {
        super.mo98918mb();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        C24493t c24493t = this.f91857V;
        if (c24493t != null) {
            c24493t.m100123R(getResources().getColor(C24133R.color.white));
            this.f91857V.m100148s(1);
        }
        ContactsPersonList contactsPersonList = this.f91883e;
        if (contactsPersonList != null) {
            contactsPersonList.setOnScrollListener(this);
        }
        m99039Od();
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "onActivityCreated from = " + this.f91818F);
        if (this.f91870Z0 != 1 || this.f91873a1 != 1) {
            m99023Td(new C24244j());
        }
        mo99046rc();
        this.f91857V.m100128X(false);
        this.f91847Q.setVisibility(8);
        this.f91855U.m98365h0(new C24245k());
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onAttach(Context activity) {
        super.onAttach(activity);
        this.f91875b0 = getActivity();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f91946z) {
            if (this.f91901k == null && !this.f91907m) {
                C34957c.m138837f().m138839b(this.f91875b0, 1);
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(getActivity(), (Class<?>) AllPersonSearchActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            C38006a.m156581c(ContactPersonFragment.f91794h3);
            arguments.putBoolean("showContacts", true);
            intent.putExtras(arguments);
            startActivityForResult(intent, 1);
        } else if (v11.getId() == C24133R.id.btnRight) {
            this.f91845P0 = false;
            m99415qb();
            C24204b.m98711d();
        } else {
            super.onClick(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f91501p3 = m99021Rd();
        View viewInflate = inflater.inflate(C24133R.layout.item_dept_group, (ViewGroup) null);
        this.f91508w3 = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(C24133R.id.tv_label);
        this.f91508w3.setFocusable(false);
        this.f91508w3.setFocusableInTouchMode(false);
        this.f91508w3.setImportantForAccessibility(2);
        textView.setText(mo98915Vb(C24133R.string.pcenter_notes_group_addmember_organization));
        textView.setFocusableInTouchMode(false);
        textView.setFocusable(false);
        textView.setImportantForAccessibility(2);
        textView.setCompoundDrawablesWithIntrinsicBounds(C24133R.drawable.icon_receiver_structure14, 0, 0, 0);
        textView.setCompoundDrawablePadding((int) C6514d.m23592a(this.f91875b0, 5.0f));
        View viewInflate2 = inflater.inflate(C24133R.layout.item_deptfooter_teamview, (ViewGroup) null);
        this.f91504s3 = viewInflate2;
        viewInflate2.setFocusable(false);
        this.f91504s3.setFocusableInTouchMode(false);
        this.f91504s3.setImportantForAccessibility(2);
        this.f91504s3.setVisibility(8);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        C6335d.m22919d().m23008u().mo22909i(f91493H3, "onResume isRootChange=" + ContactPersonFragment.f91800n3);
        if (ContactPersonFragment.f91800n3) {
            new Handler().postDelayed(new RunnableC24240f(), 550L);
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: pc */
    public void mo98920pc(int type) {
        super.mo98920pc(type);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: rc */
    public void mo99046rc() {
        m99043Wd();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
