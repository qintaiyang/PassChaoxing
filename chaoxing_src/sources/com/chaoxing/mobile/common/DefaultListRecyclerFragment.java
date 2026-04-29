package com.chaoxing.mobile.common;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.util.C22777k0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DefaultListRecyclerFragment extends BaseFragment implements InterfaceC0165e {

    /* renamed from: e */
    public TitleBarView f36747e;

    /* renamed from: f */
    public RecyclerView f36748f;

    /* renamed from: g */
    public View f36749g;

    /* renamed from: h */
    public View f36750h;

    /* renamed from: i */
    public NoDataTipView f36751i;

    /* renamed from: j */
    public SearchBar f36752j;

    /* renamed from: k */
    public InterfaceC0162b f36753k;

    /* renamed from: l */
    public String f36754l;

    /* renamed from: m */
    public FragmentActivity f36755m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.common.DefaultListRecyclerFragment$a */
    public class ViewOnClickListenerC10874a implements View.OnClickListener {
        public ViewOnClickListenerC10874a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DefaultListRecyclerFragment.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public boolean onBackPressed() {
        return false;
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f36754l = keyword;
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f36753k = listener;
    }

    /* renamed from: j9 */
    public void m41448j9(View view) {
        this.f36747e = (TitleBarView) C6783l.m24761k(view, C8207R.id.viewTitleBar);
        this.f36748f = (RecyclerView) C6783l.m24761k(view, C8207R.id.listView);
        this.f36749g = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f36750h = C6783l.m24761k(view, C8207R.id.viewReload);
        this.f36751i = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
    }

    /* renamed from: k4 */
    public void m41449k4(int selCount) {
        InterfaceC0162b interfaceC0162b = this.f36753k;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(selCount);
        } else {
            C22777k0.m91377a(getActivity(), this.f36747e.f36801f, selCount);
        }
    }

    /* renamed from: k9 */
    public int mo34680k9() {
        return C8207R.layout.fragment_data_list_recycler_loader;
    }

    /* renamed from: w8 */
    public void m41450w8() {
        InterfaceC0162b interfaceC0162b = this.f36753k;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo914w8();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36751i.m41461a();
        this.f36751i.setTipText(getString(C8207R.string.has_no_data));
        this.f36747e.f36796a.setVisibility(0);
        this.f36747e.f36796a.setOnClickListener(new ViewOnClickListenerC10874a());
        if (this.f36753k != null) {
            this.f36747e.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f36755m = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(mo34680k9(), (ViewGroup) null);
        m41448j9(viewInflate);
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

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
