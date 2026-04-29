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
import com.chaoxing.mobile.notify.bean.TDataListLastId;
import com.chaoxing.mobile.notify.bean.TListLastId;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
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
import java.util.HashMap;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class DataListLoaderFragment2<T> extends BaseSearchFragment {

    /* renamed from: v */
    public static final int f36714v = 88;

    /* renamed from: w */
    public static int f36715w = 20;

    /* renamed from: i */
    public LoaderManager f36717i;

    /* renamed from: j */
    public TitleBarView f36718j;

    /* renamed from: k */
    public SwipeListView f36719k;

    /* renamed from: l */
    public View f36720l;

    /* renamed from: m */
    public View f36721m;

    /* renamed from: n */
    public NoDataTipView f36722n;

    /* renamed from: o */
    public int f36723o;

    /* renamed from: p */
    public BaseAdapter f36724p;

    /* renamed from: q */
    public View f36725q;

    /* renamed from: s */
    public FragmentActivity f36727s;

    /* renamed from: t */
    public String f36728t;

    /* renamed from: h */
    public List<T> f36716h = new ArrayList();

    /* renamed from: r */
    public Handler f36726r = new Handler();

    /* renamed from: u */
    public boolean f36729u = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment2$a */
    public class C10868a implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
                if (C26119y.m106919e0(DataListLoaderFragment2.this.getActivity())) {
                    return;
                }
                C8162a.m31301a(DataListLoaderFragment2.this.getActivity().getCurrentFocus());
            }
        }

        public C10868a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment2$b */
    public class C10869b implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C10869b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            DataListLoaderFragment2.this.mo41439v9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment2$c */
    public class C10870c implements PullToRefreshListView.InterfaceC26152c {
        public C10870c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            DataListLoaderFragment2.this.m41441z9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment2$d */
    public class ViewOnClickListenerC10871d implements View.OnClickListener {
        public ViewOnClickListenerC10871d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DataListLoaderFragment2.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment2$e */
    public class C10872e implements LoaderManager.LoaderCallbacks<Result> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment2$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                DataListLoaderFragment2.this.f36719k.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.common.DataListLoaderFragment2$e$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                DataListLoaderFragment2.this.mo41439v9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C10872e() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            List<T> list;
            DataListLoaderFragment2.this.f36717i.destroyLoader(88);
            DataListLoaderFragment2.this.f36720l.setVisibility(8);
            DataListLoaderFragment2.this.f36722n.setVisibility(8);
            DataListLoaderFragment2.this.f36719k.m107125i();
            DataListLoaderFragment2.this.mo34606y9(data);
            if (data.getStatus() != 1) {
                if (DataListLoaderFragment2.this.f36716h.isEmpty()) {
                    DataListLoaderFragment2.this.f36721m.setVisibility(0);
                    DataListLoaderFragment2.this.f36721m.setOnClickListener(new b());
                }
                String message = data.getMessage();
                if (C26117w.m106865q(message)) {
                    message = "加载失败";
                }
                C6518a.m23606k(DataListLoaderFragment2.this.f36727s, message).m23623s();
                return;
            }
            DataListLoaderFragment2.this.f36721m.setVisibility(8);
            if (DataListLoaderFragment2.this.f36716h.isEmpty()) {
                DataListLoaderFragment2 dataListLoaderFragment2 = DataListLoaderFragment2.this;
                dataListLoaderFragment2.f36724p = dataListLoaderFragment2.mo34600o9();
                DataListLoaderFragment2 dataListLoaderFragment22 = DataListLoaderFragment2.this;
                dataListLoaderFragment22.f36719k.setAdapter(dataListLoaderFragment22.f36724p);
            }
            TListLastId<T> data2 = ((TDataListLastId) data.getData()).getData();
            if (data2 != null) {
                DataListLoaderFragment2.this.f36723o = data2.getAllCount();
                DataListLoaderFragment2.this.f36728t = data2.getLastValue();
                list = data2.getList();
            } else {
                list = null;
            }
            if (list == null || list.size() < DataListLoaderFragment2.f36715w) {
                DataListLoaderFragment2 dataListLoaderFragment23 = DataListLoaderFragment2.this;
                dataListLoaderFragment23.f36729u = false;
                dataListLoaderFragment23.f36719k.setHasMoreData(false);
            } else {
                DataListLoaderFragment2 dataListLoaderFragment24 = DataListLoaderFragment2.this;
                dataListLoaderFragment24.f36729u = true;
                dataListLoaderFragment24.f36719k.setHasMoreData(true);
            }
            if (list != null) {
                DataListLoaderFragment2.this.f36716h.addAll(list);
            }
            if (DataListLoaderFragment2.this.f36716h.isEmpty()) {
                DataListLoaderFragment2.this.m41433B9(data.getMessage());
                DataListLoaderFragment2.this.f36722n.setVisibility(0);
                DataListLoaderFragment2.this.f36719k.setHasMoreData(false);
                DataListLoaderFragment2.this.f36719k.m107073x(false);
            } else {
                DataListLoaderFragment2.this.f36724p.notifyDataSetChanged();
                if (DataListLoaderFragment2.this.m41438u9()) {
                    DataListLoaderFragment2.this.f36726r.postDelayed(new a(), 10L);
                } else {
                    DataListLoaderFragment2.this.f36719k.m107075z(false, null);
                }
            }
            DataListLoaderFragment2.this.mo34604x9(list);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            return new DataLoader(DataListLoaderFragment2.this.getContext(), args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: o9 */
    public abstract BaseAdapter mo34600o9();

    /* renamed from: p9 */
    public abstract Class<T> mo34601p9();

    /* renamed from: r9 */
    public HashMap<String, String> mo34602r9() {
        return null;
    }

    /* renamed from: t9 */
    public abstract String mo34603t9(String lastId, int pageSize);

    /* renamed from: u9 */
    public boolean m41438u9() {
        return true;
    }

    /* renamed from: A9 */
    public static void m41431A9(int pageSize) {
        f36715w = pageSize;
    }

    /* renamed from: s9 */
    public static int m41432s9() {
        return f36715w;
    }

    /* renamed from: l9 */
    public void m41434l9() {
        View viewInflate = LayoutInflater.from(this.f36727s).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f36725q = viewInflate;
        if (this.f27010f != null) {
            this.f36718j.setVisibility(8);
        } else {
            this.f36719k.addHeaderView(viewInflate);
        }
    }

    /* renamed from: m9 */
    public void m41435m9(View view) {
        this.f36718j = (TitleBarView) C6783l.m24761k(view, C8207R.id.viewTitleBar);
        this.f36719k = (SwipeListView) C6783l.m24761k(view, C8207R.id.listView);
        this.f36720l = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f36721m = C6783l.m24761k(view, C8207R.id.viewReload);
        this.f36722n = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
    }

    /* renamed from: n9 */
    public void m41436n9() {
        ((SearchBar) this.f36725q.findViewById(C8207R.id.searchBar)).m87452b();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        this.f36727s.finish();
        return true;
    }

    /* renamed from: q9 */
    public int mo41437q9() {
        return C25727R.layout.fragment_data_list_loader;
    }

    /* renamed from: v9 */
    public void mo41439v9() {
        if (this.f27009e && C26117w.m106867s(this.f27011g)) {
            return;
        }
        if (this.f36724p.getCount() == 0) {
            this.f36721m.setVisibility(8);
            this.f36720l.setVisibility(0);
        }
        this.f36717i.destroyLoader(88);
        Bundle bundle = new Bundle();
        String strMo34603t9 = mo34603t9(this.f36728t, f36715w);
        HashMap<String, String> mapMo34602r9 = mo34602r9();
        if (mapMo34602r9 != null && !mapMo34602r9.isEmpty()) {
            bundle.putSerializable("fieldsMap", mapMo34602r9);
        }
        bundle.putString("apiUrl", strMo34603t9);
        this.f36717i.initLoader(88, bundle, new C10872e());
    }

    /* renamed from: z9 */
    public void m41441z9() {
        this.f36716h = new ArrayList();
        this.f36728t = null;
        mo41439v9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        m41441z9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36719k.setOnScrollListener(new C10868a());
        this.f36722n.m41461a();
        this.f36722n.setTipText(getString(C8207R.string.has_no_data));
        this.f36719k.mo107119c();
        this.f36724p = mo34600o9();
        this.f36719k.setLoadNextPageListener(new C10869b());
        this.f36719k.setOnRefreshListener(new C10870c());
        this.f36718j.f36796a.setVisibility(0);
        this.f36718j.f36796a.setOnClickListener(new ViewOnClickListenerC10871d());
        mo41439v9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f36727s = getActivity();
        this.f36717i = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(mo41437q9(), (ViewGroup) null);
        m41435m9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        SwipeListView swipeListView = this.f36719k;
        if (swipeListView != null) {
            swipeListView.m107220N();
            BaseAdapter baseAdapter = this.f36724p;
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

    /* renamed from: x9 */
    public void mo34604x9(List<T> list) {
        mo41440w9();
    }

    /* renamed from: y9 */
    public void mo34606y9(Result result) {
        Context applicationContext = getContext().getApplicationContext();
        try {
            TDataListLastId tDataListLastId = (TDataListLastId) C41243d.m166798a().m107936s(result.getRawData(), DataParser.type(TDataListLastId.class, mo34601p9()));
            if (tDataListLastId != null) {
                result.setStatus(tDataListLastId.getResult());
                result.setData(tDataListLastId);
                result.setMessage(tDataListLastId.getMsg());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }

    /* renamed from: B9 */
    public void m41433B9(String msg) {
    }

    /* renamed from: w9 */
    public void mo41440w9() {
    }
}
