package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseSync;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseManageFooter extends LinearLayout {

    /* renamed from: A */
    public View f22315A;

    /* renamed from: B */
    public View f22316B;

    /* renamed from: a */
    public Course f22317a;

    /* renamed from: b */
    public CourseAuthority f22318b;

    /* renamed from: c */
    public Account f22319c;

    /* renamed from: d */
    public View f22320d;

    /* renamed from: e */
    public View f22321e;

    /* renamed from: f */
    public View f22322f;

    /* renamed from: g */
    public View f22323g;

    /* renamed from: h */
    public View f22324h;

    /* renamed from: i */
    public View f22325i;

    /* renamed from: j */
    public TextView f22326j;

    /* renamed from: k */
    public TextView f22327k;

    /* renamed from: l */
    public TextView f22328l;

    /* renamed from: m */
    public View f22329m;

    /* renamed from: n */
    public TextView f22330n;

    /* renamed from: o */
    public InterfaceC7327k f22331o;

    /* renamed from: p */
    public View f22332p;

    /* renamed from: q */
    public SwitchButton f22333q;

    /* renamed from: r */
    public TextView f22334r;

    /* renamed from: s */
    public TextView f22335s;

    /* renamed from: t */
    public TextView f22336t;

    /* renamed from: u */
    public View f22337u;

    /* renamed from: v */
    public View f22338v;

    /* renamed from: w */
    public View f22339w;

    /* renamed from: x */
    public View f22340x;

    /* renamed from: y */
    public SwitchButton f22341y;

    /* renamed from: z */
    public SwitchButton f22342z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$a */
    public class ViewOnClickListenerC7047a implements View.OnClickListener {
        public ViewOnClickListenerC7047a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageFooter.this.f22331o != null) {
                CourseManageFooter.this.f22331o.mo27239i();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$b */
    public class C7048b implements CompoundButton.OnCheckedChangeListener {
        public C7048b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseManageFooter.this.f22331o.mo27235e(buttonView, isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$c */
    public class C7049c implements CompoundButton.OnCheckedChangeListener {
        public C7049c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseManageFooter.this.f22331o.mo27233c(buttonView, isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$d */
    public class C7050d implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ CourseSync f22346a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$d$a */
        public class a implements CompoundButton.OnCheckedChangeListener {
            public a() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                CourseManageFooter.this.f22331o.mo27237g(buttonView, isChecked);
            }
        }

        public C7050d(final CourseSync val$courseSync) {
            this.f22346a = val$courseSync;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            if (this.f22346a.getStatus() == 1) {
                CourseManageFooter.this.f22342z.setChecked(true);
                CourseManageFooter.this.f22335s.setVisibility(0);
                CourseManageFooter.this.f22335s.setText(Html.fromHtml(CourseManageFooter.this.getResources().getString(C8207R.string.course_sync_tip1) + "<font color='#0099ff' size='13'>" + this.f22346a.getInviteCode() + "</font><br>教室观看：在教室电脑浏览器输入<font color='#0099ff' size='13'> x.chaoxing.com</font>，输入邀请码：<font color='#0099ff' size='13'>" + this.f22346a.getInviteCode() + "</font>"));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(CourseManageFooter.this.getResources().getString(C8207R.string.course_sync));
                sb2.append("：");
                sb2.append(this.f22346a.getInviteCode());
                String string = sb2.toString();
                String inviteCode = this.f22346a.getInviteCode();
                int iIndexOf = string.indexOf(inviteCode);
                int length = inviteCode.length() + iIndexOf;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf, length, 33);
                CourseManageFooter.this.f22334r.setText(spannableStringBuilder);
            } else {
                CourseManageFooter.this.f22334r.setText(CourseManageFooter.this.getResources().getString(C8207R.string.course_sync));
                CourseManageFooter.this.f22335s.setVisibility(8);
            }
            CourseManageFooter.this.f22342z.setOnCheckedChangeListener(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$e */
    public class ViewOnClickListenerC7051e implements View.OnClickListener {
        public ViewOnClickListenerC7051e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageFooter.this.f22331o != null) {
                CourseManageFooter.this.f22331o.mo27238h();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$f */
    public class ViewOnClickListenerC7052f implements View.OnClickListener {
        public ViewOnClickListenerC7052f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageFooter.this.f22331o != null) {
                CourseManageFooter.this.f22331o.mo27240j();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$g */
    public class ViewOnClickListenerC7053g implements View.OnClickListener {
        public ViewOnClickListenerC7053g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageFooter.this.f22331o != null) {
                CourseManageFooter.this.f22331o.mo27236f();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$h */
    public class ViewOnClickListenerC7054h implements View.OnClickListener {
        public ViewOnClickListenerC7054h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageFooter.this.f22331o != null) {
                CourseManageFooter.this.f22331o.mo27234d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$i */
    public class ViewOnClickListenerC7055i implements View.OnClickListener {
        public ViewOnClickListenerC7055i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageFooter.this.f22331o != null) {
                CourseManageFooter.this.f22331o.mo27241k();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$j */
    public class ViewOnLongClickListenerC7056j implements View.OnLongClickListener {
        public ViewOnLongClickListenerC7056j() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            CourseManageFooter.this.m26127o();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$k */
    public class ViewOnClickListenerC7057k implements View.OnClickListener {
        public ViewOnClickListenerC7057k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageFooter.this.f22331o != null) {
                CourseManageFooter.this.f22331o.mo27232b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$l */
    public class ViewOnClickListenerC7058l implements View.OnClickListener {
        public ViewOnClickListenerC7058l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageFooter.this.f22331o != null) {
                CourseManageFooter.this.f22331o.mo27242l();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseManageFooter$m */
    public class ViewOnClickListenerC7059m implements View.OnClickListener {
        public ViewOnClickListenerC7059m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseManageFooter.this.f22331o != null) {
                CourseManageFooter.this.f22331o.mo27231a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public CourseManageFooter(Context context) {
        this(context, null);
    }

    public CourseManageFooter(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private void setSyncCode(CourseSync courseSync) {
        this.f22342z.setOnCheckedChangeListener(null);
        C33968n.m137221b(new C7050d(courseSync));
    }

    /* renamed from: A */
    public void m26115A() {
        CourseSetting courseSetting;
        CourseSetting.Setting setting;
        Course course = this.f22317a;
        if (course == null || (courseSetting = course.coursesetting) == null) {
            this.f22333q.setChecked(false);
        } else if (courseSetting.getData() != null && !this.f22317a.coursesetting.getData().isEmpty() && (setting = this.f22317a.coursesetting.getData().get(0)) != null) {
            if (setting.getHiddencoursecover() == 1) {
                this.f22333q.setChecked(false);
            } else {
                this.f22333q.setChecked(true);
            }
        }
        this.f22333q.setOnCheckedChangeListener(new C7048b());
    }

    /* renamed from: B */
    public void m26116B(int status) {
        this.f22341y.setChecked(status == 1);
        this.f22341y.setOnCheckedChangeListener(new C7049c());
    }

    /* renamed from: f */
    public void m26118f() {
        View view = this.f22320d;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: g */
    public void m26119g() {
        View view = this.f22323g;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: h */
    public void m26120h() {
        View view = this.f22329m;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: i */
    public void m26121i() {
        this.f22315A.setVisibility(8);
        this.f22316B.setVisibility(8);
    }

    /* renamed from: j */
    public void m26122j() {
        View view = this.f22321e;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: k */
    public void m26123k() {
        View view = this.f22324h;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: l */
    public void m26124l() {
        View view = this.f22322f;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: m */
    public void m26125m() {
        TextView textView = this.f22327k;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: o */
    public final void m26127o() {
        C26117w.m106850b(getContext(), this.f22335s.getText().toString());
        C6518a.m23606k(getContext(), "复制成功").m23623s();
    }

    /* renamed from: p */
    public void m26128p() {
        View view = this.f22323g;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: q */
    public void m26129q() {
        View view = this.f22329m;
        if (view != null) {
            CourseAuthority courseAuthority = this.f22318b;
            if (courseAuthority == null) {
                view.setVisibility(0);
            } else if (courseAuthority == null || courseAuthority.getCourseset() != 1) {
                this.f22329m.setVisibility(8);
            } else {
                this.f22329m.setVisibility(0);
            }
        }
    }

    /* renamed from: r */
    public void m26130r() {
        TextView textView = this.f22330n;
        if (textView != null) {
            Course course = this.f22317a;
            if (course == null || course.role != 1) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
    }

    /* renamed from: s */
    public void m26131s() {
        this.f22315A.setVisibility(0);
        this.f22316B.setVisibility(0);
    }

    public void setCourse(Course course) {
        this.f22317a = course;
        if (this.f22337u != null) {
            ArrayList<Clazz> arrayList = course.clazzList;
            if (arrayList == null || arrayList.isEmpty()) {
                this.f22337u.setVisibility(8);
            } else {
                int i11 = course.role;
                if (i11 == 1 || i11 == 2) {
                    this.f22337u.setVisibility(0);
                    this.f22326j.setText("");
                } else {
                    this.f22337u.setVisibility(8);
                }
            }
        }
        m26134v();
        m26130r();
        m26132t();
    }

    public void setCourseAuthority(CourseAuthority courseAuthority) {
        this.f22318b = courseAuthority;
        m26133u();
    }

    public void setOnClickListener(InterfaceC7327k onClickListener) {
        this.f22331o = onClickListener;
    }

    public void setTvPublish(int activityTranMode) {
        TextView textView = this.f22328l;
        if (textView != null) {
            if (activityTranMode == 1) {
                textView.setText(getContext().getResources().getString(C8207R.string.course_task_publish_to_student));
            } else if (activityTranMode == 2) {
                textView.setText(getContext().getResources().getString(C8207R.string.course_task_publish_qr_code));
            }
        }
    }

    public void setUser(Account user) {
        this.f22319c = user;
    }

    /* renamed from: t */
    public final void m26132t() {
        Course course = this.f22317a;
        if (course.role != 1 || course.app == 2) {
            this.f22339w.setVisibility(8);
        } else {
            this.f22339w.setVisibility(0);
        }
    }

    /* renamed from: u */
    public final void m26133u() {
        CourseAuthority courseAuthority = this.f22318b;
        if (courseAuthority == null) {
            this.f22322f.setVisibility(8);
            this.f22340x.setVisibility(0);
        } else if (courseAuthority.getCourseset() == 1) {
            this.f22322f.setVisibility(8);
            this.f22340x.setVisibility(0);
        } else {
            this.f22322f.setVisibility(8);
            this.f22340x.setVisibility(8);
        }
    }

    /* renamed from: v */
    public final void m26134v() {
        ArrayList<Clazz> arrayList;
        Course course = this.f22317a;
        if (course == null || (arrayList = course.clazzList) == null) {
            this.f22338v.setVisibility(8);
        } else if (arrayList.size() > 1) {
            this.f22338v.setVisibility(0);
        } else {
            this.f22338v.setVisibility(8);
        }
    }

    /* renamed from: w */
    public void m26135w() {
        View view = this.f22321e;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: x */
    public void m26136x() {
        View view = this.f22324h;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: y */
    public void m26137y() {
        View view = this.f22322f;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: z */
    public void m26138z() {
        TextView textView = this.f22327k;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public CourseManageFooter(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m26126n();
    }

    /* renamed from: C */
    public void m26117C(CourseSync courseSync) {
        setSyncCode(courseSync);
    }

    /* renamed from: n */
    public final void m26126n() {
        this.f22320d = View.inflate(getContext(), C8207R.layout.course_manage_footer, this);
        this.f22321e = findViewById(C8207R.id.rl_chapter_switch);
        this.f22322f = findViewById(C8207R.id.rl_task_publish);
        this.f22328l = (TextView) findViewById(C8207R.id.tv_publish);
        this.f22329m = findViewById(C8207R.id.rl_clone);
        this.f22330n = (TextView) findViewById(C8207R.id.tv_delete);
        this.f22334r = (TextView) findViewById(C8207R.id.tv_sync);
        this.f22335s = (TextView) findViewById(C8207R.id.tv_sync_tips1);
        this.f22336t = (TextView) findViewById(C8207R.id.task_sync_to_clazz);
        this.f22341y = (SwitchButton) findViewById(C8207R.id.task_sync_switch_button);
        this.f22338v = findViewById(C8207R.id.rl_course_task_sync);
        this.f22335s.setVisibility(8);
        this.f22337u = findViewById(C8207R.id.ll_course_weight);
        this.f22323g = findViewById(C8207R.id.ll_clazz_mange);
        this.f22326j = (TextView) findViewById(C8207R.id.tv_clazz_num);
        this.f22327k = (TextView) findViewById(C8207R.id.tv_team_manage);
        this.f22324h = findViewById(C8207R.id.rl_sync);
        View viewFindViewById = findViewById(C8207R.id.ll_sync_class_room);
        this.f22325i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f22339w = findViewById(C8207R.id.rl_restart);
        this.f22340x = findViewById(C8207R.id.ll_course_set);
        this.f22315A = findViewById(C8207R.id.rl_import_course);
        this.f22316B = findViewById(C8207R.id.rl_export_course);
        this.f22315A.setOnClickListener(new ViewOnClickListenerC7051e());
        this.f22316B.setOnClickListener(new ViewOnClickListenerC7052f());
        this.f22323g.setOnClickListener(new ViewOnClickListenerC7053g());
        this.f22327k.setOnClickListener(new ViewOnClickListenerC7054h());
        this.f22337u.setOnClickListener(new ViewOnClickListenerC7055i());
        this.f22335s.setOnLongClickListener(new ViewOnLongClickListenerC7056j());
        this.f22342z = (SwitchButton) findViewById(C8207R.id.sync_switch_button);
        this.f22322f.setOnClickListener(new ViewOnClickListenerC7057k());
        this.f22329m.setOnClickListener(new ViewOnClickListenerC7058l());
        this.f22330n.setOnClickListener(new ViewOnClickListenerC7059m());
        this.f22339w.setOnClickListener(new ViewOnClickListenerC7047a());
        this.f22332p = findViewById(C8207R.id.rl_course_logo_switch);
        this.f22333q = (SwitchButton) findViewById(C8207R.id.logo_switch_button);
        m26122j();
    }

    public void setClazz(int size) {
    }
}
