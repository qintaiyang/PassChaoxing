package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.resource.C21229m;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.flower.C21125h;
import com.chaoxing.mobile.resource.flower.SubFlowerData;
import com.chaoxing.mobile.resource.p246ui.C21584x;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.ResDataList;
import com.fanzhou.task.C26058b;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceCommend4FolderFragment extends ChildFragment implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: h */
    public Activity f79008h;

    /* renamed from: i */
    public SwipeListView f79009i;

    /* renamed from: j */
    public C21584x f79010j;

    /* renamed from: k */
    public List<Resource> f79011k;

    /* renamed from: l */
    public TextView f79012l;

    /* renamed from: m */
    public Button f79013m;

    /* renamed from: n */
    public View f79014n;

    /* renamed from: p */
    public long f79016p;

    /* renamed from: q */
    public long f79017q;

    /* renamed from: r */
    public int f79018r;

    /* renamed from: s */
    public int f79019s;

    /* renamed from: t */
    public int f79020t;

    /* renamed from: u */
    public List<SubFlowerData> f79021u;

    /* renamed from: v */
    public C21125h f79022v;

    /* renamed from: o */
    public C21234p f79015o = new C21234p();

    /* renamed from: w */
    public C21584x.b0 f79023w = new C21501d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceCommend4FolderFragment$a */
    public class C21498a extends C26058b {
        public C21498a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj != null) {
                ResDataList resDataList = (ResDataList) obj;
                int result = resDataList.getResult();
                if (result == 0) {
                    if (ResourceCommend4FolderFragment.this.isAdded()) {
                        C6518a.m23606k(ResourceCommend4FolderFragment.this.f79008h, resDataList.getErrorMsg()).m23623s();
                    }
                    ResourceCommend4FolderFragment.this.m84791S9(false);
                } else if (result == 1) {
                    ResourceCommend4FolderFragment.this.f79020t = resDataList.getData().getPageCount();
                    ResourceCommend4FolderFragment.this.f79016p = resDataList.getData().getLastRequestTime();
                    for (Resource resource : resDataList.getData().getList()) {
                        resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                        resource.setUnitId(AccountManager.m97946E().m97969F().getFid());
                    }
                    ResourceCommend4FolderFragment.this.m84789Q9(resDataList.getData().getList());
                    ResourceCommend4FolderFragment.this.f79011k.addAll(resDataList.getData().getList());
                    ResourceCommend4FolderFragment.this.f79010j.notifyDataSetChanged();
                    if (ResourceCommend4FolderFragment.this.f79018r == ResourceCommend4FolderFragment.this.f79020t && !ResourceCommend4FolderFragment.this.m24547l9()) {
                        ResourceCommend4FolderFragment.this.f79009i.m107075z(true, ResourceCommend4FolderFragment.this.getString(C25727R.string.load_complete_subject));
                        ResourceCommend4FolderFragment.this.f79009i.setHasMoreData(false);
                        return;
                    } else {
                        ResourceCommend4FolderFragment resourceCommend4FolderFragment = ResourceCommend4FolderFragment.this;
                        resourceCommend4FolderFragment.m84791S9(resourceCommend4FolderFragment.f79020t > ResourceCommend4FolderFragment.this.f79018r);
                    }
                }
            }
            ResourceCommend4FolderFragment.this.f79009i.m107074y();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceCommend4FolderFragment$b */
    public class C21499b implements C21125h.d {
        public C21499b() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21125h.d
        /* renamed from: b */
        public void mo83488b(List<SubFlowerData> subjectFlowers) {
            if (ResourceCommend4FolderFragment.this.isAdded()) {
                ResourceCommend4FolderFragment.this.f79010j.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.resource.flower.C21125h.d
        /* renamed from: a */
        public void mo83487a(String errorMsg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceCommend4FolderFragment$c */
    public class C21500c implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C21500c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            ResourceCommend4FolderFragment.this.m84790R9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceCommend4FolderFragment$d */
    public class C21501d implements C21584x.b0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceCommend4FolderFragment$d$a */
        public class a implements C21586v.c0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: b */
            public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
                if (status) {
                    C6518a.m23605j(ResourceCommend4FolderFragment.this.f79008h, C8207R.string.cancel_subscription).m23623s();
                    ResourceCommend4FolderFragment.this.f79010j.notifyDataSetChanged();
                }
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            public void onStart() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: a */
            public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.ResourceCommend4FolderFragment$d$b */
        public class b implements C21586v.c0 {
            public b() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: b */
            public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
                if (status) {
                    C6518a.m23605j(ResourceCommend4FolderFragment.this.f79008h, C8207R.string.add_subscription_success).m23623s();
                    ResourceCommend4FolderFragment.this.f79010j.notifyDataSetChanged();
                }
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            public void onStart() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: a */
            public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
            }
        }

        public C21501d() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: f */
        public void mo84463f(final Resource resource) {
            if (C16758f.m64957a(ResourceCommend4FolderFragment.this.getContext(), false)) {
                C21586v.m85230F().m85280i0(ResourceCommend4FolderFragment.this.getActivity(), resource, new b());
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: e */
        public void mo84462e(int position, Resource resource) {
            C21586v.m85230F().m85285n0(ResourceCommend4FolderFragment.this.getActivity(), resource, new a());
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
        /* renamed from: g */
        public void mo84464g(int position, Resource item) {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: h */
        public void mo84465h(int position, Resource item) {
        }
    }

    /* renamed from: O9 */
    public static ResourceCommend4FolderFragment m84787O9(String title, long pid) {
        ResourceCommend4FolderFragment resourceCommend4FolderFragment = new ResourceCommend4FolderFragment();
        Bundle bundle = new Bundle();
        bundle.putString("title", title);
        bundle.putLong("pid", pid);
        resourceCommend4FolderFragment.setArguments(bundle);
        return resourceCommend4FolderFragment;
    }

    /* renamed from: P9 */
    private void m84788P9(View rootView) {
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f79012l = textView;
        textView.setText(getArguments().getString("title"));
        rootView.findViewById(C8207R.id.btnDone).setVisibility(8);
        Button button = (Button) rootView.findViewById(C8207R.id.btnBack);
        this.f79013m = button;
        button.setVisibility(0);
        this.f79013m.setOnClickListener(this);
        SwipeListView swipeListView = (SwipeListView) rootView.findViewById(C8207R.id.listView);
        this.f79009i = swipeListView;
        swipeListView.setOnItemClickListener(this);
        this.f79009i.setLoadNextPageListener(new C21500c());
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f79014n = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f79011k = new ArrayList();
        C21584x c21584x = new C21584x(this.f79008h, this.f79011k);
        this.f79010j = c21584x;
        c21584x.m85184L(true);
        this.f79010j.m85188P(this.f79023w);
        this.f79010j.m85193U(this.f79022v);
        this.f79009i.setAdapter((BaseAdapter) this.f79010j);
        this.f79015o.m83868x(this.f20927g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m84789Q9(List<Resource> resources) {
        if (resources == null || resources.isEmpty()) {
            return;
        }
        if (this.f79021u == null) {
            this.f79021u = new ArrayList();
        }
        this.f79022v.m83482e(this, resources, new C21499b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m84790R9() {
        C21229m c21229m = new C21229m();
        c21229m.mo890t(new C21498a());
        long j11 = this.f79017q;
        long j12 = this.f79016p;
        int i11 = this.f79018r + 1;
        this.f79018r = i11;
        c21229m.m106456f(C21883s.m87278u7(j11, j12, i11, 20));
    }

    /* renamed from: S9 */
    public final void m84791S9(boolean b11) {
        this.f79009i.setHasMoreData(b11);
        this.f79009i.m107073x(b11);
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f79008h = activity;
        this.f79022v = new C21125h(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f79013m)) {
            mo24536n9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        if (view == null) {
            view = inflater.inflate(C8207R.layout.subscription_for_zhuanti_folder, container, false);
            m84788P9(view);
            this.f79017q = getArguments().getLong("pid");
            m84790R9();
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (!this.f79011k.isEmpty() && this.f79015o != null && position < this.f79011k.size()) {
            this.f79015o.m83857i(getContext(), this, this.f79011k.get(position));
        }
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
