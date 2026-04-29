package com.chaoxing.mobile.office;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.PunchNameBean;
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
public class UserPunchRecordAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: l */
    public static final Map<Integer, AttendanceContext.PunchResultEnum> f72947l = AttendanceContext.PunchResultEnum.valueOf();

    /* renamed from: b */
    public final List<PunchRecord> f72949b;

    /* renamed from: c */
    public boolean f72950c;

    /* renamed from: d */
    public boolean f72951d;

    /* renamed from: f */
    public int f72953f;

    /* renamed from: g */
    public List<PunchNameBean> f72954g;

    /* renamed from: i */
    public boolean f72956i;

    /* renamed from: k */
    public InterfaceC19806a f72958k;

    /* renamed from: a */
    public HashMap<Integer, Integer> f72948a = new HashMap<>();

    /* renamed from: e */
    public int f72952e = -1;

    /* renamed from: h */
    public HashMap<Integer, boolean[]> f72955h = new HashMap<>();

    /* renamed from: j */
    public List<PunchRecord> f72957j = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.UserPunchRecordAdapter$a */
    public interface InterfaceC19806a {
        /* renamed from: a */
        void mo78074a(int position);

        /* renamed from: b */
        void mo78075b(int position);

        /* renamed from: c */
        void mo78076c(int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.UserPunchRecordAdapter$b */
    public static class C19807b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final View f72959a;

        /* renamed from: b */
        public final View f72960b;

        /* renamed from: c */
        public final TextView f72961c;

        /* renamed from: d */
        public final TextView f72962d;

        /* renamed from: e */
        public final TextView f72963e;

        /* renamed from: f */
        public final ImageView f72964f;

        /* renamed from: g */
        public final View f72965g;

        /* renamed from: h */
        public final TextView f72966h;

        /* renamed from: i */
        public final TextView f72967i;

        /* renamed from: j */
        public final TextView f72968j;

        /* renamed from: k */
        public final LinearLayout f72969k;

        /* renamed from: l */
        public final LinearLayout f72970l;

        /* renamed from: m */
        public final LinearLayout f72971m;

        /* renamed from: n */
        public final LinearLayout f72972n;

        /* renamed from: o */
        public final LinearLayout f72973o;

        /* renamed from: p */
        public final ImageView f72974p;

        /* renamed from: q */
        public final TextView f72975q;

        /* renamed from: r */
        public final ImageView f72976r;

        /* renamed from: s */
        public final TextView f72977s;

        /* renamed from: t */
        public final ImageView f72978t;

        /* renamed from: u */
        public final ImageView f72979u;

        /* renamed from: v */
        public final ImageView f72980v;

        public C19807b(View itemView) {
            super(itemView);
            this.f72959a = itemView;
            this.f72960b = itemView.findViewById(C8207R.id.recordLayout);
            this.f72962d = (TextView) itemView.findViewById(C8207R.id.wifiNameTv);
            this.f72961c = (TextView) itemView.findViewById(C8207R.id.locationTv);
            this.f72964f = (ImageView) itemView.findViewById(C8207R.id.iv_upLine);
            this.f72965g = itemView.findViewById(C8207R.id.divider_bottom);
            this.f72966h = (TextView) itemView.findViewById(C8207R.id.clockDateTimeTv);
            this.f72967i = (TextView) itemView.findViewById(C8207R.id.inValidPunchTv);
            this.f72968j = (TextView) itemView.findViewById(C8207R.id.punchTimeTv);
            this.f72969k = (LinearLayout) itemView.findViewById(C8207R.id.wifiLayout);
            this.f72971m = (LinearLayout) itemView.findViewById(C8207R.id.bluetoothLayout);
            this.f72970l = (LinearLayout) itemView.findViewById(C8207R.id.locationLayout);
            this.f72963e = (TextView) itemView.findViewById(C8207R.id.bluetoothNameTv);
            this.f72974p = (ImageView) itemView.findViewById(C8207R.id.remarkIv);
            this.f72975q = (TextView) itemView.findViewById(C8207R.id.remarkTv);
            this.f72972n = (LinearLayout) itemView.findViewById(C8207R.id.remarkLayout);
            this.f72973o = (LinearLayout) itemView.findViewById(C8207R.id.remarkTextLayout);
            this.f72976r = (ImageView) itemView.findViewById(C8207R.id.iv_circle);
            this.f72977s = (TextView) itemView.findViewById(C8207R.id.updatePunchTv);
            this.f72978t = (ImageView) itemView.findViewById(C8207R.id.wifiIcon);
            this.f72979u = (ImageView) itemView.findViewById(C8207R.id.bluetoothIcon);
            this.f72980v = (ImageView) itemView.findViewById(C8207R.id.locationIcon);
        }
    }

    /* renamed from: z */
    public void m78264z() {
        this.f72950c = true;
    }

    /* renamed from: A */
    public final void m78249A(C19807b arHolder, int position) {
        PunchRecord punchRecord = this.f72949b.get(position);
        if (this.f72951d && this.f72952e == position) {
            if (punchRecord.getClockinDate() != 0) {
                arHolder.f72976r.setImageResource(C8207R.drawable.punch_record_icon);
            } else {
                arHolder.f72976r.setImageResource(C8207R.drawable.punch_wifi_last);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f72949b.size();
    }

    /* renamed from: o */
    public final void m78253o(C19807b holder, PunchRecord p11) {
        HashMap<Integer, Integer> map = this.f72948a;
        if (map == null || map.size() <= 0) {
            holder.f72968j.setText(holder.f72959a.getContext().getResources().getString(C8207R.string.missing_punch));
            return;
        }
        Integer num = this.f72948a.get(Integer.valueOf(p11.getSeq()));
        if (num == null) {
            holder.f72968j.setText(holder.f72959a.getContext().getResources().getString(C8207R.string.missing_punch));
            return;
        }
        AttendanceContext.PunchResultEnum punchResultEnum = f72947l.get(num);
        if (punchResultEnum != null) {
            holder.f72968j.setTextColor(Color.parseColor(punchResultEnum.getColor()));
            holder.f72968j.setText(punchResultEnum.getName());
        } else {
            holder.f72968j.setTextColor(holder.f72959a.getContext().getResources().getColor(C8207R.color.missing_punch_color));
            holder.f72968j.setText(holder.f72959a.getContext().getResources().getString(C8207R.string.missing_punch));
        }
    }

    /* renamed from: p */
    public void m78254p(boolean hasSeq) {
        this.f72956i = hasSeq;
    }

    /* renamed from: q */
    public final void m78255q(C19807b holder, int position) {
        PunchRecord punchRecord = this.f72949b.get(position);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) holder.f72960b.getLayoutParams();
        if (punchRecord.isHideNode()) {
            holder.f72960b.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
            holder.f72960b.setVisibility(0);
        }
        holder.f72960b.setLayoutParams(layoutParams);
    }

    /* renamed from: r */
    public void m78256r() {
        this.f72957j.clear();
        if (!C22766f.m91330a(this.f72949b)) {
            for (int i11 = 0; i11 < this.f72949b.size(); i11++) {
                PunchRecord punchRecord = this.f72949b.get(i11);
                if (!punchRecord.isHideNode()) {
                    this.f72957j.add(punchRecord);
                }
            }
        }
        for (int i12 = 0; i12 < this.f72957j.size(); i12++) {
            int seq = this.f72957j.get(i12).getSeq() - 1;
            if (i12 == 0) {
                boolean[] zArr = {false, true};
                if (i12 == this.f72957j.size() - 1) {
                    zArr[1] = false;
                }
                this.f72955h.put(Integer.valueOf(seq), zArr);
            } else if (i12 == this.f72957j.size() - 1) {
                this.f72955h.put(Integer.valueOf(seq), new boolean[]{true, false});
            } else {
                this.f72955h.put(Integer.valueOf(seq), new boolean[]{true, true});
            }
        }
    }

    /* renamed from: s */
    public final void m78257s(C19807b holder, int position) throws Resources.NotFoundException {
        PunchRecord punchRecord = this.f72949b.get(position);
        holder.f72968j.setVisibility(8);
        holder.f72970l.setVisibility(8);
        holder.f72969k.setVisibility(8);
        holder.f72971m.setVisibility(8);
        holder.f72967i.setVisibility(8);
        holder.f72961c.setText("");
        holder.f72962d.setText("");
        holder.f72963e.setText("");
        holder.f72968j.setText("");
        holder.f72966h.setText("");
        m78252D(holder, position);
        if (!C26117w.m106865q(punchRecord.getWifiMac())) {
            holder.f72962d.setText(punchRecord.getWifiName());
            holder.f72969k.setVisibility(0);
        } else if (!C26117w.m106865q(punchRecord.getBluetoothMac())) {
            holder.f72971m.setVisibility(0);
            holder.f72963e.setText(punchRecord.getBluetoothName());
        } else if (!C26117w.m106865q(punchRecord.getClockinAddress())) {
            holder.f72961c.setText(punchRecord.getClockinAddress());
            holder.f72970l.setVisibility(0);
        }
        if (C26117w.m106867s(punchRecord.getPunchTimeStr())) {
            holder.f72968j.setVisibility(8);
            String string = holder.f72959a.getContext().getResources().getString(C8207R.string.on_duty);
            String string2 = holder.f72959a.getContext().getResources().getString(C8207R.string.off_work);
            if (!C22766f.m91330a(this.f72954g)) {
                string = this.f72954g.get(0).getStartName();
                string2 = this.f72954g.get(0).getEndName();
            }
            if (punchRecord.getDuty() == 1) {
                holder.f72966h.setText(String.format(holder.f72959a.getContext().getResources().getString(C8207R.string.time_for_punch), string, C20143w1.m79500q(punchRecord.getClockinDate())));
                return;
            } else {
                if (punchRecord.getDuty() == 2) {
                    holder.f72966h.setText(String.format(holder.f72959a.getContext().getResources().getString(C8207R.string.time_for_punch), string2, C20143w1.m79500q(punchRecord.getClockinDate())));
                    return;
                }
                return;
            }
        }
        holder.f72968j.setVisibility(0);
        if (!C26115u.m106829l(punchRecord.getPunchName())) {
            holder.f72966h.setText(String.format(holder.f72959a.getContext().getResources().getString(C8207R.string.time_for_punch), punchRecord.getPunchName(), punchRecord.getSettingTime()));
        } else if ((position + 1) % 2 == 0) {
            holder.f72966h.setText(String.format(holder.f72959a.getContext().getResources().getString(C8207R.string.off_work_time), punchRecord.getSettingTime()));
        } else {
            holder.f72966h.setText(String.format(holder.f72959a.getContext().getResources().getString(C8207R.string.work_time), punchRecord.getSettingTime()));
        }
        if (punchRecord.getClockinDate() == 0) {
            holder.f72968j.setVisibility(8);
            if (this.f72953f != 0) {
                holder.f72968j.setVisibility(0);
                holder.f72968j.setTextColor(holder.f72959a.getContext().getResources().getColor(C8207R.color.missing_punch_color));
            }
            if (!this.f72951d) {
                if (punchRecord.isNeedToPunch()) {
                    m78253o(holder, punchRecord);
                    return;
                }
                return;
            } else {
                if (position >= this.f72952e || !punchRecord.isNeedToPunch()) {
                    return;
                }
                m78253o(holder, punchRecord);
                return;
            }
        }
        if (this.f72953f == 0) {
            holder.f72968j.setTextColor(holder.f72959a.getContext().getResources().getColor(C8207R.color.color_333333));
        }
        if (punchRecord.getValid() != 1) {
            holder.f72967i.setVisibility(0);
        }
        if (!C26117w.m106867s(punchRecord.getWifiMac())) {
            holder.f72978t.setImageResource(punchRecord.getValid() == 1 ? C8207R.drawable.effective_wifi : C8207R.drawable.non_effective_wifi);
        } else if (!C26117w.m106867s(punchRecord.getBluetoothMac())) {
            holder.f72979u.setImageResource(punchRecord.getValid() == 1 ? C8207R.mipmap.blue_tooth_punch_icon : C8207R.mipmap.blue_tooth_non_punch_icon);
        } else if (!C26117w.m106867s(punchRecord.getClockinAddress())) {
            holder.f72980v.setImageResource(punchRecord.getValid() == 1 ? C8207R.drawable.effective_location : C8207R.drawable.non_effective_location);
        }
        if (punchRecord.getCode() == 3) {
            holder.f72968j.setTextColor(holder.f72959a.getContext().getResources().getColor(C8207R.color.ds_color_base_gray));
            holder.f72968j.setText(holder.f72959a.getContext().getResources().getString(C8207R.string.system_have_auto_punched));
            return;
        }
        if (punchRecord.getPunchResult() == 1) {
            if (this.f72953f != 0) {
                holder.f72968j.setTextColor(holder.f72959a.getContext().getResources().getColor(C8207R.color.normal_punch_color));
            }
            holder.f72968j.setText(String.format(holder.f72959a.getContext().getResources().getString(C8207R.string.punch_time), C20143w1.m79500q(punchRecord.getClockinDate())));
        } else if (punchRecord.getPunchResult() == 2) {
            if (this.f72953f != 0) {
                holder.f72968j.setTextColor(holder.f72959a.getContext().getResources().getColor(C8207R.color.leave_early_punch_color));
            }
            holder.f72968j.setText(String.format(holder.f72959a.getContext().getResources().getString(C8207R.string.late_punch), C20143w1.m79500q(punchRecord.getClockinDate())));
        } else if (punchRecord.getPunchResult() == 3) {
            if (this.f72953f != 0) {
                holder.f72968j.setTextColor(holder.f72959a.getContext().getResources().getColor(C8207R.color.leave_early_punch_color));
            }
            holder.f72968j.setText(String.format(holder.f72959a.getContext().getResources().getString(C8207R.string.leave_early_punch), C20143w1.m79500q(punchRecord.getClockinDate())));
        }
    }

    /* renamed from: t */
    public void m78258t(InterfaceC19806a onItemClickListener) {
        this.f72958k = onItemClickListener;
    }

    /* renamed from: u */
    public void m78259u(List<PunchNameBean> list) {
        this.f72954g = list;
    }

    /* renamed from: v */
    public void m78260v(HashMap<Integer, Integer> punchResultSeqMap) {
        this.f72948a = punchResultSeqMap;
    }

    /* renamed from: w */
    public void m78261w(int status) {
        this.f72953f = status;
    }

    /* renamed from: x */
    public void m78262x(int punchPosition) {
        this.f72952e = punchPosition;
    }

    /* renamed from: y */
    public void m78263y(boolean today) {
        this.f72951d = today;
    }

    public UserPunchRecordAdapter(List<PunchRecord> punchRecords) {
        this.f72949b = punchRecords;
    }

    /* renamed from: n */
    public static /* synthetic */ void m78248n(UserPunchRecordAdapter userPunchRecordAdapter, int i11, View view) {
        userPunchRecordAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC19806a interfaceC19806a = userPunchRecordAdapter.f72958k;
        if (interfaceC19806a != null) {
            interfaceC19806a.mo78076c(i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: B */
    public final void m78250B(C19807b holder, final int position) {
        holder.f72972n.setVisibility(8);
        PunchRecord punchRecord = this.f72949b.get(position);
        if (this.f72950c) {
            if (!C26117w.m106867s(punchRecord.getPicture()) || !C26117w.m106867s(punchRecord.getRemark())) {
                holder.f72972n.setVisibility(0);
                holder.f72973o.setVisibility(8);
                holder.f72974p.setVisibility(8);
                if (!C26117w.m106867s(punchRecord.getRemark())) {
                    holder.f72973o.setVisibility(0);
                    holder.f72975q.setText(punchRecord.getRemark());
                }
                if (!C26117w.m106867s(punchRecord.getPicture())) {
                    holder.f72974p.setVisibility(0);
                    ComponentCallbacks2C5403c.m17354E(holder.f72959a.getContext()).load(punchRecord.getPicture()).m17547m1(holder.f72974p);
                    holder.f72974p.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.office.k2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            UserPunchRecordAdapter.m78248n(this.f73610a, position, view);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: C */
    public final void m78251C(C19807b holder, int position) {
        holder.f72977s.setVisibility(8);
        holder.f72976r.setImageResource(C8207R.drawable.punch_record_icon);
        if (position == this.f72949b.size() - 1 && !this.f72950c) {
            holder.f72976r.setImageResource(C8207R.drawable.punch_wifi_last);
        }
    }

    /* renamed from: D */
    public final void m78252D(C19807b holder, int position) {
        int i11;
        int i12 = 8;
        holder.f72964f.setVisibility(8);
        holder.f72965g.setVisibility(8);
        if (!this.f72956i) {
            if (position == 0) {
                holder.f72964f.setVisibility(8);
                holder.f72965g.setVisibility(0);
            } else {
                holder.f72964f.setVisibility(0);
                holder.f72965g.setVisibility(0);
            }
            if (position == this.f72949b.size() - 1) {
                holder.f72965g.setVisibility(8);
                return;
            }
            return;
        }
        boolean[] zArr = this.f72955h.get(Integer.valueOf(position));
        if (zArr != null) {
            ImageView imageView = holder.f72964f;
            if (zArr[0]) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            imageView.setVisibility(i11);
            View view = holder.f72965g;
            if (zArr[1]) {
                i12 = 0;
            }
            view.setVisibility(i12);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C19807b c19807b = (C19807b) holder;
        if (!C22766f.m91330a(this.f72949b)) {
            m78252D(c19807b, position);
            m78257s(c19807b, position);
            m78250B(c19807b, position);
            m78251C(c19807b, position);
            m78249A(c19807b, position);
            m78255q(c19807b, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19807b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_user_punch_card, parent, false));
    }
}
