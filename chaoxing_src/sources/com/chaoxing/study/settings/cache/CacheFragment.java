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
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import at.C2804e;
import at.InterfaceC2806g;
import at.InterfaceC2807h;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.settings.cache.CacheAdapter;
import com.chaoxing.study.settings.cache.CacheFragment;
import com.chaoxing.study.settings.cache.CacheService;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheFragment extends BaseFragment {

    /* renamed from: e */
    public CacheViewModel f94461e;

    /* renamed from: f */
    public CacheService.BinderC24858i f94462f;

    /* renamed from: g */
    public CToolbar f94463g;

    /* renamed from: h */
    public RecyclerView f94464h;

    /* renamed from: i */
    public View f94465i;

    /* renamed from: j */
    public ProgressBar f94466j;

    /* renamed from: k */
    public TextView f94467k;

    /* renamed from: l */
    public CacheAdapter f94468l;

    /* renamed from: m */
    public CToolbar.InterfaceC8173c f94469m = new C24840b();

    /* renamed from: n */
    public InterfaceC2806g f94470n = new C24841c();

    /* renamed from: o */
    public InterfaceC2807h f94471o = new C24842d();

    /* renamed from: p */
    public CacheAdapter.InterfaceC24822c f94472p = new C24843e();

    /* renamed from: q */
    public ServiceConnection f94473q = new ServiceConnectionC24845g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$a */
    public class C24839a implements Observer<C2804e> {

        /* renamed from: a */
        public final /* synthetic */ long f94474a;

        public C24839a(final long val$finalTotalSize) {
            this.f94474a = val$finalTotalSize;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(C2804e countStatus) {
            if (countStatus.f2778b != 1) {
                long j11 = this.f94474a;
                CacheFragment.this.m101585C9(j11 > 0 ? Math.min((int) Math.ceil((countStatus.f2777a / j11) * 100.0d), 100) : 0);
            } else {
                CacheFragment.this.f94463g.getRightAction().setClickable(true);
                CacheFragment.this.m101585C9(100);
                CacheFragment.this.requireView().postDelayed(new Runnable() { // from class: at.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        CacheFragment.this.f94465i.setVisibility(8);
                    }
                }, 1000L);
                CacheFragment.this.f94461e.m101638f();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$b */
    public class C24840b implements CToolbar.InterfaceC8173c {
        public C24840b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (!C33960f.m137133i()) {
                if (view == toolbar.getLeftAction()) {
                    CacheFragment.this.getActivity().onBackPressed();
                } else if (view == toolbar.getRightAction()) {
                    CacheFragment.this.m101567E9();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$c */
    public class C24841c implements InterfaceC2806g {
        public C24841c() {
        }

        @Override // at.InterfaceC2806g
        /* renamed from: a */
        public void mo2941a(RecyclerView.ViewHolder viewHolder) {
            CacheItem cacheItemM101517p = CacheFragment.this.f94468l.m101517p(viewHolder.getAdapterPosition());
            if (cacheItemM101517p.isDetails()) {
                CacheFragment.this.m101584B9(cacheItemM101517p);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$d */
    public class C24842d implements InterfaceC2807h {
        public C24842d() {
        }

        @Override // at.InterfaceC2807h
        /* renamed from: a */
        public void mo2942a(RecyclerView.ViewHolder viewHolder, boolean selected) {
            CacheItem cacheItemM101517p = CacheFragment.this.f94468l.m101517p(viewHolder.getAdapterPosition());
            if (selected) {
                CacheFragment.this.f94461e.m101633a(cacheItemM101517p);
            } else {
                CacheFragment.this.f94461e.m101640h(cacheItemM101517p);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$e */
    public class C24843e implements CacheAdapter.InterfaceC24822c {
        public C24843e() {
        }

        @Override // com.chaoxing.study.settings.cache.CacheAdapter.InterfaceC24822c
        /* renamed from: a */
        public boolean mo101523a(CacheItem cacheItem) {
            return CacheFragment.this.f94461e.m101637e(cacheItem);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$f */
    public class C24844f implements Observer<List<CacheItem>> {
        public C24844f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<CacheItem> cacheItemList) {
            CacheFragment.this.m101586D9();
            CacheFragment.this.f94468l.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$g */
    public class ServiceConnectionC24845g implements ServiceConnection {
        public ServiceConnectionC24845g() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            CacheFragment.this.f94462f = (CacheService.BinderC24858i) service;
            CacheFragment.this.f94461e.m101641i(CacheFragment.this.f94462f);
            CacheFragment.this.m101589z9();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$h */
    public class C24846h implements Observer<List<CacheItem>> {
        public C24846h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<CacheItem> cacheItems) {
            CacheFragment.this.m101587F9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$i */
    public class DialogInterfaceOnClickListenerC24847i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24847i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.cache.CacheFragment$j */
    public class DialogInterfaceOnClickListenerC24848j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC24848j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C6335d.m22919d().m23008u().mo22911w("TAG", "showClearCacheDialog click positive..");
            CacheFragment.this.m101588x9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E9 */
    public void m101567E9() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24883z(C8207R.string.clear_cache_tip).m24867L(C8207R.string.clean_btn, new DialogInterfaceOnClickListenerC24848j()).m24862G(C8207R.string.btn_no, new DialogInterfaceOnClickListenerC24847i());
        customerDialog.show();
    }

    /* renamed from: w9 */
    private void m101581w9() {
        getContext().bindService(new Intent(getContext(), (Class<?>) CacheService.class), this.f94473q, 1);
    }

    /* renamed from: y9 */
    public static CacheFragment m101582y9() {
        return new CacheFragment();
    }

    /* renamed from: A9 */
    public final void m101583A9() {
        this.f94461e.m101636d().observe(getViewLifecycleOwner(), new C24844f());
    }

    /* renamed from: B9 */
    public final void m101584B9(CacheItem cacheItem) {
        Intent intent = new Intent(getContext(), (Class<?>) CacheFileActivity.class);
        intent.putExtra(CacheFileFragment.f94435q, cacheItem.getKey());
        startActivity(intent);
    }

    /* renamed from: C9 */
    public final void m101585C9(int progress) {
        this.f94466j.setProgress(progress);
        this.f94467k.setText(getString(C8207R.string.settings_cleaning_progress, Integer.valueOf(progress)));
    }

    /* renamed from: D9 */
    public final void m101586D9() {
        CacheViewModel cacheViewModel = this.f94461e;
        int size = cacheViewModel != null ? cacheViewModel.m101636d().getValue().size() : 0;
        if (size <= 0) {
            this.f94463g.getRightAction().setActionText(C8207R.string.clean_btn);
            this.f94463g.getRightAction().setTextColor(-6710887);
            this.f94463g.getRightAction().setClickable(false);
            return;
        }
        this.f94463g.getRightAction().setActionText(getString(C8207R.string.clean_btn) + "(" + size + ")");
        this.f94463g.getRightAction().setTextColor(-16737793);
        this.f94463g.getRightAction().setClickable(true);
    }

    /* renamed from: F9 */
    public final void m101587F9() {
        this.f94468l.m101520s(this.f94461e.m101635c().getValue());
        this.f94468l.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (this.f94462f != null) {
            getContext().unbindService(this.f94473q);
        }
        super.onDestroyView();
    }

    /* renamed from: x9 */
    public final void m101588x9() {
        List<CacheItem> value = this.f94461e.m101636d().getValue();
        long size = 0;
        if (value != null) {
            Iterator<CacheItem> it = value.iterator();
            while (it.hasNext()) {
                size += it.next().getSize();
            }
        }
        this.f94463g.getRightAction().setClickable(false);
        this.f94465i.setVisibility(0);
        this.f94461e.m101634b().observe(this, new C24839a(size));
    }

    /* renamed from: z9 */
    public final void m101589z9() {
        this.f94461e.m101635c().observe(this, new C24846h());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f94461e = (CacheViewModel) new ViewModelProvider(this).get(CacheViewModel.class);
        m101583A9();
        m101581w9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_cache, container, false);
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
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f94463g = cToolbar;
        cToolbar.setTitle(C8207R.string.setting_cleanCache);
        m101586D9();
        this.f94463g.setOnActionClickListener(this.f94469m);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C8207R.id.rv_cache_list);
        this.f94464h = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        CacheAdapter cacheAdapter = new CacheAdapter();
        this.f94468l = cacheAdapter;
        cacheAdapter.m101521t(this.f94470n);
        this.f94468l.m101522u(this.f94471o);
        this.f94468l.m101519r(this.f94472p);
        this.f94464h.setAdapter(this.f94468l);
        View viewFindViewById = view.findViewById(C8207R.id.loading_view);
        this.f94465i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        ProgressBar progressBar = (ProgressBar) view.findViewById(C8207R.id.progressIndicator);
        this.f94466j = progressBar;
        progressBar.setMax(100);
        this.f94466j.setProgress(0);
        this.f94467k = (TextView) view.findViewById(C8207R.id.tvProgress);
        m101585C9(0);
    }
}
