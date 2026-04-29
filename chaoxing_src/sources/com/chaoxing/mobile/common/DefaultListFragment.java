package com.chaoxing.mobile.common;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.util.C22777k0;
import com.fanzhou.C25727R;
import com.fanzhou.widget.SearchListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DefaultListFragment extends BaseFragment implements InterfaceC0165e {

    /* renamed from: e */
    public TitleBarView f36736e;

    /* renamed from: f */
    public SwipeListView f36737f;

    /* renamed from: g */
    public View f36738g;

    /* renamed from: h */
    public View f36739h;

    /* renamed from: i */
    public NoDataTipView f36740i;

    /* renamed from: j */
    public SearchBar f36741j;

    /* renamed from: k */
    public InterfaceC0162b f36742k;

    /* renamed from: l */
    @Deprecated
    public String f36743l;

    /* renamed from: m */
    public String f36744m;

    /* renamed from: n */
    public FragmentActivity f36745n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.DefaultListFragment$a */
    public class ViewOnClickListenerC10873a implements View.OnClickListener {
        public ViewOnClickListenerC10873a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FragmentActivity activity = DefaultListFragment.this.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: j9 */
    public void m41443j9() {
        m41445k9(false);
    }

    public boolean onBackPressed() {
        return false;
    }

    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f36743l = keyword;
        this.f36744m = keyword;
    }

    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f36742k = listener;
    }

    /* renamed from: k4 */
    public void m41444k4(int selCount) {
        InterfaceC0162b interfaceC0162b = this.f36742k;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(selCount);
        } else {
            C22777k0.m91377a(getActivity(), this.f36736e.f36801f, selCount);
        }
    }

    /* renamed from: k9 */
    public void m41445k9(boolean hidden) {
        SearchBar searchBar = (SearchBar) LayoutInflater.from(this.f36745n).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f36741j = searchBar;
        if (hidden) {
            SwipeListView swipeListView = this.f36737f;
            if (swipeListView instanceof SearchListView) {
                ((SearchListView) swipeListView).m107148O(searchBar);
                return;
            }
        }
        this.f36737f.addHeaderView(searchBar);
    }

    /* renamed from: l9 */
    public void m41446l9(View view) {
        this.f36736e = (TitleBarView) C6783l.m24761k(view, C25727R.id.viewTitleBar);
        this.f36737f = (SwipeListView) C6783l.m24761k(view, C25727R.id.listView);
        this.f36738g = C6783l.m24761k(view, C25727R.id.viewLoading);
        this.f36739h = C6783l.m24761k(view, C25727R.id.viewReload);
        this.f36740i = (NoDataTipView) C6783l.m24761k(view, C25727R.id.vg_no_list_tip);
    }

    /* renamed from: m9 */
    public int mo34647m9() {
        return C25727R.layout.fragment_data_list_loader;
    }

    /* renamed from: w8 */
    public void m41447w8() {
        InterfaceC0162b interfaceC0162b = this.f36742k;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo914w8();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36740i.m41461a();
        this.f36740i.setTipText(getString(C25727R.string.has_no_data));
        this.f36736e.f36796a.setVisibility(0);
        this.f36736e.f36796a.setOnClickListener(new ViewOnClickListenerC10873a());
        this.f36737f.m107074y();
        if (this.f36742k != null) {
            this.f36736e.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f36745n = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(mo34647m9(), (ViewGroup) null);
        m41446l9(viewInflate);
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

    /* renamed from: t0 */
    public void mo927t0() {
    }
}
