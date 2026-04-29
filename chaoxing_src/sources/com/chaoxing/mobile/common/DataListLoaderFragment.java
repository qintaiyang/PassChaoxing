package com.chaoxing.mobile.common;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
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
public abstract class DataListLoaderFragment<T> extends BaseSearchFragment {

    /* renamed from: u */
    public static final int f36694u = 88;

    /* renamed from: v */
    public static final int f36695v = 20;

    /* renamed from: i */
    public LoaderManager f36697i;

    /* renamed from: j */
    public TitleBarView f36698j;

    /* renamed from: k */
    public SwipeListView f36699k;

    /* renamed from: l */
    public View f36700l;

    /* renamed from: m */
    public View f36701m;

    /* renamed from: n */
    public NoDataTipView f36702n;

    /* renamed from: o */
    public int f36703o;

    /* renamed from: p */
    public BaseAdapter f36704p;

    /* renamed from: q */
    public View f36705q;

    /* renamed from: s */
    public FragmentActivity f36707s;

    /* renamed from: t */
    public String f36708t;

    /* renamed from: h */
    public List<T> f36696h = new ArrayList();

    /* renamed from: r */
    public Handler f36706r = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment$a */
    public class C10864a implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C10864a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            DataListLoaderFragment.this.m41425u9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment$b */
    public class C10865b implements PullToRefreshListView.InterfaceC26152c {
        public C10865b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            DataListLoaderFragment.this.m41427w9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment$c */
    public class ViewOnClickListenerC10866c implements View.OnClickListener {
        public ViewOnClickListenerC10866c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DataListLoaderFragment.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment$d */
    public class C10867d implements LoaderManager.LoaderCallbacks<TDataList<T>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DataListLoaderFragment.this.f36699k.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment$d$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                DataListLoaderFragment.this.m41425u9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C10867d() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<T>> loader, TDataList<T> data) {
            DataListLoaderFragment.this.f36697i.destroyLoader(88);
            DataListLoaderFragment.this.f36700l.setVisibility(8);
            DataListLoaderFragment.this.f36702n.setVisibility(8);
            DataListLoaderFragment.this.f36699k.m107125i();
            if (data.getResult() != 1) {
                if (DataListLoaderFragment.this.f36696h.isEmpty()) {
                    DataListLoaderFragment.this.f36701m.setVisibility(0);
                    DataListLoaderFragment.this.f36701m.setOnClickListener(new b());
                }
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(DataListLoaderFragment.this.f36707s, errorMsg).m23623s();
                return;
            }
            DataListLoaderFragment.this.f36701m.setVisibility(8);
            if (DataListLoaderFragment.this.f36696h.isEmpty()) {
                DataListLoaderFragment.this.f36703o = data.getData().getAllCount();
                DataListLoaderFragment dataListLoaderFragment = DataListLoaderFragment.this;
                dataListLoaderFragment.f36704p = dataListLoaderFragment.mo41420p9();
                DataListLoaderFragment dataListLoaderFragment2 = DataListLoaderFragment.this;
                dataListLoaderFragment2.f36699k.setAdapter(dataListLoaderFragment2.f36704p);
            }
            DataListLoaderFragment.this.m41417m9(data.getData().getList());
            if (DataListLoaderFragment.this.f36696h.isEmpty()) {
                DataListLoaderFragment.this.m41429y9(data.getMsg());
                DataListLoaderFragment.this.f36702n.setVisibility(0);
                C6518a.m23606k(DataListLoaderFragment.this.getActivity(), DataListLoaderFragment.this.f36708t).m23623s();
                DataListLoaderFragment.this.f36699k.setHasMoreData(false);
                DataListLoaderFragment.this.f36699k.m107073x(false);
            } else {
                DataListLoaderFragment.this.f36704p.notifyDataSetChanged();
                int size = DataListLoaderFragment.this.f36696h.size();
                DataListLoaderFragment dataListLoaderFragment3 = DataListLoaderFragment.this;
                if (size >= dataListLoaderFragment3.f36703o) {
                    dataListLoaderFragment3.f36699k.setHasMoreData(false);
                } else {
                    dataListLoaderFragment3.f36699k.setHasMoreData(true);
                }
                if (DataListLoaderFragment.this.m41424t9()) {
                    DataListLoaderFragment.this.f36706r.postDelayed(new a(), 10L);
                } else {
                    DataListLoaderFragment.this.f36699k.m107075z(false, null);
                }
            }
            DataListLoaderFragment.this.mo41426v9();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<T>> onCreateLoader(int id2, Bundle args) {
            DataListLoaderFragment dataListLoaderFragment = DataListLoaderFragment.this;
            return new DataListLoader(dataListLoaderFragment.f36707s, args, dataListLoaderFragment.mo41421q9(), false);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<T>> loader) {
        }
    }

    /* renamed from: p9 */
    public abstract BaseAdapter mo41420p9();

    /* renamed from: q9 */
    public abstract Class<T> mo41421q9();

    /* renamed from: s9 */
    public abstract String mo41423s9(int pageNo, int pageSize);

    /* renamed from: t9 */
    public boolean m41424t9() {
        return true;
    }

    /* renamed from: m9 */
    public void m41417m9(List<T> list) {
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            if (this.f36696h.contains(list.get(size))) {
                list.remove(size);
            }
        }
        this.f36696h.addAll(list);
    }

    /* renamed from: n9 */
    public void m41418n9() {
        View viewInflate = LayoutInflater.from(this.f36707s).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f36705q = viewInflate;
        if (this.f27010f != null) {
            this.f36698j.setVisibility(8);
        } else {
            this.f36699k.addHeaderView(viewInflate);
        }
    }

    /* renamed from: o9 */
    public void m41419o9(View view) {
        this.f36698j = (TitleBarView) C6783l.m24761k(view, C8207R.id.viewTitleBar);
        this.f36699k = (SwipeListView) C6783l.m24761k(view, C8207R.id.listView);
        this.f36700l = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f36701m = C6783l.m24761k(view, C8207R.id.viewReload);
        this.f36702n = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
        this.f36708t = getString(C8207R.string.groupinfo_noresult_message);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        this.f36707s.finish();
        return true;
    }

    /* renamed from: r9 */
    public int m41422r9() {
        return C25727R.layout.fragment_data_list_loader;
    }

    /* renamed from: u9 */
    public void m41425u9() {
        if (this.f36704p.getCount() == 0) {
            this.f36701m.setVisibility(8);
            this.f36700l.setVisibility(0);
        }
        this.f36697i.destroyLoader(88);
        int size = this.f36696h.size() / 20;
        int i11 = size + 1;
        if (this.f36696h.size() % 20 > 0) {
            i11 = size + 2;
        }
        String strMo41423s9 = mo41423s9(i11, 20);
        Bundle bundle = new Bundle();
        bundle.putString("url", strMo41423s9);
        this.f36697i.initLoader(88, bundle, new C10867d());
    }

    /* renamed from: w9 */
    public void m41427w9() {
        this.f36696h = new ArrayList();
        m41425u9();
    }

    /* renamed from: x9 */
    public void m41428x9(String notice_msg) {
        this.f36708t = notice_msg;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        m41427w9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36702n.m41461a();
        this.f36702n.setTipText(getString(C8207R.string.has_no_data));
        this.f36699k.mo107119c();
        this.f36704p = mo41420p9();
        this.f36699k.setLoadNextPageListener(new C10864a());
        this.f36699k.setOnRefreshListener(new C10865b());
        this.f36698j.f36796a.setVisibility(0);
        this.f36698j.f36796a.setOnClickListener(new ViewOnClickListenerC10866c());
        m41425u9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f36707s = getActivity();
        this.f36697i = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(m41422r9(), (ViewGroup) null);
        m41419o9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        SwipeListView swipeListView = this.f36699k;
        if (swipeListView != null) {
            swipeListView.m107220N();
            BaseAdapter baseAdapter = this.f36704p;
            if (baseAdapter != null) {
                baseAdapter.notifyDataSetChanged();
            }
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: y9 */
    public void m41429y9(String msg) {
    }

    /* renamed from: v9 */
    public void mo41426v9() {
    }
}
