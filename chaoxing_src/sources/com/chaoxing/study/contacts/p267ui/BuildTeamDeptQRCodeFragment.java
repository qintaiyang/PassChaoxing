package com.chaoxing.study.contacts.p267ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.C24178k;
import com.chaoxing.study.contacts.ContactPersonGroup;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.PersonsDeptsInfo;
import com.chaoxing.study.contacts.bean.CreateDeptData;
import com.chaoxing.study.contacts.p267ui.C24493t;
import com.chaoxing.study.contacts.viewmodel.ContactAllViewModel;
import com.chaoxing.study.contacts.widget.ContactsPersonList;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.chaoxing.study.contacts.widget.DeptTeamView;
import com.chaoxing.study.contacts.widget.LetterBar;
import com.chaoxing.study.contacts.widget.PersonItemView;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.widget.SwipeExpandableListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import p1063wv.C41243d;
import p509d9.InterfaceC32467c;
import p578fh.C33064b;
import p693js.C35189c;
import p693js.C35192f;
import p790ns.C38006a;
import p951t.C40111a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BuildTeamDeptQRCodeFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener, C24493t.p, DeptTeamView.InterfaceC24522c {

    /* renamed from: F */
    public static final String f91685F = "addGroupMember";

    /* renamed from: G */
    public static final int f91686G = 1;

    /* renamed from: H */
    public static final int f91687H = 3;

    /* renamed from: I */
    public static final int f91688I = 11;

    /* renamed from: J */
    public static String f91689J = "";

    /* renamed from: K */
    public static ArrayList<ContactPersonInfo> f91690K = new ArrayList<>();

    /* renamed from: A */
    public C35192f f91691A;

    /* renamed from: B */
    public ContactAllViewModel f91692B;

    /* renamed from: C */
    public LiveData<TMsg<String>> f91693C;

    /* renamed from: E */
    public DeptTeamView f91695E;

    /* renamed from: e */
    public ContactsPersonList f91696e;

    /* renamed from: f */
    public CheckBox f91697f;

    /* renamed from: g */
    public View f91698g;

    /* renamed from: h */
    public ImageView f91699h;

    /* renamed from: i */
    public ContactsDepartmentInfo f91700i;

    /* renamed from: j */
    public boolean f91701j;

    /* renamed from: l */
    public C35189c f91703l;

    /* renamed from: p */
    public int f91707p;

    /* renamed from: q */
    public int f91708q;

    /* renamed from: s */
    public int f91710s;

    /* renamed from: t */
    public Button f91711t;

    /* renamed from: u */
    public TextView f91712u;

    /* renamed from: v */
    public Button f91713v;

    /* renamed from: w */
    public C24169d f91714w;

    /* renamed from: x */
    public C24493t f91715x;

    /* renamed from: z */
    public Activity f91717z;

    /* renamed from: k */
    public boolean f91702k = false;

    /* renamed from: m */
    public boolean f91704m = false;

    /* renamed from: n */
    public int f91705n = 3;

    /* renamed from: o */
    public boolean f91706o = false;

    /* renamed from: r */
    public int f91709r = 0;

    /* renamed from: y */
    public int f91716y = 0;

    /* renamed from: D */
    public String f91694D = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildTeamDeptQRCodeFragment$a */
    public class C24270a implements ExpandableListView.OnChildClickListener {
        public C24270a() {
        }

        @Override // android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
            ContactPersonInfo personInfo;
            if (!(BuildTeamDeptQRCodeFragment.this.f91715x.getChild(groupPosition, childPosition) instanceof ContactPersonInfo) || !(v11 instanceof PersonItemView) || (personInfo = ((PersonItemView) v11).getPersonInfo()) == null) {
                return true;
            }
            EventBus.getDefault().post(new C33064b(BuildTeamDeptQRCodeFragment.this.getContext()));
            C40307a.m163727u().mo63343a(BuildTeamDeptQRCodeFragment.this.f91717z, personInfo.getUid(), personInfo.getPuid());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildTeamDeptQRCodeFragment$b */
    public class C24271b implements Observer<TMsgList<ContactPersonInfo>> {
        public C24271b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsgList<ContactPersonInfo> obj) throws InterruptedException {
            BuildTeamDeptQRCodeFragment.this.f91696e.m107113g();
            if (obj != null) {
                if (obj.getResult() == 1) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<ContactPersonInfo> arrayList2 = new ArrayList<>();
                    if (obj.getMsg() != null && !obj.getMsg().isEmpty()) {
                        String str = BuildTeamDeptQRCodeFragment.this.f91700i.getCreatorid() + "";
                        String dxfid = AccountManager.m97946E().m97969F().getDxfid();
                        if (TextUtils.isEmpty(dxfid)) {
                            dxfid = "-2";
                        }
                        for (ContactPersonInfo contactPersonInfo : obj.getMsg()) {
                            if (contactPersonInfo instanceof ContactPersonInfo) {
                                ContactPersonInfo contactPersonInfo2 = contactPersonInfo;
                                arrayList2.add(contactPersonInfo2);
                                if (str.equals(contactPersonInfo2.getUid())) {
                                    contactPersonInfo2.setShowType(3);
                                    if (BuildTeamDeptQRCodeFragment.this.f91700i != null && BuildTeamDeptQRCodeFragment.this.f91700i.getCustom() == 1) {
                                        arrayList.add(0, contactPersonInfo2);
                                    }
                                } else {
                                    if (BuildTeamDeptQRCodeFragment.this.f91706o) {
                                        contactPersonInfo2.setCanDel(true);
                                        if (!dxfid.equals(contactPersonInfo2.getDxfid())) {
                                            contactPersonInfo2.setShowType(2);
                                        }
                                    }
                                    arrayList.add(contactPersonInfo2);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            BuildTeamDeptQRCodeFragment buildTeamDeptQRCodeFragment = BuildTeamDeptQRCodeFragment.this;
                            buildTeamDeptQRCodeFragment.f91703l.m139926z("2", buildTeamDeptQRCodeFragment.m99182t9(), "-1");
                            BuildTeamDeptQRCodeFragment.f91690K = arrayList2;
                            for (ContactPersonInfo contactPersonInfo3 : arrayList2) {
                                contactPersonInfo3.setCata(2);
                                if (BuildTeamDeptQRCodeFragment.this.f91700i != null) {
                                    contactPersonInfo3.setDeptID(BuildTeamDeptQRCodeFragment.this.f91700i.getId());
                                }
                            }
                            BuildTeamDeptQRCodeFragment.this.f91703l.m139909q0(arrayList2, "2", BuildTeamDeptQRCodeFragment.this.f91700i != null ? BuildTeamDeptQRCodeFragment.this.f91700i.getId() : "", "-1", "getNetTeamDeptPerson");
                            if (BuildTeamDeptQRCodeFragment.this.f91691A != null) {
                                BuildTeamDeptQRCodeFragment.this.f91691A.m139968H(BuildTeamDeptQRCodeFragment.this.f91700i, arrayList2, "-1");
                            }
                        }
                        BuildTeamDeptQRCodeFragment buildTeamDeptQRCodeFragment2 = BuildTeamDeptQRCodeFragment.this;
                        if (buildTeamDeptQRCodeFragment2.f91708q != C10883e.f36889x) {
                            buildTeamDeptQRCodeFragment2.f91713v.setVisibility(0);
                        }
                    }
                    BuildTeamDeptQRCodeFragment.this.m99186z9(arrayList);
                    BuildTeamDeptQRCodeFragment.this.f91704m = true;
                    if (BuildTeamDeptQRCodeFragment.this.f91715x.getGroupCount() == 0) {
                        BuildTeamDeptQRCodeFragment.this.m99176B9(true);
                    } else {
                        BuildTeamDeptQRCodeFragment.this.m99176B9(false);
                    }
                } else if (!BuildTeamDeptQRCodeFragment.this.f91704m) {
                    C6518a.m23606k(BuildTeamDeptQRCodeFragment.this.f91717z, obj.getErrorMsg()).m23623s();
                }
                BuildTeamDeptQRCodeFragment.this.f91698g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildTeamDeptQRCodeFragment$c */
    public class DialogInterfaceOnClickListenerC24272c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f91720a;

        public DialogInterfaceOnClickListenerC24272c(final ContactPersonInfo val$personInfo) {
            this.f91720a = val$personInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BuildTeamDeptQRCodeFragment.this.m99181s9(this.f91720a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.BuildTeamDeptQRCodeFragment$d */
    public class C24273d implements Observer<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f91722a;

        public C24273d(final ContactPersonInfo val$personInfo) {
            this.f91722a = val$personInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsg<String> pStringTMsg) throws InterruptedException {
            String errorMsg;
            BuildTeamDeptQRCodeFragment.this.f91698g.setVisibility(8);
            if (pStringTMsg != null) {
                if (pStringTMsg.getResult() == 1) {
                    errorMsg = pStringTMsg.getMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "删除联系人成功";
                    }
                    List<ContactPersonInfo> list_person = BuildTeamDeptQRCodeFragment.this.f91696e.getList_person();
                    if (list_person != null) {
                        if (this.f91722a != null && BuildTeamDeptQRCodeFragment.this.f91700i != null) {
                            BuildTeamDeptQRCodeFragment.this.f91703l.m139910r(this.f91722a.getPuid(), BuildTeamDeptQRCodeFragment.this.f91700i.getId());
                            list_person.remove(this.f91722a);
                        }
                        BuildTeamDeptQRCodeFragment.this.m99186z9(list_person);
                    }
                } else {
                    errorMsg = pStringTMsg.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "删除联系人失败";
                    }
                }
                C6518a.m23606k(BuildTeamDeptQRCodeFragment.this.f91717z, errorMsg).m23623s();
            }
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: w9 */
    private void m99173w9(View view) {
        CheckBox checkBox = (CheckBox) view.findViewById(C24133R.id.btnAllSel);
        this.f91697f = checkBox;
        checkBox.setVisibility(8);
        ContactsPersonList contactsPersonList = (ContactsPersonList) view.findViewById(C24133R.id.listView);
        this.f91696e = contactsPersonList;
        contactsPersonList.setCacheColorHint(0);
        this.f91698g = view.findViewById(C24133R.id.pbWait);
        this.f91699h = (ImageView) view.findViewById(C24133R.id.ivLoad);
        this.f91696e.setLetterBar((LetterBar) view.findViewById(C24133R.id.vg_letter_bar));
        this.f91698g.setVisibility(8);
        this.f91699h.setVisibility(8);
        this.f91711t = (Button) view.findViewById(C24133R.id.btnLeft);
        this.f91713v = (Button) view.findViewById(C24133R.id.btnRight);
        TextView textView = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f91712u = textView;
        textView.setVisibility(0);
    }

    /* renamed from: y9 */
    private void m99174y9() {
        this.f91696e.setOnChildClickListener(new C24270a());
    }

    /* renamed from: A9 */
    public void m99175A9(List<ContactPersonGroup> list, List<ContactPersonInfo> listPersonInfo) {
        this.f91696e.setGroupByLetter(false);
        if (list != null) {
            this.f91696e.setList_group(list);
            this.f91696e.m100227J();
        }
    }

    @Override // com.chaoxing.study.contacts.widget.DeptTeamView.InterfaceC24522c
    /* renamed from: U2 */
    public void mo99177U2() {
        ContactsDepartmentInfo contactsDepartmentInfo;
        Intent intent = new Intent(this.f91717z, (Class<?>) BuildNewDeptActivity.class);
        if (!TextUtils.isEmpty(f91689J) && (contactsDepartmentInfo = this.f91700i) != null) {
            contactsDepartmentInfo.setName(f91689J);
        }
        intent.putExtra("dept", this.f91700i);
        startActivity(intent);
        this.f91696e.m107203C();
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: c */
    public void mo99107c(ContactPersonInfo personInfo, boolean add) {
        ValidateFriendActivity.m100022q5(this.f91717z, 3, personInfo.getUid(), !add);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: l3 */
    public void mo99112l3(ContactsDepartmentInfo departmentInfo) {
        Intent intent = new Intent(this.f91717z, (Class<?>) BuildNewDeptActivity.class);
        intent.putExtra("dept", departmentInfo);
        startActivity(intent);
        this.f91696e.m107203C();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        this.f91717z.setResult(11, new Intent());
        this.f91717z.finish();
        return true;
    }

    /* renamed from: q9 */
    public void m99179q9() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91700i;
        if (contactsDepartmentInfo != null) {
            bundle.putString("pid", contactsDepartmentInfo.getId());
        }
        bundle.putString("from", "addGroupMember");
        bundle.putInt(C10883e.f36843a, C10883e.f36863k);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(f91690K);
        C8107h.m31046a(getContext(), AllContactNewFragment2.class, bundle);
    }

    /* renamed from: s9 */
    public void m99181s9(final ContactPersonInfo personInfo) {
        this.f91696e.m107203C();
        this.f91698g.setVisibility(0);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(personInfo.getPuid());
        HashMap map = new HashMap();
        map.put("userids", jSONArray.toString());
        ContactAllViewModel contactAllViewModel = this.f91692B;
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91700i;
        LiveData<TMsg<String>> liveDataM100190b = contactAllViewModel.m100190b(contactsDepartmentInfo != null ? contactsDepartmentInfo.getId() : "", map);
        this.f91693C = liveDataM100190b;
        liveDataM100190b.observe(getViewLifecycleOwner(), new C24273d(personInfo));
    }

    /* renamed from: t9 */
    public final String m99182t9() {
        StringBuilder sb2 = new StringBuilder();
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91700i;
        if (contactsDepartmentInfo != null && !TextUtils.isEmpty(contactsDepartmentInfo.getId())) {
            List<PersonsDeptsInfo> listM139984x = this.f91691A.m139984x(this.f91700i.getId());
            if (listM139984x != null && listM139984x.size() > 0) {
                for (int i11 = 0; i11 < listM139984x.size(); i11++) {
                    sb2.append(listM139984x.get(i11).getUid() + ",");
                }
            }
            if (!TextUtils.isEmpty(sb2.toString()) && sb2.substring(sb2.length() - 1, sb2.length()).equals(",")) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return sb2.toString();
    }

    /* renamed from: u9 */
    public final void m99183u9() {
        if (this.f91700i == null) {
            return;
        }
        if (!this.f91704m) {
            this.f91698g.setVisibility(0);
        }
        this.f91692B.m100199k(this.f91700i.getId(), "").observe(getViewLifecycleOwner(), new C24271b());
    }

    /* renamed from: v9 */
    public void m99184v9() {
        this.f91711t.setVisibility(0);
        this.f91713v.setVisibility(0);
        if (!TextUtils.isEmpty(this.f91694D)) {
            this.f91712u.setText(getResources().getString(C25727R.string.pcenter_contents_team));
            this.f91711t.setVisibility(8);
            this.f91713v.setText(C25727R.string.comment_ok);
            this.f91713v.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        this.f91711t.setOnClickListener(this);
        this.f91713v.setOnClickListener(this);
    }

    /* renamed from: x9 */
    public void m99185x9(boolean hasFocus) {
        C24493t c24493t;
        if (this.f91696e == null || (c24493t = this.f91715x) == null) {
            return;
        }
        c24493t.notifyDataSetChanged();
    }

    /* renamed from: z9 */
    public void m99186z9(List<ContactPersonInfo> list) {
        DeptTeamView deptTeamView = this.f91695E;
        if (deptTeamView != null) {
            if (BuildPersonActivity.f91653I) {
                deptTeamView.setIsShowText(true);
            } else {
                deptTeamView.setIsShowText(false);
                list = new ArrayList<>();
            }
            this.f91695E.setTvMemberLableText("" + list.size());
        }
        m99175A9(C24178k.m98396b().m98397a(list, false), list);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: C3 */
    public void mo99083C3(final ContactPersonInfo personInfo) {
        if (!personInfo.isCanDel()) {
            C6518a.m23606k(this.f91717z, "无法删除该联系人").m23623s();
        } else {
            new CustomerDialog(this.f91717z).m24858C("确定删除？").m24864I(EditorForHtmlFragment.f41743O1, null).m24869N("删除", new DialogInterfaceOnClickListenerC24272c(personInfo)).show();
        }
    }

    @Override // com.chaoxing.study.contacts.widget.DeptTeamView.InterfaceC24522c
    /* renamed from: h */
    public void mo99178h() {
        m99180r9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        int i11;
        super.onActivityCreated(savedInstanceState);
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        this.f91714w = C24169d.m98307S(this.f91717z);
        this.f91715x = new C24493t(this.f91717z);
        this.f91703l = C35189c.m139842N(this.f91717z);
        this.f91691A = C35192f.m139960t(this.f91717z);
        this.f91700i = (ContactsDepartmentInfo) getArguments().getParcelable("dept");
        m99174y9();
        this.f91715x.m100124S(this.f91701j);
        this.f91715x.m100121P(this.f91702k);
        this.f91715x.m100155z(this.f91707p);
        this.f91715x.m100106A(this.f91708q);
        this.f91715x.m100118M(this.f91709r);
        this.f91715x.m100153x(3);
        ContactsPersonList contactsPersonList = this.f91696e;
        if (!this.f91701j && this.f91707p != C10883e.f36861j) {
            i11 = SwipeExpandableListView.f100625c0;
        } else {
            i11 = SwipeExpandableListView.f100623a0;
        }
        contactsPersonList.m107204w(i11);
        this.f91696e.setOpenLongClickMod(true);
        try {
            this.f91710s = Integer.parseInt(AccountManager.m97946E().m97969F().getUid());
        } catch (NumberFormatException e11) {
            e11.printStackTrace();
            this.f91710s = -1;
        }
        ContactsDepartmentInfo contactsDepartmentInfo = this.f91700i;
        if (contactsDepartmentInfo != null && contactsDepartmentInfo.getCustom() == 1 && this.f91700i.getCreatorid() == this.f91710s) {
            this.f91706o = true;
        } else {
            this.f91706o = false;
        }
        m99184v9();
        this.f91696e.setAdapter(this.f91715x);
        this.f91715x.m100151v(this);
        m99183u9();
        this.f91696e.setHasMoreData(false);
        this.f91696e.m107061t();
        if (this.f91695E == null) {
            DeptTeamView deptTeamView = new DeptTeamView(this.f91717z);
            this.f91695E = deptTeamView;
            deptTeamView.setContactAllVewModel(this.f91692B);
        }
        if (!TextUtils.isEmpty(this.f91694D)) {
            f91689J = "";
            CreateDeptData createDeptData = (CreateDeptData) C41243d.m166798a().m107935r(this.f91694D, CreateDeptData.class);
            if (createDeptData != null) {
                this.f91695E.setCreateDeptData(createDeptData);
            }
            this.f91695E.setGroupInfoHeaderListener(this);
            this.f91696e.addHeaderView(this.f91695E);
            this.f91696e.setGroupByLetter(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3 && resultCode == -1) {
            this.f91696e.m100227J();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f91717z = getActivity();
        this.f91692B = (ContactAllViewModel) new ViewModelProvider(this).get(ContactAllViewModel.class);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C24133R.id.btnLeft) {
            this.f91717z.onBackPressed();
        } else if (v11.getId() == C24133R.id.btnRight) {
            C6335d.m22919d().m23008u().mo22909i("BuildTeamDeptQRCodeFragment", "onClick right...");
            if (!f91690K.isEmpty()) {
                f91690K.clear();
            }
            C6518a.m23606k(this.f91717z, getString(C25727R.string.pcenter_team_new_success)).m23623s();
            BuildNewDeptActivity.f91630o = true;
            BuildPersonActivity.f91652H = true;
            this.f91717z.onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C24133R.layout.fragment_person2, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (BuildPersonActivity.f91652H && this.f91705n == 3) {
            this.f91704m = false;
            m99183u9();
            BuildNewDeptActivity.f91630o = false;
            BuildPersonActivity.f91652H = false;
        } else if (BuildNewDeptActivity.f91630o && this.f91705n == 3) {
            this.f91704m = false;
            if (this.f91695E != null && !TextUtils.isEmpty(f91689J)) {
                this.f91695E.setTvLabGroupNameText(f91689J);
            }
            BuildNewDeptActivity.f91630o = false;
            BuildPersonActivity.f91652H = false;
        }
        m99185x9(true);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        int i11;
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f91707p = arguments.getInt(C10883e.f36843a);
            this.f91708q = arguments.getInt(C10883e.f36847c);
            this.f91709r = arguments.getInt("TeamCode", 0);
            this.f91694D = arguments.getString("deptJsonData");
            this.f91701j = arguments.getBoolean("choiceModel");
            if ("addGroupMember".equals(arguments.getString("from")) || (i11 = this.f91707p) == C10883e.f36857h || i11 == C10883e.f36869n || i11 == C10883e.f36867m) {
                this.f91701j = true;
                arguments.putBoolean("choiceModel", true);
            }
            this.f91702k = arguments.getBoolean("onlyChoicePerson", false);
        }
        m99173w9(view);
    }

    /* renamed from: r9 */
    public final void m99180r9() {
        m99179q9();
    }

    /* renamed from: B9 */
    public void m99176B9(boolean isShow) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: E5 */
    public void mo99086E5(List<ContactsDepartmentInfo> departmentInfoLists) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: H4 */
    public void mo99089H4(final ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: N7 */
    public void mo99092N7(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: V7 */
    public void mo99097V7(final ContactPersonInfo personInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: X7 */
    public void mo99100X7(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: Y5 */
    public void mo99102Y5(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: b6 */
    public void mo99106b6(DeptItemView deptItemView) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: e4 */
    public void mo99110e4(ContactPersonInfo personInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: a1 */
    public void mo99105a1() {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: n3 */
    public void mo99113n3(ContactPersonInfo personInfo, boolean add) {
    }
}
