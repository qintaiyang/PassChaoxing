package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.LateEarlyEntity;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyUserLateEarlyAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final boolean f73384a;

    /* renamed from: b */
    public final List<LateEarlyEntity> f73385b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyUserLateEarlyAdapter$a */
    public static class C19905a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f73386a;

        /* renamed from: b */
        public final TextView f73387b;

        /* renamed from: c */
        public final TextView f73388c;

        /* renamed from: d */
        public final TextView f73389d;

        public C19905a(View itemView) {
            super(itemView);
            this.f73386a = itemView;
            this.f73387b = (TextView) itemView.findViewById(C8207R.id.punchTimeTv);
            this.f73388c = (TextView) itemView.findViewById(C8207R.id.scheduleTimeTv);
            this.f73389d = (TextView) itemView.findViewById(C8207R.id.durationTv);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73385b)) {
            return 0;
        }
        return this.f73385b.size();
    }

    public MonthlyUserLateEarlyAdapter(List<LateEarlyEntity> list, boolean isLaterEntry) {
        this.f73385b = list;
        this.f73384a = isLaterEntry;
    }

    /* renamed from: n */
    public final void m78813n(C19905a holder, LateEarlyEntity entity) {
        int i11;
        int i12;
        int i13;
        int i14;
        Context context = holder.f73386a.getContext();
        holder.f73389d.setVisibility(0);
        if (this.f73384a) {
            i11 = C8207R.string.on_schedule_time;
        } else {
            i11 = C8207R.string.off_schedule_time;
        }
        holder.f73387b.setText(context.getResources().getString(C8207R.string.punch_time, C20143w1.m79494k(entity.getChecked())));
        holder.f73388c.setText(context.getResources().getString(i11, C20143w1.m79494k(entity.getSchedule())));
        if (entity.getHours() > 0 && entity.getMinutes() > 0) {
            if (this.f73384a) {
                i14 = C8207R.string.late_hourmin;
            } else {
                i14 = C8207R.string.early_hourmin;
            }
            holder.f73389d.setText(context.getResources().getString(i14, Long.valueOf(entity.getHours()), Long.valueOf(entity.getMinutes())));
            return;
        }
        if (entity.getHours() > 0) {
            if (this.f73384a) {
                i13 = C8207R.string.late_hour;
            } else {
                i13 = C8207R.string.early_hour;
            }
            holder.f73389d.setText(context.getResources().getString(i13, Long.valueOf(entity.getHours())));
            return;
        }
        if (entity.getMinutes() > 0) {
            if (this.f73384a) {
                i12 = C8207R.string.late_min;
            } else {
                i12 = C8207R.string.early_min;
            }
            holder.f73389d.setText(context.getResources().getString(i12, Long.valueOf(entity.getMinutes())));
            return;
        }
        holder.f73389d.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19905a) {
            C19905a c19905a = (C19905a) holder;
            if (!C22766f.m91330a(this.f73385b)) {
                m78813n(c19905a, this.f73385b.get(position));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19905a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_monthly_user_late_early, parent, false));
    }
}
