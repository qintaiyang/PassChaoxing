package com.chaoxing.aivoiceui.p209ui.setting.question2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestion;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.C5992b;
import com.chaoxing.aivoiceui.p209ui.setting.question2.AiQuestionAdapter2;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiQuestionChildFragment2 extends AiBaseFragment implements AiQuestionAdapter2.InterfaceC6130b {

    /* renamed from: e */
    public RecyclerView f18763e;

    /* renamed from: f */
    public AiQuestionAdapter2 f18764f;

    /* renamed from: g */
    public AiQuestionViewModel f18765g;

    /* renamed from: h */
    public final Observer<List<AiCommonQuestion>> f18766h = new C6131a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.question2.AiQuestionChildFragment2$a */
    public class C6131a implements Observer<List<AiCommonQuestion>> {
        public C6131a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<AiCommonQuestion> list) {
            AiQuestionChildFragment2.this.f18764f.m21973p(list);
        }
    }

    /* renamed from: s9 */
    public static AiQuestionChildFragment2 m21978s9(String str) {
        AiQuestionChildFragment2 aiQuestionChildFragment2 = new AiQuestionChildFragment2();
        Bundle bundle = new Bundle();
        bundle.putString("channel", str);
        aiQuestionChildFragment2.setArguments(bundle);
        return aiQuestionChildFragment2;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18763e = (RecyclerView) view.findViewById(C5947R.id.rv_question);
        this.f18765g.m21985f().observe(getViewLifecycleOwner(), this.f18766h);
        this.f18763e.setLayoutManager(new LinearLayoutManager(getContext()));
        AiQuestionAdapter2 aiQuestionAdapter2 = new AiQuestionAdapter2();
        this.f18764f = aiQuestionAdapter2;
        aiQuestionAdapter2.m21974q(this);
        this.f18763e.setAdapter(this.f18764f);
        m21977r9();
    }

    /* renamed from: r9 */
    private void m21977r9() {
        String string;
        if (getArguments() != null) {
            string = getArguments().getString("channel");
        } else {
            string = "";
        }
        this.f18765g.m21984e(string);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.setting.question2.AiQuestionAdapter2.InterfaceC6130b
    /* renamed from: C4 */
    public void mo21975C4(AiCommonQuestion aiCommonQuestion, int i11) {
        C5992b.m20587i(this, "", aiCommonQuestion.getUrl());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18765g = (AiQuestionViewModel) new ViewModelProvider(this).get(AiQuestionViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_common_question_child2, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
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
