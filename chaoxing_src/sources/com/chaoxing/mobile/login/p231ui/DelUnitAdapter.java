package com.chaoxing.mobile.login.p231ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.personalInfo.UnitItem;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DelUnitAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f59854a;

    /* renamed from: b */
    public List<UnitItem> f59855b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.DelUnitAdapter$a */
    public class C16827a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f59856a;

        /* renamed from: b */
        public TextView f59857b;

        /* renamed from: c */
        public View f59858c;

        public C16827a(View itemView) {
            super(itemView);
            this.f59856a = (TextView) itemView.findViewById(C8207R.id.tvUnitName);
            this.f59857b = (TextView) itemView.findViewById(C8207R.id.tvAccountID);
            this.f59858c = itemView.findViewById(C8207R.id.line);
        }
    }

    public Object getItem(int position) {
        return this.f59855b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<UnitItem> list = this.f59855b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C16827a(LayoutInflater.from(this.f59854a).inflate(C8207R.layout.item_delete_unit, parent, false));
    }

    public DelUnitAdapter(Context context, List<UnitItem> units) {
        this.f59854a = context;
        this.f59855b = units;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C16827a c16827a = (C16827a) holder;
        UnitItem unitItem = this.f59855b.get(position);
        c16827a.f59856a.setText(unitItem.getUnitname());
        String string = this.f59854a.getResources().getString(C8207R.string.persioninfo_OrganizationID_label);
        if (!C26117w.m106865q(unitItem.getUname())) {
            c16827a.f59857b.setText(string + unitItem.getUname());
            c16827a.f59857b.setVisibility(0);
        } else {
            c16827a.f59857b.setVisibility(8);
        }
        if (position == 0) {
            c16827a.f59858c.setVisibility(8);
        } else {
            c16827a.f59858c.setVisibility(0);
        }
    }
}
