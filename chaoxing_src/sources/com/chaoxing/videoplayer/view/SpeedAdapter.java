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
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SpeedAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f95473a;

    /* renamed from: b */
    public List<SpeedItem> f95474b;

    /* renamed from: c */
    public int f95475c = 1;

    /* renamed from: d */
    public InterfaceC25037b f95476d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.videoplayer.view.SpeedAdapter$a */
    public class ViewOnClickListenerC25036a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f95477a;

        /* renamed from: b */
        public final /* synthetic */ SpeedItem f95478b;

        public ViewOnClickListenerC25036a(final int val$itemPosition, final SpeedItem val$speedItem) {
            this.f95477a = val$itemPosition;
            this.f95478b = val$speedItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (SpeedAdapter.this.f95475c == this.f95477a) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (SpeedAdapter.this.f95476d != null) {
                SpeedAdapter.this.f95476d.mo102608a(this.f95477a, this.f95478b);
                SpeedAdapter.this.notifyDataSetChanged();
            }
            SpeedAdapter.this.f95475c = this.f95477a;
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.SpeedAdapter$b */
    public interface InterfaceC25037b {
        /* renamed from: a */
        void mo102608a(int position, SpeedItem speedItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.view.SpeedAdapter$c */
    public class C25038c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f95480a;

        public C25038c(@NonNull View itemView) {
            super(itemView);
            this.f95480a = (TextView) itemView.findViewById(C24946R.id.tvItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<SpeedItem> list = this.f95474b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int position) {
        return new C25038c(LayoutInflater.from(this.f95473a).inflate(C24946R.layout.item_rv_video_speed, (ViewGroup) null));
    }

    /* renamed from: q */
    public int m102660q() {
        return this.f95475c;
    }

    /* renamed from: r */
    public void m102661r(InterfaceC25037b itemClickListener) {
        this.f95476d = itemClickListener;
    }

    /* renamed from: s */
    public void m102662s(int lastSpeedPosition) {
        this.f95475c = lastSpeedPosition;
        notifyDataSetChanged();
    }

    public SpeedAdapter(Context context, List<SpeedItem> speedList) {
        this.f95473a = context;
        this.f95474b = speedList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C25038c c25038c = (C25038c) viewHolder;
        SpeedItem speedItem = this.f95474b.get(position);
        c25038c.f95480a.setText(speedItem.getName());
        if (this.f95475c == position) {
            c25038c.f95480a.setTextColor(Color.parseColor("#0099ff"));
            c25038c.f95480a.setBackgroundResource(C24946R.drawable.bg_line_item_select);
        } else {
            c25038c.f95480a.setBackgroundResource(C24946R.drawable.bg_line_item_normal);
            c25038c.f95480a.setTextColor(-1);
        }
        c25038c.itemView.setOnClickListener(new ViewOnClickListenerC25036a(position, speedItem));
    }
}
