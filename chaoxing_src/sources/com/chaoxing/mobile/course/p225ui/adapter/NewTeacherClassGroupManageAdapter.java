package com.chaoxing.mobile.course.p225ui.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.ClassManageStudent;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NewTeacherClassGroupManageAdapter extends BaseArrayRecyclerViewAdapter {

    /* renamed from: f */
    public final Context f40755f;

    /* renamed from: g */
    public final LayoutInflater f40756g;

    /* renamed from: h */
    public List<ClassManageGroup> f40757h;

    /* renamed from: i */
    public List<ClassManageStudent> f40758i;

    /* renamed from: j */
    public InterfaceC11886e f40759j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ITEM_TYPE {
        TYPE_GROUP_SLIDE,
        TYPE_GROUP_NO_SLIDE,
        TYPE_STUDENT_SAPAR,
        ITEM_TYPE_STUDENT_SLIDE_MOVE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.NewTeacherClassGroupManageAdapter$a */
    public class ViewOnClickListenerC11882a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f40760a;

        public ViewOnClickListenerC11882a(final ClassManageStudent val$student) {
            this.f40760a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NewTeacherClassGroupManageAdapter.this.f40759j != null) {
                NewTeacherClassGroupManageAdapter.this.f40759j.mo45512c(this.f40760a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.NewTeacherClassGroupManageAdapter$b */
    public class ViewOnClickListenerC11883b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f40762a;

        public ViewOnClickListenerC11883b(final ClassManageStudent val$student) {
            this.f40762a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NewTeacherClassGroupManageAdapter.this.f40759j != null) {
                NewTeacherClassGroupManageAdapter.this.f40759j.mo45511b(this.f40762a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.NewTeacherClassGroupManageAdapter$c */
    public class ViewOnClickListenerC11884c implements View.OnClickListener {
        public ViewOnClickListenerC11884c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NewTeacherClassGroupManageAdapter.this.f40759j != null) {
                NewTeacherClassGroupManageAdapter.this.f40759j.mo45514e();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.NewTeacherClassGroupManageAdapter$d */
    public class C11885d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f40765a;

        /* renamed from: b */
        public TextView f40766b;

        /* renamed from: c */
        public TextView f40767c;

        /* renamed from: d */
        public View f40768d;

        /* renamed from: e */
        public View f40769e;

        public C11885d(View itemView) {
            super(itemView);
            this.f40766b = (TextView) itemView.findViewById(C8207R.id.tvGroupName);
            this.f40767c = (TextView) itemView.findViewById(C8207R.id.tvStudentCount);
            this.f40768d = itemView.findViewById(C8207R.id.viewSp);
            this.f40769e = itemView.findViewById(C8207R.id.rlContainer);
            this.f40765a = itemView.findViewById(C8207R.id.ivDelteGroup);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.NewTeacherClassGroupManageAdapter$e */
    public interface InterfaceC11886e {
        /* renamed from: a */
        ClassManageInfo mo45510a();

        /* renamed from: b */
        void mo45511b(ClassManageStudent student);

        /* renamed from: c */
        void mo45512c(ClassManageStudent student);

        /* renamed from: d */
        UserFlower mo45513d(ClassManageStudent person);

        /* renamed from: e */
        void mo45514e();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.NewTeacherClassGroupManageAdapter$f */
    public class C11887f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f40771a;

        /* renamed from: b */
        public TextView f40772b;

        public C11887f(View itemView) {
            super(itemView);
            this.f40771a = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f40772b = (TextView) itemView.findViewById(C8207R.id.tvRightTag);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.adapter.NewTeacherClassGroupManageAdapter$g */
    public class C11888g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f40774a;

        /* renamed from: b */
        public TextView f40775b;

        /* renamed from: c */
        public TextView f40776c;

        /* renamed from: d */
        public StatisUserDataView f40777d;

        /* renamed from: e */
        public TextView f40778e;

        /* renamed from: f */
        public View f40779f;

        /* renamed from: g */
        public View f40780g;

        /* renamed from: h */
        public CheckBox f40781h;

        /* renamed from: i */
        public TextView f40782i;

        public C11888g(View itemView) {
            super(itemView);
            this.f40774a = (RoundedImageView) itemView.findViewById(C8207R.id.ivLogo);
            this.f40775b = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f40776c = (TextView) itemView.findViewById(C8207R.id.tvNum);
            this.f40778e = (TextView) itemView.findViewById(C8207R.id.tvIntegralNum);
            this.f40779f = itemView.findViewById(C8207R.id.view_deliver);
            this.f40780g = itemView.findViewById(C8207R.id.rlContainer);
            this.f40781h = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f40777d = (StatisUserDataView) itemView.findViewById(C8207R.id.flower);
            this.f40782i = (TextView) itemView.findViewById(C8207R.id.tv_tag);
        }
    }

    /* renamed from: B */
    public final int m45786B(ClassManageInfo classManageInfo) {
        int groupStudentCount = 0;
        if (classManageInfo == null) {
            return 0;
        }
        Iterator<ClassManageGroup> it = this.f40757h.iterator();
        while (it.hasNext()) {
            groupStudentCount += it.next().getGroupStudentCount();
        }
        return classManageInfo.getStudentCount() > 0 ? classManageInfo.getStudentCount() - groupStudentCount : groupStudentCount;
    }

    /* renamed from: G */
    public final void m45791G(TextView tv2, int id2) throws Resources.NotFoundException {
        if (id2 == 0) {
            tv2.setCompoundDrawables(null, null, null, null);
            return;
        }
        Drawable drawable = this.f40755f.getResources().getDrawable(id2);
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        tv2.setCompoundDrawables(null, null, drawable, null);
    }

    /* renamed from: C */
    public final void m45787C(RecyclerView.ViewHolder holder, ClassManageGroup classManageGroup) {
        if (holder == null || !(holder instanceof C11885d) || classManageGroup == null) {
            return;
        }
        C11885d c11885d = (C11885d) holder;
        c11885d.f40765a.setVisibility(8);
        c11885d.f40766b.setText(classManageGroup.getGroupName());
        c11885d.f40767c.setText(classManageGroup.getGroupStudentCount() + "");
    }

    /* renamed from: D */
    public void m45788D(InterfaceC11886e onTeacherClassManagerItemListener) {
        this.f40759j = onTeacherClassManagerItemListener;
    }

    /* renamed from: E */
    public final void m45789E(RecyclerView.ViewHolder holder, String text, String rightTag) {
        if (holder == null || !(holder instanceof C11887f)) {
            return;
        }
        C11887f c11887f = (C11887f) holder;
        c11887f.f40771a.setText(text);
        InterfaceC11886e interfaceC11886e = this.f40759j;
        ClassManageInfo classManageInfoMo45510a = interfaceC11886e != null ? interfaceC11886e.mo45510a() : null;
        if (C26117w.m106867s(rightTag)) {
            c11887f.f40772b.setVisibility(8);
        } else {
            c11887f.f40772b.setVisibility(0);
            c11887f.f40772b.setText(rightTag);
        }
        if (classManageInfoMo45510a == null || classManageInfoMo45510a.getStudentCount() >= 500) {
            c11887f.f40772b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            c11887f.f40772b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_class_student_sort, 0, 0, 0);
            c11887f.f40772b.setOnClickListener(new ViewOnClickListenerC11884c());
        }
    }

    /* renamed from: F */
    public final void m45790F(RecyclerView.ViewHolder holder, ClassManageStudent student) throws Resources.NotFoundException {
        if (holder == null || !(holder instanceof C11888g) || student == null) {
            return;
        }
        C11888g c11888g = (C11888g) holder;
        C26119y.m106940p(this.f40755f, student.getImg(), c11888g.f40774a);
        c11888g.f40775b.setText(student.getName());
        String loginName = student.getLoginName();
        if (C26117w.m106867s(loginName)) {
            c11888g.f40776c.setVisibility(8);
        } else {
            c11888g.f40776c.setText(loginName);
            c11888g.f40776c.setVisibility(0);
        }
        if (student.getRole() == 3) {
            c11888g.f40782i.setVisibility(0);
        } else {
            c11888g.f40782i.setVisibility(8);
        }
        c11888g.f40778e.setText(student.getIntegral() + "分");
        c11888g.f40778e.setTextColor(Color.parseColor("#999999"));
        c11888g.f40778e.setVisibility(0);
        m45791G(c11888g.f40778e, 0);
        c11888g.f40778e.setOnClickListener(null);
        InterfaceC11886e interfaceC11886e = this.f40759j;
        if (interfaceC11886e != null) {
            interfaceC11886e.mo45510a();
            m45791G(c11888g.f40778e, C8207R.drawable.blue_ic_down);
            c11888g.f40778e.setTextColor(Color.parseColor(WheelView.f45509w));
            c11888g.f40778e.setOnClickListener(new ViewOnClickListenerC11882a(student));
        }
        c11888g.f40774a.setOnClickListener(new ViewOnClickListenerC11883b(student));
        c11888g.f40781h.setVisibility(8);
        c11888g.f40781h.setOnCheckedChangeListener(null);
    }

    public Object getItem(int position) {
        return position < this.f40757h.size() ? this.f40757h.get(position) : this.f40758i.get((position - this.f40757h.size()) - m47212t());
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: r */
    public int mo26338r() {
        return this.f40757h.size() + this.f40758i.size();
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: u */
    public int mo26339u(int position) {
        if (position >= this.f40757h.size()) {
            return this.f40758i.get(position - this.f40757h.size()).getType() == 1 ? ITEM_TYPE.TYPE_STUDENT_SAPAR.ordinal() : ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_MOVE.ordinal();
        }
        ClassManageGroup classManageGroup = (ClassManageGroup) getItem(position);
        InterfaceC11886e interfaceC11886e = this.f40759j;
        ClassManageInfo classManageInfoMo45510a = interfaceC11886e != null ? interfaceC11886e.mo45510a() : null;
        return (classManageInfoMo45510a == null || classManageInfoMo45510a.getGroupPower() != 0) ? classManageGroup.getGroupId() == 0 ? ITEM_TYPE.TYPE_GROUP_NO_SLIDE.ordinal() : ITEM_TYPE.TYPE_GROUP_SLIDE.ordinal() : ITEM_TYPE.TYPE_GROUP_NO_SLIDE.ordinal();
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: y */
    public RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType) {
        return (viewType == ITEM_TYPE.TYPE_GROUP_NO_SLIDE.ordinal() || viewType == ITEM_TYPE.TYPE_GROUP_SLIDE.ordinal()) ? new C11885d(this.f40756g.inflate(C8207R.layout.item_class_manage_group_new, (ViewGroup) null)) : viewType == ITEM_TYPE.TYPE_STUDENT_SAPAR.ordinal() ? new C11887f(this.f40756g.inflate(C8207R.layout.item_class_manager_group_sapar, (ViewGroup) null)) : new C11888g(this.f40756g.inflate(C8207R.layout.item_class_manage_student, (ViewGroup) null));
    }

    public NewTeacherClassGroupManageAdapter(Context context, List<ClassManageGroup> groupList, List<ClassManageStudent> studentList) {
        this.f40755f = context;
        this.f40756g = LayoutInflater.from(context);
        this.f40757h = groupList;
        this.f40758i = studentList;
        if (groupList == null) {
            this.f40757h = new ArrayList();
        }
        if (this.f40758i == null) {
            this.f40758i = new ArrayList();
        }
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: x */
    public void mo26340x(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        ClassManageInfo classManageInfoMo45510a;
        if (mo26339u(position) != ITEM_TYPE.TYPE_GROUP_NO_SLIDE.ordinal() && mo26339u(position) != ITEM_TYPE.TYPE_GROUP_SLIDE.ordinal()) {
            if (mo26339u(position) == ITEM_TYPE.TYPE_STUDENT_SAPAR.ordinal()) {
                InterfaceC11886e interfaceC11886e = this.f40759j;
                if (interfaceC11886e != null) {
                    classManageInfoMo45510a = interfaceC11886e.mo45510a();
                } else {
                    classManageInfoMo45510a = null;
                }
                if (classManageInfoMo45510a != null) {
                    m45789E(holder, this.f40755f.getString(C8207R.string.class_manager_no_group) + "(" + m45786B(classManageInfoMo45510a) + ")", "");
                    return;
                }
                m45789E(holder, this.f40755f.getString(C8207R.string.class_manager_no_group), "");
                return;
            }
            if (mo26339u(position) == ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_MOVE.ordinal()) {
                m45790F(holder, this.f40758i.get(position - this.f40757h.size()));
                return;
            }
            return;
        }
        m45787C(holder, this.f40757h.get(position));
    }
}
