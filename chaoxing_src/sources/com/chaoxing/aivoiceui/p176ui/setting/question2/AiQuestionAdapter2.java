package com.chaoxing.aivoiceui.p176ui.setting.question2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestion;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.setting.question2.AiQuestionAdapter2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiQuestionAdapter2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiCommonQuestion> f17032a = new ArrayList();

    /* renamed from: b */
    public InterfaceC5604b f17033b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.question2.AiQuestionAdapter2$b */
    public interface InterfaceC5604b {
        /* renamed from: C4 */
        void mo18736C4(AiCommonQuestion aiCommonQuestion, int i9);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.question2.AiQuestionAdapter2$a */
    public static class C5603a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f17034a;

        /* renamed from: b */
        public View f17035b;

        public C5603a(@NonNull View view) {
            super(view);
            this.f17034a = (TextView) view.findViewById(C5421R.id.tv_question);
            this.f17035b = view.findViewById(C5421R.id.view_divider);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f17032a.size();
    }

    /* renamed from: o */
    public final void m18733o(C5603a c5603a, final int i9) {
        final AiCommonQuestion aiCommonQuestion = this.f17032a.get(i9);
        c5603a.f17034a.setText(aiCommonQuestion.getQuestion());
        c5603a.f17035b.setVisibility(i9 == getItemCount() + (-1) ? 8 : 0);
        c5603a.itemView.setOnClickListener(new View.OnClickListener() { // from class: r8.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiQuestionAdapter2.m18732n(this.f20346a, aiCommonQuestion, i9, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5603a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_common_question, viewGroup, false));
    }

    /* renamed from: p */
    public void m18734p(List<AiCommonQuestion> list) {
        this.f17032a.clear();
        if (list != null) {
            this.f17032a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m18735q(InterfaceC5604b interfaceC5604b) {
        this.f17033b = interfaceC5604b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m18732n(AiQuestionAdapter2 aiQuestionAdapter2, AiCommonQuestion aiCommonQuestion, int i9, View view) {
        aiQuestionAdapter2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5604b interfaceC5604b = aiQuestionAdapter2.f17033b;
        if (interfaceC5604b != null) {
            interfaceC5604b.mo18736C4(aiCommonQuestion, i9);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (viewHolder instanceof C5603a) {
            m18733o((C5603a) viewHolder, i9);
        }
    }
}
