package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.CourseManageItem;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseManageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<CourseManageItem> f43676a;

    /* renamed from: b */
    public Context f43677b;

    /* renamed from: c */
    public Course f43678c;

    /* renamed from: d */
    public boolean f43679d;

    /* renamed from: e */
    public InterfaceC12748k f43680e;

    /* renamed from: f */
    public CourseAuthority f43681f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        ITEM_TYPE_COURSE_DETAIL,
        ITEM_TYPE_COURSE_INTRODUCTION,
        ITEM_TYPE_COURSE_TEAM_TEACHER,
        ITEM_TYPE_COURSE_TEAM_ASSISTANT,
        ITEM_TYPE_COURSE_TEACHER,
        ITEM_TYPE_COURSE_CREATOR,
        ITEM_TYPE_COURSE_DELETE,
        ITEM_TYPE_COURSE_SERIAL_NUMBER,
        ITEM_TYPE_COURSE_CLONE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$a */
    public class C12738a implements CompoundButton.OnCheckedChangeListener {
        public C12738a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (CourseManageAdapter.this.f43680e != null) {
                CourseManageAdapter.this.f43680e.mo49361b(isChecked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$b */
    public class ViewOnClickListenerC12739b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseManageItem f43683a;

        public ViewOnClickListenerC12739b(final CourseManageItem val$item) {
            this.f43683a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageAdapter.this.f43680e != null) {
                CourseManageAdapter.this.f43680e.mo49360a(this.f43683a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$c */
    public class ViewOnClickListenerC12740c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseManageItem f43685a;

        public ViewOnClickListenerC12740c(final CourseManageItem val$item) {
            this.f43685a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageAdapter.this.f43680e != null) {
                CourseManageAdapter.this.f43680e.mo49360a(this.f43685a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$d */
    public class C12741d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f43687a;

        /* renamed from: b */
        public TextView f43688b;

        public C12741d(View itemView) {
            super(itemView);
            this.f43687a = itemView;
            this.f43688b = (TextView) itemView.findViewById(C8207R.id.tvLabel);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$e */
    public class C12742e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f43690a;

        /* renamed from: b */
        public TextView f43691b;

        public C12742e(View itemView) {
            super(itemView);
            this.f43690a = itemView;
            this.f43691b = (TextView) itemView.findViewById(C8207R.id.tv_delete);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$f */
    public class C12743f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f43693a;

        /* renamed from: b */
        public CircleImageView f43694b;

        /* renamed from: c */
        public TextView f43695c;

        public C12743f(View itemView) {
            super(itemView);
            this.f43693a = itemView;
            this.f43694b = (CircleImageView) itemView.findViewById(C8207R.id.logo);
            this.f43695c = (TextView) itemView.findViewById(C8207R.id.tv_name);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$g */
    public class C12744g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f43697a;

        /* renamed from: b */
        public TextView f43698b;

        /* renamed from: c */
        public TextView f43699c;

        /* renamed from: d */
        public TextView f43700d;

        public C12744g(View itemView) {
            super(itemView);
            this.f43697a = itemView;
            this.f43698b = (TextView) itemView.findViewById(C8207R.id.tv_introduction_empty);
            this.f43699c = (TextView) itemView.findViewById(C8207R.id.tv_introduction_no_empty);
            this.f43700d = (TextView) itemView.findViewById(C8207R.id.tv_introduction_content);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$h */
    public class C12745h extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f43702a;

        /* renamed from: b */
        public SwitchButton f43703b;

        public C12745h(View itemView) {
            super(itemView);
            this.f43702a = itemView;
            this.f43703b = (SwitchButton) itemView.findViewById(C8207R.id.switch_button);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$i */
    public class C12746i extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f43705a;

        /* renamed from: b */
        public TextView f43706b;

        /* renamed from: c */
        public TextView f43707c;

        public C12746i(View itemView) {
            super(itemView);
            this.f43705a = itemView;
            this.f43706b = (TextView) itemView.findViewById(C8207R.id.tv_name);
            this.f43707c = (TextView) itemView.findViewById(C8207R.id.tv_role);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$j */
    public class C12747j extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f43709a;

        /* renamed from: b */
        public TextView f43710b;

        /* renamed from: c */
        public TextView f43711c;

        /* renamed from: d */
        public View f43712d;

        /* renamed from: e */
        public View f43713e;

        public C12747j(View itemView) {
            super(itemView);
            this.f43709a = itemView;
            this.f43710b = (TextView) itemView.findViewById(C8207R.id.tv_add_teacher);
            this.f43711c = (TextView) itemView.findViewById(C8207R.id.tv_teacher_team);
            this.f43712d = itemView.findViewById(C8207R.id.divider_view1);
            this.f43713e = itemView.findViewById(C8207R.id.rl_team);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseManageAdapter$k */
    public interface InterfaceC12748k {
        /* renamed from: a */
        void mo49360a(CourseManageItem item);

        /* renamed from: b */
        void mo49361b(boolean checked);
    }

    /* renamed from: A */
    public void m49346A(InterfaceC12748k onItemOperationListener) {
        this.f43680e = onItemOperationListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f43676a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        CourseManageItem courseManageItem = this.f43676a.get(position);
        return courseManageItem.getType() == 17920 ? ItemType.ITEM_TYPE_COURSE_DETAIL.ordinal() : courseManageItem.getType() == 17921 ? ItemType.ITEM_TYPE_COURSE_INTRODUCTION.ordinal() : courseManageItem.getType() == 17922 ? ItemType.ITEM_TYPE_COURSE_TEAM_TEACHER.ordinal() : courseManageItem.getType() == 17923 ? ItemType.ITEM_TYPE_COURSE_TEAM_ASSISTANT.ordinal() : courseManageItem.getType() == 17925 ? ItemType.ITEM_TYPE_COURSE_TEACHER.ordinal() : courseManageItem.getType() == 17926 ? ItemType.ITEM_TYPE_COURSE_SERIAL_NUMBER.ordinal() : courseManageItem.getType() == 17927 ? ItemType.ITEM_TYPE_COURSE_CLONE.ordinal() : ItemType.ITEM_TYPE_COURSE_DELETE.ordinal();
    }

    /* renamed from: o */
    public CourseManageItem m49347o(int position) {
        return this.f43676a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return viewType == ItemType.ITEM_TYPE_COURSE_DETAIL.ordinal() ? new C12743f(LayoutInflater.from(this.f43677b).inflate(C8207R.layout.course_detail, parent, false)) : viewType == ItemType.ITEM_TYPE_COURSE_INTRODUCTION.ordinal() ? new C12744g(LayoutInflater.from(this.f43677b).inflate(C8207R.layout.course_introduction, parent, false)) : (viewType == ItemType.ITEM_TYPE_COURSE_TEAM_TEACHER.ordinal() || viewType == ItemType.ITEM_TYPE_COURSE_TEAM_ASSISTANT.ordinal()) ? new C12747j(LayoutInflater.from(this.f43677b).inflate(C8207R.layout.course_teacher_team, parent, false)) : (viewType == ItemType.ITEM_TYPE_COURSE_TEACHER.ordinal() || viewType == ItemType.ITEM_TYPE_COURSE_CREATOR.ordinal()) ? new C12746i(LayoutInflater.from(this.f43677b).inflate(C8207R.layout.course_teacher, parent, false)) : viewType == ItemType.ITEM_TYPE_COURSE_SERIAL_NUMBER.ordinal() ? new C12745h(LayoutInflater.from(this.f43677b).inflate(C8207R.layout.course_serial_number, parent, false)) : viewType == ItemType.ITEM_TYPE_COURSE_CLONE.ordinal() ? new C12741d(LayoutInflater.from(this.f43677b).inflate(C8207R.layout.course_manager_clone, parent, false)) : new C12742e(LayoutInflater.from(this.f43677b).inflate(C8207R.layout.course_delete, parent, false));
    }

    /* renamed from: p */
    public final void m49348p(CourseManageItem item, C12741d holder) {
        CourseAuthority courseAuthority = this.f43681f;
        if (courseAuthority == null || courseAuthority.getCourseset() != 0) {
            holder.f43687a.setVisibility(0);
        } else {
            holder.f43687a.setVisibility(8);
        }
        holder.f43688b.setText(item.getCourseTeacher().getPersonName());
    }

    /* renamed from: q */
    public void m49349q(Course course) {
        this.f43678c = course;
    }

    /* renamed from: r */
    public final void m49350r(final CourseManageItem item, int position, C12747j holder) {
        holder.f43710b.setText(this.f43677b.getString(C8207R.string.course_add_assistant));
        holder.f43711c.setText(this.f43677b.getString(C8207R.string.course_assistant_team));
        holder.f43712d.setVisibility(0);
        holder.f43713e.setBackgroundResource(C8207R.color.white);
        if (this.f43676a.size() == position + 1) {
            holder.f43713e.setPadding((int) C6514d.m23592a(this.f43677b, 15.0f), (int) C6514d.m23592a(this.f43677b, 12.0f), (int) C6514d.m23592a(this.f43677b, 15.0f), (int) C6514d.m23592a(this.f43677b, 12.0f));
        } else {
            holder.f43713e.setPadding((int) C6514d.m23592a(this.f43677b, 15.0f), (int) C6514d.m23592a(this.f43677b, 12.0f), (int) C6514d.m23592a(this.f43677b, 15.0f), (int) C6514d.m23592a(this.f43677b, 4.0f));
        }
        holder.f43711c.setTextColor(this.f43677b.getResources().getColor(C8207R.color.color_333333));
        holder.f43711c.setTextSize(17.0f);
        holder.f43711c.setTypeface(Typeface.defaultFromStyle(1));
        holder.f43710b.setTextSize(15.0f);
        holder.f43710b.setOnClickListener(new ViewOnClickListenerC12739b(item));
        CourseAuthority courseAuthority = this.f43681f;
        if (courseAuthority == null || (courseAuthority != null && courseAuthority.getCourseset() == 1)) {
            holder.f43709a.setVisibility(0);
            if (C39327a.f143039q) {
                holder.f43710b.setVisibility(8);
                return;
            } else {
                holder.f43710b.setVisibility(0);
                return;
            }
        }
        holder.f43710b.setVisibility(8);
        if (item.isEmpty()) {
            holder.f43709a.setVisibility(8);
        } else {
            holder.f43712d.setVisibility(8);
        }
    }

    /* renamed from: s */
    public void m49351s(CourseAuthority courseAuthority) {
        this.f43681f = courseAuthority;
    }

    /* renamed from: t */
    public final void m49352t(CourseManageItem item, C12742e holder) {
        Course course = this.f43678c;
        if (course != null) {
            if (course.role == 1) {
                holder.f43691b.setVisibility(0);
            } else {
                holder.f43691b.setVisibility(8);
            }
        }
    }

    /* renamed from: u */
    public final void m49353u(CourseManageItem item, C12743f holder) {
        if (this.f43678c == null) {
            return;
        }
        holder.f43695c.setText(this.f43678c.name);
        C26119y.m106942q(this.f43677b, ImageUrlBuilder.m98169l(this.f43678c.imageurl).m98180k(120).m98171b(), holder.f43694b, C8207R.drawable.ic_default_image);
    }

    /* renamed from: w */
    public final void m49355w(CourseManageItem item, C12745h holder) {
        if (C26117w.m106867s(this.f43678c.bulletformat) || C26117w.m106852d("Number", this.f43678c.bulletformat)) {
            holder.f43703b.setChecked(true);
        } else if (C26117w.m106852d("Dot", this.f43678c.bulletformat)) {
            holder.f43703b.setChecked(false);
        }
        holder.f43703b.setOnCheckedChangeListener(new C12738a());
    }

    /* renamed from: x */
    public final void m49356x(final CourseManageItem item, final C12746i holder) {
        holder.f43706b.setText(item.getCourseTeacher().getPersonName());
        holder.f43707c.setVisibility(8);
    }

    /* renamed from: y */
    public final void m49357y(final CourseManageItem item, int position, C12747j holder) {
        holder.f43710b.setText(this.f43677b.getString(C8207R.string.course_add_teacher));
        holder.f43711c.setText(this.f43677b.getString(C8207R.string.course_teacher_team));
        holder.f43711c.setTextColor(this.f43677b.getResources().getColor(C8207R.color.color_333333));
        holder.f43711c.setTextSize(17.0f);
        holder.f43711c.setTypeface(Typeface.defaultFromStyle(1));
        holder.f43710b.setTextSize(15.0f);
        if (this.f43676a.size() > position + 1) {
            holder.f43713e.setPadding((int) C6514d.m23592a(this.f43677b, 15.0f), (int) C6514d.m23592a(this.f43677b, 12.0f), (int) C6514d.m23592a(this.f43677b, 15.0f), (int) C6514d.m23592a(this.f43677b, 4.0f));
        } else {
            holder.f43713e.setPadding((int) C6514d.m23592a(this.f43677b, 15.0f), (int) C6514d.m23592a(this.f43677b, 12.0f), (int) C6514d.m23592a(this.f43677b, 15.0f), (int) C6514d.m23592a(this.f43677b, 12.0f));
        }
        holder.f43710b.setOnClickListener(new ViewOnClickListenerC12740c(item));
        CourseAuthority courseAuthority = this.f43681f;
        if ((courseAuthority == null || (courseAuthority != null && courseAuthority.getCourseset() == 1)) && !C39327a.f143039q) {
            holder.f43710b.setVisibility(0);
        } else {
            holder.f43710b.setVisibility(8);
        }
        CourseAuthority courseAuthority2 = this.f43681f;
        if (courseAuthority2 != null && courseAuthority2.getExamine() == 0 && this.f43681f.getStatistics() == 0) {
            holder.f43712d.setVisibility(8);
        } else if (this.f43679d) {
            holder.f43712d.setVisibility(8);
            holder.f43713e.setBackgroundResource(C8207R.color.white);
        } else {
            holder.f43712d.setVisibility(0);
            holder.f43713e.setBackgroundResource(C8207R.color.bg_color_f9f9f9);
        }
    }

    /* renamed from: z */
    public void m49358z(boolean hideDivider) {
        this.f43679d = hideDivider;
    }

    public CourseManageAdapter(List<CourseManageItem> list, Context context) {
        this.f43676a = list;
        this.f43677b = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        CourseManageItem courseManageItem = this.f43676a.get(position);
        if (courseManageItem.getType() == 17920) {
            m49353u(courseManageItem, (C12743f) holder);
            return;
        }
        if (courseManageItem.getType() == 17921) {
            m49354v(courseManageItem, (C12744g) holder);
            return;
        }
        if (courseManageItem.getType() == 17922) {
            m49357y(courseManageItem, position, (C12747j) holder);
            return;
        }
        if (courseManageItem.getType() == 17923) {
            m49350r(courseManageItem, position, (C12747j) holder);
            return;
        }
        if (courseManageItem.getType() == 17925) {
            m49356x(courseManageItem, (C12746i) holder);
            return;
        }
        if (courseManageItem.getType() == 17926) {
            m49355w(courseManageItem, (C12745h) holder);
        } else if (courseManageItem.getType() == 17927) {
            m49348p(courseManageItem, (C12741d) holder);
        } else if (courseManageItem.getType() == 17924) {
            m49352t(courseManageItem, (C12742e) holder);
        }
    }

    /* renamed from: v */
    public final void m49354v(CourseManageItem item, C12744g holder) {
        if (item.isEmpty()) {
            holder.f43698b.setVisibility(0);
            holder.f43700d.setVisibility(8);
            holder.f43699c.setVisibility(8);
        } else {
            holder.f43699c.setVisibility(0);
            holder.f43698b.setVisibility(8);
            holder.f43700d.setVisibility(0);
        }
        Course course = this.f43678c;
        if (course == null) {
            return;
        }
        holder.f43700d.setText(course.infocontent);
    }
}
