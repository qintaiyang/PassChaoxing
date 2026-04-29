package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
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
import com.chaoxing.mobile.office.attendance.statistics.LateEarlyAdapter;
import com.chaoxing.mobile.office.bean.LateEarlyEntity;
import com.chaoxing.mobile.office.utils.C20143w1;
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
public class LateEarlyAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<LateEarlyEntity> f73278a;

    /* renamed from: b */
    public final C5576h f73279b = new C5576h().mo18336x0(C25727R.drawable.icon_user_head_portrait).mo18337y(C25727R.drawable.icon_user_head_portrait).mo18257A(C25727R.drawable.icon_user_head_portrait);

    /* renamed from: c */
    public final boolean f73280c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LateEarlyAdapter$a */
    public static class C19880a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final RoundedImageView f73281a;

        /* renamed from: b */
        public final TextView f73282b;

        /* renamed from: c */
        public final TextView f73283c;

        /* renamed from: d */
        public final TextView f73284d;

        /* renamed from: e */
        public final View f73285e;

        public C19880a(View itemView) {
            super(itemView);
            this.f73285e = itemView;
            this.f73281a = (RoundedImageView) itemView.findViewById(C8207R.id.userHeaderIcon);
            this.f73282b = (TextView) itemView.findViewById(C8207R.id.userNameTv);
            this.f73283c = (TextView) itemView.findViewById(C8207R.id.lateDescTv);
            this.f73284d = (TextView) itemView.findViewById(C8207R.id.clockDescTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LateEarlyAdapter$b */
    public interface InterfaceC19881b {
        /* renamed from: a */
        void m78674a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73278a)) {
            return 0;
        }
        return this.f73278a.size();
    }

    public LateEarlyAdapter(List<LateEarlyEntity> list, boolean isLateEntry) {
        this.f73278a = list;
        this.f73280c = isLateEntry;
    }

    /* renamed from: n */
    public static /* synthetic */ void m78663n(LateEarlyAdapter lateEarlyAdapter, int i11, View view) {
        lateEarlyAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        lateEarlyAdapter.m78665p(view.getContext(), lateEarlyAdapter.f73278a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m78664o(LateEarlyAdapter lateEarlyAdapter, int i11, View view) {
        lateEarlyAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        lateEarlyAdapter.m78665p(view.getContext(), lateEarlyAdapter.f73278a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    private void m78665p(Context context, String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(context, null, puid);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19880a) {
            C19880a c19880a = (C19880a) holder;
            if (!C22766f.m91330a(this.f73278a)) {
                LateEarlyEntity lateEarlyEntity = this.f73278a.get(position);
                c19880a.f73282b.setText(lateEarlyEntity.getUsername());
                m78667r(c19880a, lateEarlyEntity);
                m78668s(c19880a, lateEarlyEntity);
                ComponentCallbacks2C5403c.m17354E(c19880a.f73285e.getContext()).load(InterfaceC8509b.f27855n + lateEarlyEntity.getUid() + "_50").mo17535b(this.f73279b).m17547m1(c19880a.f73281a);
                m78666q(c19880a, position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19880a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_daily_late_early, parent, false));
    }

    /* renamed from: q */
    public final void m78666q(C19880a holder, final int position) {
        holder.f73281a.setOnClickListener(new View.OnClickListener() { // from class: pk.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LateEarlyAdapter.m78664o(this.f142064a, position, view);
            }
        });
        holder.f73282b.setOnClickListener(new View.OnClickListener() { // from class: pk.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LateEarlyAdapter.m78663n(this.f142069a, position, view);
            }
        });
    }

    /* renamed from: r */
    public final void m78667r(C19880a itemHolder, LateEarlyEntity entity) throws Resources.NotFoundException {
        int i11;
        Context context = itemHolder.f73285e.getContext();
        String string = context.getResources().getString(C8207R.string.punch_time, C20143w1.m79494k(entity.getChecked()));
        Resources resources = context.getResources();
        if (this.f73280c) {
            i11 = C8207R.string.on_schedule_time1;
        } else {
            i11 = C8207R.string.off_schedule_time1;
        }
        SpannableString spannableString = new SpannableString(string + " " + resources.getString(i11, C20143w1.m79494k(entity.getSchedule())));
        spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(C25727R.color.color_999999)), 0, string.length(), 17);
        spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, string.length(), 33);
        itemHolder.f73284d.setText(spannableString);
    }

    /* renamed from: s */
    public final void m78668s(C19880a holder, LateEarlyEntity entity) {
        int i11;
        int i12;
        int i13;
        Context context = holder.f73285e.getContext();
        holder.f73283c.setVisibility(0);
        if (entity.getHours() > 0 && entity.getMinutes() > 0) {
            if (this.f73280c) {
                i13 = C8207R.string.late_hourmin;
            } else {
                i13 = C8207R.string.early_hourmin;
            }
            holder.f73283c.setText(context.getResources().getString(i13, String.valueOf(entity.getHours()), Long.valueOf(entity.getMinutes())));
            return;
        }
        if (entity.getHours() > 0) {
            if (this.f73280c) {
                i12 = C8207R.string.late_hour;
            } else {
                i12 = C8207R.string.early_hour;
            }
            holder.f73283c.setText(context.getResources().getString(i12, Long.valueOf(entity.getHours())));
            return;
        }
        if (entity.getMinutes() > 0) {
            if (this.f73280c) {
                i11 = C8207R.string.late_min;
            } else {
                i11 = C8207R.string.early_min;
            }
            holder.f73283c.setText(context.getResources().getString(i11, Long.valueOf(entity.getMinutes())));
            return;
        }
        holder.f73283c.setVisibility(8);
    }
}
