package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.InterfaceC8509b;
import com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsAdapter;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.office.utils.AttendanceContext;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.widget.roundedimageview.RoundedImageView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import java.util.Map;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyStatisticsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: g */
    public static final Map<Integer, AttendanceContext.PunchResultEnum> f73165g = AttendanceContext.PunchResultEnum.valueOf();

    /* renamed from: a */
    public final List<PunchRecord> f73166a;

    /* renamed from: c */
    public final int f73168c;

    /* renamed from: d */
    public final String f73169d;

    /* renamed from: f */
    public InterfaceC19863c f73171f;

    /* renamed from: e */
    public final View.OnClickListener f73170e = new ViewOnClickListenerC19861a();

    /* renamed from: b */
    public final C5576h f73167b = new C5576h().mo18336x0(C25727R.drawable.icon_user_head_portrait).mo18337y(C25727R.drawable.icon_user_head_portrait).mo18257A(C25727R.drawable.icon_user_head_portrait);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsAdapter$a */
    public class ViewOnClickListenerC19861a implements View.OnClickListener {
        public ViewOnClickListenerC19861a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (DailyStatisticsAdapter.this.f73171f != null) {
                DailyStatisticsAdapter.this.f73171f.m78547a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsAdapter$b */
    public static class C19862b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final RoundedImageView f73173a;

        /* renamed from: b */
        public final TextView f73174b;

        /* renamed from: c */
        public final TextView f73175c;

        /* renamed from: d */
        public final TextView f73176d;

        /* renamed from: e */
        public final TextView f73177e;

        /* renamed from: f */
        public final View f73178f;

        /* renamed from: g */
        public final ImageView f73179g;

        /* renamed from: h */
        public final TextView f73180h;

        public C19862b(View itemView) {
            super(itemView);
            this.f73178f = itemView;
            this.f73173a = (RoundedImageView) itemView.findViewById(C8207R.id.userHeaderIcon);
            this.f73174b = (TextView) itemView.findViewById(C8207R.id.userNameTv);
            this.f73175c = (TextView) itemView.findViewById(C8207R.id.clockTv);
            this.f73179g = (ImageView) itemView.findViewById(C8207R.id.punchIconIv);
            this.f73180h = (TextView) itemView.findViewById(C8207R.id.punchInfoTv);
            this.f73177e = (TextView) itemView.findViewById(C8207R.id.clockTypeTv);
            this.f73176d = (TextView) itemView.findViewById(C8207R.id.clockWorkTypeTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.DailyStatisticsAdapter$c */
    public interface InterfaceC19863c {
        /* renamed from: a */
        void m78547a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73166a)) {
            return 0;
        }
        return this.f73166a.size();
    }

    /* renamed from: s */
    public void m78538s(InterfaceC19863c itemClickListener) {
        this.f73171f = itemClickListener;
    }

    public DailyStatisticsAdapter(List<PunchRecord> list, int duty, String punchName) {
        this.f73166a = list;
        this.f73168c = duty;
        this.f73169d = punchName;
    }

    /* renamed from: n */
    public static /* synthetic */ void m78533n(DailyStatisticsAdapter dailyStatisticsAdapter, int i11, View view) {
        dailyStatisticsAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dailyStatisticsAdapter.m78536q(view.getContext(), dailyStatisticsAdapter.f73166a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m78534o(DailyStatisticsAdapter dailyStatisticsAdapter, int i11, View view) {
        dailyStatisticsAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dailyStatisticsAdapter.m78536q(view.getContext(), dailyStatisticsAdapter.f73166a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q */
    private void m78536q(Context context, String puid) {
        if (!AccountManager.m97946E().m98012c0()) {
            C37762k.m155291a(context, null, puid);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Resources resources;
        int i11;
        Resources resources2;
        int i12;
        Resources resources3;
        int i13;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C19862b) {
            C19862b c19862b = (C19862b) holder;
            if (!C22766f.m91330a(this.f73166a)) {
                PunchRecord punchRecord = this.f73166a.get(position);
                if (C26117w.m106865q(punchRecord.getWifiMac()) && C26117w.m106865q(punchRecord.getWifiName())) {
                    if (!C26117w.m106865q(punchRecord.getBluetoothMac())) {
                        if (!C26117w.m106865q(punchRecord.getBluetoothName())) {
                            c19862b.f73179g.setImageResource(C8207R.mipmap.blue_tooth_punch_icon);
                            c19862b.f73180h.setText(punchRecord.getBluetoothName());
                        }
                    } else if (!C26117w.m106867s(punchRecord.getClockinAddress())) {
                        c19862b.f73179g.setImageResource(C8207R.drawable.punch_location_icon);
                        c19862b.f73180h.setText(punchRecord.getClockinAddress());
                    }
                } else if (!C26117w.m106867s(punchRecord.getWifiName())) {
                    c19862b.f73179g.setImageResource(C8207R.drawable.as_icon_wifi);
                    c19862b.f73180h.setText(punchRecord.getWifiName());
                }
                if (!C26117w.m106867s(punchRecord.getUname())) {
                    c19862b.f73174b.setText(punchRecord.getUname());
                }
                if (C26115u.m106829l(this.f73169d)) {
                    TextView textView = c19862b.f73176d;
                    if (this.f73168c == 1) {
                        resources = c19862b.f73178f.getResources();
                        i11 = C8207R.string.on_duty;
                    } else {
                        resources = c19862b.f73178f.getResources();
                        i11 = C8207R.string.off_work;
                    }
                    textView.setText(resources.getString(i11));
                } else {
                    c19862b.f73176d.setText(this.f73169d);
                }
                TextView textView2 = c19862b.f73176d;
                if (this.f73168c == 1) {
                    resources2 = c19862b.f73178f.getResources();
                    i12 = C8207R.mipmap.ds_icon_work;
                } else {
                    resources2 = c19862b.f73178f.getResources();
                    i12 = C8207R.mipmap.ds_icon_off_work;
                }
                textView2.setCompoundDrawablesWithIntrinsicBounds(resources2.getDrawable(i12), (Drawable) null, (Drawable) null, (Drawable) null);
                if (punchRecord.getCode() != 3) {
                    TextView textView3 = c19862b.f73176d;
                    if (this.f73168c == 1) {
                        resources3 = c19862b.f73178f.getResources();
                        i13 = C8207R.color.ds_color_base_blue;
                    } else {
                        resources3 = c19862b.f73178f.getResources();
                        i13 = C8207R.color.ds_color_base_green;
                    }
                    textView3.setTextColor(resources3.getColor(i13));
                    AttendanceContext.PunchResultEnum punchResultEnum = f73165g.get(Integer.valueOf(punchRecord.getPunchResult()));
                    if (punchResultEnum != null) {
                        c19862b.f73177e.setText(punchResultEnum.getName());
                        c19862b.f73177e.setTextColor(Color.parseColor(punchResultEnum.getColor()));
                    }
                } else {
                    c19862b.f73177e.setTextColor(c19862b.f73178f.getResources().getColor(C8207R.color.ds_color_base_gray));
                    c19862b.f73177e.setText(c19862b.f73178f.getResources().getString(C8207R.string.system_have_auto_punched));
                    c19862b.f73176d.setTextColor(c19862b.f73178f.getResources().getColor(C8207R.color.ds_color_base_gray));
                }
                ComponentCallbacks2C5403c.m17354E(c19862b.f73178f.getContext()).load(InterfaceC8509b.f27855n + punchRecord.getUid() + "_50").mo17535b(this.f73167b).m17547m1(c19862b.f73173a);
                c19862b.f73175c.setText(C20143w1.m79500q(punchRecord.getClockinDate()));
            }
            c19862b.f73178f.setTag(Integer.valueOf(position));
            c19862b.f73178f.setOnClickListener(this.f73170e);
            m78537r(c19862b, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19862b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_daily_statistics_adapter, parent, false));
    }

    /* renamed from: r */
    public final void m78537r(C19862b holder, final int position) {
        holder.f73173a.setOnClickListener(new View.OnClickListener() { // from class: pk.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailyStatisticsAdapter.m78533n(this.f142067a, position, view);
            }
        });
        holder.f73174b.setOnClickListener(new View.OnClickListener() { // from class: pk.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailyStatisticsAdapter.m78534o(this.f142072a, position, view);
            }
        });
    }
}
