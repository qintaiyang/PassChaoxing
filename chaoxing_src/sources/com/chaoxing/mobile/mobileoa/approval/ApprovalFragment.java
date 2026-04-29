package com.chaoxing.mobile.mobileoa.approval;

import ae.C0133a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ApprovalFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: l */
    public static final int f61436l = 35225;

    /* renamed from: m */
    public static final int f61437m = 36864;

    /* renamed from: n */
    public static LoaderManager f61438n;

    /* renamed from: e */
    public TextView f61439e;

    /* renamed from: f */
    public Button f61440f;

    /* renamed from: i */
    public PullToRefreshAndLoadListView f61443i;

    /* renamed from: j */
    public C17197e f61444j;

    /* renamed from: g */
    public int f61441g = 1;

    /* renamed from: h */
    public int f61442h = 0;

    /* renamed from: k */
    public List<ApprovalInfo> f61445k = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalFragment$a */
    public class C17182a implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C17182a() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            ApprovalFragment approvalFragment = ApprovalFragment.this;
            approvalFragment.m66681s9(ApprovalFragment.m66672l9(approvalFragment));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalFragment$b */
    public class C17183b implements PullToRefreshListView.InterfaceC26152c {
        public C17183b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            ApprovalFragment.this.f61441g = 1;
            ApprovalFragment approvalFragment = ApprovalFragment.this;
            approvalFragment.m66681s9(approvalFragment.f61441g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalFragment$c */
    public class C17184c implements AdapterView.OnItemClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalFragment$c$a */
        public class a implements InterfaceC17205m {

            /* renamed from: a */
            public final /* synthetic */ int f61449a;

            public a(final int val$position) {
                this.f61449a = val$position;
            }

            @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17205m
            /* renamed from: a */
            public void mo66684a(String errorMsg) {
                C6518a.m23606k(ApprovalFragment.this.getContext(), "更改阅读状态失败").m23623s();
            }

            @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17205m
            /* renamed from: b */
            public void mo66685b() {
                ((ApprovalInfo) ApprovalFragment.this.f61445k.get(this.f61449a - 1)).setReadStatus(true);
                ApprovalFragment.this.f61444j.notifyDataSetChanged();
            }
        }

        public C17184c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, final int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            WebViewerParams webViewerParams = new WebViewerParams();
            int i11 = position - 1;
            webViewerParams.setUrl(((ApprovalInfo) ApprovalFragment.this.f61445k.get(i11)).getLinkUrl());
            webViewerParams.setUseClientTool(1);
            Intent intent = new Intent(ApprovalFragment.this.getContext(), (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            ApprovalFragment.this.startActivityForResult(intent, 36864);
            if (!((ApprovalInfo) ApprovalFragment.this.f61445k.get(i11)).isReadStatus()) {
                new C8814z2(ApprovalFragment.this.getContext()).m34276J(25);
            }
            ApprovalFragment.this.f61442h = i11;
            C17198f.m66708f(ApprovalFragment.this.getContext()).m66711h(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getPuid(), ((ApprovalInfo) ApprovalFragment.this.f61445k.get(i11)).getAprvTypeId(), ((ApprovalInfo) ApprovalFragment.this.f61445k.get(i11)).getAprvId(), new a(position));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalFragment$d */
    public class C17185d extends C2815a<List<ApprovalInfo>> {
        public C17185d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalFragment$e */
    public class C17186e implements InterfaceC17194b {
        public C17186e() {
        }

        @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17194b
        /* renamed from: b */
        public void mo66687b(ApprovalInfo info) {
            ApprovalFragment.this.f61445k.set(ApprovalFragment.this.f61442h, info);
            ApprovalFragment.this.f61444j.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.mobileoa.approval.InterfaceC17194b
        /* renamed from: a */
        public void mo66686a(String errorMsg) {
            C6335d.m22919d().mo22909i("aaa", "处理失败： " + errorMsg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalFragment$f */
    public class C17187f implements LoaderManager.LoaderCallbacks<Result> {
        public C17187f() {
        }

        public /* synthetic */ C17187f(ApprovalFragment approvalFragment, C17182a c17182a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(ApprovalFragment.this.getContext(), args);
            dataLoader.setOnCompleteListener(new C17188g(ApprovalFragment.this, null));
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            ApprovalFragment.f61438n.destroyLoader(loader.getId());
            if (data.getStatus() == 1) {
                List<ApprovalInfo> listM66682v9 = ApprovalFragment.this.m66682v9((String) data.getData());
                if (listM66682v9 != null && listM66682v9.size() > 0) {
                    if (ApprovalFragment.this.f61441g == 1) {
                        ApprovalFragment.this.f61445k.clear();
                        ApprovalFragment.this.f61445k.addAll(listM66682v9);
                        ApprovalFragment.this.f61444j.m66703c(ApprovalFragment.this.f61445k);
                        if (ApprovalFragment.this.f61443i.m107122f()) {
                            ApprovalFragment.this.f61443i.m107125i();
                        }
                        if (listM66682v9.size() < 10) {
                            ApprovalFragment.this.f61443i.setHasMoreData(true);
                            ApprovalFragment.this.f61443i.m107075z(true, null);
                            return;
                        } else {
                            ApprovalFragment.this.f61443i.setHasMoreData(true);
                            return;
                        }
                    }
                    ApprovalFragment.this.f61445k.addAll(listM66682v9);
                    ApprovalFragment.this.f61444j.m66703c(ApprovalFragment.this.f61445k);
                    ApprovalFragment.this.f61443i.m107073x(true);
                    ApprovalFragment.this.f61443i.setHasMoreData(true);
                    ApprovalFragment.this.f61443i.m107075z(false, null);
                    return;
                }
                ApprovalFragment.this.f61443i.setHasMoreData(false);
                ApprovalFragment.this.f61443i.m107075z(true, null);
                return;
            }
            ApprovalFragment.this.f61443i.setHasMoreData(false);
            ApprovalFragment.this.f61443i.m107075z(true, null);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalFragment$g */
    public class C17188g implements DataLoader.OnCompleteListener {
        public C17188g() {
        }

        public /* synthetic */ C17188g(ApprovalFragment approvalFragment, C17182a c17182a) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            String rawData = result.getRawData();
            if (!C26117w.m106865q(rawData)) {
                result.setStatus(1);
                result.setData(rawData);
            } else {
                result.setStatus(0);
            }
        }
    }

    /* renamed from: l9 */
    public static /* synthetic */ int m66672l9(ApprovalFragment approvalFragment) {
        int i11 = approvalFragment.f61441g + 1;
        approvalFragment.f61441g = i11;
        return i11;
    }

    /* renamed from: t9 */
    private void m66679t9(View view) {
        TextView textView = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f61439e = textView;
        textView.setText(C8207R.string.message_approval_assistant);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f61440f = button;
        button.setVisibility(0);
        this.f61440f.setOnClickListener(this);
        this.f61443i = (PullToRefreshAndLoadListView) view.findViewById(C8207R.id.lv_approval);
        C17197e c17197e = new C17197e(getContext(), this.f61445k);
        this.f61444j = c17197e;
        this.f61443i.setAdapter((BaseAdapter) c17197e);
        this.f61443i.setLoadNextPageListener(new C17182a());
        this.f61443i.mo107119c();
        this.f61443i.setOnRefreshListener(new C17183b());
        this.f61443i.setOnItemClickListener(new C17184c());
    }

    /* renamed from: u9 */
    public static ApprovalFragment m66680u9() {
        return new ApprovalFragment();
    }

    /* renamed from: v9 */
    public List<ApprovalInfo> m66682v9(String rawData) {
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.has("success") && jSONObject.getBoolean("success") && jSONObject.has("data") && !C26117w.m106865q(jSONObject.getString("data"))) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.getString("data"));
                if (jSONObject2.has("resultList")) {
                    return (List) C0133a.m638c(jSONObject2.getString("resultList"), new C17185d().m2969g());
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: w9 */
    public final void m66683w9() {
        ApprovalInfo approvalInfo = this.f61445k.get(this.f61442h);
        C17198f.m66708f(getContext()).m66710e(AccountManager.m97946E().m97969F().getFid(), approvalInfo.getAprvUserId(), approvalInfo.getAprvId(), new C17186e());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 36864) {
            m66683w9();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f61440f) {
            getActivity().onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_oa_approval, (ViewGroup) null);
        f61438n = getActivity().getSupportLoaderManager();
        this.f61445k = new ArrayList();
        m66679t9(viewInflate);
        m66681s9(this.f61441g);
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

    /* renamed from: s9 */
    public void m66681s9(int page) {
        if (!C26117w.m106865q(AccountManager.m97946E().m97969F().getFid()) && !C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid())) {
            String strM66707d = C17198f.m66707d(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getPuid(), page);
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM66707d);
            f61438n.initLoader(f61436l, bundle, new C17187f(this, null));
        }
    }
}
