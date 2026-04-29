package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8692b2;
import com.chaoxing.mobile.common.TitleBarView;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationTopSortFragment extends BaseFragment implements View.OnClickListener, DragSortListView.InterfaceC29071j {

    /* renamed from: e */
    public TitleBarView f31651e;

    /* renamed from: f */
    public DragSortListView f31652f;

    /* renamed from: g */
    public ConversationAdapter f31653g;

    /* renamed from: h */
    public List<ConversationInfo> f31654h;

    /* renamed from: i */
    public C8692b2 f31655i;

    private void initView(View view) {
        this.f31651e = (TitleBarView) C6783l.m24761k(view, C8207R.id.viewTitleBar);
        this.f31652f = (DragSortListView) C6783l.m24761k(view, C8207R.id.listView);
    }

    /* renamed from: j9 */
    private void m36402j9() {
        this.f31655i.m32945B(this.f31654h);
        getActivity().finish();
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        this.f31654h.add(to2, this.f31654h.remove(from));
        this.f31653g.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f31653g = new C9878e2(getActivity(), this.f31654h);
        if (this.f31652f.m116595k0()) {
            this.f31652f.addHeaderView(LayoutInflater.from(getActivity()).inflate(C8207R.layout.layout_editor_top_group_header, (ViewGroup) null));
        }
        this.f31652f.setAdapter((ListAdapter) this.f31653g);
        this.f31651e.f36796a.setVisibility(0);
        this.f31651e.f36798c.setText(C8207R.string.sort_resource);
        this.f31652f.setDropListener(this);
        this.f31651e.f36801f.setVisibility(0);
        this.f31651e.f36801f.setText(C8207R.string.f26861ok);
        this.f31651e.f36801f.setOnClickListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f31654h = getArguments().getParcelableArrayList("listSortConversation");
        this.f31655i = C8692b2.m32942s(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f31651e.f36801f) {
            m36402j9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_conversation_top_sort, (ViewGroup) null);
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
}
