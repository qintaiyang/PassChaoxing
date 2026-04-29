package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.C21561a;
import com.chaoxing.mobile.resource.p246ui.C21584x;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SearchHisSubscripeFragment extends BaseFragment implements AdapterView.OnItemClickListener {

    /* renamed from: e */
    public SwipeListView f79164e;

    /* renamed from: f */
    public TextView f79165f;

    /* renamed from: g */
    public View f79166g;

    /* renamed from: h */
    public Activity f79167h;

    /* renamed from: j */
    public List<Resource> f79169j;

    /* renamed from: k */
    public List<Resource> f79170k;

    /* renamed from: l */
    public C21580t f79171l;

    /* renamed from: n */
    public C21584x f79173n;

    /* renamed from: o */
    public String f79174o;

    /* renamed from: p */
    public boolean f79175p;

    /* renamed from: i */
    public Handler f79168i = new Handler();

    /* renamed from: m */
    public C21234p f79172m = new C21234p();

    /* renamed from: q */
    public C21584x.b0 f79176q = new C21535d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchHisSubscripeFragment$a */
    public class C21532a implements C21584x.i0 {
        public C21532a() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.i0
        /* renamed from: a */
        public boolean mo84455a() {
            if (SearchHisSubscripeFragment.this.getArguments() == null) {
                return false;
            }
            return AccountManager.m97946E().m97969F().getUid().equals(SearchHisSubscripeFragment.this.getArguments().getString("uid"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchHisSubscripeFragment$b */
    public class C21533b implements C21561a.b {

        /* renamed from: a */
        public final /* synthetic */ Resource f79178a;

        public C21533b(final Resource val$resource) {
            this.f79178a = val$resource;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21561a.b
        /* renamed from: a */
        public void mo84451a(boolean isHasRights) {
            SearchHisSubscripeFragment.this.f79166g.setVisibility(8);
            if (isHasRights) {
                SearchHisSubscripeFragment.this.f79172m.m83857i(SearchHisSubscripeFragment.this.getContext(), SearchHisSubscripeFragment.this, this.f79178a);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21561a.b
        /* renamed from: b */
        public void mo84452b() {
            SearchHisSubscripeFragment.this.f79166g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchHisSubscripeFragment$c */
    public class RunnableC21534c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.SearchHisSubscripeFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultList;

            public a(final List val$resultList) {
                this.val$resultList = val$resultList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SearchHisSubscripeFragment.this.f79170k.clear();
                SearchHisSubscripeFragment.this.f79170k.addAll(this.val$resultList);
                SearchHisSubscripeFragment.this.f79173n.notifyDataSetChanged();
                if (SearchHisSubscripeFragment.this.f79170k.isEmpty()) {
                    SearchHisSubscripeFragment.this.f79165f.setVisibility(0);
                } else {
                    SearchHisSubscripeFragment.this.f79165f.setVisibility(8);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21534c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x00e2  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String resTitle;
            String creator;
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = SearchHisSubscripeFragment.this.f79174o;
            ArrayList arrayList = new ArrayList();
            for (Resource resource : SearchHisSubscripeFragment.this.f79169j) {
                if (!C26117w.m106852d(str, SearchHisSubscripeFragment.this.f79174o)) {
                    arrayList.clear();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Object objM82675A = ResourceClassBridge.m82675A(resource);
                if (objM82675A instanceof AppInfo) {
                    resTitle = ((AppInfo) objM82675A).getName();
                } else if (objM82675A instanceof Course) {
                    resTitle = ((Course) objM82675A).name;
                } else if (objM82675A instanceof Clazz) {
                    resTitle = ((Clazz) objM82675A).course.name;
                } else if (objM82675A instanceof RssChannelInfo) {
                    resTitle = ((RssChannelInfo) objM82675A).getChannel();
                } else if (objM82675A instanceof ResVideo) {
                    resTitle = ((ResVideo) objM82675A).getTitle();
                } else if (!(objM82675A instanceof ResWeb)) {
                    resTitle = "";
                } else {
                    resTitle = ((ResWeb) objM82675A).getResTitle();
                }
                if (resource.getCataid().equals("100000001")) {
                    creator = ((AppInfo) objM82675A).getAuthor();
                } else if (resource.getCataid().equals("100000002")) {
                    if (objM82675A instanceof Course) {
                        creator = ((Course) objM82675A).teacherfactor;
                    } else if (!(objM82675A instanceof Clazz)) {
                        creator = "";
                    } else {
                        creator = ((Clazz) objM82675A).course.teacherfactor;
                    }
                } else if (resource.getCataid().equals("100000011")) {
                    creator = ((RssChannelInfo) objM82675A).getVideoOwner();
                } else if (resource.getCataid().equals("100000016")) {
                    creator = ((ResVideo) objM82675A).getCreator();
                }
                StringBuilder sb2 = new StringBuilder("");
                if (!C26117w.m106865q(resTitle)) {
                    sb2.append(resTitle);
                }
                if (!C26117w.m106865q(creator)) {
                    sb2.append(" " + creator);
                }
                String string = sb2.toString();
                if (C26117w.m106865q(string)) {
                    if (!C26117w.m106852d(str, SearchHisSubscripeFragment.this.f79174o)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } else if (string.toUpperCase().contains(str.toUpperCase())) {
                    arrayList.add(resource);
                }
            }
            SearchHisSubscripeFragment.this.f79168i.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.SearchHisSubscripeFragment$d */
    public class C21535d implements C21584x.b0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.SearchHisSubscripeFragment$d$a */
        public class a implements C21586v.c0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: b */
            public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
                SearchHisSubscripeFragment.this.f79173n.notifyDataSetChanged();
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            public void onStart() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: a */
            public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
            }
        }

        public C21535d() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: f */
        public void mo84463f(final Resource resource) {
            if (C16758f.m64957a(SearchHisSubscripeFragment.this.getContext(), false)) {
                SearchHisSubscripeFragment.this.f79175p = true;
                C21586v.m85230F().m85280i0(SearchHisSubscripeFragment.this.getActivity(), resource, new a());
                SearchHisSubscripeFragment.this.f79175p = true;
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: i */
        public void mo84466i(Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: a */
        public void mo84458a() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: c */
        public void mo84460c() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: d */
        public void mo84461d() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: b */
        public void mo84459b(int position, Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: e */
        public void mo84462e(int position, Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: g */
        public void mo84464g(int position, Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: h */
        public void mo84465h(int position, Resource item) {
        }
    }

    private void initView(View rootView) {
        rootView.findViewById(C8207R.id.headerBar).setVisibility(8);
        SwipeListView swipeListView = (SwipeListView) rootView.findViewById(C8207R.id.listView);
        this.f79164e = swipeListView;
        swipeListView.m107073x(false);
        this.f79164e.m107217F(SwipeListView.f100639C0);
        this.f79164e.setOpenLongClickMod(false);
        this.f79164e.setOnItemClickListener(this);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTip);
        this.f79165f = textView;
        textView.setVisibility(8);
        this.f79166g = rootView.findViewById(C8207R.id.pbWait);
    }

    /* renamed from: t9 */
    public static SearchHisSubscripeFragment m84965t9(Bundle args) {
        SearchHisSubscripeFragment searchHisSubscripeFragment = new SearchHisSubscripeFragment();
        searchHisSubscripeFragment.setArguments(args);
        return searchHisSubscripeFragment;
    }

    /* renamed from: u9 */
    private void m84966u9() {
        this.f79169j = new CopyOnWriteArrayList();
        this.f79170k = new ArrayList();
        C21580t c21580tM85134m = C21580t.m85134m();
        this.f79171l = c21580tM85134m;
        ArrayList<Resource> arrayListM85146s = c21580tM85134m.m85146s();
        if (arrayListM85146s != null && !arrayListM85146s.isEmpty()) {
            this.f79169j.addAll(arrayListM85146s);
        }
        C21584x c21584x = new C21584x(this.f79167h, this.f79170k);
        this.f79173n = c21584x;
        c21584x.m85180H(true);
        this.f79173n.m85188P(this.f79176q);
        this.f79173n.m85196X(new C21532a());
        this.f79173n.m85181I(true);
        this.f79164e.setAdapter((BaseAdapter) this.f79173n);
        this.f79166g.setVisibility(8);
        if (C26117w.m106865q(this.f79174o)) {
            return;
        }
        m84969w9();
    }

    /* renamed from: s9 */
    public void m84967s9() {
        List<Resource> list = this.f79170k;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f79170k.clear();
        this.f79173n.notifyDataSetChanged();
    }

    /* renamed from: v9 */
    public boolean m84968v9() {
        return this.f79175p;
    }

    /* renamed from: w9 */
    public void m84969w9() {
        List<Resource> list = this.f79169j;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f79165f.setVisibility(8);
        if (!C26117w.m106865q(this.f79174o)) {
            new Thread(new RunnableC21534c()).start();
        } else {
            this.f79170k.clear();
            this.f79173n.notifyDataSetChanged();
        }
    }

    /* renamed from: x9 */
    public void m84970x9(String kw2) {
        this.f79174o = kw2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f79167h = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.subsription_data_search, container, false);
        initView(viewInflate);
        m84966u9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        Resource resource;
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Object item = this.f79173n.getItem(position);
        if (item instanceof Resource) {
            resource = (Resource) item;
        } else {
            resource = null;
        }
        if (resource == null) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        C21561a c21561a = new C21561a(this.f79167h, getLoaderManager(), C21883s.m86613B2(resource.getKey(), resource.getCataid()));
        c21561a.m85057e(new C21533b(resource));
        c21561a.m85056d();
        NBSActionInstrumentation.onItemClickExit();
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
