package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21248r;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.BuildSubjectFolderAdapter;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ml.C37773j;
import org.json.JSONObject;
import p065ce.C3185a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BuildSubjectFolderFragment extends BaseFragment {

    /* renamed from: q */
    public static final int f78309q = 34817;

    /* renamed from: e */
    public CToolbar f78310e;

    /* renamed from: f */
    public RecyclerView f78311f;

    /* renamed from: g */
    public View f78312g;

    /* renamed from: h */
    public Activity f78313h;

    /* renamed from: i */
    public LoaderManager f78314i;

    /* renamed from: j */
    public Resource f78315j;

    /* renamed from: l */
    public BuildSubjectFolderAdapter f78317l;

    /* renamed from: k */
    public List<Resource> f78316k = new ArrayList();

    /* renamed from: m */
    public C21234p f78318m = new C21234p();

    /* renamed from: n */
    public CToolbar.InterfaceC8173c f78319n = new C21302a();

    /* renamed from: o */
    public BuildSubjectFolderAdapter.InterfaceC21300e f78320o = new C21303b();

    /* renamed from: p */
    public DataLoader.OnCompleteListener f78321p = new C21307f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$a */
    public class C21302a implements CToolbar.InterfaceC8173c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$a$a */
        public class a implements C3185a.c {

            /* renamed from: a */
            public final /* synthetic */ String f78323a;

            public a(final String val$item) {
                this.f78323a = val$item;
            }

            @Override // p065ce.C3185a.c
            /* renamed from: a */
            public void mo5480a(String menu) {
                if (Objects.equals(menu, this.f78323a)) {
                    BuildSubjectFolderFragment.this.m84111D9();
                }
            }
        }

        public C21302a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == BuildSubjectFolderFragment.this.f78310e.getLeftAction()) {
                BuildSubjectFolderFragment.this.getActivity().onBackPressed();
                return;
            }
            if (view == BuildSubjectFolderFragment.this.f78310e.getRightAction()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ResourceSelectorFragment.f79087X0);
                BuildSubjectFolderFragment.this.f78310e.m31338d(view, arrayList, new a(ResourceSelectorFragment.f79087X0));
            } else if (view == BuildSubjectFolderFragment.this.f78310e.getRightAction2()) {
                BuildSubjectFolderFragment.this.m84115z9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$b */
    public class C21303b implements BuildSubjectFolderAdapter.InterfaceC21300e {
        public C21303b() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.BuildSubjectFolderAdapter.InterfaceC21300e
        /* renamed from: a */
        public void mo84083a(Resource resource) {
            BuildSubjectFolderFragment.this.m84114y9(resource);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.BuildSubjectFolderAdapter.InterfaceC21300e
        /* renamed from: b */
        public void mo84084b(Resource resource) {
            BuildSubjectFolderActivity.m84074T4(BuildSubjectFolderFragment.this.f78313h, resource);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.BuildSubjectFolderAdapter.InterfaceC21300e
        /* renamed from: c */
        public void mo84085c(Resource resource) {
            BuildSubjectFolderFragment.this.m84113x9(resource);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.BuildSubjectFolderAdapter.InterfaceC21300e
        /* renamed from: d */
        public void mo84086d(Resource resource) {
            BuildSubjectFolderFragment.this.f78318m.m83857i(BuildSubjectFolderFragment.this.getContext(), BuildSubjectFolderFragment.this, resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$c */
    public class C21304c implements C21593y.m {
        public C21304c() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) {
            if (BuildSubjectFolderFragment.this.isAdded()) {
                BuildSubjectFolderFragment.this.f78317l.notifyDataSetChanged();
                C6518a.m23606k(BuildSubjectFolderFragment.this.f78313h, result.getMessage()).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$d */
    public class DialogInterfaceOnClickListenerC21305d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f78327a;

        public DialogInterfaceOnClickListenerC21305d(final CustomerDialog val$cd) {
            this.f78327a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f78327a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$e */
    public class DialogInterfaceOnClickListenerC21306e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78329a;

        /* renamed from: b */
        public final /* synthetic */ boolean f78330b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$e$a */
        public class a implements C21593y.m {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (result.getStatus() == 1) {
                    DialogInterfaceOnClickListenerC21306e dialogInterfaceOnClickListenerC21306e = DialogInterfaceOnClickListenerC21306e.this;
                    if (dialogInterfaceOnClickListenerC21306e.f78330b) {
                        C6518a.m23606k(BuildSubjectFolderFragment.this.f78313h, BuildSubjectFolderFragment.this.getString(C8207R.string.resource_delete_success)).m23623s();
                    } else {
                        C6518a.m23606k(BuildSubjectFolderFragment.this.f78313h, "取消收藏成功").m23623s();
                    }
                }
                BuildSubjectFolderFragment.this.f78317l.notifyDataSetChanged();
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
            }
        }

        public DialogInterfaceOnClickListenerC21306e(final Resource val$resource, final boolean val$finalDeleteTag) {
            this.f78329a = val$resource;
            this.f78330b = val$finalDeleteTag;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C21593y.m85393s(BuildSubjectFolderFragment.this.getContext().getApplicationContext(), this.f78329a, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$f */
    public class C21307f implements DataLoader.OnCompleteListener {
        public C21307f() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            try {
                JSONObject jSONObject = new JSONObject(result.getRawData());
                int iOptInt = jSONObject.optInt("result");
                result.setStatus(iOptInt);
                if (iOptInt != 1) {
                    result.setMessage(jSONObject.optString("errorMsg"));
                    return;
                }
                result.setMessage(jSONObject.optString("channelList"));
                ArrayList arrayList = new ArrayList();
                C21267t.m84000g(result.getRawData(), arrayList, new ArrayList());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(arrayList);
                arrayList.clear();
                result.setData(arrayList2);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$g */
    public class RunnableC21308g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ List val$resourceList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$collected;

            public a(final boolean val$collected) {
                this.val$collected = val$collected;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!this.val$collected) {
                    BuildSubjectFolderFragment.this.m84112E9();
                } else {
                    C6518a.m23606k(BuildSubjectFolderFragment.this.f78313h, "你已全部收藏").m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21308g(final Context val$appContext, final List val$resourceList) {
            this.val$appContext = val$appContext;
            this.val$resourceList = val$resourceList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                BuildSubjectFolderFragment.this.m22178i9().post(new a(BuildSubjectFolderFragment.this.m84110B9(this.val$appContext, this.val$resourceList)));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$h */
    public class C21309h implements C21248r.a {

        /* renamed from: a */
        public final /* synthetic */ Context f78334a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$h$a */
        public class a implements C21593y.m {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (BuildSubjectFolderFragment.this.isAdded()) {
                    BuildSubjectFolderFragment.this.f78310e.getRightAction().setEnabled(false);
                    BuildSubjectFolderFragment.this.f78317l.notifyDataSetChanged();
                    BuildSubjectFolderFragment.this.f78312g.setVisibility(8);
                    C6518a.m23606k(BuildSubjectFolderFragment.this.f78313h, result.getMessage()).m23623s();
                }
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
                BuildSubjectFolderFragment.this.f78312g.setVisibility(0);
                BuildSubjectFolderFragment.this.f78310e.getRightAction().setEnabled(false);
            }
        }

        public C21309h(final Context val$appContext) {
            this.f78334a = val$appContext;
        }

        @Override // com.chaoxing.mobile.resource.C21248r.a
        /* renamed from: a */
        public void mo51407a(Resource folder) throws Resources.NotFoundException {
            C21593y.m85385k(this.f78334a, folder, BuildSubjectFolderFragment.this.f78315j != null ? ((FolderInfo) BuildSubjectFolderFragment.this.f78315j.getContents()).getFolderName() : "新建文件夹", BuildSubjectFolderFragment.this.f78316k, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.BuildSubjectFolderFragment$i */
    public class C21310i implements LoaderManager.LoaderCallbacks<Result> {
        public C21310i() {
        }

        public /* synthetic */ C21310i(BuildSubjectFolderFragment buildSubjectFolderFragment, C21302a c21302a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            BuildSubjectFolderFragment.this.f78314i.destroyLoader(loader.getId());
            BuildSubjectFolderFragment.this.f78312g.setVisibility(8);
            if (data.getStatus() != 1) {
                String message = data.getMessage();
                if (C26117w.m106865q(message)) {
                    message = "获取数据失败了，稍候再试试吧";
                }
                C6518a.m23606k(BuildSubjectFolderFragment.this.f78313h, message).m23623s();
                return;
            }
            if (data.getData() != null) {
                ArrayList arrayList = (ArrayList) data.getData();
                BuildSubjectFolderFragment.this.f78316k.clear();
                BuildSubjectFolderFragment.this.f78316k.addAll(arrayList);
                BuildSubjectFolderFragment.this.f78317l.notifyDataSetChanged();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(BuildSubjectFolderFragment.this.f78313h, args);
            dataLoader.setOnCompleteListener(BuildSubjectFolderFragment.this.f78321p);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: A9 */
    private void m84094A9() {
        this.f78310e.setTitle(((FolderInfo) this.f78315j.getContents()).getFolderName());
    }

    /* renamed from: C9 */
    private void m84095C9() {
        this.f78314i.destroyLoader(34817);
        this.f78312g.setVisibility(0);
        String strM86950Y7 = C21883s.m86950Y7(((FolderInfo) this.f78315j.getContents()).getCfid() + "");
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86950Y7);
        this.f78314i.initLoader(34817, bundle, new C21310i(this, null));
    }

    private void initView(View rootView) {
        CToolbar cToolbar = (CToolbar) rootView.findViewById(C8207R.id.toolbar);
        this.f78310e = cToolbar;
        cToolbar.setOnActionClickListener(this.f78319n);
        RecyclerView recyclerView = (RecyclerView) rootView.findViewById(C8207R.id.rvResource);
        this.f78311f = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f78312g = rootView.findViewById(C8207R.id.viewLoading);
        BuildSubjectFolderAdapter buildSubjectFolderAdapter = new BuildSubjectFolderAdapter(this.f78313h, this.f78316k);
        this.f78317l = buildSubjectFolderAdapter;
        buildSubjectFolderAdapter.m84078q(this.f78320o);
        this.f78311f.setAdapter(this.f78317l);
        this.f78310e.getRightAction().setActionIcon(this.f78310e.getIconMore());
        this.f78310e.getRightAction().setVisibility(8);
        this.f78310e.getRightAction2().setActionIcon(C25727R.drawable.group_transfer);
        m84094A9();
    }

    /* renamed from: D9 */
    public final void m84111D9() {
        if (this.f78316k.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f78316k);
        new Thread(new RunnableC21308g(getContext().getApplicationContext(), arrayList)).start();
    }

    /* renamed from: x9 */
    public final void m84113x9(final Resource resource) {
        CustomerDialog customerDialog = new CustomerDialog(this.f78313h);
        boolean z11 = true;
        if (C26117w.m106852d(resource.getCataid(), "100000001") && ResourceClassBridge.m82686e(resource.getContent()) != null && ResourceClassBridge.m82686e(resource.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
            customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)"));
            customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), new DialogInterfaceOnClickListenerC21305d(customerDialog));
            customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC21306e(resource, z11));
            customerDialog.show();
        }
        customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isremoveclloction, "(>﹏<)"));
        z11 = false;
        customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), new DialogInterfaceOnClickListenerC21305d(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC21306e(resource, z11));
        customerDialog.show();
    }

    /* renamed from: z9 */
    public final void m84115z9() {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(37);
        sourceData.setResource(this.f78315j);
        Account account = new Account();
        account.setUid(this.f78315j.getOwner());
        if (!C26117w.m106865q(account.getUid())) {
            sourceData.setUser(account);
        }
        C13449m.m51823M(this.f78313h, sourceData);
    }

    /* renamed from: B9 */
    public boolean m84110B9(Context context, List<Resource> resourceList) {
        for (Resource resource : resourceList) {
            if (!C26117w.m106852d(resource.getCataid(), "100000017") && !C37773j.m155402w(context).m155416p(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: E9 */
    public final void m84112E9() {
        C21248r.m83930a(getActivity(), new C21309h(getContext().getApplicationContext()));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m84095C9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f78313h = getActivity();
        this.f78314i = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_buildsubject_folder, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments == null) {
            this.f78313h.finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        this.f78315j = (Resource) arguments.getParcelable("folderResource");
        initView(viewInflate);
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

    /* renamed from: y9 */
    public final void m84114y9(final Resource resource) {
        getContext().getApplicationContext();
        C21593y.m85389o(getContext(), resource, new C21304c());
    }
}
