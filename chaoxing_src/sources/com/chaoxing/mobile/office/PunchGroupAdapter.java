package com.chaoxing.mobile.office;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson2.C3893n;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.PunchRecord;
import com.chaoxing.mobile.office.utils.AttendanceContext;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.util.C22766f;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchGroupAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: g */
    public static final Map<Integer, AttendanceContext.PunchResultEnum> f72833g = AttendanceContext.PunchResultEnum.valueOf();

    /* renamed from: a */
    public final List<PunchRecord> f72834a;

    /* renamed from: c */
    public int f72836c;

    /* renamed from: f */
    public InterfaceC19789a f72839f;

    /* renamed from: b */
    public HashMap<Integer, Integer> f72835b = new HashMap<>();

    /* renamed from: d */
    public HashMap<Integer, boolean[]> f72837d = new HashMap<>();

    /* renamed from: e */
    public List<PunchRecord> f72838e = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.PunchGroupAdapter$a */
    public interface InterfaceC19789a {
        /* renamed from: a */
        void mo78104a(int position);

        /* renamed from: b */
        void mo78105b(int position);

        /* renamed from: c */
        void mo78106c(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.PunchGroupAdapter$b */
    public static class ViewOnClickListenerC19790b extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a */
        public final View f72840a;

        /* renamed from: b */
        public final View f72841b;

        /* renamed from: c */
        public final TextView f72842c;

        /* renamed from: d */
        public final TextView f72843d;

        /* renamed from: e */
        public final TextView f72844e;

        /* renamed from: f */
        public final TextView f72845f;

        /* renamed from: g */
        public final LinearLayout f72846g;

        /* renamed from: h */
        public final LinearLayout f72847h;

        /* renamed from: i */
        public final ImageView f72848i;

        /* renamed from: j */
        public final TextView f72849j;

        /* renamed from: k */
        public final LinearLayout f72850k;

        /* renamed from: l */
        public final ImageView f72851l;

        /* renamed from: m */
        public final ImageView f72852m;

        /* renamed from: n */
        public final TextView f72853n;

        /* renamed from: o */
        public final TextView f72854o;

        /* renamed from: p */
        public final TextView f72855p;

        /* renamed from: q */
        public final ImageView f72856q;

        /* renamed from: r */
        public final View f72857r;

        /* renamed from: s */
        public final ImageView f72858s;

        /* renamed from: t */
        public final TextView f72859t;

        public ViewOnClickListenerC19790b(View itemView) {
            super(itemView);
            this.f72840a = itemView;
            this.f72841b = itemView.findViewById(C8207R.id.recordLayout);
            this.f72842c = (TextView) itemView.findViewById(C8207R.id.clockSettingTimeTv);
            this.f72843d = (TextView) itemView.findViewById(C8207R.id.clockDateTimeTv);
            this.f72844e = (TextView) itemView.findViewById(C8207R.id.inValidPunchTv);
            this.f72846g = (LinearLayout) itemView.findViewById(C8207R.id.wifiLayout);
            this.f72847h = (LinearLayout) itemView.findViewById(C8207R.id.bluetoothLayout);
            this.f72848i = (ImageView) itemView.findViewById(C8207R.id.bluetoothIcon);
            this.f72849j = (TextView) itemView.findViewById(C8207R.id.bluetoothNameTv);
            this.f72850k = (LinearLayout) itemView.findViewById(C8207R.id.locationLayout);
            this.f72852m = (ImageView) itemView.findViewById(C8207R.id.wifiIcon);
            this.f72854o = (TextView) itemView.findViewById(C8207R.id.wifiNameTv);
            this.f72851l = (ImageView) itemView.findViewById(C8207R.id.locationIcon);
            this.f72853n = (TextView) itemView.findViewById(C8207R.id.locationTv);
            TextView textView = (TextView) itemView.findViewById(C8207R.id.updatePunchTv);
            this.f72855p = textView;
            this.f72856q = (ImageView) itemView.findViewById(C8207R.id.iv_upLine);
            this.f72857r = itemView.findViewById(C8207R.id.iv_bottomLine);
            this.f72858s = (ImageView) itemView.findViewById(C8207R.id.iv_circle);
            TextView textView2 = (TextView) itemView.findViewById(C8207R.id.viewRemarkTv);
            this.f72859t = textView2;
            this.f72845f = (TextView) itemView.findViewById(C8207R.id.noNeedPunchTv);
            textView.setOnClickListener(this);
            textView2.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: C */
    public final void m78087C(ViewOnClickListenerC19790b arHolder, int position) {
        PunchRecord punchRecord = this.f72834a.get(position);
        if (this.f72836c == position) {
            if (punchRecord.getClockinDate() != 0) {
                arHolder.f72858s.setImageResource(C8207R.drawable.icons_blue_hollow);
            } else {
                arHolder.f72858s.setImageResource(C8207R.drawable.punch_wifi_last);
            }
        }
    }

    /* renamed from: D */
    public final void m78088D(ViewOnClickListenerC19790b arHolder, int position) {
        PunchRecord punchRecord = this.f72834a.get(position);
        arHolder.f72845f.setVisibility(8);
        if (!punchRecord.isNeedToPunch()) {
            arHolder.f72845f.setVisibility(0);
        }
        if (punchRecord.getCode() == 3 || punchRecord.getClockinDate() == 0 || punchRecord.isNeedToPunch()) {
            return;
        }
        arHolder.f72845f.setVisibility(8);
    }

    /* renamed from: G */
    public final void m78091G(ViewOnClickListenerC19790b holder, int position) {
        PunchRecord punchRecord = this.f72834a.get(position);
        if (C26117w.m106867s(punchRecord.getRemark()) && C26117w.m106867s(punchRecord.getPicture())) {
            return;
        }
        holder.f72859t.setVisibility(0);
    }

    /* renamed from: H */
    public final void m78092H(ViewOnClickListenerC19790b arHolder, int position) {
        PunchRecord punchRecord = this.f72834a.get(position);
        arHolder.f72846g.setVisibility(8);
        arHolder.f72850k.setVisibility(8);
        arHolder.f72844e.setVisibility(8);
        arHolder.f72847h.setVisibility(8);
        if (!C26117w.m106867s(punchRecord.getWifiMac())) {
            arHolder.f72852m.setImageResource(punchRecord.getValid() == 1 ? C8207R.drawable.effective_wifi : C8207R.drawable.non_effective_wifi);
            arHolder.f72846g.setVisibility(0);
            arHolder.f72854o.setText(punchRecord.getWifiName());
        } else if (!C26117w.m106867s(punchRecord.getBluetoothMac())) {
            arHolder.f72848i.setImageResource(punchRecord.getValid() == 1 ? C8207R.mipmap.blue_tooth_punch_icon : C8207R.mipmap.blue_tooth_non_punch_icon);
            arHolder.f72847h.setVisibility(0);
            arHolder.f72849j.setText(punchRecord.getBluetoothName());
        } else if (!C26117w.m106867s(punchRecord.getClockinAddress())) {
            arHolder.f72851l.setImageResource(punchRecord.getValid() == 1 ? C8207R.drawable.effective_location : C8207R.drawable.non_effective_location);
            arHolder.f72850k.setVisibility(0);
            arHolder.f72853n.setText(punchRecord.getClockinAddress());
        }
        if (punchRecord.getValid() == 1) {
            arHolder.f72844e.setVisibility(8);
        } else {
            if (punchRecord.getClockinDate() == 0 || punchRecord.getValid() == 1) {
                return;
            }
            arHolder.f72844e.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f72834a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewOnClickListenerC19790b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_punch_attendance_rules, parent, false));
    }

    /* renamed from: p */
    public int m78093p() {
        return this.f72836c;
    }

    /* renamed from: q */
    public PunchRecord m78094q() {
        int i11 = this.f72836c;
        if (i11 < 0 || i11 > this.f72834a.size() - 1) {
            return null;
        }
        return this.f72834a.get(this.f72836c);
    }

    /* renamed from: r */
    public final void m78095r(ViewOnClickListenerC19790b arHolder, int position) {
        PunchRecord punchRecord = this.f72834a.get(position);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) arHolder.f72841b.getLayoutParams();
        if (punchRecord.isHideNode()) {
            arHolder.f72841b.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
            arHolder.f72841b.setVisibility(0);
        }
        arHolder.f72841b.setLayoutParams(layoutParams);
    }

    /* renamed from: s */
    public void m78096s() {
        this.f72838e.clear();
        if (!C22766f.m91330a(this.f72834a)) {
            for (int i11 = 0; i11 < this.f72834a.size(); i11++) {
                PunchRecord punchRecord = this.f72834a.get(i11);
                if (!punchRecord.isHideNode()) {
                    this.f72838e.add(punchRecord);
                }
            }
        }
        for (int i12 = 0; i12 < this.f72838e.size(); i12++) {
            int seq = this.f72838e.get(i12).getSeq() - 1;
            if (i12 == 0) {
                boolean[] zArr = {false, true};
                if (i12 == this.f72838e.size() - 1) {
                    zArr[1] = false;
                }
                this.f72837d.put(Integer.valueOf(seq), zArr);
            } else if (i12 == this.f72838e.size() - 1) {
                this.f72837d.put(Integer.valueOf(seq), new boolean[]{true, false});
            } else {
                this.f72837d.put(Integer.valueOf(seq), new boolean[]{true, true});
            }
        }
    }

    /* renamed from: w */
    public void m78100w(InterfaceC19789a onItemClickListener) {
        this.f72839f = onItemClickListener;
    }

    /* renamed from: x */
    public void m78101x(HashMap<Integer, Integer> punchResultSeqMap) {
        this.f72835b = punchResultSeqMap;
    }

    /* renamed from: y */
    public final void m78102y(ViewOnClickListenerC19790b arHolder, int position) {
        PunchRecord punchRecord = this.f72834a.get(position);
        if (!C26115u.m106829l(punchRecord.getPunchName())) {
            arHolder.f72842c.setText(String.format(arHolder.f72840a.getContext().getResources().getString(C8207R.string.time_for_punch), punchRecord.getPunchName(), C20143w1.m79488e(punchRecord.getSettingTime())));
        } else if ((position + 1) % 2 == 0) {
            arHolder.f72842c.setText(String.format(arHolder.f72840a.getContext().getResources().getString(C8207R.string.off_work_time), C20143w1.m79488e(punchRecord.getSettingTime())));
        } else {
            arHolder.f72842c.setText(String.format(arHolder.f72840a.getContext().getResources().getString(C8207R.string.work_time), C20143w1.m79488e(punchRecord.getSettingTime())));
        }
    }

    /* renamed from: z */
    public void m78103z(int position) {
        this.f72836c = position;
    }

    public PunchGroupAdapter(List<PunchRecord> punchRecords) {
        this.f72834a = punchRecords;
    }

    /* renamed from: n */
    public static /* synthetic */ void m78083n(PunchGroupAdapter punchGroupAdapter, int i11, View view) {
        punchGroupAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC19789a interfaceC19789a = punchGroupAdapter.f72839f;
        if (interfaceC19789a != null) {
            interfaceC19789a.mo78105b(i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o */
    public static /* synthetic */ void m78084o(PunchGroupAdapter punchGroupAdapter, int i11, View view) {
        punchGroupAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC19789a interfaceC19789a = punchGroupAdapter.f72839f;
        if (interfaceC19789a != null) {
            interfaceC19789a.mo78106c(i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: A */
    public final void m78085A(ViewOnClickListenerC19790b arHolder, final int position) {
        arHolder.f72855p.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchGroupAdapter.m78083n(this.f73098a, position, view);
            }
        });
    }

    /* renamed from: B */
    public final void m78086B(ViewOnClickListenerC19790b arHolder, final int position) {
        arHolder.f72859t.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.b1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PunchGroupAdapter.m78084o(this.f73491a, position, view);
            }
        });
    }

    /* renamed from: E */
    public final void m78089E(ViewOnClickListenerC19790b arHolder, int position) {
        int i11;
        int i12 = 8;
        arHolder.f72856q.setVisibility(8);
        arHolder.f72857r.setVisibility(8);
        boolean[] zArr = this.f72837d.get(Integer.valueOf(position));
        if (zArr != null) {
            ImageView imageView = arHolder.f72856q;
            if (zArr[0]) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            imageView.setVisibility(i11);
            View view = arHolder.f72857r;
            if (zArr[1]) {
                i12 = 0;
            }
            view.setVisibility(i12);
        }
    }

    /* renamed from: F */
    public final void m78090F(ViewOnClickListenerC19790b holder, int position) {
        PunchRecord punchRecord;
        boolean z11;
        holder.f72855p.setVisibility(8);
        PunchRecord punchRecord2 = this.f72834a.get(position);
        int size = this.f72834a.size() - 1;
        int i11 = position + 1;
        if (i11 <= this.f72834a.size() - 1) {
            punchRecord = this.f72834a.get(i11);
        } else {
            punchRecord = null;
        }
        if (this.f72836c - position == 1 && punchRecord != null && punchRecord.getClockinDate() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (punchRecord2.getDuty() == 1) {
            if (punchRecord2.getValid() != 1 && punchRecord2.getPunchLimitTimeBean().isInTimeRangeForPunchOn() && z11 && punchRecord2.isNeedToPunch()) {
                holder.f72855p.setVisibility(0);
            } else {
                holder.f72855p.setVisibility(8);
            }
        }
        if (punchRecord2.getDuty() == 2) {
            if (punchRecord2.getPunchLimitTimeBean().isInTimeRangeForPunchOff() && (z11 || position == size)) {
                int i12 = this.f72836c;
                if (position <= i12) {
                    if (position < i12) {
                        holder.f72855p.setVisibility(0);
                    }
                    if (position == size && punchRecord2.getClockinDate() != 0) {
                        holder.f72855p.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            }
            holder.f72855p.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (!C22766f.m91330a(this.f72834a)) {
            ViewOnClickListenerC19790b viewOnClickListenerC19790b = (ViewOnClickListenerC19790b) holder;
            m78089E(viewOnClickListenerC19790b, position);
            m78102y(viewOnClickListenerC19790b, position);
            m78099v(viewOnClickListenerC19790b, position);
            m78091G(viewOnClickListenerC19790b, position);
            m78092H(viewOnClickListenerC19790b, position);
            m78098u(viewOnClickListenerC19790b, position);
            m78087C(viewOnClickListenerC19790b, position);
            m78090F(viewOnClickListenerC19790b, position);
            m78088D(viewOnClickListenerC19790b, position);
            m78085A(viewOnClickListenerC19790b, position);
            m78086B(viewOnClickListenerC19790b, position);
            m78095r(viewOnClickListenerC19790b, position);
        }
    }

    /* renamed from: t */
    public boolean m78097t() {
        int iM78093p = m78093p() + 1;
        if (!C3893n.m10636a(this.f72835b) || this.f72835b.isEmpty()) {
            return true;
        }
        return !C3893n.m10636a(this.f72835b.get(Integer.valueOf(iM78093p)));
    }

    /* renamed from: u */
    public final void m78098u(ViewOnClickListenerC19790b arHolder, int position) {
        arHolder.f72856q.setBackgroundColor(arHolder.f72840a.getContext().getResources().getColor(C8207R.color.color_cccccc));
        arHolder.f72857r.setBackgroundColor(arHolder.f72840a.getContext().getResources().getColor(C8207R.color.color_cccccc));
        arHolder.f72858s.setImageResource(C8207R.drawable.punch_record_icon);
        PunchRecord punchRecord = this.f72834a.get(position);
        PunchRecord punchRecord2 = null;
        for (int i11 = position - 1; i11 >= 0; i11--) {
            punchRecord2 = this.f72834a.get(i11);
            if (!punchRecord2.isHideNode()) {
                break;
            }
        }
        if (punchRecord2 != null && punchRecord2.getClockinDate() != 0) {
            arHolder.f72856q.setBackgroundColor(arHolder.f72840a.getContext().getResources().getColor(C8207R.color.chaoxing_blue));
        }
        if (punchRecord.getClockinDate() != 0) {
            arHolder.f72858s.setImageResource(C8207R.drawable.icons_blue_hollow);
            arHolder.f72857r.setBackgroundColor(arHolder.f72840a.getContext().getResources().getColor(C8207R.color.chaoxing_blue));
        }
    }

    /* renamed from: v */
    public final void m78099v(ViewOnClickListenerC19790b holder, int position) {
        holder.f72843d.setText("");
        holder.f72843d.setVisibility(8);
        holder.f72859t.setVisibility(8);
        PunchRecord punchRecord = this.f72834a.get(position);
        if (punchRecord.getClockinDate() != 0) {
            holder.f72843d.setVisibility(0);
            if (punchRecord.getCode() == 3) {
                holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.ds_color_base_gray));
                holder.f72843d.setText(holder.f72840a.getResources().getString(C8207R.string.system_have_auto_punched));
                return;
            }
            if (punchRecord.getPunchResult() == 2 && punchRecord.getDuty() == 1) {
                if (punchRecord.getStatus() == 0) {
                    holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.color_333333));
                    holder.f72843d.setText(String.format(holder.f72840a.getContext().getResources().getString(C8207R.string.punch_time), C20143w1.m79500q(punchRecord.getClockinDate())));
                    return;
                } else {
                    holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.leave_early_punch_color));
                    holder.f72843d.setText(String.format(holder.f72840a.getContext().getResources().getString(C8207R.string.late_punch), C20143w1.m79500q(punchRecord.getClockinDate())));
                    return;
                }
            }
            if (punchRecord.getPunchResult() == 3 && punchRecord.getDuty() == 2) {
                if (punchRecord.getStatus() == 0) {
                    holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.color_333333));
                    holder.f72843d.setText(String.format(holder.f72840a.getContext().getResources().getString(C8207R.string.punch_time), C20143w1.m79500q(punchRecord.getClockinDate())));
                    return;
                } else {
                    holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.leave_early_punch_color));
                    holder.f72843d.setText(String.format(holder.f72840a.getContext().getResources().getString(C8207R.string.leave_early_punch), C20143w1.m79500q(punchRecord.getClockinDate())));
                    return;
                }
            }
            if (punchRecord.getStatus() == 0) {
                holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.color_333333));
            } else {
                holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.normal_punch_color));
            }
            holder.f72843d.setText(String.format(holder.f72840a.getContext().getResources().getString(C8207R.string.punch_time), C20143w1.m79500q(punchRecord.getClockinDate())));
            return;
        }
        if (position < this.f72836c && punchRecord.getStatus() == 1 && punchRecord.isNeedToPunch()) {
            holder.f72843d.setVisibility(0);
            HashMap<Integer, Integer> map = this.f72835b;
            if (map != null && map.size() > 0) {
                Integer num = this.f72835b.get(Integer.valueOf(punchRecord.getSeq()));
                if (num == null) {
                    holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.missing_punch_color));
                    holder.f72843d.setText(holder.f72840a.getContext().getResources().getString(C8207R.string.missing_punch));
                    return;
                }
                AttendanceContext.PunchResultEnum punchResultEnum = f72833g.get(num);
                if (punchResultEnum != null) {
                    holder.f72843d.setTextColor(Color.parseColor(punchResultEnum.getColor()));
                    holder.f72843d.setText(punchResultEnum.getName());
                    return;
                } else {
                    holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.missing_punch_color));
                    holder.f72843d.setText(holder.f72840a.getContext().getResources().getString(C8207R.string.missing_punch));
                    return;
                }
            }
            holder.f72843d.setTextColor(holder.f72840a.getContext().getResources().getColor(C8207R.color.missing_punch_color));
            holder.f72843d.setText(holder.f72840a.getContext().getResources().getString(C8207R.string.missing_punch));
        }
    }
}
