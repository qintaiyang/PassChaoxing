package com.chaoxing.mobile.office;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson2.C3893n;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.ClockUser;
import com.chaoxing.mobile.office.widget.WorkHourHistogramView;
import com.chaoxing.mobile.util.C22766f;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WorkHourHistogramAdapter extends RecyclerView.Adapter<RecyclerHolder> {

    /* renamed from: a */
    public final Context f73083a;

    /* renamed from: b */
    public int f73084b;

    /* renamed from: c */
    public float f73085c;

    /* renamed from: d */
    public float f73086d;

    /* renamed from: f */
    public boolean f73088f;

    /* renamed from: h */
    public InterfaceC19827b f73090h;

    /* renamed from: e */
    public List<ClockUser> f73087e = new ArrayList();

    /* renamed from: g */
    public final View.OnClickListener f73089g = new ViewOnClickListenerC19826a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RecyclerHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public WorkHourHistogramView f73091a;

        /* renamed from: b */
        public TextView f73092b;

        public /* synthetic */ RecyclerHolder(View view, ViewOnClickListenerC19826a viewOnClickListenerC19826a) {
            this(view);
        }

        public RecyclerHolder(View itemView) {
            super(itemView);
            this.f73091a = (WorkHourHistogramView) itemView.findViewById(C8207R.id.workHourHistogramView);
            this.f73092b = (TextView) itemView.findViewById(C8207R.id.textTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.WorkHourHistogramAdapter$a */
    public class ViewOnClickListenerC19826a implements View.OnClickListener {
        public ViewOnClickListenerC19826a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (WorkHourHistogramAdapter.this.f73090h != null && (view instanceof WorkHourHistogramView)) {
                WorkHourHistogramAdapter.this.f73090h.mo78414a(iIntValue, (WorkHourHistogramView) view);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.WorkHourHistogramAdapter$b */
    public interface InterfaceC19827b {
        /* renamed from: a */
        void mo78414a(int position, WorkHourHistogramView view);
    }

    /* renamed from: o */
    public void m78409o(@NonNull RecyclerHolder holder, int position) {
        holder.setIsRecyclable(false);
        if (C22766f.m91330a(this.f73087e)) {
            return;
        }
        ClockUser clockUser = this.f73087e.get(position);
        if (C3893n.m10636a(clockUser)) {
            String uname = clockUser.getUname();
            if (!C26117w.m106865q(uname) && uname.length() > 3) {
                uname = uname.substring(0, 3) + C35212b.f133044f;
            }
            holder.f73091a.m79999f(this.f73085c, this.f73086d, uname, clockUser.getWorkingHours());
            holder.f73091a.setSelect(this.f73084b == position);
            holder.f73091a.setTag(Integer.valueOf(position));
            holder.f73091a.setOnClickListener(this.f73089g);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f73087e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public RecyclerHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RecyclerHolder(LayoutInflater.from(this.f73083a).inflate(C8207R.layout.item_work_hour_histogram, parent, false), null);
    }

    /* renamed from: q */
    public void m78411q(InterfaceC19827b onItemClickListener) {
        this.f73090h = onItemClickListener;
    }

    /* renamed from: r */
    public void m78412r(int position) {
        this.f73084b = position;
    }

    /* renamed from: s */
    public void m78413s(float maxWorkHours, float baseWorkHours, List<ClockUser> list, boolean refresh) {
        this.f73085c = maxWorkHours;
        this.f73086d = baseWorkHours;
        this.f73087e = list;
        this.f73088f = refresh;
    }

    public WorkHourHistogramAdapter(Context context) {
        this.f73083a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m78409o((RecyclerHolder) holder, position);
    }
}
