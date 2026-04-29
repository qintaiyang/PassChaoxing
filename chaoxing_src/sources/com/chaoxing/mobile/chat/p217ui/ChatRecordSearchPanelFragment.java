package com.chaoxing.mobile.chat.p217ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchPanelFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public TextView f29877e;

    /* renamed from: f */
    public TextView f29878f;

    /* renamed from: g */
    public TextView f29879g;

    /* renamed from: h */
    public TextView f29880h;

    /* renamed from: i */
    public TextView f29881i;

    /* renamed from: j9 */
    private void m34686j9(View view) {
        this.f29877e = (TextView) view.findViewById(C8207R.id.tvDate);
        this.f29878f = (TextView) view.findViewById(C8207R.id.tvPic);
        this.f29879g = (TextView) view.findViewById(C8207R.id.tvVideo);
        this.f29880h = (TextView) view.findViewById(C8207R.id.tvFile);
        this.f29881i = (TextView) view.findViewById(C8207R.id.tvName);
    }

    /* renamed from: k9 */
    public final void m34687k9() {
        C8107h.m31046a(getContext(), ChatRecordSearchByAttachmentFragment.class, getActivity().getIntent().getExtras());
    }

    /* renamed from: l9 */
    public final void m34688l9() {
        C8107h.m31046a(getContext(), ChatRecordSearchByDateFragment.class, getActivity().getIntent().getExtras());
    }

    /* renamed from: m9 */
    public final void m34689m9() {
        String string;
        Bundle extras = getActivity().getIntent().getExtras();
        if (extras != null) {
            string = extras.getString("conversationId");
        } else {
            string = null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("imGroupName", string);
        bundle.putInt(C10883e.f36843a, C10883e.f36874p0);
        C8107h.m31046a(getContext(), MyGroupChatDetailFragment.class, bundle);
    }

    /* renamed from: n9 */
    public final void m34690n9() {
        C8107h.m31046a(getContext(), ChatRecordSearchByPicFragment.class, getActivity().getIntent().getExtras());
    }

    /* renamed from: o9 */
    public final void m34691o9() {
        C8107h.m31046a(getContext(), ChatRecordSearchByVideoFragment.class, getActivity().getIntent().getExtras());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f29877e.setOnClickListener(this);
        this.f29878f.setOnClickListener(this);
        this.f29879g.setOnClickListener(this);
        this.f29880h.setOnClickListener(this);
        Bundle extras = getActivity().getIntent().getExtras();
        if (extras != null && extras.getBoolean("searchByMember")) {
            this.f29881i.setOnClickListener(this);
            this.f29881i.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f29877e) {
            m34688l9();
        } else if (v11 == this.f29878f) {
            m34690n9();
        } else if (v11 == this.f29879g) {
            m34691o9();
        } else if (v11 == this.f29880h) {
            m34687k9();
        } else if (v11 == this.f29881i) {
            m34689m9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_chat_record_search_panel, (ViewGroup) null);
        m34686j9(viewInflate);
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
