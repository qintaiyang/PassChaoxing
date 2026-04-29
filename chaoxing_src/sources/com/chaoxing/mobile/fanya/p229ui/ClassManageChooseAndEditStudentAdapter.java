package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.p227ui.SwipeLeftDeleteItem;
import com.chaoxing.mobile.fanya.model.ClassManageGroup;
import com.chaoxing.mobile.fanya.model.ClassManageInfo;
import com.chaoxing.mobile.fanya.model.ClassManageStudent;
import com.chaoxing.mobile.fanya.view.WheelView;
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
public class ClassManageChooseAndEditStudentAdapter extends RecyclerView.Adapter {

    /* renamed from: g */
    public static final int f42584g = 0;

    /* renamed from: h */
    public static final int f42585h = 1;

    /* renamed from: i */
    public static final int f42586i = 2;

    /* renamed from: j */
    public static final int f42587j = 3;

    /* renamed from: a */
    public final LayoutInflater f42588a;

    /* renamed from: b */
    public List<ClassManageGroup> f42589b;

    /* renamed from: c */
    public List<ClassManageStudent> f42590c;

    /* renamed from: d */
    public Context f42591d;

    /* renamed from: e */
    public boolean f42592e = false;

    /* renamed from: f */
    public InterfaceC12391g f42593f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentAdapter$a */
    public class ViewOnClickListenerC12385a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f42594a;

        public ViewOnClickListenerC12385a(final ClassManageStudent val$student) {
            this.f42594a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ClassManageChooseAndEditStudentAdapter.this.f42593f != null) {
                ClassManageChooseAndEditStudentAdapter.this.f42593f.mo47721g(this.f42594a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentAdapter$b */
    public class ViewOnClickListenerC12386b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f42596a;

        public ViewOnClickListenerC12386b(final ClassManageStudent val$student) {
            this.f42596a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ClassManageChooseAndEditStudentAdapter.this.f42593f != null) {
                ClassManageChooseAndEditStudentAdapter.this.f42593f.mo47719b(this.f42596a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentAdapter$c */
    public class C12387c implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageStudent f42598a;

        public C12387c(final ClassManageStudent val$student) {
            this.f42598a = val$student;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ClassManageChooseAndEditStudentAdapter.this.f42593f.mo47722h(this.f42598a, isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentAdapter$d */
    public class ViewOnClickListenerC12388d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C12390f f42600a;

        /* renamed from: b */
        public final /* synthetic */ ClassManageGroup f42601b;

        public ViewOnClickListenerC12388d(final C12390f val$groupHolder, final ClassManageGroup val$classManageGroup) {
            this.f42600a = val$groupHolder;
            this.f42601b = val$classManageGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f42600a.f42612h.m46525g(true);
            if (ClassManageChooseAndEditStudentAdapter.this.f42593f != null) {
                ClassManageChooseAndEditStudentAdapter.this.f42593f.mo47720f(this.f42601b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentAdapter$e */
    public class ViewOnClickListenerC12389e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ClassManageGroup f42603a;

        public ViewOnClickListenerC12389e(final ClassManageGroup val$classManageGroup) {
            this.f42603a = val$classManageGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ClassManageChooseAndEditStudentAdapter.this.f42593f != null) {
                ClassManageChooseAndEditStudentAdapter.this.f42593f.mo47723i(this.f42603a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentAdapter$f */
    public class C12390f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public View f42605a;

        /* renamed from: b */
        public TextView f42606b;

        /* renamed from: c */
        public TextView f42607c;

        /* renamed from: d */
        public TextView f42608d;

        /* renamed from: e */
        public TextView f42609e;

        /* renamed from: f */
        public View f42610f;

        /* renamed from: g */
        public View f42611g;

        /* renamed from: h */
        public SwipeLeftDeleteItem f42612h;

        public C12390f(View itemView) {
            super(itemView);
            this.f42606b = (TextView) itemView.findViewById(C8207R.id.tvEdit);
            this.f42607c = (TextView) itemView.findViewById(C8207R.id.tvDismiss);
            this.f42608d = (TextView) itemView.findViewById(C8207R.id.tvGroupName);
            this.f42609e = (TextView) itemView.findViewById(C8207R.id.tvStudentCount);
            this.f42610f = itemView.findViewById(C8207R.id.viewSp);
            this.f42611g = itemView.findViewById(C8207R.id.rlContainer);
            this.f42612h = (SwipeLeftDeleteItem) itemView.findViewById(C8207R.id.rootView);
            this.f42605a = itemView.findViewById(C8207R.id.ivDelteGroup);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentAdapter$g */
    public interface InterfaceC12391g {
        /* renamed from: a */
        ClassManageInfo mo47718a();

        /* renamed from: b */
        void mo47719b(ClassManageStudent student);

        /* renamed from: f */
        void mo47720f(ClassManageGroup classManageGroup);

        /* renamed from: g */
        void mo47721g(ClassManageStudent student);

        /* renamed from: h */
        void mo47722h(ClassManageStudent student, boolean isSelect);

        /* renamed from: i */
        void mo47723i(ClassManageGroup group);

        /* renamed from: j */
        boolean mo47724j(ClassManageStudent student);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentAdapter$h */
    public class C12392h extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f42614a;

        /* renamed from: b */
        public TextView f42615b;

        public C12392h(View itemView) {
            super(itemView);
            this.f42614a = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f42615b = (TextView) itemView.findViewById(C8207R.id.tvRightTag);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.ClassManageChooseAndEditStudentAdapter$i */
    public class C12393i extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f42617a;

        /* renamed from: b */
        public TextView f42618b;

        /* renamed from: c */
        public TextView f42619c;

        /* renamed from: d */
        public TextView f42620d;

        /* renamed from: e */
        public View f42621e;

        /* renamed from: f */
        public View f42622f;

        /* renamed from: g */
        public RelativeLayout f42623g;

        /* renamed from: h */
        public CheckBox f42624h;

        /* renamed from: i */
        public TextView f42625i;

        public C12393i(View itemView) {
            super(itemView);
            this.f42617a = (RoundedImageView) itemView.findViewById(C8207R.id.ivLogo);
            this.f42618b = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f42619c = (TextView) itemView.findViewById(C8207R.id.tvNum);
            this.f42620d = (TextView) itemView.findViewById(C8207R.id.tvIntegralNum);
            this.f42621e = itemView.findViewById(C8207R.id.view_deliver);
            this.f42622f = itemView.findViewById(C8207R.id.rlContainer);
            this.f42623g = (RelativeLayout) itemView.findViewById(C8207R.id.rootView);
            this.f42624h = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f42625i = (TextView) itemView.findViewById(C8207R.id.tv_tag);
        }
    }

    /* renamed from: u */
    private void m47952u(TextView tv2, int id2) throws Resources.NotFoundException {
        if (id2 == 0) {
            tv2.setCompoundDrawables(null, null, null, null);
            return;
        }
        Drawable drawable = this.f42591d.getResources().getDrawable(id2);
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        tv2.setCompoundDrawables(null, null, drawable, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 2 || viewType == 3) {
            return new C12392h(LayoutInflater.from(this.f42591d).inflate(C8207R.layout.item_class_manager_group_sapar, parent, false));
        }
        if (viewType == 0) {
            return new C12390f(LayoutInflater.from(this.f42591d).inflate(C8207R.layout.item_class_manage_group, parent, false));
        }
        if (viewType == 1) {
            return new C12393i(LayoutInflater.from(this.f42591d).inflate(C8207R.layout.item_class_manage_student, parent, false));
        }
        return null;
    }

    public Object getItem(int position) {
        return this.f42589b.size() > position ? this.f42589b.get(position) : this.f42590c.get(position - this.f42589b.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f42589b.size() + this.f42590c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.f42589b.size() > position ? this.f42589b.get(position).getType() == 1 ? 2 : 0 : this.f42590c.get(position - this.f42589b.size()).getType() == 1 ? 3 : 1;
    }

    /* renamed from: o */
    public boolean m47953o() {
        return this.f42592e;
    }

    /* renamed from: p */
    public final void m47954p(C12390f groupHolder, ClassManageGroup classManageGroup) {
        if (groupHolder == null || classManageGroup == null) {
            return;
        }
        groupHolder.f42605a.setVisibility(0);
        groupHolder.f42608d.setText(classManageGroup.getGroupName());
        groupHolder.f42609e.setVisibility(8);
        groupHolder.f42612h.setCanSlide(false);
        if (classManageGroup.getGroupId() == 0) {
            groupHolder.f42612h.setCanSlide(false);
        }
        groupHolder.f42611g.setOnClickListener(new ViewOnClickListenerC12388d(groupHolder, classManageGroup));
        groupHolder.f42605a.setOnClickListener(new ViewOnClickListenerC12389e(classManageGroup));
    }

    /* renamed from: q */
    public void m47955q(InterfaceC12391g onClassMangeStudentEditListener) {
        this.f42593f = onClassMangeStudentEditListener;
    }

    /* renamed from: r */
    public final void m47956r(C12392h holder, String text) {
        holder.f42615b.setVisibility(8);
        holder.f42614a.setText(text);
    }

    /* renamed from: s */
    public void m47957s(boolean showScore) {
        this.f42592e = showScore;
    }

    /* renamed from: t */
    public final void m47958t(C12393i studentHolder, ClassManageStudent student) throws Resources.NotFoundException {
        if (studentHolder == null || student == null) {
            return;
        }
        C26119y.m106940p(this.f42591d, student.getImg(), studentHolder.f42617a);
        studentHolder.f42618b.setText(student.getName());
        if (C26117w.m106867s(student.getLoginName())) {
            studentHolder.f42619c.setVisibility(8);
        } else {
            studentHolder.f42619c.setText(student.getLoginName());
            studentHolder.f42619c.setVisibility(0);
        }
        studentHolder.f42620d.setVisibility(8);
        if (this.f42592e) {
            studentHolder.f42620d.setText(student.getIntegral() + "分");
            studentHolder.f42620d.setTextColor(Color.parseColor("#999999"));
            studentHolder.f42620d.setVisibility(0);
            m47952u(studentHolder.f42620d, 0);
            studentHolder.f42620d.setOnClickListener(null);
            studentHolder.f42620d.setTextColor(Color.parseColor(WheelView.f45509w));
        }
        studentHolder.f42622f.setOnClickListener(new ViewOnClickListenerC12385a(student));
        if (student.getRole() == 3) {
            studentHolder.f42625i.setVisibility(0);
        } else {
            studentHolder.f42625i.setVisibility(8);
        }
        studentHolder.f42617a.setOnClickListener(new ViewOnClickListenerC12386b(student));
        studentHolder.f42624h.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        studentHolder.f42624h.setChecked(this.f42593f.mo47724j(student));
        studentHolder.f42624h.setOnCheckedChangeListener(new C12387c(student));
    }

    public ClassManageChooseAndEditStudentAdapter(Context context, List<ClassManageGroup> groupList, List<ClassManageStudent> studentList) {
        this.f42589b = groupList;
        this.f42590c = studentList;
        this.f42591d = context;
        this.f42588a = LayoutInflater.from(context);
        if (this.f42589b == null) {
            this.f42589b = new ArrayList();
        }
        if (this.f42590c == null) {
            this.f42590c = new ArrayList();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        ClassManageInfo classManageInfoMo47718a;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        int itemViewType = getItemViewType(position);
        if (holder instanceof C12392h) {
            if (itemViewType == 2) {
                m47956r((C12392h) holder, this.f42591d.getString(C8207R.string.class_manager_class_group));
                return;
            }
            if (itemViewType == 3) {
                InterfaceC12391g interfaceC12391g = this.f42593f;
                if (interfaceC12391g != null) {
                    classManageInfoMo47718a = interfaceC12391g.mo47718a();
                } else {
                    classManageInfoMo47718a = null;
                }
                if (classManageInfoMo47718a != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.f42591d.getString(C8207R.string.class_manager_no_group_student));
                    sb2.append("(");
                    sb2.append(this.f42590c.size() - 1);
                    sb2.append(")");
                    m47956r((C12392h) holder, sb2.toString());
                    return;
                }
                m47956r((C12392h) holder, this.f42591d.getString(C8207R.string.class_manager_no_group_student));
                return;
            }
            return;
        }
        if (holder instanceof C12390f) {
            m47954p((C12390f) holder, this.f42589b.get(position));
        } else if (holder instanceof C12393i) {
            m47958t((C12393i) holder, this.f42590c.get(position - this.f42589b.size()));
        }
    }
}
