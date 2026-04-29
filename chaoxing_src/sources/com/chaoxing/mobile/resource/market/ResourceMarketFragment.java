package com.chaoxing.mobile.resource.market;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.market.C21231a;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TList;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p820ol.C38254a;
import p820ol.C38255b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceMarketFragment extends ChildFragment implements View.OnClickListener, AdapterView.OnItemClickListener, C21231a.c {

    /* renamed from: h */
    public ListView f78034h;

    /* renamed from: i */
    public TextView f78035i;

    /* renamed from: j */
    public Button f78036j;

    /* renamed from: k */
    public View f78037k;

    /* renamed from: l */
    public List<Resource> f78038l;

    /* renamed from: m */
    public C21231a f78039m;

    /* renamed from: n */
    public C38254a f78040n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.market.ResourceMarketFragment$a */
    public class C21230a extends C26058b {
        public C21230a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            TData tData = (TData) obj;
            if (tData.getResult() != 1) {
                String errorMsg = tData.getErrorMsg();
                if (!C26117w.m106865q(errorMsg)) {
                    C6518a.m23606k(ResourceMarketFragment.this.getActivity(), errorMsg).m23623s();
                }
            } else if (tData.getData() != null) {
                List list = ((TList) tData.getData()).getList();
                ResourceMarketFragment.this.f78038l.clear();
                ResourceMarketFragment.this.f78038l.addAll(list);
                ResourceMarketFragment.this.f78039m.notifyDataSetChanged();
            } else {
                C6518a.m23606k(ResourceMarketFragment.this.getActivity(), "目前还没有数据噢").m23623s();
            }
            ResourceMarketFragment.this.f78037k.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ResourceMarketFragment.this.f78037k.setVisibility(0);
        }
    }

    /* renamed from: H9 */
    public static ResourceMarketFragment m83819H9(String url, String title) {
        ResourceMarketFragment resourceMarketFragment = new ResourceMarketFragment();
        Bundle bundle = new Bundle();
        bundle.putString("url", url);
        bundle.putString("title", title);
        resourceMarketFragment.setArguments(bundle);
        return resourceMarketFragment;
    }

    private void initView(View rootView) {
        this.f78035i = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f78036j = (Button) rootView.findViewById(C8207R.id.btnBack);
        this.f78034h = (ListView) rootView.findViewById(C8207R.id.lvContent);
        this.f78037k = rootView.findViewById(C8207R.id.pbContentWait);
        rootView.findViewById(C8207R.id.btnDone).setVisibility(8);
        this.f78038l = new ArrayList();
        C21231a c21231a = new C21231a(getActivity(), this.f78038l);
        this.f78039m = c21231a;
        this.f78034h.setAdapter((ListAdapter) c21231a);
        this.f78034h.setOnItemClickListener(this);
        if (getArguments() == null || C26117w.m106865q(getArguments().getString("title"))) {
            this.f78035i.setText(C8207R.string.app_market_title);
        } else {
            this.f78035i.setText(getArguments().getString("title"));
        }
        this.f78036j.setVisibility(0);
        this.f78036j.setOnClickListener(this);
        this.f78040n = new C38254a(getActivity(), this.f20927g);
    }

    /* renamed from: D9 */
    public final void m83821D9() {
        C38255b c38255b = new C38255b(getActivity());
        c38255b.mo890t(new C21230a());
        String string = getArguments() != null ? getArguments().getString("url") : "";
        if (C26117w.m106865q(string)) {
            return;
        }
        c38255b.m106456f(string);
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f78036j) {
            getActivity().onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_app_market, (ViewGroup) null);
        initView(viewInflate);
        m83821D9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        C38254a c38254a = this.f78040n;
        if (c38254a != null) {
            c38254a.m157942g(this.f78038l.get(position));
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

    @Override // com.chaoxing.mobile.resource.market.C21231a.c
    /* renamed from: C0 */
    public void mo83820C0(String cataId, IResourceInfo resource) {
    }

    @Override // com.chaoxing.mobile.resource.market.C21231a.c
    /* renamed from: G1 */
    public void mo83822G1(String cataId, IResourceInfo resource, long folderId) {
    }
}
