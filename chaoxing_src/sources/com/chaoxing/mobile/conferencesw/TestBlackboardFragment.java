package com.chaoxing.mobile.conferencesw;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.TestClassroomActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TestBlackboardFragment extends BaseFragment {

    /* renamed from: e */
    public View f37983e;

    /* renamed from: f */
    public TestClassroomActivity.InterfaceC11218k f37984f;

    /* renamed from: g */
    public final View.OnClickListener f37985g = new ViewOnClickListenerC11207a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.TestBlackboardFragment$a */
    public class ViewOnClickListenerC11207a implements View.OnClickListener {
        public ViewOnClickListenerC11207a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.surfaceView) {
                TestBlackboardFragment.this.m42924m9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: k9 */
    public static TestBlackboardFragment m42923k9() {
        return new TestBlackboardFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m9 */
    public void m42924m9() {
        TestClassroomActivity.InterfaceC11218k interfaceC11218k = this.f37984f;
        if (interfaceC11218k != null) {
            interfaceC11218k.mo42947a();
        }
    }

    /* renamed from: l9 */
    public void m42925l9(TestClassroomActivity.InterfaceC11218k listener) {
        this.f37984f = listener;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_test_blackboard, container, false);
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

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C8207R.id.surfaceView);
        this.f37983e = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f37985g);
    }
}
