package com.chaoxing.study.contacts.p267ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.p267ui.C24461a0;
import com.chaoxing.study.contacts.widget.C24547s;
import com.chaoxing.study.contacts.widget.PersonGroupItemNewView;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeExpandableListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p790ns.C38006a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonGroupFragment extends BaseFragment implements View.OnClickListener, C24461a0.d {

    /* renamed from: L */
    public static final String f92393L = "addGroupMember";

    /* renamed from: M */
    public static final int f92394M = 1;

    /* renamed from: N */
    public static final int f92395N = 2;

    /* renamed from: O */
    public static final int f92396O = 4;

    /* renamed from: P */
    public static final int f92397P = 3;

    /* renamed from: Q */
    public static final int f92398Q = 5;

    /* renamed from: R */
    public static final int f92399R = 6;

    /* renamed from: S */
    public static final int f92400S = 11;

    /* renamed from: T */
    public static int f92401T = 2046;

    /* renamed from: U */
    public static final int f92402U = 1004;

    /* renamed from: A */
    public TextView f92403A;

    /* renamed from: B */
    public View f92404B;

    /* renamed from: C */
    public List<PersonGroup> f92405C;

    /* renamed from: D */
    public Activity f92406D;

    /* renamed from: E */
    public C24461a0 f92407E;

    /* renamed from: F */
    public C24207u f92408F;

    /* renamed from: e */
    public SwipeListView f92414e;

    /* renamed from: f */
    public CheckBox f92415f;

    /* renamed from: g */
    public View f92416g;

    /* renamed from: h */
    public ImageView f92417h;

    /* renamed from: i */
    public ContactsDepartmentInfo f92418i;

    /* renamed from: j */
    public String f92419j;

    /* renamed from: k */
    public boolean f92420k;

    /* renamed from: n */
    public View f92423n;

    /* renamed from: r */
    public int f92427r;

    /* renamed from: s */
    public int f92428s;

    /* renamed from: u */
    public int f92430u;

    /* renamed from: v */
    public ViewGroup f92431v;

    /* renamed from: w */
    public Button f92432w;

    /* renamed from: x */
    public TextView f92433x;

    /* renamed from: y */
    public Button f92434y;

    /* renamed from: z */
    public TextView f92435z;

    /* renamed from: l */
    public int f92421l = 0;

    /* renamed from: m */
    public boolean f92422m = false;

    /* renamed from: o */
    public boolean f92424o = false;

    /* renamed from: p */
    public int f92425p = 1;

    /* renamed from: q */
    public boolean f92426q = false;

    /* renamed from: t */
    public boolean f92429t = false;

    /* renamed from: G */
    public ArrayList<PersonGroup> f92409G = new ArrayList<>();

    /* renamed from: H */
    public ArrayList<PersonGroup> f92410H = new ArrayList<>();

    /* renamed from: I */
    public boolean f92411I = false;

    /* renamed from: J */
    public String f92412J = "";

    /* renamed from: K */
    public List<ContactPersonInfo> f92413K = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupFragment$a */
    public class C24405a implements InterfaceC26057a {
        public C24405a() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            PersonGroupFragment.this.f92416g.setVisibility(8);
            PersonGroupFragment.this.f92414e.m107125i();
            if (obj == null) {
                return;
            }
            TDataList tDataList = (TDataList) obj;
            if (tDataList.getResult() != 1) {
                String errorMsg = tDataList.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，获取分组列表失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(PersonGroupFragment.this.f92406D, errorMsg).m23623s();
                return;
            }
            if (tDataList.getData() != null) {
                List list = tDataList.getData().getList();
                PersonGroupFragment.this.f92405C.clear();
                if (list.isEmpty()) {
                    PersonGroupFragment.this.m99784K9(true);
                } else {
                    PersonGroupFragment.this.f92405C.addAll(list);
                    PersonGroupFragment.this.f92407E.notifyDataSetChanged();
                }
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            PersonGroupFragment.this.f92416g.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupFragment$b */
    public class C24406b implements PullToRefreshListView.InterfaceC26152c {
        public C24406b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            PersonGroupFragment.this.m99783F9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupFragment$c */
    public class C24407c implements AdapterView.OnItemClickListener {
        public C24407c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (view instanceof PersonGroupItemNewView) {
                PersonGroupItemNewView personGroupItemNewView = (PersonGroupItemNewView) view;
                PersonGroup personInfo = personGroupItemNewView.getPersonInfo();
                if (personInfo != null && TextUtils.equals(personInfo.getName(), "特别关注")) {
                    C40307a.m163721o().mo63329b();
                }
                PersonGroupFragment.this.m99790z9(personInfo, personGroupItemNewView);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupFragment$d */
    public class C24408d implements AdapterView.OnItemLongClickListener {
        public C24408d() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (!PersonGroupFragment.this.f92420k && !PersonGroupFragment.this.f92411I) {
                PersonGroupFragment.this.m99778A9();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupFragment$e */
    public class C24409e implements C24547s.c {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f92440a;

        public C24409e(final PopupWindow val$pop) {
            this.f92440a = val$pop;
        }

        @Override // com.chaoxing.study.contacts.widget.C24547s.c
        /* renamed from: a */
        public void mo99791a(int str) {
            if (str == C24133R.string.myfriend_createGroup) {
                this.f92440a.dismiss();
                PersonGroupFragment.this.m99760I9();
            } else if (str == C25727R.string.common_batch_edit) {
                this.f92440a.dismiss();
                PersonGroupFragment.this.m99778A9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.PersonGroupFragment$f */
    public class C24410f implements InterfaceC26057a {

        /* renamed from: a */
        public final /* synthetic */ PersonGroup f92442a;

        public C24410f(final PersonGroup val$personGroup) {
            this.f92442a = val$personGroup;
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            PersonGroupFragment.this.f92416g.setVisibility(8);
            PersonGroupFragment.this.f92414e.m107125i();
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() != 1) {
                String errorMsg = tData.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，删除分组失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(PersonGroupFragment.this.f92406D, errorMsg).m23623s();
                return;
            }
            PersonGroupFragment.this.f92405C.remove(this.f92442a);
            PersonGroupFragment.this.f92407E.notifyDataSetChanged();
            if (PersonGroupFragment.this.f92405C.isEmpty()) {
                PersonGroupFragment.this.m99784K9(true);
                if (PersonGroupFragment.this.f92422m) {
                    PersonGroupFragment personGroupFragment = PersonGroupFragment.this;
                    personGroupFragment.f92414e.removeHeaderView(personGroupFragment.f92423n);
                }
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            PersonGroupFragment.this.f92416g.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 5) {
            if (resultCode == -1) {
                this.f92406D.setResult(-1, new Intent());
                this.f92406D.finish();
            }
        } else if (requestCode == 6) {
            if (resultCode == -1 && data != null) {
                this.f92406D.setResult(-1, data);
                this.f92406D.finish();
            }
        } else if (requestCode == 1) {
            if (resultCode == -1 && data != null) {
                this.f92406D.setResult(-1, data);
                this.f92406D.finish();
            }
        } else if (requestCode == 4 && resultCode == -1) {
            m99759H9();
            m99786j9();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    /* renamed from: C9 */
    private void m99757C9(View view) {
        this.f92431v = (ViewGroup) view.findViewById(C24133R.id.vg_no_list_tip);
        this.f92403A = (TextView) view.findViewById(C24133R.id.tv_no_data_tip);
        this.f92415f = (CheckBox) view.findViewById(C24133R.id.btnAllSel);
        this.f92414e = (SwipeListView) view.findViewById(C24133R.id.listView);
        this.f92416g = view.findViewById(C24133R.id.pbWait);
        ImageView imageView = (ImageView) view.findViewById(C24133R.id.ivLoad);
        this.f92417h = imageView;
        imageView.setOnClickListener(this);
        this.f92416g.setVisibility(8);
        this.f92417h.setVisibility(8);
        this.f92432w = (Button) view.findViewById(C24133R.id.btnLeft);
        this.f92434y = (Button) view.findViewById(C24133R.id.btnRight);
        this.f92435z = (TextView) view.findViewById(C24133R.id.btnRight2);
        TextView textView = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f92433x = textView;
        textView.setVisibility(0);
    }

    /* renamed from: G9 */
    private void m99758G9(boolean selAll) {
        if (selAll) {
            this.f92415f.setChecked(true);
            this.f92415f.setText(getString(C24133R.string.message_contacts_checkAll));
        } else {
            this.f92415f.setChecked(false);
            this.f92415f.setText(getString(C24133R.string.message_contacts_notcheckAll));
        }
    }

    /* renamed from: H9 */
    private void m99759H9() {
        this.f92405C.clear();
        this.f92405C.addAll(C24207u.m98747O());
        this.f92407E.notifyDataSetChanged();
        if (this.f92405C.isEmpty()) {
            m99784K9(true);
            if (this.f92422m) {
                this.f92414e.removeHeaderView(this.f92423n);
                return;
            }
            return;
        }
        m99784K9(false);
        if (this.f92422m) {
            m99776v9();
        }
    }

    /* renamed from: J9 */
    private void m99761J9(View v11) {
        C24547s c24547s = new C24547s();
        PopupWindow popupWindowM100407c = c24547s.m100407c(this.f92406D);
        c24547s.m100409e(new C24409e(popupWindowM100407c));
        popupWindowM100407c.showAsDropDown(v11);
        C6778g.m24682d().m24684b(popupWindowM100407c);
    }

    /* renamed from: L9 */
    private void m99762L9(View v11) {
        SwipeListView swipeListView = this.f92414e;
        if (swipeListView != null && swipeListView.m107218G()) {
            this.f92414e.m107220N();
        }
        m99761J9(v11);
    }

    /* renamed from: M9 */
    private void m99763M9() {
        if (this.f92411I) {
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("selectedItems", this.f92409G);
            this.f92406D.setResult(-1, intent);
            this.f92406D.finish();
            return;
        }
        if (this.f92420k) {
            Intent intent2 = new Intent();
            intent2.putParcelableArrayListExtra("selectPersonGroups", this.f92410H);
            this.f92406D.setResult(-1, intent2);
            this.f92406D.finish();
        }
    }

    /* renamed from: N9 */
    private void m99764N9() {
        ArrayList<PersonGroup> arrayList = this.f92410H;
        if (arrayList != null) {
            int size = arrayList.size();
            if (this.f92420k) {
                String string = getString(C25727R.string.comment_done) + "(" + size + ")";
                if (size == 0) {
                    string = getString(C25727R.string.comment_done);
                }
                this.f92434y.setText(string);
                this.f92434y.setClickable(true);
                this.f92434y.setTextColor(ContextCompat.getColor(this.f92406D, C24133R.color.normal_blue));
                return;
            }
            if (size == 0) {
                this.f92434y.setText(getString(C25727R.string.comment_done));
                this.f92434y.setClickable(false);
                this.f92434y.setTextColor(ContextCompat.getColor(this.f92406D, C24133R.color.normal_gray));
                return;
            }
            this.f92434y.setText(getString(C25727R.string.comment_done) + "(" + size + ")");
            this.f92434y.setClickable(true);
            this.f92434y.setTextColor(ContextCompat.getColor(this.f92406D, C24133R.color.normal_blue));
        }
    }

    /* renamed from: v9 */
    private void m99776v9() {
        if (this.f92422m) {
            int headerViewsCount = this.f92414e.getHeaderViewsCount();
            for (int i11 = 0; i11 < headerViewsCount; i11++) {
                if (this.f92423n.equals(this.f92414e.getChildAt(i11))) {
                    return;
                }
            }
            this.f92414e.addHeaderView(this.f92423n);
            this.f92423n.setOnClickListener(this);
        }
    }

    /* renamed from: y9 */
    private void m99777y9() {
        this.f92414e.addHeaderView(LayoutInflater.from(this.f92406D).inflate(C24133R.layout.fragment_person_group_tip_header, (ViewGroup) null));
    }

    /* renamed from: A9 */
    public final void m99778A9() {
        Bundle bundle = new Bundle();
        bundle.putInt("Sort_Key", 9);
        C8107h.m31046a(getContext(), PersonGroupSortFragment.class, bundle);
    }

    /* renamed from: B9 */
    public void m99779B9() {
        if (TextUtils.isEmpty(this.f92412J)) {
            this.f92433x.setText(this.f92406D.getString(C25727R.string.pcenter_message_my_Persongroup));
        } else {
            this.f92433x.setText(this.f92412J);
        }
        this.f92432w.setVisibility(0);
        this.f92435z.setText(C25727R.string.edit);
        this.f92435z.setTextColor(this.f92406D.getResources().getColor(C24133R.color.normal_black));
        if (!this.f92420k) {
            this.f92434y.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
        }
        if (this.f92411I) {
            this.f92434y.setVisibility(8);
            this.f92435z.setVisibility(8);
        } else {
            this.f92434y.setVisibility(0);
            this.f92435z.setVisibility(0);
        }
        this.f92432w.setOnClickListener(this);
        this.f92434y.setOnClickListener(this);
        this.f92435z.setOnClickListener(this);
        this.f92414e.setOnItemClickListener(new C24407c());
        this.f92414e.setOnItemLongClickListener(new C24408d());
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24461a0.d
    /* renamed from: C2 */
    public void mo99780C2(PersonGroup personGroup) {
        this.f92414e.m107220N();
        m99778A9();
    }

    /* renamed from: D9 */
    public final void m99781D9() {
        if (C33960f.m137136l(this.f92406D)) {
            m99783F9();
        } else {
            this.f92414e.m107125i();
            C6518a.m23606k(this.f92406D, "亲，请检查你的网络连接…").m23623s();
        }
    }

    /* renamed from: E9 */
    public void m99782E9(boolean hasFocus) {
        C24461a0 c24461a0;
        if (this.f92414e == null || (c24461a0 = this.f92407E) == null) {
            return;
        }
        c24461a0.notifyDataSetChanged();
    }

    /* renamed from: F9 */
    public final void m99783F9() {
        if (C33960f.m137136l(this.f92406D)) {
            this.f92408F.m98837u0(new C24405a());
        } else {
            this.f92414e.m107125i();
            C6518a.m23606k(this.f92406D, "亲，请检查你的网络连接…").m23623s();
        }
    }

    /* renamed from: K9 */
    public void m99784K9(boolean isShow) {
        this.f92431v.setVisibility(isShow ? 0 : 8);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24461a0.d
    /* renamed from: P0 */
    public void mo99785P0(final PersonGroup personGroup) {
        this.f92414e.m107220N();
        this.f92408F.m98783H0(this.f92406D, personGroup.getId() + "", null, new C24410f(personGroup));
    }

    /* renamed from: w9 */
    public void m99787w9() {
        this.f92414e.mo107119c();
        if (TextUtils.isEmpty(this.f92419j)) {
            this.f92414e.setOnRefreshListener(new C24406b());
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24461a0.d
    /* renamed from: x1 */
    public void mo99788x1(PersonGroup personGroup) {
        this.f92414e.m107220N();
        Intent intent = new Intent(this.f92406D, (Class<?>) ModifyPersonGroupActivity.class);
        intent.putExtra("personGroup", personGroup);
        startActivity(intent);
    }

    /* renamed from: z9 */
    public final void m99790z9(PersonGroup personGroup, PersonGroupItemNewView itemView) {
        int i11 = 0;
        if (this.f92420k && !this.f92411I) {
            if (itemView.f93280b.isChecked()) {
                itemView.f93280b.setChecked(false);
                while (true) {
                    if (i11 >= this.f92410H.size()) {
                        break;
                    }
                    if (personGroup.getId() == this.f92410H.get(i11).getId()) {
                        this.f92410H.remove(i11);
                        break;
                    }
                    i11++;
                }
            } else {
                itemView.f93280b.setChecked(true);
                this.f92410H.add(personGroup);
            }
            m99764N9();
            return;
        }
        if (personGroup == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putParcelable("personGroup", personGroup);
        arguments.putBoolean("isShowAll", false);
        int i12 = this.f92427r;
        if (i12 == C10883e.f36861j || i12 == C10883e.f36857h) {
            C8107h.m31050e(this, PersonGroupMemberFragment.class, arguments, 5);
        } else if (i12 == C10883e.f36822F || i12 == C10883e.f36853f || i12 == C10883e.f36873p) {
            C8107h.m31050e(this, PersonGroupMemberFragment.class, arguments, 6);
        } else {
            C8107h.m31046a(getContext(), PersonGroupMemberFragment.class, arguments);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m99760I9() {
        C40307a.m163721o().mo63331d();
        startActivityForResult(new Intent(this.f92406D, (Class<?>) ModifyPersonGroupActivity.class), 4);
    }

    /* renamed from: j9 */
    public final void m99786j9() {
        m99789x9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        C40307a.m163721o().mo63330c();
        if (arguments != null) {
            this.f92419j = arguments.getString("kw");
            this.f92422m = arguments.getBoolean("showSearchHeader", false);
            this.f92427r = arguments.getInt(C10883e.f36843a, 0);
            this.f92420k = arguments.getBoolean("choiceModel", false);
            this.f92421l = arguments.getInt("choiceModelFlag", 0);
            this.f92410H = arguments.getParcelableArrayList("selectPersonGroups");
            this.f92409G = arguments.getParcelableArrayList("selectedItems");
            this.f92411I = arguments.getBoolean("isAddMember", false);
            this.f92412J = arguments.getString("title");
        }
        if (!this.f92420k || !this.f92411I) {
            this.f92414e.m107217F(SwipeExpandableListView.f100625c0);
        }
        m99787w9();
        m99777y9();
        m99779B9();
        m99764N9();
        this.f92414e.m107074y();
        this.f92408F = C24207u.m98746M(this.f92406D);
        this.f92405C = new ArrayList();
        C24461a0 c24461a0 = new C24461a0(this.f92405C, this.f92406D, this.f92421l);
        this.f92407E = c24461a0;
        c24461a0.m100033e(this);
        this.f92407E.m100032d(this.f92420k);
        this.f92407E.m100035g(this.f92410H);
        this.f92414e.setAdapter((BaseAdapter) this.f92407E);
        m99781D9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f92406D = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C24133R.id.btnLeft) {
            this.f92406D.onBackPressed();
        } else if (v11.getId() == C24133R.id.btnRight) {
            if (!this.f92420k && !this.f92411I) {
                m99760I9();
            } else {
                m99763M9();
            }
        } else if (v11.getId() == C24133R.id.btnRight2) {
            if (!this.f92420k && !this.f92411I) {
                m99778A9();
            }
        } else if (v11.getId() != C24133R.id.ivLoad && v11 == this.f92423n) {
            Intent intent = new Intent(this.f92406D, (Class<?>) SearchPersonGroupMemberActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            if (arguments.containsKey("personGroup")) {
                arguments.remove("personGroup");
            }
            arguments.putBoolean("isShowAll", true);
            if (this.f92411I) {
                arguments.putParcelableArrayList("selectedItems", this.f92409G);
                arguments.putBoolean("choiceModel", true);
                intent.putExtras(arguments);
                startActivityForResult(intent, 1);
            } else {
                intent.putExtras(arguments);
                startActivityForResult(intent, 1);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f92423n = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        View viewInflate = inflater.inflate(C24133R.layout.fragment_person_group, (ViewGroup) null);
        this.f92404B = viewInflate;
        m99757C9(viewInflate);
        View view = this.f92404B;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m99759H9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: x9 */
    public void m99789x9() {
        C40307a.m163721o().mo63328a();
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("pid", "");
        bundle.putString("from", "addGroupMember");
        bundle.putInt(C10883e.f36843a, C10883e.f36863k);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        List<PersonGroup> list = this.f92405C;
        if (list != null && list.size() > 0) {
            bundle.putParcelable("personGroup", this.f92405C.get(0));
        }
        bundle.putInt("falg", 101);
        bundle.putParcelableArrayList("list_person", (ArrayList) this.f92413K);
        C38006a.m156581c(new ArrayList());
        C8107h.m31050e(this, AllContactNewFragment2.class, bundle, 1004);
    }
}
