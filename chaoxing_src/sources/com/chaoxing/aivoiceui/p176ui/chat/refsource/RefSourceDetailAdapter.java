package com.chaoxing.aivoiceui.p176ui.chat.refsource;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.platform.robot.model.RobotRefSource;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RefSourceDetailAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<RobotRefSource> f16578a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceDetailAdapter$a */
    public static class C5542a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f16579a;

        /* renamed from: b */
        public TextView f16580b;

        public C5542a(@NonNull View view) {
            super(view);
            this.f16579a = (TextView) view.findViewById(C5421R.id.tv_title);
            this.f16580b = (TextView) view.findViewById(C5421R.id.tv_content);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16578a.size();
    }

    /* renamed from: n */
    public void m18156n(List<RobotRefSource> list) {
        this.f16578a.clear();
        if (list != null) {
            this.f16578a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5542a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_ref_source_detail, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        C5542a c5542a = (C5542a) viewHolder;
        RobotRefSource robotRefSource = this.f16578a.get(i9);
        c5542a.f16579a.setText(String.format(c5542a.itemView.getContext().getString(C5421R.string.cxai_ref_source_fragment), Integer.valueOf(i9 + 1)));
        c5542a.f16580b.setText(robotRefSource.getContent());
    }
}
