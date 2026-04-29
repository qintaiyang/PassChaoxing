package com.chaoxing.aivoiceui.p176ui.chat.panel.question.question;

import a5.a;
import a5.d;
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
import com.baidu.geofence.GeoFence;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.persistent.guide.AiGuideManager;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment;
import com.chaoxing.aivoiceui.p176ui.chat.panel.question.question.AiGuideQuestionAdapter;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p032c8.AbstractC2683a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideQuestionFragment extends AiBaseFragment implements AiGuideQuestionAdapter.InterfaceC5527b {

    /* renamed from: e */
    public RecyclerView f16457e;

    /* renamed from: f */
    public AiGuideQuestionAdapter f16458f;

    /* renamed from: g */
    public String f16459g;

    /* renamed from: h */
    public boolean f16460h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.question.AiGuideQuestionFragment$a */
    public class C5528a extends AiGuideManager.C5250b {
        public C5528a() {
        }

        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.C5250b, com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5249a
        /* renamed from: b */
        public void mo16043b(String str) {
            if (TextUtils.equals(str, AiGuideQuestionFragment.this.f16459g)) {
                AiGuideQuestionFragment.this.f16458f.m17981q(AiGuideManager.m16030g().m16035j(str));
            }
        }
    }

    /* renamed from: v9 */
    public static AiGuideQuestionFragment m17989v9(String str) {
        AiGuideQuestionFragment aiGuideQuestionFragment = new AiGuideQuestionFragment();
        Bundle bundle = new Bundle();
        bundle.putString("category_id", str);
        aiGuideQuestionFragment.setArguments(bundle);
        return aiGuideQuestionFragment;
    }

    /* renamed from: x9 */
    private void m17990x9() {
        this.f16457e.setLayoutManager(new GridLayoutManager(getContext(), 2));
        int iM15540a = (int) C5133d.m15540a(getContext(), 12.0f);
        this.f16457e.addItemDecoration(new AiGuideQuestionItemDecoration(iM15540a, iM15540a, (int) C5133d.m15540a(getContext(), 3.0f), (int) C5133d.m15540a(getContext(), 15.0f)));
        AiGuideQuestionAdapter aiGuideQuestionAdapter = new AiGuideQuestionAdapter();
        this.f16458f = aiGuideQuestionAdapter;
        aiGuideQuestionAdapter.m17982r(this);
        this.f16457e.setAdapter(this.f16458f);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16457e = (RecyclerView) view.findViewById(C5421R.id.rv_guide_question);
        m17990x9();
        m17288j9().postDelayed(new Runnable() { // from class: u7.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f23065a.m17988u9();
            }
        }, 200L);
    }

    /* renamed from: w9 */
    public final void m17991w9(AiGuideQuestion aiGuideQuestion) {
        if (TextUtils.equals(GeoFence.BUNDLE_KEY_FENCE, this.f16459g) || TextUtils.equals("3", this.f16459g)) {
            AbstractC2683a.m2222f(d.e().m19698m()).m2228h(aiGuideQuestion.getTitle(), AiPlatform.star);
            return;
        }
        AiBaseChatFragment aiBaseChatFragment = (AiBaseChatFragment) m17287i9(getParentFragment(), AiBaseChatFragment.class);
        if (aiBaseChatFragment != null) {
            aiBaseChatFragment.mo17421ma(aiGuideQuestion.getTitle());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m17988u9() {
        String string;
        this.f16460h = m17291m9(getResources().getConfiguration());
        if (getArguments() != null) {
            string = getArguments().getString("category_id");
        } else {
            string = "";
        }
        this.f16459g = string;
        List<AiGuideQuestion> listM16035j = AiGuideManager.m16030g().m16035j(this.f16459g);
        if (listM16035j != null && !listM16035j.isEmpty()) {
            this.f16458f.m17981q(listM16035j);
        } else {
            AiGuideManager.m16030g().m16032f(this, new C5528a());
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.panel.question.question.AiGuideQuestionAdapter.InterfaceC5527b
    /* renamed from: l5 */
    public void mo17983l5(final AiGuideQuestion aiGuideQuestion, int i9) {
        AiBaseChatFragment aiBaseChatFragment = (AiBaseChatFragment) m17287i9(getParentFragment(), AiBaseChatFragment.class);
        if (aiBaseChatFragment != null) {
            aiBaseChatFragment.m17376D9();
            m17288j9().postDelayed(new Runnable() { // from class: u7.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23063a.m17991w9(aiGuideQuestion);
                }
            }, 200L);
        }
        a.b(getContext(), this.f16459g);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f16460h != m17291m9(configuration)) {
            this.f16458f.notifyDataSetChanged();
            this.f16460h = !this.f16460h;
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
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_guide_question, viewGroup, false);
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
