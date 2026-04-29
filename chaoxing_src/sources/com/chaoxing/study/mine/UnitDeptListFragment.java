package com.chaoxing.study.mine;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DeptDesc;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.main.branch.model.Unit;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.mobile.main.branch.model.UserUnitItem;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p045b9.InterfaceC2930m;
import p1125yk.C41644b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnitDeptListFragment extends BaseFragment {

    /* renamed from: e */
    public CToolbar f93919e;

    /* renamed from: f */
    public RecyclerView f93920f;

    /* renamed from: g */
    public UnitDeptAdapter f93921g;

    /* renamed from: h */
    public PersonalInfoViewModel f93922h;

    /* renamed from: i */
    public int f93923i;

    /* renamed from: j */
    public int f93924j;

    /* renamed from: k */
    public CToolbar.InterfaceC8173c f93925k = new C24674c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.UnitDeptListFragment$a */
    public class C24672a implements Observer<InterfaceC2930m.a> {
        public C24672a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            UnitDeptListFragment.this.m100995l9(insets);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.UnitDeptListFragment$b */
    public class C24673b implements SwipeBackLayout.InterfaceC26159c {
        public C24673b() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            UnitDeptListFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.UnitDeptListFragment$c */
    public class C24674c implements CToolbar.InterfaceC8173c {
        public C24674c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == toolbar.getLeftAction()) {
                UnitDeptListFragment.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.UnitDeptListFragment$d */
    public class C24675d implements Observer<List<UserUnitClass>> {
        public C24675d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<UserUnitClass> unitClazzList) throws NumberFormatException {
            UnitDeptListFragment.this.m100999p9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.UnitDeptListFragment$e */
    public class C24676e implements Comparator<Unit> {
        public C24676e() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Unit o12, Unit o22) {
            return Integer.compare(o12.getFid(), o22.getFid());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.UnitDeptListFragment$f */
    public class C24677f implements Comparator<UserUnitItem> {
        public C24677f() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(UserUnitItem o12, UserUnitItem o22) {
            return Integer.compare(o12.getFid(), o22.getFid());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l9 */
    public void m100995l9(InterfaceC2930m.a insets) {
        CToolbar cToolbar = this.f93919e;
        cToolbar.setPadding(cToolbar.getPaddingLeft(), this.f93923i + insets.f2962a.top, this.f93919e.getPaddingRight(), this.f93919e.getPaddingBottom());
        getView().setPadding(getView().getPaddingLeft(), getView().getPaddingTop(), getView().getPaddingRight(), this.f93924j + insets.f2962a.bottom);
    }

    /* renamed from: m9 */
    public static UnitDeptListFragment m100996m9() {
        return new UnitDeptListFragment();
    }

    /* renamed from: n9 */
    private void m100997n9() {
        this.f93922h.m100914Y().observe(this, new C24675d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01da  */
    /* renamed from: p9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m100999p9() throws NumberFormatException {
        int i11;
        int i12;
        ArrayList arrayList = new ArrayList();
        UserUnitItem userUnitItem = null;
        if (this.f93922h.m100922i0()) {
            UserUnit value = this.f93922h.m100915Z().getValue();
            List<Unit> fidDetailList = value != null ? value.getFidDetailList() : null;
            if (fidDetailList == null) {
                fidDetailList = new ArrayList<>();
            }
            Collections.sort(fidDetailList, new C24676e());
            if (this.f93922h.m100906Q().getValue().getFid() != null) {
                try {
                    i12 = Integer.parseInt(this.f93922h.m100906Q().getValue().getFid());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (i12 == 0 && AccountManager.m97946E().m97969F().getFid() != null) {
                    try {
                        i12 = Integer.parseInt(AccountManager.m97946E().m97969F().getFid());
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
                if (i12 != 0) {
                    Iterator<Unit> it = fidDetailList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Unit next = it.next();
                        if (next.getFid() == i12) {
                            it.remove();
                            userUnitItem = next;
                            break;
                        }
                    }
                    if (userUnitItem != null) {
                        fidDetailList.add(0, userUnitItem);
                    }
                }
                List<DeptDesc> deptDesc = this.f93922h.m100906Q().getValue().getDeptDesc();
                Map<String, List<UserUnitClass>> mapM168636b = C41644b.m168636b(this.f93922h.m100914Y().getValue());
                for (Unit unit : fidDetailList) {
                    UnitDept unitDept = new UnitDept();
                    unitDept.setUnit(unit);
                    unitDept.setType(1);
                    unitDept.setDept(this.f93922h.m100898I(unit.getFid() + "", deptDesc));
                    List<UserUnitClass> arrayList2 = mapM168636b.get(unit.getFid() + "");
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    unitDept.setClazzList(arrayList2);
                    arrayList.add(unitDept);
                }
            } else {
                i12 = 0;
                if (i12 == 0) {
                    i12 = Integer.parseInt(AccountManager.m97946E().m97969F().getFid());
                }
                if (i12 != 0) {
                }
                List<DeptDesc> deptDesc2 = this.f93922h.m100906Q().getValue().getDeptDesc();
                Map<String, List<UserUnitClass>> mapM168636b2 = C41644b.m168636b(this.f93922h.m100914Y().getValue());
                while (r1.hasNext()) {
                }
            }
        } else {
            List<UserUnitItem> listM168635a = C41644b.m168635a(this.f93922h.m100915Z().getValue());
            Collections.sort(listM168635a, new C24677f());
            if (this.f93922h.m100906Q().getValue().getFid() != null) {
                try {
                    i11 = Integer.parseInt(this.f93922h.m100906Q().getValue().getFid());
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
                if (i11 == 0 && AccountManager.m97946E().m97969F().getFid() != null) {
                    try {
                        i11 = Integer.parseInt(AccountManager.m97946E().m97969F().getFid());
                    } catch (Exception e14) {
                        e14.printStackTrace();
                    }
                }
                if (i11 != 0) {
                    Iterator<UserUnitItem> it2 = listM168635a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        UserUnitItem next2 = it2.next();
                        if (next2.getFid() == i11) {
                            it2.remove();
                            userUnitItem = next2;
                            break;
                        }
                    }
                    if (userUnitItem != null) {
                        listM168635a.add(0, userUnitItem);
                    }
                }
                List<DeptDesc> deptDesc3 = this.f93922h.m100906Q().getValue().getDeptDesc();
                Map<String, List<UserUnitClass>> mapM168636b3 = C41644b.m168636b(this.f93922h.m100914Y().getValue());
                for (UserUnitItem userUnitItem2 : listM168635a) {
                    UnitDept unitDept2 = new UnitDept();
                    unitDept2.setUserUnit(userUnitItem2);
                    unitDept2.setType(0);
                    unitDept2.setDept(this.f93922h.m100898I(userUnitItem2.getFid() + "", deptDesc3));
                    if (userUnitItem2.getShowCollegeClass() == 0) {
                        List<UserUnitClass> arrayList3 = mapM168636b3.get(userUnitItem2.getFid() + "");
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                        }
                        unitDept2.setClazzList(arrayList3);
                    }
                    arrayList.add(unitDept2);
                }
            } else {
                i11 = 0;
                if (i11 == 0) {
                    i11 = Integer.parseInt(AccountManager.m97946E().m97969F().getFid());
                }
                if (i11 != 0) {
                }
                List<DeptDesc> deptDesc32 = this.f93922h.m100906Q().getValue().getDeptDesc();
                Map<String, List<UserUnitClass>> mapM168636b32 = C41644b.m168636b(this.f93922h.m100914Y().getValue());
                while (r1.hasNext()) {
                }
            }
        }
        this.f93921g.m100992q(arrayList);
        this.f93921g.notifyDataSetChanged();
    }

    /* renamed from: o9 */
    private void m100998o9() {
        getView().setSystemUiVisibility(getView().getSystemUiVisibility() | 8192);
        this.f93923i = this.f93919e.getPaddingTop();
        this.f93924j = getView().getPaddingBottom();
        if (getActivity() instanceof InterfaceC2930m) {
            ((InterfaceC2930m) getActivity()).mo4115L0().observe(this, new C24672a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m100998o9();
        this.f93922h = (PersonalInfoViewModel) new ViewModelProvider(getActivity()).get(PersonalInfoViewModel.class);
        m100997n9();
        if (this.f93922h.m100914Y().getValue() == null) {
            this.f93922h.m100935u0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_unit_dept_list, container, false);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C24673b());
        View viewM107188m = swipeBackLayout.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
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
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f93919e = cToolbar;
        cToolbar.setTitle(C8207R.string.personal_info_unit_list);
        this.f93919e.setOnActionClickListener(this.f93925k);
        this.f93920f = (RecyclerView) view.findViewById(C8207R.id.rv_unit_dept);
        this.f93920f.setLayoutManager(new LinearLayoutManager(getContext()));
        UnitDeptAdapter unitDeptAdapter = new UnitDeptAdapter(new ArrayList());
        this.f93921g = unitDeptAdapter;
        this.f93920f.setAdapter(unitDeptAdapter);
    }
}
