package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.FragmentContainerActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackFragmentContainerActivity;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.SubjectData;
import com.chaoxing.mobile.resource.p246ui.C21582v;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyAndOthersSubjectListFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: w */
    public static final int f78916w = 65452;

    /* renamed from: x */
    public static final int f78917x = 30;

    /* renamed from: y */
    public static final int f78918y = 1;

    /* renamed from: z */
    public static final int f78919z = 65450;

    /* renamed from: e */
    public CToolbar f78920e;

    /* renamed from: f */
    public PullToRefreshAndLoadListView f78921f;

    /* renamed from: g */
    public View f78922g;

    /* renamed from: h */
    public View f78923h;

    /* renamed from: i */
    public TextView f78924i;

    /* renamed from: j */
    public TextView f78925j;

    /* renamed from: k */
    public ListFooter f78926k;

    /* renamed from: l */
    public Activity f78927l;

    /* renamed from: m */
    public LoaderManager f78928m;

    /* renamed from: n */
    public List<SubjectData> f78929n;

    /* renamed from: o */
    public C21582v f78930o;

    /* renamed from: p */
    public String f78931p;

    /* renamed from: q */
    public String f78932q;

    /* renamed from: r */
    public boolean f78933r;

    /* renamed from: s */
    public int f78934s = 0;

    /* renamed from: t */
    public String f78935t = "";

    /* renamed from: u */
    public String f78936u = "";

    /* renamed from: v */
    public Account f78937v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$a */
    public class C21474a implements C21586v.c0 {
        public C21474a() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: b */
        public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
            MyAndOthersSubjectListFragment.this.f78930o.notifyDataSetChanged();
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
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$b */
    public class C21475b implements ListFooter.InterfaceC26135b {
        public C21475b() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            MyAndOthersSubjectListFragment.this.m84720G9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$c */
    public class ViewOnClickListenerC21476c implements View.OnClickListener {
        public ViewOnClickListenerC21476c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(MyAndOthersSubjectListFragment.this.f78927l, (Class<?>) MyAndOtherSubjectSearchActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("userPuid", MyAndOthersSubjectListFragment.this.f78931p);
            bundle.putString("hisUid", MyAndOthersSubjectListFragment.this.f78932q);
            intent.putExtra("args", bundle);
            MyAndOthersSubjectListFragment.this.getActivity().startActivityForResult(intent, 65450);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$d */
    public class C21477d implements AbsListView.OnScrollListener {
        public C21477d() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (MyAndOthersSubjectListFragment.this.f78926k.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    MyAndOthersSubjectListFragment.this.f78926k.setLoadEnable(false);
                } else {
                    MyAndOthersSubjectListFragment.this.f78926k.setLoadEnable(true);
                    MyAndOthersSubjectListFragment.this.f78926k.m107019e();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && MyAndOthersSubjectListFragment.this.f78921f.getLastVisiblePosition() == MyAndOthersSubjectListFragment.this.f78921f.getCount() - 1) {
                MyAndOthersSubjectListFragment.this.f78926k.m107024j();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$e */
    public class C21478e implements AdapterView.OnItemClickListener {
        public C21478e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            MyAndOthersSubjectListFragment.this.m84740I9((SubjectData) parent.getAdapter().getItem(position));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$f */
    public class C21479f implements CToolbar.InterfaceC8173c {
        public C21479f() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                MyAndOthersSubjectListFragment.this.f78927l.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$g */
    public class C21480g implements C21582v.c {
        public C21480g() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21582v.c
        /* renamed from: a */
        public void mo84746a(SubjectData subjectData) {
            MyAndOthersSubjectListFragment.this.m84743M9(subjectData);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21582v.c
        /* renamed from: b */
        public void mo84747b(SubjectData subjectData) {
            MyAndOthersSubjectListFragment.this.m84741K9(subjectData);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$h */
    public class C21481h implements C21586v.c0 {
        public C21481h() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: b */
        public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
            MyAndOthersSubjectListFragment.this.f78930o.notifyDataSetChanged();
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
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$i */
    public class DialogInterfaceOnClickListenerC21482i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f78946a;

        public DialogInterfaceOnClickListenerC21482i(final CustomerDialog val$cd) {
            this.f78946a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f78946a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$j */
    public class DialogInterfaceOnClickListenerC21483j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78948a;

        public DialogInterfaceOnClickListenerC21483j(final Resource val$resource) {
            this.f78948a = val$resource;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyAndOthersSubjectListFragment.this.m84745N9(this.f78948a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.MyAndOthersSubjectListFragment$k */
    public class C21484k implements LoaderManager.LoaderCallbacks<TDataList<SubjectData>> {
        public C21484k() {
        }

        public /* synthetic */ C21484k(MyAndOthersSubjectListFragment myAndOthersSubjectListFragment, C21475b c21475b) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<SubjectData>> loader, TDataList<SubjectData> data) {
            MyAndOthersSubjectListFragment.this.f78928m.destroyLoader(65452);
            MyAndOthersSubjectListFragment.this.f78922g.setVisibility(8);
            if (data.getResult() != 1) {
                MyAndOthersSubjectListFragment.this.f78926k.m107021g();
                if (MyAndOthersSubjectListFragment.this.f78929n.size() == 0) {
                    MyAndOthersSubjectListFragment.this.f78923h.setVisibility(0);
                }
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(data.getErrorMsg())) {
                    errorMsg = "获取数据失败了，稍候再试试吧";
                }
                C6518a.m23606k(MyAndOthersSubjectListFragment.this.f78927l, errorMsg).m23623s();
                return;
            }
            List<SubjectData> list = data.getData().getList();
            if (list.size() > 0) {
                MyAndOthersSubjectListFragment.this.f78929n.addAll(list);
                MyAndOthersSubjectListFragment.this.f78930o.notifyDataSetChanged();
            }
            if (data.getData().getPage() >= data.getData().getPageCount()) {
                MyAndOthersSubjectListFragment.this.f78926k.m107020f(MyAndOthersSubjectListFragment.this.getString(C8207R.string.list_end));
            } else {
                MyAndOthersSubjectListFragment.this.f78926k.m107021g();
            }
            int i11 = MyAndOthersSubjectListFragment.this.getArguments() != null ? MyAndOthersSubjectListFragment.this.getArguments().getInt("subjectCount") : 0;
            if (!MyAndOthersSubjectListFragment.this.f78929n.isEmpty()) {
                if (MyAndOthersSubjectListFragment.this.m84719F9() || MyAndOthersSubjectListFragment.this.f78925j.getVisibility() != 8) {
                    return;
                }
                if (data.getData().getAllCount() >= i11) {
                    MyAndOthersSubjectListFragment.this.f78921f.removeHeaderView(MyAndOthersSubjectListFragment.this.f78925j);
                    return;
                } else {
                    MyAndOthersSubjectListFragment.this.f78925j.setText(String.format(MyAndOthersSubjectListFragment.this.getString(C8207R.string.his_subject_data_tip), Integer.valueOf(i11 - data.getData().getAllCount())));
                    MyAndOthersSubjectListFragment.this.f78925j.setVisibility(0);
                    return;
                }
            }
            MyAndOthersSubjectListFragment.this.f78924i.setVisibility(0);
            if (MyAndOthersSubjectListFragment.this.f78934s == 1) {
                MyAndOthersSubjectListFragment.this.f78924i.setText(C8207R.string.his_subject_search_no);
                return;
            }
            if (MyAndOthersSubjectListFragment.this.f78933r) {
                MyAndOthersSubjectListFragment.this.f78924i.setText(C8207R.string.his_subject_noData_me);
                return;
            }
            if (i11 > 0) {
                MyAndOthersSubjectListFragment.this.f78924i.setText(String.format(MyAndOthersSubjectListFragment.this.f78936u + MyAndOthersSubjectListFragment.this.getString(C8207R.string.his_subject_nodata_tip), Integer.valueOf(i11)));
                return;
            }
            MyAndOthersSubjectListFragment.this.f78924i.setText(MyAndOthersSubjectListFragment.this.f78936u + MyAndOthersSubjectListFragment.this.getString(C8207R.string.his_subject_noData));
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<SubjectData>> onCreateLoader(int id2, Bundle args) {
            return new DataListLoader(MyAndOthersSubjectListFragment.this.f78927l, args, SubjectData.class, false);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<SubjectData>> loader) {
        }
    }

    /* renamed from: E9 */
    public static MyAndOthersSubjectListFragment m84718E9(Bundle args) {
        MyAndOthersSubjectListFragment myAndOthersSubjectListFragment = new MyAndOthersSubjectListFragment();
        myAndOthersSubjectListFragment.setArguments(args);
        return myAndOthersSubjectListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m84720G9() {
        this.f78928m.destroyLoader(65452);
        String puid = this.f78937v.getPuid();
        List<SubjectData> list = this.f78929n;
        int size = list != null ? (list.size() / 30) + 1 : 1;
        String strM86838Q7 = this.f78934s == 1 ? C21883s.m86838Q7(puid, this.f78931p, this.f78932q, size, 30, this.f78935t) : C21883s.m86822P5(puid, this.f78931p, this.f78932q, size, 30);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86838Q7);
        if (size == 1) {
            this.f78922g.setVisibility(0);
        }
        if (this.f78923h.getVisibility() == 0) {
            this.f78923h.setVisibility(8);
        }
        this.f78928m.initLoader(65452, bundle, new C21484k(this, null));
    }

    /* renamed from: H9 */
    public static void m84721H9(Activity mActivity, String uid, String puid, String name, int subjectCount) {
        Intent intent = new Intent(mActivity, (Class<?>) SwipeBackFragmentContainerActivity.class);
        intent.putExtra(FragmentContainerActivity.f26332b, MyAndOthersSubjectListFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putString("userPuid", puid);
        bundle.putString("hisUid", uid);
        bundle.putInt("subjectCount", subjectCount);
        bundle.putString("titleNamed", name);
        intent.putExtras(bundle);
        mActivity.startActivity(intent);
    }

    /* renamed from: I9 */
    public final void m84740I9(SubjectData subjectData) {
        if (subjectData == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(subjectData.getUrl());
        webViewerParams.setTitle(subjectData.getName());
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f78927l, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f78927l.startActivity(intent);
    }

    /* renamed from: L9 */
    public Resource m84742L9(SubjectData subjectData) {
        if (subjectData == null) {
            return null;
        }
        Resource resource = new Resource();
        resource.setOwner(AccountManager.m97946E().m97969F().getUid());
        resource.setUnitId(AccountManager.m97946E().m97969F().getFid());
        resource.setKey(subjectData.getMooc_courseId());
        resource.setCataid("100000001");
        return resource;
    }

    /* renamed from: N8 */
    public void m84744N8(String kw2) {
        this.f78929n.clear();
        this.f78935t = kw2;
        if (C26117w.m106865q(kw2)) {
            this.f78930o.notifyDataSetChanged();
        } else {
            m84720G9();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public boolean m84719F9() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        String puid = this.f78937v.getPuid();
        if (!C26117w.m106865q(this.f78931p)) {
            if (C26117w.m106852d(puid, this.f78931p)) {
                return true;
            }
            return false;
        }
        if (!C26117w.m106865q(this.f78932q) && C26117w.m106852d(accountM97969F.getUid(), this.f78932q)) {
            return true;
        }
        return false;
    }

    /* renamed from: J9 */
    public static Resource m84722J9(String jsonStr) {
        if (C26117w.m106865q(jsonStr)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            Resource resource = new Resource();
            resource.setCataid(jSONObject.optString("cataid"));
            resource.setCataName(jSONObject.optString("cataName"));
            resource.setContent(jSONObject.optJSONObject("content").toString());
            resource.setKey(jSONObject.optString("key"));
            return resource;
        } catch (Exception unused) {
            return null;
        }
    }

    private void initView(View rootView) {
        this.f78933r = m84719F9();
        this.f78920e = (CToolbar) rootView.findViewById(C8207R.id.titleBar);
        this.f78922g = rootView.findViewById(C8207R.id.viewLoading);
        this.f78923h = rootView.findViewById(C8207R.id.viewReload);
        this.f78924i = (TextView) rootView.findViewById(C8207R.id.tvNoData);
        PullToRefreshAndLoadListView pullToRefreshAndLoadListView = (PullToRefreshAndLoadListView) rootView.findViewById(C8207R.id.lvSubject);
        this.f78921f = pullToRefreshAndLoadListView;
        pullToRefreshAndLoadListView.m107073x(false);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f78926k = listFooter;
        listFooter.setOnLoadMoreListener(new C21475b());
        this.f78926k.setLoadEnable(false);
        this.f78921f.addFooterView(this.f78926k);
        this.f78925j = (TextView) LayoutInflater.from(this.f78927l).inflate(C8207R.layout.view_suject_num_tip, (ViewGroup) null);
        if (this.f78934s == 1) {
            rootView.findViewById(C8207R.id.titleBar).setVisibility(8);
        } else {
            this.f78920e.setTitle(getString(C8207R.string.his_subject_title));
            View viewInflate = LayoutInflater.from(this.f78927l).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            viewInflate.setOnClickListener(new ViewOnClickListenerC21476c());
            this.f78921f.addHeaderView(viewInflate);
            if (!this.f78933r) {
                this.f78921f.addHeaderView(this.f78925j);
            }
        }
        this.f78921f.setOnScrollListener(new C21477d());
        this.f78921f.setOnItemClickListener(new C21478e());
        this.f78923h.setOnClickListener(this);
        this.f78920e.setOnActionClickListener(new C21479f());
    }

    /* renamed from: K9 */
    public final void m84741K9(SubjectData subjectData) {
        Resource resourceM84722J9 = m84722J9(subjectData.getJsonInfo());
        CustomerDialog customerDialog = new CustomerDialog(this.f78927l);
        if (ResourceClassBridge.m82686e(resourceM84722J9.getContent()) != null && ResourceClassBridge.m82686e(resourceM84722J9.getContent()).equals(this.f78937v.getPuid())) {
            customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)"));
        } else {
            customerDialog.m24858C(getString(C8207R.string.something_xuexitong_isremoveclloction, "(>﹏<)"));
        }
        customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), new DialogInterfaceOnClickListenerC21482i(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC21483j(resourceM84722J9));
        customerDialog.show();
    }

    /* renamed from: M9 */
    public final void m84743M9(SubjectData subjectData) {
        C21586v.m85230F().m85280i0(getActivity(), m84722J9(subjectData.getJsonInfo()), new C21481h());
    }

    /* renamed from: N9 */
    public final void m84745N9(Resource resource) {
        C21586v.m85230F().m85285n0(getActivity(), resource, new C21474a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f78927l = getActivity();
        this.f78928m = getLoaderManager();
        this.f78937v = AccountManager.m97946E().m97969F();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f78923h) {
            m84720G9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_subject_list, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f78931p = arguments.getString("userPuid", "");
            this.f78932q = arguments.getString("hisUid", "");
            this.f78935t = arguments.getString("searchkw");
            this.f78934s = arguments.getInt("from");
            this.f78936u = arguments.getString("titleNamed", "");
        }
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.f78929n = new ArrayList();
        C21582v c21582v = new C21582v(this.f78927l, this.f78929n, !this.f78933r);
        this.f78930o = c21582v;
        c21582v.m85163e(new C21480g());
        this.f78921f.setAdapter((BaseAdapter) this.f78930o);
        this.f78926k.setLoadEnable(true);
        if (this.f78934s == 1 && C26117w.m106865q(this.f78935t)) {
            return;
        }
        m84720G9();
    }
}
