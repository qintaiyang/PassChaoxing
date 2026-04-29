package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.TeacherAssignClazz;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseClazzAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f43603a;

    /* renamed from: b */
    public List<TeacherAssignClazz> f43604b;

    /* renamed from: d */
    public InterfaceC12721d f43606d;

    /* renamed from: c */
    public List<TeacherAssignClazz> f43605c = new ArrayList();

    /* renamed from: e */
    public SparseBooleanArray f43607e = new SparseBooleanArray();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ITEM_CLAZZ,
        ITEM_LABEL
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzAdapter$a */
    public class ViewOnClickListenerC12718a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f43608a;

        /* renamed from: b */
        public final /* synthetic */ int f43609b;

        public ViewOnClickListenerC12718a(final boolean val$unFold, final int val$position) {
            this.f43608a = val$unFold;
            this.f43609b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseClazzAdapter.this.f43606d != null) {
                CourseClazzAdapter.this.f43606d.mo49296a(this.f43608a, this.f43609b);
            }
            CourseClazzAdapter.this.f43607e.put(this.f43609b, !this.f43608a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzAdapter$c */
    public class C12720c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public AppCompatTextView f43619a;

        public C12720c(View convertView) {
            super(convertView);
            this.f43619a = (AppCompatTextView) convertView.findViewById(C8207R.id.tv_label);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzAdapter$d */
    public interface InterfaceC12721d {
        /* renamed from: a */
        void mo49296a(boolean unFold, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzAdapter$b */
    public static class C12719b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f43611a;

        /* renamed from: b */
        public TextView f43612b;

        /* renamed from: c */
        public TextView f43613c;

        /* renamed from: d */
        public TextView f43614d;

        /* renamed from: e */
        public TextView f43615e;

        /* renamed from: f */
        public ImageView f43616f;

        /* renamed from: g */
        public ImageView f43617g;

        /* renamed from: h */
        public ImageView f43618h;

        public C12719b(View convertView) {
            super(convertView);
            this.f43611a = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f43612b = (TextView) convertView.findViewById(C8207R.id.tv_member_count);
            this.f43613c = (TextView) convertView.findViewById(C8207R.id.tv_option);
            this.f43614d = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            this.f43615e = (TextView) convertView.findViewById(C8207R.id.invite_code);
            this.f43616f = (ImageView) convertView.findViewById(C8207R.id.iv_chat);
            this.f43617g = (ImageView) convertView.findViewById(C8207R.id.iv_discuss);
            this.f43618h = (ImageView) convertView.findViewById(C8207R.id.iv_statistic);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TeacherAssignClazz> list = this.f43604b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return "-1000".equals(this.f43604b.get(position).getId()) ? ItemType.ITEM_LABEL.ordinal() : ItemType.ITEM_CLAZZ.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == ItemType.ITEM_LABEL.ordinal() ? new C12720c(LayoutInflater.from(this.f43603a).inflate(C8207R.layout.item_file_clazz_label, (ViewGroup) null)) : new C12719b(LayoutInflater.from(this.f43603a).inflate(C8207R.layout.item_course_clazz, (ViewGroup) null));
    }

    /* renamed from: p */
    public final String m49290p(TeacherAssignClazz clazz) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f43603a.getString(C8207R.string.course_teacher_tag_student));
        sb2.append(clazz.getStudentCount());
        if (clazz.getClazzAssign() != null && !clazz.getClazzAssign().isEmpty()) {
            sb2.append(" 分配给:");
            for (TeacherAssignClazz.TeacherDetail teacherDetail : clazz.getClazzAssign()) {
                sb2.append(" ");
                sb2.append(teacherDetail.getUserName());
            }
        }
        return sb2.toString();
    }

    /* renamed from: q */
    public TeacherAssignClazz m49291q(int position) {
        List<TeacherAssignClazz> list = this.f43604b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: r */
    public final void m49292r(C12719b holder, TeacherAssignClazz clazz) {
        holder.f43611a.setText(clazz.getName());
        holder.f43612b.setText(m49290p(clazz));
        holder.f43612b.setVisibility(0);
        holder.f43615e.setVisibility(0);
        if (clazz.getIsFiled() == 1) {
            holder.f43615e.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            holder.f43615e.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        }
        holder.f43617g.setVisibility(8);
        holder.f43616f.setVisibility(8);
        holder.f43618h.setVisibility(8);
    }

    /* renamed from: s */
    public final void m49293s(C12720c holder, TeacherAssignClazz clazz, int position) {
        holder.f43619a.setText(clazz.getName() + "(" + clazz.getStudentCount() + ")");
        boolean z11 = this.f43607e.get(position);
        if (z11) {
            holder.f43619a.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, C8207R.drawable.group_unexpand_arrow_down, 0);
        } else {
            holder.f43619a.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, C8207R.drawable.group_expand_arrow_up, 0);
        }
        holder.f43619a.setOnClickListener(new ViewOnClickListenerC12718a(z11, position));
    }

    /* renamed from: t */
    public void m49294t(InterfaceC12721d onItemOperationClickListener) {
        this.f43606d = onItemOperationClickListener;
    }

    /* renamed from: u */
    public void m49295u(int position, boolean fold) {
        this.f43607e.put(position, fold);
    }

    public CourseClazzAdapter(Context context, List<TeacherAssignClazz> list) {
        this.f43603a = context;
        this.f43604b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        TeacherAssignClazz teacherAssignClazz = this.f43604b.get(position);
        if (holder instanceof C12719b) {
            m49292r((C12719b) holder, teacherAssignClazz);
        } else if (holder instanceof C12720c) {
            m49293s((C12720c) holder, teacherAssignClazz, position);
        }
    }
}
