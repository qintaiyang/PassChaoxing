package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.UnitCourseItem;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.HeaderItem;
import com.chaoxing.mobile.fanya.view.TeacherHeaderAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherUnitCourseAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f40842a;

    /* renamed from: b */
    public List<UnitCourseItem> f40843b;

    /* renamed from: c */
    public CourseAuthority f40844c;

    /* renamed from: d */
    public InterfaceC11905h f40845d;

    /* renamed from: e */
    public int f40846e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseAdapter$a */
    public class ViewOnClickListenerC11898a implements View.OnClickListener {
        public ViewOnClickListenerC11898a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherUnitCourseAdapter.this.f40845d != null) {
                TeacherUnitCourseAdapter.this.f40845d.mo45706b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseAdapter$b */
    public class ViewOnClickListenerC11899b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UnitCourseItem f40848a;

        /* renamed from: b */
        public final /* synthetic */ CourseUnit f40849b;

        /* renamed from: c */
        public final /* synthetic */ int f40850c;

        public ViewOnClickListenerC11899b(final UnitCourseItem val$item, final CourseUnit val$unit, final int val$position) {
            this.f40848a = val$item;
            this.f40849b = val$unit;
            this.f40850c = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherUnitCourseAdapter.this.f40845d != null && this.f40848a.getUnit().isFold()) {
                TeacherUnitCourseAdapter.this.f40845d.mo45709e(this.f40849b, !r0.isFold(), this.f40850c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseAdapter$c */
    public class ViewOnClickListenerC11900c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseUnit f40852a;

        public ViewOnClickListenerC11900c(final CourseUnit val$unit) {
            this.f40852a = val$unit;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherUnitCourseAdapter.this.f40845d != null) {
                TeacherUnitCourseAdapter.this.f40845d.mo45707c(this.f40852a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseAdapter$d */
    public class C11901d implements TeacherHeaderAdapter.InterfaceC13261b {

        /* renamed from: a */
        public final /* synthetic */ UnitCourseItem f40854a;

        public C11901d(final UnitCourseItem val$item) {
            this.f40854a = val$item;
        }

        @Override // com.chaoxing.mobile.fanya.view.TeacherHeaderAdapter.InterfaceC13261b
        /* renamed from: a */
        public void mo45833a(String title) {
            if (TeacherUnitCourseAdapter.this.f40845d != null) {
                TeacherUnitCourseAdapter.this.f40845d.mo45708d(this.f40854a.getUnit(), title);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseAdapter$e */
    public class ViewOnClickListenerC11902e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f40856a;

        public ViewOnClickListenerC11902e(final Clazz val$clazz) {
            this.f40856a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherUnitCourseAdapter.this.f40845d != null) {
                TeacherUnitCourseAdapter.this.f40845d.mo45705a(this.f40856a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseAdapter$f */
    public class C11903f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f40858a;

        /* renamed from: b */
        public TextView f40859b;

        /* renamed from: c */
        public TextView f40860c;

        public C11903f(View view) {
            super(view);
            this.f40858a = (TextView) this.itemView.findViewById(C8207R.id.tv_name);
            this.f40859b = (TextView) this.itemView.findViewById(C8207R.id.tv_member_count);
            this.f40860c = (TextView) this.itemView.findViewById(C8207R.id.invite_code);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseAdapter$g */
    public class C11904g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f40862a;

        /* renamed from: b */
        public TextView f40863b;

        /* renamed from: c */
        public TextView f40864c;

        /* renamed from: d */
        public View f40865d;

        /* renamed from: e */
        public RecyclerView f40866e;

        /* renamed from: f */
        public View f40867f;

        /* renamed from: g */
        public View f40868g;

        public C11904g(View view) {
            super(view);
            this.f40862a = (TextView) view.findViewById(C8207R.id.tv_part_index);
            this.f40863b = (TextView) view.findViewById(C8207R.id.tv_label);
            this.f40864c = (TextView) view.findViewById(C8207R.id.tv_add);
            this.f40866e = (RecyclerView) view.findViewById(C8207R.id.rv_features);
            this.f40867f = view.findViewById(C8207R.id.divider);
            this.f40868g = view.findViewById(C8207R.id.divider2);
            this.f40865d = view.findViewById(C8207R.id.rl_label);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseAdapter$h */
    public interface InterfaceC11905h {
        /* renamed from: a */
        void mo45705a(Clazz clazz);

        /* renamed from: b */
        void mo45706b();

        /* renamed from: c */
        void mo45707c(CourseUnit unit);

        /* renamed from: d */
        void mo45708d(CourseUnit unit, String title);

        /* renamed from: e */
        void mo45709e(CourseUnit unit, boolean isFold, int position);
    }

    /* renamed from: p */
    private List<HeaderItem> m45824p() {
        ArrayList arrayList = new ArrayList();
        HeaderItem headerItem = new HeaderItem(this.f40842a.getResources().getString(C8207R.string.course_ppt), C8207R.drawable.course_teacher_ppt);
        HeaderItem headerItem2 = new HeaderItem(this.f40842a.getResources().getString(C8207R.string.course_chapter), C8207R.drawable.course_chapter_teacher);
        HeaderItem headerItem3 = new HeaderItem(this.f40842a.getResources().getString(C8207R.string.course_teacher_resource), C8207R.drawable.course_resources_teacher);
        HeaderItem headerItem4 = new HeaderItem(this.f40842a.getResources().getString(C8207R.string.course_homework), C8207R.drawable.course_homework_teacher);
        arrayList.add(headerItem);
        arrayList.add(headerItem2);
        CourseAuthority courseAuthority = this.f40844c;
        if (courseAuthority != null) {
            if (courseAuthority.getInformation() == 1) {
                arrayList.add(headerItem3);
            }
            if (this.f40844c.getHomework() == 1) {
                arrayList.add(headerItem4);
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f40843b.size();
    }

    /* renamed from: o */
    public UnitCourseItem m45825o(int position) {
        return this.f40843b.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 153 || viewType == 257) {
            return new C11904g(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.teacher_course_unit_item, parent, false));
        }
        if (viewType == 256) {
            return new C11903f(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.teacher_course_clazz_item, parent, false));
        }
        return null;
    }

    /* renamed from: q */
    public void m45826q(CourseAuthority courseAuthority) {
        this.f40844c = courseAuthority;
    }

    /* renamed from: s */
    public void m45828s(int from) {
        this.f40846e = from;
    }

    /* renamed from: t */
    public void m45829t(InterfaceC11905h itemOperationClickListener) {
        this.f40845d = itemOperationClickListener;
    }

    /* renamed from: w */
    public final boolean m45832w() {
        Iterator<UnitCourseItem> it = this.f40843b.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getType() == 153) {
                i11++;
            }
        }
        return i11 > 1;
    }

    public TeacherUnitCourseAdapter(Context context, List<UnitCourseItem> list) {
        this.f40842a = context;
        this.f40843b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return m45825o(position).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        UnitCourseItem unitCourseItemM45825o = m45825o(position);
        if (holder instanceof C11904g) {
            m45831v((C11904g) holder, unitCourseItemM45825o, position);
        } else if (holder instanceof C11903f) {
            m45827r((C11903f) holder, unitCourseItemM45825o);
        }
    }

    /* renamed from: r */
    public final void m45827r(C11903f holder, UnitCourseItem item) {
        Clazz clazz = item.getClazz();
        String str = clazz.name;
        holder.f40859b.setText(this.f40842a.getResources().getString(C8207R.string.course_teacher_tag_student) + clazz.studentcount);
        holder.f40859b.setVisibility(0);
        holder.f40858a.setText(str);
        holder.f40860c.setOnClickListener(new ViewOnClickListenerC11902e(clazz));
    }

    /* renamed from: u */
    public final void m45830u(C11904g holder, UnitCourseItem item) {
        CourseUnit unit = item.getUnit();
        if (unit.isFold()) {
            holder.f40866e.setVisibility(8);
            holder.f40868g.setVisibility(0);
            holder.f40864c.setVisibility(8);
            holder.f40863b.setTextColor(ContextCompat.getColor(this.f40842a, C8207R.color.color_34455e));
            holder.f40862a.setBackgroundResource(C8207R.drawable.ic_course_unit_label_gray);
            holder.f40862a.setTextColor(ContextCompat.getColor(this.f40842a, C8207R.color.color_ff8a9099));
            holder.f40866e.setBackgroundColor(ContextCompat.getColor(this.f40842a, C8207R.color.white));
            holder.f40865d.setBackgroundColor(ContextCompat.getColor(this.f40842a, C8207R.color.white));
            holder.f40863b.setTextSize(16.0f);
            return;
        }
        if (m45832w()) {
            holder.f40863b.setTextColor(ContextCompat.getColor(this.f40842a, C8207R.color.chaoxing_blue));
            holder.f40866e.setBackgroundColor(ContextCompat.getColor(this.f40842a, C8207R.color.color_f9fafc));
            holder.f40865d.setBackgroundColor(ContextCompat.getColor(this.f40842a, C8207R.color.color_f9fafc));
            holder.f40862a.setBackgroundResource(C8207R.drawable.ic_course_unit_label_blue);
            holder.f40862a.setTextColor(ContextCompat.getColor(this.f40842a, C8207R.color.color_33adff));
            holder.f40863b.setTextSize(16.0f);
        } else {
            holder.f40863b.setTextColor(ContextCompat.getColor(this.f40842a, C8207R.color.color_ff8a9099));
            holder.f40863b.setTextSize(14.0f);
            holder.f40862a.setTextColor(ContextCompat.getColor(this.f40842a, C8207R.color.color_ff8a9099));
            holder.f40866e.setBackgroundColor(ContextCompat.getColor(this.f40842a, C8207R.color.white));
            holder.f40865d.setBackgroundColor(ContextCompat.getColor(this.f40842a, C8207R.color.white));
        }
        if (this.f40846e != 1) {
            holder.f40864c.setVisibility(0);
        } else {
            holder.f40864c.setVisibility(8);
        }
        holder.f40864c.setOnClickListener(new ViewOnClickListenerC11900c(unit));
        holder.f40868g.setVisibility(8);
        holder.f40866e.setVisibility(0);
        holder.f40866e.setLayoutManager(new GridLayoutManager(this.f40842a, 4));
        TeacherHeaderAdapter teacherHeaderAdapter = new TeacherHeaderAdapter(this.f40842a, m45824p(), 1);
        teacherHeaderAdapter.m50991o(new C11901d(item));
        holder.f40866e.setAdapter(teacherHeaderAdapter);
    }

    /* renamed from: v */
    public final void m45831v(C11904g holder, UnitCourseItem item, int position) {
        CourseUnit unit = item.getUnit();
        if (item.getType() == 257) {
            holder.f40865d.setPadding((int) C6514d.m23592a(this.f40842a, 15.0f), (int) C6514d.m23592a(this.f40842a, 14.0f), (int) C6514d.m23592a(this.f40842a, 8.0f), (int) C6514d.m23592a(this.f40842a, 10.0f));
            holder.f40862a.setVisibility(8);
            holder.f40866e.setVisibility(8);
            holder.f40863b.setText(unit.getUnitName());
            holder.f40863b.setTextSize(14.0f);
            holder.f40864c.setOnClickListener(new ViewOnClickListenerC11898a());
            holder.f40867f.setVisibility(0);
            CourseAuthority courseAuthority = this.f40844c;
            if ((courseAuthority == null || courseAuthority.getCourseset() != 0) && this.f40846e != 1) {
                holder.f40864c.setVisibility(0);
            } else {
                holder.f40864c.setVisibility(8);
            }
            holder.f40868g.setVisibility(8);
            return;
        }
        holder.f40865d.setPadding((int) C6514d.m23592a(this.f40842a, 15.0f), (int) C6514d.m23592a(this.f40842a, 14.0f), (int) C6514d.m23592a(this.f40842a, 8.0f), (int) C6514d.m23592a(this.f40842a, 14.0f));
        holder.f40863b.setOnClickListener(new ViewOnClickListenerC11899b(item, unit, position));
        holder.f40863b.setText(unit.getUnitName());
        if (m45832w()) {
            holder.f40862a.setVisibility(0);
            holder.f40862a.setText((position + 1) + "");
        } else {
            holder.f40862a.setVisibility(8);
        }
        holder.f40867f.setVisibility(8);
        m45830u(holder, item);
    }
}
