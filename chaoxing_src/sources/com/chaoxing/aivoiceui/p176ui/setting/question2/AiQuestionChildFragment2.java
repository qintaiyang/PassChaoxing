package com.chaoxing.aivoiceui.p176ui.setting.question2;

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
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.C5466b;
import com.chaoxing.aivoiceui.p176ui.setting.question2.AiQuestionAdapter2;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiQuestionChildFragment2 extends AiBaseFragment implements AiQuestionAdapter2.InterfaceC5604b {

    /* renamed from: e */
    public RecyclerView f17036e;

    /* renamed from: f */
    public AiQuestionAdapter2 f17037f;

    /* renamed from: g */
    public AiQuestionViewModel f17038g;

    /* renamed from: h */
    public final Observer<List<AiCommonQuestion>> f17039h = new C5605a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.question2.AiQuestionChildFragment2$a */
    public class C5605a implements Observer<List<AiCommonQuestion>> {
        public C5605a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<AiCommonQuestion> list) {
            AiQuestionChildFragment2.this.f17037f.m18734p(list);
        }
    }

    /* renamed from: s9 */
    public static AiQuestionChildFragment2 m18739s9(String str) {
        AiQuestionChildFragment2 aiQuestionChildFragment2 = new AiQuestionChildFragment2();
        Bundle bundle = new Bundle();
        bundle.putString("channel", str);
        aiQuestionChildFragment2.setArguments(bundle);
        return aiQuestionChildFragment2;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f17036e = (RecyclerView) view.findViewById(C5421R.id.rv_question);
        this.f17038g.m18746f().observe(getViewLifecycleOwner(), this.f17039h);
        this.f17036e.setLayoutManager(new LinearLayoutManager(getContext()));
        AiQuestionAdapter2 aiQuestionAdapter2 = new AiQuestionAdapter2();
        this.f17037f = aiQuestionAdapter2;
        aiQuestionAdapter2.m18735q(this);
        this.f17036e.setAdapter(this.f17037f);
        m18738r9();
    }

    /* renamed from: r9 */
    private void m18738r9() {
        String string;
        if (getArguments() != null) {
            string = getArguments().getString("channel");
        } else {
            string = "";
        }
        this.f17038g.m18745e(string);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.setting.question2.AiQuestionAdapter2.InterfaceC5604b
    /* renamed from: C4 */
    public void mo18736C4(AiCommonQuestion aiCommonQuestion, int i9) {
        C5466b.m17328i(this, "", aiCommonQuestion.getUrl());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f17038g = (AiQuestionViewModel) new ViewModelProvider(this).get(AiQuestionViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_common_question_child2, viewGroup, false);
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
