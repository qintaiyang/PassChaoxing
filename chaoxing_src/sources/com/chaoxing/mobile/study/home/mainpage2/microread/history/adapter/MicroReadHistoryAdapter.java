package com.chaoxing.mobile.study.home.mainpage2.microread.history.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroReadHistoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<RecommendData> f82814a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.microread.history.adapter.MicroReadHistoryAdapter$a */
    public static class C22461a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f82815a;

        /* renamed from: b */
        public TextView f82816b;

        public C22461a(View itemView) {
            super(itemView);
            this.f82815a = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f82816b = (TextView) itemView.findViewById(C8207R.id.tv_time);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RecommendData> list = this.f82814a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22461a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_mainpage_history, parent, false));
    }

    public MicroReadHistoryAdapter(List<RecommendData> list) {
        this.f82814a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C22461a) {
            C22461a c22461a = (C22461a) holder;
            RecommendData recommendData = this.f82814a.get(position);
            c22461a.f82815a.setText(recommendData.getTitle());
            c22461a.f82816b.setText(recommendData.getReadtime());
        }
    }
}
