package com.chaoxing.aivoiceui.p176ui.learning.source.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
public class LearningSourceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LearningSource> f16930a = new ArrayList();

    /* renamed from: b */
    public final List<LearningSource> f16931b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.source.adapter.LearningSourceAdapter$a */
    public static class C5595a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f16932a;

        /* renamed from: b */
        public TextView f16933b;

        /* renamed from: c */
        public TextView f16934c;

        public C5595a(@NonNull View view) {
            super(view);
            this.f16932a = (ImageView) view.findViewById(C5421R.id.iv_check);
            this.f16933b = (TextView) view.findViewById(C5421R.id.tv_source);
            this.f16934c = (TextView) view.findViewById(C5421R.id.tv_source_desc);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16930a.size();
    }

    /* renamed from: n */
    public LearningSource m18595n(int i9) {
        if (i9 < 0 || i9 >= this.f16930a.size()) {
            return null;
        }
        return this.f16930a.get(i9);
    }

    /* renamed from: o */
    public void m18596o(@NonNull List<LearningSource> list) {
        this.f16930a.clear();
        this.f16930a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5595a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_learning_item_analysis_source, viewGroup, false));
    }

    public LearningSourceAdapter(List<LearningSource> list) {
        this.f16931b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        int i10;
        int i11;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        LearningSource learningSource = this.f16930a.get(i9);
        C5595a c5595a = (C5595a) viewHolder;
        ImageView imageView = c5595a.f16932a;
        if (this.f16931b.contains(learningSource)) {
            i10 = C5421R.drawable.cxai_ic_learning_checked2;
        } else {
            i10 = C5421R.drawable.cxai_ic_learning_unchecked2;
        }
        imageView.setImageResource(i10);
        c5595a.f16933b.setText(learningSource.getDataSourceName());
        c5595a.f16934c.setText(learningSource.getDescription());
        TextView textView = c5595a.f16934c;
        if (!TextUtils.isEmpty(learningSource.getDescription())) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        textView.setVisibility(i11);
    }
}
