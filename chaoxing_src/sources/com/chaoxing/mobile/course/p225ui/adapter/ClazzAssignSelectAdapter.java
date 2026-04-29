package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.CourseManageItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzAssignSelectAdapter extends RecyclerView.Adapter {

    /* renamed from: e */
    public static final int f40651e = 0;

    /* renamed from: f */
    public static final int f40652f = 1;

    /* renamed from: g */
    public static final int f40653g = 2;

    /* renamed from: a */
    public Context f40654a;

    /* renamed from: b */
    public List<CourseManageItem> f40655b;

    /* renamed from: c */
    public List<CourseManageItem> f40656c;

    /* renamed from: d */
    public InterfaceC11856c f40657d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.ClazzAssignSelectAdapter$a */
    public class C11854a extends RecyclerView.ViewHolder {
        public C11854a(View itemView) {
            super(itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.ClazzAssignSelectAdapter$b */
    public class C11855b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f40659a;

        public C11855b(View itemView) {
            super(itemView);
            this.f40659a = (TextView) itemView.findViewById(C8207R.id.tv_title);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.ClazzAssignSelectAdapter$c */
    public interface InterfaceC11856c {
        /* renamed from: a */
        void mo44946a(View view, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.ClazzAssignSelectAdapter$d */
    public class ViewOnClickListenerC11857d extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a */
        public RelativeLayout f40661a;

        /* renamed from: b */
        public CheckBox f40662b;

        /* renamed from: c */
        public TextView f40663c;

        /* renamed from: d */
        public View f40664d;

        public ViewOnClickListenerC11857d(View itemView) {
            super(itemView);
            this.f40661a = (RelativeLayout) itemView.findViewById(C8207R.id.rl_item);
            this.f40662b = (CheckBox) itemView.findViewById(C8207R.id.f26735cb);
            this.f40663c = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f40664d = itemView.findViewById(C8207R.id.view_divider);
            this.f40661a.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.rl_item) {
                CourseManageItem courseManageItem = (CourseManageItem) ClazzAssignSelectAdapter.this.f40655b.get(getAdapterPosition() - 1);
                if (ClazzAssignSelectAdapter.this.f40656c.contains(courseManageItem)) {
                    ClazzAssignSelectAdapter.this.f40656c.remove(courseManageItem);
                } else {
                    ClazzAssignSelectAdapter.this.f40656c.add(0, courseManageItem);
                }
                if (ClazzAssignSelectAdapter.this.f40657d != null) {
                    ClazzAssignSelectAdapter.this.f40657d.mo44946a(v11, getAdapterPosition());
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position == 0) {
            return 1;
        }
        int type = this.f40655b.get(position - 1).getType();
        return (type == 17922 || type == 17923) ? 2 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == 1 ? new C11854a(LayoutInflater.from(this.f40654a).inflate(C8207R.layout.item_clazz_assign_select_divider1, parent, false)) : viewType == 2 ? new C11855b(LayoutInflater.from(this.f40654a).inflate(C8207R.layout.item_clazz_assign_select_divider2, parent, false)) : new ViewOnClickListenerC11857d(LayoutInflater.from(this.f40654a).inflate(C8207R.layout.item_clazz_assign_select, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<CourseManageItem> list = this.f40655b;
        if (list == null) {
            return 1;
        }
        return list.size() + 1;
    }

    /* renamed from: q */
    public final void m45720q(C11855b holder, CourseManageItem item) {
        Context context;
        int i11;
        TextView textView = holder.f40659a;
        if (item.getType() == 17923) {
            context = this.f40654a;
            i11 = C8207R.string.team_assistant;
        } else {
            context = this.f40654a;
            i11 = C8207R.string.team_teacher;
        }
        textView.setText(context.getString(i11));
    }

    /* renamed from: s */
    public void m45722s(InterfaceC11856c onItemClickListener) {
        this.f40657d = onItemClickListener;
    }

    public ClazzAssignSelectAdapter(Context context, List<CourseManageItem> teacherList, List<CourseManageItem> selectedList) {
        this.f40654a = context;
        this.f40655b = teacherList;
        this.f40656c = selectedList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C11855b) {
            m45720q((C11855b) holder, this.f40655b.get(position - 1));
        } else if (holder instanceof ViewOnClickListenerC11857d) {
            m45721r((ViewOnClickListenerC11857d) holder, this.f40655b.get(position - 1));
        }
    }

    /* renamed from: r */
    public final void m45721r(ViewOnClickListenerC11857d holder, CourseManageItem item) {
        holder.f40663c.setText(item.getCourseTeacher().getPersonName());
        holder.f40662b.setChecked(this.f40656c.contains(item));
    }
}
