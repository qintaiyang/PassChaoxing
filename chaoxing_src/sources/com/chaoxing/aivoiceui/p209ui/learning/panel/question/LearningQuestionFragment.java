package com.chaoxing.aivoiceui.p209ui.learning.panel.question;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.chat.panel.question.question.AiGuideQuestionItemDecoration;
import com.chaoxing.aivoiceui.p209ui.learning.LearningViewModel;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningQuestionFragment extends AiBaseFragment implements InterfaceC37621c {

    /* renamed from: e */
    public SwipeRecyclerView f18622e;

    /* renamed from: f */
    public LearningQuestionAdapter f18623f;

    /* renamed from: g */
    public LearningViewModel f18624g;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t9 */
    public void m21787t9() {
        this.f18623f.m21783o(this.f18624g.m21696i().getCommonQuestions());
    }

    /* renamed from: u9 */
    public static LearningQuestionFragment m21788u9() {
        return new LearningQuestionFragment();
    }

    /* renamed from: v9 */
    private void m21789v9() {
        this.f18624g.m21697j().observe(getViewLifecycleOwner(), new Observer() { // from class: m8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f138840a.m21790w9((LearningDataModel) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m21790w9(LearningDataModel<LearningRobot> learningDataModel) {
        if (learningDataModel == null || learningDataModel.getResult() != 1 || learningDataModel.getData() == null) {
            return;
        }
        m21787t9();
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        this.f18624g.m21689b(this.f18623f.m21782n(i11));
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18622e = (SwipeRecyclerView) view.findViewById(C5947R.id.rv_question);
        m21789v9();
        m21786s9();
    }

    /* renamed from: s9 */
    private void m21786s9() {
        m21791x9();
        m20547j9().postDelayed(new Runnable() { // from class: m8.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f138841a.m21787t9();
            }
        }, 200L);
    }

    /* renamed from: x9 */
    private void m21791x9() {
        Context contextRequireContext = requireContext();
        int iM18810a = (int) C5659d.m18810a(contextRequireContext, 12.0f);
        this.f18622e.addItemDecoration(new AiGuideQuestionItemDecoration(iM18810a, iM18810a, (int) C5659d.m18810a(contextRequireContext, 3.0f), (int) C5659d.m18810a(contextRequireContext, 15.0f)));
        this.f18622e.setLayoutManager(new GridLayoutManager(contextRequireContext, 2));
        this.f18622e.setOnItemClickListener(this);
        LearningQuestionAdapter learningQuestionAdapter = new LearningQuestionAdapter();
        this.f18623f = learningQuestionAdapter;
        this.f18622e.setAdapter(learningQuestionAdapter);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18624g = (LearningViewModel) new ViewModelProvider(requireParentFragment()).get(LearningViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_learning_fragment_question, viewGroup, false);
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
