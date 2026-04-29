package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.TeacherAssignClazz;
import com.chaoxing.mobile.course.p225ui.ClazzAssignSelectActivity;
import com.chaoxing.mobile.course.p225ui.ClazzSortActivity;
import com.chaoxing.mobile.course.persistence.C11590m0;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.CourseClazzAdapter;
import com.chaoxing.mobile.fanya.viewmodel.CourseClazzListModel;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kg.C35310a;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import mh.C37747a;
import mh.C37748b;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseClazzListActivity extends BaseActivity {

    /* renamed from: s */
    public static final int f43621s = 35120;

    /* renamed from: t */
    public static final int f43622t = 35121;

    /* renamed from: u */
    public static final int f43623u = 35122;

    /* renamed from: a */
    public CToolbar f43624a;

    /* renamed from: b */
    public SwipeRecyclerView f43625b;

    /* renamed from: c */
    public View f43626c;

    /* renamed from: d */
    public CourseClazzAdapter f43627d;

    /* renamed from: h */
    public CourseClazzListModel f43631h;

    /* renamed from: i */
    public String f43632i;

    /* renamed from: j */
    public int f43633j;

    /* renamed from: e */
    public List<TeacherAssignClazz> f43628e = new ArrayList();

    /* renamed from: f */
    public List<C35310a> f43629f = new ArrayList();

    /* renamed from: g */
    public List<C35310a> f43630g = new ArrayList();

    /* renamed from: k */
    public List<TeacherAssignClazz> f43634k = new ArrayList();

    /* renamed from: l */
    public InterfaceC37626h f43635l = new C12730i();

    /* renamed from: m */
    public Paint f43636m = new Paint();

    /* renamed from: n */
    public InterfaceC37622d f43637n = new C12731j();

    /* renamed from: o */
    public InterfaceC37621c f43638o = new C12732k();

    /* renamed from: p */
    public InterfaceC37623e f43639p = new C12733l();

    /* renamed from: q */
    public Observer<CourseBaseResponse> f43640q = new C12722a();

    /* renamed from: r */
    public CToolbar.InterfaceC8173c f43641r = new C12727f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$a */
    public class C12722a implements Observer<CourseBaseResponse> {
        public C12722a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseBaseResponse courseBaseResponse) {
            if (courseBaseResponse != null) {
                EventBus.getDefault().post(new C37747a());
                C6518a.m23606k(CourseClazzListActivity.this, courseBaseResponse.getMsg()).m23623s();
            }
            CourseClazzListActivity.this.f43626c.setVisibility(8);
            CourseClazzListActivity.this.m49321E5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$b */
    public class DialogInterfaceOnClickListenerC12723b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TeacherAssignClazz f43643a;

        public DialogInterfaceOnClickListenerC12723b(final TeacherAssignClazz val$clazz) {
            this.f43643a = val$clazz;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseClazzListActivity.this.m49327L5(this.f43643a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$c */
    public class DialogInterfaceOnClickListenerC12724c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TeacherAssignClazz f43645a;

        public DialogInterfaceOnClickListenerC12724c(final TeacherAssignClazz val$clazz) {
            this.f43645a = val$clazz;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseClazzListActivity.this.m49333x5(this.f43645a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$d */
    public class C12725d implements Observer<C32518b<CourseBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ TeacherAssignClazz f43647a;

        public C12725d(final TeacherAssignClazz val$item) {
            this.f43647a = val$item;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> response) {
            if (!response.m132375f()) {
                if (response.m132376g()) {
                    CourseBaseResponse courseBaseResponse = response.f125855c;
                    if (courseBaseResponse.isStatus()) {
                        CourseClazzListActivity courseClazzListActivity = CourseClazzListActivity.this;
                        C6518a.m23606k(courseClazzListActivity, courseClazzListActivity.getResources().getString(C8207R.string.teacher_course_delete_clazz)).m23623s();
                        EventBus.getDefault().post(new C37748b(this.f43647a.getId(), this.f43647a.getName()));
                        C21097f c21097fM83252H = C21097f.m83252H();
                        CourseClazzListActivity courseClazzListActivity2 = CourseClazzListActivity.this;
                        c21097fM83252H.m83271K(courseClazzListActivity2, courseClazzListActivity2);
                        CourseClazzListActivity.this.m49321E5(false);
                        return;
                    }
                    C6518a.m23606k(CourseClazzListActivity.this, courseBaseResponse.getMsg()).m23623s();
                    return;
                }
                if (response.m132373d()) {
                    C6518a.m23606k(CourseClazzListActivity.this, C41628a.m168537a(response.f125856d)).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$e */
    public class C12726e implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ TeacherAssignClazz f43649a;

        public C12726e(final TeacherAssignClazz val$item) {
            this.f43649a = val$item;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseClazzListActivity.this.m49333x5(this.f43649a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$f */
    public class C12727f implements CToolbar.InterfaceC8173c {
        public C12727f() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CourseClazzListActivity.this.f43624a.getLeftAction()) {
                CourseClazzListActivity.this.onBackPressed();
            } else if (view == CourseClazzListActivity.this.f43624a.getRightAction()) {
                CourseClazzListActivity.this.m49332w5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$g */
    public class C12728g implements CourseClazzAdapter.InterfaceC12721d {
        public C12728g() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseClazzAdapter.InterfaceC12721d
        /* renamed from: a */
        public void mo49296a(boolean unFold, int position) {
            CourseClazzListActivity.this.m49335z5(unFold, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$h */
    public class C12729h implements Observer<C32518b<Result<List<TeacherAssignClazz>>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f43653a;

        public C12729h(final boolean val$showLoading) {
            this.f43653a = val$showLoading;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<List<TeacherAssignClazz>>> response) {
            if (response.m132375f()) {
                if (this.f43653a) {
                    CourseClazzListActivity.this.f43626c.setVisibility(0);
                    return;
                }
                return;
            }
            CourseClazzListActivity.this.f43626c.setVisibility(8);
            if (response.m132376g()) {
                Result<List<TeacherAssignClazz>> result = response.f125855c;
                if (result.getStatus() == 1) {
                    CourseClazzListActivity.this.f43628e.clear();
                    CourseClazzListActivity.this.f43628e.addAll(result.getData());
                    if (CourseClazzListActivity.this.m49320A5() != -1) {
                        CourseClazzListActivity courseClazzListActivity = CourseClazzListActivity.this;
                        courseClazzListActivity.m49335z5(false, courseClazzListActivity.m49320A5());
                        CourseClazzListActivity.this.f43627d.m49295u(CourseClazzListActivity.this.m49320A5(), true);
                        return;
                    }
                    CourseClazzListActivity.this.f43627d.notifyDataSetChanged();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                C6518a.m23606k(CourseClazzListActivity.this, C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$i */
    public class C12730i implements InterfaceC37626h {
        public C12730i() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            TeacherAssignClazz teacherAssignClazzM49291q = CourseClazzListActivity.this.f43627d.m49291q(position);
            if (teacherAssignClazzM49291q == null) {
                return;
            }
            if (teacherAssignClazzM49291q.getIsFiled() != 1) {
                for (C35310a c35310a : CourseClazzListActivity.this.f43629f) {
                    CourseClazzListActivity courseClazzListActivity = CourseClazzListActivity.this;
                    swipeRightMenu.m154641a(courseClazzListActivity.m49297C5(c35310a.f133330a, courseClazzListActivity.getResources().getColor(c35310a.f133331b)));
                }
                return;
            }
            if ("-1000".equals(teacherAssignClazzM49291q.getId())) {
                return;
            }
            for (C35310a c35310a2 : CourseClazzListActivity.this.f43630g) {
                CourseClazzListActivity courseClazzListActivity2 = CourseClazzListActivity.this;
                swipeRightMenu.m154641a(courseClazzListActivity2.m49297C5(c35310a2.f133330a, courseClazzListActivity2.getResources().getColor(c35310a2.f133331b)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$j */
    public class C12731j implements InterfaceC37622d {
        public C12731j() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int adapterPosition) {
            if (CourseClazzListActivity.this.f43633j == 1) {
                CourseClazzListActivity.this.m49326K5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$k */
    public class C12732k implements InterfaceC37621c {
        public C12732k() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            if (!CommonUtils.isFastClick()) {
                TeacherAssignClazz teacherAssignClazz = (TeacherAssignClazz) CourseClazzListActivity.this.f43628e.get(position);
                if (teacherAssignClazz.getIsFiled() == 1) {
                    return;
                }
                CourseClazzListActivity.this.m49324I5(teacherAssignClazz);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$l */
    public class C12733l implements InterfaceC37623e {
        public C12733l() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (!CommonUtils.isFastClick()) {
                TeacherAssignClazz teacherAssignClazz = (TeacherAssignClazz) CourseClazzListActivity.this.f43628e.get(position);
                int iM154651c = menuBridge.m154651c();
                menuBridge.m154649a();
                if (teacherAssignClazz.getIsFiled() == 1) {
                    String str = ((C35310a) CourseClazzListActivity.this.f43630g.get(iM154651c)).f133330a;
                    if (Objects.equals(CourseClazzListActivity.this.getResources().getString(C8207R.string.clazz_option_recover), str)) {
                        CourseClazzListActivity.this.m49331T5(teacherAssignClazz);
                        return;
                    } else {
                        if (Objects.equals(CourseClazzListActivity.this.getResources().getString(C8207R.string.clazz_option_real_delete), str)) {
                            CourseClazzListActivity.this.m49330R5(teacherAssignClazz);
                            return;
                        }
                        return;
                    }
                }
                String str2 = ((C35310a) CourseClazzListActivity.this.f43629f.get(iM154651c)).f133330a;
                if (C26117w.m106852d(CourseClazzListActivity.this.getResources().getString(C8207R.string.clazz_option_allocation), str2)) {
                    CourseClazzListActivity.this.m49325J5(teacherAssignClazz);
                    return;
                }
                if (C26117w.m106852d(CourseClazzListActivity.this.getResources().getString(C8207R.string.clazz_option_sort), str2)) {
                    CourseClazzListActivity.this.m49326K5();
                } else if (C26117w.m106852d(CourseClazzListActivity.this.getString(C8207R.string.common_rename), str2)) {
                    CourseClazzListActivity.this.m49334y5(teacherAssignClazz);
                } else if (C26117w.m106852d(CourseClazzListActivity.this.getString(C25727R.string.common_delete), str2)) {
                    CourseClazzListActivity.this.m49329P5(teacherAssignClazz);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$m */
    public class DialogInterfaceOnClickListenerC12734m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TeacherAssignClazz f43659a;

        public DialogInterfaceOnClickListenerC12734m(final TeacherAssignClazz val$clazz) {
            this.f43659a = val$clazz;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CourseClazzListActivity.this.m49328O5(this.f43659a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$n */
    public class C12735n implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ TeacherAssignClazz f43661a;

        public C12735n(final TeacherAssignClazz val$clazz) {
            this.f43661a = val$clazz;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseClazzListActivity.this.m49328O5(this.f43661a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseClazzListActivity$o */
    public class C12736o implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ TeacherAssignClazz f43663a;

        public C12736o(final TeacherAssignClazz val$clazz) {
            this.f43663a = val$clazz;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseClazzListActivity.this.m49327L5(this.f43663a);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void editClassName(C13224v0 event) {
        m49321E5(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public C37627i m49297C5(String menu, int backgroundColor) {
        this.f43636m.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f43636m.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: H5 */
    public static void m49298H5(Activity activity, String courseId, int role, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) CourseClazzListActivity.class);
        intent.putExtra("courseId", courseId);
        intent.putExtra("role", role);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: U5 */
    private void m49301U5() {
        this.f43631h.m51092d().observe(this, this.f43640q);
    }

    /* renamed from: A5 */
    public int m49320A5() {
        if (this.f43628e == null) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f43628e.size(); i11++) {
            if ("-1000".equals(this.f43628e.get(i11).getId())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: F5 */
    public final void m49322F5() {
        this.f43630g.clear();
        this.f43630g.add(C35310a.m140630a(getResources().getString(C8207R.string.clazz_option_recover), C8207R.color.color_commen_move));
        this.f43630g.add(C35310a.m140630a(getResources().getString(C8207R.string.clazz_option_real_delete), C8207R.color.common_delete));
    }

    /* renamed from: G5 */
    public final void m49323G5() {
        this.f43629f.clear();
        if (this.f43633j == 1) {
            this.f43629f.add(C35310a.m140630a(getResources().getString(C8207R.string.clazz_option_allocation), C8207R.color.color_commen_edit));
            this.f43629f.add(C35310a.m140630a(getResources().getString(C8207R.string.clazz_option_sort), C8207R.color.color_commen_move));
        }
        this.f43629f.add(C35310a.m140630a(getString(C8207R.string.common_rename), C8207R.color.color_commen_stick));
        this.f43629f.add(C35310a.m140630a(getString(C25727R.string.common_delete), C8207R.color.common_delete));
    }

    /* renamed from: J5 */
    public final void m49325J5(TeacherAssignClazz clazz) {
        Intent intent = new Intent(this, (Class<?>) ClazzAssignSelectActivity.class);
        intent.putExtra("courseid", this.f43632i);
        intent.putExtra("clazzid", clazz.getId());
        intent.putExtra("selectids", clazz.getAssignIds());
        startActivityForResult(intent, f43622t);
    }

    /* renamed from: K5 */
    public final void m49326K5() {
        Intent intent = new Intent(this, (Class<?>) ClazzSortActivity.class);
        intent.putExtra("courseid", this.f43632i);
        startActivityForResult(intent, f43623u);
    }

    /* renamed from: L5 */
    public final void m49327L5(TeacherAssignClazz clazz) {
        this.f43626c.setVisibility(0);
        this.f43631h.m51093e(this.f43632i, clazz, this, new C12736o(clazz));
    }

    /* renamed from: O5 */
    public final void m49328O5(TeacherAssignClazz clazz) {
        this.f43626c.setVisibility(0);
        this.f43631h.m51094f(this.f43632i, clazz, this, new C12735n(clazz));
    }

    /* renamed from: P5 */
    public final void m49329P5(TeacherAssignClazz clazz) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.course_delete_message)).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12724c(clazz)).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: R5 */
    public final void m49330R5(TeacherAssignClazz clazz) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.course_clazz_real_delete_message)).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC12723b(clazz)).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    /* renamed from: T5 */
    public final void m49331T5(TeacherAssignClazz clazz) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.course_clazz_recover_message)).m24867L(C8207R.string.clazz_option_recover, new DialogInterfaceOnClickListenerC12734m(clazz)).m24862G(C8207R.string.comment_cancle, null);
        customerDialog.show();
    }

    public void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f43624a = cToolbar;
        cToolbar.setOnActionClickListener(this.f43641r);
        this.f43624a.getTitleView().setText(getResources().getString(C8207R.string.course_clazz_manage));
        this.f43624a.getRightAction().setActionIcon(this.f43624a.getIconPlus());
        this.f43624a.getRightAction().setVisibility(0);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_clazz);
        this.f43625b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f43625b.setSwipeMenuCreator(this.f43635l);
        this.f43625b.setOnItemClickListener(this.f43638o);
        this.f43625b.setOnItemLongClickListener(this.f43637n);
        this.f43625b.setOnItemMenuClickListener(this.f43639p);
        CourseClazzAdapter courseClazzAdapter = new CourseClazzAdapter(this, this.f43628e);
        this.f43627d = courseClazzAdapter;
        courseClazzAdapter.m49294t(new C12728g());
        this.f43625b.setAdapter(this.f43627d);
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f43626c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        m49323G5();
        m49322F5();
    }

    /* renamed from: w5 */
    public final void m49332w5() {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f43632i);
        bundle.putString("title", getString(C8207R.string.create_class_title));
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* renamed from: x5 */
    public final void m49333x5(TeacherAssignClazz item) {
        this.f43631h.m51090b(this.f43632i, item.getId(), "1", this, new C12726e(item)).observe(this, new C12725d(item));
    }

    /* renamed from: y5 */
    public final void m49334y5(TeacherAssignClazz clazz) {
        Intent intent = new Intent(this, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", this.f43632i);
        bundle.putString("clazzid", clazz.getId());
        bundle.putString("clazzname", clazz.getName());
        bundle.putString("title", getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        startActivityForResult(intent, f43621s);
    }

    /* renamed from: z5 */
    public final void m49335z5(boolean unFold, int position) {
        if (unFold) {
            this.f43628e.addAll(this.f43634k);
        } else {
            this.f43634k.clear();
            List<TeacherAssignClazz> list = this.f43634k;
            List<TeacherAssignClazz> list2 = this.f43628e;
            list.addAll(list2.subList(position + 1, list2.size()));
            this.f43628e.removeAll(this.f43634k);
        }
        this.f43627d.notifyDataSetChanged();
    }

    /* renamed from: E5 */
    public final void m49321E5(boolean showLoading) {
        C11590m0.m44589i().m44594f(this.f43632i, 1, Integer.MAX_VALUE).observe(this, new C12729h(showLoading));
    }

    /* renamed from: I5 */
    public void m49324I5(TeacherAssignClazz clazz) {
        TeacherClassManagerActivity.m50357v7(this, clazz.getId(), this.f43632i, clazz.getName(), 0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if ((requestCode == 35120 || requestCode == 35121 || requestCode == 35122) && resultCode == -1) {
            m49321E5(false);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_clazz_list);
        EventBus.getDefault().register(this);
        this.f43631h = (CourseClazzListModel) new ViewModelProvider(this).get(CourseClazzListModel.class);
        this.f43632i = getIntent().getStringExtra("courseId");
        this.f43633j = getIntent().getIntExtra("role", 0);
        initView();
        m49321E5(true);
        m49301U5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshCreateClazz(C37748b event) {
        if (event.m155280a() == null) {
            return;
        }
        m49321E5(false);
    }
}
