package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.bean.C24157d;
import com.chaoxing.study.contacts.bean.C24158e;
import com.chaoxing.study.contacts.bean.ContactRoleInfo;
import com.chaoxing.study.contacts.bean.RoleGroupInfo;
import com.chaoxing.study.contacts.manager.C24184c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import hk.C33665n;
import ie.C33960f;
import java.util.ArrayList;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class StructureMiddlePageFragment extends ContactPersonFragment implements View.OnClickListener {

    /* renamed from: t3 */
    public static final String f92650t3 = "StructureMiddlePageFragment";

    /* renamed from: p3 */
    public String f92651p3;

    /* renamed from: q3 */
    public String f92652q3;

    /* renamed from: r3 */
    public String f92653r3;

    /* renamed from: s3 */
    public FragmentActivity f92654s3;

    private void initView(View view) {
        ((RelativeLayout) view.findViewById(C24133R.id.rl_structure)).setOnClickListener(this);
        ((RelativeLayout) view.findViewById(C24133R.id.rl_role)).setOnClickListener(this);
    }

    /* renamed from: ud */
    public static StructureMiddlePageFragment m99926ud(Bundle args) {
        StructureMiddlePageFragment structureMiddlePageFragment = new StructureMiddlePageFragment();
        structureMiddlePageFragment.setArguments(args);
        return structureMiddlePageFragment;
    }

    /* renamed from: sd */
    public final void m99927sd(int configContact, int configStructure) {
        if (TextUtils.equals(this.f92651p3, C10882d.f36811a)) {
            m99928td(this.f92651p3);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f92650t3, "clickHeaderItem configContact-" + configContact + ",configStructure-" + configStructure);
        if (TextUtils.equals(this.f92653r3, "1") && configContact == 1) {
            m99928td(this.f92651p3);
            return;
        }
        if (TextUtils.equals(this.f92653r3, "2") && configStructure == 1) {
            m99929vd(this.f92651p3);
            return;
        }
        if (TextUtils.equals(this.f92653r3, "3")) {
            if (configContact == 1 && configStructure == 1) {
                m99930wd(this.f92651p3);
            } else if (configContact == 1) {
                m99928td(this.f92651p3);
            } else if (configStructure == 1) {
                m99929vd(this.f92651p3);
            }
        }
    }

    /* renamed from: vd */
    public final void m99929vd(String str) {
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
        int i12 = this.f91881d1;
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
        bundle.putString("topTitle", this.f92652q3);
        bundle.putString("fid_mu", str);
        bundle.putString(Constants.KEY_SERVICE_ID, this.f91839M1);
        bundle.putInt("fromPick", this.f91881d1);
        C8107h.m31050e(this, ChooseAllContactPersonnelFragment.class, bundle, 1);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (getArguments() != null) {
            this.f92651p3 = getArguments().getString("fid_mu");
            this.f92652q3 = getArguments().getString("topTitle");
            this.f92653r3 = getArguments().getString("type_unit");
        }
        View viewInflate = LayoutInflater.from(this.f92654s3).inflate(C24133R.layout.fragment_structure_middle_page, (ViewGroup) null);
        initView(viewInflate);
        this.f91883e.addHeaderView(viewInflate);
        this.f91883e.m107114h();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.f92654s3 = getActivity();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, android.view.View.OnClickListener
    public void onClick(View v11) {
        Bundle bundle;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C24133R.id.rl_structure) {
            AllowConfig allowConfigM98474t = C24184c.m98451m(getContext()).m98474t(this.f92651p3, this.f91881d1);
            m99927sd(allowConfigM98474t.getContacts(), allowConfigM98474t.getStructure());
        } else if (v11.getId() == C24133R.id.rl_role) {
            Bundle arguments = getArguments();
            if (arguments == null) {
                bundle = new Bundle();
            } else {
                bundle = new Bundle(arguments);
            }
            bundle.putString("fid_mu", this.f92651p3);
            bundle.putInt("fromPick", this.f91881d1);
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
            C8107h.m31050e(this, StructureRoleInfoFragment.class, bundle, 1);
        } else if (v11.getId() == C24133R.id.btnLeft) {
            this.f92654s3.onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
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

    /* renamed from: td */
    public final void m99928td(String fid) {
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
        bundle.putString("topTitle", this.f92652q3);
        bundle.putString("fid_mu", fid);
        bundle.putInt("fromPick", this.f91881d1);
        bundle.putParcelableArrayList("selectedItems", this.f91913o);
        bundle.putParcelableArrayList("selectedDeptItems", this.f91916p);
        C38006a.m156581c(ContactPersonFragment.f91794h3);
        C8107h.m31050e(this, ContactPersonFragment.class, bundle, 1);
    }

    /* renamed from: wd */
    public final void m99930wd(String fid) {
        Bundle bundle;
        C6335d.m22919d().m23008u().mo22909i(f92650t3, "configContactAndStruct && configStructure...");
        Bundle arguments = getArguments();
        if (arguments == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(arguments);
        }
        bundle.remove("dept");
        bundle.remove(C10883e.f36847c);
        bundle.remove("newTeamDept");
        bundle.putString("topTitle", this.f92652q3);
        bundle.putString("fid_mu", fid);
        bundle.putParcelable(C33665n.f128666z, this.f91885e2);
        bundle.putInt("fromPick", this.f91881d1);
        C8107h.m31050e(this, PickPersonFragment.class, bundle, 1);
    }
}
