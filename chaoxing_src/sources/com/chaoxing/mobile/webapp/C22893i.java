package com.chaoxing.mobile.webapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22893i extends RecyclerView.Adapter {

    /* renamed from: a */
    public List<BottomTool> f84521a;

    /* renamed from: b */
    public Context f84522b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.i$a */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f84523a;

        /* renamed from: b */
        public TextView f84524b;

        public a(View itemView) {
            super(itemView);
            this.f84523a = (ImageView) itemView.findViewById(C8207R.id.iv_icon);
            this.f84524b = (TextView) itemView.findViewById(C8207R.id.tv_option);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f84521a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new a(LayoutInflater.from(this.f84522b).inflate(C8207R.layout.item_resource_selector_option, (ViewGroup) null));
    }

    public C22893i(Context context, List<BottomTool> options) {
        this.f84521a = options;
        this.f84522b = context;
    }

    /* renamed from: n */
    public static final int m91893n(Context context, String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    /* renamed from: o */
    public final void m91894o(a holder, BottomTool option) {
        String logo = option.getInfo().getLogo();
        if (logo.contains("http")) {
            C26119y.m106940p(C6759c.m24570a(), logo, holder.f84523a);
        } else {
            holder.f84523a.setImageResource(m91893n(C6759c.m24570a(), logo));
        }
        holder.f84524b.setText(option.getInfo().getTitle());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof a) {
            m91894o((a) holder, this.f84521a.get(position));
        }
    }
}
