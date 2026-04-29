package com.chaoxing.videoplayer.view;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HoriSpeedAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f95456a;

    /* renamed from: b */
    public List<SpeedItem> f95457b = new ArrayList();

    /* renamed from: c */
    public int f95458c = 1;

    /* renamed from: d */
    public InterfaceC25032b f95459d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.view.HoriSpeedAdapter$a */
    public class ViewOnClickListenerC25031a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f95460a;

        /* renamed from: b */
        public final /* synthetic */ SpeedItem f95461b;

        public ViewOnClickListenerC25031a(final int val$itemPosition, final SpeedItem val$speedItem) {
            this.f95460a = val$itemPosition;
            this.f95461b = val$speedItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HoriSpeedAdapter.this.f95458c == this.f95460a) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (HoriSpeedAdapter.this.f95459d != null) {
                HoriSpeedAdapter.this.f95459d.mo102648a(this.f95460a, this.f95461b);
                HoriSpeedAdapter.this.notifyDataSetChanged();
            }
            HoriSpeedAdapter.this.f95458c = this.f95460a;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.HoriSpeedAdapter$b */
    public interface InterfaceC25032b {
        /* renamed from: a */
        void mo102648a(int position, SpeedItem speedItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.HoriSpeedAdapter$c */
    public class C25033c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f95463a;

        public C25033c(@NonNull View itemView) {
            super(itemView);
            this.f95463a = (TextView) itemView.findViewById(C24946R.id.tvItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SpeedItem> list = this.f95457b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int position) {
        return new C25033c(LayoutInflater.from(this.f95456a).inflate(C24946R.layout.item_speed_horizon, (ViewGroup) null));
    }

    /* renamed from: q */
    public void m102645q(InterfaceC25032b itemClickListener) {
        this.f95459d = itemClickListener;
    }

    /* renamed from: r */
    public void m102646r(int lastSpeedPosition) {
        this.f95458c = lastSpeedPosition;
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m102647s(List<SpeedItem> speedList) {
        if (speedList == null) {
            return;
        }
        this.f95457b.clear();
        this.f95457b.addAll(speedList);
    }

    public HoriSpeedAdapter(Context context) {
        this.f95456a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C25033c c25033c = (C25033c) viewHolder;
        SpeedItem speedItem = this.f95457b.get(position);
        c25033c.f95463a.setText(speedItem.getName());
        if (this.f95458c == position) {
            c25033c.f95463a.setTextColor(Color.parseColor("#0099ff"));
        } else {
            c25033c.f95463a.setTextColor(-1);
        }
        c25033c.itemView.setOnClickListener(new ViewOnClickListenerC25031a(position, speedItem));
    }
}
