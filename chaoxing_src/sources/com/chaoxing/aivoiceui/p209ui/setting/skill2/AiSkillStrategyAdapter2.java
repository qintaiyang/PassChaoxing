package com.chaoxing.aivoiceui.p209ui.setting.skill2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.persistent.find.bean.AiSkillStrategy;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.setting.skill2.AiSkillStrategyAdapter2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSkillStrategyAdapter2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiSkillStrategy> f18770a = new ArrayList();

    /* renamed from: b */
    public InterfaceC6133b f18771b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.skill2.AiSkillStrategyAdapter2$b */
    public interface InterfaceC6133b {
        /* renamed from: V2 */
        void mo21991V2(AiSkillStrategy aiSkillStrategy, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.skill2.AiSkillStrategyAdapter2$a */
    public static class C6132a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f18772a;

        /* renamed from: b */
        public View f18773b;

        public C6132a(@NonNull View view) {
            super(view);
            this.f18772a = (TextView) view.findViewById(C5947R.id.tv_skill);
            this.f18773b = view.findViewById(C5947R.id.view_divider);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18770a.size();
    }

    /* renamed from: o */
    public final void m21988o(C6132a c6132a, final int i11) {
        final AiSkillStrategy aiSkillStrategy = this.f18770a.get(i11);
        c6132a.f18772a.setText(aiSkillStrategy.getTitle());
        c6132a.f18773b.setVisibility(0);
        c6132a.itemView.setPadding(0, 0, 0, i11 == getItemCount() + (-1) ? (int) C5659d.m18810a(c6132a.itemView.getContext(), 15.0f) : 0);
        c6132a.itemView.setOnClickListener(new View.OnClickListener() { // from class: s8.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiSkillStrategyAdapter2.m21987n(this.f145934a, aiSkillStrategy, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6132a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_item_skill_strategy, viewGroup, false));
    }

    /* renamed from: p */
    public void m21989p(List<AiSkillStrategy> list) {
        this.f18770a.clear();
        if (list != null) {
            this.f18770a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m21990q(InterfaceC6133b interfaceC6133b) {
        this.f18771b = interfaceC6133b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m21987n(AiSkillStrategyAdapter2 aiSkillStrategyAdapter2, AiSkillStrategy aiSkillStrategy, int i11, View view) {
        aiSkillStrategyAdapter2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6133b interfaceC6133b = aiSkillStrategyAdapter2.f18771b;
        if (interfaceC6133b != null) {
            interfaceC6133b.mo21991V2(aiSkillStrategy, i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C6132a) {
            m21988o((C6132a) viewHolder, i11);
        }
    }
}
