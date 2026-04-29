package com.chaoxing.mobile.note.p238ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicRecommendListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<DynamicRecommend> f65549a = new ArrayList();

    /* renamed from: b */
    public ShareDynamicRecommendItemView.InterfaceC18916a f65550b;

    /* renamed from: c */
    public Context f65551c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicRecommendListAdapter$a */
    public class C18207a extends RecyclerView.ViewHolder {
        public C18207a(View itemView) {
            super(itemView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f65549a.size();
    }

    /* renamed from: n */
    public void m71311n(ShareDynamicRecommendItemView.InterfaceC18916a joinGroupListener) {
        this.f65550b = joinGroupListener;
    }

    /* renamed from: o */
    public void m71312o(List<DynamicRecommend> list) {
        this.f65549a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new C18207a(new ShareDynamicRecommendItemView(this.f65551c));
    }

    public ShareDynamicRecommendListAdapter(Context context) {
        this.f65551c = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        DynamicRecommend dynamicRecommend = this.f65549a.get(position);
        ShareDynamicRecommendItemView shareDynamicRecommendItemView = (ShareDynamicRecommendItemView) holder.itemView;
        shareDynamicRecommendItemView.setDynamicRecommendInfo(dynamicRecommend);
        shareDynamicRecommendItemView.setJoinGroupListener(this.f65550b);
    }
}
