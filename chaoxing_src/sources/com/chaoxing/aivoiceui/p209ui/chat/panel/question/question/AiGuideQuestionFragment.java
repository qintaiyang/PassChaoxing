package com.chaoxing.aivoiceui.p209ui.chat.panel.question.question;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.persistent.guide.AiGuideManager;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment;
import com.chaoxing.aivoiceui.p209ui.chat.panel.question.question.AiGuideQuestionAdapter;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p006a5.C0091a;
import p006a5.C0094d;
import p062c8.AbstractC3149a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideQuestionFragment extends AiBaseFragment implements AiGuideQuestionAdapter.InterfaceC6053b {

    /* renamed from: e */
    public RecyclerView f18184e;

    /* renamed from: f */
    public AiGuideQuestionAdapter f18185f;

    /* renamed from: g */
    public String f18186g;

    /* renamed from: h */
    public boolean f18187h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.question.AiGuideQuestionFragment$a */
    public class C6054a extends AiGuideManager.C5776b {
        public C6054a() {
        }

        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.C5776b, com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5775a
        /* renamed from: b */
        public void mo19303b(String str) {
            if (TextUtils.equals(str, AiGuideQuestionFragment.this.f18186g)) {
                AiGuideQuestionFragment.this.f18185f.m21232q(AiGuideManager.m19290g().m19295j(str));
            }
        }
    }

    /* renamed from: v9 */
    public static AiGuideQuestionFragment m21240v9(String str) {
        AiGuideQuestionFragment aiGuideQuestionFragment = new AiGuideQuestionFragment();
        Bundle bundle = new Bundle();
        bundle.putString("category_id", str);
        aiGuideQuestionFragment.setArguments(bundle);
        return aiGuideQuestionFragment;
    }

    /* renamed from: x9 */
    private void m21241x9() {
        this.f18184e.setLayoutManager(new GridLayoutManager(getContext(), 2));
        int iM18810a = (int) C5659d.m18810a(getContext(), 12.0f);
        this.f18184e.addItemDecoration(new AiGuideQuestionItemDecoration(iM18810a, iM18810a, (int) C5659d.m18810a(getContext(), 3.0f), (int) C5659d.m18810a(getContext(), 15.0f)));
        AiGuideQuestionAdapter aiGuideQuestionAdapter = new AiGuideQuestionAdapter();
        this.f18185f = aiGuideQuestionAdapter;
        aiGuideQuestionAdapter.m21233r(this);
        this.f18184e.setAdapter(this.f18185f);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18184e = (RecyclerView) view.findViewById(C5947R.id.rv_guide_question);
        m21241x9();
        m20547j9().postDelayed(new Runnable() { // from class: u7.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f147765a.m21239u9();
            }
        }, 200L);
    }

    /* renamed from: w9 */
    public final void m21242w9(AiGuideQuestion aiGuideQuestion) {
        if (TextUtils.equals("5", this.f18186g) || TextUtils.equals("3", this.f18186g)) {
            AbstractC3149a.m5296f(C0094d.m405e().m134027m()).m5302h(aiGuideQuestion.getTitle(), AiPlatform.star);
            return;
        }
        AiBaseChatFragment aiBaseChatFragment = (AiBaseChatFragment) m20546i9(getParentFragment(), AiBaseChatFragment.class);
        if (aiBaseChatFragment != null) {
            aiBaseChatFragment.mo20680ma(aiGuideQuestion.getTitle());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m21239u9() {
        String string;
        this.f18187h = m20550m9(getResources().getConfiguration());
        if (getArguments() != null) {
            string = getArguments().getString("category_id");
        } else {
            string = "";
        }
        this.f18186g = string;
        List<AiGuideQuestion> listM19295j = AiGuideManager.m19290g().m19295j(this.f18186g);
        if (listM19295j != null && !listM19295j.isEmpty()) {
            this.f18185f.m21232q(listM19295j);
        } else {
            AiGuideManager.m19290g().m19292f(this, new C6054a());
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.panel.question.question.AiGuideQuestionAdapter.InterfaceC6053b
    /* renamed from: l5 */
    public void mo21234l5(final AiGuideQuestion aiGuideQuestion, int i11) {
        AiBaseChatFragment aiBaseChatFragment = (AiBaseChatFragment) m20546i9(getParentFragment(), AiBaseChatFragment.class);
        if (aiBaseChatFragment != null) {
            aiBaseChatFragment.m20635D9();
            m20547j9().postDelayed(new Runnable() { // from class: u7.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f147763a.m21242w9(aiGuideQuestion);
                }
            }, 200L);
        }
        C0091a.m353b(getContext(), this.f18186g);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f18187h != m20550m9(configuration)) {
            this.f18185f.notifyDataSetChanged();
            this.f18187h = !this.f18187h;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_guide_question, viewGroup, false);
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
