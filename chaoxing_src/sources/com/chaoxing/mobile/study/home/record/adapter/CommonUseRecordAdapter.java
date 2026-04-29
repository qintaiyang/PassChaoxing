package com.chaoxing.mobile.study.home.record.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.record.p255ui.RecordViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CommonUseRecordAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<ResourceLog> f83583a = new ArrayList();

    /* renamed from: n */
    private void m90530n(RecordViewHolder holder, int position) {
        ResourceLog resourceLog = this.f83583a.get(position);
        holder.m90840q();
        holder.m90838j(resourceLog, position);
        m90531q(holder, resourceLog);
        holder.f83773j.setClickable(true);
        holder.f83773j.setVisibility(0);
        holder.f83773j.setImageResource(C8207R.drawable.ic_main_record_arrow);
        holder.f83771h.setImageResource(C8207R.drawable.ic_main_common_record_top);
        holder.f83771h.setVisibility(resourceLog.getTopSign() != 2 ? 8 : 0);
    }

    /* renamed from: q */
    private void m90531q(RecordViewHolder holder, ResourceLog resourceLog) {
        Resource resource;
        if ((!TextUtils.equals("100000009", resourceLog.getCataid()) && !TextUtils.equals("100000015", resourceLog.getCataid())) || (resource = resourceLog.getResource()) == null || C33960f.m137129e(resource.getContent())) {
            return;
        }
        String strOptString = "";
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(resource.getContent()).optJSONObject("wfwUnitConfig");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("wfwUnitName");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (C33960f.m137137m(strOptString)) {
            holder.f83772i.setText(strOptString);
            holder.f83772i.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ResourceLog> list = this.f83583a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m90532o(ResourceLog resourceLog) {
        int iIndexOf = this.f83583a.indexOf(resourceLog);
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewtype) {
        return new RecordViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_recent_record, parent, false));
    }

    /* renamed from: p */
    public void m90533p(List<ResourceLog> data) {
        this.f83583a.clear();
        if (data != null) {
            this.f83583a.addAll(data);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        if (viewHolder instanceof RecordViewHolder) {
            m90530n((RecordViewHolder) viewHolder, position);
        }
    }
}
