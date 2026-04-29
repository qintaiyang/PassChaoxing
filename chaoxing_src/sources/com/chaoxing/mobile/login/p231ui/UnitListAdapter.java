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
public class UnitListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f59959a;

    /* renamed from: b */
    public List<UnitItem> f59960b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.UnitListAdapter$a */
    public class C16858a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f59961a;

        /* renamed from: b */
        public TextView f59962b;

        /* renamed from: c */
        public TextView f59963c;

        /* renamed from: d */
        public View f59964d;

        /* renamed from: e */
        public TextView f59965e;

        public C16858a(View itemView) {
            super(itemView);
            this.f59961a = (TextView) itemView.findViewById(C8207R.id.tvUnitName);
            this.f59962b = (TextView) itemView.findViewById(C8207R.id.tv_display_unit);
            this.f59963c = (TextView) itemView.findViewById(C8207R.id.tvAccountID);
            this.f59964d = itemView.findViewById(C8207R.id.line);
            this.f59965e = (TextView) itemView.findViewById(C8207R.id.delete);
        }
    }

    public Object getItem(int position) {
        List<UnitItem> list = this.f59960b;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.f59960b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<UnitItem> list = this.f59960b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C16858a(LayoutInflater.from(this.f59959a).inflate(C8207R.layout.item_person_unit, parent, false));
    }

    public UnitListAdapter(Context context, List<UnitItem> units) {
        this.f59959a = context;
        this.f59960b = units;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        C16858a c16858a = (C16858a) holder;
        UnitItem unitItem = this.f59960b.get(position);
        c16858a.f59961a.setText(unitItem.getUnitname());
        String string = this.f59959a.getResources().getString(C8207R.string.persioninfo_OrganizationID_label);
        if (!C26117w.m106865q(unitItem.getUname())) {
            c16858a.f59963c.setText(string + unitItem.getUname());
            c16858a.f59963c.setVisibility(0);
        } else {
            c16858a.f59963c.setVisibility(8);
        }
        if (position == 0) {
            c16858a.f59962b.setVisibility(0);
        } else {
            c16858a.f59962b.setVisibility(8);
        }
    }
}
