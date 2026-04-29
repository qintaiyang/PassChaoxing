package com.chaoxing.study.contacts.p267ui;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.C24158e;
import com.chaoxing.study.contacts.widget.ContactsPersonList;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import hk.C33665n;
import java.util.ArrayList;
import p584ft.C33147g;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PickPersonFragment extends ContactPersonFragment {

    /* renamed from: p3 */
    public C24493t f92523p3;

    /* renamed from: vd */
    private LinearLayout m99841vd(LayoutInflater inflater) {
        LinearLayout linearLayout = new LinearLayout(this.f91875b0);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        String[] strArr = {getString(C24133R.string.pcenter_notes_group_addmember_organization), getString(C24133R.string.pcenter_message_new_OrganizationContacts)};
        for (int i11 = 0; i11 < 2; i11++) {
            linearLayout.addView(m99845ud(inflater, strArr[i11], this.f91864X0), layoutParams);
        }
        return linearLayout;
    }

    /* renamed from: xd */
    private void m99843xd(DeptItemView deptItemView, String fid) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f91885e2.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f91885e2.getDepartmentList(false));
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
        bundle.putBoolean("isChooseOrganization", this.f91881d1 == 1 ? C24158e.f90885i : false);
        bundle.putString("topTitle", deptItemView.f93166b.getText().toString());
        bundle.putString("fid_mu", fid);
        bundle.putString(Constants.KEY_SERVICE_ID, this.f91839M1);
        bundle.putInt("fromPick", this.f91881d1);
        C8107h.m31050e(this, ChooseAllContactPersonnelFragment.class, bundle, 1);
    }

    /* renamed from: td */
    public final void m99844td(DeptItemView deptItemView, String fid) {
        if (C33147g.m134601b(500L)) {
            return;
        }
        if (TextUtils.equals(deptItemView.f93166b.getText(), getString(C24133R.string.pcenter_notes_group_addmember_organization))) {
            m99842wd(deptItemView, fid);
        } else if (TextUtils.equals(deptItemView.f93166b.getText(), getString(C24133R.string.pcenter_message_new_OrganizationContacts))) {
            m99843xd(deptItemView, fid);
        }
    }

    /* renamed from: ud */
    public final DeptItemView m99845ud(LayoutInflater inflater, String text, final String fid) {
        DeptItemView deptItemView = (DeptItemView) inflater.inflate(C24133R.layout.item_contacts_dept_team, (ViewGroup) null);
        deptItemView.m100247e(false, false, false, false);
        deptItemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PickPersonFragment.m99840sd(this.f92802a, fid, view);
            }
        });
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setUsercount(-1);
        contactsDepartmentInfo.setName(text);
        deptItemView.setDepartmentInfo(contactsDepartmentInfo);
        deptItemView.f93179o.setText("");
        deptItemView.f93179o.setVisibility(0);
        return deptItemView;
    }

    /* renamed from: sd */
    public static /* synthetic */ void m99840sd(PickPersonFragment pickPersonFragment, String str, View view) {
        pickPersonFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        pickPersonFragment.m99844td((DeptItemView) view, str);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: wd */
    private void m99842wd(DeptItemView deptItemView, String fid) {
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
        bundle.putInt("fromPick", this.f91881d1);
        C38006a.m156581c(ContactPersonFragment.f91794h3);
        C8107h.m31050e(this, ContactPersonFragment.class, bundle, 1);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (parcelable = arguments.getParcelable(C33665n.f128666z)) != null) {
            this.f91885e2 = (SelPersonInfo) parcelable;
        }
        C24493t c24493t = new C24493t(this.f91875b0);
        this.f92523p3 = c24493t;
        ContactsPersonList contactsPersonList = this.f91883e;
        if (contactsPersonList != null) {
            contactsPersonList.setAdapter(c24493t);
            this.f91883e.removeHeaderView(this.f91946z);
            this.f91883e.addHeaderView(m99841vd(LayoutInflater.from(getContext())));
        }
        Button button = this.f91847Q;
        if (button != null && button.getParent() != null) {
            ((View) this.f91847Q.getParent()).setVisibility(8);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }
}
