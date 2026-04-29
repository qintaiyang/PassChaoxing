package com.chaoxing.aivoiceui.p209ui.setting.question2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestion;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.setting.question2.AiQuestionAdapter2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiQuestionAdapter2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiCommonQuestion> f18759a = new ArrayList();

    /* renamed from: b */
    public InterfaceC6130b f18760b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.question2.AiQuestionAdapter2$b */
    public interface InterfaceC6130b {
        /* renamed from: C4 */
        void mo21975C4(AiCommonQuestion aiCommonQuestion, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.question2.AiQuestionAdapter2$a */
    public static class C6129a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18761a;

        /* renamed from: b */
        public View f18762b;

        public C6129a(@NonNull View view) {
            super(view);
            this.f18761a = (TextView) view.findViewById(C5947R.id.tv_question);
            this.f18762b = view.findViewById(C5947R.id.view_divider);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18759a.size();
    }

    /* renamed from: o */
    public final void m21972o(C6129a c6129a, final int i11) {
        final AiCommonQuestion aiCommonQuestion = this.f18759a.get(i11);
        c6129a.f18761a.setText(aiCommonQuestion.getQuestion());
        c6129a.f18762b.setVisibility(i11 == getItemCount() + (-1) ? 8 : 0);
        c6129a.itemView.setOnClickListener(new View.OnClickListener() { // from class: r8.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiQuestionAdapter2.m21971n(this.f143274a, aiCommonQuestion, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6129a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_common_question, viewGroup, false));
    }

    /* renamed from: p */
    public void m21973p(List<AiCommonQuestion> list) {
        this.f18759a.clear();
        if (list != null) {
            this.f18759a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m21974q(InterfaceC6130b interfaceC6130b) {
        this.f18760b = interfaceC6130b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m21971n(AiQuestionAdapter2 aiQuestionAdapter2, AiCommonQuestion aiCommonQuestion, int i11, View view) {
        aiQuestionAdapter2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6130b interfaceC6130b = aiQuestionAdapter2.f18760b;
        if (interfaceC6130b != null) {
            interfaceC6130b.mo21975C4(aiCommonQuestion, i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C6129a) {
            m21972o((C6129a) viewHolder, i11);
        }
    }
}
