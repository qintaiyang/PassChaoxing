package com.chaoxing.mobile.office.attendance.statistics;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.MSAttendanceBean;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyStatisticsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<MSAttendanceBean> f73356a;

    /* renamed from: b */
    public final View.OnClickListener f73357b = new ViewOnClickListenerC19898a();

    /* renamed from: c */
    public InterfaceC19900c f73358c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsAdapter$a */
    public class ViewOnClickListenerC19898a implements View.OnClickListener {
        public ViewOnClickListenerC19898a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (MonthlyStatisticsAdapter.this.f73358c != null) {
                MonthlyStatisticsAdapter.this.f73358c.mo78769a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsAdapter$b */
    public static class C19899b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f73360a;

        /* renamed from: b */
        public final TextView f73361b;

        /* renamed from: c */
        public final View f73362c;

        public C19899b(View itemView) {
            super(itemView);
            this.f73362c = itemView;
            this.f73361b = (TextView) itemView.findViewById(C8207R.id.typeCountTv);
            this.f73360a = (TextView) itemView.findViewById(C8207R.id.typeNameTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyStatisticsAdapter$c */
    public interface InterfaceC19900c {
        /* renamed from: a */
        void mo78769a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73356a)) {
            return 0;
        }
        return this.f73356a.size();
    }

    /* renamed from: o */
    public void m78765o(InterfaceC19900c itemClickListener) {
        this.f73358c = itemClickListener;
    }

    public MonthlyStatisticsAdapter(List<MSAttendanceBean> list) {
        this.f73356a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19899b) {
            C19899b c19899b = (C19899b) holder;
            c19899b.f73362c.setTag(Integer.valueOf(position));
            if (!C22766f.m91330a(this.f73356a)) {
                MSAttendanceBean mSAttendanceBean = this.f73356a.get(position);
                c19899b.f73360a.setText(mSAttendanceBean.getName());
                c19899b.f73361b.setText(String.valueOf(mSAttendanceBean.getUserCount()));
            }
            c19899b.f73362c.setOnClickListener(this.f73357b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19899b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_monthly_statistics_adapter, parent, false));
    }
}
