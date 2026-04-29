package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem;
import com.chaoxing.mobile.fanya.CourseAuthority;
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
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherClassManageAdapter extends RecyclerView.Adapter {

    /* renamed from: h */
    public static final int f44733h = 0;

    /* renamed from: i */
    public static final int f44734i = 1;

    /* renamed from: j */
    public static final int f44735j = 2;

    /* renamed from: a */
    public final Context f44736a;

    /* renamed from: b */
    public final LayoutInflater f44737b;

    /* renamed from: c */
    public List<ClassManageGroup> f44738c;

    /* renamed from: d */
    public List<ClassManageStudent> f44739d;

    /* renamed from: e */
    public int f44740e = 0;

    /* renamed from: f */
    public ClassManageGroup f44741f;

    /* renamed from: g */
    public InterfaceC13028j f44742g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ITEM_TYPE {
        TYPE_GROUP_SAPAR,
        TYPE_GROUP,
        TYPE_STUDENT_SAPAR,
        ITEM_TYPE_STUDENT_NO_SLIDE,
        ITEM_TYPE_STUDENT_SLIDE_MOVE,
        ITEM_TYPE_STUDENT_SLIDE_SETTING_DELETE,
        ITEM_TYPE_STUDENT_SLIDE_CANCEL_DELETE,
        ITEM_TYPE_STUDENT_SLIDE_DELETE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$a */
    public class ViewOnClickListenerC13019a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44743a;

        public ViewOnClickListenerC13019a(final ClassManageStudent val$student) {
            this.f44743a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherClassManageAdapter.this.f44742g != null) {
                TeacherClassManageAdapter.this.f44742g.mo48595c(this.f44743a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$b */
    public class ViewOnClickListenerC13020b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44745a;

        public ViewOnClickListenerC13020b(final ClassManageStudent val$student) {
            this.f44745a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherClassManageAdapter.this.f44742g != null) {
                TeacherClassManageAdapter.this.f44742g.mo48599g(this.f44745a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$c */
    public class ViewOnClickListenerC13021c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f44747a;

        public ViewOnClickListenerC13021c(final ClassManageStudent val$student) {
            this.f44747a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherClassManageAdapter.this.f44742g != null) {
                TeacherClassManageAdapter.this.f44742g.mo48594b(this.f44747a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$d */
    public class ViewOnClickListenerC13022d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C13027i f44749a;

        /* renamed from: b */
        public final /* synthetic */ ClassManageGroup f44750b;

        public ViewOnClickListenerC13022d(final C13027i val$groupHolder, final ClassManageGroup val$classManageGroup) {
            this.f44749a = val$groupHolder;
            this.f44750b = val$classManageGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f44749a.f44767h.m46525g(true);
            if (TeacherClassManageAdapter.this.f44742g != null) {
                TeacherClassManageAdapter.this.f44742g.mo48598f(this.f44750b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$e */
    public class ViewOnClickListenerC13023e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C13027i f44752a;

        /* renamed from: b */
        public final /* synthetic */ ClassManageGroup f44753b;

        public ViewOnClickListenerC13023e(final C13027i val$groupHolder, final ClassManageGroup val$classManageGroup) {
            this.f44752a = val$groupHolder;
            this.f44753b = val$classManageGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f44752a.f44767h.m46525g(true);
            if (TeacherClassManageAdapter.this.f44742g != null) {
                TeacherClassManageAdapter.this.f44742g.mo48600h(this.f44753b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$f */
    public class ViewOnClickListenerC13024f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C13027i f44755a;

        /* renamed from: b */
        public final /* synthetic */ ClassManageGroup f44756b;

        public ViewOnClickListenerC13024f(final C13027i val$groupHolder, final ClassManageGroup val$classManageGroup) {
            this.f44755a = val$groupHolder;
            this.f44756b = val$classManageGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f44755a.f44767h.m46525g(true);
            if (TeacherClassManageAdapter.this.f44742g != null) {
                TeacherClassManageAdapter.this.f44742g.mo48603k(this.f44756b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$g */
    public class ViewOnClickListenerC13025g implements View.OnClickListener {
        public ViewOnClickListenerC13025g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherClassManageAdapter.this.f44742g != null) {
                TeacherClassManageAdapter.this.f44742g.mo48597e();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$h */
    public class ViewOnClickListenerC13026h implements View.OnClickListener {
        public ViewOnClickListenerC13026h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TeacherClassManageAdapter.this.f44742g != null) {
                TeacherClassManageAdapter.this.f44742g.mo48602j();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$i */
    public class C13027i extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f44760a;

        /* renamed from: b */
        public TextView f44761b;

        /* renamed from: c */
        public TextView f44762c;

        /* renamed from: d */
        public TextView f44763d;

        /* renamed from: e */
        public TextView f44764e;

        /* renamed from: f */
        public View f44765f;

        /* renamed from: g */
        public View f44766g;

        /* renamed from: h */
        public SwipeLeftDeleteItem f44767h;

        public C13027i(View itemView) {
            super(itemView);
            this.f44761b = (TextView) itemView.findViewById(C8207R.id.tvEdit);
            this.f44762c = (TextView) itemView.findViewById(C8207R.id.tvDismiss);
            this.f44763d = (TextView) itemView.findViewById(C8207R.id.tvGroupName);
            this.f44764e = (TextView) itemView.findViewById(C8207R.id.tvStudentCount);
            this.f44765f = itemView.findViewById(C8207R.id.viewSp);
            this.f44766g = itemView.findViewById(C8207R.id.rlContainer);
            this.f44767h = (SwipeLeftDeleteItem) itemView.findViewById(C8207R.id.rootView);
            this.f44760a = itemView.findViewById(C8207R.id.ivDelteGroup);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$j */
    public interface InterfaceC13028j {
        /* renamed from: a */
        ClassManageInfo mo48593a();

        /* renamed from: b */
        void mo48594b(ClassManageStudent student);

        /* renamed from: c */
        void mo48595c(ClassManageStudent student);

        /* renamed from: d */
        UserFlower mo48596d(ClassManageStudent person);

        /* renamed from: e */
        void mo48597e();

        /* renamed from: f */
        void mo48598f(ClassManageGroup group);

        /* renamed from: g */
        void mo48599g(ClassManageStudent student);

        /* renamed from: h */
        void mo48600h(ClassManageGroup group);

        /* renamed from: i */
        CourseAuthority mo48601i();

        /* renamed from: j */
        void mo48602j();

        /* renamed from: k */
        void mo48603k(ClassManageGroup group);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$k */
    public class C13029k extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f44769a;

        /* renamed from: b */
        public TextView f44770b;

        /* renamed from: c */
        public TextView f44771c;

        public C13029k(View itemView) {
            super(itemView);
            this.f44769a = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f44770b = (TextView) itemView.findViewById(C8207R.id.tvRightTag);
            this.f44771c = (TextView) itemView.findViewById(C8207R.id.tvRightTag2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TeacherClassManageAdapter$l */
    public class C13030l extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f44773a;

        /* renamed from: b */
        public TextView f44774b;

        /* renamed from: c */
        public TextView f44775c;

        /* renamed from: d */
        public StatisUserDataView f44776d;

        /* renamed from: e */
        public TextView f44777e;

        /* renamed from: f */
        public View f44778f;

        /* renamed from: g */
        public View f44779g;

        /* renamed from: h */
        public CheckBox f44780h;

        /* renamed from: i */
        public TextView f44781i;

        /* renamed from: j */
        public TextView f44782j;

        public C13030l(View itemView) {
            super(itemView);
            this.f44773a = (RoundedImageView) itemView.findViewById(C8207R.id.ivLogo);
            this.f44774b = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f44775c = (TextView) itemView.findViewById(C8207R.id.tvNum);
            this.f44777e = (TextView) itemView.findViewById(C8207R.id.tvIntegralNum);
            this.f44778f = itemView.findViewById(C8207R.id.view_deliver);
            this.f44779g = itemView.findViewById(C8207R.id.rlContainer);
            this.f44780h = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f44776d = (StatisUserDataView) itemView.findViewById(C8207R.id.flower);
            this.f44781i = (TextView) itemView.findViewById(C8207R.id.tv_tag);
            this.f44782j = (TextView) itemView.findViewById(C8207R.id.tv_tag_1);
        }
    }

    /* renamed from: v */
    private void m50250v(TextView tv2, int id2) throws Resources.NotFoundException {
        if (id2 == 0) {
            tv2.setCompoundDrawables(null, null, null, null);
            return;
        }
        Drawable drawable = this.f44736a.getResources().getDrawable(id2);
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        tv2.setCompoundDrawables(null, null, drawable, null);
    }

    /* renamed from: q */
    private void m50247q(RecyclerView.ViewHolder holder, ClassManageGroup classManageGroup) {
        ClassManageInfo classManageInfoMo48593a;
        if (holder == null || !(holder instanceof C13027i) || classManageGroup == null) {
            return;
        }
        C13027i c13027i = (C13027i) holder;
        c13027i.f44760a.setVisibility(8);
        c13027i.f44763d.setText(classManageGroup.getGroupName());
        c13027i.f44764e.setText(classManageGroup.getGroupStudentCount() + "");
        c13027i.f44767h.setCanSlide(true);
        if (classManageGroup.getGroupId() == 0) {
            c13027i.f44767h.setCanSlide(false);
        }
        InterfaceC13028j interfaceC13028j = this.f44742g;
        if (interfaceC13028j != null && (classManageInfoMo48593a = interfaceC13028j.mo48593a()) != null && classManageInfoMo48593a.getGroupPower() == 0) {
            c13027i.f44767h.setCanSlide(false);
        }
        c13027i.f44766g.setOnClickListener(new ViewOnClickListenerC13022d(c13027i, classManageGroup));
        c13027i.f44761b.setOnClickListener(new ViewOnClickListenerC13023e(c13027i, classManageGroup));
        c13027i.f44762c.setOnClickListener(new ViewOnClickListenerC13024f(c13027i, classManageGroup));
    }

    /* renamed from: t */
    private void m50248t(RecyclerView.ViewHolder holder, String text, String rightTag) {
        if (holder != null && (holder instanceof C13029k)) {
            C13029k c13029k = (C13029k) holder;
            c13029k.f44769a.setText(text);
            InterfaceC13028j interfaceC13028j = this.f44742g;
            ClassManageInfo classManageInfoMo48593a = interfaceC13028j != null ? interfaceC13028j.mo48593a() : null;
            if (C26117w.m106867s(rightTag)) {
                c13029k.f44770b.setVisibility(8);
            } else {
                c13029k.f44770b.setVisibility(0);
                c13029k.f44770b.setText(rightTag);
            }
            if (classManageInfoMo48593a == null || classManageInfoMo48593a.getStudentCount() >= 500) {
                c13029k.f44770b.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            } else {
                c13029k.f44770b.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_class_student_sort, 0, 0, 0);
                c13029k.f44770b.setOnClickListener(new ViewOnClickListenerC13025g());
            }
        }
        C13029k c13029k2 = (C13029k) holder;
        c13029k2.f44771c.setVisibility(8);
        if (this.f44742g.mo48601i() == null || this.f44742g.mo48601i().getClazzManage() != 1) {
            return;
        }
        c13029k2.f44771c.setVisibility(0);
        c13029k2.f44771c.setOnClickListener(new ViewOnClickListenerC13026h());
    }

    /* renamed from: u */
    private void m50249u(RecyclerView.ViewHolder holder, ClassManageStudent student) throws Resources.NotFoundException {
        if (holder == null || !(holder instanceof C13030l) || student == null) {
            return;
        }
        C13030l c13030l = (C13030l) holder;
        C26119y.m106940p(this.f44736a, student.getImg(), c13030l.f44773a);
        c13030l.f44774b.setText(student.getName());
        String loginName = student.getLoginName();
        if (C26117w.m106867s(loginName)) {
            c13030l.f44775c.setVisibility(8);
        } else {
            c13030l.f44775c.setText(loginName);
            c13030l.f44775c.setVisibility(0);
        }
        if (student.getRole() == 3) {
            c13030l.f44781i.setVisibility(0);
        } else {
            c13030l.f44781i.setVisibility(8);
        }
        ClassManageGroup classManageGroup = this.f44741f;
        if (classManageGroup == null || classManageGroup.getGroupId() <= 0 || !student.isGroupLeader()) {
            c13030l.f44782j.setVisibility(8);
        } else {
            c13030l.f44782j.setVisibility(0);
        }
        c13030l.f44777e.setText(student.getIntegral() + "分");
        c13030l.f44777e.setTextColor(Color.parseColor("#999999"));
        c13030l.f44777e.setVisibility(0);
        m50250v(c13030l.f44777e, 0);
        c13030l.f44777e.setOnClickListener(null);
        InterfaceC13028j interfaceC13028j = this.f44742g;
        if (interfaceC13028j != null) {
            interfaceC13028j.mo48593a();
            m50250v(c13030l.f44777e, C8207R.drawable.blue_ic_down);
            c13030l.f44777e.setTextColor(Color.parseColor(WheelView.f45509w));
            c13030l.f44777e.setOnClickListener(new ViewOnClickListenerC13019a(student));
        }
        c13030l.f44779g.setOnClickListener(new ViewOnClickListenerC13020b(student));
        c13030l.f44773a.setOnClickListener(new ViewOnClickListenerC13021c(student));
        c13030l.f44780h.setVisibility(8);
        c13030l.f44780h.setOnCheckedChangeListener(null);
    }

    public Object getItem(int position) {
        if (position < this.f44738c.size()) {
            return this.f44738c.get(position);
        }
        if (this.f44739d.isEmpty()) {
            return null;
        }
        return this.f44739d.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f44738c.size() + this.f44739d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position < this.f44738c.size()) {
            return this.f44738c.get(position).getType() == 1 ? ITEM_TYPE.TYPE_GROUP_SAPAR.ordinal() : ITEM_TYPE.TYPE_GROUP.ordinal();
        }
        ClassManageStudent classManageStudent = this.f44739d.get(position - this.f44738c.size());
        if (classManageStudent.getType() == 1) {
            return ITEM_TYPE.TYPE_STUDENT_SAPAR.ordinal();
        }
        int i11 = this.f44740e;
        if (i11 == 0) {
            return ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_DELETE.ordinal();
        }
        if (i11 == 1) {
            return ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_MOVE.ordinal();
        }
        if (i11 == 2) {
            if (classManageStudent.getRole() == 3) {
                return ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_CANCEL_DELETE.ordinal();
            }
            if (classManageStudent.getRole() == 4) {
                return ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_SETTING_DELETE.ordinal();
            }
            if (classManageStudent.getRole() == 1) {
                return ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_DELETE.ordinal();
            }
        }
        return ITEM_TYPE.ITEM_TYPE_STUDENT_NO_SLIDE.ordinal();
    }

    /* renamed from: o */
    public final void m50251o(TextView tv2, String totalText, int num) {
        int iIndexOf = totalText.indexOf(num + "");
        SpannableString spannableString = new SpannableString(totalText);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0099ff")), iIndexOf, totalText.length(), 33);
        tv2.setText(spannableString);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return viewType == ITEM_TYPE.TYPE_GROUP.ordinal() ? new C13027i(this.f44737b.inflate(C8207R.layout.item_class_manage_group, (ViewGroup) null)) : (viewType == ITEM_TYPE.TYPE_GROUP_SAPAR.ordinal() || viewType == ITEM_TYPE.TYPE_STUDENT_SAPAR.ordinal()) ? new C13029k(this.f44737b.inflate(C8207R.layout.item_class_manager_group_sapar, (ViewGroup) null)) : new C13030l(this.f44737b.inflate(C8207R.layout.item_class_manage_student, (ViewGroup) null));
    }

    /* renamed from: p */
    public void m50252p(ClassManageGroup group) {
        this.f44741f = group;
    }

    /* renamed from: r */
    public void m50253r(int itemOptionType) {
        this.f44740e = itemOptionType;
    }

    /* renamed from: s */
    public void m50254s(InterfaceC13028j onTeacherClassManagerItemListener) {
        this.f44742g = onTeacherClassManagerItemListener;
    }

    public TeacherClassManageAdapter(Context context, List<ClassManageGroup> groupList, List<ClassManageStudent> studentList) {
        this.f44736a = context;
        this.f44737b = LayoutInflater.from(context);
        this.f44738c = groupList;
        this.f44739d = studentList;
        if (groupList == null) {
            this.f44738c = new ArrayList();
        }
        if (this.f44739d == null) {
            this.f44739d = new ArrayList();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        ClassManageInfo classManageInfoMo48593a;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (getItemViewType(position) == ITEM_TYPE.TYPE_GROUP_SAPAR.ordinal()) {
            m50248t(holder, this.f44736a.getString(C8207R.string.class_manager_class_group), "");
            return;
        }
        if (getItemViewType(position) == ITEM_TYPE.TYPE_GROUP.ordinal()) {
            m50247q(holder, this.f44738c.get(position));
            return;
        }
        if (getItemViewType(position) == ITEM_TYPE.TYPE_STUDENT_SAPAR.ordinal()) {
            InterfaceC13028j interfaceC13028j = this.f44742g;
            if (interfaceC13028j != null) {
                classManageInfoMo48593a = interfaceC13028j.mo48593a();
            } else {
                classManageInfoMo48593a = null;
            }
            if (classManageInfoMo48593a != null) {
                m50248t(holder, this.f44736a.getString(C8207R.string.class_manager_all_student) + "(" + classManageInfoMo48593a.getStudentCount() + ")", this.f44736a.getString(C8207R.string.class_manager_class_bonus));
                return;
            }
            m50248t(holder, this.f44736a.getString(C8207R.string.class_manager_all_student), this.f44736a.getString(C8207R.string.class_manager_class_bonus));
            return;
        }
        if (getItemViewType(position) != ITEM_TYPE.ITEM_TYPE_STUDENT_NO_SLIDE.ordinal() && getItemViewType(position) != ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_DELETE.ordinal() && getItemViewType(position) != ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_MOVE.ordinal() && getItemViewType(position) != ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_SETTING_DELETE.ordinal() && getItemViewType(position) != ITEM_TYPE.ITEM_TYPE_STUDENT_SLIDE_CANCEL_DELETE.ordinal()) {
            return;
        }
        m50249u(holder, this.f44739d.get(position - this.f44738c.size()));
    }
}
