package com.chaoxing.mobile.mobileoa.approval;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ApprovalRVAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<ApprovalInfo> f61455a = new ArrayList();

    /* renamed from: b */
    public List<InterfaceC17196d> f61456b = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ApprovalInfo> list = this.f61455a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        ApprovalInfo approvalInfo = this.f61455a.get(position);
        for (InterfaceC17196d interfaceC17196d : this.f61456b) {
            if (interfaceC17196d.mo66701c(approvalInfo)) {
                return this.f61456b.indexOf(interfaceC17196d);
            }
        }
        throw new RuntimeException("没有找到可以处理的委托Adapter");
    }

    /* renamed from: n */
    public void m66691n(InterfaceC17196d delegateAdapter) {
        this.f61456b.add(delegateAdapter);
    }

    /* renamed from: o */
    public void m66692o(List<ApprovalInfo> dataItems) {
        this.f61455a = dataItems;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return this.f61456b.get(viewType).mo66700b(parent, viewType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        this.f61456b.get(holder.getItemViewType()).mo66699a(holder, position, this.f61455a.get(position));
    }
}
