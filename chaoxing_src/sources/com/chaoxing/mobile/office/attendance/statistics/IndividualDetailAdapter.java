package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.BaseStatisticsBean;
import com.chaoxing.mobile.office.bean.LeaveSsBean;
import com.chaoxing.mobile.office.bean.OutSsBean;
import com.chaoxing.mobile.office.bean.OvertimeSsBean;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import pk.C39059t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class IndividualDetailAdapter extends RecyclerView.Adapter<C19878b> {

    /* renamed from: a */
    public final Context f73264a;

    /* renamed from: b */
    public final List<BaseStatisticsBean> f73265b;

    /* renamed from: c */
    public final View.OnClickListener f73266c = new ViewOnClickListenerC19877a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.IndividualDetailAdapter$a */
    public class ViewOnClickListenerC19877a implements View.OnClickListener {
        public ViewOnClickListenerC19877a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BaseStatisticsBean baseStatisticsBean = (BaseStatisticsBean) v11.getTag();
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(1);
            webViewerParams.setUrl(baseStatisticsBean.getLinkUrl());
            Intent intent = new Intent(IndividualDetailAdapter.this.f73264a, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            v11.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.IndividualDetailAdapter$b */
    public static class C19878b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f73268a;

        /* renamed from: b */
        public final TextView f73269b;

        /* renamed from: c */
        public final TextView f73270c;

        /* renamed from: d */
        public final TextView f73271d;

        /* renamed from: e */
        public final TextView f73272e;

        /* renamed from: f */
        public final TextView f73273f;

        public C19878b(View itemView) {
            super(itemView);
            this.f73268a = itemView;
            this.f73269b = (TextView) itemView.findViewById(C8207R.id.leave_type);
            this.f73270c = (TextView) itemView.findViewById(C8207R.id.reason_flag);
            this.f73271d = (TextView) itemView.findViewById(C8207R.id.reason);
            this.f73272e = (TextView) itemView.findViewById(C8207R.id.time_flag);
            this.f73273f = (TextView) itemView.findViewById(C8207R.id.time);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseStatisticsBean> list = this.f73265b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m78650o(@NonNull C19878b holder, int position) {
        BaseStatisticsBean baseStatisticsBean = this.f73265b.get(position);
        if (baseStatisticsBean instanceof LeaveSsBean) {
            LeaveSsBean leaveSsBean = (LeaveSsBean) baseStatisticsBean;
            holder.f73269b.setText(leaveSsBean.getLeaveType());
            holder.f73269b.setTextColor(C39059t0.m159051b(leaveSsBean.getLeaveType()));
            holder.f73269b.setVisibility(0);
            holder.f73270c.setText(C8207R.string.wf_leave_reason);
            holder.f73272e.setText(C8207R.string.wf_leave_time);
        } else if (baseStatisticsBean instanceof OutSsBean) {
            holder.f73269b.setVisibility(8);
            holder.f73270c.setText(C8207R.string.wf_out_reason);
            holder.f73272e.setText(C8207R.string.wf_out_time);
        } else if (baseStatisticsBean instanceof OvertimeSsBean) {
            holder.f73269b.setVisibility(8);
            holder.f73270c.setText(C8207R.string.wf_overtime_reason);
            holder.f73272e.setText(C8207R.string.wf_overtime_time);
        }
        holder.f73271d.setText(baseStatisticsBean.getCause());
        holder.f73273f.setText(C20143w1.m79490g(baseStatisticsBean.getSdate(), "yyyy-MM-dd HH:mm") + " 至 " + C20143w1.m79490g(baseStatisticsBean.getEdate(), "yyyy-MM-dd HH:mm"));
        holder.f73268a.setTag(baseStatisticsBean);
        holder.f73268a.setOnClickListener(this.f73266c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C19878b onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19878b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_individual_detail, parent, false));
    }

    public IndividualDetailAdapter(Context context, List<BaseStatisticsBean> datas) {
        this.f73264a = context;
        this.f73265b = datas;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m78650o((C19878b) holder, position);
    }
}
