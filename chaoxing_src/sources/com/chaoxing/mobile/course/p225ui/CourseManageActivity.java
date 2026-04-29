package com.chaoxing.mobile.course.p225ui;

import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.p212ui.course.CourseArgs;
import com.chaoxing.fanya.aphone.p212ui.course.TeacherCourseDataActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.bean.CourseCloneJson;
import com.chaoxing.mobile.course.viewmodel.CourseManageViewModel;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.TeacherCourseManageResponse;
import com.chaoxing.mobile.fanya.p229ui.CourseClazzListActivity;
import com.chaoxing.mobile.fanya.p229ui.CourseTeacherListActivity;
import com.chaoxing.mobile.fanya.p229ui.CourseWeightActivity;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.bean.CourseUnitDataList;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.webkit.WebLink;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.kyleduo.switchbutton.SwitchButton;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import cu.C32300a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import jm.C35163c;
import ml.C37768e;
import p011aa.C0117a;
import p540e9.C32778a;
import p684jg.C35143b;
import p746lm.C37477c;
import p983ub.C40492a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseManageActivity extends BaseActivity {

    /* renamed from: S */
    public static final int f40078S = 26928;

    /* renamed from: T */
    public static final int f40079T = 26929;

    /* renamed from: U */
    public static final int f40080U = 26930;

    /* renamed from: A */
    public TextView f40081A;

    /* renamed from: B */
    public TextView f40082B;

    /* renamed from: C */
    public TextView f40083C;

    /* renamed from: M */
    public CourseUnitDataList.CourseUnit f40093M;

    /* renamed from: a */
    public Course f40099a;

    /* renamed from: b */
    public CourseCloneJson f40100b;

    /* renamed from: c */
    public CourseAuthority f40101c;

    /* renamed from: d */
    public CourseManageViewModel f40102d;

    /* renamed from: e */
    public CToolbar f40103e;

    /* renamed from: f */
    public View f40104f;

    /* renamed from: g */
    public RoundedImageView f40105g;

    /* renamed from: h */
    public TextView f40106h;

    /* renamed from: i */
    public View f40107i;

    /* renamed from: j */
    public View f40108j;

    /* renamed from: k */
    public View f40109k;

    /* renamed from: l */
    public View f40110l;

    /* renamed from: m */
    public View f40111m;

    /* renamed from: n */
    public View f40112n;

    /* renamed from: o */
    public View f40113o;

    /* renamed from: p */
    public SwitchButton f40114p;

    /* renamed from: q */
    public View f40115q;

    /* renamed from: r */
    public SwitchButton f40116r;

    /* renamed from: s */
    public View f40117s;

    /* renamed from: t */
    public TextView f40118t;

    /* renamed from: u */
    public View f40119u;

    /* renamed from: v */
    public View f40120v;

    /* renamed from: w */
    public View f40121w;

    /* renamed from: x */
    public View f40122x;

    /* renamed from: y */
    public View f40123y;

    /* renamed from: z */
    public View f40124z;

    /* renamed from: D */
    public Observer<? super ResponseData2> f40084D = new C11687l();

    /* renamed from: E */
    public Observer<? super ResponseData2<CourseUnitDataList>> f40085E = new C11688m();

    /* renamed from: F */
    public Observer<Result> f40086F = new C11689n();

    /* renamed from: G */
    public Observer<TeacherCourseManageResponse> f40087G = new C11690o();

    /* renamed from: H */
    public Observer<Result> f40088H = new C11691p();

    /* renamed from: I */
    public Observer<Result> f40089I = new C11692q();

    /* renamed from: J */
    public Observer<Result> f40090J = new C11693r();

    /* renamed from: K */
    public int f40091K = -1;

    /* renamed from: L */
    public Observer<Result> f40092L = new C11677b();

    /* renamed from: N */
    public Observer<CourseAuthority> f40094N = new C11678c();

    /* renamed from: O */
    public Observer f40095O = new C11679d();

    /* renamed from: P */
    public CToolbar.InterfaceC8173c f40096P = new C11680e();

    /* renamed from: Q */
    public View.OnClickListener f40097Q = new ViewOnClickListenerC11681f();

    /* renamed from: R */
    public C40279a.h f40098R = new C11682g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$a */
    public class C11676a implements CompoundButton.OnCheckedChangeListener {
        public C11676a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseManageViewModel courseManageViewModel = CourseManageActivity.this.f40102d;
            CourseManageActivity courseManageActivity = CourseManageActivity.this;
            courseManageViewModel.m46001m(courseManageActivity, courseManageActivity.f40099a, isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$b */
    public class C11677b implements Observer<Result> {
        public C11677b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result != null) {
                if (result.getStatus() != 1) {
                    C6518a.m23606k(CourseManageActivity.this, result.getMessage()).m23623s();
                    return;
                }
                CourseManageActivity.this.f40091K = ((Integer) result.getData()).intValue();
                CourseManageActivity courseManageActivity = CourseManageActivity.this;
                courseManageActivity.m45127m6(courseManageActivity.f40091K);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$c */
    public class C11678c implements Observer<CourseAuthority> {
        public C11678c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            if (courseAuthority != null) {
                CourseManageActivity.this.f40101c = courseAuthority;
                CourseManageActivity.this.m45130p6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$d */
    public class C11679d implements Observer<Course> {
        public C11679d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                course.infocontent = CourseManageActivity.this.f40099a.infocontent;
                CourseManageActivity.this.f40099a = course;
                CourseManageActivity.this.m45126k6();
                CourseManageActivity.this.m45111F6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$e */
    public class C11680e implements CToolbar.InterfaceC8173c {
        public C11680e() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == CourseManageActivity.this.f40103e.getLeftAction()) {
                CourseManageActivity.this.onBackPressed();
            } else if (view == CourseManageActivity.this.f40103e.getRightAction()) {
                CourseManageActivity.this.m45093i6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$f */
    public class ViewOnClickListenerC11681f implements View.OnClickListener {
        public ViewOnClickListenerC11681f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == CourseManageActivity.this.f40104f) {
                C35163c.m139571B();
                CourseManageActivity.this.m45116W5();
            } else if (v11 == CourseManageActivity.this.f40108j) {
                C35163c.m139569A();
                CourseManageActivity.this.m45122d6();
            } else if (v11 == CourseManageActivity.this.f40109k) {
                C35163c.m139575D();
                CourseManageActivity.this.m45123e6();
            } else if (v11 == CourseManageActivity.this.f40110l) {
                C35163c.m139577E();
                CourseManageActivity.this.m45125j6();
            } else if (v11 == CourseManageActivity.this.f40111m) {
                C35163c.m139573C();
                CourseManageActivity.this.m45129o6();
            } else if (v11 == CourseManageActivity.this.f40112n) {
                CourseManageActivity.this.m45133s6();
            } else if (v11 == CourseManageActivity.this.f40119u) {
                CourseManageActivity.this.m45121c6();
            } else if (v11 == CourseManageActivity.this.f40120v) {
                CourseManageActivity.this.m45120b6();
            } else if (v11 == CourseManageActivity.this.f40121w) {
                CourseManageActivity.this.m45101u6();
            } else if (v11 == CourseManageActivity.this.f40123y) {
                CourseManageActivity.this.m45124g6();
            } else if (v11 == CourseManageActivity.this.f40124z) {
                CourseManageActivity.this.m45114U5();
            } else if (v11 == CourseManageActivity.this.f40083C) {
                CourseManageActivity.this.m45115V5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$g */
    public class C11682g implements C40279a.h {
        public C11682g() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, CourseManageActivity.this.getString(C8207R.string.course_clone_self))) {
                CourseManageActivity.this.m45118Z5();
                return;
            }
            if (C26117w.m106852d(item, CourseManageActivity.this.getString(C8207R.string.course_clone_other))) {
                CourseManageActivity.this.m45117Y5();
                return;
            }
            if (C26117w.m106852d(item, CourseManageActivity.this.getString(C8207R.string.course_task_publish_to_student))) {
                if (CourseManageActivity.this.f40091K == 1) {
                    return;
                }
                CourseManageViewModel courseManageViewModel = CourseManageActivity.this.f40102d;
                CourseManageActivity courseManageActivity = CourseManageActivity.this;
                courseManageViewModel.m46000l(courseManageActivity, courseManageActivity.f40099a, 1);
                return;
            }
            if (!C26117w.m106852d(item, CourseManageActivity.this.getString(C8207R.string.course_task_publish_qr_code)) || CourseManageActivity.this.f40091K == 2) {
                return;
            }
            CourseManageViewModel courseManageViewModel2 = CourseManageActivity.this.f40102d;
            CourseManageActivity courseManageActivity2 = CourseManageActivity.this;
            courseManageViewModel2.m46000l(courseManageActivity2, courseManageActivity2.f40099a, 2);
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$h */
    public class DialogInterfaceOnClickListenerC11683h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11683h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            CourseManageViewModel courseManageViewModel = CourseManageActivity.this.f40102d;
            CourseManageActivity courseManageActivity = CourseManageActivity.this;
            courseManageViewModel.m46002n(courseManageActivity, courseManageActivity.f40099a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$i */
    public class DialogInterfaceOnClickListenerC11684i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11684i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$j */
    public class C11685j implements InterfaceC22118e {
        public C11685j() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseManageActivity.this.m45084X5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$k */
    public class C11686k implements CompoundButton.OnCheckedChangeListener {
        public C11686k() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseManageViewModel courseManageViewModel = CourseManageActivity.this.f40102d;
            CourseManageActivity courseManageActivity = CourseManageActivity.this;
            courseManageViewModel.m45993E(courseManageActivity, courseManageActivity.f40099a, isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$l */
    public class C11687l implements Observer<ResponseData2> {
        public C11687l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ResponseData2 dataModel) {
            if (dataModel == null || dataModel.getResult() != 1) {
                C6518a.m23606k(CourseManageActivity.this, dataModel.getMsg()).m23623s();
                return;
            }
            if (CourseManageActivity.this.f40102d.m45992D().getValue().getData() != null && CourseManageActivity.this.f40102d.m45992D().getValue().getData().getSelectlist() != null) {
                for (CourseUnitDataList.CourseUnit courseUnit : CourseManageActivity.this.f40102d.m45992D().getValue().getData().getSelectlist()) {
                    if (CourseManageActivity.this.f40093M == null || !Objects.equals(CourseManageActivity.this.f40093M.getFid(), courseUnit.getFid())) {
                        courseUnit.setSelected(0);
                    } else {
                        courseUnit.setSelected(1);
                        CourseManageActivity.this.f40099a.personid = courseUnit.getPersonId();
                    }
                }
            }
            CourseManageActivity.this.m45113H6();
            C6518a.m23606k(CourseManageActivity.this, dataModel.getMsg()).m23623s();
            C21097f c21097fM83252H = C21097f.m83252H();
            CourseManageActivity courseManageActivity = CourseManageActivity.this;
            c21097fM83252H.m83271K(courseManageActivity, courseManageActivity);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$m */
    public class C11688m implements Observer<ResponseData2<CourseUnitDataList>> {
        public C11688m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ResponseData2<CourseUnitDataList> dataModel) {
            if (dataModel == null || dataModel.getResult() != 1) {
                return;
            }
            CourseManageActivity.this.m45113H6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$n */
    public class C11689n implements Observer<Result> {
        public C11689n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result != null) {
                if (result.getStatus() != 1) {
                    C6518a.m23606k(CourseManageActivity.this, "删除课程出错了").m23623s();
                    return;
                }
                C21097f c21097fM83252H = C21097f.m83252H();
                CourseManageActivity courseManageActivity = CourseManageActivity.this;
                c21097fM83252H.m83271K(courseManageActivity, courseManageActivity);
                CourseManageActivity courseManageActivity2 = CourseManageActivity.this;
                C6518a.m23606k(courseManageActivity2, courseManageActivity2.getResources().getString(C8207R.string.show_delete_course_in_end)).m23623s();
                Intent intent = new Intent();
                intent.putExtra("deleteCourse", true);
                CourseManageActivity.this.setResult(-1, intent);
                CourseManageActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$o */
    public class C11690o implements Observer<TeacherCourseManageResponse> {
        public C11690o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TeacherCourseManageResponse data) {
            if (data.getResult() != 1) {
                CourseManageActivity.this.m45136w6(0);
                return;
            }
            CourseManageActivity.this.f40100b = data.getCloneJson();
            if (data.getData() != null) {
                if (CourseManageActivity.this.f40101c == null || CourseManageActivity.this.f40101c.getScoreWeightManage() != 1) {
                    CourseManageActivity.this.m45136w6(0);
                } else {
                    CourseManageActivity.this.m45136w6(data.getData().getCourseWeight());
                }
            }
            if (data.getClonecourse() == 1) {
                CourseManageActivity.this.m45132r6();
            } else {
                CourseManageActivity.this.m45119a6();
            }
            if (data.getIsCreater() == 1) {
                CourseManageActivity.this.f40119u.setVisibility(0);
                CourseManageActivity.this.f40120v.setVisibility(0);
            } else {
                CourseManageActivity.this.f40119u.setVisibility(8);
                CourseManageActivity.this.f40120v.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$p */
    public class C11691p implements Observer<Result> {
        public C11691p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result data) {
            CourseSetting.Setting setting;
            int i11 = 1;
            if (data.getStatus() == 1) {
                C6518a.m23606k(CourseManageActivity.this, data.getMessage()).m23623s();
                if (CourseManageActivity.this.f40099a.coursesetting != null && CourseManageActivity.this.f40099a.coursesetting.getData() != null && !CourseManageActivity.this.f40099a.coursesetting.getData().isEmpty() && (setting = CourseManageActivity.this.f40099a.coursesetting.getData().get(0)) != null) {
                    if (setting.getHiddencoursecover() == 1) {
                        i11 = 0;
                    }
                    setting.setHiddencoursecover(i11);
                    return;
                }
                return;
            }
            String message = data.getMessage();
            if (C26117w.m106867s(message)) {
                message = "设置失败";
            }
            C6518a.m23606k(CourseManageActivity.this, message).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$q */
    public class C11692q implements Observer<Result> {
        public C11692q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result != null) {
                String message = result.getMessage();
                if (result.getStatus() == 1) {
                    if (C26117w.m106867s(message)) {
                        message = "设置成功";
                    }
                } else if (C26117w.m106867s(message)) {
                    message = "设置失败";
                }
                C6518a.m23606k(CourseManageActivity.this, message).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseManageActivity$r */
    public class C11693r implements Observer<Result> {
        public C11693r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            if (result != null) {
                if (result.getStatus() != 1) {
                    C6518a.m23606k(CourseManageActivity.this, result.getMessage()).m23623s();
                } else if (result.getData() != null) {
                    CourseManageActivity.this.m45128n6(((Integer) result.getData()).intValue());
                }
            }
        }
    }

    /* renamed from: E6 */
    private void m45068E6() {
        this.f40102d.m46008t().observe(this, this.f40095O);
        this.f40102d.m46003o().observe(this, this.f40094N);
        this.f40102d.m46012x().observe(this, this.f40092L);
        this.f40102d.m46014z().observe(this, this.f40090J);
        this.f40102d.m46005q().observe(this, this.f40089I);
        this.f40102d.m46004p().observe(this, this.f40088H);
        this.f40102d.m45990B().observe(this, this.f40087G);
        this.f40102d.m46010v().observe(this, this.f40086F);
        this.f40102d.m45992D().observe(this, this.f40085E);
        this.f40102d.m46011w().observe(this, this.f40084D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X5 */
    public void m45084X5() {
        this.f40102d.m46006r(this, this.f40099a, new C11685j());
    }

    private void initData() {
        this.f40102d.m46007s(this, this.f40099a);
        if (this.f40101c == null) {
            m45084X5();
        } else {
            m45130p6();
        }
        this.f40102d.m46013y(this, this.f40099a);
        this.f40102d.m45989A(this, this.f40099a);
        HashMap<String, String> map = new HashMap<>();
        map.put("courseId", this.f40099a.f23564id);
        if (C0117a.m582d(this.f40099a.personid)) {
            this.f40099a.personid = C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f40099a.f23564id);
        }
        map.put("cpi", this.f40099a.personid);
        this.f40102d.m46009u(map);
        this.f40102d.m45991C(this, this.f40099a);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f40103e = cToolbar;
        cToolbar.getRightAction().setText(C8207R.string.service_online);
        this.f40103e.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
        this.f40103e.getRightAction().setVisibility(0);
        this.f40103e.setOnActionClickListener(this.f40096P);
        this.f40103e.getTitleView().setText(getResources().getString(C8207R.string.title_course_manage));
        this.f40104f = findViewById(C8207R.id.rl_course);
        this.f40105g = (RoundedImageView) findViewById(C8207R.id.logo);
        this.f40106h = (TextView) findViewById(C8207R.id.tv_name);
        this.f40107i = findViewById(C8207R.id.ll_course_set);
        this.f40108j = findViewById(C8207R.id.ll_clazz_mange);
        this.f40109k = findViewById(C8207R.id.ll_course_weight);
        this.f40110l = findViewById(C8207R.id.team_manage_view);
        this.f40111m = findViewById(C8207R.id.rl_restart);
        this.f40112n = findViewById(C8207R.id.rl_clone);
        this.f40113o = findViewById(C8207R.id.rl_course_logo_switch);
        this.f40114p = (SwitchButton) findViewById(C8207R.id.logo_switch_button);
        this.f40115q = findViewById(C8207R.id.rl_course_task_sync);
        this.f40116r = (SwitchButton) findViewById(C8207R.id.task_sync_switch_button);
        this.f40117s = findViewById(C8207R.id.rl_task_publish);
        this.f40118t = (TextView) findViewById(C8207R.id.tv_publish);
        this.f40119u = findViewById(C8207R.id.rl_import_course);
        this.f40120v = findViewById(C8207R.id.rl_export_course);
        this.f40121w = findViewById(C8207R.id.tv_delete);
        this.f40122x = findViewById(C8207R.id.loading_view);
        this.f40104f.setOnClickListener(this.f40097Q);
        this.f40108j.setOnClickListener(this.f40097Q);
        this.f40109k.setOnClickListener(this.f40097Q);
        this.f40110l.setOnClickListener(this.f40097Q);
        this.f40111m.setOnClickListener(this.f40097Q);
        this.f40112n.setOnClickListener(this.f40097Q);
        this.f40119u.setOnClickListener(this.f40097Q);
        this.f40120v.setOnClickListener(this.f40097Q);
        this.f40121w.setOnClickListener(this.f40097Q);
        View viewFindViewById = findViewById(C8207R.id.ll_course_resource);
        this.f40123y = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f40097Q);
        this.f40123y.setVisibility(8);
        this.f40124z = findViewById(C8207R.id.course_unit_view);
        this.f40081A = (TextView) findViewById(C8207R.id.tv_course_unit);
        this.f40082B = (TextView) findViewById(C8207R.id.tv_course_unit_right);
        this.f40124z.setVisibility(8);
        this.f40124z.setOnClickListener(this.f40097Q);
        TextView textView = (TextView) findViewById(C8207R.id.tv_course_portal_copy);
        this.f40083C = textView;
        textView.setOnClickListener(this.f40097Q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u6 */
    public void m45101u6() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.delete_course));
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC11683h());
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC11684i());
        customerDialog.show();
    }

    /* renamed from: A6 */
    public final void m45107A6() {
        this.f40117s.setVisibility(8);
    }

    /* renamed from: B6 */
    public final void m45108B6() {
        ArrayList<Clazz> arrayList;
        Course course = this.f40099a;
        if (course == null || (arrayList = course.clazzList) == null) {
            this.f40115q.setVisibility(8);
        } else if (arrayList.size() > 1) {
            this.f40115q.setVisibility(0);
        } else {
            this.f40115q.setVisibility(8);
        }
    }

    /* renamed from: C6 */
    public final void m45109C6() {
        CourseAuthority courseAuthority = this.f40101c;
        if (courseAuthority == null || courseAuthority.getTeamteacherManage() != 1) {
            this.f40110l.setVisibility(8);
        } else {
            this.f40110l.setVisibility(0);
        }
    }

    /* renamed from: D6 */
    public final void m45110D6() {
        CourseAuthority courseAuthority = this.f40101c;
        if (courseAuthority == null || courseAuthority.getScoreWeightManage() != 1) {
            m45136w6(0);
        } else {
            m45136w6(1);
        }
    }

    /* renamed from: F6 */
    public void m45111F6() {
        CourseSetting courseSetting;
        CourseSetting.Setting setting;
        Course course = this.f40099a;
        if (course == null || (courseSetting = course.coursesetting) == null) {
            this.f40114p.setChecked(false);
        } else if (courseSetting.getData() != null && !this.f40099a.coursesetting.getData().isEmpty() && (setting = this.f40099a.coursesetting.getData().get(0)) != null) {
            if (setting.getHiddencoursecover() == 1) {
                this.f40114p.setChecked(false);
            } else {
                this.f40114p.setChecked(true);
            }
        }
        this.f40114p.setOnCheckedChangeListener(new C11686k());
    }

    /* renamed from: G6 */
    public final void m45112G6() {
        CourseUnitDataList.CourseUnit courseUnit = this.f40093M;
        if (courseUnit == null) {
            return;
        }
        this.f40102d.m45998J(courseUnit);
        HashMap<String, String> map = new HashMap<>();
        map.put("belongfid", this.f40093M.getFid());
        map.put("personId", this.f40093M.getPersonId());
        map.put("courseId", this.f40099a.f23564id);
        if (!C0117a.m582d(this.f40099a.personid)) {
            map.put("cpi", this.f40099a.personid);
        }
        this.f40102d.m45999k(map);
    }

    /* renamed from: H6 */
    public final void m45113H6() {
        if (this.f40102d.m45992D().getValue() == null || this.f40102d.m45992D().getValue().getData().getSelectlist() == null) {
            return;
        }
        Iterator<CourseUnitDataList.CourseUnit> it = this.f40102d.m45992D().getValue().getData().getSelectlist().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            CourseUnitDataList.CourseUnit next = it.next();
            if (next.isSelected() == 1) {
                this.f40093M = next;
                break;
            }
        }
        if (this.f40102d.m45992D().getValue().getData().getSelectlist().isEmpty()) {
            this.f40124z.setVisibility(8);
            return;
        }
        if (this.f40102d.m45992D().getValue().getData().getSelectlist().size() == 1) {
            if (this.f40093M != null) {
                this.f40124z.setVisibility(0);
                this.f40081A.setText(getResources().getString(C8207R.string.course_unit));
                this.f40082B.setText(this.f40093M.getSchoolName());
                this.f40082B.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                return;
            }
            return;
        }
        this.f40081A.setText(getResources().getString(C8207R.string.course_unit_setting));
        this.f40124z.setVisibility(0);
        CourseUnitDataList.CourseUnit courseUnit = this.f40093M;
        if (courseUnit != null) {
            this.f40082B.setText(courseUnit.getSchoolName());
        }
        this.f40082B.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
    }

    /* renamed from: U5 */
    public final void m45114U5() {
        if (this.f40102d.m45992D().getValue() == null || this.f40102d.m45992D().getValue().getData() == null || this.f40102d.m45992D().getValue().getData().getSelectlist() == null || this.f40102d.m45992D().getValue().getData().getSelectlist().size() <= 1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f40102d.m45992D().getValue().getData().getSelectlist());
        CourseUnitListActivity.m45154a5(arrayList, this, f40080U);
    }

    /* renamed from: V5 */
    public final void m45115V5() {
        C32778a.m133243c(this).m133251i(ClipData.newPlainText(null, C37477c.m154039e(this.f40099a.f23564id)));
        C6518a.m23605j(this, C8207R.string.copy_tip).m23623s();
    }

    /* renamed from: W5 */
    public final void m45116W5() {
        CourseAuthority courseAuthority = this.f40101c;
        if (courseAuthority != null && courseAuthority.getCourseset() == 0) {
            C6518a.m23606k(this, getString(C8207R.string.no_permission)).m23623s();
            return;
        }
        CourseAuthority courseAuthority2 = this.f40101c;
        if (courseAuthority2 == null || courseAuthority2.getCourseManage() != 1) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) CreateCourseActivity.class);
        intent.putExtra("mode", 30722);
        intent.putExtra("course", (Parcelable) this.f40099a);
        startActivityForResult(intent, 26929);
    }

    /* renamed from: Y5 */
    public final void m45117Y5() {
        C13449m.m51833W(this, this.f40099a, this.f40100b, 0);
    }

    /* renamed from: Z5 */
    public final void m45118Z5() {
        Intent intent = new Intent(this, (Class<?>) CreateCourseActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 30723);
        bundle.putParcelable("course", this.f40099a);
        bundle.putParcelable("cloneData", this.f40100b);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: a6 */
    public void m45119a6() {
        View view = this.f40112n;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* renamed from: b6 */
    public void m45120b6() {
        C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setUrl(C37477c.m154045k(this.f40099a.f23564id)));
    }

    /* renamed from: c6 */
    public void m45121c6() {
        C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setUrl(C37477c.m154046l(this.f40099a.f23564id)));
    }

    /* renamed from: d6 */
    public void m45122d6() {
        Course course = this.f40099a;
        CourseClazzListActivity.m49298H5(this, course.f23564id, course.role, 26928);
    }

    /* renamed from: e6 */
    public void m45123e6() {
        ArrayList<Clazz> arrayList = this.f40099a.clazzList;
        if (arrayList != null && !arrayList.isEmpty()) {
            C12265d.m47318b().m47322e("course", this.f40099a);
            startActivity(new Intent(this, (Class<?>) CourseWeightActivity.class));
        } else {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24858C(getString(C8207R.string.course_weight_no_class_tips));
            customerDialog.m24866K(getResources().getString(C8207R.string.common_dialog_know), null);
            customerDialog.show();
        }
    }

    /* renamed from: g6 */
    public final void m45124g6() {
        Course course = this.f40099a;
        if (course.isMirror == 1) {
            C22674c.m90871b(this, "", C35143b.m139392q(course.f23564id, "", "t"));
            return;
        }
        Intent intent = new Intent(this, (Class<?>) TeacherCourseDataActivity.class);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setCourseId(this.f40099a.f23564id);
        courseArgs.setMappingCourse(this.f40099a.mappingcourseid);
        courseArgs.setCourseName(this.f40099a.name);
        courseArgs.setPersonId(this.f40099a.personid);
        courseArgs.setIsMirror(this.f40099a.isMirror);
        courseArgs.setBusiness(this.f40099a.isMirror == 1);
        courseArgs.setCourseAuthority(this.f40101c);
        intent.putExtra("courseArgs", courseArgs);
        startActivity(intent);
    }

    /* renamed from: j6 */
    public void m45125j6() {
        CourseTeacherListActivity.m49434x5(this, this.f40099a);
    }

    /* renamed from: k6 */
    public final void m45126k6() {
        TextView textView = this.f40106h;
        Course course = this.f40099a;
        textView.setText(course == null ? "" : course.name);
        Course course2 = this.f40099a;
        if (course2 == null || C26117w.m106865q(course2.imageurl)) {
            this.f40105g.setImageResource(C8207R.drawable.ic_default_image);
        } else {
            String strM98171b = ImageUrlBuilder.m98169l(this.f40099a.imageurl).m98180k(120).m98171b();
            RoundedImageView roundedImageView = this.f40105g;
            int i11 = C8207R.drawable.ic_default_image;
            C26119y.m106944r(this, strM98171b, roundedImageView, i11, i11);
        }
        m45138y6();
        m45134t6();
    }

    /* renamed from: m6 */
    public final void m45127m6(int publishStatus) {
        TextView textView = this.f40118t;
        if (textView != null) {
            if (publishStatus == 1) {
                textView.setText(getResources().getString(C8207R.string.course_task_publish_to_student));
            } else if (publishStatus == 2) {
                textView.setText(getResources().getString(C8207R.string.course_task_publish_qr_code));
            }
        }
    }

    /* renamed from: n6 */
    public final void m45128n6(int status) {
        this.f40116r.setChecked(status == 1);
        this.f40116r.setOnCheckedChangeListener(new C11676a());
    }

    /* renamed from: o6 */
    public void m45129o6() {
        Intent intent = new Intent(this, (Class<?>) CreateCourseActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mode", CreateCourseActivity.f78421K);
        bundle.putParcelable("course", this.f40099a);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        C12265d.m47318b().m47322e("course", this.f40099a);
        setResult(0, intent);
        super.onBackPressed();
    }

    /* renamed from: q6 */
    public final void m45131q6() {
        CourseAuthority courseAuthority = this.f40101c;
        if (courseAuthority == null) {
            this.f40107i.setVisibility(0);
        } else if (courseAuthority.getCourseset() == 1) {
            this.f40107i.setVisibility(0);
        } else {
            this.f40107i.setVisibility(8);
        }
    }

    /* renamed from: r6 */
    public void m45132r6() {
        if (this.f40112n != null) {
            if (this.f40099a.containsAppInfo(11)) {
                this.f40112n.setVisibility(8);
                return;
            }
            CourseAuthority courseAuthority = this.f40101c;
            if (courseAuthority == null) {
                this.f40112n.setVisibility(0);
            } else if (courseAuthority == null || courseAuthority.getCourseset() != 1) {
                this.f40112n.setVisibility(8);
            } else {
                this.f40112n.setVisibility(0);
            }
        }
    }

    /* renamed from: s6 */
    public final void m45133s6() {
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(getResources().getStringArray(C8207R.array.course_clone_menu)));
        c40279a.m163559i(this, arrayList);
        c40279a.m163574x(this.f40098R);
        c40279a.m163576z(getWindow().getDecorView());
    }

    /* renamed from: t6 */
    public void m45134t6() {
        View view = this.f40121w;
        if (view != null) {
            Course course = this.f40099a;
            if (course == null || course.role != 1) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    /* renamed from: v6 */
    public final void m45135v6() {
        CourseAuthority courseAuthority = this.f40101c;
        if (courseAuthority == null || courseAuthority.getClazzManage() != 1) {
            this.f40108j.setVisibility(8);
        } else {
            this.f40108j.setVisibility(0);
        }
    }

    /* renamed from: w6 */
    public final void m45136w6(int showCourseWeight) {
        View view = this.f40109k;
        if (view != null) {
            if (showCourseWeight == 1) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
    }

    /* renamed from: x6 */
    public final void m45137x6() {
        this.f40123y.setVisibility(8);
    }

    /* renamed from: y6 */
    public final void m45138y6() {
        Course course = this.f40099a;
        if (course.role != 1 || course.app == 2 || course.mappingcourseid != 0 || course.containsAppInfo(11)) {
            this.f40111m.setVisibility(8);
        } else {
            this.f40111m.setVisibility(0);
        }
    }

    /* renamed from: z6 */
    public final void m45139z6() {
        CourseAuthority courseAuthority = this.f40101c;
        if (courseAuthority == null || courseAuthority.getCourseManage() != 1) {
            this.f40106h.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else {
            this.f40106h.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i6 */
    public void m45093i6() {
        C32300a.m131644a().m131646b().mo4595a(this, new WebLink().setToolbarType(2).setUrl(String.format(C40492a.m164847v2(), this.f40099a.f23564id)));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 26929) {
            if (resultCode == -1 && data != null) {
                Course course = (Course) data.getParcelableExtra("course");
                this.f40099a = course;
                m45126k6();
                return;
            }
            return;
        }
        if (requestCode == 26930 && resultCode == -1 && data != null) {
            this.f40093M = (CourseUnitDataList.CourseUnit) data.getParcelableExtra("unitData");
            m45112G6();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_mange);
        this.f40099a = (Course) C12265d.m47318b().m47320c("course");
        this.f40102d = (CourseManageViewModel) new ViewModelProvider(this).get(CourseManageViewModel.class);
        this.f40101c = (CourseAuthority) getIntent().getParcelableExtra("authority");
        initView();
        m45126k6();
        initData();
        m45068E6();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: p6 */
    public final void m45130p6() {
        m45108B6();
        m45132r6();
        m45131q6();
        m45107A6();
        m45135v6();
        m45109C6();
        m45110D6();
        m45139z6();
        m45137x6();
    }
}
