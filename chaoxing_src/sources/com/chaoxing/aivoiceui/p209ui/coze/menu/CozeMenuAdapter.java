package com.chaoxing.aivoiceui.p209ui.coze.menu;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.coze.menu.CozeMenuAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeMenuAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<MultiPlatformAgent> f18541a = new ArrayList();

    /* renamed from: b */
    public InterfaceC6106b f18542b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.menu.CozeMenuAdapter$b */
    public interface InterfaceC6106b {
        /* renamed from: h7 */
        void mo21657h7(MultiPlatformAgent multiPlatformAgent);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.coze.menu.CozeMenuAdapter$a */
    public static class C6105a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f18543a;

        /* renamed from: b */
        public TextView f18544b;

        /* renamed from: c */
        public TextView f18545c;

        /* renamed from: d */
        public TextView f18546d;

        public C6105a(@NonNull View view) {
            super(view);
            this.f18543a = (ImageView) view.findViewById(C5947R.id.iv_menu_logo);
            this.f18544b = (TextView) view.findViewById(C5947R.id.tv_menu_title);
            this.f18545c = (TextView) view.findViewById(C5947R.id.tv_menu_desc);
            this.f18546d = (TextView) view.findViewById(C5947R.id.tv_cur_use);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18541a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C6105a(LayoutInflater.from(viewGroup.getContext()).inflate(C5947R.layout.cxai_coze_item_menu, viewGroup, false));
    }

    /* renamed from: p */
    public void m21655p(List<MultiPlatformAgent> list) {
        this.f18541a.clear();
        if (list != null) {
            this.f18541a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m21656q(InterfaceC6106b interfaceC6106b) {
        this.f18542b = interfaceC6106b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m21653n(CozeMenuAdapter cozeMenuAdapter, MultiPlatformAgent multiPlatformAgent, View view) {
        cozeMenuAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6106b interfaceC6106b = cozeMenuAdapter.f18542b;
        if (interfaceC6106b != null) {
            interfaceC6106b.mo21657h7(multiPlatformAgent);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public final void m21654o(C6105a c6105a, final MultiPlatformAgent multiPlatformAgent) {
        int i11;
        if (TextUtils.isEmpty(multiPlatformAgent.getIconUrl())) {
            ComponentCallbacks2C5403c.m17354E(c6105a.itemView.getContext()).mo17512p(Integer.valueOf(C5947R.drawable.cxai_ic_chat_robot_avatar)).m17547m1(c6105a.f18543a);
        } else {
            ComponentCallbacks2C5403c.m17354E(c6105a.itemView.getContext()).load(multiPlatformAgent.getIconUrl()).mo18336x0(C5947R.drawable.cxai_ic_chat_robot_avatar).mo18337y(C5947R.drawable.cxai_ic_chat_robot_avatar).m17547m1(c6105a.f18543a);
        }
        c6105a.f18544b.setText(multiPlatformAgent.getName());
        c6105a.f18545c.setText(multiPlatformAgent.getAgentDesc());
        TextView textView = c6105a.f18545c;
        int i12 = 0;
        if (TextUtils.isEmpty(multiPlatformAgent.getAgentDesc())) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        textView.setVisibility(i11);
        TextView textView2 = c6105a.f18546d;
        if (!multiPlatformAgent.isRobot() || !multiPlatformAgent.isSelected()) {
            i12 = 8;
        }
        textView2.setVisibility(i12);
        c6105a.itemView.setOnClickListener(new View.OnClickListener() { // from class: f8.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CozeMenuAdapter.m21653n(this.f127096a, multiPlatformAgent, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C6105a) {
            m21654o((C6105a) viewHolder, this.f18541a.get(i11));
        }
    }
}
