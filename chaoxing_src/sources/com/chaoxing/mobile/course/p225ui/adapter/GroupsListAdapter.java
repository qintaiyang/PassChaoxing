package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.TeacherAssignClazz;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupsListAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f40750a;

    /* renamed from: b */
    public List<TeacherAssignClazz> f40751b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.GroupsListAdapter$a */
    public static class C11881a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f40752a;

        /* renamed from: b */
        public TextView f40753b;

        public C11881a(View convertView) {
            super(convertView);
            this.f40752a = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f40753b = (TextView) convertView.findViewById(C8207R.id.tv_member_count);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TeacherAssignClazz> list = this.f40751b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public final void m45784n(C11881a holder, TeacherAssignClazz clazz) {
        holder.f40752a.setText(clazz.getName());
        holder.f40753b.setText(clazz.getStudentCount() + "");
        holder.f40753b.setVisibility(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C11881a(LayoutInflater.from(this.f40750a).inflate(C8207R.layout.item_groups_list, (ViewGroup) null));
    }

    public GroupsListAdapter(Context context, List<TeacherAssignClazz> list) {
        this.f40750a = context;
        this.f40751b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C11881a) {
            m45784n((C11881a) holder, this.f40751b.get(position));
        }
    }
}
