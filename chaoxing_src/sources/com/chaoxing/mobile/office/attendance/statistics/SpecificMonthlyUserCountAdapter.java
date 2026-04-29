package com.chaoxing.mobile.office.attendance.statistics;

import android.app.Activity;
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
import com.chaoxing.mobile.office.UserPunchRecordActivity;
import com.chaoxing.mobile.office.attendance.statistics.SpecificMonthlyUserCountAdapter;
import com.chaoxing.mobile.office.bean.ASBundleParams;
import com.chaoxing.mobile.office.bean.StatisticsParams;
import com.chaoxing.mobile.office.bean.UserCountBean;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p770mj.C37762k;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SpecificMonthlyUserCountAdapter extends RecyclerView.Adapter<C19918c> {

    /* renamed from: a */
    public final Context f73463a;

    /* renamed from: b */
    public final List<UserCountBean> f73464b;

    /* renamed from: c */
    public final StatisticsParams f73465c;

    /* renamed from: d */
    public final View.OnClickListener f73466d = new ViewOnClickListenerC19916a();

    /* renamed from: e */
    public final View.OnClickListener f73467e = new ViewOnClickListenerC19917b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificMonthlyUserCountAdapter$a */
    public class ViewOnClickListenerC19916a implements View.OnClickListener {
        public ViewOnClickListenerC19916a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (!AccountManager.m97946E().m98012c0()) {
                C37762k.m155291a(SpecificMonthlyUserCountAdapter.this.f73463a, null, iIntValue + "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificMonthlyUserCountAdapter$b */
    public class ViewOnClickListenerC19917b implements View.OnClickListener {
        public ViewOnClickListenerC19917b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UserCountBean userCountBean = (UserCountBean) v11.getTag();
            if (SpecificMonthlyUserCountAdapter.this.f73465c.getType() == 4) {
                SpecificMonthlyUserCountAdapter.this.m78897v(userCountBean);
            } else {
                Intent intent = new Intent(SpecificMonthlyUserCountAdapter.this.f73463a, (Class<?>) IndividualDetailActivity.class);
                intent.putExtra("params", SpecificMonthlyUserCountAdapter.this.m78894s(userCountBean));
                v11.getContext().startActivity(intent);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.SpecificMonthlyUserCountAdapter$c */
    public static class C19918c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final RoundedImageView f73470a;

        /* renamed from: b */
        public final TextView f73471b;

        /* renamed from: c */
        public final TextView f73472c;

        public C19918c(View itemView) {
            super(itemView);
            this.f73470a = (RoundedImageView) itemView.findViewById(C8207R.id.avatar);
            this.f73471b = (TextView) itemView.findViewById(C8207R.id.name);
            this.f73472c = (TextView) itemView.findViewById(C8207R.id.count);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<UserCountBean> list = this.f73464b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: s */
    public final StatisticsParams m78894s(UserCountBean o11) {
        StatisticsParams statisticsParams = new StatisticsParams();
        if (this.f73465c.getType() == 2) {
            statisticsParams.setTitle(this.f73463a.getResources().getString(C8207R.string.out_individual));
        } else if (this.f73465c.getType() == 3) {
            statisticsParams.setTitle(this.f73463a.getResources().getString(C8207R.string.over_time_individual));
        }
        statisticsParams.setTime(this.f73465c.getTime());
        statisticsParams.setOrgId(this.f73465c.getOrgId());
        statisticsParams.setType(this.f73465c.getType());
        statisticsParams.setName(o11.getUname());
        statisticsParams.setUid(o11.getUid());
        statisticsParams.setDuration(o11.getDuration());
        statisticsParams.setNumber(o11.getNumber());
        return statisticsParams;
    }

    /* renamed from: t */
    public void m78895t(@NonNull C19918c holder, int position) {
        final UserCountBean userCountBean = this.f73464b.get(position);
        C26119y.m106942q(this.f73463a, InterfaceC8509b.f27855n + userCountBean.getUid() + "_50", holder.f73470a, C8207R.drawable.ic_default_image);
        holder.f73470a.setOnClickListener(new View.OnClickListener() { // from class: pk.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpecificMonthlyUserCountAdapter.m78889n(this.f142112a, userCountBean, view);
            }
        });
        holder.f73471b.setText(userCountBean.getUname());
        holder.f73471b.setTag(userCountBean.getUid());
        holder.f73471b.setOnClickListener(this.f73466d);
        if (this.f73465c.getType() == 4) {
            holder.f73472c.setText(String.format(this.f73463a.getResources().getString(C8207R.string.attendance_count), Integer.valueOf(userCountBean.getNumber())));
        } else if (this.f73465c.getType() == 2) {
            holder.f73472c.setText(String.format(this.f73463a.getResources().getString(C8207R.string.out_count), Integer.valueOf(userCountBean.getNumber())));
        } else if (this.f73465c.getType() == 3) {
            holder.f73472c.setText(String.format(this.f73463a.getResources().getString(C8207R.string.overtime_count), Integer.valueOf(userCountBean.getNumber())));
        }
        holder.f73472c.setTag(userCountBean);
        holder.f73472c.setOnClickListener(this.f73467e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public C19918c onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19918c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_monthly_user_count, (ViewGroup) null));
    }

    /* renamed from: v */
    public final void m78897v(UserCountBean bean) {
        Intent intent = new Intent(this.f73463a, (Class<?>) UserPunchRecordActivity.class);
        ASBundleParams aSBundleParams = new ASBundleParams();
        aSBundleParams.setUid(bean.getUid());
        aSBundleParams.setName(bean.getUname());
        aSBundleParams.setFid(C39002a2.m159036a());
        aSBundleParams.setDate(this.f73465c.getTime());
        intent.putExtra("params", aSBundleParams);
        if (!Activity.class.isInstance(this.f73463a)) {
            intent.addFlags(268435456);
        }
        this.f73463a.startActivity(intent);
    }

    public SpecificMonthlyUserCountAdapter(Context context, List<UserCountBean> datas, StatisticsParams params) {
        this.f73463a = context;
        this.f73464b = datas;
        this.f73465c = params;
    }

    /* renamed from: n */
    public static /* synthetic */ void m78889n(SpecificMonthlyUserCountAdapter specificMonthlyUserCountAdapter, UserCountBean userCountBean, View view) {
        specificMonthlyUserCountAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(specificMonthlyUserCountAdapter.f73463a, null, userCountBean.getUid() + "");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m78895t((C19918c) holder, position);
    }
}
