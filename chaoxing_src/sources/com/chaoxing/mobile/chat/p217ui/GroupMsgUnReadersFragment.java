package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8710e3;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p740le.C37442g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupMsgUnReadersFragment extends BaseFragment {

    /* renamed from: e */
    public TextView f32282e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersFragment$a */
    public class ViewOnClickListenerC9674a implements View.OnClickListener {
        public ViewOnClickListenerC9674a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            GroupMsgUnReadersFragment.this.m37243l9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.GroupMsgUnReadersFragment$b */
    public class C9675b implements Observer<NoticeSendAuthInfo> {

        /* renamed from: a */
        public final /* synthetic */ int f32284a;

        public C9675b(final int val$visibility) {
            this.f32284a = val$visibility;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoticeSendAuthInfo sendAuthInfo) {
            C6335d.m22919d().m23008u().mo22935D("visibilityRemindBtn onChanged");
            if (sendAuthInfo != null && sendAuthInfo.isShowRemindSet()) {
                GroupMsgUnReadersFragment.this.f32282e.setVisibility(this.f32284a);
            } else {
                GroupMsgUnReadersFragment.this.f32282e.setVisibility(8);
            }
        }
    }

    /* renamed from: l9 */
    public final void m37243l9() {
        Intent intent = new Intent(getContext(), (Class<?>) GroupMsgUnReadersRemindFragment.class);
        intent.putExtras(getArguments());
        C37442g.m153804b(getContext(), intent);
    }

    /* renamed from: m9 */
    public void m37244m9(int visibility) {
        C8710e3.m33117d(getContext()).m33118e().observe(this, new C9675b(visibility));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        GroupMsgReadersFragment groupMsgReadersFragment = new GroupMsgReadersFragment();
        groupMsgReadersFragment.setArguments(getArguments());
        getChildFragmentManager().beginTransaction().add(C8207R.id.fra_main, groupMsgReadersFragment).commitAllowingStateLoss();
        this.f32282e.setOnClickListener(new ViewOnClickListenerC9674a());
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_msg_unreaders, (ViewGroup) null);
        this.f32282e = (TextView) viewInflate.findViewById(C8207R.id.tv_remind);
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
