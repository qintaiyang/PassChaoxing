package com.chaoxing.mobile.resource.home;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.resource.home.C21223d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class GroupOnLineFragment extends ChildFragment implements DataLoader.OnCompleteListener, AdapterView.OnItemClickListener {

    /* renamed from: t */
    public static final int f77639t = 2;

    /* renamed from: u */
    public static final int f77640u = 20;

    /* renamed from: v */
    public static final int f77641v = 34912;

    /* renamed from: w */
    public static final int f77642w = 34913;

    /* renamed from: x */
    public static final int f77643x = 34914;

    /* renamed from: j */
    public View f77646j;

    /* renamed from: k */
    public ListFooter f77647k;

    /* renamed from: l */
    public SwipeListView f77648l;

    /* renamed from: m */
    public View f77649m;

    /* renamed from: n */
    public View f77650n;

    /* renamed from: o */
    public View f77651o;

    /* renamed from: p */
    public TextView f77652p;

    /* renamed from: q */
    public int f77653q;

    /* renamed from: r */
    public C21223d f77654r;

    /* renamed from: h */
    public String f77644h = "";

    /* renamed from: i */
    public List<Group> f77645i = new ArrayList();

    /* renamed from: s */
    public C21223d.b f77655s = new C21132c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.GroupOnLineFragment$a */
    public class C21130a implements ListFooter.InterfaceC26135b {
        public C21130a() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            if (GroupOnLineFragment.this.f77653q > GroupOnLineFragment.this.f77645i.size()) {
                GroupOnLineFragment.this.m83535V9();
            } else {
                GroupOnLineFragment.this.f77647k.m107019e();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.GroupOnLineFragment$b */
    public class C21131b implements AbsListView.OnScrollListener {
        public C21131b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (GroupOnLineFragment.this.f77647k.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    GroupOnLineFragment.this.f77647k.setLoadEnable(false);
                } else {
                    GroupOnLineFragment.this.f77647k.setLoadEnable(true);
                    GroupOnLineFragment.this.f77647k.m107019e();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1) {
                GroupOnLineFragment.this.f77647k.setLoadEnable(true);
                GroupOnLineFragment.this.f77647k.m107024j();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.GroupOnLineFragment$c */
    public class C21132c implements C21223d.b {
        public C21132c() {
        }

        @Override // com.chaoxing.mobile.resource.home.C21223d.b
        /* renamed from: a0 */
        public void mo83536a0(Group group) {
            GroupOnLineFragment.this.m83531y(group);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.GroupOnLineFragment$d */
    public class C21133d implements JoinGroupWithDialogHelper.InterfaceC13542d {
        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: d */
        public void mo52174d(Group group, String msg) {
            group.setCheck(0);
            GroupOnLineFragment.this.f77654r.notifyDataSetChanged();
            if (C26117w.m106865q(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(GroupOnLineFragment.this.f20928d, msg).m23623s();
        }

        public C21133d() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: e */
        public void mo52175e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(GroupOnLineFragment.this.f20928d, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: a */
        public void mo52172a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: c */
        public void mo52173c() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        public void onRequestStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.GroupOnLineFragment$e */
    public final class C21134e implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public Group f77660a;

        public C21134e(Group group) {
            this.f77660a = group;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            GroupOnLineFragment.this.f77649m.setVisibility(8);
            GroupOnLineFragment.this.getLoaderManager().destroyLoader(loader.getId());
            GroupOnLineFragment.this.m83526P9(loader.getId(), result, this.f77660a);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(GroupOnLineFragment.this.f20928d, args);
            dataLoader.setOnCompleteListener(GroupOnLineFragment.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: R9 */
    public static GroupOnLineFragment m83527R9(Bundle args) {
        GroupOnLineFragment groupOnLineFragment = new GroupOnLineFragment();
        groupOnLineFragment.setArguments(args);
        return groupOnLineFragment;
    }

    /* renamed from: W9 */
    private void m83530W9(Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        JoinGroupWithDialogHelper joinGroupWithDialogHelperM52169t9 = JoinGroupWithDialogHelper.m52169t9(bundle);
        joinGroupWithDialogHelperM52169t9.m52171v9(new C21133d());
        joinGroupWithDialogHelperM52169t9.show(getFragmentManager(), "JoinGroupDilog");
    }

    private void initView(View view) {
        this.f77646j = view.findViewById(C8207R.id.container);
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C8207R.id.lv_group);
        this.f77648l = swipeListView;
        swipeListView.m107073x(false);
        this.f77648l.setOnItemClickListener(this);
        ListFooter listFooter = new ListFooter(this.f20928d);
        this.f77647k = listFooter;
        listFooter.setOnLoadMoreListener(new C21130a());
        this.f77647k.setLoadEnable(false);
        this.f77648l.addFooterView(this.f77647k);
        this.f77648l.setOnScrollListener(new C21131b());
        C21223d c21223d = new C21223d(this.f20928d, this.f77645i);
        this.f77654r = c21223d;
        c21223d.m83794c(this.f77644h);
        this.f77648l.setAdapter((BaseAdapter) this.f77654r);
        this.f77654r.m83795d(this.f77655s);
        this.f77649m = view.findViewById(C8207R.id.loading);
        this.f77650n = view.findViewById(C8207R.id.foo_loading);
        this.f77651o = view.findViewById(C8207R.id.reload);
        this.f77652p = (TextView) view.findViewById(C8207R.id.tv_no_data_tip);
    }

    /* renamed from: Q9 */
    public final void m83533Q9(Result result) {
        this.f77647k.m107021g();
        if (result.getStatus() != 1) {
            if (this.f77645i.isEmpty()) {
                this.f77652p.setText("没有找到检索内容，换个关键词试试吧");
                this.f77652p.setVisibility(0);
                this.f77647k.setLoadEnable(false);
                return;
            } else {
                this.f77652p.setVisibility(8);
                if (this.f77645i.size() >= this.f77653q) {
                    this.f77647k.m107019e();
                    return;
                }
                return;
            }
        }
        ListData listData = (ListData) result.getData();
        this.f77653q = listData.getAllCount();
        new ArrayList().addAll(listData.getList());
        this.f77645i.addAll(listData.getList());
        if (this.f77645i.size() >= this.f77653q) {
            this.f77647k.m107019e();
        }
        this.f77654r.notifyDataSetChanged();
        if (!this.f77645i.isEmpty()) {
            this.f77652p.setVisibility(8);
        } else {
            this.f77652p.setText("没有找到检索内容，换个关键词试试吧");
            this.f77652p.setVisibility(0);
        }
    }

    /* renamed from: T9 */
    public final void m83534T9(Context context, Result result) {
        DataParser.parseList(context, result, Group.class);
    }

    /* renamed from: O9 */
    private void m83525O9(Result result, Group group) {
        if (result.getStatus() == 1) {
            GroupManager.m53092I(this.f20928d).m53128Y(this.f20928d, GroupManager.LoadMode.REFRESH);
            Iterator<Group> it = this.f77645i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (C26117w.m106852d(it.next().getId(), group.getId())) {
                    group.setIsFolder(HomeSearchAdapter.f77723K);
                    group.setStatus_join(1);
                    if (group.getGroupAuth() == null) {
                        group.setGroupAuth(new GroupAuth());
                    }
                    group.getGroupAuth().setQuit(1);
                }
            }
            this.f77654r.notifyDataSetChanged();
        }
        C6518a.m23606k(this.f20928d, result.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m83526P9(int id2, Result result, Group group) {
        switch (id2) {
            case f77641v /* 34912 */:
                m83533Q9(result);
                break;
            case f77642w /* 34913 */:
                m83525O9(result, group);
                break;
        }
    }

    /* renamed from: S9 */
    private void m83528S9(Group group) {
        C14125v.m54295j(getActivity(), group);
    }

    /* renamed from: U9 */
    private void m83529U9(Context context, int id2, Result result) {
        DataParser.parseResultStatus(context, result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m83531y(Group group) {
        String bbsid;
        if (group.getIsCheck() == 1) {
            m83530W9(group);
            return;
        }
        getLoaderManager().destroyLoader(f77642w);
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(group.getBbsid())) {
            bbsid = group.getBbsid();
        } else {
            bbsid = "";
        }
        bundle.putString("apiUrl", C21883s.m86896U9(AccountManager.m97946E().m97969F().getPuid(), group.getId(), bbsid));
        getLoaderManager().initLoader(f77642w, bundle, new C21134e(group));
        this.f77649m.setVisibility(0);
    }

    /* renamed from: N8 */
    public void m83532N8(String kw2) {
        this.f77644h = kw2.trim();
        this.f77645i.clear();
        if (isAdded()) {
            m83535V9();
        }
        C21223d c21223d = this.f77654r;
        if (c21223d != null) {
            c21223d.m83794c(this.f77644h);
        }
    }

    /* renamed from: V9 */
    public final void m83535V9() {
        getLoaderManager().destroyLoader(f77641v);
        String strM86732J1 = C21883s.m86732J1(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid(), this.f77644h, 2, (this.f77645i.size() / 20) + 1, 20);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86732J1);
        getLoaderManager().initLoader(f77641v, bundle, new C21134e(null));
        this.f77649m.setVisibility(0);
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f77644h = getArguments().getString("keyword");
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (C26117w.m106865q(result.getRawData())) {
            return;
        }
        switch (loaderId) {
            case f77641v /* 34912 */:
                m83534T9(context, result);
                break;
            case f77642w /* 34913 */:
                m83529U9(context, loaderId, result);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_online_group_list, container, false);
        initView(viewInflate);
        m83535V9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Group group = (Group) parent.getItemAtPosition(position);
        if (group.getStatus_join() != 1 && group.getIsCheck() == 1) {
            m83530W9(group);
            NBSActionInstrumentation.onItemClickExit();
        } else {
            m83528S9(group);
            NBSActionInstrumentation.onItemClickExit();
        }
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
