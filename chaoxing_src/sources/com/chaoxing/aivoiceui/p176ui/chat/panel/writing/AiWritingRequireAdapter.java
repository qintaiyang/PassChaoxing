package com.chaoxing.aivoiceui.p176ui.chat.panel.writing;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.data.AiWritingRequire;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.writing.AiWritingRequireAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWritingRequireAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiWritingRequire> f16548a = new ArrayList();

    /* renamed from: b */
    public InterfaceC5537b f16549b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.AiWritingRequireAdapter$b */
    public interface InterfaceC5537b {
        /* renamed from: a */
        void mo18117a(View view, AiWritingRequire aiWritingRequire);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.writing.AiWritingRequireAdapter$a */
    public static class C5536a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f16550a;

        /* renamed from: b */
        public TextView f16551b;

        public C5536a(@NonNull View view) {
            super(view);
            this.f16550a = (TextView) view.findViewById(C5421R.id.tv_require);
            this.f16551b = (TextView) view.findViewById(C5421R.id.tv_option);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16548a.size();
    }

    /* renamed from: o */
    public final void m18113o(C5536a c5536a, int i9) {
        final AiWritingRequire aiWritingRequire = this.f16548a.get(i9);
        c5536a.f16550a.setText(aiWritingRequire.getName());
        String strM18114p = m18114p(aiWritingRequire);
        c5536a.f16551b.setText(strM18114p);
        c5536a.f16551b.setVisibility(TextUtils.isEmpty(strM18114p) ? 8 : 0);
        c5536a.itemView.setOnClickListener(new View.OnClickListener() { // from class: y7.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiWritingRequireAdapter.m18112n(this.f24283a, aiWritingRequire, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5536a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_writing_require, viewGroup, false));
    }

    /* renamed from: q */
    public void m18115q(List<AiWritingRequire> list) {
        this.f16548a.clear();
        if (list != null) {
            this.f16548a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: r */
    public void m18116r(InterfaceC5537b interfaceC5537b) {
        this.f16549b = interfaceC5537b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m18112n(AiWritingRequireAdapter aiWritingRequireAdapter, AiWritingRequire aiWritingRequire, View view) {
        aiWritingRequireAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5537b interfaceC5537b = aiWritingRequireAdapter.f16549b;
        if (interfaceC5537b != null) {
            interfaceC5537b.mo18117a(view, aiWritingRequire);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (viewHolder instanceof C5536a) {
            m18113o((C5536a) viewHolder, i9);
        }
    }

    /* renamed from: p */
    public String m18114p(AiWritingRequire aiWritingRequire) {
        List<String> options = aiWritingRequire.getOptions();
        if (aiWritingRequire.getSelectedPos() >= 0 && aiWritingRequire.getSelectedPos() < options.size()) {
            return options.get(aiWritingRequire.getSelectedPos());
        }
        return null;
    }
}
