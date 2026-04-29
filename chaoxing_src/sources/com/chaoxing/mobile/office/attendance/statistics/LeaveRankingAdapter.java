package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Context;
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
import com.chaoxing.mobile.office.attendance.statistics.LeaveRankingAdapter;
import com.chaoxing.mobile.office.bean.LeaveBean;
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
public class LeaveRankingAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: f */
    public static final int f73308f = 0;

    /* renamed from: g */
    public static final int f73309g = 1;

    /* renamed from: a */
    public final List<LeaveBean> f73310a;

    /* renamed from: c */
    public int f73312c;

    /* renamed from: e */
    public InterfaceC19887c f73314e;

    /* renamed from: d */
    public final View.OnClickListener f73313d = new ViewOnClickListenerC19885a();

    /* renamed from: b */
    public final C5576h f73311b = new C5576h().mo18336x0(C25727R.drawable.icon_user_head_portrait).mo18337y(C25727R.drawable.icon_user_head_portrait).mo18257A(C25727R.drawable.icon_user_head_portrait);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveRankingAdapter$a */
    public class ViewOnClickListenerC19885a implements View.OnClickListener {
        public ViewOnClickListenerC19885a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (LeaveRankingAdapter.this.f73314e != null) {
                LeaveRankingAdapter.this.f73314e.mo78717a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveRankingAdapter$b */
    public static class C19886b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final RoundedImageView f73316a;

        /* renamed from: b */
        public final TextView f73317b;

        /* renamed from: c */
        public final TextView f73318c;

        /* renamed from: d */
        public final View f73319d;

        public C19886b(View itemView) {
            super(itemView);
            this.f73319d = itemView;
            this.f73316a = (RoundedImageView) itemView.findViewById(C8207R.id.userHeaderIcon);
            this.f73317b = (TextView) itemView.findViewById(C8207R.id.userNameTv);
            this.f73318c = (TextView) itemView.findViewById(C8207R.id.typeCountTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.LeaveRankingAdapter$c */
    public interface InterfaceC19887c {
        /* renamed from: a */
        void mo78717a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73310a)) {
            return 0;
        }
        return this.f73310a.size();
    }

    /* renamed from: s */
    public void m78711s(InterfaceC19887c itemClickListener) {
        this.f73314e = itemClickListener;
    }

    /* renamed from: t */
    public void m78712t(int type) {
        this.f73312c = type;
    }

    public LeaveRankingAdapter(List<LeaveBean> list) {
        this.f73310a = list;
    }

    /* renamed from: n */
    public static /* synthetic */ void m78706n(LeaveRankingAdapter leaveRankingAdapter, int i11, View view) {
        leaveRankingAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        leaveRankingAdapter.m78709q(view.getContext(), leaveRankingAdapter.f73310a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m78707o(LeaveRankingAdapter leaveRankingAdapter, int i11, View view) {
        leaveRankingAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        leaveRankingAdapter.m78709q(view.getContext(), leaveRankingAdapter.f73310a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q */
    private void m78709q(Context context, String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(context, null, puid);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19886b) {
            C19886b c19886b = (C19886b) holder;
            if (!C22766f.m91330a(this.f73310a)) {
                LeaveBean leaveBean = this.f73310a.get(position);
                c19886b.f73317b.setText(leaveBean.getUname());
                int i11 = this.f73312c;
                if (i11 == 0) {
                    c19886b.f73318c.setText(String.format(c19886b.f73319d.getContext().getResources().getString(C8207R.string.leave_rank_count), Integer.valueOf(leaveBean.getNumber())));
                } else if (i11 == 1) {
                    c19886b.f73318c.setText(String.format(c19886b.f73319d.getContext().getResources().getString(C8207R.string.leave_rank_time), Integer.valueOf(leaveBean.getDuration())));
                }
                ComponentCallbacks2C5403c.m17354E(c19886b.f73319d.getContext()).load(InterfaceC8509b.f27855n + leaveBean.getUid() + "_50").mo17535b(this.f73311b).m17547m1(c19886b.f73316a);
            }
            c19886b.f73319d.setTag(Integer.valueOf(position));
            c19886b.f73319d.setOnClickListener(this.f73313d);
            m78710r(c19886b, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19886b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_leave_ranking_adapter, parent, false));
    }

    /* renamed from: r */
    public final void m78710r(C19886b holder, final int position) {
        holder.f73316a.setOnClickListener(new View.OnClickListener() { // from class: pk.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaveRankingAdapter.m78706n(this.f142094a, position, view);
            }
        });
        holder.f73317b.setOnClickListener(new View.OnClickListener() { // from class: pk.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaveRankingAdapter.m78707o(this.f142099a, position, view);
            }
        });
    }
}
