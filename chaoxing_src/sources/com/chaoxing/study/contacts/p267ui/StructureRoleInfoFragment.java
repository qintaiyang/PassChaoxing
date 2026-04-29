package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.util.C22777k0;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.bean.ContactRoleInfo;
import com.chaoxing.study.contacts.bean.RoleGroupInfo;
import com.chaoxing.study.contacts.bean.TRoleGroupDataList;
import com.chaoxing.study.contacts.bean.TRoleInfoDataList;
import com.chaoxing.study.contacts.bean.TRolePersonInfoDataList;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.p267ui.StructureRoleInfoAdapter;
import com.chaoxing.study.contacts.viewmodel.ContactAllViewModel;
import com.chaoxing.study.contacts.widget.RoleInfoItemView;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import e20.InterfaceC32703g;
import i20.InterfaceC33815h;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class StructureRoleInfoFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener, StructureRoleInfoAdapter.InterfaceC24440b {

    /* renamed from: G */
    public static final String f92668G = "StructureRoleInfoFragment";

    /* renamed from: H */
    public static final int f92669H = 1044535;

    /* renamed from: C */
    public ArrayList<CommonReceiver> f92672C;

    /* renamed from: E */
    public Button f92674E;

    /* renamed from: e */
    public FragmentActivity f92676e;

    /* renamed from: f */
    public SwipeRecyclerView f92677f;

    /* renamed from: g */
    public SmartRefreshLayout f92678g;

    /* renamed from: h */
    public LoadMoreFooter f92679h;

    /* renamed from: i */
    public int f92680i;

    /* renamed from: l */
    public ViewGroup f92683l;

    /* renamed from: m */
    public StructureRoleInfoAdapter f92684m;

    /* renamed from: r */
    public int f92689r;

    /* renamed from: s */
    public ContactAllViewModel f92690s;

    /* renamed from: u */
    public View f92692u;

    /* renamed from: j */
    public List<Parcelable> f92681j = new ArrayList();

    /* renamed from: k */
    public boolean f92682k = false;

    /* renamed from: n */
    public int f92685n = 1;

    /* renamed from: o */
    public boolean f92686o = false;

    /* renamed from: p */
    public String f92687p = "";

    /* renamed from: q */
    public String f92688q = "";

    /* renamed from: t */
    public int f92691t = 0;

    /* renamed from: v */
    public String f92693v = "";

    /* renamed from: w */
    public String f92694w = "";

    /* renamed from: x */
    public ArrayList<RoleGroupInfo> f92695x = new ArrayList<>();

    /* renamed from: y */
    public ArrayList<ContactRoleInfo> f92696y = new ArrayList<>();

    /* renamed from: z */
    public ArrayList<ContactPersonInfo> f92697z = new ArrayList<>();

    /* renamed from: A */
    public ArrayList<ContactPersonInfo> f92670A = new ArrayList<>();

    /* renamed from: B */
    public ArrayList<ContactsDepartmentInfo> f92671B = new ArrayList<>();

    /* renamed from: D */
    public ArrayList<ContactPersonInfo> f92673D = new ArrayList<>();

    /* renamed from: F */
    public final SwipeRecyclerView.InterfaceC32249g f92675F = new C24443c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.StructureRoleInfoFragment$a */
    public class C24441a extends RecyclerView.OnScrollListener {
        public C24441a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int scrollState) {
            super.onScrollStateChanged(recyclerView, scrollState);
            StructureRoleInfoFragment.this.f92680i = scrollState;
            StructureRoleInfoFragment.this.m99959I9();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            int itemCount;
            int iFindLastVisibleItemPosition;
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            if (linearLayoutManager != null && (itemCount = linearLayoutManager.getItemCount()) > 0 && (iFindLastVisibleItemPosition = itemCount - linearLayoutManager.findLastVisibleItemPosition()) < 3 && iFindLastVisibleItemPosition >= 0) {
                if (StructureRoleInfoFragment.this.f92680i == 1 || StructureRoleInfoFragment.this.f92680i == 2) {
                    StructureRoleInfoFragment.this.m99983w9();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.StructureRoleInfoFragment$b */
    public class C24442b implements InterfaceC37621c {
        public C24442b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            Parcelable parcelable;
            if (adapterPosition < 0 || adapterPosition >= StructureRoleInfoFragment.this.f92681j.size() || !(view instanceof RoleInfoItemView)) {
                return;
            }
            RoleInfoItemView roleInfoItemView = (RoleInfoItemView) view;
            if (roleInfoItemView.m100299b() && (parcelable = (Parcelable) StructureRoleInfoFragment.this.f92681j.get(adapterPosition)) != null) {
                if (!roleInfoItemView.m100300c()) {
                    StructureRoleInfoFragment.this.m99984x9(parcelable);
                    return;
                }
                roleInfoItemView.m100298a(true);
                StructureRoleInfoFragment.this.m99981J9(parcelable);
                StructureRoleInfoFragment.this.m99960L9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.StructureRoleInfoFragment$c */
    public class C24443c implements SwipeRecyclerView.InterfaceC32249g {
        public C24443c() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            StructureRoleInfoFragment.this.m99957D9();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: A9 */
    private void m99956A9() {
        this.f92677f.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f92677f.setFocusableInTouchMode(false);
        this.f92677f.setFocusable(false);
        this.f92677f.setHasFixedSize(true);
        this.f92677f.getItemAnimator().setAddDuration(0L);
        this.f92677f.getItemAnimator().setChangeDuration(0L);
        this.f92677f.getItemAnimator().setMoveDuration(0L);
        this.f92677f.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f92677f.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f92677f.addOnScrollListener(new C24441a());
        this.f92677f.setOnItemClickListener(new C24442b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m99957D9() {
        int i11 = this.f92691t;
        if (i11 == 0) {
            m99978E9();
            return;
        }
        if (i11 == 1) {
            m99979F9();
            return;
        }
        if (i11 == 2) {
            if (!C26117w.m106865q(this.f92694w)) {
                m99980G9();
            } else {
                this.f92692u.setVisibility(8);
                this.f92683l.setVisibility(0);
            }
        }
    }

    /* renamed from: H9 */
    public static StructureRoleInfoFragment m99958H9(Bundle args) {
        StructureRoleInfoFragment structureRoleInfoFragment = new StructureRoleInfoFragment();
        structureRoleInfoFragment.setArguments(args);
        return structureRoleInfoFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m99959I9() {
        if (this.f92679h.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f92677f.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (((this.f92677f.getAdapter().getItemCount() - this.f92677f.getHeaderCount()) - this.f92677f.getFooterCount()) - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f92679h.m31681c();
        } else {
            this.f92679h.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m99960L9() {
        int i11;
        if (C33960f.m137131g(this.f92670A)) {
            i11 = 0;
        } else {
            Iterator<ContactPersonInfo> it = this.f92670A.iterator();
            i11 = 0;
            while (it.hasNext()) {
                ContactPersonInfo next = it.next();
                if (!TextUtils.isEmpty(next.getPuid()) || !TextUtils.isEmpty(next.getUid())) {
                    i11++;
                }
            }
        }
        ArrayList<ContactsDepartmentInfo> arrayList = this.f92671B;
        int size = i11 + (arrayList != null ? arrayList.size() : 0);
        ArrayList<RoleGroupInfo> arrayList2 = this.f92695x;
        int size2 = size + (arrayList2 != null ? arrayList2.size() : 0);
        ArrayList<ContactRoleInfo> arrayList3 = this.f92696y;
        int size3 = size2 + (arrayList3 != null ? arrayList3.size() : 0);
        ArrayList<ContactPersonInfo> arrayList4 = this.f92697z;
        int size4 = size3 + (arrayList4 != null ? arrayList4.size() : 0);
        Button button = this.f92674E;
        if (button != null) {
            C22777k0.m91377a(this.f92676e, button, size4);
        }
    }

    private void initView(View view) {
        Button button = (Button) view.findViewById(C24133R.id.btnLeft);
        button.setOnClickListener(this);
        button.setVisibility(0);
        Button button2 = (Button) view.findViewById(C24133R.id.btnRight);
        this.f92674E = button2;
        button2.setVisibility(0);
        this.f92674E.setOnClickListener(this);
        ((TextView) view.findViewById(C24133R.id.tvTitle)).setText(C26117w.m106865q(this.f92687p) ? "选择联系人" : this.f92687p);
        View viewFindViewById = view.findViewById(C24133R.id.pbWait);
        this.f92692u = viewFindViewById;
        viewFindViewById.setVisibility(8);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C24133R.id.vg_no_list_tip);
        this.f92683l = viewGroup;
        viewGroup.setVisibility(8);
        this.f92677f = (SwipeRecyclerView) C6783l.m24761k(view, C24133R.id.listView);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) C6783l.m24761k(view, C24133R.id.refresh_layout);
        this.f92678g = smartRefreshLayout;
        smartRefreshLayout.mo121848U(new InterfaceC33815h() { // from class: com.chaoxing.study.contacts.ui.j0
            @Override // i20.InterfaceC33815h
            /* renamed from: Q7 */
            public final void mo26508Q7(InterfaceC32703g interfaceC32703g) {
                StructureRoleInfoFragment.m99964m9(this.f92944a, interfaceC32703g);
            }
        });
        m99973v9();
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m99964m9(StructureRoleInfoFragment structureRoleInfoFragment, InterfaceC32703g interfaceC32703g) {
        structureRoleInfoFragment.f92679h.m31681c();
        structureRoleInfoFragment.f92685n = 1;
        structureRoleInfoFragment.f92681j.clear();
        structureRoleInfoFragment.m99957D9();
    }

    /* renamed from: v9 */
    private void m99973v9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f92679h = loadMoreFooter;
        this.f92677f.m131409b(loadMoreFooter);
        this.f92677f.setLoadMoreView(this.f92679h);
        this.f92677f.setAutoLoadMore(true);
        this.f92679h.mo31679a(this.f92675F);
        this.f92677f.setLoadMoreListener(this.f92675F);
        this.f92679h.m31681c();
    }

    /* renamed from: y9 */
    private void m99974y9() {
        StructureRoleInfoAdapter structureRoleInfoAdapter = new StructureRoleInfoAdapter(this.f92676e, this.f92681j);
        this.f92684m = structureRoleInfoAdapter;
        structureRoleInfoAdapter.m99945x(C24184c.m98451m(this.f92676e).m98466j(this.f92688q, this.f92689r));
        this.f92684m.m99944w(C24184c.m98451m(this.f92676e).m98465i(this.f92689r));
        this.f92684m.m99940B(this.f92695x);
        this.f92684m.m99941C(this.f92696y);
        this.f92684m.m99942D(this.f92697z);
        this.f92684m.m99947z(this.f92672C);
        this.f92684m.m99939A(this.f92673D);
        this.f92684m.m99946y(this);
        this.f92677f.setAdapter(this.f92684m);
    }

    /* renamed from: B9 */
    public final boolean m99976B9(Parcelable a11, Parcelable b11) {
        if ((a11 instanceof RoleGroupInfo) && (b11 instanceof RoleGroupInfo)) {
            return ((RoleGroupInfo) a11).getId().equals(((RoleGroupInfo) b11).getId());
        }
        if ((a11 instanceof ContactRoleInfo) && (b11 instanceof ContactRoleInfo)) {
            return ((ContactRoleInfo) a11).getRole().equals(((ContactRoleInfo) b11).getRole());
        }
        if ((a11 instanceof ContactPersonInfo) && (b11 instanceof ContactPersonInfo)) {
            return ((ContactPersonInfo) a11).getPuid().equals(((ContactPersonInfo) b11).getPuid());
        }
        return false;
    }

    /* renamed from: C9 */
    public final void m99977C9(Bundle args, int type, String title) {
        args.putString("fid_mu", this.f92688q);
        args.putInt("fromPick", this.f92689r);
        args.putString("topTitle", title);
        args.putInt("type_role", type);
        ArrayList<ContactPersonInfo> arrayList = this.f92670A;
        if (arrayList != null) {
            args.putParcelableArrayList("selectedItems", arrayList);
        }
        ArrayList<ContactsDepartmentInfo> arrayList2 = this.f92671B;
        if (arrayList2 != null) {
            args.putParcelableArrayList("selectedDeptItems", arrayList2);
        }
        ArrayList<RoleGroupInfo> arrayList3 = this.f92695x;
        if (arrayList3 != null) {
            args.putParcelableArrayList("selectRoleGroupList", arrayList3);
        }
        ArrayList<ContactRoleInfo> arrayList4 = this.f92696y;
        if (arrayList4 != null) {
            args.putParcelableArrayList("selectRoleInfoList", arrayList4);
        }
        ArrayList<ContactPersonInfo> arrayList5 = this.f92697z;
        if (arrayList5 != null) {
            args.putParcelableArrayList("selectRolePersonInfoList", arrayList5);
        }
        if (!C33960f.m137131g(this.f92672C)) {
            args.putParcelableArrayList("selectedCommonReceiver", this.f92672C);
        }
        if (!C33960f.m137131g(this.f92673D)) {
            args.putParcelableArrayList("selectFixedRolePersonInfoList", this.f92673D);
        }
        C8107h.m31050e(this, StructureRoleInfoFragment.class, args, f92669H);
    }

    /* renamed from: E9 */
    public final void m99978E9() {
        if (C26117w.m106865q(this.f92688q)) {
            return;
        }
        this.f92690s.m100202n(this.f92688q, String.valueOf(this.f92685n)).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.study.contacts.ui.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StructureRoleInfoFragment.m99961j9(this.f92946a, (C32518b) obj);
            }
        });
    }

    /* renamed from: F9 */
    public final void m99979F9() {
        this.f92690s.m100201m(this.f92688q, this.f92693v, String.valueOf(this.f92685n)).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.study.contacts.ui.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StructureRoleInfoFragment.m99963l9(this.f92948a, (C32518b) obj);
            }
        });
    }

    /* renamed from: G9 */
    public final void m99980G9() {
        this.f92690s.m100200l(this.f92688q, this.f92694w, String.valueOf(this.f92685n)).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.study.contacts.ui.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StructureRoleInfoFragment.m99962k9(this.f92945a, (C32518b) obj);
            }
        });
    }

    /* renamed from: J9 */
    public final void m99981J9(Parcelable item) {
        if (item instanceof RoleGroupInfo) {
            m99982K9((RoleGroupInfo) item, this.f92695x);
        } else if (item instanceof ContactRoleInfo) {
            m99982K9((ContactRoleInfo) item, this.f92696y);
        } else if (item instanceof ContactPersonInfo) {
            m99982K9((ContactPersonInfo) item, this.f92697z);
        }
    }

    /* renamed from: w9 */
    public void m99983w9() {
        if (this.f92682k || !this.f92679h.m31680b()) {
            return;
        }
        this.f92682k = true;
        this.f92675F.mo26576b();
    }

    /* renamed from: x9 */
    public final void m99984x9(Parcelable item) {
        int i11;
        String roleName;
        Bundle bundle = new Bundle();
        if (item instanceof RoleGroupInfo) {
            RoleGroupInfo roleGroupInfo = (RoleGroupInfo) item;
            bundle.putString("roleGroupId", roleGroupInfo.getId());
            roleName = roleGroupInfo.getGroupName();
            i11 = 1;
        } else if (item instanceof ContactRoleInfo) {
            ContactRoleInfo contactRoleInfo = (ContactRoleInfo) item;
            bundle.putString("roleIds", contactRoleInfo.getRole());
            roleName = contactRoleInfo.getRoleName();
            i11 = 2;
        } else {
            if (item instanceof ContactPersonInfo) {
                return;
            }
            i11 = 0;
            roleName = "";
        }
        m99977C9(bundle, i11, roleName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j9 */
    public static /* synthetic */ void m99961j9(StructureRoleInfoFragment structureRoleInfoFragment, C32518b c32518b) {
        T t11;
        structureRoleInfoFragment.getClass();
        if (c32518b.m132375f()) {
            structureRoleInfoFragment.f92692u.setVisibility(0);
            return;
        }
        structureRoleInfoFragment.f92692u.setVisibility(8);
        structureRoleInfoFragment.f92678g.mo121849V();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((TData) t11).getResult() == 1) {
            TRoleGroupDataList tRoleGroupDataList = (TRoleGroupDataList) ((TData) c32518b.f125855c).getData();
            if (!C33960f.m137131g(tRoleGroupDataList.getRoleGroupList())) {
                List<RoleGroupInfo> roleGroupList = tRoleGroupDataList.getRoleGroupList();
                for (RoleGroupInfo roleGroupInfo : roleGroupList) {
                    if (roleGroupInfo != null) {
                        roleGroupInfo.setFid(structureRoleInfoFragment.f92688q);
                    }
                }
                structureRoleInfoFragment.f92685n++;
                structureRoleInfoFragment.f92681j.addAll(roleGroupList);
                structureRoleInfoFragment.f92684m.notifyDataSetChanged();
                boolean zIsHasMore = tRoleGroupDataList.isHasMore();
                structureRoleInfoFragment.f92686o = zIsHasMore;
                structureRoleInfoFragment.f92679h.mo31685g(true, zIsHasMore);
                structureRoleInfoFragment.f92683l.setVisibility(8);
                return;
            }
            structureRoleInfoFragment.f92683l.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k9 */
    public static /* synthetic */ void m99962k9(StructureRoleInfoFragment structureRoleInfoFragment, C32518b c32518b) {
        T t11;
        structureRoleInfoFragment.getClass();
        boolean z11 = false;
        if (c32518b.m132375f()) {
            structureRoleInfoFragment.f92692u.setVisibility(0);
            return;
        }
        structureRoleInfoFragment.f92692u.setVisibility(8);
        structureRoleInfoFragment.f92678g.mo121849V();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((TData) t11).getResult() == 1) {
            TRolePersonInfoDataList tRolePersonInfoDataList = (TRolePersonInfoDataList) ((TData) c32518b.f125855c).getData();
            if (!C33960f.m137131g(tRolePersonInfoDataList.getUsers())) {
                structureRoleInfoFragment.f92685n++;
                structureRoleInfoFragment.f92681j.addAll(tRolePersonInfoDataList.getUsers());
                structureRoleInfoFragment.f92684m.notifyDataSetChanged();
                if (tRolePersonInfoDataList.getUsers().size() == 20) {
                    z11 = true;
                }
                structureRoleInfoFragment.f92686o = z11;
                structureRoleInfoFragment.f92679h.mo31685g(true, z11);
                structureRoleInfoFragment.f92683l.setVisibility(8);
                return;
            }
            structureRoleInfoFragment.f92683l.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l9 */
    public static /* synthetic */ void m99963l9(StructureRoleInfoFragment structureRoleInfoFragment, C32518b c32518b) {
        T t11;
        structureRoleInfoFragment.getClass();
        if (c32518b.m132375f()) {
            structureRoleInfoFragment.f92692u.setVisibility(0);
            return;
        }
        structureRoleInfoFragment.f92692u.setVisibility(8);
        structureRoleInfoFragment.f92678g.mo121849V();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((TData) t11).getResult() == 1) {
            TRoleInfoDataList tRoleInfoDataList = (TRoleInfoDataList) ((TData) c32518b.f125855c).getData();
            if (!C33960f.m137131g(tRoleInfoDataList.getRoleList())) {
                structureRoleInfoFragment.f92685n++;
                structureRoleInfoFragment.f92681j.addAll(tRoleInfoDataList.getRoleList());
                structureRoleInfoFragment.f92684m.notifyDataSetChanged();
                boolean zIsHasMore = tRoleInfoDataList.isHasMore();
                structureRoleInfoFragment.f92686o = zIsHasMore;
                structureRoleInfoFragment.f92679h.mo31685g(true, zIsHasMore);
                structureRoleInfoFragment.f92683l.setVisibility(8);
                return;
            }
            structureRoleInfoFragment.f92683l.setVisibility(0);
        }
    }

    /* renamed from: z9 */
    private void m99975z9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f92688q = arguments.getString("fid_mu");
            this.f92687p = arguments.getString("topTitle");
            this.f92689r = arguments.getInt("fromPick", 0);
            this.f92691t = arguments.getInt("type_role", 0);
            this.f92693v = arguments.getString("roleGroupId", "");
            this.f92694w = arguments.getString("roleIds", "");
            this.f92670A = arguments.getParcelableArrayList("selectedItems");
            this.f92671B = arguments.getParcelableArrayList("selectedDeptItems");
            this.f92695x = arguments.getParcelableArrayList("selectRoleGroupList");
            this.f92696y = arguments.getParcelableArrayList("selectRoleInfoList");
            this.f92697z = arguments.getParcelableArrayList("selectRolePersonInfoList");
            this.f92672C = arguments.getParcelableArrayList("selectedCommonReceiver");
            this.f92673D = arguments.getParcelableArrayList("selectFixedRolePersonInfoList");
        }
    }

    /* renamed from: K9 */
    public final <T> void m99982K9(T item, List<T> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (m99976B9((Parcelable) item, (Parcelable) it.next())) {
                it.remove();
                return;
            }
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.StructureRoleInfoAdapter.InterfaceC24440b
    /* renamed from: j7 */
    public void mo99955j7(RoleInfoItemView roleInfoItemView) {
        int itemType = roleInfoItemView.getItemType();
        if (itemType == StructureRoleInfoAdapter.ItemType.TYPE_ROLE_GROUP.ordinal()) {
            if (this.f92695x == null) {
                this.f92695x = new ArrayList<>();
            }
            RoleGroupInfo roleGroupInfo = (RoleGroupInfo) roleInfoItemView.getObj();
            roleInfoItemView.m100298a(!roleInfoItemView.m100300c());
            if (roleInfoItemView.m100300c()) {
                this.f92695x.add(roleGroupInfo);
            } else {
                Iterator<RoleGroupInfo> it = this.f92695x.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    RoleGroupInfo next = it.next();
                    if (next.getId().equals(roleGroupInfo.getId())) {
                        this.f92695x.remove(next);
                        break;
                    }
                }
            }
        } else if (itemType == StructureRoleInfoAdapter.ItemType.TYPE_ROLE_INFO.ordinal()) {
            if (this.f92696y == null) {
                this.f92696y = new ArrayList<>();
            }
            ContactRoleInfo contactRoleInfo = (ContactRoleInfo) roleInfoItemView.getObj();
            roleInfoItemView.m100298a(!roleInfoItemView.m100300c());
            if (roleInfoItemView.m100300c()) {
                this.f92696y.add(contactRoleInfo);
            } else {
                Iterator<ContactRoleInfo> it2 = this.f92696y.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ContactRoleInfo next2 = it2.next();
                    if (next2.getRole().equals(contactRoleInfo.getRole())) {
                        this.f92696y.remove(next2);
                        break;
                    }
                }
            }
        } else if (itemType == StructureRoleInfoAdapter.ItemType.TYPE_ROLE_INFO_PERSON.ordinal()) {
            if (this.f92697z == null) {
                this.f92697z = new ArrayList<>();
            }
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) roleInfoItemView.getObj();
            roleInfoItemView.m100298a(!roleInfoItemView.m100300c());
            if (roleInfoItemView.m100300c()) {
                this.f92697z.add(contactPersonInfo);
            } else {
                Iterator<ContactPersonInfo> it3 = this.f92697z.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    ContactPersonInfo next3 = it3.next();
                    if (next3.getPuid().equals(contactPersonInfo.getPuid())) {
                        this.f92697z.remove(next3);
                        break;
                    }
                }
            }
        }
        m99960L9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m99956A9();
        m99974y9();
        this.f92681j.clear();
        m99957D9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1044535) {
            if (resultCode == -1 && data != null) {
                C6335d.m22919d().m23008u().mo22909i(f92668G, "onActivityResult: RESULT_OK");
                this.f92676e.setResult(-1, data);
                this.f92676e.overridePendingTransition(0, 0);
                this.f92676e.finish();
                return;
            }
            if (resultCode == 11 && data != null) {
                ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra != null) {
                    if (this.f92670A == null) {
                        this.f92670A = new ArrayList<>();
                    }
                    this.f92670A.clear();
                    this.f92670A.addAll(parcelableArrayListExtra);
                }
                ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
                if (parcelableArrayListExtra2 != null) {
                    if (this.f92671B == null) {
                        this.f92671B = new ArrayList<>();
                    }
                    this.f92671B.clear();
                    this.f92671B.addAll(parcelableArrayListExtra2);
                }
                ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectRoleGroupList");
                if (parcelableArrayListExtra3 != null) {
                    if (this.f92695x == null) {
                        this.f92695x = new ArrayList<>();
                    }
                    this.f92695x.clear();
                    this.f92695x.addAll(parcelableArrayListExtra3);
                }
                ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectRoleInfoList");
                if (parcelableArrayListExtra4 != null) {
                    if (this.f92696y == null) {
                        this.f92696y = new ArrayList<>();
                    }
                    this.f92696y.clear();
                    this.f92696y.addAll(parcelableArrayListExtra4);
                }
                ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectRolePersonInfoList");
                if (parcelableArrayListExtra5 != null) {
                    if (this.f92697z == null) {
                        this.f92697z = new ArrayList<>();
                    }
                    this.f92697z.clear();
                    this.f92697z.addAll(parcelableArrayListExtra5);
                }
                this.f92684m.notifyDataSetChanged();
                m99960L9();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.f92676e = getActivity();
        this.f92690s = (ContactAllViewModel) new ViewModelProvider(this).get(ContactAllViewModel.class);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        C6335d.m22919d().m23008u().mo22909i(f92668G, "onBackPressed...");
        Intent intent = new Intent();
        ArrayList<ContactPersonInfo> arrayList = this.f92670A;
        if (arrayList != null) {
            intent.putParcelableArrayListExtra("selectedItems", arrayList);
        }
        ArrayList<ContactsDepartmentInfo> arrayList2 = this.f92671B;
        if (arrayList2 != null) {
            intent.putParcelableArrayListExtra("selectedDeptItems", arrayList2);
        }
        ArrayList<RoleGroupInfo> arrayList3 = this.f92695x;
        if (arrayList3 != null) {
            intent.putParcelableArrayListExtra("selectRoleGroupList", arrayList3);
        }
        ArrayList<ContactRoleInfo> arrayList4 = this.f92696y;
        if (arrayList4 != null) {
            intent.putParcelableArrayListExtra("selectRoleInfoList", arrayList4);
        }
        ArrayList<ContactPersonInfo> arrayList5 = this.f92697z;
        if (arrayList5 != null) {
            intent.putParcelableArrayListExtra("selectRolePersonInfoList", arrayList5);
        }
        this.f92676e.setResult(11, intent);
        this.f92676e.finish();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C24133R.id.btnLeft) {
            this.f92676e.onBackPressed();
        } else if (v11.getId() == C24133R.id.btnRight) {
            Intent intent = new Intent();
            if (!C33960f.m137131g(this.f92697z)) {
                this.f92670A.addAll(this.f92697z);
            }
            intent.putParcelableArrayListExtra("selectedItems", this.f92670A);
            intent.putParcelableArrayListExtra("selectedDeptItems", this.f92671B);
            if (!C33960f.m137131g(this.f92696y)) {
                intent.putParcelableArrayListExtra("selectRoleInfoList", this.f92696y);
            }
            if (!C33960f.m137131g(this.f92695x)) {
                intent.putParcelableArrayListExtra("selectRoleGroupList", this.f92695x);
            }
            this.f92676e.setResult(-1, intent);
            this.f92676e.overridePendingTransition(0, 0);
            this.f92676e.finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m99975z9();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C24133R.layout.fragment_structure_role_info_list, container, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m99960L9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
