package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.C14196n;
import com.chaoxing.mobile.group.GroupMessage;
import com.chaoxing.mobile.group.ResponseResult;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.C15929t0;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMessageFragment extends Fragment implements AdapterView.OnItemClickListener {

    /* renamed from: r */
    public static final int f52001r = 1;

    /* renamed from: s */
    public static final int f52002s = 2;

    /* renamed from: t */
    public static final int f52003t = 2;

    /* renamed from: u */
    public static final int f52004u = 1;

    /* renamed from: v */
    public static final int f52005v = 20;

    /* renamed from: d */
    public Activity f52006d;

    /* renamed from: e */
    public LoaderManager f52007e;

    /* renamed from: f */
    public Button f52008f;

    /* renamed from: g */
    public TextView f52009g;

    /* renamed from: h */
    public ListView f52010h;

    /* renamed from: i */
    public View f52011i;

    /* renamed from: j */
    public View f52012j;

    /* renamed from: k */
    public View f52013k;

    /* renamed from: l */
    public List<GroupMessage> f52014l;

    /* renamed from: m */
    public C15929t0 f52015m;

    /* renamed from: n */
    public int f52016n;

    /* renamed from: o */
    public ViewTopicListFooter f52017o;

    /* renamed from: p */
    public C21120c f52018p;

    /* renamed from: q */
    public List<UserFlower> f52019q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMessageFragment$a */
    public class ViewOnClickListenerC14908a implements View.OnClickListener {
        public ViewOnClickListenerC14908a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupMessageFragment.this.f52006d.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMessageFragment$b */
    public class ViewOnClickListenerC14909b implements View.OnClickListener {
        public ViewOnClickListenerC14909b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupMessageFragment.this.m57768t9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMessageFragment$c */
    public class C14910c implements LoaderManager.LoaderCallbacks<TDataList<GroupMessage>> {
        public C14910c() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<GroupMessage>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new DataListLoader(GroupMessageFragment.this.f52006d, args, GroupMessage.class, false);
            }
            return null;
        }

        public /* synthetic */ C14910c(GroupMessageFragment groupMessageFragment, ViewOnClickListenerC14908a viewOnClickListenerC14908a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<GroupMessage>> loader, TDataList<GroupMessage> data) {
            GroupMessageFragment.this.f52011i.setVisibility(8);
            GroupMessageFragment.this.f52007e.destroyLoader(2);
            if (data.getResult() == 1) {
                GroupMessageFragment.this.f52014l.addAll(data.getData().getList());
                GroupMessageFragment.this.f52015m.notifyDataSetChanged();
                GroupMessageFragment.this.m57765u9(data.getData().getList());
                C14196n.m54831e().m54837i(0);
                return;
            }
            GroupMessageFragment.this.f52013k.setVisibility(0);
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "数据加载失败";
            }
            C6518a.m23606k(GroupMessageFragment.this.f52006d, errorMsg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<GroupMessage>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMessageFragment$d */
    public final class C14911d implements C15929t0.h {
        public C14911d() {
        }

        public /* synthetic */ C14911d(GroupMessageFragment groupMessageFragment, ViewOnClickListenerC14908a viewOnClickListenerC14908a) {
            this();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15929t0.h
        /* renamed from: a */
        public void mo57771a(GroupMessage message, int response) {
            GroupMessageFragment.this.m57769w9(message, response);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15929t0.h
        /* renamed from: b */
        public void mo57772b(GroupMessage message, int response) {
            GroupMessageFragment.this.m57769w9(message, response);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMessageFragment$e */
    public class C14912e implements LoaderManager.LoaderCallbacks<TData<ResponseResult>> {

        /* renamed from: a */
        public GroupMessage f52024a;

        /* renamed from: b */
        public int f52025b;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ResponseResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new DepDataLoader(GroupMessageFragment.this.f52006d, args, ResponseResult.class);
            }
            return null;
        }

        public C14912e(GroupMessage message, int response) {
            this.f52024a = message;
            this.f52025b = response;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ResponseResult>> loader, TData<ResponseResult> data) {
            GroupMessageFragment.this.f52012j.setVisibility(8);
            GroupMessageFragment.this.f52007e.destroyLoader(2);
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(GroupMessageFragment.this.f52006d, errorMsg).m23623s();
                return;
            }
            int i11 = this.f52025b;
            if (i11 == 1) {
                this.f52024a.setIsCheck(1);
            } else if (i11 == -1) {
                this.f52024a.setIsCheck(-1);
            }
            GroupMessageFragment.this.f52015m.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ResponseResult>> loader) {
        }
    }

    private void initView(View view) {
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f52008f = button;
        button.setOnClickListener(new ViewOnClickListenerC14908a());
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f52009g = textView;
        textView.setText(getResources().getString(C8207R.string.admin_group_requests));
        this.f52009g.setVisibility(0);
        this.f52010h = (ListView) view.findViewById(C8207R.id.lvMessage);
        this.f52014l = new ArrayList();
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this.f52006d);
        this.f52017o = viewTopicListFooter;
        viewTopicListFooter.m61055d("没有更多内容了");
        this.f52017o.m61059h(false, true);
        this.f52010h.addFooterView(this.f52017o);
        this.f52019q = new ArrayList();
        C15929t0 c15929t0 = new C15929t0(this.f52006d, this.f52014l, this.f52019q);
        this.f52015m = c15929t0;
        c15929t0.m61508f(new C14911d(this, null));
        this.f52010h.setAdapter((ListAdapter) this.f52015m);
        this.f52010h.setOnItemClickListener(this);
        this.f52011i = view.findViewById(C8207R.id.viewLoading);
        this.f52012j = view.findViewById(C8207R.id.viewLoading2);
        View viewFindViewById = view.findViewById(C8207R.id.viewReload);
        this.f52013k = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC14909b());
    }

    /* renamed from: v9 */
    public static GroupMessageFragment m57766v9(Bundle args) {
        GroupMessageFragment groupMessageFragment = new GroupMessageFragment();
        groupMessageFragment.setArguments(args);
        return groupMessageFragment;
    }

    /* renamed from: s9 */
    public final String m57767s9(List<GroupMessage> groupMessages) {
        String str = "";
        if (groupMessages != null && !groupMessages.isEmpty()) {
            int size = groupMessages.size();
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < size; i11++) {
                int type = groupMessages.get(i11).getType();
                if (type == 0 || type == 2 || type == 3) {
                    int inviterPuid = (type == 0 || type == 2) ? groupMessages.get(i11).getInviterPuid() : type == 3 ? groupMessages.get(i11).getReviewerPuid() : 0;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= arrayList.size()) {
                            arrayList.add(Integer.valueOf(inviterPuid));
                            break;
                        }
                        if (inviterPuid == ((Integer) arrayList.get(i12)).intValue()) {
                            break;
                        }
                        i12++;
                    }
                }
            }
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                str = str + arrayList.get(i13) + ",";
            }
            if (!C26117w.m106865q(str)) {
                return str.substring(0, str.length() - 1);
            }
        }
        return str;
    }

    /* renamed from: t9 */
    public final void m57768t9() {
        this.f52007e.destroyLoader(2);
        this.f52013k.setVisibility(8);
        this.f52011i.setVisibility(0);
        String strM86695G9 = C21883s.m86695G9(AccountManager.m97946E().m97969F().getUid(), 1, 20);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86695G9);
        this.f52007e.initLoader(2, bundle, new C14910c(this, null));
    }

    /* renamed from: w9 */
    public final void m57769w9(GroupMessage message, int response) {
        this.f52007e.destroyLoader(2);
        this.f52012j.setVisibility(0);
        String strM87312wb = C21883s.m87312wb(AccountManager.m97946E().m97969F().getUid(), message.getId(), response);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87312wb);
        this.f52007e.initLoader(2, bundle, new C14912e(message, response));
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f52006d = activity;
        this.f52007e = getLoaderManager();
        this.f52018p = C21120c.m83426a();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            this.f52006d.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_message, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f52016n = arguments.getInt("from");
        }
        initView(viewInflate);
        m57768t9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        GroupMessage groupMessage = (GroupMessage) parent.getItemAtPosition(position);
        if (groupMessage.getType() == 1 && (groupMessage.getIsCheck() == 1 || groupMessage.getIsCheck() == 2)) {
            C14125v.m54296k(getActivity(), groupMessage.getCircleId() + "", null, null);
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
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

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m57765u9(List<GroupMessage> groupMessages) {
    }
}
