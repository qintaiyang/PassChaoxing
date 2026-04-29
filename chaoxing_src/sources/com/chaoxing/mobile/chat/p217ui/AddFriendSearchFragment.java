package com.chaoxing.mobile.chat.p217ui;

import am.InterfaceC0165e;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AddFriendSearchFragment extends BaseSearchFragment implements InterfaceC0165e, View.OnClickListener {

    /* renamed from: h */
    public TextView f29657h;

    /* renamed from: i */
    public View f29658i;

    /* renamed from: j */
    public View f29659j;

    /* renamed from: k */
    public String f29660k;

    /* renamed from: l */
    public AddFriendSearchViewModel f29661l;

    /* renamed from: m */
    public Observer<ContactPersonInfo> f29662m = new C8822a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.AddFriendSearchFragment$a */
    public class C8822a implements Observer<ContactPersonInfo> {
        public C8822a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ContactPersonInfo contactPersonInfo) {
            AddFriendSearchFragment.this.m34436o9();
            AddFriendSearchFragment.this.f29658i.setVisibility(8);
        }
    }

    /* renamed from: p9 */
    private void m34434p9() {
        this.f29661l.m34442b().observe(getViewLifecycleOwner(), this.f29662m);
    }

    /* renamed from: q9 */
    private void m34435q9(View view) {
        this.f29658i = view.findViewById(C24133R.id.pbWait);
        this.f29659j = view.findViewById(C24133R.id.viewReload);
        this.f29657h = (TextView) view.findViewById(C24133R.id.tvNoDataTip);
        this.f29659j.setOnClickListener(this);
    }

    /* renamed from: o9 */
    public final void m34436o9() {
        ContactPersonInfo value = this.f29661l.m34442b().getValue();
        if (value == null) {
            m34438s9();
        } else {
            this.f29657h.setVisibility(8);
            C24702w.m101056c(getActivity(), value.getPuid());
        }
    }

    /* renamed from: t9 */
    public final void m34439t9() {
        if (TextUtils.isEmpty(this.f29660k)) {
            return;
        }
        if (C33960f.m137136l(getContext())) {
            this.f29661l.m34443c(this.f29660k);
        } else {
            C6518a.m23606k(getContext(), getString(C25727R.string.message_no_network)).m23623s();
        }
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m34431l9(AddFriendSearchFragment addFriendSearchFragment, View view) {
        addFriendSearchFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        addFriendSearchFragment.m34439t9();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        C6335d.m22919d().mo22935D("updateKeyword.. = " + keyword);
        if (!TextUtils.isEmpty(keyword)) {
            this.f29658i.setVisibility(0);
            this.f29657h.setVisibility(8);
            this.f29659j.setVisibility(8);
            this.f29660k = keyword;
            m34439t9();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C24133R.id.viewReload) {
            m34439t9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f29661l = (AddFriendSearchViewModel) new ViewModelProvider(this).get(AddFriendSearchViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreateView(inflater, container, savedInstanceState);
        View viewInflate = inflater.inflate(C24133R.layout.fragment_add_friend_search, (ViewGroup) null);
        m34435q9(viewInflate);
        m34434p9();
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

    /* renamed from: r9 */
    public final void m34437r9(String data) {
        C6335d.m22919d().mo22935D("onLoadError..");
        this.f29659j.setVisibility(0);
        this.f29659j.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddFriendSearchFragment.m34431l9(this.f32965a, view);
            }
        });
        if (TextUtils.isEmpty(data)) {
            data = "加载失败";
        }
        C6518a.m23606k(getActivity(), data).m23623s();
    }

    /* renamed from: s9 */
    public final void m34438s9() {
        C6335d.m22919d().mo22935D("onLoadNoData..");
        this.f29657h.setVisibility(0);
    }
}
