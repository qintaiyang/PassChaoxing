package com.chaoxing.aivoiceui.p176ui.learning.feedback;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.platform.learning.model.LearningDislike;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningFeedbackOptionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LearningDislike> f16889a = new ArrayList();

    /* renamed from: b */
    public final List<String> f16890b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.feedback.LearningFeedbackOptionAdapter$a */
    public static class C5590a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f16891a;

        /* renamed from: b */
        public RelativeLayout f16892b;

        public C5590a(@NonNull View view) {
            super(view);
            this.f16891a = (TextView) view.findViewById(C5421R.id.tv_option);
            this.f16892b = (RelativeLayout) view.findViewById(C5421R.id.rl_checked);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16889a.size();
    }

    /* renamed from: n */
    public LearningDislike m18527n(int i9) {
        if (i9 < 0 || i9 >= this.f16889a.size()) {
            return null;
        }
        return this.f16889a.get(i9);
    }

    /* renamed from: o */
    public List<String> m18528o() {
        return this.f16890b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5590a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_learning_item_feedback_option, viewGroup, false));
    }

    /* renamed from: p */
    public String m18529p() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.f16890b.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(",");
        }
        String string = sb.toString();
        return string.endsWith(",") ? string.substring(0, string.length() - 1) : string;
    }

    /* renamed from: r */
    public boolean m18531r(LearningDislike learningDislike) {
        return learningDislike != null && this.f16890b.contains(learningDislike.getId());
    }

    /* renamed from: t */
    public void m18533t(List<LearningDislike> list) {
        this.f16889a.clear();
        if (list != null) {
            this.f16889a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        int i10;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        C5590a c5590a = (C5590a) viewHolder;
        c5590a.f16891a.setText(this.f16889a.get(i9).getDislikeReason());
        boolean zM18530q = m18530q(i9);
        c5590a.f16891a.setSelected(zM18530q);
        RelativeLayout relativeLayout = c5590a.f16892b;
        if (zM18530q) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        relativeLayout.setVisibility(i10);
    }

    /* renamed from: q */
    public boolean m18530q(int i9) {
        LearningDislike learningDislikeM18527n = m18527n(i9);
        if (learningDislikeM18527n != null && this.f16890b.contains(learningDislikeM18527n.getId())) {
            return true;
        }
        return false;
    }

    /* renamed from: s */
    public void m18532s(int i9) {
        LearningDislike learningDislikeM18527n = m18527n(i9);
        if (learningDislikeM18527n != null) {
            this.f16890b.add(learningDislikeM18527n.getId());
            notifyDataSetChanged();
        }
    }

    /* renamed from: u */
    public void m18534u(int i9) {
        LearningDislike learningDislikeM18527n = m18527n(i9);
        if (learningDislikeM18527n != null) {
            this.f16890b.remove(learningDislikeM18527n.getId());
            notifyDataSetChanged();
        }
    }
}
