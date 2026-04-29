package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.CourseMissionItem;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.ClassTask;
import com.chaoxing.mobile.fanya.ClassTaskItem;
import com.chaoxing.mobile.fanya.TaskGroup;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TaskEditAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f44616a;

    /* renamed from: b */
    public List<ClassTaskItem> f44617b;

    /* renamed from: c */
    public InterfaceC12990d f44618c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        GROUP,
        TASK
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditAdapter$a */
    public class C12987a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ClassTaskItem f44625a;

        public C12987a(final ClassTaskItem val$item) {
            this.f44625a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            TaskEditAdapter.this.f44618c.mo50156a(isChecked, this.f44625a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditAdapter$b */
    public class ViewOnTouchListenerC12988b implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ TaskHolder f44627a;

        public ViewOnTouchListenerC12988b(final TaskHolder val$holder) {
            this.f44627a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getActionMasked() == 0 && TaskEditAdapter.this.f44618c != null) {
                TaskEditAdapter.this.f44618c.mo50157b(this.f44627a);
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditAdapter$c */
    public class C12989c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f44629a;

        /* renamed from: b */
        public TextView f44630b;

        public C12989c(View convertView) {
            super(convertView);
            this.f44629a = (TextView) convertView.findViewById(C8207R.id.tv_group);
            this.f44630b = (TextView) convertView.findViewById(C8207R.id.tv_right_arrow);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TaskEditAdapter$d */
    public interface InterfaceC12990d {
        /* renamed from: a */
        void mo50156a(boolean selected, ClassTaskItem attachment);

        /* renamed from: b */
        void mo50157b(TaskHolder holder);

        /* renamed from: c */
        boolean mo50158c(ClassTaskItem attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TaskHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f44619a;

        /* renamed from: b */
        public TextView f44620b;

        /* renamed from: c */
        public RoundedImageView f44621c;

        /* renamed from: d */
        public ImageView f44622d;

        /* renamed from: e */
        public TextView f44623e;

        /* renamed from: f */
        public CheckBox f44624f;

        public TaskHolder(View convertView) {
            super(convertView);
            this.f44620b = (TextView) convertView.findViewById(C8207R.id.tv_mission_content);
            this.f44619a = (TextView) convertView.findViewById(C8207R.id.tv_mission_name);
            this.f44623e = (TextView) convertView.findViewById(C8207R.id.tv_mission_time);
            this.f44621c = (RoundedImageView) convertView.findViewById(C8207R.id.iv_mission);
            this.f44622d = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            this.f44624f = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f44617b.size();
    }

    /* renamed from: o */
    public ClassTaskItem m50151o(int position) {
        return this.f44617b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == ItemType.GROUP.ordinal() ? new C12989c(LayoutInflater.from(this.f44616a).inflate(C8207R.layout.mission_item_group, (ViewGroup) null)) : new TaskHolder(LayoutInflater.from(this.f44616a).inflate(C8207R.layout.mission_edit_item, (ViewGroup) null));
    }

    /* renamed from: p */
    public final void m50152p(C12989c holder, TaskGroup group) {
        holder.f44629a.setText(group.getName());
    }

    /* renamed from: r */
    public void m50154r(InterfaceC12990d onItemSelectedListener) {
        this.f44618c = onItemSelectedListener;
    }

    /* renamed from: s */
    public final void m50155s(TaskHolder holder, final ClassTaskItem item) {
        holder.f44620b.setVisibility(8);
        holder.f44623e.setVisibility(8);
        ClassTask classTask = item.getClassTask();
        holder.f44619a.setText(classTask.getTypeTitle());
        m50153q(classTask, holder);
        holder.f44622d.setImageDrawable(this.f44616a.getResources().getDrawable(C8207R.drawable.ic_sort_36dp));
        holder.f44624f.setOnCheckedChangeListener(null);
        holder.f44624f.setChecked(this.f44618c.mo50158c(item));
        holder.f44624f.setEnabled(true);
        holder.f44624f.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        holder.f44624f.setOnCheckedChangeListener(new C12987a(item));
        holder.f44622d.setOnTouchListener(new ViewOnTouchListenerC12988b(holder));
    }

    public TaskEditAdapter(Context context, List<ClassTaskItem> list) {
        new ArrayList();
        this.f44616a = context;
        this.f44617b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (m50151o(position).getItemType() == ClassTaskItem.ITEM_TYPE_TASK_GROUP) {
            return ItemType.GROUP.ordinal();
        }
        return ItemType.TASK.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        ClassTaskItem classTaskItemM50151o = m50151o(position);
        if (holder instanceof C12989c) {
            m50152p((C12989c) holder, classTaskItemM50151o.getTaskGroup());
        } else {
            m50155s((TaskHolder) holder, classTaskItemM50151o);
        }
    }

    /* renamed from: q */
    public final void m50153q(ClassTask task, TaskHolder holder) {
        int missionIcon = CourseMissionItem.getMissionIcon(task.getStatus(), task.getActiveType());
        if (missionIcon == C8207R.drawable.course_task_default_gray) {
            if (C26117w.m106865q(task.getLogo())) {
                holder.f44621c.setImageResource(missionIcon);
                return;
            } else {
                C26119y.m106944r(this.f44616a, task.getLogo(), holder.f44621c, missionIcon, missionIcon);
                return;
            }
        }
        if (missionIcon == C8207R.drawable.course_task_default_normal) {
            if (C26117w.m106865q(task.getLogo())) {
                holder.f44621c.setImageResource(missionIcon);
                return;
            } else {
                C26119y.m106944r(this.f44616a, task.getLogo(), holder.f44621c, missionIcon, missionIcon);
                return;
            }
        }
        holder.f44621c.setImageResource(missionIcon);
    }
}
