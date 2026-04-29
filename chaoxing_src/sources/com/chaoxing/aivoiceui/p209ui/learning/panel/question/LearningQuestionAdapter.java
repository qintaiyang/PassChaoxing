package com.chaoxing.aivoiceui.p209ui.learning.panel.question;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningQuestionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LearningSource> f18620a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.panel.question.LearningQuestionAdapter$a */
    public static class C6117a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18621a;

        public C6117a(@NonNull View view) {
            super(view);
            this.f18621a = (TextView) view.findViewById(C5947R.id.tv_question);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18620a.size();
    }

    /* renamed from: n */
    public LearningSource m21782n(int i11) {
        if (i11 < 0 || i11 >= this.f18620a.size()) {
            return null;
        }
        return this.f18620a.get(i11);
    }

    /* renamed from: o */
    public void m21783o(List<LearningSource> list) {
        this.f18620a.clear();
        if (list != null) {
            this.f18620a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6117a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_learning_item_question, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        ((C6117a) viewHolder).f18621a.setText(this.f18620a.get(i11).getDataSourceName());
    }
}
