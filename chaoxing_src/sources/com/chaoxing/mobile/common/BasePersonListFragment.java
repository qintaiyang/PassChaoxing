package com.chaoxing.mobile.common;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.OffsetData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class BasePersonListFragment<T> extends BaseSearchFragment {

    /* renamed from: A */
    public static final int f36663A = 88;

    /* renamed from: B */
    public static final int f36664B = 20;

    /* renamed from: i */
    public LoaderManager f36666i;

    /* renamed from: j */
    public TitleBarView f36667j;

    /* renamed from: k */
    public SwipeListView f36668k;

    /* renamed from: l */
    public View f36669l;

    /* renamed from: m */
    public View f36670m;

    /* renamed from: n */
    public NoDataTipView f36671n;

    /* renamed from: o */
    public int f36672o;

    /* renamed from: p */
    public String f36673p;

    /* renamed from: q */
    public BaseAdapter f36674q;

    /* renamed from: r */
    public View f36675r;

    /* renamed from: t */
    public FragmentActivity f36677t;

    /* renamed from: u */
    public String f36678u;

    /* renamed from: v */
    public int f36679v;

    /* renamed from: w */
    public String f36680w;

    /* renamed from: h */
    public List<T> f36665h = new ArrayList();

    /* renamed from: s */
    public Handler f36676s = new Handler();

    /* renamed from: x */
    public int f36681x = 1;

    /* renamed from: y */
    public LoaderManager.LoaderCallbacks f36682y = new C10861e();

    /* renamed from: z */
    public DataLoader.OnCompleteListener f36683z = new C10862f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.BasePersonListFragment$a */
    public class C10857a implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
                if (C26119y.m106919e0(BasePersonListFragment.this.getActivity())) {
                    return;
                }
                C8162a.m31301a(BasePersonListFragment.this.getActivity().getCurrentFocus());
            }
        }

        public C10857a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.BasePersonListFragment$b */
    public class C10858b implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C10858b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(BasePersonListFragment.this.getActivity())) {
                return;
            }
            BasePersonListFragment.this.m41411x9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.BasePersonListFragment$c */
    public class C10859c implements PullToRefreshListView.InterfaceC26152c {
        public C10859c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            BasePersonListFragment.this.m41413z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.BasePersonListFragment$d */
    public class ViewOnClickListenerC10860d implements View.OnClickListener {
        public ViewOnClickListenerC10860d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BasePersonListFragment.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.BasePersonListFragment$e */
    public class C10861e implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.common.BasePersonListFragment$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                BasePersonListFragment.this.f36668k.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.common.BasePersonListFragment$e$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                BasePersonListFragment.this.m41411x9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.common.BasePersonListFragment$e$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                BasePersonListFragment.this.f36668k.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C10861e() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            if (C26117w.m106867s(BasePersonListFragment.this.f36678u)) {
                BasePersonListFragment.this.f36665h.clear();
            }
            BasePersonListFragment.this.f36666i.destroyLoader(loader.getId());
            BasePersonListFragment.this.f36669l.setVisibility(8);
            BasePersonListFragment.this.f36671n.setVisibility(8);
            BasePersonListFragment.this.f36668k.m107125i();
            if (result.getStatus() != 1) {
                if (BasePersonListFragment.this.f36665h.isEmpty()) {
                    BasePersonListFragment.this.f36670m.setVisibility(0);
                    BasePersonListFragment.this.f36670m.setOnClickListener(new b());
                }
                if (result.getErrorCode() == -1) {
                    BasePersonListFragment.this.f36668k.setHasMoreData(false);
                    if (BasePersonListFragment.this.m41410w9()) {
                        BasePersonListFragment.this.f36676s.postDelayed(new c(), 10L);
                    } else {
                        BasePersonListFragment.this.f36668k.m107075z(false, null);
                    }
                }
                String message = result.getMessage();
                if (C26117w.m106865q(message)) {
                    message = "加载失败";
                }
                C6518a.m23606k(BasePersonListFragment.this.f36677t, message).m23623s();
                return;
            }
            OffsetData offsetData = (OffsetData) result.getData();
            BasePersonListFragment.this.f36670m.setVisibility(8);
            BasePersonListFragment.this.f36672o = offsetData.getAllCount();
            BasePersonListFragment.this.f36673p = offsetData.getS_allCount();
            BasePersonListFragment.this.f36678u = offsetData.getLastValue();
            BasePersonListFragment.this.f36679v = offsetData.getLastPage();
            BasePersonListFragment.this.f36665h.addAll(offsetData.getList());
            if (BasePersonListFragment.this.f36665h.isEmpty()) {
                BasePersonListFragment.this.m41402A9(result.getMessage());
                BasePersonListFragment.this.f36671n.setVisibility(0);
                C6518a.m23606k(BasePersonListFragment.this.getActivity(), BasePersonListFragment.this.getString(C8207R.string.groupinfo_noresult_message)).m23623s();
                BasePersonListFragment.this.f36668k.setHasMoreData(false);
                BasePersonListFragment.this.f36668k.m107073x(false);
            } else {
                BasePersonListFragment.this.f36674q.notifyDataSetChanged();
                if (BasePersonListFragment.this.f36679v == 1) {
                    BasePersonListFragment.this.f36668k.setHasMoreData(false);
                } else {
                    BasePersonListFragment.this.f36668k.setHasMoreData(true);
                }
                if (BasePersonListFragment.this.m41410w9()) {
                    BasePersonListFragment.this.f36676s.postDelayed(new a(), 10L);
                } else {
                    BasePersonListFragment.this.f36668k.m107075z(false, null);
                }
            }
            BasePersonListFragment.m41401o9(BasePersonListFragment.this);
            BasePersonListFragment basePersonListFragment = BasePersonListFragment.this;
            basePersonListFragment.mo41412y9(basePersonListFragment.f36672o);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(BasePersonListFragment.this.f36677t, args);
            dataLoader.setOnCompleteListener(BasePersonListFragment.this.f36683z);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.BasePersonListFragment$f */
    public class C10862f implements DataLoader.OnCompleteListener {
        public C10862f() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            DataParser.parseOffsetList(applicationContext, result, BasePersonListFragment.this.mo41407t9());
        }
    }

    /* renamed from: s9 */
    public abstract BaseAdapter mo41406s9();

    /* renamed from: t9 */
    public abstract Class<T> mo41407t9();

    /* renamed from: v9 */
    public abstract String mo41409v9(String lastValue, int pageSize, int page);

    /* renamed from: w9 */
    public boolean m41410w9() {
        return true;
    }

    /* renamed from: o9 */
    public static /* synthetic */ int m41401o9(BasePersonListFragment basePersonListFragment) {
        int i11 = basePersonListFragment.f36681x;
        basePersonListFragment.f36681x = i11 + 1;
        return i11;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        this.f36677t.finish();
        return true;
    }

    /* renamed from: p9 */
    public void m41403p9(List<T> list) {
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            if (this.f36665h.contains(list.get(size))) {
                list.remove(size);
            }
        }
        this.f36665h.addAll(list);
    }

    /* renamed from: q9 */
    public void m41404q9() {
        View viewInflate = LayoutInflater.from(this.f36677t).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f36675r = viewInflate;
        if (this.f27010f != null) {
            this.f36667j.setVisibility(8);
        } else {
            this.f36668k.addHeaderView(viewInflate);
        }
    }

    /* renamed from: r9 */
    public void m41405r9(View view) {
        this.f36667j = (TitleBarView) C6783l.m24761k(view, C8207R.id.viewTitleBar);
        this.f36668k = (SwipeListView) C6783l.m24761k(view, C8207R.id.listView);
        this.f36669l = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f36670m = C6783l.m24761k(view, C8207R.id.viewReload);
        this.f36671n = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
    }

    /* renamed from: u9 */
    public int m41408u9() {
        return C25727R.layout.fragment_data_list_loader;
    }

    /* renamed from: x9 */
    public void m41411x9() {
        this.f36666i.destroyLoader(88);
        this.f36670m.setVisibility(8);
        this.f36669l.setVisibility(0);
        String strMo41409v9 = mo41409v9(this.f36678u, 20, this.f36681x);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strMo41409v9);
        this.f36666i.initLoader(88, bundle, this.f36682y);
    }

    /* renamed from: z9 */
    public void m41413z9() {
        this.f36678u = "";
        this.f36681x = 1;
        m41411x9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        m41413z9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36671n.m41461a();
        this.f36671n.setTipText(getString(C8207R.string.has_no_data));
        this.f36668k.mo107119c();
        BaseAdapter baseAdapterMo41406s9 = mo41406s9();
        this.f36674q = baseAdapterMo41406s9;
        this.f36668k.setAdapter(baseAdapterMo41406s9);
        this.f36668k.setOnScrollListener(new C10857a());
        this.f36668k.setLoadNextPageListener(new C10858b());
        this.f36668k.setOnRefreshListener(new C10859c());
        this.f36667j.f36796a.setVisibility(0);
        this.f36667j.f36796a.setOnClickListener(new ViewOnClickListenerC10860d());
        m41411x9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f36677t = getActivity();
        this.f36666i = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(m41408u9(), (ViewGroup) null);
        m41405r9(viewInflate);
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

    /* renamed from: A9 */
    public void m41402A9(String msg) {
    }

    /* renamed from: y9 */
    public void mo41412y9(int allPerson) {
    }
}
