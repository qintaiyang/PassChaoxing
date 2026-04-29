package com.chaoxing.mobile.office;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WorkAttendanceShiftViewAdapter extends RecyclerView.Adapter<RecyclerHolder> {

    /* renamed from: a */
    public final List<String> f73075a;

    /* renamed from: c */
    public float f73077c;

    /* renamed from: e */
    public InterfaceC19825b f73079e;

    /* renamed from: b */
    public int f73076b = -1;

    /* renamed from: d */
    public final View.OnClickListener f73078d = new ViewOnClickListenerC19824a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RecyclerHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f73080a;

        /* renamed from: b */
        public final View f73081b;

        public /* synthetic */ RecyclerHolder(View view, ViewOnClickListenerC19824a viewOnClickListenerC19824a) {
            this(view);
        }

        public RecyclerHolder(View itemView) {
            super(itemView);
            this.f73080a = (TextView) itemView.findViewById(C8207R.id.attendanceShiftTv);
            this.f73081b = itemView.findViewById(C8207R.id.divider);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.WorkAttendanceShiftViewAdapter$a */
    public class ViewOnClickListenerC19824a implements View.OnClickListener {
        public ViewOnClickListenerC19824a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (WorkAttendanceShiftViewAdapter.this.f73079e != null) {
                WorkAttendanceShiftViewAdapter.this.f73079e.m78407a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WorkAttendanceShiftViewAdapter$b */
    public interface InterfaceC19825b {
        /* renamed from: a */
        void m78407a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73075a)) {
            return 0;
        }
        return this.f73075a.size();
    }

    /* renamed from: o */
    public int m78400o() {
        return this.f73076b;
    }

    /* renamed from: p */
    public void m78401p(@NonNull RecyclerHolder holder, int position) {
        if (C22766f.m91330a(this.f73075a)) {
            return;
        }
        holder.f73080a.setText(this.f73075a.get(position));
        holder.f73080a.setWidth((int) this.f73077c);
        holder.itemView.setTag(Integer.valueOf(position));
        holder.itemView.setOnClickListener(this.f73078d);
        if (this.f73076b == position) {
            holder.f73080a.setTextColor(-16777216);
            holder.f73080a.setBackgroundResource(C8207R.drawable.attend_work_shift_view_select_shape_bg);
        } else {
            holder.f73080a.setTextColor(-7829368);
            holder.f73080a.setBackgroundColor(0);
        }
        if (position == this.f73075a.size() - 1 || this.f73075a.size() <= 2) {
            holder.f73081b.setVisibility(8);
        } else {
            holder.f73081b.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public RecyclerHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RecyclerHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_attend_work_shift_view, parent, false), null);
    }

    /* renamed from: r */
    public void m78403r(InterfaceC19825b onItemClickListener) {
        this.f73079e = onItemClickListener;
    }

    /* renamed from: s */
    public void m78404s(int position) {
        this.f73076b = position;
        notifyDataSetChanged();
    }

    public WorkAttendanceShiftViewAdapter(Context context, List<String> list) {
        this.f73075a = list;
        float f11 = context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDisplayMetrics().density * 43.0f);
        if (!C22766f.m91330a(list)) {
            if (list.size() >= 4) {
                this.f73077c = (int) (f11 / 4.0f);
            } else {
                this.f73077c = (int) (f11 / list.size());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m78401p((RecyclerHolder) holder, position);
    }
}
