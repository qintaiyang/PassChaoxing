package com.chaoxing.aivoiceui.p209ui.learning.feedback;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.platform.learning.model.LearningDislike;
import com.chaoxing.aivoiceui.C5947R;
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
    public final List<LearningDislike> f18616a = new ArrayList();

    /* renamed from: b */
    public final List<String> f18617b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.feedback.LearningFeedbackOptionAdapter$a */
    public static class C6116a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18618a;

        /* renamed from: b */
        public RelativeLayout f18619b;

        public C6116a(@NonNull View view) {
            super(view);
            this.f18618a = (TextView) view.findViewById(C5947R.id.tv_option);
            this.f18619b = (RelativeLayout) view.findViewById(C5947R.id.rl_checked);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18616a.size();
    }

    /* renamed from: n */
    public LearningDislike m21774n(int i11) {
        if (i11 < 0 || i11 >= this.f18616a.size()) {
            return null;
        }
        return this.f18616a.get(i11);
    }

    /* renamed from: o */
    public List<String> m21775o() {
        return this.f18617b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6116a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_learning_item_feedback_option, viewGroup, false));
    }

    /* renamed from: p */
    public String m21776p() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.f18617b.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(",");
        }
        String string = sb2.toString();
        return string.endsWith(",") ? string.substring(0, string.length() - 1) : string;
    }

    /* renamed from: r */
    public boolean m21778r(LearningDislike learningDislike) {
        return learningDislike != null && this.f18617b.contains(learningDislike.getId());
    }

    /* renamed from: t */
    public void m21780t(List<LearningDislike> list) {
        this.f18616a.clear();
        if (list != null) {
            this.f18616a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        int i12;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C6116a c6116a = (C6116a) viewHolder;
        c6116a.f18618a.setText(this.f18616a.get(i11).getDislikeReason());
        boolean zM21777q = m21777q(i11);
        c6116a.f18618a.setSelected(zM21777q);
        RelativeLayout relativeLayout = c6116a.f18619b;
        if (zM21777q) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        relativeLayout.setVisibility(i12);
    }

    /* renamed from: q */
    public boolean m21777q(int i11) {
        LearningDislike learningDislikeM21774n = m21774n(i11);
        if (learningDislikeM21774n != null && this.f18617b.contains(learningDislikeM21774n.getId())) {
            return true;
        }
        return false;
    }

    /* renamed from: s */
    public void m21779s(int i11) {
        LearningDislike learningDislikeM21774n = m21774n(i11);
        if (learningDislikeM21774n != null) {
            this.f18617b.add(learningDislikeM21774n.getId());
            notifyDataSetChanged();
        }
    }

    /* renamed from: u */
    public void m21781u(int i11) {
        LearningDislike learningDislikeM21774n = m21774n(i11);
        if (learningDislikeM21774n != null) {
            this.f18617b.remove(learningDislikeM21774n.getId());
            notifyDataSetChanged();
        }
    }
}
