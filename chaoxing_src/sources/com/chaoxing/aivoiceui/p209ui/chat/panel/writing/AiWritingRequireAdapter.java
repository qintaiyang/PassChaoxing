package com.chaoxing.aivoiceui.p209ui.chat.panel.writing;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.data.AiWritingRequire;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.writing.AiWritingRequireAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWritingRequireAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiWritingRequire> f18275a = new ArrayList();

    /* renamed from: b */
    public InterfaceC6063b f18276b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.AiWritingRequireAdapter$b */
    public interface InterfaceC6063b {
        /* renamed from: a */
        void mo21367a(View view, AiWritingRequire aiWritingRequire);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.AiWritingRequireAdapter$a */
    public static class C6062a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18277a;

        /* renamed from: b */
        public TextView f18278b;

        public C6062a(@NonNull View view) {
            super(view);
            this.f18277a = (TextView) view.findViewById(C5947R.id.tv_require);
            this.f18278b = (TextView) view.findViewById(C5947R.id.tv_option);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18275a.size();
    }

    /* renamed from: o */
    public final void m21363o(C6062a c6062a, int i11) {
        final AiWritingRequire aiWritingRequire = this.f18275a.get(i11);
        c6062a.f18277a.setText(aiWritingRequire.getName());
        String strM21364p = m21364p(aiWritingRequire);
        c6062a.f18278b.setText(strM21364p);
        c6062a.f18278b.setVisibility(TextUtils.isEmpty(strM21364p) ? 8 : 0);
        c6062a.itemView.setOnClickListener(new View.OnClickListener() { // from class: y7.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiWritingRequireAdapter.m21362n(this.f151028a, aiWritingRequire, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6062a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_writing_require, viewGroup, false));
    }

    /* renamed from: q */
    public void m21365q(List<AiWritingRequire> list) {
        this.f18275a.clear();
        if (list != null) {
            this.f18275a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: r */
    public void m21366r(InterfaceC6063b interfaceC6063b) {
        this.f18276b = interfaceC6063b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m21362n(AiWritingRequireAdapter aiWritingRequireAdapter, AiWritingRequire aiWritingRequire, View view) {
        aiWritingRequireAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6063b interfaceC6063b = aiWritingRequireAdapter.f18276b;
        if (interfaceC6063b != null) {
            interfaceC6063b.mo21367a(view, aiWritingRequire);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C6062a) {
            m21363o((C6062a) viewHolder, i11);
        }
    }

    /* renamed from: p */
    public String m21364p(AiWritingRequire aiWritingRequire) {
        List<String> options = aiWritingRequire.getOptions();
        if (aiWritingRequire.getSelectedPos() >= 0 && aiWritingRequire.getSelectedPos() < options.size()) {
            return options.get(aiWritingRequire.getSelectedPos());
        }
        return null;
    }
}
