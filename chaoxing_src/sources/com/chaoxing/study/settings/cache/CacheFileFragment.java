package com.chaoxing.study.settings.cache;

import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import at.InterfaceC2806g;
import at.InterfaceC2807h;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.settings.cache.CacheFileAdapter;
import com.chaoxing.study.settings.cache.CacheService;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheFileFragment extends BaseFragment {

    /* renamed from: q */
    public static final String f94435q = "cacheItemKey";

    /* renamed from: e */
    public String f94436e;

    /* renamed from: f */
    public CToolbar f94437f;

    /* renamed from: g */
    public RecyclerView f94438g;

    /* renamed from: h */
    public CacheFileAdapter f94439h;

    /* renamed from: i */
    public View f94440i;

    /* renamed from: j */
    public CacheFileViewModel f94441j;

    /* renamed from: k */
    public CacheService.BinderC24858i f94442k;

    /* renamed from: l */
    public CToolbar.InterfaceC8173c f94443l = new C24830b();

    /* renamed from: m */
    public InterfaceC2806g f94444m = new C24831c();

    /* renamed from: n */
    public InterfaceC2807h f94445n = new C24832d();

    /* renamed from: o */
    public CacheFileAdapter.InterfaceC24827c f94446o = new C24833e();

    /* renamed from: p */
    public ServiceConnection f94447p = new ServiceConnectionC24834f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$a */
    public class C24829a implements Observer<Long> {
        public C24829a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Long clearSize) {
            CacheFileFragment.this.f94437f.getRightAction().setClickable(true);
            CacheFileFragment.this.f94440i.setVisibility(8);
            CacheFileFragment.this.f94441j.m101562f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$b */
    public class C24830b implements CToolbar.InterfaceC8173c {
        public C24830b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (!C33960f.m137133i()) {
                if (view == toolbar.getLeftAction()) {
                    CacheFileFragment.this.getActivity().onBackPressed();
                } else if (view == toolbar.getRightAction()) {
                    CacheFileFragment.this.m101548A9();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$c */
    public class C24831c implements InterfaceC2806g {
        public C24831c() {
        }

        @Override // at.InterfaceC2806g
        /* renamed from: a */
        public void mo2941a(RecyclerView.ViewHolder viewHolder) {
            ((CacheFileAdapter.C24828d) viewHolder).f94432a.setChecked(!r2.isChecked());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$d */
    public class C24832d implements InterfaceC2807h {
        public C24832d() {
        }

        @Override // at.InterfaceC2807h
        /* renamed from: a */
        public void mo2942a(RecyclerView.ViewHolder viewHolder, boolean selected) {
            CacheFile cacheFileM101528p = CacheFileFragment.this.f94439h.m101528p(viewHolder.getAdapterPosition());
            if (selected) {
                CacheFileFragment.this.f94441j.m101557a(cacheFileM101528p);
            } else {
                CacheFileFragment.this.f94441j.m101564h(cacheFileM101528p);
            }
            CacheFileFragment.this.m101553z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$e */
    public class C24833e implements CacheFileAdapter.InterfaceC24827c {
        public C24833e() {
        }

        @Override // com.chaoxing.study.settings.cache.CacheFileAdapter.InterfaceC24827c
        /* renamed from: a */
        public boolean mo101534a(CacheFile cacheFile) {
            return CacheFileFragment.this.f94441j.m101561e(cacheFile);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$f */
    public class ServiceConnectionC24834f implements ServiceConnection {
        public ServiceConnectionC24834f() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            CacheFileFragment.this.f94442k = (CacheService.BinderC24858i) service;
            CacheFileFragment.this.f94441j.m101566j(CacheFileFragment.this.f94442k);
            CacheFileFragment.this.m101551x9();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$g */
    public class C24835g implements Observer<CacheItem> {
        public C24835g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CacheItem cacheItem) {
            CacheFileFragment.this.f94437f.setTitle(cacheItem.getTitle());
            CacheFileFragment.this.m101549B9(cacheItem.getFileList());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$h */
    public class C24836h implements Observer<List<CacheFile>> {
        public C24836h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<CacheFile> cacheFiles) {
            CacheFileFragment.this.m101553z9();
            CacheFileFragment.this.f94439h.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$i */
    public class DialogInterfaceOnClickListenerC24837i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24837i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFileFragment$j */
    public class DialogInterfaceOnClickListenerC24838j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24838j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CacheFileFragment.this.m101546v9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public void m101546v9() {
        this.f94437f.getRightAction().setClickable(false);
        this.f94440i.setVisibility(0);
        this.f94441j.m101558b().observe(this, new C24829a());
    }

    /* renamed from: w9 */
    public static CacheFileFragment m101547w9(Bundle args) {
        CacheFileFragment cacheFileFragment = new CacheFileFragment();
        cacheFileFragment.setArguments(args);
        return cacheFileFragment;
    }

    /* renamed from: A9 */
    public final void m101548A9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24883z(C8207R.string.clear_cache_tip).m24867L(C8207R.string.btn_ok, new DialogInterfaceOnClickListenerC24838j()).m24862G(C8207R.string.btn_no, new DialogInterfaceOnClickListenerC24837i());
        customerDialog.show();
    }

    /* renamed from: B9 */
    public final void m101549B9(List<CacheFile> cacheFileList) {
        this.f94439h.m101531s(cacheFileList);
        this.f94439h.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (this.f94442k != null) {
            getContext().unbindService(this.f94447p);
        }
        super.onDestroyView();
    }

    /* renamed from: u9 */
    public final void m101550u9() {
        getContext().bindService(new Intent(getContext(), (Class<?>) CacheService.class), this.f94447p, 1);
    }

    /* renamed from: x9 */
    public final void m101551x9() {
        this.f94441j.m101559c().observe(this, new C24835g());
    }

    /* renamed from: y9 */
    public final void m101552y9() {
        this.f94441j.m101560d().observe(getViewLifecycleOwner(), new C24836h());
    }

    /* renamed from: z9 */
    public final void m101553z9() {
        CacheFileViewModel cacheFileViewModel = this.f94441j;
        int size = cacheFileViewModel != null ? cacheFileViewModel.m101560d().getValue().size() : 0;
        if (size <= 0) {
            this.f94437f.getRightAction().setActionText(C8207R.string.clean_btn);
            this.f94437f.getRightAction().setTextColor(-6710887);
            this.f94437f.getRightAction().setClickable(false);
            return;
        }
        this.f94437f.getRightAction().setActionText(getString(C8207R.string.clean_btn) + "(" + size + ")");
        this.f94437f.getRightAction().setTextColor(-16737793);
        this.f94437f.getRightAction().setClickable(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        CacheFileViewModel cacheFileViewModel = (CacheFileViewModel) new ViewModelProvider(this).get(CacheFileViewModel.class);
        this.f94441j = cacheFileViewModel;
        cacheFileViewModel.m101565i(this.f94436e);
        m101550u9();
        m101552y9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f94436e = arguments.getString(f94435q);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_cache_file, container, false);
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.f94437f = (CToolbar) view.findViewById(C8207R.id.toolbar);
        m101553z9();
        this.f94437f.setOnActionClickListener(this.f94443l);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.rv_cache_file);
        this.f94438g = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        CacheFileAdapter cacheFileAdapter = new CacheFileAdapter();
        this.f94439h = cacheFileAdapter;
        cacheFileAdapter.m101532t(this.f94444m);
        this.f94439h.m101533u(this.f94445n);
        this.f94439h.m101530r(this.f94446o);
        this.f94438g.setAdapter(this.f94439h);
        View viewFindViewById = view.findViewById(C8207R.id.loading_view);
        this.f94440i = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }
}
