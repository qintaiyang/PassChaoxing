package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.group.bean.GroupAdMapBean;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupAdmapAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f51528a;

    /* renamed from: b */
    public LayoutInflater f51529b;

    /* renamed from: c */
    public List<GroupAdMapBean> f51530c;

    /* renamed from: d */
    public int f51531d = 8;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupAdmapAdapter$a */
    public class C14829a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f51532a;

        /* renamed from: b */
        public TextView f51533b;

        /* renamed from: c */
        public TextView f51534c;

        /* renamed from: d */
        public ImageView f51535d;

        public C14829a(@NonNull View itemView) {
            super(itemView);
            this.f51532a = (ImageView) itemView.findViewById(C8207R.id.iv_logo);
            this.f51533b = (TextView) itemView.findViewById(C8207R.id.item_content);
            this.f51534c = (TextView) itemView.findViewById(C8207R.id.item_date_time);
            this.f51535d = (ImageView) itemView.findViewById(C8207R.id.item_sort);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f51530c.size();
    }

    /* renamed from: n */
    public GroupAdMapBean m57288n(int position) {
        return this.f51530c.get(position);
    }

    /* renamed from: o */
    public final void m57289o(C14829a holder, GroupAdMapBean item) {
        ComponentCallbacks2C5403c.m17354E(this.f51528a).load(item.getAppImgUrl()).m17547m1(holder.f51532a);
        holder.f51533b.setText(item.getTitle());
        holder.f51534c.setText(C10025l.m38273f(item.getUpdateTime()));
        holder.f51535d.setVisibility(this.f51531d);
        holder.f51535d.setOnClickListener(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C14829a(this.f51529b.inflate(C8207R.layout.group_ad_map_item, parent, false));
    }

    /* renamed from: p */
    public void m57290p(int visible) {
        this.f51531d = visible;
    }

    public GroupAdmapAdapter(Context context, List<GroupAdMapBean> list) {
        this.f51528a = context;
        this.f51530c = list;
        this.f51529b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        GroupAdMapBean groupAdMapBeanM57288n = m57288n(position);
        if (holder instanceof C14829a) {
            m57289o((C14829a) holder, groupAdMapBeanM57288n);
        }
    }
}
