package com.chaoxing.aivoiceui.p209ui.chat.panel.writing;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.data.AiWritingType;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.writing.AiWritingTypeAdapter;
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
    public final List<AiWritingType> f18279a = new ArrayList();

    /* renamed from: b */
    public InterfaceC6065b f18280b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.AiWritingTypeAdapter$b */
    public interface InterfaceC6065b {
        /* renamed from: a */
        void mo21374a(AiWritingType aiWritingType);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.AiWritingTypeAdapter$a */
    public static class C6064a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ShapeTextView f18281a;

        public C6064a(@NonNull View view) {
            super(view);
            this.f18281a = (ShapeTextView) view.findViewById(C5947R.id.tv_type);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18279a.size();
    }

    /* renamed from: o */
    public final void m21369o(C6064a c6064a, int i11) {
        final AiWritingType aiWritingType = this.f18279a.get(i11);
        c6064a.f18281a.setText(aiWritingType.getType());
        c6064a.f18281a.setSelected(aiWritingType.isSelected());
        c6064a.itemView.setOnClickListener(new View.OnClickListener() { // from class: y7.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiWritingTypeAdapter.m21368n(this.f151030a, aiWritingType, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6064a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_writing_type, viewGroup, false));
    }

    /* renamed from: p */
    public List<AiWritingType> m21370p() {
        return this.f18279a;
    }

    /* renamed from: q */
    public AiWritingType m21371q() {
        for (AiWritingType aiWritingType : this.f18279a) {
            if (aiWritingType.isSelected()) {
                return aiWritingType;
            }
        }
        return null;
    }

    /* renamed from: r */
    public void m21372r(List<AiWritingType> list) {
        this.f18279a.clear();
        if (list != null) {
            this.f18279a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m21373s(InterfaceC6065b interfaceC6065b) {
        this.f18280b = interfaceC6065b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m21368n(AiWritingTypeAdapter aiWritingTypeAdapter, AiWritingType aiWritingType, View view) {
        aiWritingTypeAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6065b interfaceC6065b = aiWritingTypeAdapter.f18280b;
        if (interfaceC6065b != null) {
            interfaceC6065b.mo21374a(aiWritingType);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C6064a) {
            m21369o((C6064a) viewHolder, i11);
        }
    }
}
