package com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FileOptionAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<String> f18243a = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.tool.display.FileOptionAdapter$a */
    public static class C6059a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18244a;

        public C6059a(@NonNull View view) {
            super(view);
            this.f18244a = (TextView) view.findViewById(C5947R.id.tv_option);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18243a.size();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: n */
    public void m21316n(List<String> list) {
        this.f18243a.clear();
        if (list != null) {
            this.f18243a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6059a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_file_option, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        ((C6059a) viewHolder).f18244a.setText(String.format("“%s”", this.f18243a.get(i11)));
    }
}
