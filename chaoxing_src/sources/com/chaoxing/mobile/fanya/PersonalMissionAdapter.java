package com.chaoxing.mobile.fanya;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.CourseMissionItem;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PersonalMissionAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f42091a;

    /* renamed from: b */
    public LayoutInflater f42092b;

    /* renamed from: c */
    public List<ClassTask> f42093c;

    /* renamed from: d */
    public InterfaceC12247b f42094d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.PersonalMissionAdapter$a */
    public class C12246a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTask f42095a;

        public C12246a(final ClassTask val$classTask) {
            this.f42095a = val$classTask;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            PersonalMissionAdapter.this.f42094d.mo47258b(isChecked, this.f42095a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.PersonalMissionAdapter$b */
    public interface InterfaceC12247b {
        /* renamed from: a */
        boolean mo47257a(ClassTask classTask);

        /* renamed from: b */
        void mo47258b(boolean selected, ClassTask classTask);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: p */
    public final void m47254p(ClassTask task, C12248c holder) {
        int missionIcon = CourseMissionItem.getMissionIcon(1, task.getActiveType());
        if (task.getActiveType() == 44) {
            if (C26117w.m106865q(task.getLogo())) {
                holder.f42098b.setImageResource(missionIcon);
                return;
            } else {
                C26119y.m106944r(this.f42091a, task.getLogo(), holder.f42098b, missionIcon, missionIcon);
                return;
            }
        }
        if (missionIcon == C8207R.drawable.course_task_default_gray) {
            if (C26117w.m106865q(task.getLogo())) {
                holder.f42098b.setImageResource(missionIcon);
                return;
            } else {
                C26119y.m106944r(this.f42091a, task.getLogo(), holder.f42098b, missionIcon, missionIcon);
                return;
            }
        }
        if (missionIcon != C8207R.drawable.course_task_default_normal) {
            holder.f42098b.setImageResource(missionIcon);
        } else if (C26117w.m106865q(task.getLogo())) {
            holder.f42098b.setImageResource(missionIcon);
        } else {
            C26119y.m106944r(this.f42091a, task.getLogo(), holder.f42098b, missionIcon, missionIcon);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.PersonalMissionAdapter$c */
    public static class C12248c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public CheckBox f42097a;

        /* renamed from: b */
        public RoundedImageView f42098b;

        /* renamed from: c */
        public TextView f42099c;

        /* renamed from: d */
        public TextView f42100d;

        /* renamed from: e */
        public TextView f42101e;

        /* renamed from: f */
        public TextView f42102f;

        public C12248c(View view) {
            super(view);
            this.f42097a = (CheckBox) view.findViewById(C8207R.id.cb_selector);
            this.f42098b = (RoundedImageView) view.findViewById(C8207R.id.iv_icon);
            this.f42099c = (TextView) view.findViewById(C8207R.id.tv_name);
            this.f42100d = (TextView) view.findViewById(C8207R.id.tv_time);
            this.f42101e = (TextView) view.findViewById(C8207R.id.tv_from);
            this.f42102f = (TextView) view.findViewById(C8207R.id.tv_tag);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f42093c.size();
    }

    /* renamed from: o */
    public ClassTask m47253o(int position) {
        return this.f42093c.get(position);
    }

    /* renamed from: q */
    public final void m47255q(final ClassTask classTask, C12248c holder) {
        holder.f42102f.setVisibility(0);
        holder.f42099c.setText(classTask.getTypeTitle());
        holder.f42100d.setText(classTask.getCreatetime());
        m47254p(classTask, holder);
        holder.f42097a.setOnCheckedChangeListener(null);
        holder.f42097a.setChecked(this.f42094d.mo47257a(classTask));
        holder.f42097a.setEnabled(true);
        holder.f42097a.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        holder.f42097a.setOnCheckedChangeListener(new C12246a(classTask));
        holder.f42097a.setVisibility(0);
    }

    /* renamed from: r */
    public void m47256r(InterfaceC12247b onItemSelectedListener) {
        this.f42094d = onItemSelectedListener;
    }

    public PersonalMissionAdapter(Context context, List<ClassTask> attachmentList) {
        this.f42091a = context;
        this.f42093c = attachmentList;
        this.f42092b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m47255q(m47253o(position), (C12248c) holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C12248c(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_personal_mission, parent, false));
    }
}
