package com.chaoxing.mobile.office;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.apiresponse.PunchReminderInfo;
import com.chaoxing.mobile.office.utils.C20149y1;
import com.chaoxing.mobile.util.C22766f;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RemindListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<PunchReminderInfo> f72901a;

    /* renamed from: b */
    public final View.OnClickListener f72902b = new ViewOnClickListenerC19800a();

    /* renamed from: c */
    public InterfaceC19802c f72903c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.RemindListAdapter$a */
    public class ViewOnClickListenerC19800a implements View.OnClickListener {
        public ViewOnClickListenerC19800a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (RemindListAdapter.this.f72903c != null) {
                RemindListAdapter.this.f72903c.mo78200a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.RemindListAdapter$b */
    public static class C19801b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f72905a;

        /* renamed from: b */
        public final TextView f72906b;

        /* renamed from: c */
        public final SwitchButton f72907c;

        /* renamed from: d */
        public final TextView f72908d;

        /* renamed from: e */
        public final View f72909e;

        public C19801b(View itemView) {
            super(itemView);
            this.f72909e = itemView;
            this.f72905a = (TextView) itemView.findViewById(C8207R.id.timeTv);
            this.f72906b = (TextView) itemView.findViewById(C8207R.id.repeatTv);
            this.f72907c = (SwitchButton) itemView.findViewById(C8207R.id.switchBtn);
            this.f72908d = (TextView) itemView.findViewById(C8207R.id.typeTv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.RemindListAdapter$c */
    public interface InterfaceC19802c {
        /* renamed from: a */
        void mo78200a(int position);

        /* renamed from: b */
        void mo78201b(int position, boolean checked);
    }

    /* renamed from: n */
    public static /* synthetic */ void m78192n(RemindListAdapter remindListAdapter, int i11, CompoundButton compoundButton, boolean z11) {
        InterfaceC19802c interfaceC19802c = remindListAdapter.f72903c;
        if (interfaceC19802c != null) {
            interfaceC19802c.mo78201b(i11, z11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f72901a)) {
            return 0;
        }
        return this.f72901a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19801b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_remind_info_list, parent, false));
    }

    /* renamed from: p */
    public void m78194p(InterfaceC19802c onItemClickListener) {
        this.f72903c = onItemClickListener;
    }

    public RemindListAdapter(List<PunchReminderInfo> remindInfoList) {
        this.f72901a = remindInfoList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, final int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C19801b c19801b = (C19801b) holder;
        if (!C22766f.m91330a(this.f72901a)) {
            PunchReminderInfo punchReminderInfo = this.f72901a.get(position);
            c19801b.f72905a.setText(punchReminderInfo.getNoticeTime());
            c19801b.f72908d.setText(punchReminderInfo.getNoticeName());
            c19801b.f72906b.setText(C20149y1.m79519c(c19801b.f72909e.getContext(), punchReminderInfo.getNoticeCycleConfig()));
            SwitchButton switchButton = c19801b.f72907c;
            boolean z11 = true;
            if (punchReminderInfo.getOpenStatus() != 1) {
                z11 = false;
            }
            switchButton.setCheckedNoEvent(z11);
            c19801b.f72907c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.chaoxing.mobile.office.x1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z12) {
                    RemindListAdapter.m78192n(this.f74614a, position, compoundButton, z12);
                }
            });
            c19801b.f72909e.setTag(Integer.valueOf(position));
            c19801b.f72909e.setOnClickListener(this.f72902b);
        }
    }
}
