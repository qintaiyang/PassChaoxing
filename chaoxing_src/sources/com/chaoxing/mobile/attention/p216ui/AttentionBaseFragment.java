package com.chaoxing.mobile.attention.p216ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttentionBaseFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public Activity f27650e;

    /* renamed from: f */
    public PullToRefreshAndLoadListView f27651f;

    /* renamed from: g */
    public LoaderManager f27652g;

    /* renamed from: h */
    public View f27653h;

    /* renamed from: i */
    public View f27654i;

    /* renamed from: j */
    public View f27655j;

    /* renamed from: k */
    public boolean f27656k = false;

    /* renamed from: l */
    public TextView f27657l;

    /* renamed from: m */
    public Button f27658m;

    /* renamed from: n */
    public View f27659n;

    /* renamed from: o */
    public ListFooter f27660o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.AttentionBaseFragment$a */
    public class C8481a implements AbsListView.OnScrollListener {
        public C8481a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (AttentionBaseFragment.this.f27660o.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    AttentionBaseFragment.this.f27660o.setLoadEnable(false);
                } else {
                    AttentionBaseFragment.this.f27660o.setLoadEnable(true);
                    AttentionBaseFragment.this.f27660o.m107019e();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && AttentionBaseFragment.this.f27651f.getLastVisiblePosition() == AttentionBaseFragment.this.f27651f.getCount() - 1) {
                AttentionBaseFragment.this.f27660o.m107024j();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.AttentionBaseFragment$b */
    public class C8482b implements ListFooter.InterfaceC26135b {
        public C8482b() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            AttentionBaseFragment.this.mo32125l9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.ui.AttentionBaseFragment$c */
    public class C8483c implements PullToRefreshListView.InterfaceC26152c {
        public C8483c() {
        }

        public /* synthetic */ C8483c(AttentionBaseFragment attentionBaseFragment, C8481a c8481a) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            AttentionBaseFragment attentionBaseFragment = AttentionBaseFragment.this;
            attentionBaseFragment.f27656k = true;
            attentionBaseFragment.mo32125l9();
        }
    }

    private void initView(View view) {
        PullToRefreshAndLoadListView pullToRefreshAndLoadListView = (PullToRefreshAndLoadListView) view.findViewById(C8207R.id.lvSharedData);
        this.f27651f = pullToRefreshAndLoadListView;
        pullToRefreshAndLoadListView.mo107119c();
        this.f27653h = view.findViewById(C8207R.id.viewLoading);
        this.f27654i = view.findViewById(C8207R.id.viewReload);
        this.f27655j = view.findViewById(C8207R.id.rl_no_list_tip);
        this.f27657l = (TextView) view.findViewById(C8207R.id.tvTitle);
        view.findViewById(C8207R.id.llRight).setVisibility(8);
        this.f27658m = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f27659n = view.findViewById(C8207R.id.viewTitleBar);
        this.f27658m.setVisibility(0);
        this.f27651f.m107073x(false);
        this.f27651f.setOnRefreshListener(new C8483c(this, null));
        this.f27651f.setOnScrollListener(new C8481a());
        ListFooter listFooter = new ListFooter(getActivity());
        this.f27660o = listFooter;
        listFooter.setOnLoadMoreListener(new C8482b());
        this.f27660o.setLoadEnable(false);
        this.f27651f.addFooterView(this.f27660o);
        this.f27654i.setOnClickListener(this);
        this.f27658m.setOnClickListener(this);
        mo32124k9(view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f27650e = activity;
        this.f27652g = getLoaderManager();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f27654i) {
            mo32125l9();
        } else if (v11 == this.f27658m) {
            this.f27650e.finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_attentionbase_list, (ViewGroup) null);
        initView(viewInflate);
        mo32123j9();
        this.f27660o.setLoadEnable(true);
        mo32125l9();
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

    /* renamed from: k9 */
    public void mo32124k9(View view) {
    }

    /* renamed from: j9 */
    public void mo32123j9() {
    }

    /* renamed from: l9 */
    public void mo32125l9() {
    }
}
