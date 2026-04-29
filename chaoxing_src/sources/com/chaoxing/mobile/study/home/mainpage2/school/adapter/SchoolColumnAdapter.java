package com.chaoxing.mobile.study.home.mainpage2.school.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.school.bean.SchoolColumn;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolColumnAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<SchoolColumn> f82948a = new ArrayList();

    /* renamed from: b */
    public final List<SchoolColumn> f82949b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.adapter.SchoolColumnAdapter$a */
    public static class C22481a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f82950a;

        /* renamed from: b */
        public View f82951b;

        public C22481a(@NonNull View itemView) {
            super(itemView);
            this.f82950a = (TextView) itemView.findViewById(C8207R.id.tv_column);
            this.f82951b = itemView.findViewById(C8207R.id.view_selected_tag);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f82948a.size();
    }

    /* renamed from: n */
    public SchoolColumn m89755n(int position) {
        if (position < 0 || position >= this.f82948a.size()) {
            return null;
        }
        return this.f82948a.get(position);
    }

    /* renamed from: o */
    public final boolean m89756o(SchoolColumn column) {
        return this.f82949b.contains(column);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C22481a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_school_supply_station_app_column, parent, false));
    }

    /* renamed from: p */
    public void m89757p(List<SchoolColumn> columns) {
        this.f82948a.clear();
        if (columns != null) {
            this.f82948a.addAll(columns);
        }
        notifyDataSetChanged();
    }

    public SchoolColumnAdapter(List<SchoolColumn> selectedList) {
        this.f82949b = selectedList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        int i11;
        int i12;
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        C22481a c22481a = (C22481a) viewHolder;
        SchoolColumn schoolColumn = this.f82948a.get(position);
        c22481a.f82950a.setText(schoolColumn.getTitle());
        boolean zM89756o = m89756o(schoolColumn);
        View view = c22481a.f82951b;
        if (zM89756o) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        view.setVisibility(i11);
        View view2 = c22481a.itemView;
        if (zM89756o) {
            i12 = -1;
        } else {
            i12 = -657672;
        }
        view2.setBackgroundColor(i12);
    }
}
