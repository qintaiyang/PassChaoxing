package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.fanya.ClassPPT;
import com.chaoxing.mobile.fanya.ClassTaskData;
import com.chaoxing.mobile.fanya.p229ui.PptFolderAdapter;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.fanzhou.widget.SwipeBackLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import e20.InterfaceC32703g;
import ge.AbstractC33340c;
import i20.InterfaceC33815h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p1063wv.C41243d;
import p514df.C32541b0;
import p746lm.InterfaceC37478d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PptFolderFragment extends BaseFragment {

    /* renamed from: D */
    public static final int f44429D = 32887;

    /* renamed from: E */
    public static final int f44430E = 100;

    /* renamed from: e */
    public Context f44434e;

    /* renamed from: f */
    public Course f44435f;

    /* renamed from: g */
    public Clazz f44436g;

    /* renamed from: h */
    public SwipeRecyclerView f44437h;

    /* renamed from: i */
    public SmartRefreshLayout f44438i;

    /* renamed from: j */
    public View f44439j;

    /* renamed from: k */
    public View f44440k;

    /* renamed from: l */
    public CToolbar f44441l;

    /* renamed from: m */
    public SwipeBackLayout f44442m;

    /* renamed from: o */
    public PptFolderAdapter f44444o;

    /* renamed from: p */
    public TextView f44445p;

    /* renamed from: q */
    public ImageView f44446q;

    /* renamed from: r */
    public LoadMoreFooter f44447r;

    /* renamed from: u */
    public ClassPPT f44450u;

    /* renamed from: v */
    public ClassPPT f44451v;

    /* renamed from: w */
    public int f44452w;

    /* renamed from: n */
    public List<ClassPPT> f44443n = new ArrayList();

    /* renamed from: s */
    public int f44448s = 1;

    /* renamed from: t */
    public List<ClassPPT> f44449t = new ArrayList();

    /* renamed from: x */
    public List<ClassPPT> f44453x = new ArrayList();

    /* renamed from: y */
    public PptFolderAdapter.InterfaceC12946b f44454y = new C12954g();

    /* renamed from: z */
    public CToolbar.InterfaceC8173c f44455z = new C12955h();

    /* renamed from: A */
    public SwipeRecyclerView.InterfaceC32249g f44431A = new C12956i();

    /* renamed from: B */
    public InterfaceC37621c f44432B = new C12957j();

    /* renamed from: C */
    public InterfaceC33815h f44433C = new C12948a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$a */
    public class C12948a implements InterfaceC33815h {
        public C12948a() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            PptFolderFragment.this.f44448s = 1;
            PptFolderFragment pptFolderFragment = PptFolderFragment.this;
            pptFolderFragment.m50029G9(true, pptFolderFragment.f44448s);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$b */
    public class C12949b implements SwipeBackLayout.InterfaceC26159c {
        public C12949b() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            PptFolderFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$c */
    public class C12950c implements Observer<C32518b<ClassTaskData>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f44458a;

        public C12950c(final boolean val$refresh) {
            this.f44458a = val$refresh;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ClassTaskData> apiResponse) {
            if (apiResponse.m132375f()) {
                if (this.f44458a) {
                    PptFolderFragment.this.f44439j.setVisibility(8);
                    return;
                } else {
                    PptFolderFragment.this.f44439j.setVisibility(0);
                    return;
                }
            }
            if (apiResponse.m132376g()) {
                if (apiResponse.f125855c.getResult() == 1) {
                    PptFolderFragment.this.m50010E9(apiResponse);
                } else if (apiResponse.f125855c != null) {
                    C6518a.m23606k(PptFolderFragment.this.getContext(), apiResponse.f125855c.getErrorMsg()).m23623s();
                }
                PptFolderFragment.this.f44439j.setVisibility(8);
                return;
            }
            if (apiResponse.m132373d()) {
                PptFolderFragment.this.f44439j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$d */
    public class C12951d extends AbstractC33340c<ClassTaskData> {
        public C12951d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ClassTaskData mo879a(ResponseBody responseBody) throws IOException {
            return (ClassTaskData) C41243d.m166798a().m107935r(responseBody.string(), ClassTaskData.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$e */
    public class ViewOnClickListenerC12952e implements View.OnClickListener {
        public ViewOnClickListenerC12952e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PptFolderFragment pptFolderFragment = PptFolderFragment.this;
            pptFolderFragment.m50029G9(true, pptFolderFragment.f44448s);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$f */
    public class C12953f extends RecyclerView.OnScrollListener {
        public C12953f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            PptFolderFragment.this.m50011H9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$g */
    public class C12954g implements PptFolderAdapter.InterfaceC12946b {
        public C12954g() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.PptFolderAdapter.InterfaceC12946b
        /* renamed from: a */
        public void mo50005a(ClassPPT item) {
            PptFolderFragment.this.m50030I9(item);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.PptFolderAdapter.InterfaceC12946b
        /* renamed from: b */
        public boolean mo50006b(ClassPPT item) {
            return PptFolderFragment.this.m50034y9(item);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.PptFolderAdapter.InterfaceC12946b
        /* renamed from: c */
        public boolean mo50007c(ClassPPT item) {
            return !PptFolderFragment.this.m50035z9(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$h */
    public class C12955h implements CToolbar.InterfaceC8173c {
        public C12955h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == PptFolderFragment.this.f44441l.getRightAction()) {
                PptFolderFragment.this.m50008A9();
            } else if (view == PptFolderFragment.this.f44441l.getLeftAction()) {
                PptFolderFragment.this.getActivity().onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$i */
    public class C12956i implements SwipeRecyclerView.InterfaceC32249g {
        public C12956i() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
        /* renamed from: b */
        public void mo26576b() {
            PptFolderFragment.this.f44447r.mo31684f();
            PptFolderFragment pptFolderFragment = PptFolderFragment.this;
            pptFolderFragment.m50029G9(true, pptFolderFragment.f44448s);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.PptFolderFragment$j */
    public class C12957j implements InterfaceC37621c {
        public C12957j() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            ClassPPT classPPTM50001o = PptFolderFragment.this.f44444o.m50001o(position);
            if (PptFolderFragment.this.m50035z9(classPPTM50001o)) {
                C6518a.m23606k(PptFolderFragment.this.getContext(), "文件已存在该文件夹中").m23623s();
            } else {
                PptFolderFragment.this.m50026B9(classPPTM50001o);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateList(C32541b0 event) {
        this.f44448s = 1;
        if (this.f44450u == null) {
            m50029G9(true, 1);
            return;
        }
        if (event.m132439a() != null) {
            if (event.m132439a().getAid() == this.f44450u.getAid()) {
                m50029G9(true, this.f44448s);
            }
        } else {
            if (event.m132440b() == null || event.m132440b().getAid() != this.f44450u.getAid()) {
                return;
            }
            m50029G9(true, this.f44448s);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m50008A9() {
        Intent intent = new Intent(getContext(), (Class<?>) CreatePptFolderActivity.class);
        intent.putExtra("course", (Parcelable) C6932e.m25626h(this.f44435f));
        intent.putExtra("mode", 0);
        intent.putExtra(ResourceSelectorFragment.f79081U, this.f44452w);
        intent.putExtra("folder", this.f44450u);
        startActivityForResult(intent, f44429D);
    }

    /* renamed from: C9 */
    public static PptFolderFragment m50009C9(Bundle bundle) {
        PptFolderFragment pptFolderFragment = new PptFolderFragment();
        pptFolderFragment.setArguments(bundle);
        return pptFolderFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m50010E9(C32518b<ClassTaskData> apiResponse) {
        List<ClassPPT> list;
        if (apiResponse.f125855c.getResult() != 1) {
            C6518a.m23606k(getContext(), apiResponse.f125855c.getMsg()).m23623s();
            return;
        }
        ClassTaskData classTaskData = apiResponse.f125855c;
        if (this.f44448s == 1) {
            this.f44443n.clear();
            if (this.f44450u == null) {
                m50033x9();
            }
            this.f44438i.mo121849V();
        }
        if (this.f44448s >= classTaskData.getData().getTotalCount()) {
            this.f44437h.m131417o(false, false);
            this.f44447r.mo31685g(false, false);
        } else {
            this.f44448s++;
            this.f44437h.m131417o(false, true);
            this.f44447r.mo31685g(false, true);
        }
        if (classTaskData.getData() != null && (list = classTaskData.getData().getList()) != null) {
            this.f44443n.addAll(list);
            this.f44444o.notifyDataSetChanged();
        }
        m50031J9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m50011H9() {
        if (this.f44447r.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f44437h.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int footerCount = this.f44437h.getFooterCount();
        if (((this.f44437h.getAdapter().getItemCount() - footerCount) - this.f44437h.getHeaderCount()) - 1 <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
            this.f44447r.m31681c();
        } else {
            this.f44447r.m31683e();
        }
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolBar);
        this.f44441l = cToolbar;
        cToolbar.setTitle(getResources().getString(C8207R.string.move_to));
        this.f44441l.setOnActionClickListener(this.f44455z);
        m50032K9();
        View viewFindViewById = view.findViewById(C8207R.id.viewLoading);
        this.f44439j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.viewReload);
        this.f44440k = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC12952e());
        this.f44445p = (TextView) view.findViewById(C8207R.id.showEmpty);
        this.f44446q = (ImageView) view.findViewById(C8207R.id.ivEmpty);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        this.f44438i = smartRefreshLayout;
        smartRefreshLayout.mo121881n0(false);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_ppt);
        this.f44437h = swipeRecyclerView;
        swipeRecyclerView.addOnScrollListener(new C12953f());
        m50025w9();
        this.f44437h.setLayoutManager(new LinearLayoutManager(getContext()));
        PptFolderAdapter pptFolderAdapter = new PptFolderAdapter(this.f44434e, this.f44443n);
        this.f44444o = pptFolderAdapter;
        pptFolderAdapter.m50004r(this.f44454y);
        this.f44437h.setOnItemClickListener(this.f44432B);
        this.f44437h.setAdapter(this.f44444o);
    }

    /* renamed from: w9 */
    private void m50025w9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f44447r = loadMoreFooter;
        this.f44437h.m131409b(loadMoreFooter);
        this.f44437h.setLoadMoreView(this.f44447r);
        this.f44437h.setAutoLoadMore(true);
        this.f44447r.mo31679a(this.f44431A);
        this.f44437h.setLoadMoreListener(this.f44431A);
        this.f44447r.m31681c();
    }

    /* renamed from: B9 */
    public final void m50026B9(ClassPPT task) {
        Intent intent = new Intent();
        intent.putExtra("folder", task);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    /* renamed from: D9 */
    public List<ClassPPT> m50027D9() {
        return this.f44449t;
    }

    /* renamed from: I9 */
    public final void m50030I9(ClassPPT item) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", item);
        bundle.putParcelable("clazz", this.f44436g);
        bundle.putInt(ResourceSelectorFragment.f79081U, this.f44452w);
        bundle.putParcelable("course", this.f44435f);
        bundle.putParcelable("parentFolder", this.f44451v);
        bundle.putParcelableArrayList("moveList", (ArrayList) this.f44453x);
        PptFolderFragment pptFolderFragment = new PptFolderFragment();
        pptFolderFragment.setArguments(bundle);
        ((HubFragment) getParentFragment()).m22180k9(pptFolderFragment, false, true);
    }

    /* renamed from: J9 */
    public void m50031J9() {
        if (this.f44443n.isEmpty()) {
            this.f44446q.setVisibility(8);
            this.f44445p.setVisibility(0);
        } else {
            this.f44446q.setVisibility(8);
            this.f44445p.setVisibility(8);
        }
        m50011H9();
    }

    /* renamed from: K9 */
    public void m50032K9() {
        this.f44441l.setVisibility(0);
        this.f44441l.getRightAction().setVisibility(0);
        this.f44441l.getRightAction().setActionIcon(C8207R.drawable.create_folder);
    }

    /* renamed from: x9 */
    public final void m50033x9() {
        ClassPPT classPPT = new ClassPPT();
        classPPT.setAid(-1L);
        classPPT.setTitle("根目录");
        classPPT.setType(4);
        classPPT.setChildFolderNum(0);
        this.f44443n.add(classPPT);
    }

    /* renamed from: y9 */
    public final boolean m50034y9(ClassPPT item) {
        boolean z11;
        if (this.f44451v != null && item.getAid() != this.f44451v.getAid()) {
            Iterator<ClassPPT> it = this.f44453x.iterator();
            while (true) {
                while (it.hasNext()) {
                    z11 = it.next().getAid() != item.getAid() && item.getChildFolderNum() > 0;
                }
                return z11;
            }
        }
        List<ClassPPT> list = this.f44453x;
        if (list == null) {
            return false;
        }
        boolean z12 = false;
        for (ClassPPT classPPT : list) {
            if (item.getChildFolderNum() <= 0 || classPPT.getAid() == item.getAid()) {
                return false;
            }
            z12 = true;
        }
        return z12;
    }

    /* renamed from: z9 */
    public final boolean m50035z9(ClassPPT item) {
        ClassPPT classPPT = this.f44451v;
        boolean z11 = false;
        if (classPPT == null) {
            if (0 == item.getAid()) {
                return true;
            }
            for (ClassPPT classPPT2 : this.f44453x) {
                if (classPPT2.getType() == 4 && classPPT2.getAid() == item.getAid()) {
                    z11 = true;
                }
            }
            return z11;
        }
        if (classPPT.getAid() == item.getAid()) {
            return item.getAid() != 0;
        }
        for (ClassPPT classPPT3 : this.f44453x) {
            if (classPPT3.getType() == 4 && classPPT3.getAid() == item.getAid()) {
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: F9 */
    public final void m50028F9(boolean refresh, int page) {
        String str;
        InterfaceC37478d interfaceC37478d = (InterfaceC37478d) C32535s.m132429a().m135176k(new C12951d()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class);
        String str2 = this.f44435f.f23564id;
        if (this.f44450u == null) {
            str = "0";
        } else {
            str = this.f44450u.getAid() + "";
        }
        interfaceC37478d.m154059B0(str2, page, 100, str).observe(getViewLifecycleOwner(), new C12950c(refresh));
    }

    /* renamed from: G9 */
    public void m50029G9(boolean refresh, int page) {
        m50028F9(refresh, page);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ClassPPT classPPT;
        if (requestCode == 32887 && resultCode == -1 && data != null && (classPPT = (ClassPPT) data.getParcelableExtra("folder")) != null) {
            if (this.f44450u == null) {
                this.f44443n.add(1, classPPT);
            } else {
                this.f44443n.add(0, classPPT);
            }
            this.f44444o.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f44434e = activity;
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle arguments = getArguments();
        this.f44436g = (Clazz) arguments.getParcelable("clazz");
        this.f44435f = (Course) arguments.getParcelable("course");
        this.f44450u = (ClassPPT) arguments.getParcelable("folder");
        this.f44451v = (ClassPPT) arguments.getParcelable("parentFolder");
        this.f44453x = arguments.getParcelableArrayList("moveList");
        this.f44452w = arguments.getInt(ResourceSelectorFragment.f79081U, ClassPPTFragment.f42943U);
        View viewInflate = inflater.inflate(C8207R.layout.class_ppt_folder_list, (ViewGroup) null);
        initView(viewInflate);
        m50029G9(false, this.f44448s);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        this.f44442m = swipeBackLayout;
        swipeBackLayout.m107196u();
        this.f44442m.setOnSwipeBackListener(new C12949b());
        View viewM107188m = this.f44442m.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().removeAllStickyEvents();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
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
}
