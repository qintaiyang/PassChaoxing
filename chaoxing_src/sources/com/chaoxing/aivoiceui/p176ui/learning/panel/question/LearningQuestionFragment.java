package com.chaoxing.aivoiceui.p176ui.learning.panel.question;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.chat.panel.question.question.AiGuideQuestionItemDecoration;
import com.chaoxing.aivoiceui.p176ui.learning.LearningViewModel;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import m30.c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningQuestionFragment extends AiBaseFragment implements c {

    /* renamed from: e */
    public SwipeRecyclerView f16895e;

    /* renamed from: f */
    public LearningQuestionAdapter f16896f;

    /* renamed from: g */
    public LearningViewModel f16897g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t9 */
    public void m18540t9() {
        this.f16896f.m18536o(this.f16897g.m18447i().getCommonQuestions());
    }

    /* renamed from: u9 */
    public static LearningQuestionFragment m18541u9() {
        return new LearningQuestionFragment();
    }

    /* renamed from: v9 */
    private void m18542v9() {
        this.f16897g.m18448j().observe(getViewLifecycleOwner(), new Observer() { // from class: m8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19205a.m18543w9((LearningDataModel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m18543w9(LearningDataModel<LearningRobot> learningDataModel) {
        if (learningDataModel == null || learningDataModel.getResult() != 1 || learningDataModel.getData() == null) {
            return;
        }
        m18540t9();
    }

    /* renamed from: a */
    public void m18545a(View view, int i9) {
        this.f16897g.m18440b(this.f16896f.m18535n(i9));
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16895e = view.findViewById(C5421R.id.rv_question);
        m18542v9();
        m18539s9();
    }

    /* renamed from: s9 */
    private void m18539s9() {
        m18544x9();
        m17288j9().postDelayed(new Runnable() { // from class: m8.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f19206a.m18540t9();
            }
        }, 200L);
    }

    /* renamed from: x9 */
    private void m18544x9() {
        Context contextRequireContext = requireContext();
        int iM15540a = (int) C5133d.m15540a(contextRequireContext, 12.0f);
        this.f16895e.addItemDecoration(new AiGuideQuestionItemDecoration(iM15540a, iM15540a, (int) C5133d.m15540a(contextRequireContext, 3.0f), (int) C5133d.m15540a(contextRequireContext, 15.0f)));
        this.f16895e.setLayoutManager(new GridLayoutManager(contextRequireContext, 2));
        this.f16895e.setOnItemClickListener(this);
        LearningQuestionAdapter learningQuestionAdapter = new LearningQuestionAdapter();
        this.f16896f = learningQuestionAdapter;
        this.f16895e.setAdapter(learningQuestionAdapter);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16897g = (LearningViewModel) new ViewModelProvider(requireParentFragment()).get(LearningViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_learning_fragment_question, viewGroup, false);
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
