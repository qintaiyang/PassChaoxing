package com.chaoxing.mobile.study.home.record;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage2.widget.RvHeaderView;
import com.chaoxing.mobile.study.home.record.RecordAddFragment;
import com.chaoxing.mobile.study.home.record.RecordManagerActivity;
import com.chaoxing.mobile.study.home.record.adapter.RecordAddAdapter;
import com.chaoxing.mobile.study.home.record.viewmodel.RecordManagerViewModel;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordAddFragment extends BaseFragment {

    /* renamed from: o */
    public static final String f83534o = "ID_MICRO_RECORD_CLASSIFY";

    /* renamed from: e */
    public ProgressBar f83535e;

    /* renamed from: f */
    public SwipeRecyclerView f83536f;

    /* renamed from: g */
    public RecordAddAdapter f83537g;

    /* renamed from: h */
    public RecordManagerViewModel f83538h;

    /* renamed from: i */
    public boolean f83539i;

    /* renamed from: j */
    public final Observer<List<ResourceLog>> f83540j = new C22612a();

    /* renamed from: k */
    public final Observer<DataModel<List<ResourceLog>>> f83541k = new C22613b();

    /* renamed from: l */
    public final GridLayoutManager.SpanSizeLookup f83542l = new C22614c();

    /* renamed from: m */
    public final InterfaceC37621c f83543m = new C22615d();

    /* renamed from: n */
    public final RecordAddAdapter.InterfaceC22626a f83544n = new RecordAddAdapter.InterfaceC22626a() { // from class: eo.n
        @Override // com.chaoxing.mobile.study.home.record.adapter.RecordAddAdapter.InterfaceC22626a
        /* renamed from: a */
        public final void mo90548a(ResourceLog resourceLog, int i11) {
            RecordAddFragment.m90472j9(this.f126696a, resourceLog, i11);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordAddFragment$a */
    public class C22612a implements Observer<List<ResourceLog>> {
        public C22612a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ResourceLog> resourceLogs) {
            if (RecordAddFragment.this.f83539i) {
                RecordAddFragment.this.f83538h.m90660z();
                RecordAddFragment.this.f83537g.notifyDataSetChanged();
            } else {
                RecordAddFragment.this.m90483u9();
                RecordManagerActivity.Params paramsM90655s = RecordAddFragment.this.f83538h.m90655s();
                RecordAddFragment.this.f83538h.m90651o(paramsM90655s.fid, paramsM90655s.dwcode);
                RecordAddFragment.this.f83539i = true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordAddFragment$b */
    public class C22613b implements Observer<DataModel<List<ResourceLog>>> {
        public C22613b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DataModel<List<ResourceLog>> dataModel) {
            RecordAddFragment.this.m90479q9();
            if (dataModel == null || dataModel.getResult() != 1) {
                return;
            }
            RecordAddFragment.this.f83537g.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordAddFragment$c */
    public class C22614c extends GridLayoutManager.SpanSizeLookup {
        public C22614c() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            ResourceLog resourceLogM90650n = RecordAddFragment.this.f83538h.m90650n(position);
            return (resourceLogM90650n == null || !RecordAddFragment.f83534o.equals(resourceLogM90650n.getCataid())) ? 1 : 4;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordAddFragment$d */
    public class C22615d implements InterfaceC37621c {
        public C22615d() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            ResourceLog resourceLogM90650n = RecordAddFragment.this.f83538h.m90650n(adapterPosition);
            if (resourceLogM90650n != null) {
                C22300b.m88748d().m88758l(RecordAddFragment.this.getActivity(), RecordAddFragment.this, resourceLogM90650n);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q9 */
    public void m90479q9() {
        this.f83535e.setVisibility(8);
    }

    /* renamed from: s9 */
    public static RecordAddFragment m90481s9() {
        return new RecordAddFragment();
    }

    /* renamed from: t9 */
    private void m90482t9() {
        RvHeaderView rvHeaderView = new RvHeaderView(getContext());
        int iM23592a = (int) C6514d.m23592a(getContext(), 12.0f);
        rvHeaderView.setPadding(0, iM23592a, 0, iM23592a);
        rvHeaderView.setTitle(getString(C8207R.string.string_home_add_app_to_common));
        this.f83536f.m131410c(rvHeaderView);
        this.f83536f.setOnItemClickListener(this.f83543m);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        gridLayoutManager.setSpanSizeLookup(this.f83542l);
        this.f83536f.setLayoutManager(gridLayoutManager);
        RecyclerView.ItemAnimator itemAnimator = this.f83536f.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setAddDuration(0L);
            itemAnimator.setChangeDuration(0L);
            itemAnimator.setMoveDuration(0L);
            itemAnimator.setRemoveDuration(0L);
            if (itemAnimator instanceof SimpleItemAnimator) {
                ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            }
        }
        RecordAddAdapter recordAddAdapter = new RecordAddAdapter(this.f83538h.m90652p());
        this.f83537g = recordAddAdapter;
        recordAddAdapter.m90546p(this.f83544n);
        this.f83536f.setAdapter(this.f83537g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m90483u9() {
        this.f83535e.setVisibility(0);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f83535e = (ProgressBar) view.findViewById(C8207R.id.pb_loading);
        this.f83536f = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_record_add);
        m90480r9();
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m90472j9(RecordAddFragment recordAddFragment, ResourceLog resourceLog, int i11) {
        recordAddFragment.getClass();
        if (resourceLog.getTopSign() == 0) {
            recordAddFragment.f83538h.m90640d(resourceLog);
        } else if (resourceLog.getTopSign() > 0) {
            recordAddFragment.f83538h.m90644h(resourceLog);
        }
    }

    /* renamed from: r9 */
    private void m90480r9() {
        m90482t9();
        this.f83538h.m90648l().observe(getViewLifecycleOwner(), this.f83540j);
        this.f83538h.m90653q().observe(getViewLifecycleOwner(), this.f83541k);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f83538h = (RecordManagerViewModel) new ViewModelProvider(getActivity()).get(RecordManagerViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_record_add, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C22300b.m88747c();
        super.onDestroyView();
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
