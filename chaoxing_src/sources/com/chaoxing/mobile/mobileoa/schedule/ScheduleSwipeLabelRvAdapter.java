package com.chaoxing.mobile.mobileoa.schedule;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22766f;
import com.daimajia.swipe.adapters.RecyclerSwipeAdapter;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ScheduleSwipeLabelRvAdapter extends RecyclerSwipeAdapter<RecyclerView.ViewHolder> {

    /* renamed from: b */
    public Context f61623b;

    /* renamed from: c */
    public List<ScheduleLabelInfo> f61624c;

    /* renamed from: d */
    public int f61625d = 0;

    /* renamed from: e */
    public String f61626e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SwipeLabelViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f61627a;

        /* renamed from: b */
        public CheckBox f61628b;

        public SwipeLabelViewHolder(View view) {
            super(view);
            this.f61627a = (TextView) view.findViewById(C8207R.id.label_name);
            this.f61628b = (CheckBox) view.findViewById(C8207R.id.label_check_cb);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (C22766f.m91330a(this.f61624c)) {
            return 0;
        }
        return this.f61624c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position == 0 ? 0 : 1;
    }

    /* renamed from: n */
    public void m66767n(List<ScheduleLabelInfo> labels) {
        this.f61624c = labels;
    }

    /* renamed from: o */
    public void m66768o(int selectedLabelId) {
        this.f61625d = selectedLabelId;
    }

    /* renamed from: p */
    public void m66769p(String selectedLabelName) {
        this.f61626e = selectedLabelName;
    }

    public ScheduleSwipeLabelRvAdapter(Context context, List<ScheduleLabelInfo> labels) {
        this.f61623b = context;
        this.f61624c = labels;
    }

    @Override // com.daimajia.swipe.adapters.RecyclerSwipeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ScheduleLabelInfo scheduleLabelInfo = this.f61624c.get(position);
        SwipeLabelViewHolder swipeLabelViewHolder = (SwipeLabelViewHolder) holder;
        swipeLabelViewHolder.f61627a.setText(scheduleLabelInfo.getLabelname());
        if (!C26117w.m106865q(this.f61626e)) {
            swipeLabelViewHolder.f61628b.setChecked(C26117w.m106852d(scheduleLabelInfo.getLabelname(), this.f61626e));
        } else if (position == 0) {
            swipeLabelViewHolder.f61628b.setChecked(true);
        }
    }

    @Override // com.daimajia.swipe.adapters.RecyclerSwipeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new SwipeLabelViewHolder(View.inflate(parent.getContext(), C8207R.layout.item_schedule_label_check, null));
    }

    @Override // p792nv.InterfaceC38020a
    /* renamed from: h */
    public int mo66760h(int position) {
        return position;
    }
}
