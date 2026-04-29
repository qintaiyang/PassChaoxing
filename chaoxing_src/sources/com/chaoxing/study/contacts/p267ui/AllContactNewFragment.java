package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.bean.C24156c;
import com.chaoxing.study.contacts.bean.C24157d;
import com.chaoxing.study.contacts.bean.C24158e;
import com.chaoxing.study.contacts.bean.ContactRoleInfo;
import com.chaoxing.study.contacts.bean.RoleGroupInfo;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.contacts.widget.DeptItemHomeView;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import hk.C33665n;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33147g;
import p693js.C35188b;
import p790ns.C38006a;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40304w;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AllContactNewFragment extends ContactPersonFragment {

    /* renamed from: D3 */
    public static final String f91415D3 = "AllContactNewFragment";

    /* renamed from: E3 */
    public static boolean f91416E3 = false;

    /* renamed from: F3 */
    public static final int f91417F3 = 7;

    /* renamed from: A3 */
    public int f91418A3;

    /* renamed from: B3 */
    public long f91419B3;

    /* renamed from: p3 */
    public ViewGroup f91421p3;

    /* renamed from: q3 */
    public View f91422q3;

    /* renamed from: r3 */
    public View f91423r3;

    /* renamed from: t3 */
    public List<MultipleUnitsInfo> f91425t3;

    /* renamed from: u3 */
    public View f91426u3;

    /* renamed from: v3 */
    public View f91427v3;

    /* renamed from: w3 */
    public DeptItemHomeView f91428w3;

    /* renamed from: x3 */
    public DeptItemHomeView f91429x3;

    /* renamed from: y3 */
    public DeptItemHomeView f91430y3;

    /* renamed from: z3 */
    public TextView f91431z3;

    /* renamed from: s3 */
    public boolean f91424s3 = false;

    /* renamed from: C3 */
    public boolean f91420C3 = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment$a */
    public class C24217a implements InterfaceC40499d<List<MultipleUnitsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f91432a;

        public C24217a(final InterfaceC24110v val$operable) {
            this.f91432a = val$operable;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<MultipleUnitsInfo> multipleUnitsInfos) {
            DeptItemView deptItemViewM98950Ld;
            AllContactNewFragment.this.f91425t3 = multipleUnitsInfos;
            AllContactNewFragment.this.f91421p3.removeAllViews();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (AllContactNewFragment.this.f91425t3 != null && AllContactNewFragment.this.f91425t3.size() > 0) {
                AllContactNewFragment.this.f91424s3 = true;
                for (int i11 = 0; i11 < AllContactNewFragment.this.f91425t3.size(); i11++) {
                    MultipleUnitsInfo multipleUnitsInfo = (MultipleUnitsInfo) AllContactNewFragment.this.f91425t3.get(i11);
                    if (multipleUnitsInfo != null && (deptItemViewM98950Ld = AllContactNewFragment.this.m98950Ld(multipleUnitsInfo)) != null) {
                        ArrayList<CommonReceiver> arrayList = AllContactNewFragment.this.f91843O1;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            Iterator<CommonReceiver> it = AllContactNewFragment.this.f91843O1.iterator();
                            while (it.hasNext()) {
                                CommonReceiver next = it.next();
                                if (TextUtils.equals(next.getId(), multipleUnitsInfo.getFid())) {
                                    if (!TextUtils.isEmpty(next.getExt())) {
                                        try {
                                            JSONObject jSONObject = new JSONObject(next.getExt());
                                            String strOptString = jSONObject.optString("roleGroupId");
                                            String strOptString2 = jSONObject.optString(C40304w.f146831k);
                                            if (!TextUtils.isEmpty(strOptString) || !TextUtils.isEmpty(strOptString2)) {
                                            }
                                        } catch (JSONException e11) {
                                            C6335d.m22919d().m23008u().mo22908e(AllContactNewFragment.f91415D3, "JSONException", e11);
                                        }
                                    }
                                    deptItemViewM98950Ld.f93177m.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                                    deptItemViewM98950Ld.f93177m.setClickable(false);
                                    break;
                                }
                            }
                        }
                        ArrayList<ContactsDepartmentInfo> arrayList2 = AllContactNewFragment.this.f91916p;
                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                            Iterator<ContactsDepartmentInfo> it2 = AllContactNewFragment.this.f91916p.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                if (TextUtils.equals(it2.next().getId(), multipleUnitsInfo.getFid())) {
                                    deptItemViewM98950Ld.f93177m.setChecked(true);
                                    deptItemViewM98950Ld.f93177m.setButtonDrawable(C25727R.drawable.group_member_checked);
                                    break;
                                }
                            }
                        }
                        AllContactNewFragment.this.f91421p3.addView(deptItemViewM98950Ld, layoutParams);
                    }
                }
            }
            InterfaceC24110v interfaceC24110v = this.f91432a;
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
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment$b */
    public class C24218b implements InterfaceC40498c<List<MultipleUnitsInfo>> {
        public C24218b() {
        }

        /* renamed from: a */
        public List<MultipleUnitsInfo> m98955a() {
            List<MultipleUnitsInfo> listM139835j;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AllContactNewFragment.this.f91418A3 == 1) {
                listM139835j = C24184c.m98451m(AllContactNewFragment.this.getContext()).m98473s();
            } else if (AllContactNewFragment.this.f91418A3 == 2) {
                listM139835j = C24184c.m98451m(AllContactNewFragment.this.getContext()).m98470p();
            } else {
                AllContactNewFragment allContactNewFragment = AllContactNewFragment.this;
                if (allContactNewFragment.f91868Y1 == 3) {
                    listM139835j = new ArrayList<>();
                } else {
                    listM139835j = C35188b.m139832k(allContactNewFragment.getContext()).m139835j();
                }
            }
            if (listM139835j != null) {
                C6335d.m22919d().m23008u().mo22909i(AllContactNewFragment.f91415D3, "fromPick =" + AllContactNewFragment.this.f91418A3 + ",unitsInfoList=" + listM139835j.size());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM139835j;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<MultipleUnitsInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MultipleUnitsInfo> listM98955a = m98955a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM98955a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment$c */
    public class ViewOnClickListenerC24219c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DeptItemView f91435a;

        public ViewOnClickListenerC24219c(final DeptItemView val$deptItemView) {
            this.f91435a = val$deptItemView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AllContactNewFragment.this.mo99106b6(this.f91435a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment$d */
    public class ViewOnClickListenerC24220d implements View.OnClickListener {
        public ViewOnClickListenerC24220d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AllContactNewFragment.this.m98929Gd((DeptItemHomeView) v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment$e */
    public class C24221e implements InterfaceC24110v {
        public C24221e() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (AllContactNewFragment.this.f91425t3 != null && AllContactNewFragment.this.f91425t3.size() > 0) {
                AllContactNewFragment allContactNewFragment = AllContactNewFragment.this;
                allContactNewFragment.f91883e.addHeaderView(allContactNewFragment.f91426u3);
            }
            if (AllContactNewFragment.this.f91421p3 != null) {
                AllContactNewFragment allContactNewFragment2 = AllContactNewFragment.this;
                allContactNewFragment2.f91883e.removeHeaderView(allContactNewFragment2.f91421p3);
            }
            AllContactNewFragment allContactNewFragment3 = AllContactNewFragment.this;
            allContactNewFragment3.f91883e.addHeaderView(allContactNewFragment3.f91421p3);
            AllContactNewFragment.this.m98928Fd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment$f */
    public class C24222f extends C26058b {
        public C24222f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            C6335d.m22919d().m23008u().mo22909i(AllContactNewFragment.f91415D3, "onActivityCreated contactManager onPostExecute -" + obj);
            AllContactNewFragment.this.f91889g.setVisibility(8);
            AllContactNewFragment.this.mo98947Hb(1);
            AllContactNewFragment.this.mo98919od(true);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            AllContactNewFragment.this.f91889g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment$g */
    public class C24223g implements InterfaceC24110v {
        public C24223g() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (AllContactNewFragment.this.f91421p3 != null) {
                AllContactNewFragment allContactNewFragment = AllContactNewFragment.this;
                allContactNewFragment.f91883e.removeHeaderView(allContactNewFragment.f91421p3);
            }
            if (AllContactNewFragment.this.f91425t3 != null && AllContactNewFragment.this.f91425t3.size() > 0) {
                AllContactNewFragment allContactNewFragment2 = AllContactNewFragment.this;
                allContactNewFragment2.f91883e.addHeaderView(allContactNewFragment2.f91421p3);
            }
            AllContactNewFragment.this.m98928Fd();
            AllContactNewFragment.this.m98946Ed();
        }
    }

    /* renamed from: Ld */
    public final DeptItemView m98950Ld(final MultipleUnitsInfo info) {
        if (info == null) {
            return null;
        }
        final DeptItemView deptItemView = (DeptItemView) LayoutInflater.from(getContext()).inflate(C24133R.layout.item_contacts_dept_team, (ViewGroup) null);
        deptItemView.m100247e(false, false, false, false);
        deptItemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AllContactNewFragment.m98938sd(this.f92785a, deptItemView, info, view);
            }
        });
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setUsercount(-1);
        contactsDepartmentInfo.setName(info.getName());
        if (this.f91420C3 && this.f91907m && this.f91870Z0 == 1) {
            contactsDepartmentInfo.setId(info.getFid());
            contactsDepartmentInfo.setFid(info.getFid());
            contactsDepartmentInfo.setName(info.getName());
            contactsDepartmentInfo.setUnit(true);
            deptItemView.setSelect(true);
            deptItemView.setDepartmentInfo(contactsDepartmentInfo);
            deptItemView.f93177m.setClickable(true);
            deptItemView.f93177m.setOnClickListener(new ViewOnClickListenerC24219c(deptItemView));
        }
        deptItemView.setDepartmentInfo(contactsDepartmentInfo);
        if (this.f91420C3 && this.f91907m && this.f91870Z0 == 1) {
            deptItemView.setTvCountVisibility(true);
        }
        return deptItemView;
    }

    /* renamed from: Dd */
    private void m98927Dd() {
        Intent intent = new Intent();
        ArrayList arrayList = new ArrayList();
        Iterator<AttChatGroup> it = this.f91885e2.list_chat_group.iterator();
        while (it.hasNext()) {
            AttChatGroup next = it.next();
            ConversationInfo conversationInfo = new ConversationInfo();
            conversationInfo.setId(next.getGroupId());
            conversationInfo.setTitle(next.getGroupName());
            conversationInfo.setType(2);
            arrayList.add(conversationInfo);
        }
        ArrayList arrayList2 = new ArrayList();
        if (!C33960f.m137131g(this.f91877b2)) {
            Iterator<AttChatGroup> it2 = this.f91877b2.iterator();
            while (it2.hasNext()) {
                AttChatGroup next2 = it2.next();
                ConversationInfo conversationInfo2 = new ConversationInfo();
                conversationInfo2.setId(next2.getGroupId());
                conversationInfo2.setTitle(next2.getGroupName());
                conversationInfo2.setType(2);
                arrayList2.add(conversationInfo2);
            }
        }
        if (this.f91856U1 == 1) {
            intent.putExtra("choiceModel", true);
        } else {
            intent.putExtra("choiceModel", false);
        }
        if (this.f91859V1 == 1) {
            intent.putExtra("choosePersonisShow", true);
        } else {
            intent.putExtra("choosePersonisShow", false);
        }
        if (this.f91818F == C10883e.f36870n0) {
            intent.putExtra("onlyChoicePerson", true);
        } else {
            intent.putExtra("onlyChoicePerson", false);
        }
        if (this.f91874a2) {
            intent.putExtra("selectedCompleteList", arrayList2);
            intent.putExtra("isClientChoose", true);
        }
        intent.putExtra("showSelectAll", true);
        intent.putExtra("selectedItems", arrayList);
        intent.putParcelableArrayListExtra("selectedPersonItems", this.f91885e2.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        C40307a.m163710d().mo63243d(this.f91875b0, this, intent.getExtras(), 7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fd */
    public void m98928Fd() {
        View view = this.f91423r3;
        if (view == null || this.f91868Y1 == 3 || !this.f91846P1) {
            return;
        }
        this.f91883e.removeHeaderView(view);
        this.f91883e.addHeaderView(this.f91423r3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gd */
    public void m98929Gd(DeptItemHomeView deptItemView) {
        if (C33147g.m134601b(500L)) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (deptItemView == this.f91428w3) {
            m98927Dd();
            return;
        }
        if (deptItemView == this.f91429x3) {
            arguments.putInt("isfollower", 1);
            arguments.putBoolean("forbidSwripe", true);
            if (this.f91859V1 == 1) {
                arguments.putBoolean("choiceModel", true);
            } else {
                arguments.putBoolean("choiceModel", false);
            }
            arguments.remove(C10883e.f36847c);
            C8107h.m31050e(this, MyAttentionMember2OneFragment.class, arguments, 1);
            C24204b.m98715f();
            return;
        }
        if (deptItemView == this.f91430y3) {
            arguments.putInt("isfollower", 0);
            if (this.f91859V1 == 1) {
                arguments.putBoolean("choiceModel", true);
            } else {
                arguments.putBoolean("choiceModel", false);
            }
            C8107h.m31050e(this, AttentionMemberFragment.class, arguments, 1);
            C24204b.m98713e();
        }
    }

    /* renamed from: Hd */
    private void m98930Hd(DeptItemView deptItemView, String fid, String type) {
        if (C33147g.m134601b(500L)) {
            return;
        }
        if (fid.equals("-1")) {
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
        C6335d.m22919d().m23008u().mo22909i(f91415D3, "clickHeaderItem fromPick =" + this.f91418A3 + ",fid=" + fid + ",type=" + type);
        if (this.f91418A3 == 0) {
            m98935Pd(deptItemView, fid);
            return;
        }
        AllowConfig allowConfigM98474t = C24184c.m98451m(getContext()).m98474t(fid, this.f91418A3);
        if (allowConfigM98474t != null) {
            m98931Id(allowConfigM98474t.getContacts(), allowConfigM98474t.getStructure(), deptItemView, fid, type);
        } else {
            m98935Pd(deptItemView, fid);
        }
    }

    /* renamed from: Md */
    private LinearLayout m98932Md() {
        LinearLayout linearLayout = new LinearLayout(this.f91875b0);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    /* renamed from: Nd */
    private LinearLayout m98933Nd(LayoutInflater inflater, boolean isAdd) {
        LinearLayout linearLayout = new LinearLayout(this.f91875b0);
        linearLayout.setOrientation(1);
        this.f91428w3 = m98949Kd(mo98915Vb(C24133R.string.pcenter_notes_group_addmember_MyGrouChatme));
        this.f91429x3 = m98949Kd(mo98915Vb(C24133R.string.pcenter_message_my_attention));
        this.f91430y3 = m98949Kd(mo98915Vb(C24133R.string.pcenter_message_attention_my));
        View viewInflate = inflater.inflate(C24133R.layout.item_dept_group, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C24133R.id.tv_label);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (!isAdd) {
            textView.setText(mo98915Vb(C24133R.string.contacts_home_attention));
            if (this.f91850R1 == 1 || this.f91852S1 == 1) {
                linearLayout.addView(viewInflate, layoutParams);
            }
            if (this.f91850R1 == 1) {
                linearLayout.addView(this.f91429x3, layoutParams);
            }
            if (this.f91852S1 == 1) {
                linearLayout.addView(this.f91430y3, layoutParams);
            }
            View viewInflate2 = LayoutInflater.from(this.f91875b0).inflate(C24133R.layout.item_dept_chat_group, (ViewGroup) null);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.setMargins(0, 0, 0, (int) C6514d.m23592a(this.f91875b0, 20.0f));
            if (this.f91848Q1 == 1) {
                View viewFindViewById = viewInflate2.findViewById(C24133R.id.itemContainer);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                linearLayout.addView(viewInflate2, layoutParams);
                linearLayout.addView(this.f91428w3, layoutParams2);
            }
        }
        return linearLayout;
    }

    /* renamed from: Qd */
    private void m98936Qd(DeptItemView deptItemView, String str) {
        int i11;
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f91913o);
        boolean z11 = false;
        C38006a.m156581c(this.f91885e2.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f91916p);
        if (this.f91818F == C10883e.f36870n0) {
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putInt("functionalDept", 0);
        } else {
            bundle.putBoolean("onlyChoicePerson", false);
            bundle.putInt("functionalDept", 1);
        }
        bundle.putInt("fromType", 0);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("fromNoticeRouting", 0);
        bundle.putParcelable(C33665n.f128666z, this.f91885e2);
        bundle.putParcelableArrayList("selectedCommonReceiver", this.f91885e2.list_common);
        bundle.putInt("mFrom", this.f91818F);
        bundle.putInt("from_customized", ChooseContactsPersonnelActivity.f91771b);
        int i12 = this.f91418A3;
        if (i12 == 1) {
            z11 = C24158e.f90885i;
            boolean z12 = C24158e.f90890n;
            bundle.putBoolean("isNoticeSelAll", z12);
            i11 = z12;
        } else if (i12 == 2) {
            z11 = C24157d.f90848i;
            boolean z13 = C24157d.f90853n;
            bundle.putBoolean("isNoticeSelAll", z13);
            i11 = z13;
        } else {
            i11 = 0;
        }
        bundle.putBoolean("isChooseOrganization", z11);
        bundle.putInt("isShowSelAll", i11);
        bundle.putString("topTitle", deptItemView.f93166b.getText().toString());
        bundle.putString("fid_mu", str);
        bundle.putString(Constants.KEY_SERVICE_ID, this.f91839M1);
        bundle.putInt("fromPick", this.f91418A3);
        C8107h.m31050e(this, ChooseAllContactPersonnelFragment.class, bundle, 1);
    }

    /* renamed from: Ed */
    public final void m98946Ed() {
        View view = this.f91427v3;
        if (view == null || this.f91854T1 != 1) {
            return;
        }
        this.f91883e.removeFooterView(view);
        this.f91883e.addFooterView(this.f91427v3);
    }

    /* renamed from: Jd */
    public final void m98948Jd() {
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
    public final void m98952Rd(boolean isShow) {
        if (this.f91868Y1 == 3) {
            this.f91423r3.setVisibility(8);
        } else if (isShow) {
            this.f91423r3.setVisibility(0);
        } else {
            this.f91423r3.setVisibility(8);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Vb */
    public String mo98915Vb(int id2) {
        return this.f91875b0.getString(id2);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: bd */
    public void mo98916bd(boolean isShow) {
        this.f91836L.setVisibility(8);
        if (isShow) {
            if (!this.f91907m) {
                m98948Jd();
                this.f91847Q.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.icon_group_add, 0);
            } else if (this.f91937w) {
                this.f91847Q.setVisibility(8);
            } else {
                m98948Jd();
            }
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: od */
    public void mo98919od(boolean init) {
        this.f91889g.setVisibility(0);
        super.mo98919od(init);
    }

    /* renamed from: Id */
    private void m98931Id(int configContact, int configStructure, DeptItemView deptItemView, String fid, String type) {
        Bundle bundle;
        if (C24184c.m98451m(getContext()).m98478x(fid, this.f91418A3) == 1) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                bundle = new Bundle();
            } else {
                bundle = new Bundle(arguments);
            }
            bundle.putString("topTitle", deptItemView.f93166b.getText().toString());
            bundle.putString("fid_mu", fid);
            bundle.putString("type_unit", type);
            bundle.putBoolean("showSearchHeader_role", false);
            bundle.putParcelableArrayList("selectedItems", this.f91913o);
            bundle.putParcelableArrayList("selectedDeptItems", this.f91916p);
            ArrayList<RoleGroupInfo> arrayList = this.f91922r;
            if (arrayList != null) {
                bundle.putParcelableArrayList("selectRoleGroupList", arrayList);
            }
            ArrayList<ContactRoleInfo> arrayList2 = this.f91925s;
            if (arrayList2 != null) {
                bundle.putParcelableArrayList("selectRoleInfoList", arrayList2);
            }
            ArrayList<ContactPersonInfo> arrayList3 = this.f91928t;
            if (arrayList3 != null) {
                bundle.putParcelableArrayList("selectRolePersonInfoList", arrayList3);
            }
            if (!C33960f.m137131g(this.f91843O1)) {
                bundle.putParcelableArrayList("selectedCommonReceiver", this.f91843O1);
            }
            if (!C33960f.m137131g(this.f91931u)) {
                bundle.putParcelableArrayList("selectFixedRolePersonInfoList", this.f91931u);
            }
            C8107h.m31050e(this, StructureMiddlePageFragment.class, bundle, 1);
            return;
        }
        if (TextUtils.equals(fid, C10882d.f36811a)) {
            m98935Pd(deptItemView, fid);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91415D3, "clickHeaderItem configContact-" + configContact + ",configStructure-" + configStructure);
        if (TextUtils.equals(type, "1") && configContact == 1) {
            m98935Pd(deptItemView, fid);
            return;
        }
        if (TextUtils.equals(type, "2") && configStructure == 1) {
            m98936Qd(deptItemView, fid);
            return;
        }
        if (TextUtils.equals(type, "3")) {
            if (configContact == 1 && configStructure == 1) {
                m98937Sd(deptItemView, fid);
            } else if (configContact == 1) {
                m98935Pd(deptItemView, fid);
            } else if (configStructure == 1) {
                m98936Qd(deptItemView, fid);
            }
        }
    }

    /* renamed from: Od */
    private void m98934Od(InterfaceC24110v operable) {
        if (System.currentTimeMillis() - this.f91419B3 < C23470c.f86893b) {
            return;
        }
        this.f91419B3 = System.currentTimeMillis();
        C6335d.m22919d().m23008u().mo22909i(f91415D3, "initViewGroup");
        C40496a.m164886b().mo31222a(new C24218b()).mo31204a(this, new C24217a(operable));
    }

    /* renamed from: Pd */
    private void m98935Pd(DeptItemView deptItemView, String fid) {
        Bundle bundle;
        Bundle arguments = getArguments();
        if (arguments == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(arguments);
        }
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.remove(C10883e.f36847c);
        bundle.remove("newTeamDept");
        bundle.putString("topTitle", deptItemView.f93166b.getText().toString());
        bundle.putString("fid_mu", fid);
        bundle.putInt("fromPick", this.f91418A3);
        bundle.putParcelableArrayList("selectedItems", this.f91913o);
        bundle.putParcelableArrayList("selectedDeptItems", this.f91916p);
        C38006a.m156581c(ContactPersonFragment.f91794h3);
        C8107h.m31050e(this, ContactPersonFragment.class, bundle, 1);
    }

    /* renamed from: Sd */
    private void m98937Sd(DeptItemView deptItemView, String fid) {
        Bundle bundle;
        C6335d.m22919d().m23008u().mo22909i(f91415D3, "configContactAndStruct && configStructure...");
        Bundle arguments = getArguments();
        if (arguments == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(arguments);
        }
        bundle.remove("dept");
        bundle.remove(C10883e.f36847c);
        bundle.remove("newTeamDept");
        bundle.putString("topTitle", deptItemView.f93166b.getText().toString());
        bundle.putString("fid_mu", fid);
        bundle.putParcelable(C33665n.f128666z, this.f91885e2);
        bundle.putInt("fromPick", this.f91418A3);
        C8107h.m31050e(this, PickPersonFragment.class, bundle, 1);
    }

    /* renamed from: sd */
    public static /* synthetic */ void m98938sd(AllContactNewFragment allContactNewFragment, DeptItemView deptItemView, MultipleUnitsInfo multipleUnitsInfo, View view) {
        allContactNewFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (deptItemView.m100244b()) {
            deptItemView.m100243a(true);
            int i11 = 0;
            if (!C33960f.m137131g(allContactNewFragment.f91916p)) {
                while (true) {
                    if (i11 >= allContactNewFragment.f91916p.size()) {
                        break;
                    }
                    if (multipleUnitsInfo.getFid().equals(allContactNewFragment.f91916p.get(i11).getId())) {
                        allContactNewFragment.f91916p.remove(i11);
                        break;
                    }
                    i11++;
                }
            }
            allContactNewFragment.mo99003pd();
        } else {
            allContactNewFragment.m98930Hd((DeptItemView) view, multipleUnitsInfo.getFid(), multipleUnitsInfo.getType());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Hb */
    public void mo98947Hb(int pFromType) {
        super.mo98947Hb(pFromType);
        if (!isAdded()) {
            C6335d.m22919d().m23008u().mo22907e(f91415D3, "drawHeadView eee= isAdded");
        } else {
            if (this.f91870Z0 == 1 && this.f91873a1 == 1) {
                return;
            }
            m98934Od(new C24223g());
        }
    }

    /* renamed from: Kd */
    public final DeptItemHomeView m98949Kd(String text) {
        DeptItemHomeView deptItemHomeView = (DeptItemHomeView) LayoutInflater.from(getContext()).inflate(C24133R.layout.item_contacts_new_allmode, (ViewGroup) null);
        deptItemHomeView.m100240e(false, false, false);
        deptItemHomeView.setOnClickListener(new ViewOnClickListenerC24220d());
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setUsercount(-1);
        contactsDepartmentInfo.setName(text);
        deptItemHomeView.setDepartmentInfo(contactsDepartmentInfo);
        return deptItemHomeView;
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Oc */
    public void mo98951Oc(List<ContactsDepartmentInfo> list) {
        super.mo98951Oc(list);
        if (list != null && list.size() > 0) {
            m98952Rd(true);
            this.f91853T.setVisibility(8);
            return;
        }
        this.f91836L.setBackground(null);
        this.f91836L.setVisibility(0);
        this.f91838M.setVisibility(8);
        this.f91423r3.setVisibility(8);
        if (this.f91424s3) {
            this.f91853T.setVisibility(8);
        } else {
            this.f91853T.setVisibility(0);
        }
        this.f91853T.setText(getString(C24133R.string.no_team_and_notPerson));
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Pc */
    public void mo98914Pc(List<ContactPersonInfo> list) {
        super.mo98914Pc(list);
        if (this.f91863X == 0) {
            if (this.f91421p3.getVisibility() == 8) {
                this.f91421p3.setVisibility(0);
                ViewGroup viewGroup = this.f91421p3;
                if (viewGroup != null) {
                    this.f91883e.removeHeaderView(viewGroup);
                }
                this.f91883e.addHeaderView(this.f91421p3);
                return;
            }
            return;
        }
        if (this.f91421p3.getVisibility() == 0) {
            this.f91421p3.setVisibility(8);
            this.f91883e.removeHeaderView(this.f91421p3);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: cd */
    public void mo98953cd(List<ContactsDepartmentInfo> list_depts) {
        super.mo98953cd(list_depts);
        if (!isAdded()) {
            return;
        }
        if ((BuildNewDeptActivity.f91630o || BuildPersonActivity.f91652H) && this.f91812D == 1) {
            mo98947Hb(1);
        }
        if (list_depts != null && list_depts.size() > 0) {
            m98952Rd(true);
            return;
        }
        this.f91836L.setBackground(null);
        this.f91836L.setVisibility(0);
        this.f91838M.setVisibility(8);
        this.f91423r3.setVisibility(8);
        this.f91853T.setText(getString(C24133R.string.no_team_and_notPerson));
        if (this.f91424s3) {
            this.f91853T.setVisibility(8);
        } else {
            this.f91853T.setVisibility(0);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: ic */
    public void mo98917ic() {
        super.mo98917ic();
        if (this.f91907m) {
            if (this.f91868Y1 == 3) {
                this.f91844P.setText(mo98915Vb(C24133R.string.pcenter_message_root_jointeam));
                return;
            } else {
                this.f91844P.setText(mo98915Vb(C24133R.string.myfriend_addmember));
                return;
            }
        }
        this.f91844P.setText(mo98915Vb(C25727R.string.pcenter_message_Contacts));
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: mb */
    public void mo98918mb() {
        super.mo98918mb();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        C6335d.m22919d().m23008u().mo22909i(f91415D3, "onActivityCreated ...");
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f91420C3 = arguments.getBoolean("isChooseOrganization", false);
            Parcelable parcelable = arguments.getParcelable(C33665n.f128666z);
            this.f91418A3 = arguments.getInt("fromPick", 0);
            if (parcelable != null) {
                this.f91885e2 = (SelPersonInfo) parcelable;
            }
        }
        this.f91427v3 = m98933Nd(LayoutInflater.from(getContext()), false);
        this.f91431z3.setText(getString(C24133R.string.pcenter_notes_group_addmember_organization));
        int i11 = C10883e.f36861j;
        if (this.f91870Z0 == 1) {
            this.f91431z3.setCompoundDrawablesWithIntrinsicBounds(C24133R.drawable.icon_receiver_structure14, 0, 0, 0);
            this.f91431z3.setCompoundDrawablePadding((int) C6514d.m23592a(this.f91875b0, 5.0f));
        }
        if (this.f91870Z0 != 1 || this.f91873a1 != 1) {
            m98934Od(new C24221e());
        }
        this.f91857V.m100128X(false);
        this.f91847Q.setVisibility(8);
        this.f91855U.m98365h0(new C24222f());
        this.f91422q3.setOnClickListener(this);
        if (this.f91907m) {
            this.f91847Q.setVisibility(8);
        } else {
            this.f91883e.addFooterView(this.f91422q3);
        }
        m98946Ed();
        this.f91883e.m107056o();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        C6335d.m22919d().m23008u().mo22909i(f91415D3, "onActivityResult = " + resultCode);
        if (requestCode == 7 && resultCode == -1 && data != null) {
            data.putExtra("requestSign", 1);
            this.f91875b0.setResult(-1, data);
            this.f91875b0.overridePendingTransition(0, 0);
            this.f91875b0.finish();
        }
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
            Intent intent = new Intent(getActivity(), (Class<?>) AllPersonSearchActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            C38006a.m156581c(ContactPersonFragment.f91794h3);
            arguments.putBoolean("showContacts", true);
            arguments.putInt("showJoinTeam", this.f91868Y1);
            arguments.putInt("fromPick", this.f91418A3);
            intent.putExtras(arguments);
            startActivityForResult(intent, 1);
        } else if (v11 == this.f91422q3 || v11.getId() == C24133R.id.btnRight) {
            this.f91845P0 = false;
            m99415qb();
        } else {
            super.onClick(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f91421p3 = m98932Md();
        C24156c<ContactsDepartmentInfo> c24156c = this.f91947z1;
        if (c24156c != null && c24156c.m98271m() > 0) {
            this.f91947z1.m98263d();
        }
        View viewInflate = inflater.inflate(C24133R.layout.item_deptfooter_view, (ViewGroup) null);
        this.f91422q3 = viewInflate;
        viewInflate.setVisibility(8);
        View viewInflate2 = inflater.inflate(C24133R.layout.item_deptfooter_2view, (ViewGroup) null);
        this.f91423r3 = viewInflate2;
        TextView textView = (TextView) viewInflate2.findViewById(C24133R.id.tv_label);
        textView.setCompoundDrawablesWithIntrinsicBounds(C24133R.drawable.icon_receiver_structure14, 0, 0, 0);
        textView.setCompoundDrawablePadding((int) C6514d.m23592a(this.f91875b0, 5.0f));
        this.f91423r3.setVisibility(8);
        View viewInflate3 = LayoutInflater.from(this.f91875b0).inflate(C24133R.layout.item_dept_group, (ViewGroup) null);
        this.f91426u3 = viewInflate3;
        this.f91431z3 = (TextView) viewInflate3.findViewById(C24133R.id.tv_label);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (f91416E3) {
            mo98919od(true);
            f91416E3 = false;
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
}
