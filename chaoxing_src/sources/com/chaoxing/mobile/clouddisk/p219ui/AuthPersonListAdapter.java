package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.UnitPerson;
import com.chaoxing.reserveseat.C23985R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AuthPersonListAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a */
    public Context f35227a;

    /* renamed from: b */
    public List<UnitPerson> f35228b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f35229a;

        /* renamed from: b */
        public RoundedImageView f35230b;

        /* renamed from: c */
        public TextView f35231c;

        /* renamed from: d */
        public TextView f35232d;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.f35229a = (TextView) itemView.findViewById(C8207R.id.tvTitle);
            this.f35230b = (RoundedImageView) itemView.findViewById(C8207R.id.ivLogo);
            this.f35231c = (TextView) itemView.findViewById(C8207R.id.tvLogo);
            this.f35232d = (TextView) itemView.findViewById(C8207R.id.tvTag);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<UnitPerson> list = this.f35228b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public UnitPerson m39782n(int position) {
        List<UnitPerson> list = this.f35228b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: o */
    public void m39783o(@NonNull ViewHolder viewHolder, int i11) {
        UnitPerson unitPerson = this.f35228b.get(i11);
        if (C0264s.m968a(viewHolder)) {
            m39786r(unitPerson, viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ViewHolder(LayoutInflater.from(this.f35227a).inflate(C8207R.layout.item_auth_person, (ViewGroup) null));
    }

    /* renamed from: q */
    public void m39785q(List<UnitPerson> authSettings) {
        this.f35228b.clear();
        this.f35228b.addAll(authSettings);
        notifyDataSetChanged();
    }

    public AuthPersonListAdapter(Context context) {
        this.f35227a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m39783o((ViewHolder) viewHolder, i11);
    }

    /* renamed from: r */
    public final void m39786r(UnitPerson item, ViewHolder holder) {
        holder.f35229a.setText(item.getName());
        if (item.getRole() == UnitPerson.RoleType.CREATOR.ordinal()) {
            holder.f35232d.setVisibility(0);
            holder.f35232d.setText(this.f35227a.getString(C8207R.string.unit_cloud_creator));
        } else {
            holder.f35232d.setText("");
            holder.f35231c.setBackground(this.f35227a.getResources().getDrawable(C23985R.drawable.blue_solid_corner_0099ff));
            holder.f35232d.setVisibility(8);
        }
        if (item.getRole() == UnitPerson.RoleType.UNIT_MEMBER.ordinal()) {
            holder.f35231c.setText("单位");
            holder.f35231c.setVisibility(0);
            holder.f35230b.setVisibility(8);
            return;
        }
        if (item.getRole() == UnitPerson.RoleType.DEPARTMENT.ordinal()) {
            holder.f35231c.setText("部门");
            holder.f35231c.setVisibility(0);
            holder.f35230b.setVisibility(8);
        } else {
            if (item.getRole() == UnitPerson.RoleType.WFW_MANAGER.ordinal()) {
                holder.f35229a.setText(this.f35227a.getString(C8207R.string.validate_group_wfwmang));
                holder.f35231c.setText("");
                holder.f35231c.setBackground(this.f35227a.getResources().getDrawable(C8207R.drawable.ic_author_manager));
                holder.f35231c.setVisibility(0);
                holder.f35230b.setVisibility(8);
                return;
            }
            holder.f35230b.setVisibility(0);
            holder.f35231c.setVisibility(8);
            C26119y.m106942q(this.f35227a, item.getProfilePic(), holder.f35230b, C8207R.drawable.default_head);
        }
    }
}
