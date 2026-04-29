package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.UnitCourseItem;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.HeaderItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.ExpandableAdapter;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherUnitCourseExpandableAdapter extends ExpandableAdapter<ExpandableAdapter.ViewHolder> {

    /* renamed from: e */
    public Context f40870e;

    /* renamed from: f */
    public List<UnitCourseItem> f40871f;

    /* renamed from: g */
    public InterfaceC11914i f40872g;

    /* renamed from: h */
    public CourseAuthority f40873h;

    /* renamed from: i */
    public int f40874i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseExpandableAdapter$a */
    public class ViewOnClickListenerC11906a implements View.OnClickListener {
        public ViewOnClickListenerC11906a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherUnitCourseExpandableAdapter.this.f40872g != null) {
                TeacherUnitCourseExpandableAdapter.this.f40872g.m45852b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseExpandableAdapter$b */
    public class ViewOnClickListenerC11907b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UnitCourseItem f40876a;

        /* renamed from: b */
        public final /* synthetic */ CourseUnit f40877b;

        /* renamed from: c */
        public final /* synthetic */ int f40878c;

        public ViewOnClickListenerC11907b(final UnitCourseItem val$item, final CourseUnit val$unit, final int val$position) {
            this.f40876a = val$item;
            this.f40877b = val$unit;
            this.f40878c = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherUnitCourseExpandableAdapter.this.f40872g != null && this.f40876a.getUnit().isFold()) {
                TeacherUnitCourseExpandableAdapter.this.f40872g.m45855e(this.f40877b, !r0.isFold(), this.f40878c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseExpandableAdapter$c */
    public class ViewOnClickListenerC11908c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseUnit f40880a;

        public ViewOnClickListenerC11908c(final CourseUnit val$unit) {
            this.f40880a = val$unit;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherUnitCourseExpandableAdapter.this.f40872g != null) {
                TeacherUnitCourseExpandableAdapter.this.f40872g.m45853c(this.f40880a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseExpandableAdapter$d */
    public class ViewOnClickListenerC11909d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Clazz f40882a;

        public ViewOnClickListenerC11909d(final Clazz val$clazz) {
            this.f40882a = val$clazz;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherUnitCourseExpandableAdapter.this.f40872g != null) {
                TeacherUnitCourseExpandableAdapter.this.f40872g.m45851a(this.f40882a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseExpandableAdapter$e */
    public class ViewOnClickListenerC11910e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ UnitCourseItem f40884a;

        /* renamed from: b */
        public final /* synthetic */ HeaderItem f40885b;

        public ViewOnClickListenerC11910e(final UnitCourseItem val$item, final HeaderItem val$headerItem) {
            this.f40884a = val$item;
            this.f40885b = val$headerItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherUnitCourseExpandableAdapter.this.f40872g != null) {
                TeacherUnitCourseExpandableAdapter.this.f40872g.m45854d(this.f40884a.getUnit(), this.f40885b.getTitle());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseExpandableAdapter$f */
    public class C11911f extends ExpandableAdapter.ViewHolder {

        /* renamed from: b */
        public TextView f40887b;

        /* renamed from: c */
        public TextView f40888c;

        /* renamed from: d */
        public TextView f40889d;

        public C11911f(View view, ExpandableAdapter adapter) {
            super(view, adapter);
            this.f40887b = (TextView) this.itemView.findViewById(C8207R.id.tv_name);
            this.f40888c = (TextView) this.itemView.findViewById(C8207R.id.tv_member_count);
            this.f40889d = (TextView) this.itemView.findViewById(C8207R.id.invite_code);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseExpandableAdapter$g */
    public class C11912g extends ExpandableAdapter.ViewHolder {

        /* renamed from: b */
        public TextView f40891b;

        /* renamed from: c */
        public View f40892c;

        /* renamed from: d */
        public View f40893d;

        /* renamed from: e */
        public View f40894e;

        public C11912g(View view, ExpandableAdapter adapter) {
            super(view, adapter);
            this.f40891b = (TextView) view.findViewById(C8207R.id.item);
            this.f40892c = view.findViewById(C8207R.id.f152666top);
            this.f40893d = view.findViewById(C8207R.id.bottom);
            this.f40894e = view.findViewById(C8207R.id.rootView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseExpandableAdapter$h */
    public class C11913h extends ExpandableAdapter.ViewHolder {

        /* renamed from: b */
        public TextView f40896b;

        /* renamed from: c */
        public TextView f40897c;

        /* renamed from: d */
        public TextView f40898d;

        /* renamed from: e */
        public View f40899e;

        /* renamed from: f */
        public View f40900f;

        /* renamed from: g */
        public View f40901g;

        public C11913h(View view, ExpandableAdapter adapter) {
            super(view, adapter);
            this.f40896b = (TextView) view.findViewById(C8207R.id.tv_part_index);
            this.f40897c = (TextView) view.findViewById(C8207R.id.tv_label);
            this.f40898d = (TextView) view.findViewById(C8207R.id.tv_add);
            this.f40899e = view.findViewById(C8207R.id.divider);
            this.f40900f = view.findViewById(C8207R.id.divider2);
            this.f40901g = view.findViewById(C8207R.id.rl_label);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.TeacherUnitCourseExpandableAdapter$i */
    public interface InterfaceC11914i {
        /* renamed from: a */
        void m45851a(Clazz clazz);

        /* renamed from: b */
        void m45852b();

        /* renamed from: c */
        void m45853c(CourseUnit unit);

        /* renamed from: d */
        void m45854d(CourseUnit unit, String title);

        /* renamed from: e */
        void m45855e(CourseUnit unit, boolean isFold, int position);
    }

    /* renamed from: Y */
    private boolean m45835Y() {
        Iterator<UnitCourseItem> it = this.f40871f.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getType() == 153) {
                i11++;
            }
        }
        return i11 > 1;
    }

    @Override // com.yanzhenjie.recyclerview.ExpandableAdapter
    /* renamed from: L */
    public int mo45836L() {
        List<UnitCourseItem> list = this.f40871f;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.yanzhenjie.recyclerview.ExpandableAdapter
    /* renamed from: N */
    public int mo45837N(int position) {
        UnitCourseItem unitCourseItem = this.f40871f.get(position);
        if (unitCourseItem.getType() == 153) {
            return 153;
        }
        if (unitCourseItem.getType() == 257) {
            return 257;
        }
        return unitCourseItem.getType() == 256 ? 256 : 0;
    }

    /* renamed from: S */
    public void m45839S(CourseAuthority mCourseAuthority) {
        this.f40873h = mCourseAuthority;
    }

    /* renamed from: U */
    public void m45841U(int from) {
        this.f40874i = from;
    }

    /* renamed from: V */
    public void m45842V(InterfaceC11914i itemOperationClickListener) {
        this.f40872g = itemOperationClickListener;
    }

    @Override // com.yanzhenjie.recyclerview.ExpandableAdapter
    /* renamed from: n */
    public void mo45845n(@NonNull ExpandableAdapter.ViewHolder holder, int parentPosition, int position) {
        UnitCourseItem unitCourseItem = this.f40871f.get(parentPosition);
        if (holder instanceof C11912g) {
            m45840T((C11912g) holder, unitCourseItem, parentPosition, position);
        }
    }

    @Override // com.yanzhenjie.recyclerview.ExpandableAdapter
    /* renamed from: p */
    public void mo45846p(@NonNull ExpandableAdapter.ViewHolder holder, int position) {
        UnitCourseItem unitCourseItem = this.f40871f.get(position);
        if (holder instanceof C11913h) {
            m45844X((C11913h) holder, unitCourseItem, position);
        } else if (holder instanceof C11911f) {
            m45838R((C11911f) holder, unitCourseItem);
        }
    }

    @Override // com.yanzhenjie.recyclerview.ExpandableAdapter
    /* renamed from: s */
    public int mo45847s(int parentPosition) {
        if (parentPosition <= this.f40871f.size() - 1 && this.f40871f.get(parentPosition).getType() == 153) {
            return this.f40871f.get(parentPosition).getUnit().getChildList().size();
        }
        return 0;
    }

    @Override // com.yanzhenjie.recyclerview.ExpandableAdapter
    /* renamed from: u */
    public int mo45848u(int parentPosition, int childPosition) {
        return 258;
    }

    @Override // com.yanzhenjie.recyclerview.ExpandableAdapter
    /* renamed from: w */
    public ExpandableAdapter.ViewHolder mo45849w(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 258) {
            return new C11912g(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_course_unit_options, parent, false), this);
        }
        return null;
    }

    @Override // com.yanzhenjie.recyclerview.ExpandableAdapter
    /* renamed from: x */
    public ExpandableAdapter.ViewHolder mo45850x(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 256) {
            return new C11911f(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.teacher_course_clazz_item, parent, false), this);
        }
        if (viewType == 153 || viewType == 257) {
            return new C11913h(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.teacher_course_unit_item, parent, false), this);
        }
        return null;
    }

    public TeacherUnitCourseExpandableAdapter(Context context, List<UnitCourseItem> list) {
        this.f40870e = context;
        this.f40871f = list;
    }

    /* renamed from: R */
    public final void m45838R(C11911f holder, UnitCourseItem item) {
        Clazz clazz = item.getClazz();
        String str = clazz.name;
        holder.f40888c.setText(this.f40870e.getResources().getString(C8207R.string.course_teacher_tag_student) + clazz.studentcount);
        holder.f40888c.setVisibility(0);
        holder.f40887b.setText(str);
        holder.f40889d.setOnClickListener(new ViewOnClickListenerC11909d(clazz));
    }

    /* renamed from: T */
    public final void m45840T(C11912g holder, UnitCourseItem item, int parentPosition, int position) {
        HeaderItem headerItem = item.getUnit().getChildList().get(position);
        holder.f40891b.setText(headerItem.getTitle());
        holder.f40891b.setCompoundDrawablesWithIntrinsicBounds(0, headerItem.getIcon(), 0, 0);
        if (this.f40872g != null) {
            holder.itemView.setOnClickListener(new ViewOnClickListenerC11910e(item, headerItem));
        }
        if (m45835Y()) {
            holder.f40894e.setBackgroundColor(ContextCompat.getColor(this.f40870e, C8207R.color.color_f9fafc));
            if (item.getUnit().getChildList().size() > 4) {
                if (position < 4) {
                    holder.f40892c.setVisibility(8);
                    holder.f40893d.setVisibility(8);
                    return;
                } else {
                    if (position >= 4) {
                        holder.f40892c.setVisibility(8);
                        holder.f40893d.setVisibility(0);
                        return;
                    }
                    return;
                }
            }
            holder.f40892c.setVisibility(8);
            holder.f40893d.setVisibility(0);
            return;
        }
        holder.f40892c.setVisibility(8);
        holder.f40894e.setBackgroundColor(ContextCompat.getColor(this.f40870e, C8207R.color.white));
    }

    /* renamed from: W */
    public final void m45843W(C11913h holder, UnitCourseItem item) {
        CourseUnit unit = item.getUnit();
        if (unit.isFold()) {
            holder.f40900f.setVisibility(0);
            holder.f40898d.setVisibility(8);
            holder.f40897c.setTextColor(ContextCompat.getColor(this.f40870e, C8207R.color.color_34455e));
            holder.f40896b.setBackgroundResource(C8207R.drawable.ic_course_unit_label_gray);
            holder.f40896b.setTextColor(ContextCompat.getColor(this.f40870e, C8207R.color.color_34455e));
            holder.f40901g.setBackgroundColor(ContextCompat.getColor(this.f40870e, C8207R.color.white));
            return;
        }
        if (m45835Y()) {
            holder.f40897c.setTextColor(ContextCompat.getColor(this.f40870e, C8207R.color.chaoxing_blue));
            holder.f40901g.setBackgroundColor(ContextCompat.getColor(this.f40870e, C8207R.color.color_f9fafc));
            holder.f40896b.setBackgroundResource(C8207R.drawable.ic_course_unit_label_blue);
            holder.f40896b.setTextColor(ContextCompat.getColor(this.f40870e, C8207R.color.color_33adff));
        } else {
            holder.f40897c.setTextColor(ContextCompat.getColor(this.f40870e, C8207R.color.color_ff8a9099));
            holder.f40896b.setTextColor(ContextCompat.getColor(this.f40870e, C8207R.color.color_ff8a9099));
            holder.f40901g.setBackgroundColor(ContextCompat.getColor(this.f40870e, C8207R.color.white));
        }
        if (this.f40874i != 1) {
            holder.f40898d.setVisibility(0);
        } else {
            holder.f40898d.setVisibility(8);
        }
        holder.f40898d.setOnClickListener(new ViewOnClickListenerC11908c(unit));
        holder.f40900f.setVisibility(8);
    }

    /* renamed from: X */
    public final void m45844X(C11913h holder, UnitCourseItem item, int position) {
        CourseUnit unit = item.getUnit();
        holder.f40901g.setBackgroundColor(ContextCompat.getColor(this.f40870e, C8207R.color.white));
        if (item.getType() == 257) {
            holder.f40901g.setPadding((int) C6514d.m23592a(this.f40870e, 15.0f), (int) C6514d.m23592a(this.f40870e, 14.0f), (int) C6514d.m23592a(this.f40870e, 8.0f), (int) C6514d.m23592a(this.f40870e, 10.0f));
            holder.f40896b.setVisibility(8);
            holder.f40897c.setText(unit.getUnitName());
            holder.f40898d.setOnClickListener(new ViewOnClickListenerC11906a());
            holder.f40899e.setVisibility(0);
            CourseAuthority courseAuthority = this.f40873h;
            if ((courseAuthority == null || courseAuthority.getCourseset() != 0) && this.f40874i != 1) {
                holder.f40898d.setVisibility(0);
            } else {
                holder.f40898d.setVisibility(8);
            }
            holder.f40900f.setVisibility(8);
            return;
        }
        holder.f40901g.setPadding((int) C6514d.m23592a(this.f40870e, 15.0f), (int) C6514d.m23592a(this.f40870e, 14.0f), (int) C6514d.m23592a(this.f40870e, 8.0f), (int) C6514d.m23592a(this.f40870e, 14.0f));
        holder.f40897c.setOnClickListener(new ViewOnClickListenerC11907b(item, unit, position));
        holder.f40897c.setText(unit.getUnitName());
        if (m45835Y()) {
            holder.f40896b.setVisibility(0);
            holder.f40896b.setText((position + 1) + "");
        } else {
            holder.f40896b.setVisibility(8);
        }
        holder.f40899e.setVisibility(8);
        m45843W(holder, item);
    }
}
