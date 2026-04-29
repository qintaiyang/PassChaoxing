package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.note.bean.CooperateNoteMember;
import com.chaoxing.mobile.note.bean.CooperateNoteMembers;
import com.chaoxing.mobile.note.viewmodel.CooperateNoteMemberViewModel;
import com.chaoxing.mobile.office.widget.OffsetLinearLayoutManager;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.AddPersonGroupMemberActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import e20.InterfaceC32703g;
import i20.InterfaceC33815h;
import java.util.ArrayList;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p509d9.InterfaceC32467c;
import p548ek.C32825f;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CooperaterMemberFragment extends BaseSearchFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: F */
    public static final int f62848F = 65282;

    /* renamed from: G */
    public static final int f62849G = 65285;

    /* renamed from: H */
    public static final int f62850H = 1004;

    /* renamed from: I */
    public static final String f62851I = "addGroupMember";

    /* renamed from: h */
    public View f62857h;

    /* renamed from: i */
    public SwipeRecyclerView f62858i;

    /* renamed from: j */
    public CooperateNoteMemberListAdapter f62859j;

    /* renamed from: k */
    public View f62860k;

    /* renamed from: l */
    public TextView f62861l;

    /* renamed from: m */
    public View f62862m;

    /* renamed from: n */
    public SearchBar f62863n;

    /* renamed from: o */
    public View f62864o;

    /* renamed from: p */
    public View f62865p;

    /* renamed from: q */
    public CToolbar f62866q;

    /* renamed from: r */
    public ActionView f62867r;

    /* renamed from: s */
    public ActionView f62868s;

    /* renamed from: t */
    public ActionView f62869t;

    /* renamed from: u */
    public AppCompatTextView f62870u;

    /* renamed from: w */
    public CooperateNoteMemberViewModel f62872w;

    /* renamed from: x */
    public OffsetLinearLayoutManager f62873x;

    /* renamed from: y */
    public SmartRefreshLayout f62874y;

    /* renamed from: v */
    public Handler f62871v = new Handler();

    /* renamed from: z */
    public SelPersonInfo f62875z = new SelPersonInfo();

    /* renamed from: A */
    public boolean f62852A = false;

    /* renamed from: B */
    public InterfaceC37626h f62853B = new C17492c();

    /* renamed from: C */
    public InterfaceC37623e f62854C = new C17493d();

    /* renamed from: D */
    public Paint f62855D = new Paint();

    /* renamed from: E */
    public CToolbar.InterfaceC8173c f62856E = new C17496g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$a */
    public class C17490a implements Observer<TData<String>> {
        public C17490a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TData<String> stringTData) {
            if (stringTData == null || stringTData.getResult() != 1) {
                C6518a.m23606k(CooperaterMemberFragment.this.getContext(), (stringTData == null || TextUtils.isEmpty(stringTData.getErrorMsg())) ? "添加失败" : stringTData.getErrorMsg()).m23623s();
            } else {
                C6518a.m23606k(CooperaterMemberFragment.this.getContext(), "添加成功").m23623s();
                CooperaterMemberFragment.this.f62852A = true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$b */
    public class C17491b implements Observer<ArrayList<CooperateNoteMember>> {
        public C17491b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<CooperateNoteMember> cooperateNoteMembers) {
            CooperaterMemberFragment cooperaterMemberFragment = CooperaterMemberFragment.this;
            cooperaterMemberFragment.m68211P9(cooperaterMemberFragment.f62872w.m73300l().size());
            if (CooperaterMemberFragment.this.f62859j != null) {
                CooperaterMemberFragment.this.f62859j.notifyDataSetChanged();
            }
            if (!CooperaterMemberFragment.this.f62872w.m73302n()) {
                CooperaterMemberFragment.this.f62864o.setVisibility(0);
            } else {
                CooperaterMemberFragment.this.f62864o.setVisibility(8);
                CooperaterMemberFragment.this.m68212R9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$c */
    public class C17492c implements InterfaceC37626h {
        public C17492c() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            CooperateNoteMember cooperateNoteMemberM68190o = CooperaterMemberFragment.this.f62859j.m68190o(position);
            if (TextUtils.equals(cooperateNoteMemberM68190o.getPuid(), AccountManager.m97946E().m97969F().getPuid()) || TextUtils.equals(cooperateNoteMemberM68190o.getPuid(), CooperaterMemberFragment.this.f62872w.m73295g())) {
                return;
            }
            if (!TextUtils.isEmpty(CooperaterMemberFragment.this.f62872w.m73298j()) && TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), CooperaterMemberFragment.this.f62872w.m73295g())) {
                CooperaterMemberFragment cooperaterMemberFragment = CooperaterMemberFragment.this;
                rightMenu.m154641a(cooperaterMemberFragment.m68202E9(cooperaterMemberFragment.getResources().getString(C8207R.string.note_heji_transfer_other), CooperaterMemberFragment.this.getResources().getColor(C8207R.color.color_ff9500)));
            }
            if (TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), CooperaterMemberFragment.this.f62872w.m73295g())) {
                CooperaterMemberFragment cooperaterMemberFragment2 = CooperaterMemberFragment.this;
                rightMenu.m154641a(cooperaterMemberFragment2.m68202E9(cooperaterMemberFragment2.getResources().getString(C8207R.string.common_remove), CooperaterMemberFragment.this.getResources().getColor(C8207R.color.common_delete)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$d */
    public class C17493d implements InterfaceC37623e {
        public C17493d() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            CooperateNoteMember cooperateNoteMemberM68190o = CooperaterMemberFragment.this.f62859j.m68190o(position);
            int iM154651c = menuBridge.m154651c();
            if (TextUtils.isEmpty(CooperaterMemberFragment.this.f62872w.m73298j())) {
                CooperaterMemberFragment.this.m68228D9(cooperateNoteMemberM68190o);
            } else if (iM154651c == 0) {
                CooperaterMemberFragment.this.m68231Q9(cooperateNoteMemberM68190o);
            } else if (iM154651c == 1) {
                CooperaterMemberFragment.this.m68228D9(cooperateNoteMemberM68190o);
            }
            CooperaterMemberFragment.this.f62858i.m131421s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$e */
    public class C17494e implements Observer<TData<String>> {
        public C17494e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TData<String> stringTData) {
            if (stringTData == null || stringTData.getResult() != 1) {
                C6518a.m23606k(CooperaterMemberFragment.this.getContext(), (stringTData == null || TextUtils.isEmpty(stringTData.getErrorMsg())) ? "转移权限失败" : stringTData.getErrorMsg()).m23623s();
                return;
            }
            C6518a.m23606k(CooperaterMemberFragment.this.getContext(), "转移权限成功").m23623s();
            C32825f.m133578j().m133606y(CooperaterMemberFragment.this.f62872w.m73298j(), CooperaterMemberFragment.this.getContext().getApplicationContext());
            CooperaterMemberFragment.this.f62852A = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$f */
    public class C17495f implements Observer<TData<String>> {
        public C17495f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TData<String> stringTData) {
            if (stringTData == null || stringTData.getResult() != 1) {
                C6518a.m23606k(CooperaterMemberFragment.this.getContext(), (stringTData == null || TextUtils.isEmpty(stringTData.getErrorMsg())) ? "删除失败" : stringTData.getErrorMsg()).m23623s();
            } else {
                C6518a.m23606k(CooperaterMemberFragment.this.getContext(), "删除成功").m23623s();
                CooperaterMemberFragment.this.f62852A = true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$g */
    public class C17496g implements CToolbar.InterfaceC8173c {
        public C17496g() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == CooperaterMemberFragment.this.f62866q.getLeftAction()) {
                CooperaterMemberFragment.this.getActivity().finish();
            } else if (actionView == CooperaterMemberFragment.this.f62866q.getRightAction()) {
                CooperaterMemberFragment.this.m68200B9();
            } else {
                CooperaterMemberFragment.this.f62866q.getRightAction2();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$h */
    public class C17497h implements InterfaceC33815h {
        public C17497h() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            CooperaterMemberFragment.this.m68209M9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$i */
    public class C17498i implements InterfaceC37621c {
        public C17498i() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            CooperaterMemberFragment.this.getContext().startActivity(C24702w.m101054a(CooperaterMemberFragment.this.getContext(), CooperaterMemberFragment.this.f62859j.m68190o(position).getPuid()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CooperaterMemberFragment$j */
    public class C17499j implements Observer<TData<CooperateNoteMembers>> {
        public C17499j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<CooperateNoteMembers> data) {
            CooperaterMemberFragment.this.f62857h.setVisibility(8);
            if (CooperaterMemberFragment.this.f62874y.mo121860d()) {
                CooperaterMemberFragment.this.f62874y.mo121849V();
            }
            if (data == null || data.getResult() != 1) {
                CooperaterMemberFragment.this.f62865p.setVisibility(0);
            } else {
                CooperaterMemberFragment.this.f62865p.setVisibility(8);
            }
            CooperaterMemberFragment cooperaterMemberFragment = CooperaterMemberFragment.this;
            cooperaterMemberFragment.m68211P9(cooperaterMemberFragment.f62872w.m73300l().size());
            if (CooperaterMemberFragment.this.f62859j != null) {
                CooperaterMemberFragment.this.f62859j.notifyDataSetChanged();
            }
            if (!CooperaterMemberFragment.this.f62872w.m73302n()) {
                CooperaterMemberFragment.this.f62864o.setVisibility(0);
            } else {
                CooperaterMemberFragment.this.f62864o.setVisibility(8);
                CooperaterMemberFragment.this.m68212R9();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m68200B9() {
        Intent intent = new Intent(getContext(), (Class<?>) AddPersonGroupMemberActivity.class);
        intent.putExtra("falg", 101);
        PersonGroup personGroup = new PersonGroup();
        personGroup.setId(0);
        personGroup.setName("111");
        intent.putExtra("personGroup", personGroup);
        intent.putExtra("addPerson", true);
        startActivityForResult(intent, 1004);
    }

    /* renamed from: C9 */
    private void m68201C9(ArrayList<ContactPersonInfo> contactPersonInfos) {
        this.f62872w.m73293e(contactPersonInfos).observe(getViewLifecycleOwner(), new C17490a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public C37627i m68202E9(String menu, int backgroundColor) {
        this.f62855D.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f62855D.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: F9 */
    private void m68203F9() {
        CooperateNoteMemberListAdapter cooperateNoteMemberListAdapter = new CooperateNoteMemberListAdapter(getActivity());
        this.f62859j = cooperateNoteMemberListAdapter;
        cooperateNoteMemberListAdapter.m68193r(this.f62872w.m73300l());
        this.f62858i.setAdapter(this.f62859j);
        this.f62859j.m68194s(this.f62872w.m73305q());
        this.f62859j.m68192q(this.f62872w.m73295g());
    }

    /* renamed from: G9 */
    private void m68204G9() {
        this.f62866q.setOnActionClickListener(this.f62856E);
        this.f62866q.setVisibility(this.f27009e ? 8 : 0);
        this.f62866q.setOnClickListener(this);
        this.f62865p.setOnClickListener(this);
        this.f62868s.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_cooperate_note_add_memeber, 0, 0, 0);
        this.f62869t.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        if (TextUtils.equals(this.f62872w.m73295g(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f62868s.setVisibility(0);
        } else {
            this.f62868s.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f62872w.m73299k())) {
            this.f62870u.setText("协作者");
        } else if (!TextUtils.isEmpty(this.f62872w.m73298j())) {
            this.f62870u.setText("协作者管理");
        }
        this.f62869t.setVisibility(8);
        m68210N9();
        this.f62858i.setSwipeItemMenuEnabled(true);
        this.f62858i.setSwipeMenuCreator(this.f62853B);
        this.f62858i.setOnItemMenuClickListener(this.f62854C);
        OffsetLinearLayoutManager offsetLinearLayoutManager = new OffsetLinearLayoutManager(getActivity(), 1, false);
        this.f62873x = offsetLinearLayoutManager;
        this.f62858i.setLayoutManager(offsetLinearLayoutManager);
        this.f62858i.setFocusableInTouchMode(false);
        this.f62858i.setFocusable(false);
        this.f62858i.setHasFixedSize(true);
        this.f62858i.getItemAnimator().setAddDuration(0L);
        this.f62858i.getItemAnimator().setChangeDuration(0L);
        this.f62858i.getItemAnimator().setMoveDuration(0L);
        this.f62858i.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f62858i.getItemAnimator()).setSupportsChangeAnimations(false);
        m68203F9();
        m68229H9();
        m68208L9();
    }

    /* renamed from: J9 */
    private void m68206J9() {
        if (this.f27009e && TextUtils.isEmpty(this.f62872w.m73296h())) {
            return;
        }
        if (this.f62872w.m73302n()) {
            this.f62857h.setVisibility(0);
        }
        this.f62865p.setVisibility(8);
        this.f62872w.m73306r().observe(getViewLifecycleOwner(), new C17499j());
    }

    /* renamed from: K9 */
    public static CooperaterMemberFragment m68207K9(Bundle args) {
        CooperaterMemberFragment cooperaterMemberFragment = new CooperaterMemberFragment();
        cooperaterMemberFragment.setArguments(args);
        return cooperaterMemberFragment;
    }

    /* renamed from: L9 */
    private void m68208L9() {
        this.f62872w.m73297i().observe(getViewLifecycleOwner(), new C17491b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m68209M9() {
        this.f62872w.m73308t();
        m68206J9();
    }

    /* renamed from: N9 */
    private void m68210N9() {
        this.f62874y.mo121848U(new C17497h());
        this.f62858i.setOnItemClickListener(new C17498i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m68212R9() {
        if (this.f62872w.m73302n()) {
            this.f62860k.setVisibility(0);
        } else {
            this.f62860k.setVisibility(8);
        }
    }

    private void initView(View view) {
        this.f62864o = this.f62863n.findViewById(C8207R.id.container);
        this.f62866q = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f62874y = (SmartRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        this.f62870u = this.f62866q.getTitleView();
        this.f62867r = this.f62866q.getLeftAction();
        this.f62868s = this.f62866q.getRightAction();
        this.f62869t = this.f62866q.getRightAction2();
        this.f62865p = view.findViewById(C8207R.id.viewReload);
        this.f62857h = view.findViewById(C8207R.id.viewLoading);
        this.f62860k = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f62858i = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_members);
        this.f62861l = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
    }

    /* renamed from: D9 */
    public final void m68228D9(CooperateNoteMember personInfo) {
        this.f62872w.m73294f(personInfo.getPuid()).observe(getViewLifecycleOwner(), new C17495f());
    }

    /* renamed from: H9 */
    public final void m68229H9() {
        if (this.f27009e) {
            this.f62861l.setText(getString(C25727R.string.common_no_search_result));
        } else {
            this.f62861l.setText("暂无协作人哦");
        }
    }

    /* renamed from: O9 */
    public void m68230O9() {
        if (this.f62852A) {
            getActivity().setResult(-1, new Intent());
        }
    }

    /* renamed from: Q9 */
    public final void m68231Q9(CooperateNoteMember personInfo) {
        this.f62872w.m73292A(personInfo.getPuid()).observe(getViewLifecycleOwner(), new C17494e());
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (this.f62872w.m73301m()) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            getActivity().setResult(12, intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        return fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<ContactPersonInfo> arrayListM156580b;
        if (requestCode != 1004 || resultCode != -1 || (arrayListM156580b = C38006a.m156580b(true)) == null || arrayListM156580b.isEmpty()) {
            return;
        }
        m68201C9(arrayListM156580b);
    }

    /* renamed from: I9 */
    private void m68205I9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("createrPuid");
            String string2 = arguments.getString("noteCid");
            String string3 = arguments.getString("noteBookCid");
            this.f62872w.m73310v(string);
            this.f62872w.m73313y(string2);
            this.f62872w.m73312x(string3);
        }
        this.f62872w.m73314z(this.f27009e);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        CooperateNoteMemberViewModel cooperateNoteMemberViewModel = this.f62872w;
        if (cooperateNoteMemberViewModel == null) {
            return;
        }
        cooperateNoteMemberViewModel.m73311w(keyword);
        m68209M9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
        CooperateNoteMemberViewModel cooperateNoteMemberViewModel = this.f62872w;
        if (cooperateNoteMemberViewModel != null) {
            cooperateNoteMemberViewModel.m73314z(this.f27009e);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        super.mo31676j9(btnSubmit, selCount);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m68205I9();
        m68204G9();
        m68206J9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 != this.f62863n && v11 == this.f62865p) {
            m68206J9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f62872w = (CooperateNoteMemberViewModel) new ViewModelProvider(this).get(CooperateNoteMemberViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_cooperate_member_list, container, false);
        View viewInflate2 = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f62862m = viewInflate2;
        this.f62863n = (SearchBar) viewInflate2.findViewById(C8207R.id.searchBar);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m68211P9(int size) {
    }

    /* renamed from: S9 */
    public void m68232S9() {
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
