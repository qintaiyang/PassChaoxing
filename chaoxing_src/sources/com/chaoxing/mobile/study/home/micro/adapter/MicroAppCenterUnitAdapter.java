package com.chaoxing.mobile.study.home.micro.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.micro.adapter.MicroAppCenterUnitAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroAppCenterUnitAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<InviteCode> f83472a = new ArrayList();

    /* renamed from: b */
    public int f83473b;

    /* renamed from: c */
    public InterfaceC22596a f83474c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.adapter.MicroAppCenterUnitAdapter$a */
    public interface InterfaceC22596a {
        /* renamed from: f0 */
        void mo90352f0(InviteCode code, int position);
    }

    /* renamed from: q */
    public int m90377q(InviteCode inviteCode) {
        if (inviteCode == null) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f83472a.size(); i11++) {
            if (TextUtils.equals(this.f83472a.get(i11).getDwcode(), inviteCode.getDwcode())) {
                return i11;
            }
        }
        return -1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.adapter.MicroAppCenterUnitAdapter$b */
    public static class C22597b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f83475a;

        /* renamed from: b */
        public TextView f83476b;

        public C22597b(@NonNull View itemView) {
            super(itemView);
            this.f83475a = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f83476b = (TextView) itemView.findViewById(C8207R.id.tv_code);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f83472a.size();
    }

    /* renamed from: o */
    public final void m90375o(C22597b holder, final int position) {
        final InviteCode inviteCode = this.f83472a.get(position);
        holder.f83475a.setText(inviteCode.getDisplayname());
        holder.f83476b.setText(inviteCode.getDwcode());
        holder.f83476b.setVisibility(inviteCode.getIsshowcode() == 1 ? 0 : 8);
        holder.f83475a.setTextColor(position == this.f83473b ? -16737793 : -13421773);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: co.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MicroAppCenterUnitAdapter.m90374n(this.f6901a, position, inviteCode, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22597b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_micro_app_center_unit, parent, false));
    }

    /* renamed from: p */
    public List<InviteCode> m90376p() {
        return this.f83472a;
    }

    /* renamed from: r */
    public void m90378r(List<InviteCode> dataList) {
        this.f83472a.clear();
        if (dataList != null) {
            this.f83472a.addAll(dataList);
        }
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m90379s(InterfaceC22596a onItemClickListener) {
        this.f83474c = onItemClickListener;
    }

    /* renamed from: t */
    public void m90380t(int index) {
        this.f83473b = index;
    }

    /* renamed from: n */
    public static /* synthetic */ void m90374n(MicroAppCenterUnitAdapter microAppCenterUnitAdapter, int i11, InviteCode inviteCode, View view) {
        microAppCenterUnitAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (i11 == microAppCenterUnitAdapter.f83473b) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        InterfaceC22596a interfaceC22596a = microAppCenterUnitAdapter.f83474c;
        if (interfaceC22596a != null) {
            interfaceC22596a.mo90352f0(inviteCode, i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C22597b) {
            m90375o((C22597b) holder, position);
        }
    }
}
