package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.ResourceAdapter;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.statistic.YunPanAnalysis;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ResourceListFragment extends BaseFragment {

    /* renamed from: e */
    public Group f47502e;

    /* renamed from: f */
    public Resource f47503f;

    /* renamed from: g */
    public RecyclerView f47504g;

    /* renamed from: h */
    public View f47505h;

    /* renamed from: i */
    public View f47506i;

    /* renamed from: j */
    public TextView f47507j;

    /* renamed from: l */
    public ResourceAdapter f47509l;

    /* renamed from: n */
    public ListFooter f47511n;

    /* renamed from: k */
    public List<Resource> f47508k = new ArrayList();

    /* renamed from: m */
    public C21234p f47510m = new C21234p();

    /* renamed from: o */
    public final DataLoader.OnCompleteListener f47512o = new C13871e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceListFragment$a */
    public class C13867a extends RecyclerView.OnScrollListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 1) {
                C6414o.m23258P();
            }
        }

        public C13867a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceListFragment$b */
    public class C13868b implements ResourceAdapter.InterfaceC13865f {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.ResourceListFragment$b$a */
        public class a implements C21593y.m {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (ResourceListFragment.this.isAdded()) {
                    ResourceListFragment.this.f47505h.setVisibility(8);
                    ResourceListFragment.this.f47509l.notifyDataSetChanged();
                    C6518a.m23606k(ResourceListFragment.this.getActivity(), result.getMessage()).m23623s();
                }
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
                ResourceListFragment.this.f47505h.setVisibility(0);
            }
        }

        public C13868b() {
        }

        @Override // com.chaoxing.mobile.group.branch.ResourceAdapter.InterfaceC13865f
        /* renamed from: f */
        public void mo53365f(Resource resource) {
            C21593y.m85389o(ResourceListFragment.this.getActivity(), resource, new a());
        }

        @Override // com.chaoxing.mobile.group.branch.ResourceAdapter.InterfaceC13865f
        /* renamed from: a */
        public void mo53364a(Resource resource) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                C14125v.m54300o(ResourceListFragment.this.getActivity(), ResourceListFragment.this.f47502e, resource, 1, TopicListActivity.f47780m);
            } else if (resource.getContents() instanceof YunPan) {
                ResourceListFragment.this.m53384y9(resource, (YunPan) resource.getContents());
            } else {
                ResourceListFragment.this.f47510m.m83857i(ResourceListFragment.this.getContext(), ResourceListFragment.this, resource);
            }
        }

        @Override // com.chaoxing.mobile.group.branch.ResourceAdapter.InterfaceC13865f
        /* renamed from: p */
        public void mo53366p(Resource resource) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceListFragment$c */
    public class C13869c implements ListFooter.InterfaceC26135b {
        public C13869c() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceListFragment$d */
    public class C13870d extends RecyclerView.OnScrollListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 1) {
                C6414o.m23258P();
            }
            ResourceListFragment.this.m53379z9();
        }

        public C13870d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceListFragment$e */
    public class C13871e implements DataLoader.OnCompleteListener {
        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (loaderId == C21081a0.m83141a(ResourceListFragment.this.f47503f).getCfid()) {
                DataParser.parseList3(ResourceListFragment.this.getActivity(), result, Resource.class);
                ResourceListFragment resourceListFragment = ResourceListFragment.this;
                if (resourceListFragment.m53377v9(resourceListFragment.f47502e) || result.getStatus() != 1) {
                    return;
                }
                Iterator it = ((List) result.getData()).iterator();
                while (it.hasNext()) {
                    Resource resource = (Resource) it.next();
                    if (C26117w.m106852d(resource.getCataid(), "100000001")) {
                        if (900 < ((AppInfo) resource.getContents()).getLevel()) {
                            it.remove();
                        }
                        resource.setContents(null);
                    }
                }
            }
        }

        public C13871e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceListFragment$f */
    public class ViewOnClickListenerC13872f implements View.OnClickListener {
        public ViewOnClickListenerC13872f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ResourceListFragment.this.m53383w9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.ResourceListFragment$g */
    public final class C13873g implements LoaderManager.LoaderCallbacks<Result> {
        public C13873g() {
        }

        public /* synthetic */ C13873g(ResourceListFragment resourceListFragment, C13867a c13867a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != ((int) C21081a0.m83141a(ResourceListFragment.this.f47503f).getCfid())) {
                return null;
            }
            DataLoader dataLoader = new DataLoader(ResourceListFragment.this.getActivity(), args);
            dataLoader.setOnCompleteListener(ResourceListFragment.this.f47512o);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            ResourceListFragment.this.getLoaderManager().destroyLoader(id2);
            ResourceListFragment.this.f47505h.setVisibility(8);
            if (id2 == C21081a0.m83141a(ResourceListFragment.this.f47503f).getCfid()) {
                ResourceListFragment.this.m53382u9(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v9 */
    public boolean m53377v9(Group group) {
        return (group == null || group.getGroupAuth() == null || group.getGroupAuth().getAddDataFolder() != 1) ? false : true;
    }

    private void initView(View contentView) {
        RecyclerView recyclerView = (RecyclerView) contentView.findViewById(C8207R.id.rv_resource);
        this.f47504g = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.f47504g.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f47504g.setOnScrollListener(new C13867a());
        ResourceAdapter resourceAdapter = new ResourceAdapter(getActivity(), this.f47508k);
        this.f47509l = resourceAdapter;
        resourceAdapter.m53343A(new C13868b());
        ListFooter listFooter = new ListFooter(getActivity());
        this.f47511n = listFooter;
        listFooter.f100348c.setBackgroundColor(getResources().getColor(C8207R.color.white));
        this.f47511n.setOnLoadMoreListener(new C13869c());
        this.f47511n.setLoadEnable(false);
        this.f47509l.m53353o(this.f47511n);
        this.f47504g.setAdapter(this.f47509l);
        this.f47505h = contentView.findViewById(C8207R.id.loading_transparent);
        this.f47506i = contentView.findViewById(C8207R.id.reload);
        TextView textView = (TextView) contentView.findViewById(C8207R.id.tv_empty);
        this.f47507j = textView;
        textView.setText(getString(C8207R.string.topiclist_resoure_nothing));
        this.f47504g.addOnScrollListener(new C13870d());
    }

    /* renamed from: x9 */
    public static ResourceListFragment m53378x9(Bundle args) {
        ResourceListFragment resourceListFragment = new ResourceListFragment();
        resourceListFragment.setArguments(args);
        return resourceListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z9 */
    public void m53379z9() {
        if (this.f47511n.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f47504g.getLayoutManager();
            if (this.f47504g.getAdapter().getItemCount() - this.f47509l.m53354q().size() > linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f47511n.setLoadEnable(true);
                this.f47511n.m107019e();
            } else {
                this.f47511n.setLoadEnable(false);
            }
            this.f47509l.notifyDataSetChanged();
        }
    }

    /* renamed from: A9 */
    public void m53380A9() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f47504g.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (linearLayoutManager.findFirstVisibleItemPosition() == 0) {
            return;
        }
        if (iFindLastVisibleItemPosition > 10) {
            this.f47504g.scrollToPosition(10);
        }
        this.f47504g.smoothScrollToPosition(0);
    }

    /* renamed from: t9 */
    public Resource m53381t9() {
        return this.f47503f;
    }

    /* renamed from: w9 */
    public void m53383w9() {
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21081a0.m83141a(this.f47503f).getCfid() == -1 ? C21883s.m86740J9(1, this.f47502e.getId(), C21081a0.m83141a(this.f47503f).getCfid(), 0) : C21883s.m86725I9(1, this.f47502e.getId(), C21081a0.m83141a(this.f47503f).getCfid()));
        getLoaderManager().destroyLoader((int) C21081a0.m83141a(this.f47503f).getCfid());
        this.f47505h.setVisibility(0);
        this.f47506i.setVisibility(8);
        this.f47506i.setOnClickListener(null);
        getLoaderManager().initLoader((int) C21081a0.m83141a(this.f47503f).getCfid(), bundle, new C13873g(this, null));
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f47502e = (Group) arguments.getParcelable("group");
            this.f47503f = (Resource) arguments.getParcelable("folder");
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_resource_list, container, false);
        initView(viewInflate);
        m53383w9();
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

    /* renamed from: u9 */
    public final void m53382u9(Result result) {
        if (result.getStatus() == 1) {
            this.f47508k.clear();
            if (!C22766f.m91330a((Collection) result.getData())) {
                this.f47508k.addAll((Collection) result.getData());
            }
            this.f47509l.notifyDataSetChanged();
            if (C22766f.m91330a(this.f47508k)) {
                this.f47507j.setVisibility(0);
                return;
            } else {
                this.f47507j.setVisibility(8);
                return;
            }
        }
        this.f47506i.setVisibility(0);
        this.f47506i.setOnClickListener(new ViewOnClickListenerC13872f());
    }

    /* renamed from: y9 */
    public final void m53384y9(Resource resource, YunPan yunPan) {
        CloudDiskFile1 cloudDiskFile1M39449H0 = C10355f0.m39449H0(yunPan);
        cloudDiskFile1M39449H0.setName(yunPan.getName());
        CloudParams cloudParams = new CloudParams();
        cloudParams.setCloudDiskFile(cloudDiskFile1M39449H0);
        cloudParams.setForbidDownload(resource.getForbidDownload());
        YunPanAnalysis yunPanAnalysis = new YunPanAnalysis();
        yunPanAnalysis.setBookFrom(2);
        cloudParams.setAnalysisObject(yunPanAnalysis);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(getContext(), cloudParams);
    }
}
