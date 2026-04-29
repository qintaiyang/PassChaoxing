package com.chaoxing.mobile.office.attendance.statistics;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyStatisticsChooseAttendanceGroupAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<AttendanceRules> f73181a;

    /* renamed from: b */
    public int f73182b;

    /* renamed from: c */
    public final View.OnClickListener f73183c = new ViewOnClickListenerC19864a();

    /* renamed from: d */
    public InterfaceC19866c f73184d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsChooseAttendanceGroupAdapter$a */
    public class ViewOnClickListenerC19864a implements View.OnClickListener {
        public ViewOnClickListenerC19864a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (DailyStatisticsChooseAttendanceGroupAdapter.this.f73184d != null) {
                DailyStatisticsChooseAttendanceGroupAdapter.this.f73184d.mo78555a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsChooseAttendanceGroupAdapter$b */
    public static class C19865b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f73186a;

        /* renamed from: b */
        public final ImageView f73187b;

        /* renamed from: c */
        public final View f73188c;

        public C19865b(View itemView) {
            super(itemView);
            this.f73188c = itemView;
            this.f73186a = (TextView) itemView.findViewById(C8207R.id.nameTv);
            this.f73187b = (ImageView) itemView.findViewById(C8207R.id.selectorIv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsChooseAttendanceGroupAdapter$c */
    public interface InterfaceC19866c {
        /* renamed from: a */
        void mo78555a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73181a)) {
            return 0;
        }
        return this.f73181a.size();
    }

    /* renamed from: o */
    public AttendanceRules m78549o(int position) {
        return this.f73181a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19865b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_daily_statistics_filter, parent, false));
    }

    /* renamed from: p */
    public void m78550p(int groupId) {
        this.f73182b = groupId;
    }

    /* renamed from: q */
    public void m78551q(InterfaceC19866c onItemClickListener) {
        this.f73184d = onItemClickListener;
    }

    public DailyStatisticsChooseAttendanceGroupAdapter(List<AttendanceRules> list, int groupId) {
        this.f73181a = list;
        this.f73182b = groupId;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        boolean z11;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C19865b c19865b = (C19865b) holder;
        if (!C22766f.m91330a(this.f73181a)) {
            AttendanceRules attendanceRules = this.f73181a.get(position);
            c19865b.f73186a.setText(attendanceRules.getName());
            ImageView imageView = c19865b.f73187b;
            if (attendanceRules.getId() == this.f73182b) {
                z11 = true;
            } else {
                z11 = false;
            }
            imageView.setSelected(z11);
            c19865b.f73188c.setTag(Integer.valueOf(position));
            c19865b.f73188c.setOnClickListener(this.f73183c);
        }
    }
}
