package com.chaoxing.mobile.study.home.record;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage.view.HomePageFloatButton;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.record.RecordManagerFragment;
import com.chaoxing.mobile.study.home.record.adapter.RecordItemTouchHelperCallback;
import com.chaoxing.mobile.study.home.record.adapter.RecordManagerAdapter;
import com.chaoxing.mobile.study.home.record.viewmodel.RecordManagerViewModel;
import com.chaoxing.mobile.study.record.p255ui.RecordViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordManagerFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public RecordManagerViewModel f83564e;

    /* renamed from: f */
    public HomePageFloatButton f83565f;

    /* renamed from: g */
    public SwipeRecyclerView f83566g;

    /* renamed from: h */
    public RecordManagerAdapter f83567h;

    /* renamed from: i */
    public RelativeLayout f83568i;

    /* renamed from: j */
    public LinearLayoutManager f83569j;

    /* renamed from: k */
    public LoadMoreFooter f83570k;

    /* renamed from: l */
    public ItemTouchHelper f83571l;

    /* renamed from: m */
    public View f83572m;

    /* renamed from: n */
    public final Observer<List<ResourceLog>> f83573n = new C22619a();

    /* renamed from: o */
    public final InterfaceC37621c f83574o = new C22620b();

    /* renamed from: p */
    public final RecordManagerAdapter.InterfaceC22630c f83575p = new C22621c();

    /* renamed from: q */
    public final RecordManagerAdapter.InterfaceC22629b f83576q = new C22622d();

    /* renamed from: r */
    public final RecyclerView.OnScrollListener f83577r = new C22623e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordManagerFragment$a */
    public class C22619a implements Observer<List<ResourceLog>> {
        public C22619a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ResourceLog> recordList) {
            RecordManagerFragment.this.f83566g.m131417o(false, false);
            RecordManagerFragment.this.f83570k.mo31685g(false, false);
            RecordManagerFragment.this.m90501A9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordManagerFragment$b */
    public class C22620b implements InterfaceC37621c {
        public C22620b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            C22300b.m88748d().m88758l(RecordManagerFragment.this.getActivity(), RecordManagerFragment.this, RecordManagerFragment.this.f83567h.m90555q(adapterPosition));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordManagerFragment$c */
    public class C22621c implements RecordManagerAdapter.InterfaceC22630c {
        public C22621c() {
        }

        /* renamed from: c */
        public static /* synthetic */ void m90525c(C22621c c22621c, Boolean bool) {
            if (bool == Boolean.TRUE) {
                RecordManagerFragment.this.m90501A9();
            } else {
                c22621c.getClass();
            }
        }

        @Override // com.chaoxing.mobile.study.home.record.adapter.RecordManagerAdapter.InterfaceC22630c
        /* renamed from: b */
        public void mo90527b(ResourceLog record) {
            if (record == null || !C22300b.m88749e(record)) {
                return;
            }
            if (RecordManagerFragment.this.f83564e.m90655s().mode == 2) {
                RecordManagerFragment.this.m90522E9(record);
            } else {
                RecordManagerFragment.this.f83564e.m90644h(record);
            }
        }

        @Override // com.chaoxing.mobile.study.home.record.adapter.RecordManagerAdapter.InterfaceC22630c
        /* renamed from: a */
        public void mo90526a(ResourceLog record) {
            if (record.isSynced()) {
                int i11 = 2;
                if (record.getTopSign() != 1) {
                    if (record.getTopSign() == 2) {
                        i11 = 1;
                    } else {
                        i11 = 0;
                    }
                }
                if (i11 > 0) {
                    RecordManagerFragment.this.f83564e.m90639C(record, i11).observe(RecordManagerFragment.this, new Observer() { // from class: eo.s
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            RecordManagerFragment.C22621c.m90525c(this.f126702a, (Boolean) obj);
                        }
                    });
                    RecordManagerFragment.this.f83564e.m90637A(record, i11).observe(RecordManagerFragment.this, new EmptyObserver());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordManagerFragment$d */
    public class C22622d implements RecordManagerAdapter.InterfaceC22629b {
        public C22622d() {
        }

        @Override // com.chaoxing.mobile.study.home.record.adapter.RecordManagerAdapter.InterfaceC22629b
        /* renamed from: a */
        public void mo90528a(RecordViewHolder holder) {
            if (RecordManagerFragment.this.f83571l != null) {
                RecordManagerFragment.this.f83571l.startDrag(holder);
            }
        }

        @Override // com.chaoxing.mobile.study.home.record.adapter.RecordManagerAdapter.InterfaceC22629b
        /* renamed from: i */
        public void mo90529i() {
            RecordManagerFragment.this.f83564e.f83647i = true;
            RecordManagerFragment.this.f83564e.m90645i().postValue(Boolean.TRUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.RecordManagerFragment$e */
    public class C22623e extends RecyclerView.OnScrollListener {
        public C22623e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            RecordManagerFragment.this.m90503C9();
            RecordManagerFragment.this.m90502B9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m90501A9() {
        int iM90657v = this.f83564e.m90657v();
        this.f83572m.setVisibility(iM90657v > 1 ? 0 : 8);
        this.f83567h.m90558u(iM90657v);
        this.f83567h.notifyDataSetChanged();
        m90502B9();
        m90505F9(this.f83564e.m90647k().isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m90502B9() {
        if (this.f83570k.m31680b() || this.f83566g.getAdapter() == null) {
            return;
        }
        int iFindLastVisibleItemPosition = this.f83569j.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = this.f83569j.findFirstVisibleItemPosition();
        if (this.f83572m.getVisibility() == 8) {
            iFindFirstVisibleItemPosition--;
        }
        if (this.f83566g.getAdapter().getItemCount() - this.f83566g.getFooterCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1) {
            this.f83570k.m31681c();
        } else {
            this.f83570k.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m90503C9() {
        int iFindFirstVisibleItemPosition = this.f83569j.findFirstVisibleItemPosition();
        View viewFindViewByPosition = this.f83569j.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition != null) {
            int height = (iFindFirstVisibleItemPosition * viewFindViewByPosition.getHeight()) - viewFindViewByPosition.getTop();
            if (height >= this.f83564e.m90656u()) {
                this.f83565f.m88800c();
            } else if (height == 0) {
                this.f83565f.m88799a();
            }
        }
    }

    /* renamed from: F9 */
    private void m90505F9(boolean isShow) {
        this.f83568i.setVisibility(isShow ? 0 : 8);
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m90508l9(RecordManagerFragment recordManagerFragment, ResourceLog resourceLog, Boolean bool) {
        if (bool == Boolean.TRUE) {
            recordManagerFragment.f83564e.m90644h(resourceLog);
        } else {
            recordManagerFragment.getClass();
        }
    }

    /* renamed from: v9 */
    private void m90518v9() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f83570k = loadMoreFooter;
        loadMoreFooter.setContentColor(Color.parseColor("#FFFFFFFF"));
        this.f83566g.m131409b(this.f83570k);
        this.f83566g.setLoadMoreView(this.f83570k);
        this.f83566g.setAutoLoadMore(true);
    }

    /* renamed from: z9 */
    public static RecordManagerFragment m90521z9() {
        return new RecordManagerFragment();
    }

    /* renamed from: E9 */
    public final void m90522E9(final ResourceLog record) {
        DialogC8106g dialogC8106g = new DialogC8106g(getContext());
        dialogC8106g.m31017B("将该应用从常用移除？");
        dialogC8106g.m31028M("移除", new DialogInterface.OnClickListener() { // from class: eo.q
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                this.f126700a.m90523x9(record);
            }
        });
        dialogC8106g.m31023H(getString(C8207R.string.validate_listview_Cancel), new DialogInterface.OnClickListener() { // from class: eo.r
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                RecordManagerFragment.m90507k9(dialogInterface, i11);
            }
        });
        dialogC8106g.setCancelable(false);
        dialogC8106g.show();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f83568i = (RelativeLayout) view.findViewById(C8207R.id.view_empty);
        this.f83565f = (HomePageFloatButton) view.findViewById(C8207R.id.iv_to_top);
        this.f83566g = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_record);
        this.f83565f.setOnClickListener(this);
        this.f83566g.addOnScrollListener(this.f83577r);
        m90520y9();
    }

    /* renamed from: D9 */
    private void m90504D9() {
        m90519w9();
        m90518v9();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        this.f83569j = linearLayoutManager;
        this.f83566g.setLayoutManager(linearLayoutManager);
        this.f83566g.setOnItemClickListener(this.f83574o);
        RecordManagerAdapter recordManagerAdapter = new RecordManagerAdapter(this.f83564e.m90647k());
        this.f83567h = recordManagerAdapter;
        recordManagerAdapter.m90556r(this.f83575p);
        this.f83567h.m90557s(this.f83576q);
        this.f83566g.setAdapter(this.f83567h);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new RecordItemTouchHelperCallback(this.f83567h, 1));
        this.f83571l = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.f83566g);
    }

    /* renamed from: w9 */
    private void m90519w9() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.item_record_manager_divider, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_divider_left);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tv_divider_center);
        this.f83572m = viewInflate.findViewById(C8207R.id.rl_header);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        int i11 = this.f83564e.m90655s().mode;
        if (i11 != 2 && i11 != 3) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
        } else {
            textView.setVisibility(8);
            textView2.setVisibility(0);
        }
        this.f83566g.m131410c(viewInflate);
    }

    /* renamed from: y9 */
    private void m90520y9() {
        m90504D9();
        this.f83564e.m90648l().observe(getViewLifecycleOwner(), this.f83573n);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.iv_to_top) {
            this.f83566g.smoothScrollToPosition(0);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f83564e = (RecordManagerViewModel) new ViewModelProvider(getActivity()).get(RecordManagerViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_record_manager, container, false);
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

    /* renamed from: x9 */
    public final void m90523x9(final ResourceLog record) {
        int topSign = record.getTopSign();
        this.f83564e.m90642f(record).observe(this, new Observer() { // from class: eo.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecordManagerFragment.m90508l9(this.f126698a, record, (Boolean) obj);
            }
        });
        if (topSign > 0) {
            this.f83564e.m90643g(record).observe(this, new EmptyObserver());
        }
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m90507k9(DialogInterface dialogInterface, int i11) {
    }
}
