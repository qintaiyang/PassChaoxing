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
import com.chaoxing.mobile.InterfaceC8509b;
import com.chaoxing.mobile.office.attendance.statistics.SpecificDailyStatisticsAdapter;
import com.chaoxing.mobile.office.bean.BaseStatisticsBean;
import com.chaoxing.mobile.office.bean.LeaveSsBean;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.List;
import p770mj.C37762k;
import pk.C39059t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SpecificDailyStatisticsAdapter extends RecyclerView.Adapter<C19913c> {

    /* renamed from: f */
    public static final SimpleDateFormat f73433f = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    /* renamed from: a */
    public final Context f73434a;

    /* renamed from: b */
    public final List<BaseStatisticsBean> f73435b;

    /* renamed from: c */
    public int f73436c;

    /* renamed from: d */
    public final View.OnClickListener f73437d = new ViewOnClickListenerC19911a();

    /* renamed from: e */
    public final View.OnClickListener f73438e = new ViewOnClickListenerC19912b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificDailyStatisticsAdapter$a */
    public class ViewOnClickListenerC19911a implements View.OnClickListener {
        public ViewOnClickListenerC19911a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (!AccountManager.m97946E().m98012c0()) {
                C37762k.m155291a(SpecificDailyStatisticsAdapter.this.f73434a, null, iIntValue + "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificDailyStatisticsAdapter$b */
    public class ViewOnClickListenerC19912b implements View.OnClickListener {
        public ViewOnClickListenerC19912b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BaseStatisticsBean baseStatisticsBean = (BaseStatisticsBean) v11.getTag();
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(1);
            webViewerParams.setUrl(baseStatisticsBean.getLinkUrl());
            Intent intent = new Intent(SpecificDailyStatisticsAdapter.this.f73434a, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            v11.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificDailyStatisticsAdapter$c */
    public static class C19913c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final RoundedImageView f73441a;

        /* renamed from: b */
        public final TextView f73442b;

        /* renamed from: c */
        public final TextView f73443c;

        /* renamed from: d */
        public final TextView f73444d;

        public C19913c(View itemView) {
            super(itemView);
            this.f73441a = (RoundedImageView) itemView.findViewById(C8207R.id.avatar);
            this.f73442b = (TextView) itemView.findViewById(C8207R.id.name);
            this.f73443c = (TextView) itemView.findViewById(C8207R.id.time);
            this.f73444d = (TextView) itemView.findViewById(C8207R.id.leave_type);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseStatisticsBean> list = this.f73435b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: p */
    public void m78868p(@NonNull C19913c holder, int position) {
        final BaseStatisticsBean baseStatisticsBean = this.f73435b.get(position);
        C26119y.m106942q(this.f73434a, InterfaceC8509b.f27855n + baseStatisticsBean.getUid() + "_50", holder.f73441a, C8207R.drawable.ic_default_image);
        holder.f73441a.setOnClickListener(new View.OnClickListener() { // from class: pk.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpecificDailyStatisticsAdapter.m78866n(this.f142096a, baseStatisticsBean, view);
            }
        });
        holder.f73442b.setText(baseStatisticsBean.getUname());
        holder.f73442b.setTag(Integer.valueOf(baseStatisticsBean.getUid()));
        holder.f73442b.setOnClickListener(this.f73437d);
        if (this.f73436c == 7) {
            holder.f73443c.setVisibility(8);
        }
        if (this.f73436c != 7) {
            holder.f73443c.setVisibility(0);
            holder.f73443c.setText(f73433f.format(Long.valueOf(baseStatisticsBean.getUpdatetime())));
        }
        if (this.f73436c == 1) {
            LeaveSsBean leaveSsBean = (LeaveSsBean) baseStatisticsBean;
            holder.f73444d.setText(leaveSsBean.getLeaveType());
            holder.f73444d.setTextColor(C39059t0.m159051b(leaveSsBean.getLeaveType()));
        } else {
            holder.f73444d.setText("");
        }
        holder.f73444d.setTag(baseStatisticsBean);
        holder.f73444d.setOnClickListener(this.f73438e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C19913c onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19913c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_specific_daily_statistics, parent, false));
    }

    public SpecificDailyStatisticsAdapter(Context context, List<BaseStatisticsBean> datas, int type) {
        this.f73434a = context;
        this.f73435b = datas;
        this.f73436c = type;
    }

    /* renamed from: n */
    public static /* synthetic */ void m78866n(SpecificDailyStatisticsAdapter specificDailyStatisticsAdapter, BaseStatisticsBean baseStatisticsBean, View view) {
        specificDailyStatisticsAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(specificDailyStatisticsAdapter.f73434a, null, baseStatisticsBean.getUid() + "");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m78868p((C19913c) holder, position);
    }
}
