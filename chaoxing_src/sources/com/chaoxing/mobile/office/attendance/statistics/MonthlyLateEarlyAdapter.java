package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.InterfaceC8509b;
import com.chaoxing.mobile.office.attendance.statistics.MonthlyLateEarlyAdapter;
import com.chaoxing.mobile.office.bean.LateEarlyEntity;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.widget.roundedimageview.RoundedImageView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyLateEarlyAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LateEarlyEntity> f73345a;

    /* renamed from: c */
    public final boolean f73347c;

    /* renamed from: e */
    public InterfaceC19897c f73349e;

    /* renamed from: d */
    public final View.OnClickListener f73348d = new ViewOnClickListenerC19895a();

    /* renamed from: b */
    public final C5576h f73346b = new C5576h().mo18336x0(C25727R.drawable.icon_user_head_portrait).mo18337y(C25727R.drawable.icon_user_head_portrait).mo18257A(C25727R.drawable.icon_user_head_portrait);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyLateEarlyAdapter$a */
    public class ViewOnClickListenerC19895a implements View.OnClickListener {
        public ViewOnClickListenerC19895a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (MonthlyLateEarlyAdapter.this.f73349e != null) {
                MonthlyLateEarlyAdapter.this.f73349e.mo78763a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyLateEarlyAdapter$b */
    public static class C19896b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final RoundedImageView f73351a;

        /* renamed from: b */
        public final TextView f73352b;

        /* renamed from: c */
        public final View f73353c;

        /* renamed from: d */
        public final TextView f73354d;

        /* renamed from: e */
        public final TextView f73355e;

        public C19896b(View itemView) {
            super(itemView);
            this.f73353c = itemView;
            this.f73351a = (RoundedImageView) itemView.findViewById(C8207R.id.userHeaderIcon);
            this.f73352b = (TextView) itemView.findViewById(C8207R.id.userNameTv);
            this.f73354d = (TextView) itemView.findViewById(C8207R.id.countTv);
            this.f73355e = (TextView) itemView.findViewById(C8207R.id.durationTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.MonthlyLateEarlyAdapter$c */
    public interface InterfaceC19897c {
        /* renamed from: a */
        void mo78763a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73345a)) {
            return 0;
        }
        return this.f73345a.size();
    }

    /* renamed from: t */
    public void m78757t(InterfaceC19897c itemClickListener) {
        this.f73349e = itemClickListener;
    }

    public MonthlyLateEarlyAdapter(List<LateEarlyEntity> list, boolean isLateEntry) {
        this.f73345a = list;
        this.f73347c = isLateEntry;
    }

    /* renamed from: n */
    public static /* synthetic */ void m78751n(MonthlyLateEarlyAdapter monthlyLateEarlyAdapter, int i11, View view) {
        monthlyLateEarlyAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        monthlyLateEarlyAdapter.m78754q(view.getContext(), monthlyLateEarlyAdapter.f73345a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m78752o(MonthlyLateEarlyAdapter monthlyLateEarlyAdapter, int i11, View view) {
        monthlyLateEarlyAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        monthlyLateEarlyAdapter.m78754q(view.getContext(), monthlyLateEarlyAdapter.f73345a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q */
    private void m78754q(Context context, String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(context, null, puid);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19896b) {
            C19896b c19896b = (C19896b) holder;
            if (!C22766f.m91330a(this.f73345a)) {
                LateEarlyEntity lateEarlyEntity = this.f73345a.get(position);
                c19896b.f73352b.setText(lateEarlyEntity.getUsername());
                c19896b.f73354d.setText(c19896b.f73353c.getContext().getResources().getString(C8207R.string.count, Integer.valueOf(lateEarlyEntity.getTimes())));
                m78756s(c19896b, lateEarlyEntity);
                ComponentCallbacks2C5403c.m17354E(c19896b.f73353c.getContext()).load(InterfaceC8509b.f27855n + lateEarlyEntity.getUid() + "_50").mo17535b(this.f73346b).m17547m1(c19896b.f73351a);
                m78755r(c19896b, position);
                c19896b.f73353c.setTag(Integer.valueOf(position));
                c19896b.f73353c.setOnClickListener(this.f73348d);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19896b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_monthly_late_early, parent, false));
    }

    /* renamed from: r */
    public final void m78755r(C19896b holder, final int position) {
        holder.f73351a.setOnClickListener(new View.OnClickListener() { // from class: pk.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonthlyLateEarlyAdapter.m78751n(this.f142121a, position, view);
            }
        });
        holder.f73352b.setOnClickListener(new View.OnClickListener() { // from class: pk.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonthlyLateEarlyAdapter.m78752o(this.f142133a, position, view);
            }
        });
    }

    /* renamed from: s */
    public final void m78756s(C19896b holder, LateEarlyEntity entity) {
        Resources resources;
        int i11;
        Context context = holder.f73353c.getContext();
        holder.f73355e.setVisibility(0);
        if (this.f73347c) {
            resources = context.getResources();
            i11 = C8207R.string.late_total;
        } else {
            resources = context.getResources();
            i11 = C8207R.string.early_total;
        }
        StringBuilder sb2 = new StringBuilder(resources.getString(i11));
        if (entity.getHours() > 0 && entity.getMinutes() > 0) {
            TextView textView = holder.f73355e;
            sb2.append(context.getResources().getString(C8207R.string.hour_min, Long.valueOf(entity.getHours()), Long.valueOf(entity.getMinutes())));
            textView.setText(sb2.toString());
        } else if (entity.getHours() > 0) {
            TextView textView2 = holder.f73355e;
            sb2.append(context.getResources().getString(C8207R.string.only_hour, Long.valueOf(entity.getHours())));
            textView2.setText(sb2.toString());
        } else {
            if (entity.getMinutes() > 0) {
                TextView textView3 = holder.f73355e;
                sb2.append(context.getResources().getString(C8207R.string.only_min, Long.valueOf(entity.getMinutes())));
                textView3.setText(sb2.toString());
                return;
            }
            holder.f73355e.setVisibility(8);
        }
    }
}
