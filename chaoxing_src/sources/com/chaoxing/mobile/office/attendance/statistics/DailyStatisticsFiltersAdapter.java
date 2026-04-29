package com.chaoxing.mobile.office.attendance.statistics;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.StatisticsFilterBean;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyStatisticsFiltersAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<StatisticsFilterBean> f73189a;

    /* renamed from: b */
    public final View.OnClickListener f73190b = new ViewOnClickListenerC19867a();

    /* renamed from: c */
    public InterfaceC19869c f73191c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFiltersAdapter$a */
    public class ViewOnClickListenerC19867a implements View.OnClickListener {
        public ViewOnClickListenerC19867a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (DailyStatisticsFiltersAdapter.this.f73191c != null) {
                DailyStatisticsFiltersAdapter.this.f73191c.mo78563a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFiltersAdapter$b */
    public static class C19868b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f73193a;

        /* renamed from: b */
        public final ImageView f73194b;

        /* renamed from: c */
        public final View f73195c;

        public C19868b(View itemView) {
            super(itemView);
            this.f73195c = itemView;
            this.f73193a = (TextView) itemView.findViewById(C8207R.id.nameTv);
            this.f73194b = (ImageView) itemView.findViewById(C8207R.id.selectorIv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsFiltersAdapter$c */
    public interface InterfaceC19869c {
        /* renamed from: a */
        void mo78563a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73189a)) {
            return 0;
        }
        return this.f73189a.size();
    }

    /* renamed from: o */
    public StatisticsFilterBean m78557o(int position) {
        return this.f73189a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19868b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_daily_statistics_filter, parent, false));
    }

    /* renamed from: p */
    public List<StatisticsFilterBean> m78558p() {
        ArrayList arrayList = new ArrayList();
        for (StatisticsFilterBean statisticsFilterBean : this.f73189a) {
            if (statisticsFilterBean.getSelect() == 1) {
                arrayList.add(statisticsFilterBean);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    public void m78559q(InterfaceC19869c onItemClickListener) {
        this.f73191c = onItemClickListener;
    }

    public DailyStatisticsFiltersAdapter(List<StatisticsFilterBean> filterBeanList) {
        this.f73189a = filterBeanList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C19868b c19868b = (C19868b) holder;
        if (!C22766f.m91330a(this.f73189a)) {
            StatisticsFilterBean statisticsFilterBean = this.f73189a.get(position);
            c19868b.f73193a.setText(statisticsFilterBean.getName());
            ImageView imageView = c19868b.f73194b;
            boolean z11 = true;
            if (statisticsFilterBean.getSelect() != 1) {
                z11 = false;
            }
            imageView.setSelected(z11);
            c19868b.f73195c.setTag(Integer.valueOf(position));
            c19868b.f73195c.setOnClickListener(this.f73190b);
        }
    }
}
