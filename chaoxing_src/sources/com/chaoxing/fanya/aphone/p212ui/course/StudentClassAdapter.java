package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.fanya.common.model.StudentClassMember;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentClassAdapter extends BaseArrayRecyclerViewAdapter {

    /* renamed from: k */
    public static final int f22569k = 1;

    /* renamed from: l */
    public static final int f22570l = 2;

    /* renamed from: m */
    public static final int f22571m = 3;

    /* renamed from: n */
    public static final int f22572n = 4;

    /* renamed from: o */
    public static final int f22573o = 5;

    /* renamed from: p */
    public static final int f22574p = 6;

    /* renamed from: q */
    public static final int f22575q = 500;

    /* renamed from: f */
    public Context f22576f;

    /* renamed from: g */
    public List<StudentClassMember> f22577g;

    /* renamed from: h */
    public List<StudentClassMember> f22578h;

    /* renamed from: i */
    public List<StudentClassMember> f22579i;

    /* renamed from: j */
    public InterfaceC7125f f22580j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassAdapter$a */
    public class ViewOnClickListenerC7120a implements View.OnClickListener {
        public ViewOnClickListenerC7120a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (StudentClassAdapter.this.f22580j != null) {
                StudentClassAdapter.this.f22580j.mo26347a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassAdapter$b */
    public class ViewOnClickListenerC7121b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ StudentClassMember f22582a;

        public ViewOnClickListenerC7121b(final StudentClassMember val$teacher) {
            this.f22582a = val$teacher;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (StudentClassAdapter.this.f22580j != null) {
                StudentClassAdapter.this.f22580j.mo26351e(this.f22582a, 0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassAdapter$c */
    public class ViewOnClickListenerC7122c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ StudentClassMember f22584a;

        public ViewOnClickListenerC7122c(final StudentClassMember val$student) {
            this.f22584a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (StudentClassAdapter.this.f22580j != null) {
                StudentClassAdapter.this.f22580j.mo26351e(this.f22584a, 1);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassAdapter$d */
    public class ViewOnClickListenerC7123d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ StudentClassMember f22586a;

        public ViewOnClickListenerC7123d(final StudentClassMember val$student) {
            this.f22586a = val$student;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (StudentClassAdapter.this.f22580j != null) {
                StudentClassAdapter.this.f22580j.mo26348b(this.f22586a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassAdapter$e */
    public class C7124e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public RoundedImageView f22588a;

        /* renamed from: b */
        public TextView f22589b;

        /* renamed from: c */
        public StatisUserDataView f22590c;

        /* renamed from: d */
        public TextView f22591d;

        /* renamed from: e */
        public TextView f22592e;

        public C7124e(View itemView) {
            super(itemView);
            this.f22588a = (RoundedImageView) itemView.findViewById(C8207R.id.ivLogo);
            this.f22589b = (TextView) itemView.findViewById(C8207R.id.tvName);
            this.f22590c = (StatisUserDataView) itemView.findViewById(C8207R.id.flower);
            this.f22591d = (TextView) itemView.findViewById(C8207R.id.tvContent);
            this.f22592e = (TextView) itemView.findViewById(C8207R.id.tvScore);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassAdapter$f */
    public interface InterfaceC7125f {
        /* renamed from: a */
        void mo26347a();

        /* renamed from: b */
        void mo26348b(StudentClassMember student);

        /* renamed from: c */
        int mo26349c();

        /* renamed from: d */
        UserFlower mo26350d(StudentClassMember member);

        /* renamed from: e */
        void mo26351e(StudentClassMember member, int type);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.StudentClassAdapter$g */
    public class C7126g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f22594a;

        /* renamed from: b */
        public TextView f22595b;

        public C7126g(View itemView) {
            super(itemView);
            this.f22594a = (TextView) itemView.findViewById(C8207R.id.tvTag);
            this.f22595b = (TextView) itemView.findViewById(C8207R.id.tvSort);
        }
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    @NonNull
    /* renamed from: y */
    public RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType) {
        if (viewType == 1 || viewType == 3 || viewType == 5) {
            return new C7126g(LayoutInflater.from(this.f22576f).inflate(C8207R.layout.item_tag_rv_student_class, parent, false));
        }
        if (viewType == 2 || viewType == 6) {
            return new C7124e(LayoutInflater.from(this.f22576f).inflate(C8207R.layout.item_rv_student_class, parent, false));
        }
        return null;
    }

    /* renamed from: B */
    public Object m26333B(int position) {
        if (position < this.f22577g.size()) {
            return this.f22577g.get(position);
        }
        if (position < this.f22577g.size() + this.f22578h.size()) {
            return this.f22578h.get(position - this.f22577g.size());
        }
        if (position < this.f22577g.size() + this.f22578h.size() + this.f22579i.size()) {
            return this.f22579i.get((position - this.f22577g.size()) - this.f22578h.size());
        }
        return null;
    }

    /* renamed from: E */
    public final void m26336E(C7124e holderView, StudentClassMember teacher) {
        C26119y.m106940p(this.f22576f, teacher.getImg(), holderView.f22588a);
        holderView.f22589b.setText(teacher.getName());
        holderView.f22591d.setVisibility(8);
        holderView.f22592e.setVisibility(8);
        holderView.f22590c.setVisibility(8);
        holderView.itemView.setOnClickListener(null);
        holderView.f22588a.setOnClickListener(new ViewOnClickListenerC7121b(teacher));
    }

    /* renamed from: F */
    public void m26337F(InterfaceC7125f optionLisenter) {
        this.f22580j = optionLisenter;
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: r */
    public int mo26338r() {
        List<StudentClassMember> list = this.f22577g;
        int size = list == null ? 0 : list.size();
        List<StudentClassMember> list2 = this.f22578h;
        int size2 = list2 == null ? 0 : list2.size();
        List<StudentClassMember> list3 = this.f22579i;
        return size + size2 + (list3 != null ? list3.size() : 0);
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: u */
    public int mo26339u(int position) {
        if (position < this.f22577g.size()) {
            return this.f22577g.get(position).getType() == 1 ? 1 : 2;
        }
        if (position < this.f22577g.size() + this.f22578h.size()) {
            return this.f22578h.get(position - this.f22577g.size()).getType() == 1 ? 3 : 2;
        }
        if (position < this.f22577g.size() + this.f22578h.size() + this.f22579i.size()) {
            return this.f22579i.get((position - this.f22577g.size()) - this.f22578h.size()).getType() == 1 ? 5 : 6;
        }
        return 0;
    }

    public StudentClassAdapter(Context context, List<StudentClassMember> teachers, List<StudentClassMember> assistents, List<StudentClassMember> students) {
        this.f22576f = context;
        this.f22577g = teachers;
        this.f22578h = assistents;
        this.f22579i = students;
    }

    /* renamed from: C */
    public final void m26334C(C7124e holderView, StudentClassMember student) {
        holderView.f22592e.setVisibility(8);
        holderView.f22591d.setVisibility(8);
        holderView.f22590c.setVisibility(8);
        C26119y.m106940p(this.f22576f, student.getImg(), holderView.f22588a);
        holderView.f22589b.setText(student.getName());
        holderView.f22591d.setText("");
        String loginName = student.getLoginName();
        if (!C26117w.m106865q(loginName)) {
            holderView.f22591d.setText(loginName);
        } else {
            holderView.f22591d.setVisibility(8);
        }
        holderView.f22592e.setText(student.getIntegral() + "分");
        holderView.f22588a.setOnClickListener(new ViewOnClickListenerC7122c(student));
        holderView.itemView.setOnClickListener(new ViewOnClickListenerC7123d(student));
    }

    /* renamed from: D */
    public final void m26335D(C7126g holderView, String tagText, int count, boolean isSort) {
        holderView.f22594a.setText(tagText + "(" + count + "人)");
        holderView.f22595b.setVisibility(8);
        if (isSort && count < 500) {
            holderView.f22595b.setOnClickListener(new ViewOnClickListenerC7120a());
        }
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: x */
    public void mo26340x(@NonNull RecyclerView.ViewHolder holder, int position) {
        int iMo26339u = mo26339u(position);
        int iMo26349c = 0;
        if (iMo26339u == 1) {
            m26335D((C7126g) holder, this.f22576f.getString(C8207R.string.team_teacher), this.f22577g.size() - 1, false);
            return;
        }
        if (iMo26339u == 2) {
            m26336E((C7124e) holder, (StudentClassMember) m26333B(position));
            return;
        }
        if (iMo26339u == 3) {
            m26335D((C7126g) holder, this.f22576f.getString(C8207R.string.team_assistant), this.f22578h.size() - 1, false);
            return;
        }
        if (iMo26339u == 4) {
            m26336E((C7124e) holder, (StudentClassMember) m26333B(position));
            return;
        }
        if (iMo26339u == 5) {
            C7126g c7126g = (C7126g) holder;
            InterfaceC7125f interfaceC7125f = this.f22580j;
            if (interfaceC7125f != null) {
                iMo26349c = interfaceC7125f.mo26349c();
            }
            m26335D(c7126g, this.f22576f.getString(C8207R.string.student), iMo26349c, true);
            return;
        }
        if (iMo26339u == 6) {
            m26334C((C7124e) holder, (StudentClassMember) m26333B(position));
        }
    }
}
