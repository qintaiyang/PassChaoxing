package com.chaoxing.aivoiceui.p176ui.chat.panel.writing;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.data.AiWritingType;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.writing.AiWritingTypeAdapter;
import com.hjq.shape.view.ShapeTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWritingTypeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiWritingType> f16552a = new ArrayList();

    /* renamed from: b */
    public InterfaceC5539b f16553b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.AiWritingTypeAdapter$b */
    public interface InterfaceC5539b {
        /* renamed from: a */
        void mo18124a(AiWritingType aiWritingType);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.AiWritingTypeAdapter$a */
    public static class C5538a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ShapeTextView f16554a;

        public C5538a(@NonNull View view) {
            super(view);
            this.f16554a = view.findViewById(C5421R.id.tv_type);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16552a.size();
    }

    /* renamed from: o */
    public final void m18119o(C5538a c5538a, int i9) {
        final AiWritingType aiWritingType = this.f16552a.get(i9);
        c5538a.f16554a.setText(aiWritingType.getType());
        c5538a.f16554a.setSelected(aiWritingType.isSelected());
        c5538a.itemView.setOnClickListener(new View.OnClickListener() { // from class: y7.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiWritingTypeAdapter.m18118n(this.f24285a, aiWritingType, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5538a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_writing_type, viewGroup, false));
    }

    /* renamed from: p */
    public List<AiWritingType> m18120p() {
        return this.f16552a;
    }

    /* renamed from: q */
    public AiWritingType m18121q() {
        for (AiWritingType aiWritingType : this.f16552a) {
            if (aiWritingType.isSelected()) {
                return aiWritingType;
            }
        }
        return null;
    }

    /* renamed from: r */
    public void m18122r(List<AiWritingType> list) {
        this.f16552a.clear();
        if (list != null) {
            this.f16552a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m18123s(InterfaceC5539b interfaceC5539b) {
        this.f16553b = interfaceC5539b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m18118n(AiWritingTypeAdapter aiWritingTypeAdapter, AiWritingType aiWritingType, View view) {
        aiWritingTypeAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5539b interfaceC5539b = aiWritingTypeAdapter.f16553b;
        if (interfaceC5539b != null) {
            interfaceC5539b.mo18124a(aiWritingType);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (viewHolder instanceof C5538a) {
            m18119o((C5538a) viewHolder, i9);
        }
    }
}
