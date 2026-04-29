package com.chaoxing.aivoiceui.p176ui.coze.menu;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.coze.menu.CozeMenuAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeMenuAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<MultiPlatformAgent> f16814a = new ArrayList();

    /* renamed from: b */
    public InterfaceC5580b f16815b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.menu.CozeMenuAdapter$b */
    public interface InterfaceC5580b {
        /* renamed from: h7 */
        void mo18408h7(MultiPlatformAgent multiPlatformAgent);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.menu.CozeMenuAdapter$a */
    public static class C5579a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f16816a;

        /* renamed from: b */
        public TextView f16817b;

        /* renamed from: c */
        public TextView f16818c;

        /* renamed from: d */
        public TextView f16819d;

        public C5579a(@NonNull View view) {
            super(view);
            this.f16816a = (ImageView) view.findViewById(C5421R.id.iv_menu_logo);
            this.f16817b = (TextView) view.findViewById(C5421R.id.tv_menu_title);
            this.f16818c = (TextView) view.findViewById(C5421R.id.tv_menu_desc);
            this.f16819d = (TextView) view.findViewById(C5421R.id.tv_cur_use);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16814a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i9) {
        return new C5579a(LayoutInflater.from(viewGroup.getContext()).inflate(C5421R.layout.cxai_coze_item_menu, viewGroup, false));
    }

    /* renamed from: p */
    public void m18406p(List<MultiPlatformAgent> list) {
        this.f16814a.clear();
        if (list != null) {
            this.f16814a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m18407q(InterfaceC5580b interfaceC5580b) {
        this.f16815b = interfaceC5580b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m18404n(CozeMenuAdapter cozeMenuAdapter, MultiPlatformAgent multiPlatformAgent, View view) {
        cozeMenuAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5580b interfaceC5580b = cozeMenuAdapter.f16815b;
        if (interfaceC5580b != null) {
            interfaceC5580b.mo18408h7(multiPlatformAgent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public final void m18405o(C5579a c5579a, final MultiPlatformAgent multiPlatformAgent) {
        int i9;
        if (TextUtils.isEmpty(multiPlatformAgent.getIconUrl())) {
            ComponentCallbacks2C4877c.m14084E(c5579a.itemView.getContext()).mo14242p(Integer.valueOf(C5421R.drawable.cxai_ic_chat_robot_avatar)).m14277m1(c5579a.f16816a);
        } else {
            ComponentCallbacks2C4877c.m14084E(c5579a.itemView.getContext()).load(multiPlatformAgent.getIconUrl()).m15066x0(C5421R.drawable.cxai_ic_chat_robot_avatar).m15067y(C5421R.drawable.cxai_ic_chat_robot_avatar).m14277m1(c5579a.f16816a);
        }
        c5579a.f16817b.setText(multiPlatformAgent.getName());
        c5579a.f16818c.setText(multiPlatformAgent.getAgentDesc());
        TextView textView = c5579a.f16818c;
        int i10 = 0;
        if (TextUtils.isEmpty(multiPlatformAgent.getAgentDesc())) {
            i9 = 8;
        } else {
            i9 = 0;
        }
        textView.setVisibility(i9);
        TextView textView2 = c5579a.f16819d;
        if (!multiPlatformAgent.isRobot() || !multiPlatformAgent.isSelected()) {
            i10 = 8;
        }
        textView2.setVisibility(i10);
        c5579a.itemView.setOnClickListener(new View.OnClickListener() { // from class: f8.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CozeMenuAdapter.m18404n(this.f18442a, multiPlatformAgent, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i9) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i9);
        if (viewHolder instanceof C5579a) {
            m18405o((C5579a) viewHolder, this.f16814a.get(i9));
        }
    }
}
