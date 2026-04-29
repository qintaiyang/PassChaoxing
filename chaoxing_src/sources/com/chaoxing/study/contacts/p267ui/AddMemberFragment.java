package com.chaoxing.study.contacts.p267ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ChooseMember;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.p267ui.C24478j;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;
import p790ns.C38006a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AddMemberFragment extends BaseFragment {

    /* renamed from: E */
    public static final int f91357E = 65506;

    /* renamed from: F */
    public static final int f91358F = 65507;

    /* renamed from: G */
    public static final int f91359G = 65508;

    /* renamed from: H */
    public static final int f91360H = 65509;

    /* renamed from: I */
    public static final int f91361I = 65510;

    /* renamed from: J */
    public static final int f91362J = 65511;

    /* renamed from: K */
    public static final int f91363K = 7;

    /* renamed from: C */
    public C24478j f91366C;

    /* renamed from: D */
    public View f91367D;

    /* renamed from: e */
    public Activity f91368e;

    /* renamed from: f */
    public Button f91369f;

    /* renamed from: g */
    public TextView f91370g;

    /* renamed from: h */
    public Button f91371h;

    /* renamed from: i */
    public SwipeListView f91372i;

    /* renamed from: j */
    public View f91373j;

    /* renamed from: k */
    public Button f91374k;

    /* renamed from: l */
    public Button f91375l;

    /* renamed from: m */
    public Button f91376m;

    /* renamed from: n */
    public Button f91377n;

    /* renamed from: o */
    public Button f91378o;

    /* renamed from: p */
    public Button f91379p;

    /* renamed from: q */
    public Button f91380q;

    /* renamed from: r */
    public Button f91381r;

    /* renamed from: s */
    public EditText f91382s;

    /* renamed from: t */
    public Button f91383t;

    /* renamed from: u */
    public View f91384u;

    /* renamed from: v */
    public String f91385v;

    /* renamed from: w */
    public boolean f91386w;

    /* renamed from: x */
    public boolean f91387x;

    /* renamed from: y */
    public List<ContactPersonInfo> f91388y = new ArrayList();

    /* renamed from: z */
    public List<ContactsDepartmentInfo> f91389z = new ArrayList();

    /* renamed from: A */
    public List<Group> f91364A = new ArrayList();

    /* renamed from: B */
    public List<ChooseMember> f91365B = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AddMemberFragment$a */
    public class ViewOnClickListenerC24211a implements View.OnClickListener {
        public ViewOnClickListenerC24211a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(AddMemberFragment.this.f91368e, (Class<?>) AllPersonSearchActivity.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("showContacts", true);
            bundle.putBoolean("choiceModel", true);
            intent.putExtras(bundle);
            AddMemberFragment.this.startActivityForResult(intent, 65510);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AddMemberFragment$b */
    public class C24212b implements C24478j.b {
        public C24212b() {
        }

        @Override // com.chaoxing.study.contacts.p267ui.C24478j.b
        /* renamed from: a */
        public void mo98909a(ChooseMember item) {
            AddMemberFragment.this.m98899G9(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AddMemberFragment$c */
    public class ViewOnClickListenerC24213c implements View.OnClickListener {
        public ViewOnClickListenerC24213c() {
        }

        public /* synthetic */ ViewOnClickListenerC24213c(AddMemberFragment addMemberFragment, ViewOnClickListenerC24211a viewOnClickListenerC24211a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C24133R.id.btnLeft) {
                AddMemberFragment.this.f91368e.setResult(0);
                AddMemberFragment.this.f91368e.finish();
            } else if (id2 == C24133R.id.btnAddFromOrganization) {
                AddMemberFragment.this.m98897C9();
            } else if (id2 == C24133R.id.btnAddFromMyOrganization) {
                AddMemberFragment.this.m98896B9();
            } else if (id2 == C24133R.id.btnAddFromMyFriends) {
                AddMemberFragment.this.m98895A9();
            } else if (id2 == C24133R.id.btnAddFromGroup) {
                AddMemberFragment.this.m98908z9();
            } else if (id2 == C24133R.id.btnAddFromContact) {
                AddMemberFragment.this.m98907x9();
            } else if (id2 == C24133R.id.btnRight) {
                AddMemberFragment addMemberFragment = AddMemberFragment.this;
                addMemberFragment.mo47636N9(addMemberFragment.f91365B);
            } else if (id2 == C24133R.id.btnAddFromPersonGroup) {
                AddMemberFragment.this.m98879E9();
            } else if (id2 == C24133R.id.btnAddFromMyAttention) {
                AddMemberFragment.this.m98878D9();
            } else if (id2 == C24133R.id.btnAddFromAttentionMy) {
                AddMemberFragment.this.m98893u9();
            } else if (id2 == C24133R.id.btnAddFromAttentionGropChat) {
                AddMemberFragment.this.m98894v9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m98878D9() {
        m98901I9(this.f91382s);
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(this.f91388y);
        bundle.putParcelableArrayList("selectedItems", arrayList);
        bundle.putInt("isfollower", 1);
        C8107h.m31050e(this, MyAttentionMember2OneFragment.class, bundle, 65511);
        MobclickAgent.onEvent(this.f91368e, "getIntoContacts");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m98879E9() {
        m98901I9(this.f91382s);
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(this.f91388y);
        bundle.putParcelableArrayList("selectedItems", arrayList);
        bundle.putBoolean("isAddMember", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.putInt(C10883e.f36843a, C10883e.f36873p);
        C8107h.m31050e(this, PersonGroupFragment.class, bundle, 65506);
        MobclickAgent.onEvent(this.f91368e, "getIntoContacts");
    }

    /* renamed from: L9 */
    public static AddMemberFragment m98880L9(Bundle args) {
        AddMemberFragment addMemberFragment = new AddMemberFragment();
        addMemberFragment.setArguments(args);
        return addMemberFragment;
    }

    /* renamed from: Q9 */
    private void m98881Q9() {
        ArrayList arrayList = new ArrayList();
        for (ContactsDepartmentInfo contactsDepartmentInfo : this.f91389z) {
            ChooseMember chooseMember = new ChooseMember();
            chooseMember.setDepartment(contactsDepartmentInfo);
            chooseMember.setMemberType(ChooseMember.MEMBER_TYPE.DEPARTMENT.ordinal());
            arrayList.add(chooseMember);
        }
        for (Group group : this.f91364A) {
            ChooseMember chooseMember2 = new ChooseMember();
            chooseMember2.setGroup(group);
            chooseMember2.setMemberType(ChooseMember.MEMBER_TYPE.GROUP.ordinal());
            arrayList.add(chooseMember2);
        }
        for (ContactPersonInfo contactPersonInfo : this.f91388y) {
            ChooseMember chooseMember3 = new ChooseMember();
            chooseMember3.setPersonal(contactPersonInfo);
            chooseMember3.setMemberType(ChooseMember.MEMBER_TYPE.PERSONAL.ordinal());
            arrayList.add(chooseMember3);
        }
        mo47636N9(arrayList);
    }

    private void initView(View view) {
        Button button = (Button) view.findViewById(C24133R.id.btnLeft);
        this.f91369f = button;
        ViewOnClickListenerC24211a viewOnClickListenerC24211a = null;
        button.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        TextView textView = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f91370g = textView;
        textView.setText(this.f91385v);
        Button button2 = (Button) view.findViewById(C24133R.id.btnRight);
        this.f91371h = button2;
        button2.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f91371h.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C24133R.id.lvMember);
        this.f91372i = swipeListView;
        swipeListView.m107073x(false);
        this.f91372i.m107217F(SwipeListView.f100641V0);
        this.f91373j = view.findViewById(C24133R.id.viewLoading);
        this.f91384u = view.findViewById(C24133R.id.parentView);
        m98903K9();
        m98902J9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m98893u9() {
        m98901I9(this.f91382s);
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(this.f91388y);
        bundle.putParcelableArrayList("selectedItems", arrayList);
        bundle.putInt("isfollower", 0);
        C8107h.m31050e(this, AttentionMemberFragment.class, bundle, 65506);
        MobclickAgent.onEvent(this.f91368e, "getIntoContacts");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m98894v9() {
        m98901I9(this.f91382s);
        Bundle extras = this.f91368e.getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putInt(C10883e.f36843a, C10883e.f36853f);
        extras.putBoolean("choiceModel", true);
        extras.putBoolean("onlyChoicePerson", true);
        C40307a.m163710d().mo63243d(this.f91368e, this, extras, 7);
    }

    /* renamed from: A9 */
    public final void m98895A9() {
        m98901I9(this.f91382s);
    }

    /* renamed from: B9 */
    public final void m98896B9() {
        m98901I9(this.f91382s);
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this.f91368e, (Class<?>) AddGroupMemberActivity.class);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(this.f91388y);
        bundle.putParcelableArrayList("selectedItems", arrayList);
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        arrayList2.addAll(this.f91389z);
        bundle.putParcelableArrayList("selectedDeptItems", arrayList2);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putBoolean("selUserInDept", true);
        bundle.putBoolean("choiceModel", true);
        intent.putExtra("onlyChoicePerson", !this.f91386w);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65509);
    }

    /* renamed from: C9 */
    public final void m98897C9() {
        m98901I9(this.f91382s);
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this.f91368e, (Class<?>) AddGroupMemberActivity.class);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(this.f91388y);
        bundle.putParcelableArrayList("selectedItems", arrayList);
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        arrayList2.addAll(this.f91389z);
        bundle.putParcelableArrayList("selectedDeptItems", arrayList2);
        bundle.putBoolean("selUserInDept", true);
        bundle.putBoolean("choiceModel", true);
        intent.putExtra("onlyChoicePerson", !this.f91386w);
        intent.putExtras(bundle);
        startActivityForResult(intent, 65507);
    }

    /* renamed from: F9 */
    public void m98898F9() {
        this.f91382s.setText("");
        m98901I9(this.f91382s);
    }

    /* renamed from: G9 */
    public final void m98899G9(ChooseMember member) {
        this.f91372i.m107220N();
        int i11 = 0;
        if (member.getMemberType() == ChooseMember.MEMBER_TYPE.PERSONAL.ordinal()) {
            ContactPersonInfo personal = member.getPersonal();
            while (true) {
                if (i11 >= this.f91388y.size()) {
                    break;
                }
                if (C26117w.m106852d(this.f91388y.get(i11).getUid(), personal.getUid())) {
                    this.f91388y.remove(i11);
                    break;
                }
                i11++;
            }
        } else if (member.getMemberType() == ChooseMember.MEMBER_TYPE.DEPARTMENT.ordinal()) {
            ContactsDepartmentInfo department = member.getDepartment();
            while (true) {
                if (i11 >= this.f91389z.size()) {
                    break;
                }
                if (C26117w.m106852d(this.f91389z.get(i11).getId(), department.getId())) {
                    this.f91389z.remove(i11);
                    break;
                }
                i11++;
            }
        } else if (member.getMemberType() == ChooseMember.MEMBER_TYPE.GROUP.ordinal()) {
            Group group = member.getGroup();
            while (true) {
                if (i11 >= this.f91364A.size()) {
                    break;
                }
                if (C26117w.m106852d(this.f91364A.get(i11).getId(), group.getId())) {
                    this.f91364A.remove(i11);
                    break;
                }
                i11++;
            }
        }
        m98881Q9();
    }

    /* renamed from: H9 */
    public void m98900H9() {
        this.f91373j.setVisibility(8);
    }

    /* renamed from: I9 */
    public void m98901I9(View view) {
        ((InputMethodManager) this.f91368e.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: J9 */
    public final void m98902J9() {
        ViewOnClickListenerC24211a viewOnClickListenerC24211a = null;
        View viewInflate = LayoutInflater.from(this.f91368e).inflate(C24133R.layout.view_add_member_header, (ViewGroup) null);
        Button button = (Button) viewInflate.findViewById(C24133R.id.btnAddFromOrganization);
        this.f91374k = button;
        button.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        Button button2 = (Button) viewInflate.findViewById(C24133R.id.btnAddFromMyOrganization);
        this.f91375l = button2;
        button2.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        Button button3 = (Button) viewInflate.findViewById(C24133R.id.btnAddFromMyFriends);
        this.f91376m = button3;
        button3.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        Button button4 = (Button) viewInflate.findViewById(C24133R.id.btnAddFromGroup);
        this.f91377n = button4;
        button4.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        Button button5 = (Button) viewInflate.findViewById(C24133R.id.btnAddFromPersonGroup);
        this.f91378o = button5;
        button5.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        Button button6 = (Button) viewInflate.findViewById(C24133R.id.btnAddFromMyAttention);
        this.f91379p = button6;
        button6.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        Button button7 = (Button) viewInflate.findViewById(C24133R.id.btnAddFromAttentionMy);
        this.f91380q = button7;
        button7.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        Button button8 = (Button) viewInflate.findViewById(C24133R.id.btnAddFromAttentionGropChat);
        this.f91381r = button8;
        button8.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        EditText editText = (EditText) viewInflate.findViewById(C24133R.id.etContact);
        this.f91382s = editText;
        mo47637P9(editText);
        Button button9 = (Button) viewInflate.findViewById(C24133R.id.btnAddFromContact);
        this.f91383t = button9;
        button9.setOnClickListener(new ViewOnClickListenerC24213c(this, viewOnClickListenerC24211a));
        this.f91372i.addHeaderView(viewInflate);
        C24478j c24478j = new C24478j(this.f91368e, this.f91365B);
        this.f91366C = c24478j;
        c24478j.m100096b(new C24212b());
        this.f91372i.setAdapter((BaseAdapter) this.f91366C);
    }

    /* renamed from: K9 */
    public final void m98903K9() {
        View viewInflate = LayoutInflater.from(this.f91368e).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f91367D = viewInflate;
        viewInflate.setOnClickListener(new ViewOnClickListenerC24211a());
        ((SearchBar) this.f91367D.findViewById(C24133R.id.searchBar)).setSearchText(getString(C24133R.string.chaoxing_finding_hint));
        this.f91372i.addHeaderView(this.f91367D);
    }

    /* renamed from: M9 */
    public void m98904M9() {
        this.f91373j.setVisibility(0);
    }

    /* renamed from: O9 */
    public final void m98905O9() {
        int size = this.f91365B.size();
        if (size == 0) {
            this.f91371h.setText("提交");
            this.f91371h.setVisibility(8);
            return;
        }
        this.f91371h.setText("提交(" + size + ")");
        this.f91371h.setVisibility(0);
    }

    /* renamed from: w9 */
    public void m98906w9(ContactPersonInfo personal) {
        this.f91388y.add(personal);
        m98881Q9();
    }

    /* renamed from: x9 */
    public final void m98907x9() {
        String strTrim = this.f91382s.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            C6518a.m23606k(this.f91368e, "联系方式不能为空").m23623s();
        } else {
            mo47645y9("", strTrim);
        }
    }

    /* renamed from: z9 */
    public final void m98908z9() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.addAll(this.f91388y);
        bundle.putParcelableArrayList("selectedItems", arrayList);
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        arrayList2.addAll(this.f91364A);
        bundle.putParcelableArrayList("selectedGroupItems", arrayList2);
        bundle.putBoolean("onlyChoicePerson", !this.f91387x);
        C40307a.m163717k().mo63312a(this.f91368e, this, bundle, 65508);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<ContactPersonInfo> arrayListMo63250k;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65506 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = C38006a.m156580b(true);
            }
            if (parcelableArrayListExtra != null) {
                this.f91388y.clear();
                this.f91388y.addAll(parcelableArrayListExtra);
                m98881Q9();
                return;
            }
            return;
        }
        if (requestCode == 65511 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            if (arrayListM156580b != null) {
                this.f91388y.clear();
                this.f91388y.addAll(arrayListM156580b);
                m98881Q9();
                return;
            }
            return;
        }
        if (requestCode == 65507 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra2 == null) {
                parcelableArrayListExtra2 = C38006a.m156580b(true);
            }
            if (parcelableArrayListExtra2 != null) {
                this.f91388y.clear();
                this.f91388y.addAll(parcelableArrayListExtra2);
            }
            ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra3 != null) {
                this.f91389z.clear();
                this.f91389z.addAll(parcelableArrayListExtra3);
            }
            if (parcelableArrayListExtra2 != null && parcelableArrayListExtra3 != null) {
                m98881Q9();
                return;
            }
            return;
        }
        if (requestCode == 65509 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra4 == null) {
                parcelableArrayListExtra4 = C38006a.m156580b(true);
            }
            if (parcelableArrayListExtra4 != null) {
                this.f91388y.clear();
                this.f91388y.addAll(parcelableArrayListExtra4);
            }
            ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra5 != null) {
                this.f91389z.clear();
                this.f91389z.addAll(parcelableArrayListExtra5);
            }
            if (parcelableArrayListExtra4 != null && parcelableArrayListExtra5 != null) {
                m98881Q9();
                return;
            }
            return;
        }
        if (requestCode == 65508 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra6 == null) {
                parcelableArrayListExtra6 = C38006a.m156580b(true);
            }
            if (parcelableArrayListExtra6 != null) {
                this.f91388y.clear();
                this.f91388y.addAll(parcelableArrayListExtra6);
            }
            ArrayList parcelableArrayListExtra7 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (parcelableArrayListExtra7 != null) {
                this.f91364A.clear();
                this.f91364A.addAll(parcelableArrayListExtra7);
            }
            if (parcelableArrayListExtra6 != null && parcelableArrayListExtra7 != null) {
                m98881Q9();
                return;
            }
            return;
        }
        if (requestCode == 65510 && resultCode == -1) {
            if (data != null) {
                ArrayList<ContactPersonInfo> parcelableArrayListExtra8 = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra8 == null) {
                    parcelableArrayListExtra8 = C38006a.m156580b(true);
                }
                if (parcelableArrayListExtra8 != null) {
                    this.f91388y.clear();
                    this.f91388y.addAll(parcelableArrayListExtra8);
                    m98881Q9();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 7 && resultCode == -1 && data != null && (arrayListMo63250k = C40307a.m163710d().mo63250k(data.getExtras())) != null) {
            this.f91388y.clear();
            this.f91388y.addAll(arrayListMo63250k);
            m98881Q9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f91368e = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        this.f91385v = arguments.getString("title", getString(C24133R.string.pcenter_notes_group_new_member));
        this.f91386w = arguments.getBoolean("chooseDepartment");
        this.f91387x = arguments.getBoolean("chooseGroup");
        View viewInflate = inflater.inflate(C24133R.layout.fragment_add_member, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: N9 */
    public void mo47636N9(List<ChooseMember> memberList) {
    }

    /* renamed from: P9 */
    public void mo47637P9(EditText etContact) {
    }

    /* renamed from: y9 */
    public void mo47645y9(String name, String contact) {
    }
}
