package com.chaoxing.mobile.office.attendance.statistics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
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
import com.chaoxing.mobile.office.attendance.statistics.UnPunchedPersonAdapter;
import com.chaoxing.mobile.office.bean.ClockUser;
import com.chaoxing.mobile.office.utils.AttendanceContext;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.widget.roundedimageview.RoundedImageView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import java.util.Map;
import p770mj.C37762k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UnPunchedPersonAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: g */
    public static final Map<Integer, AttendanceContext.PunchResultEnum> f73475g = AttendanceContext.PunchResultEnum.valueOf();

    /* renamed from: a */
    public final List<ClockUser> f73476a;

    /* renamed from: c */
    public final int f73478c;

    /* renamed from: d */
    public final String f73479d;

    /* renamed from: f */
    public InterfaceC19921c f73481f;

    /* renamed from: e */
    public final View.OnClickListener f73480e = new ViewOnClickListenerC19919a();

    /* renamed from: b */
    public final C5576h f73477b = new C5576h().mo18336x0(C25727R.drawable.icon_user_head_portrait).mo18337y(C25727R.drawable.icon_user_head_portrait).mo18257A(C25727R.drawable.icon_user_head_portrait);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.UnPunchedPersonAdapter$a */
    public class ViewOnClickListenerC19919a implements View.OnClickListener {
        public ViewOnClickListenerC19919a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (UnPunchedPersonAdapter.this.f73481f != null) {
                UnPunchedPersonAdapter.this.f73481f.m78916a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.UnPunchedPersonAdapter$b */
    public static class C19920b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final RoundedImageView f73483a;

        /* renamed from: b */
        public final TextView f73484b;

        /* renamed from: c */
        public final TextView f73485c;

        /* renamed from: d */
        public final TextView f73486d;

        /* renamed from: e */
        public final View f73487e;

        public C19920b(View itemView) {
            super(itemView);
            this.f73487e = itemView;
            this.f73483a = (RoundedImageView) itemView.findViewById(C8207R.id.userHeaderIcon);
            this.f73484b = (TextView) itemView.findViewById(C8207R.id.userNameTv);
            this.f73485c = (TextView) itemView.findViewById(C8207R.id.clockWorkTypeTv);
            this.f73486d = (TextView) itemView.findViewById(C8207R.id.clockTypeTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.attendance.statistics.UnPunchedPersonAdapter$c */
    public interface InterfaceC19921c {
        /* renamed from: a */
        void m78916a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f73476a)) {
            return 0;
        }
        return this.f73476a.size();
    }

    /* renamed from: s */
    public void m78910s(InterfaceC19921c itemClickListener) {
        this.f73481f = itemClickListener;
    }

    public UnPunchedPersonAdapter(List<ClockUser> list, int duty, String punchName) {
        this.f73478c = duty;
        this.f73479d = punchName;
        this.f73476a = list;
    }

    /* renamed from: n */
    public static /* synthetic */ void m78905n(UnPunchedPersonAdapter unPunchedPersonAdapter, int i11, View view) {
        unPunchedPersonAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        unPunchedPersonAdapter.m78908q(view.getContext(), unPunchedPersonAdapter.f73476a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m78906o(UnPunchedPersonAdapter unPunchedPersonAdapter, int i11, View view) {
        unPunchedPersonAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        unPunchedPersonAdapter.m78908q(view.getContext(), unPunchedPersonAdapter.f73476a.get(i11).getUid());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: q */
    private void m78908q(Context context, String puid) {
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
        if (holder instanceof C19920b) {
            C19920b c19920b = (C19920b) holder;
            if (!C22766f.m91330a(this.f73476a)) {
                ClockUser clockUser = this.f73476a.get(position);
                c19920b.f73484b.setText(clockUser.getUname());
                TextView textView = c19920b.f73485c;
                if (this.f73478c == 1) {
                    resources = c19920b.f73487e.getResources();
                    i11 = C8207R.mipmap.ds_icon_work;
                } else {
                    resources = c19920b.f73487e.getResources();
                    i11 = C8207R.mipmap.ds_icon_off_work;
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(resources.getDrawable(i11), (Drawable) null, (Drawable) null, (Drawable) null);
                if (C26115u.m106829l(this.f73479d)) {
                    TextView textView2 = c19920b.f73485c;
                    if (this.f73478c == 1) {
                        resources2 = c19920b.f73487e.getResources();
                        i12 = C8207R.string.on_duty;
                    } else {
                        resources2 = c19920b.f73487e.getResources();
                        i12 = C8207R.string.off_work;
                    }
                    textView2.setText(resources2.getString(i12));
                } else {
                    c19920b.f73485c.setText(this.f73479d);
                }
                TextView textView3 = c19920b.f73485c;
                if (this.f73478c == 1) {
                    resources3 = c19920b.f73487e.getResources();
                    i13 = C8207R.color.ds_color_base_blue;
                } else {
                    resources3 = c19920b.f73487e.getResources();
                    i13 = C8207R.color.ds_color_base_green;
                }
                textView3.setTextColor(resources3.getColor(i13));
                AttendanceContext.PunchResultEnum punchResultEnum = f73475g.get(Integer.valueOf(clockUser.getPunchResult()));
                if (punchResultEnum != null) {
                    c19920b.f73486d.setText(punchResultEnum.getName());
                    c19920b.f73486d.setTextColor(Color.parseColor(punchResultEnum.getColor()));
                }
                ComponentCallbacks2C5403c.m17354E(c19920b.f73487e.getContext()).load(InterfaceC8509b.f27855n + clockUser.getUid() + "_50").mo17535b(this.f73477b).m17547m1(c19920b.f73483a);
            }
            c19920b.f73487e.setTag(Integer.valueOf(position));
            c19920b.f73487e.setOnClickListener(this.f73480e);
            m78909r(c19920b, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19920b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_unpunched_person_list, parent, false));
    }

    /* renamed from: r */
    public final void m78909r(C19920b holder, final int position) {
        holder.f73483a.setOnClickListener(new View.OnClickListener() { // from class: pk.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnPunchedPersonAdapter.m78906o(this.f142135a, position, view);
            }
        });
        holder.f73484b.setOnClickListener(new View.OnClickListener() { // from class: pk.z1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnPunchedPersonAdapter.m78905n(this.f142140a, position, view);
            }
        });
    }
}
