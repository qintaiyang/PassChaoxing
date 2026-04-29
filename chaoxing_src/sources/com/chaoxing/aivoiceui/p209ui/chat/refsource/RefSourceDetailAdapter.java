package com.chaoxing.aivoiceui.p209ui.chat.refsource;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.platform.robot.model.RobotRefSource;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RefSourceDetailAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<RobotRefSource> f18305a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceDetailAdapter$a */
    public static class C6068a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18306a;

        /* renamed from: b */
        public TextView f18307b;

        public C6068a(@NonNull View view) {
            super(view);
            this.f18306a = (TextView) view.findViewById(C5947R.id.tv_title);
            this.f18307b = (TextView) view.findViewById(C5947R.id.tv_content);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18305a.size();
    }

    /* renamed from: n */
    public void m21406n(List<RobotRefSource> list) {
        this.f18305a.clear();
        if (list != null) {
            this.f18305a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6068a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_ref_source_detail, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C6068a c6068a = (C6068a) viewHolder;
        RobotRefSource robotRefSource = this.f18305a.get(i11);
        c6068a.f18306a.setText(String.format(c6068a.itemView.getContext().getString(C5947R.string.cxai_ref_source_fragment), Integer.valueOf(i11 + 1)));
        c6068a.f18307b.setText(robotRefSource.getContent());
    }
}
