package com.chaoxing.mobile.study.record.p255ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.record.p255ui.RecentRecordAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecentRecordAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f83754a;

    /* renamed from: b */
    public List<ResourceLog> f83755b = new ArrayList();

    /* renamed from: c */
    public InterfaceC22671a f83756c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.record.ui.RecentRecordAdapter$a */
    public interface InterfaceC22671a {
        /* renamed from: a */
        void mo90775a(ResourceLog record, int topSign);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ResourceLog> list = this.f83755b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* renamed from: o */
    public ResourceLog m90782o(int position) {
        if (position < 0 || position >= this.f83755b.size()) {
            return null;
        }
        return this.f83755b.get(position);
    }

    /* renamed from: p */
    public void m90783p(ResourceLog resourceLog) {
        int iIndexOf = this.f83755b.indexOf(resourceLog);
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf);
        }
    }

    /* renamed from: q */
    public void m90784q(InterfaceC22671a adapterCallback) {
        this.f83756c = adapterCallback;
    }

    /* renamed from: s */
    public void m90785s(final List<ResourceLog> recordList) {
        this.f83755b.clear();
        if (recordList != null) {
            this.f83755b.addAll(recordList);
        }
        notifyDataSetChanged();
    }

    public RecentRecordAdapter(Context context) {
        this.f83754a = context;
        setHasStableIds(true);
    }

    /* renamed from: n */
    public static /* synthetic */ void m90780n(RecentRecordAdapter recentRecordAdapter, ResourceLog resourceLog, View view) {
        recentRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC22671a interfaceC22671a = recentRecordAdapter.f83756c;
        if (interfaceC22671a != null) {
            interfaceC22671a.mo90775a(resourceLog, 1);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: r */
    private void m90781r(RecordViewHolder holder, int position) {
        int i11;
        holder.m90840q();
        final ResourceLog resourceLog = this.f83755b.get(position);
        holder.f83771h.setImageResource(C8207R.drawable.ic_main_common_record_top);
        ImageView imageView = holder.f83771h;
        if (resourceLog.getTopSign() == 2) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        imageView.setVisibility(i11);
        if (resourceLog.getTopSign() == 0) {
            holder.f83773j.setVisibility(0);
            holder.f83773j.setImageResource(C8207R.drawable.ic_main_page_add_common);
            holder.f83773j.setOnClickListener(new View.OnClickListener() { // from class: mo.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RecentRecordAdapter.m90780n(this.f139521a, resourceLog, view);
                }
            });
        } else {
            holder.f83773j.setVisibility(8);
            holder.f83773j.setOnClickListener(null);
        }
        holder.m90838j(resourceLog, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        if (m90782o(position) != null) {
            return (r3.getCataid() + r3.getKey()).hashCode();
        }
        return 0L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof RecordViewHolder) {
            m90781r((RecordViewHolder) holder, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RecordViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_recent_record, parent, false));
    }
}
