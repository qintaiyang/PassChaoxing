package com.chaoxing.aivoiceui.p209ui.chat.panel.question.question;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.question.question.AiGuideQuestionAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideQuestionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiGuideQuestion> f18181a = new ArrayList();

    /* renamed from: b */
    public InterfaceC6053b f18182b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.question.AiGuideQuestionAdapter$b */
    public interface InterfaceC6053b {
        /* renamed from: l5 */
        void mo21234l5(AiGuideQuestion aiGuideQuestion, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.question.AiGuideQuestionAdapter$a */
    public static class C6052a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18183a;

        public C6052a(@NonNull View view) {
            super(view);
            this.f18183a = (TextView) view.findViewById(C5947R.id.tv_guide_question);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18181a.size();
    }

    /* renamed from: o */
    public final void m21231o(C6052a c6052a, final int i11) {
        final AiGuideQuestion aiGuideQuestion = this.f18181a.get(i11);
        c6052a.f18183a.setText(aiGuideQuestion.getTitle());
        View view = c6052a.itemView;
        view.setBackgroundResource(m21230p(view.getContext()) ? C5947R.drawable.cxai_bg_quick_commend_night : C5947R.drawable.cxai_bg_quick_commend);
        c6052a.itemView.setOnClickListener(new View.OnClickListener() { // from class: u7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AiGuideQuestionAdapter.m21229n(this.f147760a, aiGuideQuestion, i11, view2);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6052a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_guide_question_new, viewGroup, false));
    }

    /* renamed from: q */
    public void m21232q(List<AiGuideQuestion> list) {
        this.f18181a.clear();
        if (list != null) {
            this.f18181a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: r */
    public void m21233r(InterfaceC6053b interfaceC6053b) {
        this.f18182b = interfaceC6053b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m21229n(AiGuideQuestionAdapter aiGuideQuestionAdapter, AiGuideQuestion aiGuideQuestion, int i11, View view) {
        aiGuideQuestionAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6053b interfaceC6053b = aiGuideQuestionAdapter.f18182b;
        if (interfaceC6053b != null) {
            interfaceC6053b.mo21234l5(aiGuideQuestion, i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public static boolean m21230p(Context context) {
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C6052a) {
            m21231o((C6052a) viewHolder, i11);
        }
    }
}
