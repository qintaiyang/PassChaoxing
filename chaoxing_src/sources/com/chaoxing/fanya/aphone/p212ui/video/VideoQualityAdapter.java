package com.chaoxing.fanya.aphone.p212ui.video;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VideoQualityAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f23481a;

    /* renamed from: b */
    public List<String> f23482b;

    /* renamed from: c */
    public SparseBooleanArray f23483c = new SparseBooleanArray();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.video.VideoQualityAdapter$a */
    public class C7385a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f23484a;

        public C7385a(View view) {
            super(view);
            this.f23484a = (TextView) this.itemView.findViewById(C8207R.id.text);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f23482b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public String m27424n(int position) {
        List<String> list = this.f23482b;
        if (list != null) {
            return list.get(position);
        }
        return null;
    }

    /* renamed from: o */
    public boolean m27425o(int position) {
        SparseBooleanArray sparseBooleanArray = this.f23483c;
        if (sparseBooleanArray != null) {
            return sparseBooleanArray.get(position);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C7385a(LayoutInflater.from(this.f23481a).inflate(C25727R.layout.video_quality_item, (ViewGroup) null));
    }

    /* renamed from: p */
    public void m27426p(int position) {
        this.f23483c.clear();
        this.f23483c.put(position, true);
    }

    public VideoQualityAdapter(Context mContext, List<String> list_video_line) {
        this.f23481a = mContext;
        this.f23482b = list_video_line;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        String str = this.f23482b.get(position);
        if (holder instanceof C7385a) {
            m27427q((C7385a) holder, str, position);
        }
    }

    /* renamed from: q */
    public final void m27427q(C7385a holder, String item, int position) {
        if (m27425o(position)) {
            holder.f23484a.setBackgroundResource(C25727R.drawable.video_quality_gray_shape);
            holder.f23484a.setTextColor(this.f23481a.getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            holder.f23484a.setBackgroundResource(C25727R.drawable.video_quality_gray_shape);
            holder.f23484a.setTextColor(this.f23481a.getResources().getColor(C8207R.color.color_777777));
        }
        holder.f23484a.setText(item);
    }
}
