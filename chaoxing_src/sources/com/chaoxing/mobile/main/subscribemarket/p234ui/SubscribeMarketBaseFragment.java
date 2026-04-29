package com.chaoxing.mobile.main.subscribemarket.p234ui;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import p1126yl.C41663s;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class SubscribeMarketBaseFragment extends Fragment implements AbsListView.OnScrollListener, AdapterView.OnItemClickListener, ServiceConnection {

    /* renamed from: d */
    public String f60604d;

    /* renamed from: e */
    public View f60605e;

    /* renamed from: f */
    public View f60606f;

    /* renamed from: g */
    public View f60607g;

    /* renamed from: h */
    public ListView f60608h;

    /* renamed from: i */
    public C41663s f60609i;

    /* renamed from: k */
    public C41951d f60611k;

    /* renamed from: m */
    public ResourceCloudService.BinderC20952c f60613m;

    /* renamed from: n */
    public Activity f60614n;

    /* renamed from: j */
    public boolean f60610j = false;

    /* renamed from: l */
    public C25836a f60612l = C25836a.m105597h();

    /* renamed from: o */
    public int f60615o = 1;

    /* renamed from: p */
    public int f60616p = 0;

    /* renamed from: q */
    public boolean f60617q = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.subscribemarket.ui.SubscribeMarketBaseFragment$a */
    public class ViewOnClickListenerC17009a implements View.OnClickListener {
        public ViewOnClickListenerC17009a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137136l(SubscribeMarketBaseFragment.this.getActivity())) {
                SubscribeMarketBaseFragment.this.mo65893j9();
            } else {
                C6518a.m23605j(SubscribeMarketBaseFragment.this.requireContext(), C25727R.string.message_no_network).m23623s();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: i9 */
    public void mo65892i9(View rootView) {
        this.f60606f = rootView.findViewById(C8207R.id.empty);
        this.f60607g = rootView.findViewById(C8207R.id.llLoading);
        this.f60606f.setOnClickListener(new ViewOnClickListenerC17009a());
        ListView listView = (ListView) rootView.findViewById(C8207R.id.lvChannelList);
        this.f60608h = listView;
        listView.setOnItemClickListener(this);
        this.f60605e.setVisibility(8);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        if (totalItemCount <= 0 || visibleItemCount + firstVisibleItem != totalItemCount || this.f60610j || this.f60616p < this.f60615o) {
            return;
        }
        this.f60610j = true;
        this.f60605e.setVisibility(0);
        mo65893j9();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f60613m = (ResourceCloudService.BinderC20952c) service;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        FragmentActivity activity = getActivity();
        this.f60614n = activity;
        activity.bindService(new Intent(getActivity(), (Class<?>) ResourceCloudService.class), this, 0);
        mo65894k9();
        mo65893j9();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_recommend_subscribe_market, (ViewGroup) null);
        this.f60605e = inflater.inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f60611k = C41951d.m169865o(getActivity().getApplicationContext());
        mo65892i9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f60614n.unbindService(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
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

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
    }

    /* renamed from: j9 */
    public void mo65893j9() {
    }

    /* renamed from: k9 */
    public void mo65894k9() {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
