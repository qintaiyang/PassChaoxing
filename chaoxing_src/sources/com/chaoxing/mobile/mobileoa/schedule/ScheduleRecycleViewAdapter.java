package com.chaoxing.mobile.mobileoa.schedule;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.util.C22766f;
import com.daimajia.swipe.adapters.RecyclerSwipeAdapter;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import ne.C37914j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleRecycleViewAdapter extends RecyclerSwipeAdapter<RecyclerView.ViewHolder> {

    /* renamed from: b */
    public List<ScheduleInfo> f61593b;

    /* renamed from: c */
    public ScheduleFragment f61594c;

    /* renamed from: d */
    public ScheduleViewHolder f61595d;

    /* renamed from: e */
    public ScheduleColumnHolder f61596e;

    /* renamed from: f */
    public InterfaceC17241d f61597f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ScheduleColumnHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f61598a;

        public ScheduleColumnHolder(View view) {
            super(view);
            this.f61598a = (TextView) view.findViewById(C8207R.id.schedule_group_lab);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ScheduleViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public LinearLayout f61600a;

        /* renamed from: b */
        public CheckBox f61601b;

        /* renamed from: c */
        public TextView f61602c;

        /* renamed from: d */
        public TextView f61603d;

        /* renamed from: e */
        public ImageView f61604e;

        /* renamed from: f */
        public ImageView f61605f;

        /* renamed from: g */
        public ImageView f61606g;

        public ScheduleViewHolder(View view) {
            super(view);
            this.f61602c = (TextView) view.findViewById(C8207R.id.schedule_title);
            this.f61601b = (CheckBox) view.findViewById(C8207R.id.schedule_done_state);
            this.f61600a = (LinearLayout) view.findViewById(C8207R.id.schedule_remind_info);
            this.f61603d = (TextView) view.findViewById(C8207R.id.schedule_happen_time);
            this.f61604e = (ImageView) view.findViewById(C8207R.id.schedule_remind_icon);
            this.f61605f = (ImageView) view.findViewById(C8207R.id.onr_key_type);
            this.f61606g = (ImageView) view.findViewById(C8207R.id.schedule_red_dot);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleRecycleViewAdapter$a */
    public class ViewOnClickListenerC17238a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f61608a;

        public ViewOnClickListenerC17238a(final int val$position) {
            this.f61608a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ScheduleRecycleViewAdapter.this.f61597f.mo66748q6(this.f61608a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleRecycleViewAdapter$b */
    public class C17239b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ int f61610a;

        public C17239b(final int val$position) {
            this.f61610a = val$position;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ScheduleRecycleViewAdapter.this.f61597f.mo66740a4(this.f61610a, isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleRecycleViewAdapter$c */
    public class ViewOnClickListenerC17240c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f61612a;

        public ViewOnClickListenerC17240c(final int val$position) {
            this.f61612a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ScheduleRecycleViewAdapter.this.f61597f.mo66745o2(this.f61612a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.ScheduleRecycleViewAdapter$d */
    public interface InterfaceC17241d {
        /* renamed from: a4 */
        void mo66740a4(int position, boolean isChecked);

        /* renamed from: o2 */
        void mo66745o2(int position);

        /* renamed from: q6 */
        void mo66748q6(int position);
    }

    @Override // com.daimajia.swipe.adapters.RecyclerSwipeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == 1 ? new ScheduleColumnHolder(View.inflate(parent.getContext(), C8207R.layout.layout_schedule_list_column, null)) : new ScheduleViewHolder(View.inflate(parent.getContext(), C8207R.layout.item_oa_schedule, null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f61593b)) {
            return 0;
        }
        return this.f61593b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.f61593b.get(position).getFlag() == 1) {
            return 1;
        }
        if (this.f61593b.get(position).getDonestate() == 1) {
            return 2;
        }
        return this.f61593b.get(position).getRemindState() == 0 ? 3 : 4;
    }

    /* renamed from: n */
    public void m66762n(List<ScheduleInfo> dataInfo) {
        this.f61593b = dataInfo;
    }

    /* renamed from: o */
    public void m66763o(InterfaceC17241d onActionListener) {
        this.f61597f = onActionListener;
    }

    public ScheduleRecycleViewAdapter(ScheduleFragment fragment, List<ScheduleInfo> dataInfo) {
        this.f61593b = dataInfo;
        this.f61594c = fragment;
    }

    @Override // com.daimajia.swipe.adapters.RecyclerSwipeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        int color;
        boolean z11;
        boolean z12;
        int i11;
        int i12;
        int i13;
        int color2;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (getItemViewType(position) == 1) {
            ScheduleColumnHolder scheduleColumnHolder = (ScheduleColumnHolder) holder;
            this.f61596e = scheduleColumnHolder;
            scheduleColumnHolder.f61598a.setText(this.f61593b.get(position).getTitle());
            return;
        }
        this.f61595d = (ScheduleViewHolder) holder;
        ScheduleInfo scheduleInfo = this.f61593b.get(position);
        if (C26117w.m106865q(scheduleInfo.getAttContent())) {
            this.f61595d.f61605f.setVisibility(8);
        } else {
            C6514d.m23592a(this.f61594c.getContext(), 5.0f);
            this.f61595d.f61605f.setVisibility(8);
            Attachment attachmentM156009a = C37914j.m156009a(scheduleInfo.getAttContent());
            if (attachmentM156009a != null && attachmentM156009a.getAttachmentType() == 8) {
                if (attachmentM156009a.getAtt_notice().getSourceType() == 1000) {
                    this.f61595d.f61605f.setImageResource(C8207R.drawable.schedule_onekey_type_zhannei);
                } else if (attachmentM156009a.getAtt_notice().getSourceType() == 4000) {
                    this.f61595d.f61605f.setImageResource(C8207R.drawable.schedule_onekey_type_shenpi);
                } else {
                    this.f61595d.f61605f.setImageResource(C8207R.drawable.schedule_onekey_type_notice);
                }
            } else if (attachmentM156009a != null && attachmentM156009a.getAttachmentType() == 42) {
                this.f61595d.f61605f.setImageResource(C8207R.drawable.schedule_onekey_type_xiaoxi);
            } else if (attachmentM156009a != null && attachmentM156009a.getAttachmentType() == 2) {
                this.f61595d.f61605f.setImageResource(C8207R.drawable.schedule_onekey_type_note);
            }
        }
        this.f61595d.f61602c.setText(scheduleInfo.getTitle());
        TextView textView = this.f61595d.f61602c;
        if (scheduleInfo.getDonestate() == 1) {
            color = Color.parseColor("#999999");
        } else {
            color = Color.parseColor("#333333");
        }
        textView.setTextColor(color);
        this.f61595d.f61602c.setOnClickListener(new ViewOnClickListenerC17238a(position));
        if (scheduleInfo.getDonestate() == 0) {
            if (scheduleInfo.getPrioritynew() == 2) {
                this.f61595d.f61601b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.selector_schedule_priority_high_cb, 0, 0, 0);
            } else if (scheduleInfo.getPrioritynew() == 1) {
                this.f61595d.f61601b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.selector_schedule_priority_mid_cb, 0, 0, 0);
            } else {
                this.f61595d.f61601b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.selector_schedule_priority_no_cb, 0, 0, 0);
            }
        } else {
            this.f61595d.f61601b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.selector_schedule_priority_no_cb, 0, 0, 0);
        }
        CheckBox checkBox = this.f61595d.f61601b;
        if (scheduleInfo.getDonestate() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        checkBox.setChecked(z11);
        this.f61595d.f61601b.setOnCheckedChangeListener(new C17239b(position));
        LinearLayout linearLayout = this.f61595d.f61600a;
        if (scheduleInfo.getDonestate() == 1) {
            z12 = false;
        } else {
            z12 = true;
        }
        linearLayout.setClickable(z12);
        this.f61595d.f61600a.setOnClickListener(new ViewOnClickListenerC17240c(position));
        TextView textView2 = this.f61595d.f61603d;
        if (scheduleInfo.getHappentime() == 0) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        textView2.setVisibility(i11);
        this.f61595d.f61603d.setText(C17268t.m66920c(this.f61594c.getContext(), scheduleInfo.getHappentime()));
        if (scheduleInfo.getDonestate() == 0) {
            TextView textView3 = this.f61595d.f61603d;
            if (scheduleInfo.getHappentime() < System.currentTimeMillis()) {
                color2 = Color.parseColor("#ff7061");
            } else {
                color2 = Color.parseColor("#333333");
            }
            textView3.setTextColor(color2);
        } else {
            this.f61595d.f61603d.setTextColor(Color.parseColor("#999999"));
        }
        ImageView imageView = this.f61595d.f61604e;
        if (scheduleInfo.getDonestate() == 1) {
            i12 = C8207R.drawable.schedule_clock_icon_grey;
        } else {
            i12 = C8207R.drawable.schedule_calendar_remind_icon_checked;
        }
        imageView.setImageResource(i12);
        ImageView imageView2 = this.f61595d.f61604e;
        if (scheduleInfo.getRemindState() == 1) {
            i13 = 0;
        } else {
            i13 = 8;
        }
        imageView2.setVisibility(i13);
        if (scheduleInfo.getDonestate() == 0 && scheduleInfo.getHappentime() != 0 && scheduleInfo.getReadstate() == 0 && scheduleInfo.getHappentime() < System.currentTimeMillis()) {
            this.f61595d.f61606g.setVisibility(0);
        } else {
            this.f61595d.f61606g.setVisibility(8);
        }
    }

    @Override // p792nv.InterfaceC38020a
    /* renamed from: h */
    public int mo66760h(int position) {
        return position;
    }
}
