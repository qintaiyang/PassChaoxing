package com.chaoxing.study.mine;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.DeptDesc;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.main.branch.model.Unit;
import com.chaoxing.mobile.main.branch.model.UserUnitItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnitDeptAdapter extends RecyclerView.Adapter<C24671a> {

    /* renamed from: a */
    public List<UnitDept> f93915a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.UnitDeptAdapter$a */
    public static class C24671a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f93916a;

        /* renamed from: b */
        public TextView f93917b;

        /* renamed from: c */
        public TextView f93918c;

        public C24671a(View itemView) {
            super(itemView);
            this.f93916a = (TextView) itemView.findViewById(C8207R.id.tv_unit);
            this.f93917b = (TextView) itemView.findViewById(C8207R.id.tv_dept);
            this.f93918c = (TextView) itemView.findViewById(C8207R.id.tv_clazz);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<UnitDept> list = this.f93915a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* renamed from: n */
    public UnitDept m100989n(int position) {
        return this.f93915a.get(position);
    }

    /* renamed from: q */
    public void m100992q(List<UnitDept> unitDeptList) {
        this.f93915a.clear();
        this.f93915a.addAll(unitDeptList);
    }

    public UnitDeptAdapter(List<UnitDept> unitDeptList) {
        this.f93915a = unitDeptList;
    }

    /* renamed from: o */
    public void m100990o(@NonNull C24671a holder, int position) {
        String str;
        String group1Name;
        String str2;
        String group2Name;
        UnitDept unitDeptM100989n = m100989n(position);
        String name = null;
        if (unitDeptM100989n.getType() == 1) {
            Unit unit = unitDeptM100989n.getUnit();
            if (unit != null) {
                name = unit.getSchoolname();
            }
        } else {
            UserUnitItem userUnit = unitDeptM100989n.getUserUnit();
            if (userUnit != null) {
                name = userUnit.getName();
            }
        }
        holder.f93916a.setText(name);
        DeptDesc dept = unitDeptM100989n.getDept();
        if (dept != null) {
            holder.f93917b.setText(dept.getDeptDesc());
            holder.f93917b.setVisibility(0);
        } else {
            holder.f93917b.setVisibility(8);
        }
        holder.f93918c.setVisibility(8);
        List<UserUnitClass> clazzList = unitDeptM100989n.getClazzList();
        if (clazzList != null && !clazzList.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (UserUnitClass userUnitClass : clazzList) {
                String group3Name = "";
                if (sb2.length() <= 0) {
                    str = "";
                } else {
                    str = "\n";
                }
                sb2.append(str);
                if (C33960f.m137127c(userUnitClass.getGroup1Name())) {
                    group1Name = "";
                } else {
                    group1Name = userUnitClass.getGroup1Name();
                }
                sb2.append(group1Name);
                String str3 = "\\";
                if (sb2.length() <= 0) {
                    str2 = "";
                } else {
                    str2 = "\\";
                }
                sb2.append(str2);
                if (C33960f.m137127c(userUnitClass.getGroup2Name())) {
                    group2Name = "";
                } else {
                    group2Name = userUnitClass.getGroup2Name();
                }
                sb2.append(group2Name);
                if (sb2.length() <= 0) {
                    str3 = "";
                }
                sb2.append(str3);
                if (!C33960f.m137127c(userUnitClass.getGroup3Name())) {
                    group3Name = userUnitClass.getGroup3Name();
                }
                sb2.append(group3Name);
            }
            if (sb2.length() > 0) {
                holder.f93918c.setText(sb2.toString());
                holder.f93918c.setVisibility(0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m100990o((C24671a) holder, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C24671a onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C24671a(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_unit_dept, parent, false));
    }
}
