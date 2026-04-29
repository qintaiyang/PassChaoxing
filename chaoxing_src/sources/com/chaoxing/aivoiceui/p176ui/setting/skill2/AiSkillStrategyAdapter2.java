package com.chaoxing.aivoiceui.p176ui.setting.skill2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.persistent.find.bean.AiSkillStrategy;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.setting.skill2.AiSkillStrategyAdapter2;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSkillStrategyAdapter2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AiSkillStrategy> f17043a = new ArrayList();

    /* renamed from: b */
    public InterfaceC5607b f17044b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.skill2.AiSkillStrategyAdapter2$b */
    public interface InterfaceC5607b {
        /* renamed from: V2 */
        void mo18752V2(AiSkillStrategy aiSkillStrategy, int i9);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.setting.skill2.AiSkillStrategyAdapter2$a */
    public static class C5606a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f17045a;

        /* renamed from: b */
        public View f17046b;

        public C5606a(@NonNull View view) {
            super(view);
            this.f17045a = (TextView) view.findViewById(C5421R.id.tv_skill);
            this.f17046b = view.findViewById(C5421R.id.view_divider);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f17043a.size();
    }

    /* renamed from: o */
    public final void m18749o(C5606a c5606a, final int i9) {
        final AiSkillStrategy aiSkillStrategy = this.f17043a.get(i9);
        c5606a.f17045a.setText(aiSkillStrategy.getTitle());
        c5606a.f17046b.setVisibility(0);
        c5606a.itemView.setPadding(0, 0, 0, i9 == getItemCount() + (-1) ? (int) C5133d.m15540a(c5606a.itemView.getContext(), 15.0f) : 0);
        c5606a.itemView.setOnClickListener(new View.OnClickListener() { // from class: s8.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiSkillStrategyAdapter2.m18748n(this.f22643a, aiSkillStrategy, i9, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5606a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_item_skill_strategy, viewGroup, false));
    }

    /* renamed from: p */
    public void m18750p(List<AiSkillStrategy> list) {
        this.f17043a.clear();
        if (list != null) {
            this.f17043a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m18751q(InterfaceC5607b interfaceC5607b) {
        this.f17044b = interfaceC5607b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m18748n(AiSkillStrategyAdapter2 aiSkillStrategyAdapter2, AiSkillStrategy aiSkillStrategy, int i9, View view) {
        aiSkillStrategyAdapter2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5607b interfaceC5607b = aiSkillStrategyAdapter2.f17044b;
        if (interfaceC5607b != null) {
            interfaceC5607b.mo18752V2(aiSkillStrategy, i9);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (viewHolder instanceof C5606a) {
            m18749o((C5606a) viewHolder, i9);
        }
    }
}
