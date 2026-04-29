package com.chaoxing.aivoiceui.p176ui.learning.panel.question;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningQuestionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LearningSource> f16893a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.panel.question.LearningQuestionAdapter$a */
    public static class C5591a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f16894a;

        public C5591a(@NonNull View view) {
            super(view);
            this.f16894a = (TextView) view.findViewById(C5421R.id.tv_question);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16893a.size();
    }

    /* renamed from: n */
    public LearningSource m18535n(int i9) {
        if (i9 < 0 || i9 >= this.f16893a.size()) {
            return null;
        }
        return this.f16893a.get(i9);
    }

    /* renamed from: o */
    public void m18536o(List<LearningSource> list) {
        this.f16893a.clear();
        if (list != null) {
            this.f16893a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5591a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_learning_item_question, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        ((C5591a) viewHolder).f16894a.setText(this.f16893a.get(i9).getDataSourceName());
    }
}
