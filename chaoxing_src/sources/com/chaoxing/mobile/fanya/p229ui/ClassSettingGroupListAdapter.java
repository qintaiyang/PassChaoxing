package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassSettingGroupListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f43049a;

    /* renamed from: b */
    public List<TaskGroup> f43050b = new ArrayList();

    /* renamed from: c */
    public int f43051c;

    /* renamed from: d */
    public InterfaceC12534c f43052d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ClassGroupHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f43053a;

        /* renamed from: b */
        public CheckBox f43054b;

        public ClassGroupHolder(View itemView) {
            super(itemView);
            this.f43053a = (TextView) itemView.findViewById(C8207R.id.tvGroupName);
            this.f43054b = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassSettingGroupListAdapter$a */
    public class C12532a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ClassGroupHolder f43056a;

        public C12532a(final ClassGroupHolder val$groupHolder) {
            this.f43056a = val$groupHolder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            this.f43056a.f43054b.setChecked(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassSettingGroupListAdapter$b */
    public class ViewOnClickListenerC12533b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f43058a;

        /* renamed from: b */
        public final /* synthetic */ TaskGroup f43059b;

        public ViewOnClickListenerC12533b(final int val$position, final TaskGroup val$group) {
            this.f43058a = val$position;
            this.f43059b = val$group;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ClassSettingGroupListAdapter.this.f43052d != null) {
                ClassSettingGroupListAdapter.this.f43052d.mo48481b(this.f43058a, this.f43059b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassSettingGroupListAdapter$c */
    public interface InterfaceC12534c {
        /* renamed from: a */
        boolean mo48480a(TaskGroup taskGroup);

        /* renamed from: b */
        void mo48481b(int position, TaskGroup taskGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TaskGroup> list = this.f43050b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m48474o(TaskGroup taskGroup) {
        this.f43050b.add(taskGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ClassGroupHolder(LayoutInflater.from(this.f43049a).inflate(C8207R.layout.item_activity_setting_group_list, parent, false));
    }

    /* renamed from: p */
    public List<TaskGroup> m48475p() {
        return this.f43050b;
    }

    /* renamed from: q */
    public void m48476q(InterfaceC12534c clickListener) {
        this.f43052d = clickListener;
    }

    /* renamed from: r */
    public void m48477r(int selectedPosition) {
        this.f43051c = selectedPosition;
        notifyDataSetChanged();
    }

    /* renamed from: s */
    public void m48478s(List<TaskGroup> taskGroups) {
        this.f43050b.clear();
        if (taskGroups != null) {
            this.f43050b.addAll(taskGroups);
        }
    }

    public ClassSettingGroupListAdapter(Context context) {
        this.f43049a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ClassGroupHolder classGroupHolder = (ClassGroupHolder) holder;
        TaskGroup taskGroup = this.f43050b.get(position);
        classGroupHolder.f43053a.setText(taskGroup.getName());
        classGroupHolder.f43054b.setOnCheckedChangeListener(null);
        InterfaceC12534c interfaceC12534c = this.f43052d;
        if (interfaceC12534c != null) {
            interfaceC12534c.mo48480a(taskGroup);
        }
        classGroupHolder.f43054b.setOnCheckedChangeListener(null);
        InterfaceC12534c interfaceC12534c2 = this.f43052d;
        if (interfaceC12534c2 != null) {
            if (interfaceC12534c2.mo48480a(taskGroup)) {
                classGroupHolder.f43054b.setChecked(true);
            } else {
                classGroupHolder.f43054b.setChecked(false);
            }
        }
        classGroupHolder.itemView.setOnClickListener(new ViewOnClickListenerC12533b(position, taskGroup));
    }
}
