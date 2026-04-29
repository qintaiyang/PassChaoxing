package com.chaoxing.mobile.player.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HoriSpeedAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f75502a;

    /* renamed from: b */
    public List<SpeedItem> f75503b = new ArrayList();

    /* renamed from: c */
    public int f75504c = 1;

    /* renamed from: d */
    public InterfaceC20519b f75505d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.HoriSpeedAdapter$a */
    public class ViewOnClickListenerC20518a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f75506a;

        /* renamed from: b */
        public final /* synthetic */ SpeedItem f75507b;

        public ViewOnClickListenerC20518a(final int val$itemPosition, final SpeedItem val$speedItem) {
            this.f75506a = val$itemPosition;
            this.f75507b = val$speedItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (HoriSpeedAdapter.this.f75504c == this.f75506a) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (HoriSpeedAdapter.this.f75505d != null) {
                HoriSpeedAdapter.this.f75505d.mo81275a(this.f75506a, this.f75507b);
                HoriSpeedAdapter.this.notifyDataSetChanged();
            }
            HoriSpeedAdapter.this.f75504c = this.f75506a;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.HoriSpeedAdapter$b */
    public interface InterfaceC20519b {
        /* renamed from: a */
        void mo81275a(int position, SpeedItem speedItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.HoriSpeedAdapter$c */
    public class C20520c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f75509a;

        public C20520c(@NonNull View itemView) {
            super(itemView);
            this.f75509a = (TextView) itemView.findViewById(C8207R.id.tvItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SpeedItem> list = this.f75503b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int position) {
        return new C20520c(LayoutInflater.from(this.f75502a).inflate(C8207R.layout.item_speed_horizon, (ViewGroup) null));
    }

    /* renamed from: q */
    public void m81272q(InterfaceC20519b itemClickListener) {
        this.f75505d = itemClickListener;
    }

    /* renamed from: r */
    public void m81273r(int lastSpeedPosition) {
        this.f75504c = lastSpeedPosition;
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m81274s(List<SpeedItem> speedList) {
        if (speedList == null) {
            return;
        }
        this.f75503b.clear();
        this.f75503b.addAll(speedList);
    }

    public HoriSpeedAdapter(Context context) {
        this.f75502a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C20520c c20520c = (C20520c) viewHolder;
        SpeedItem speedItem = this.f75503b.get(position);
        c20520c.f75509a.setText(speedItem.getName());
        if (this.f75504c == position) {
            c20520c.f75509a.setTextColor(ContextCompat.getColor(this.f75502a, C8207R.color.chaoxing_blue));
        } else {
            c20520c.f75509a.setTextColor(ContextCompat.getColor(this.f75502a, C25727R.color.color_666666));
        }
        c20520c.itemView.setOnClickListener(new ViewOnClickListenerC20518a(position, speedItem));
    }
}
