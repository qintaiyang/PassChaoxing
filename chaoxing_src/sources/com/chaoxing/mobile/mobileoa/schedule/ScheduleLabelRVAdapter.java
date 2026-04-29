package com.chaoxing.mobile.mobileoa.schedule;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22766f;
import com.daimajia.swipe.adapters.RecyclerSwipeAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleLabelRVAdapter extends RecyclerSwipeAdapter<RecyclerView.ViewHolder> {

    /* renamed from: b */
    public Context f61588b;

    /* renamed from: c */
    public List<ScheduleLabelInfo> f61589c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class LabelViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f61590a;

        public LabelViewHolder(View view) {
            super(view);
            this.f61590a = (TextView) view.findViewById(C8207R.id.label_name);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f61589c)) {
            return 0;
        }
        return this.f61589c.size();
    }

    /* renamed from: n */
    public void m66761n(List<ScheduleLabelInfo> labels) {
        this.f61589c = labels;
        notifyDataSetChanged();
    }

    public ScheduleLabelRVAdapter(Context context, List<ScheduleLabelInfo> labels) {
        this.f61588b = context;
        this.f61589c = labels;
    }

    @Override // com.daimajia.swipe.adapters.RecyclerSwipeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ((LabelViewHolder) holder).f61590a.setText(this.f61589c.get(position).getLabelname());
    }

    @Override // com.daimajia.swipe.adapters.RecyclerSwipeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new LabelViewHolder(View.inflate(parent.getContext(), C8207R.layout.item_schedule_label, null));
    }

    @Override // p792nv.InterfaceC38020a
    /* renamed from: h */
    public int mo66760h(int position) {
        return position;
    }
}
