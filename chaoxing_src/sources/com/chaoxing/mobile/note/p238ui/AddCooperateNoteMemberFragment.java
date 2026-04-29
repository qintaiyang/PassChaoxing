package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.bean.CooperateNoteMember;
import com.chaoxing.mobile.note.bean.CooperateNoteMembers;
import com.chaoxing.mobile.note.bean.CooperateResource;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.note.viewmodel.AddCooperateNoteMemberViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.p267ui.AddPersonGroupMemberActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import m30.InterfaceC37621c;
import p047bk.C2986a;
import p509d9.InterfaceC32467c;
import p540e9.C32778a;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AddCooperateNoteMemberFragment extends BaseSearchFragment implements InterfaceC32467c, View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* renamed from: F */
    public static final int f62352F = 65282;

    /* renamed from: G */
    public static final int f62353G = 65285;

    /* renamed from: H */
    public static final int f62354H = 1004;

    /* renamed from: I */
    public static final int f62355I = 65298;

    /* renamed from: J */
    public static final String f62356J = "addGroupMember";

    /* renamed from: D */
    public Note f62360D;

    /* renamed from: h */
    public View f62362h;

    /* renamed from: i */
    public SwipeRecyclerView f62363i;

    /* renamed from: j */
    public AddCooperateNoteMemberListAdapter f62364j;

    /* renamed from: k */
    public View f62365k;

    /* renamed from: l */
    public CToolbar f62366l;

    /* renamed from: m */
    public ActionView f62367m;

    /* renamed from: n */
    public ActionView f62368n;

    /* renamed from: o */
    public ActionView f62369o;

    /* renamed from: p */
    public AppCompatTextView f62370p;

    /* renamed from: q */
    public AddCooperateNoteMemberViewModel f62371q;

    /* renamed from: r */
    public GridLayoutManager f62372r;

    /* renamed from: s */
    public LinearLayout f62373s;

    /* renamed from: t */
    public RelativeLayout f62374t;

    /* renamed from: u */
    public RelativeLayout f62375u;

    /* renamed from: v */
    public TextView f62376v;

    /* renamed from: w */
    public SwitchButton f62377w;

    /* renamed from: x */
    public boolean f62378x;

    /* renamed from: y */
    public LinearLayout f62379y;

    /* renamed from: z */
    public TextView f62380z;

    /* renamed from: A */
    public boolean f62357A = false;

    /* renamed from: B */
    public boolean f62358B = false;

    /* renamed from: C */
    public boolean f62359C = false;

    /* renamed from: E */
    public CToolbar.InterfaceC8173c f62361E = new C17391d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$a */
    public class C17388a implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f62381a;

        public C17388a(final boolean val$check) {
            this.f62381a = val$check;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132375f()) {
                return;
            }
            String errorMsg = "操作失败";
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                AddCooperateNoteMemberFragment.this.f62358B = true;
                if (tData != null && tData.getResult() == 1) {
                    AddCooperateNoteMemberFragment.this.f62378x = this.f62381a;
                    AddCooperateNoteMemberFragment addCooperateNoteMemberFragment = AddCooperateNoteMemberFragment.this;
                    addCooperateNoteMemberFragment.m67771N9(addCooperateNoteMemberFragment.f62378x);
                    return;
                }
                AddCooperateNoteMemberFragment addCooperateNoteMemberFragment2 = AddCooperateNoteMemberFragment.this;
                addCooperateNoteMemberFragment2.m67771N9(addCooperateNoteMemberFragment2.f62378x);
                if (tData != null && !C26117w.m106867s(tData.getErrorMsg())) {
                    errorMsg = tData.getErrorMsg();
                }
                C6518a.m23606k(AddCooperateNoteMemberFragment.this.getContext(), errorMsg).m23623s();
                return;
            }
            AddCooperateNoteMemberFragment addCooperateNoteMemberFragment3 = AddCooperateNoteMemberFragment.this;
            addCooperateNoteMemberFragment3.m67771N9(addCooperateNoteMemberFragment3.f62378x);
            C6518a.m23606k(AddCooperateNoteMemberFragment.this.getContext(), "操作失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$b */
    public class C17389b implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f62383a;

        public C17389b(final InterfaceC24110v val$operable) {
            this.f62383a = val$operable;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TData<String> data) {
            if (data == null || data.getResult() != 1) {
                AddCooperateNoteMemberFragment addCooperateNoteMemberFragment = AddCooperateNoteMemberFragment.this;
                addCooperateNoteMemberFragment.m67771N9(addCooperateNoteMemberFragment.f62378x);
                C6518a.m23606k(AddCooperateNoteMemberFragment.this.getContext(), "操作失败").m23623s();
            } else {
                InterfaceC24110v interfaceC24110v = this.f62383a;
                if (interfaceC24110v != null) {
                    interfaceC24110v.mo30046a();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$c */
    public class C17390c implements Observer<ArrayList<CooperateNoteMember>> {
        public C17390c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<CooperateNoteMember> cooperateNoteMembers) {
            if (AddCooperateNoteMemberFragment.this.f62364j != null) {
                AddCooperateNoteMemberFragment.this.f62364j.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$d */
    public class C17391d implements CToolbar.InterfaceC8173c {
        public C17391d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == AddCooperateNoteMemberFragment.this.f62366l.getLeftAction()) {
                AddCooperateNoteMemberFragment.this.getActivity().finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$e */
    public class C17392e implements InterfaceC37621c {
        public C17392e() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            CooperateNoteMember cooperateNoteMemberM67783o = AddCooperateNoteMemberFragment.this.f62364j.m67783o(position);
            if (cooperateNoteMemberM67783o != null && cooperateNoteMemberM67783o.getType() == 0) {
                AddCooperateNoteMemberFragment.this.getContext().startActivity(C24702w.m101054a(AddCooperateNoteMemberFragment.this.getContext(), cooperateNoteMemberM67783o.getPuid()));
            } else {
                if (cooperateNoteMemberM67783o == null || cooperateNoteMemberM67783o.getType() != 1) {
                    return;
                }
                AddCooperateNoteMemberFragment.this.m67774z9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$f */
    public class C17393f implements Observer<C32518b<TData<CooperateResource>>> {
        public C17393f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<CooperateResource>> tDataApiResponse) {
            TData<CooperateResource> tData;
            CooperateResource data;
            if (tDataApiResponse.m132375f()) {
                return;
            }
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1 && (data = tData.getData()) != null) {
                AddCooperateNoteMemberFragment.this.f62378x = data.isOpenInviteSign();
                AddCooperateNoteMemberFragment addCooperateNoteMemberFragment = AddCooperateNoteMemberFragment.this;
                addCooperateNoteMemberFragment.m67771N9(addCooperateNoteMemberFragment.f62378x);
            }
            AddCooperateNoteMemberFragment addCooperateNoteMemberFragment2 = AddCooperateNoteMemberFragment.this;
            addCooperateNoteMemberFragment2.f62377w.setOnCheckedChangeListener(addCooperateNoteMemberFragment2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$g */
    public class C17394g implements Observer<TData<CooperateNoteMembers>> {
        public C17394g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<CooperateNoteMembers> data) {
            AddCooperateNoteMemberFragment.this.f62362h.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                C6518a.m23606k(AddCooperateNoteMemberFragment.this.getActivity(), (data == null || TextUtils.isEmpty(data.getErrorMsg())) ? "协作人员获取失败" : data.getErrorMsg());
                AddCooperateNoteMemberFragment.this.f62365k.setVisibility(0);
            } else {
                AddCooperateNoteMemberFragment.this.f62365k.setVisibility(8);
                AddCooperateNoteMemberFragment.this.f62380z.setText(AddCooperateNoteMemberFragment.this.f62371q.m73265g().size() + "人");
            }
            if (AddCooperateNoteMemberFragment.this.f62364j != null) {
                AddCooperateNoteMemberFragment.this.f62364j.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$h */
    public class C17395h implements Observer<C32518b<TData<CooperateResource>>> {
        public C17395h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<CooperateResource>> tDataApiResponse) {
            TData<CooperateResource> tData;
            CooperateResource data;
            if (tDataApiResponse.m132375f()) {
                return;
            }
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1 && (data = tData.getData()) != null) {
                AddCooperateNoteMemberFragment.this.m67742B9(String.format(C2986a.f3177c + "pc/cooperate/inviteCooperator?cid=%s&inviteSign=%s", AddCooperateNoteMemberFragment.this.f62371q.m73269k(), data.getInviteSign()));
                return;
            }
            C6518a.m23605j(AddCooperateNoteMemberFragment.this.getActivity(), C8207R.string.copy_fail_tip).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$i */
    public class C17396i implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ ArrayList f62391a;

        public C17396i(final ArrayList val$selectedItems) {
            this.f62391a = val$selectedItems;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            AddCooperateNoteMemberFragment.this.m67769A9(this.f62391a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$j */
    public class C17397j implements Observer<TData<String>> {
        public C17397j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TData<String> stringTData) {
            if (stringTData == null || stringTData.getResult() != 1) {
                C6518a.m23606k(AddCooperateNoteMemberFragment.this.getContext(), (stringTData == null || TextUtils.isEmpty(stringTData.getErrorMsg())) ? "添加失败" : stringTData.getErrorMsg()).m23623s();
                return;
            }
            C6518a.m23606k(AddCooperateNoteMemberFragment.this.getContext(), "添加成功").m23623s();
            AddCooperateNoteMemberFragment.this.f62357A = true;
            AddCooperateNoteMemberFragment.this.f62380z.setText(AddCooperateNoteMemberFragment.this.f62371q.m73265g().size() + "人");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AddCooperateNoteMemberFragment$k */
    public class C17398k implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ boolean f62394a;

        public C17398k(final boolean val$b) {
            this.f62394a = val$b;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            AddCooperateNoteMemberFragment.this.m67743C9(this.f62394a);
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m67743C9(boolean check) {
        C18593k.m73113j(this.f62371q.m73269k(), check ? "generate" : "clean", AccountManager.m97946E().m97969F().getPuid()).observe(getViewLifecycleOwner(), new C17388a(check));
    }

    /* renamed from: D9 */
    private void m67744D9() {
        C18593k.m73118o(this.f62371q.m73269k()).observe(getViewLifecycleOwner(), new C17393f());
    }

    /* renamed from: E9 */
    private void m67745E9() {
        C18593k.m73119p(this.f62371q.m73269k(), AccountManager.m97946E().m97969F().getPuid()).observe(getViewLifecycleOwner(), new C17395h());
    }

    /* renamed from: F9 */
    private void m67746F9() {
        AddCooperateNoteMemberListAdapter addCooperateNoteMemberListAdapter = new AddCooperateNoteMemberListAdapter(getActivity());
        this.f62364j = addCooperateNoteMemberListAdapter;
        addCooperateNoteMemberListAdapter.m67786r(this.f62371q.m73270l());
        this.f62363i.setAdapter(this.f62364j);
        this.f62364j.m67787s(this.f62371q.m73275q());
        this.f62364j.m67785q(this.f62371q.m73266h());
    }

    /* renamed from: G9 */
    private void m67747G9() {
        this.f62366l.setOnActionClickListener(this.f62361E);
        this.f62366l.setVisibility(this.f27009e ? 8 : 0);
        this.f62366l.setOnClickListener(this);
        this.f62365k.setOnClickListener(this);
        this.f62368n.setVisibility(8);
        this.f62369o.setVisibility(8);
        m67752M9();
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) getActivity(), 5, 1, false);
        this.f62372r = gridLayoutManager;
        this.f62363i.setLayoutManager(gridLayoutManager);
        this.f62363i.setFocusableInTouchMode(false);
        this.f62363i.setFocusable(false);
        this.f62363i.setHasFixedSize(true);
        this.f62363i.getItemAnimator().setAddDuration(0L);
        this.f62363i.getItemAnimator().setChangeDuration(0L);
        this.f62363i.getItemAnimator().setMoveDuration(0L);
        this.f62363i.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f62363i.getItemAnimator()).setSupportsChangeAnimations(false);
        if (TextUtils.equals(this.f62371q.m73266h(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f62377w.setVisibility(0);
        } else {
            this.f62377w.setVisibility(8);
        }
        m67746F9();
        m67750K9();
    }

    /* renamed from: I9 */
    private void m67748I9() {
        if (this.f27009e && TextUtils.isEmpty(this.f62371q.m73267i())) {
            return;
        }
        if (this.f62371q.m73272n()) {
            this.f62362h.setVisibility(0);
        }
        this.f62365k.setVisibility(8);
        AddCooperateNoteMemberViewModel addCooperateNoteMemberViewModel = this.f62371q;
        addCooperateNoteMemberViewModel.m73276r(addCooperateNoteMemberViewModel.m73269k()).observe(getViewLifecycleOwner(), new C17394g());
    }

    /* renamed from: J9 */
    public static AddCooperateNoteMemberFragment m67749J9(Bundle args) {
        AddCooperateNoteMemberFragment addCooperateNoteMemberFragment = new AddCooperateNoteMemberFragment();
        addCooperateNoteMemberFragment.setArguments(args);
        return addCooperateNoteMemberFragment;
    }

    /* renamed from: K9 */
    private void m67750K9() {
        this.f62371q.m73268j().observe(getViewLifecycleOwner(), new C17390c());
    }

    /* renamed from: L9 */
    private void m67751L9() {
        this.f62371q.m73279u();
        m67748I9();
    }

    /* renamed from: M9 */
    private void m67752M9() {
        this.f62363i.setOnItemClickListener(new C17392e());
    }

    /* renamed from: O9 */
    private void m67753O9() {
        this.f62370p.setText("协作");
    }

    /* renamed from: P9 */
    private void m67754P9() {
        Intent intent = new Intent(getContext(), (Class<?>) CooperaterMemberActivity.class);
        intent.putExtra("noteCid", this.f62371q.m73269k());
        intent.putExtra("createrPuid", this.f62371q.m73266h());
        startActivityForResult(intent, 65298);
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f62366l = cToolbar;
        this.f62370p = cToolbar.getTitleView();
        m67753O9();
        this.f62367m = this.f62366l.getLeftAction();
        this.f62368n = this.f62366l.getRightAction();
        this.f62369o = this.f62366l.getRightAction2();
        this.f62365k = view.findViewById(C8207R.id.viewReload);
        this.f62362h = view.findViewById(C8207R.id.viewLoading);
        this.f62363i = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_members);
        this.f62373s = (LinearLayout) view.findViewById(C8207R.id.ll_cooperate);
        this.f62379y = (LinearLayout) view.findViewById(C8207R.id.llcount);
        this.f62380z = (TextView) view.findViewById(C8207R.id.tvCount);
        this.f62374t = (RelativeLayout) view.findViewById(C8207R.id.rl_link_share);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rl_copy_link);
        this.f62375u = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f62376v = (TextView) view.findViewById(C8207R.id.tvCopy);
        this.f62377w = (SwitchButton) view.findViewById(C8207R.id.cbLinkShare);
        this.f62376v.setOnClickListener(this);
        this.f62379y.setOnClickListener(this);
    }

    /* renamed from: A9 */
    public final void m67769A9(ArrayList<ContactPersonInfo> contactPersonInfos) {
        this.f62371q.m73263e(contactPersonInfos).observe(getViewLifecycleOwner(), new C17397j());
    }

    /* renamed from: N9 */
    public void m67771N9(boolean openInviteSign) {
        this.f62378x = openInviteSign;
        if (!openInviteSign) {
            this.f62377w.setChecked(false);
            this.f62375u.setVisibility(8);
            return;
        }
        this.f62377w.setChecked(true);
        if (TextUtils.equals(this.f62371q.m73266h(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f62375u.setVisibility(0);
        } else {
            this.f62375u.setVisibility(8);
        }
    }

    /* renamed from: R9 */
    public void m67773R9(Note note, InterfaceC24110v operable) {
        this.f62371q.m73262A(note).observe(getViewLifecycleOwner(), new C17389b(operable));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<ContactPersonInfo> arrayListM156580b;
        Note note;
        if (requestCode != 1004) {
            if (requestCode == 65298 && resultCode == -1) {
                this.f62357A = true;
                m67751L9();
                return;
            }
            return;
        }
        if (resultCode != -1 || (arrayListM156580b = C38006a.m156580b(true)) == null || arrayListM156580b.isEmpty()) {
            return;
        }
        if (this.f62371q.m73265g().size() > 1) {
            for (int size = arrayListM156580b.size() - 1; size >= 0; size--) {
                ContactPersonInfo contactPersonInfo = arrayListM156580b.get(size);
                Iterator<CooperateNoteMember> it = this.f62371q.m73265g().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (TextUtils.equals(it.next().getPuid(), contactPersonInfo.getPuid())) {
                            arrayListM156580b.remove(size);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
        if (arrayListM156580b.isEmpty()) {
            return;
        }
        if (!this.f62359C || this.f62378x || this.f62371q.m73265g().size() > 1 || (note = this.f62360D) == null) {
            m67769A9(arrayListM156580b);
        } else {
            m67773R9(note, new C17396i(arrayListM156580b));
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        if (this.f62357A || this.f62358B) {
            Intent intent = new Intent();
            boolean z11 = this.f62371q.m73265g().size() > 1;
            if (this.f62358B) {
                z11 = this.f62378x || z11;
            }
            intent.putExtra(NewCommonHtmlEditorFragment.f25582e2, z11);
            getActivity().setResult(-1, intent);
        }
        return super.onBackPressed();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean b11) {
        Note note;
        if (b11) {
            this.f62375u.setVisibility(0);
        } else {
            this.f62375u.setVisibility(8);
        }
        if (!this.f62359C || !b11 || this.f62371q.m73265g().size() > 1 || (note = this.f62360D) == null) {
            m67743C9(b11);
        } else {
            m67773R9(note, new C17398k(b11));
        }
    }

    /* renamed from: z9 */
    public final void m67774z9() {
        Intent intent = new Intent(getContext(), (Class<?>) AddPersonGroupMemberActivity.class);
        intent.putExtra("falg", 101);
        PersonGroup personGroup = new PersonGroup();
        personGroup.setId(0);
        personGroup.setName("111");
        intent.putExtra("personGroup", personGroup);
        intent.putExtra("addPerson", true);
        startActivityForResult(intent, 1004);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m67742B9(String text) {
        C32778a.m133243c(getContext()).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(getActivity(), C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: H9 */
    public final void m67770H9() {
        DataHolder dataHolderM31229e;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("createrPuid");
            String string2 = arguments.getString("noteCid");
            this.f62359C = arguments.getBoolean("isFromEditPage", false);
            String string3 = arguments.getString("holder_id");
            if (!TextUtils.isEmpty(string3) && (dataHolderM31229e = DataHolder.m31229e(string3, Note.class)) != null) {
                this.f62360D = (Note) dataHolderM31229e.m31236f();
            }
            this.f62371q.m73281w(string);
            this.f62371q.m73283y(string2);
        }
        this.f62371q.m73284z(this.f27009e);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        AddCooperateNoteMemberViewModel addCooperateNoteMemberViewModel = this.f62371q;
        if (addCooperateNoteMemberViewModel == null) {
            return;
        }
        addCooperateNoteMemberViewModel.m73282x(keyword);
        m67751L9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
        AddCooperateNoteMemberViewModel addCooperateNoteMemberViewModel = this.f62371q;
        if (addCooperateNoteMemberViewModel != null) {
            addCooperateNoteMemberViewModel.m73284z(this.f27009e);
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
        m67770H9();
        m67747G9();
        m67748I9();
        m67744D9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f62365k) {
            m67748I9();
        } else if (v11 == this.f62376v) {
            m67745E9();
        } else if (v11 == this.f62379y) {
            m67754P9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f62371q = (AddCooperateNoteMemberViewModel) new ViewModelProvider(this).get(AddCooperateNoteMemberViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_add_cooperate_member, container, false);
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

    /* renamed from: Q9 */
    public void m67772Q9() {
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
