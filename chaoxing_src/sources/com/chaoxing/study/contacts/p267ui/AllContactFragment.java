package com.chaoxing.study.contacts.p267ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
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
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AllContactFragment extends ContactPersonFragment {

    /* renamed from: B3 */
    public static final String f91400B3 = "AllContactFragment";

    /* renamed from: A3 */
    public View f91401A3;

    /* renamed from: p3 */
    public DeptItemView f91402p3;

    /* renamed from: q3 */
    public DeptItemView f91403q3;

    /* renamed from: r3 */
    public DeptItemView f91404r3;

    /* renamed from: s3 */
    public DeptItemView f91405s3;

    /* renamed from: t3 */
    public DeptItemView f91406t3;

    /* renamed from: u3 */
    public DeptItemView f91407u3;

    /* renamed from: v3 */
    public DeptItemView f91408v3;

    /* renamed from: w3 */
    public DeptItemView f91409w3;

    /* renamed from: x3 */
    public DeptItemView f91410x3;

    /* renamed from: y3 */
    public DeptItemView f91411y3;

    /* renamed from: z3 */
    public View f91412z3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactFragment$a */
    public class ViewOnClickListenerC24215a implements View.OnClickListener {
        public ViewOnClickListenerC24215a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AllContactFragment.this.m98921vd((DeptItemView) v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactFragment$b */
    public class C24216b extends C26058b {
        public C24216b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (AllContactFragment.this.f91805B.m139869M(true) != 0) {
                AllContactFragment.this.f91408v3.setVisibility(0);
            }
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
        if (!isShow) {
            this.f91401A3.setVisibility(0);
            return;
        }
        this.f91847Q.setVisibility(8);
        this.f91401A3.setVisibility(8);
        this.f91853T.setPadding(0, (int) C6514d.m23592a(this.f91875b0, 200.0f), 0, 0);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: od */
    public void mo98919od(boolean init) {
        this.f91401A3.setVisibility(8);
    }

    /* renamed from: wd */
    public final DeptItemView m98922wd(LayoutInflater inflater, String text) {
        DeptItemView deptItemView = (DeptItemView) inflater.inflate(C24133R.layout.item_contacts_dept, (ViewGroup) null);
        deptItemView.m100247e(false, false, false, false);
        deptItemView.setOnClickListener(new ViewOnClickListenerC24215a());
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setUsercount(-1);
        contactsDepartmentInfo.setName(text);
        if (TextUtils.equals(text, mo98915Vb(C25727R.string.pcenter_message_my_Persongroup))) {
            deptItemView.f93166b.setCompoundDrawablesWithIntrinsicBounds(C24133R.drawable.contacts_persongroup, 0, 0, 0);
            deptItemView.f93166b.setCompoundDrawablePadding((int) C6514d.m23592a(this.f91875b0, 5.0f));
        }
        deptItemView.setDepartmentInfo(contactsDepartmentInfo);
        return deptItemView;
    }

    /* renamed from: xd */
    public final LinearLayout m98923xd(LayoutInflater inflater) {
        LinearLayout linearLayout = new LinearLayout(this.f91875b0);
        linearLayout.setOrientation(1);
        this.f91409w3 = m98922wd(inflater, mo98915Vb(C25727R.string.pcenter_message_my_Persongroup));
        this.f91402p3 = m98922wd(inflater, mo98915Vb(C24133R.string.pcenter_message_SendWeChat_MyContacts));
        this.f91403q3 = m98922wd(inflater, mo98915Vb(C24133R.string.pcenter_message_SendWeChat_PhoneContacts));
        this.f91404r3 = m98922wd(inflater, mo98915Vb(C24133R.string.pcenter_contents_addFirend));
        this.f91405s3 = m98922wd(inflater, mo98915Vb(C24133R.string.pcenter_message_SendWeChat_SelectGroup));
        this.f91406t3 = m98922wd(inflater, mo98915Vb(C25727R.string.pcenter_message_courses_taken));
        this.f91407u3 = m98922wd(inflater, mo98915Vb(C24133R.string.pcenter_notes_group_addmember_MyGrouChat));
        this.f91408v3 = m98922wd(inflater, mo98915Vb(C24133R.string.pcenter_message_SendWeChat_OrganizationContacts));
        this.f91410x3 = m98922wd(inflater, mo98915Vb(C24133R.string.pcenter_message_my_attention));
        this.f91411y3 = m98922wd(inflater, mo98915Vb(C24133R.string.pcenter_message_attention_my));
        View viewInflate = LayoutInflater.from(this.f91875b0).inflate(C24133R.layout.item_dept_group, (ViewGroup) null);
        this.f91401A3 = viewInflate;
        ((TextView) viewInflate.findViewById(C24133R.id.tv_label)).setText(mo98915Vb(C24133R.string.pcenter_message_SendWeChat_OrganizationContacts));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.addView(this.f91409w3, layoutParams);
        linearLayout.addView(this.f91408v3, layoutParams);
        linearLayout.addView(this.f91401A3, layoutParams);
        linearLayout.addView(this.f91403q3, layoutParams);
        linearLayout.addView(this.f91402p3, layoutParams);
        linearLayout.addView(this.f91410x3, layoutParams);
        linearLayout.addView(this.f91411y3, layoutParams);
        return linearLayout;
    }

    /* renamed from: ud */
    private void m98913ud() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putParcelableArrayList("selectedItems", new ArrayList<>());
        arguments.putString("title", mo98915Vb(C24133R.string.pcenter_message_SendWeChat_SelectGroup));
        arguments.putBoolean("choiceModel", false);
        C40307a.m163717k().mo63312a(this.f91875b0, this, arguments, 1);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Pc */
    public void mo98914Pc(List<ContactPersonInfo> list) {
        super.mo98914Pc(list);
        if (this.f91863X == 0) {
            if (this.f91412z3.getVisibility() == 8) {
                this.f91412z3.setVisibility(0);
                this.f91883e.addHeaderView(this.f91412z3);
                return;
            }
            return;
        }
        if (this.f91412z3.getVisibility() == 0) {
            this.f91412z3.setVisibility(8);
            this.f91883e.removeHeaderView(this.f91412z3);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: ic */
    public void mo98917ic() {
        super.mo98917ic();
        this.f91844P.setText(mo98915Vb(C25727R.string.pcenter_message_Contacts));
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        C6335d.m22919d().m23008u().mo22909i(f91400B3, "onActivityCreated ...");
        super.onActivityCreated(savedInstanceState);
        if (this.f91818F == C10883e.f36861j) {
            this.f91404r3.setVisibility(8);
            this.f91406t3.setVisibility(8);
        }
        this.f91883e.addHeaderView(this.f91412z3);
        this.f91857V.m100128X(false);
        this.f91847Q.setVisibility(8);
        if (this.f91805B.m139869M(true) == 0) {
            this.f91408v3.setVisibility(8);
            this.f91855U.m98365h0(new C24216b());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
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
            arguments.putBoolean("showContacts", true);
            intent.putExtras(arguments);
            startActivityForResult(intent, 1);
        } else {
            super.onClick(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f91412z3 = m98923xd(inflater);
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: vd */
    public final void m98921vd(DeptItemView deptItemView) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (deptItemView == this.f91402p3) {
            arguments.putBoolean("showDeptList", true);
            arguments.putBoolean("showSearchHeader", true);
            arguments.remove("dept");
            arguments.putInt(C10883e.f36847c, C10883e.f36889x);
            C8107h.m31050e(this, ContactPersonFragment.class, arguments, 1);
            return;
        }
        if (deptItemView == this.f91403q3) {
            Intent intent = new Intent(this.f91875b0, (Class<?>) SystemContactsActivity.class);
            arguments.putBoolean("choiceModel", false);
            intent.putExtras(arguments);
            startActivityForResult(intent, 1);
            return;
        }
        if (deptItemView != this.f91404r3) {
            if (deptItemView == this.f91405s3) {
                m98913ud();
                return;
            }
            if (deptItemView == this.f91406t3) {
                C8107h.m31046a(getContext(), MyCourseFragment.class, null);
                return;
            }
            if (deptItemView == this.f91407u3) {
                C40307a.m163710d().mo63243d(this.f91875b0, this, arguments, 1);
                return;
            }
            if (deptItemView == this.f91408v3) {
                arguments.putBoolean("showDeptList", true);
                arguments.putBoolean("showSearchHeader", true);
                arguments.remove("dept");
                arguments.remove(C10883e.f36847c);
                C8107h.m31050e(this, ContactPersonFragment.class, arguments, 1);
                return;
            }
            if (deptItemView == this.f91409w3) {
                arguments.putBoolean("showDeptList", true);
                arguments.putBoolean("showSearchHeader", true);
                arguments.remove("dept");
                arguments.remove(C10883e.f36847c);
                C8107h.m31050e(this, PersonGroupFragment.class, arguments, 1);
                return;
            }
            if (deptItemView == this.f91410x3) {
                arguments.putInt("isfollower", 1);
                C8107h.m31050e(this, MyAttentionMember2OneFragment.class, arguments, 1);
            } else if (deptItemView == this.f91411y3) {
                arguments.putInt("isfollower", 0);
                C8107h.m31050e(this, AttentionMemberFragment.class, arguments, 1);
            }
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: pc */
    public void mo98920pc(int type) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: mb */
    public void mo98918mb() {
    }
}
