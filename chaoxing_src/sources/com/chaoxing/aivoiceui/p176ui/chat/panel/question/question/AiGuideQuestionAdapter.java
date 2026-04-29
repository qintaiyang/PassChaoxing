package com.chaoxing.aivoiceui.p176ui.chat.panel.question.question;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.question.question.AiGuideQuestionAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideQuestionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiGuideQuestion> f16454a = new ArrayList();

    /* renamed from: b */
    public InterfaceC5527b f16455b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.question.AiGuideQuestionAdapter$b */
    public interface InterfaceC5527b {
        /* renamed from: l5 */
        void mo17983l5(AiGuideQuestion aiGuideQuestion, int i9);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.question.AiGuideQuestionAdapter$a */
    public static class C5526a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f16456a;

        public C5526a(@NonNull View view) {
            super(view);
            this.f16456a = (TextView) view.findViewById(C5421R.id.tv_guide_question);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16454a.size();
    }

    /* renamed from: o */
    public final void m17980o(C5526a c5526a, final int i9) {
        final AiGuideQuestion aiGuideQuestion = this.f16454a.get(i9);
        c5526a.f16456a.setText(aiGuideQuestion.getTitle());
        View view = c5526a.itemView;
        view.setBackgroundResource(m17979p(view.getContext()) ? C5421R.drawable.cxai_bg_quick_commend_night : C5421R.drawable.cxai_bg_quick_commend);
        c5526a.itemView.setOnClickListener(new View.OnClickListener() { // from class: u7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AiGuideQuestionAdapter.m17978n(this.f23060a, aiGuideQuestion, i9, view2);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5526a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_guide_question_new, viewGroup, false));
    }

    /* renamed from: q */
    public void m17981q(List<AiGuideQuestion> list) {
        this.f16454a.clear();
        if (list != null) {
            this.f16454a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: r */
    public void m17982r(InterfaceC5527b interfaceC5527b) {
        this.f16455b = interfaceC5527b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m17978n(AiGuideQuestionAdapter aiGuideQuestionAdapter, AiGuideQuestion aiGuideQuestion, int i9, View view) {
        aiGuideQuestionAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5527b interfaceC5527b = aiGuideQuestionAdapter.f16455b;
        if (interfaceC5527b != null) {
            interfaceC5527b.mo17983l5(aiGuideQuestion, i9);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public static boolean m17979p(Context context) {
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (viewHolder instanceof C5526a) {
            m17980o((C5526a) viewHolder, i9);
        }
    }
}
