package com.chaoxing.mobile.office;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.WeekBean;
import com.chaoxing.mobile.util.C22766f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RemindCycleAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<WeekBean> f72894a;

    /* renamed from: b */
    public final View.OnClickListener f72895b = new ViewOnClickListenerC19797a();

    /* renamed from: c */
    public InterfaceC19799c f72896c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.office.RemindCycleAdapter$a */
    public class ViewOnClickListenerC19797a implements View.OnClickListener {
        public ViewOnClickListenerC19797a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iIntValue = ((Integer) v11.getTag()).intValue();
            if (RemindCycleAdapter.this.f72896c != null) {
                RemindCycleAdapter.this.f72896c.mo78191a(iIntValue);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.RemindCycleAdapter$b */
    public static class C19798b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public final TextView f72898a;

        /* renamed from: b */
        public final ImageView f72899b;

        /* renamed from: c */
        public final View f72900c;

        public C19798b(View itemView) {
            super(itemView);
            this.f72900c = itemView;
            this.f72898a = (TextView) itemView.findViewById(C8207R.id.cycleTv);
            this.f72899b = (ImageView) itemView.findViewById(C8207R.id.selectorIv);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.RemindCycleAdapter$c */
    public interface InterfaceC19799c {
        /* renamed from: a */
        void mo78191a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f72894a)) {
            return 0;
        }
        return this.f72894a.size();
    }

    /* renamed from: o */
    public void m78187o(InterfaceC19799c onItemClickListener) {
        this.f72896c = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C19798b(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_wifi_remind_cycle, parent, false));
    }

    public RemindCycleAdapter(List<WeekBean> weekBeans) {
        this.f72894a = weekBeans;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C19798b c19798b = (C19798b) holder;
        if (!C22766f.m91330a(this.f72894a)) {
            WeekBean weekBean = this.f72894a.get(position);
            c19798b.f72898a.setText(weekBean.getName());
            ImageView imageView = c19798b.f72899b;
            boolean z11 = true;
            if (weekBean.getSelect() != 1) {
                z11 = false;
            }
            imageView.setSelected(z11);
            c19798b.f72900c.setTag(Integer.valueOf(position));
            c19798b.f72900c.setOnClickListener(this.f72895b);
        }
    }
}
