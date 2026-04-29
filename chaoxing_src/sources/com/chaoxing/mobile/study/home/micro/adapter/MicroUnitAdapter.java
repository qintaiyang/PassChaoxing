package com.chaoxing.mobile.study.home.micro.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroUnitAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f83477a;

    /* renamed from: b */
    public List<InviteCode> f83478b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.adapter.MicroUnitAdapter$a */
    public static class C22598a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f83479a;

        /* renamed from: j */
        public void m90383j(InviteCode code) {
            this.f83479a.setText(code.getDisplayname());
        }

        public C22598a(View itemView) {
            super(itemView);
            this.f83479a = (TextView) itemView.findViewById(C8207R.id.tv_unit);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<InviteCode> list = this.f83478b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public InviteCode m90381n(int position) {
        if (position < 0 || position >= this.f83478b.size()) {
            return null;
        }
        return this.f83478b.get(position);
    }

    /* renamed from: o */
    public void m90382o(List<InviteCode> microUnitList) {
        this.f83478b.clear();
        if (microUnitList != null) {
            this.f83478b.addAll(microUnitList);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22598a(LayoutInflater.from(this.f83477a).inflate(C8207R.layout.item_main_select_micro_unit, parent, false));
    }

    public MicroUnitAdapter(Context context) {
        this.f83477a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C22598a) {
            ((C22598a) holder).m90383j(this.f83478b.get(position));
        }
    }
}
