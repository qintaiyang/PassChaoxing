package com.chaoxing.mobile.fanya.p229ui;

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
public class TeacherClassGroupManageAdapter extends BaseArrayRecyclerViewAdapter {

    /* renamed from: f */
    public final Context f44704f;

    /* renamed from: g */
    public final LayoutInflater f44705g;

    /* renamed from: h */
    public List<ClassManageGroup> f44706h;

    /* renamed from: i */
    public List<ClassManageStudent> f44707i;

    /* renamed from: j */
    public InterfaceC13016e f44708j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ITEM_TYPE {
        TYPE_GROUP_SLIDE,
        TYPE_GROUP_NO_SLIDE,
        TYPE_STUDENT_SAPAR,
        ITEM_TYPE_STUDENT_SLIDE_MOVE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassGroupManageAdapter$a */
    public class ViewOnClickListenerC13012a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44709a;

        public ViewOnClickListenerC13012a(final ClassManageStudent val$student) {
            this.f44709a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherClassGroupManageAdapter.this.f44708j != null) {
                TeacherClassGroupManageAdapter.this.f44708j.m50243c(this.f44709a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassGroupManageAdapter$b */
    public class ViewOnClickListenerC13013b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44711a;

        public ViewOnClickListenerC13013b(final ClassManageStudent val$student) {
            this.f44711a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherClassGroupManageAdapter.this.f44708j != null) {
                TeacherClassGroupManageAdapter.this.f44708j.m50242b(this.f44711a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassGroupManageAdapter$c */
    public class ViewOnClickListenerC13014c implements View.OnClickListener {
        public ViewOnClickListenerC13014c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherClassGroupManageAdapter.this.f44708j != null) {
                TeacherClassGroupManageAdapter.this.f44708j.m50245e();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassGroupManageAdapter$d */
    public class C13015d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f44714a;

        /* renamed from: b */
        public TextView f44715b;

        /* renamed from: c */
        public TextView f44716c;

        /* renamed from: d */
        public View f44717d;

        /* renamed from: e */
        public View f44718e;

        public C13015d(View itemView) {
            super(itemView);
            this.f44715b = (TextView) itemView.findViewById(C8207R.id.tvGroupName);
            this.f44716c = (TextView) itemView.findViewById(C8207R.id.tvStudentCount);
            this.f44717d = itemView.findViewById(C8207R.id.viewSp);
            this.f44718e = itemView.findViewById(C8207R.id.rlContainer);
            this.f44714a = itemView.findViewById(C8207R.id.ivDelteGroup);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassGroupManageAdapter$e */
    public interface InterfaceC13016e {
        /* renamed from: a */
        ClassManageInfo m50241a();

        /* renamed from: b */
        void m50242b(ClassManageStudent student);

        /* renamed from: c */
        void m50243c(ClassManageStudent student);

        /* renamed from: d */
        UserFlower m50244d(ClassManageStudent person);

        /* renamed from: e */
        void m50245e();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassGroupManageAdapter$f */
    public class C13017f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f44720a;

        /* renamed from: b */
        public TextView f44721b;

        public C13017f(View itemView) {
            super(itemView);
            this.f44720a = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f44721b = (TextView) itemView.findViewById(C8207R.id.tvRightTag);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassGroupManageAdapter$g */
    public class C13018g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f44723a;

        /* renamed from: b */
        public TextView f44724b;

        /* renamed from: c */
        public TextView f44725c;

        /* renamed from: d */
        public StatisUserDataView f44726d;

        /* renamed from: e */
        public TextView f44727e;

        /* renamed from: f */
        public View f44728f;

        /* renamed from: g */
        public View f44729g;

        /* renamed from: h */
        public CheckBox f44730h;

        /* renamed from: i */
        public TextView f44731i;

        public C13018g(View itemView) {
            super(itemView);
            this.f44723a = (RoundedImageView) itemView.findViewById(C8207R.id.ivLogo);
            this.f44724b = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f44725c = (TextView) itemView.findViewById(C8207R.id.tvNum);
            this.f44727e = (TextView) itemView.findViewById(C8207R.id.tvIntegralNum);
            this.f44728f = itemView.findViewById(C8207R.id.view_deliver);
            this.f44729g = itemView.findViewById(C8207R.id.rlContainer);
            this.f44730h = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f44726d = (StatisUserDataView) itemView.findViewById(C8207R.id.flower);
            this.f44731i = (TextView) itemView.findViewById(C8207R.id.tv_tag);
        }
    }

    /* renamed from: B */
    private int m50234B(ClassManageInfo classManageInfo) {
        int groupStudentCount = 0;
        if (classManageInfo == null) {
            return 0;
        }
        Iterator<ClassManageGroup> it = this.f44706h.iterator();
        while (it.hasNext()) {
            groupStudentCount += it.next().getGroupStudentCount();
        }
        return classManageInfo.getStudentCount() > 0 ? classManageInfo.getStudentCount() - groupStudentCount : groupStudentCount;
    }

    /* renamed from: G */
    private void m50238G(TextView tv2, int id2) throws Resources.NotFoundException {
        if (id2 == 0) {
            tv2.setCompoundDrawables(null, null, null, null);
            return;
        }
        Drawable drawable = this.f44704f.getResources().getDrawable(id2);
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        tv2.setCompoundDrawables(null, null, drawable, null);
    }

    /* renamed from: C */
    private void m50235C(RecyclerView.ViewHolder holder, ClassManageGroup classManageGroup) {
        if (holder == null || !(holder instanceof C13015d) || classManageGroup == null) {
            return;
        }
        C13015d c13015d = (C13015d) holder;
        c13015d.f44714a.setVisibility(8);
        c13015d.f44715b.setText(classManageGroup.getGroupName());
        c13015d.f44716c.setText(classManageGroup.getGroupStudentCount() + "");
    }

    /* renamed from: E */
    private void m50236E(RecyclerView.ViewHolder holder, String text, String rightTag) {
        if (holder == null || !(holder instanceof C13017f)) {
            return;
        }
        C13017f c13017f = (C13017f) holder;
        c13017f.f44720a.setText(text);
        InterfaceC13016e interfaceC13016e = this.f44708j;
        ClassManageInfo classManageInfoM50241a = interfaceC13016e != null ? interfaceC13016e.m50241a() : null;
        if (C26117w.m106867s(rightTag)) {
            c13017f.f44721b.setVisibility(8);
        } else {
            c13017f.f44721b.setVisibility(0);
            c13017f.f44721b.setText(rightTag);
        }
        if (classManageInfoM50241a == null || classManageInfoM50241a.getStudentCount() >= 500) {
            c13017f.f44721b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            c13017f.f44721b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_class_student_sort, 0, 0, 0);
            c13017f.f44721b.setOnClickListener(new ViewOnClickListenerC13014c());
        }
    }

    /* renamed from: F */
    private void m50237F(RecyclerView.ViewHolder holder, ClassManageStudent student) throws Resources.NotFoundException {
        if (holder == null || !(holder instanceof C13018g) || student == null) {
            return;
        }
        C13018g c13018g = (C13018g) holder;
        C26119y.m106940p(this.f44704f, student.getImg(), c13018g.f44723a);
        c13018g.f44724b.setText(student.getName());
        String loginName = student.getLoginName();
        if (C26117w.m106867s(loginName)) {
            c13018g.f44725c.setVisibility(8);
        } else {
            c13018g.f44725c.setText(loginName);
            c13018g.f44725c.setVisibility(0);
        }
        if (student.getRole() == 3) {
            c13018g.f44731i.setVisibility(0);
        } else {
            c13018g.f44731i.setVisibility(8);
        }
        c13018g.f44727e.setText(student.getIntegral() + "分");
        c13018g.f44727e.setTextColor(Color.parseColor("#999999"));
        c13018g.f44727e.setVisibility(0);
        m50238G(c13018g.f44727e, 0);
        c13018g.f44727e.setOnClickListener(null);
        InterfaceC13016e interfaceC13016e = this.f44708j;
        if (interfaceC13016e != null) {
            interfaceC13016e.m50241a();
            m50238G(c13018g.f44727e, C8207R.drawable.blue_ic_down);
            c13018g.f44727e.setTextColor(Color.parseColor(WheelView.f45509w));
            c13018g.f44727e.setOnClickListener(new ViewOnClickListenerC13012a(student));
        }
        c13018g.f44723a.setOnClickListener(new ViewOnClickListenerC13013b(student));
        c13018g.f44730h.setVisibility(8);
        c13018g.f44730h.setOnCheckedChangeListener(null);
    }

    /* renamed from: D */
    public void m50239D(InterfaceC13016e onTeacherClassManagerItemListener) {
        this.f44708j = onTeacherClassManagerItemListener;
    }

    public Object getItem(int position) {
        return position < this.f44706h.size() ? this.f44706h.get(position) : this.f44707i.get((position - this.f44706h.size()) - m47212t());
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: r */
    public int mo26338r() {
        return this.f44706h.size() + this.f44707i.size();
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: u */
    public int mo26339u(int position) {
        if (position >= this.f44706h.size()) {
            return this.f44707i.get(position - this.f44706h.size()).getType() == 1 ? ITEM_TYPE.TYPE_STUDENT_SAPAR.ordinal() : ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_MOVE.ordinal();
        }
        ClassManageGroup classManageGroup = (ClassManageGroup) getItem(position);
        InterfaceC13016e interfaceC13016e = this.f44708j;
        ClassManageInfo classManageInfoM50241a = interfaceC13016e != null ? interfaceC13016e.m50241a() : null;
        return (classManageInfoM50241a == null || classManageInfoM50241a.getGroupPower() != 0) ? classManageGroup.getGroupId() == 0 ? ITEM_TYPE.TYPE_GROUP_NO_SLIDE.ordinal() : ITEM_TYPE.TYPE_GROUP_SLIDE.ordinal() : ITEM_TYPE.TYPE_GROUP_NO_SLIDE.ordinal();
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: y */
    public RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType) {
        return (viewType == ITEM_TYPE.TYPE_GROUP_NO_SLIDE.ordinal() || viewType == ITEM_TYPE.TYPE_GROUP_SLIDE.ordinal()) ? new C13015d(this.f44705g.inflate(C8207R.layout.item_class_manage_group_new, (ViewGroup) null)) : viewType == ITEM_TYPE.TYPE_STUDENT_SAPAR.ordinal() ? new C13017f(this.f44705g.inflate(C8207R.layout.item_class_manager_group_sapar, (ViewGroup) null)) : new C13018g(this.f44705g.inflate(C8207R.layout.item_class_manage_student, (ViewGroup) null));
    }

    public TeacherClassGroupManageAdapter(Context context, List<ClassManageGroup> groupList, List<ClassManageStudent> studentList) {
        this.f44704f = context;
        this.f44705g = LayoutInflater.from(context);
        this.f44706h = groupList;
        this.f44707i = studentList;
        if (groupList == null) {
            this.f44706h = new ArrayList();
        }
        if (this.f44707i == null) {
            this.f44707i = new ArrayList();
        }
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: x */
    public void mo26340x(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        ClassManageInfo classManageInfoM50241a;
        if (mo26339u(position) != ITEM_TYPE.TYPE_GROUP_NO_SLIDE.ordinal() && mo26339u(position) != ITEM_TYPE.TYPE_GROUP_SLIDE.ordinal()) {
            if (mo26339u(position) == ITEM_TYPE.TYPE_STUDENT_SAPAR.ordinal()) {
                InterfaceC13016e interfaceC13016e = this.f44708j;
                if (interfaceC13016e != null) {
                    classManageInfoM50241a = interfaceC13016e.m50241a();
                } else {
                    classManageInfoM50241a = null;
                }
                if (classManageInfoM50241a != null) {
                    m50236E(holder, this.f44704f.getString(C8207R.string.class_manager_no_group) + "(" + m50234B(classManageInfoM50241a) + ")", "");
                    return;
                }
                m50236E(holder, this.f44704f.getString(C8207R.string.class_manager_no_group), "");
                return;
            }
            if (mo26339u(position) == ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_MOVE.ordinal()) {
                m50237F(holder, this.f44707i.get(position - this.f44706h.size()));
                return;
            }
            return;
        }
        m50235C(holder, this.f44706h.get(position));
    }
}
