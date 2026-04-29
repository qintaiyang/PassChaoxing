package com.chaoxing.aivoiceui.p209ui.learning.source.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
public class LearningSourceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LearningSource> f18657a = new ArrayList();

    /* renamed from: b */
    public final List<LearningSource> f18658b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.adapter.LearningSourceAdapter$a */
    public static class C6121a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f18659a;

        /* renamed from: b */
        public TextView f18660b;

        /* renamed from: c */
        public TextView f18661c;

        public C6121a(@NonNull View view) {
            super(view);
            this.f18659a = (ImageView) view.findViewById(C5947R.id.iv_check);
            this.f18660b = (TextView) view.findViewById(C5947R.id.tv_source);
            this.f18661c = (TextView) view.findViewById(C5947R.id.tv_source_desc);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18657a.size();
    }

    /* renamed from: n */
    public LearningSource m21841n(int i11) {
        if (i11 < 0 || i11 >= this.f18657a.size()) {
            return null;
        }
        return this.f18657a.get(i11);
    }

    /* renamed from: o */
    public void m21842o(@NonNull List<LearningSource> list) {
        this.f18657a.clear();
        this.f18657a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6121a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_learning_item_analysis_source, viewGroup, false));
    }

    public LearningSourceAdapter(List<LearningSource> list) {
        this.f18658b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        int i12;
        int i13;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        LearningSource learningSource = this.f18657a.get(i11);
        C6121a c6121a = (C6121a) viewHolder;
        ImageView imageView = c6121a.f18659a;
        if (this.f18658b.contains(learningSource)) {
            i12 = C5947R.drawable.cxai_ic_learning_checked2;
        } else {
            i12 = C5947R.drawable.cxai_ic_learning_unchecked2;
        }
        imageView.setImageResource(i12);
        c6121a.f18660b.setText(learningSource.getDataSourceName());
        c6121a.f18661c.setText(learningSource.getDescription());
        TextView textView = c6121a.f18661c;
        if (!TextUtils.isEmpty(learningSource.getDescription())) {
            i13 = 0;
        } else {
            i13 = 8;
        }
        textView.setVisibility(i13);
    }
}
