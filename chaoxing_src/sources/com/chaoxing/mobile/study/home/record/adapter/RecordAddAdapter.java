package com.chaoxing.mobile.study.home.record.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.record.RecordAddFragment;
import com.chaoxing.mobile.study.home.record.adapter.RecordAddAdapter;
import com.chaoxing.mobile.study.home.record.adapter.viewholder.RecordAddViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordAddAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<ResourceLog> f83587a;

    /* renamed from: b */
    public InterfaceC22626a f83588b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.adapter.RecordAddAdapter$a */
    public interface InterfaceC22626a {
        /* renamed from: a */
        void mo90548a(ResourceLog resourceLog, int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 1 ? new C22627b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_record_add_divider, parent, false)) : new RecordAddViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_record_add_grid, parent, false));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.adapter.RecordAddAdapter$b */
    public static class C22627b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f83589a;

        public C22627b(View itemView) {
            super(itemView);
            this.f83589a = (TextView) itemView.findViewById(C8207R.id.tv_divider_left);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ResourceLog> list = this.f83587a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return RecordAddFragment.f83534o.equals(this.f83587a.get(i11).getCataid()) ? 1 : 0;
    }

    /* renamed from: o */
    public final void m90545o(C22627b holder, int position) {
        holder.f83589a.setText(this.f83587a.get(position).getResource().getCataName());
    }

    /* renamed from: p */
    public void m90546p(InterfaceC22626a onRecordAddCallback) {
        this.f83588b = onRecordAddCallback;
    }

    /* renamed from: q */
    public final void m90547q(RecordAddViewHolder holder, final int position) {
        final ResourceLog resourceLog = this.f83587a.get(position);
        holder.m90566j(resourceLog);
        holder.f83603d.setImageResource(resourceLog.getTopSign() > 0 ? C8207R.drawable.ic_record_delete_grid : C8207R.drawable.ic_record_add_grid);
        holder.f83603d.setVisibility(0);
        holder.f83603d.setOnClickListener(new View.OnClickListener() { // from class: fo.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecordAddAdapter.m90544n(this.f127359a, resourceLog, position, view);
            }
        });
    }

    public RecordAddAdapter(List<ResourceLog> recordList) {
        this.f83587a = recordList;
    }

    /* renamed from: n */
    public static /* synthetic */ void m90544n(RecordAddAdapter recordAddAdapter, ResourceLog resourceLog, int i11, View view) {
        recordAddAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22626a interfaceC22626a = recordAddAdapter.f83588b;
        if (interfaceC22626a != null) {
            interfaceC22626a.mo90548a(resourceLog, i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof RecordAddViewHolder) {
            m90547q((RecordAddViewHolder) holder, position);
        } else if (holder instanceof C22627b) {
            m90545o((C22627b) holder, position);
        }
    }
}
