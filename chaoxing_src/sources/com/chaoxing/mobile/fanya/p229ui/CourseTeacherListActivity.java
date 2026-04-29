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
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.CourseManageItem;
import com.chaoxing.mobile.fanya.CourseTeacher;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.p229ui.CourseManageAdapter;
import com.chaoxing.mobile.fanya.viewmodel.CourseTeacherListModel;
import com.chaoxing.mobile.notify.p239ui.SelReceiverModuleActivity;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.CommonReceiver;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import ml.C37768e;
import org.json.JSONObject;
import p770mj.C37762k;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseTeacherListActivity extends BaseActivity {

    /* renamed from: o */
    public static final int f43743o = 8345;

    /* renamed from: a */
    public CToolbar f43744a;

    /* renamed from: b */
    public SwipeRecyclerView f43745b;

    /* renamed from: c */
    public View f43746c;

    /* renamed from: d */
    public CourseManageAdapter f43747d;

    /* renamed from: f */
    public CourseTeacherListModel f43749f;

    /* renamed from: g */
    public Course f43750g;

    /* renamed from: h */
    public CourseAuthority f43751h;

    /* renamed from: e */
    public List<CourseManageItem> f43748e = new ArrayList();

    /* renamed from: i */
    public InterfaceC37626h f43752i = new C12763e();

    /* renamed from: j */
    public Paint f43753j = new Paint();

    /* renamed from: k */
    public InterfaceC37621c f43754k = new C12764f();

    /* renamed from: l */
    public InterfaceC37623e f43755l = new C12765g();

    /* renamed from: m */
    public CourseManageAdapter.InterfaceC12748k f43756m = new C12761c();

    /* renamed from: n */
    public CToolbar.InterfaceC8173c f43757n = new C12762d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$a */
    public class C12759a implements Observer<List<CourseManageItem>> {
        public C12759a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<CourseManageItem> items) {
            CourseTeacherListActivity.this.f43746c.setVisibility(8);
            CourseTeacherListActivity.this.f43748e.clear();
            CourseTeacherListActivity.this.f43748e.addAll(items);
            CourseTeacherListActivity.this.f43747d.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$b */
    public class C12760b implements InterfaceC22118e {
        public C12760b() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseTeacherListActivity.this.m49441v5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$c */
    public class C12761c implements CourseManageAdapter.InterfaceC12748k {
        public C12761c() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseManageAdapter.InterfaceC12748k
        /* renamed from: a */
        public void mo49360a(CourseManageItem item) {
            CourseTeacherListActivity.this.m49438q5(item);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.CourseManageAdapter.InterfaceC12748k
        /* renamed from: b */
        public void mo49361b(boolean checked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$d */
    public class C12762d implements CToolbar.InterfaceC8173c {
        public C12762d() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CourseTeacherListActivity.this.f43744a.getLeftAction()) {
                CourseTeacherListActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$e */
    public class C12763e implements InterfaceC37626h {
        public C12763e() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f swipeLeftMenu, C37624f swipeRightMenu, int position) {
            if (CourseTeacherListActivity.this.f43747d.getItemViewType(position) == CourseManageAdapter.ItemType.ITEM_TYPE_COURSE_TEACHER.ordinal()) {
                if (CourseTeacherListActivity.this.f43751h == null || CourseTeacherListActivity.this.f43751h.getCourseset() == 1) {
                    CourseTeacher courseTeacher = ((CourseManageItem) CourseTeacherListActivity.this.f43748e.get(position)).getCourseTeacher();
                    if (CourseTeacherListActivity.this.f43750g.role == 1) {
                        if (courseTeacher.getRole() == 0) {
                            CourseTeacherListActivity courseTeacherListActivity = CourseTeacherListActivity.this;
                            swipeRightMenu.m154641a(courseTeacherListActivity.m49433t5(courseTeacherListActivity.getString(C8207R.string.common_setting), CourseTeacherListActivity.this.getResources().getColor(C8207R.color.common_stick)));
                            return;
                        } else {
                            CourseTeacherListActivity courseTeacherListActivity2 = CourseTeacherListActivity.this;
                            swipeRightMenu.m154641a(courseTeacherListActivity2.m49433t5(courseTeacherListActivity2.getString(C8207R.string.common_setting), CourseTeacherListActivity.this.getResources().getColor(C8207R.color.common_stick)));
                            CourseTeacherListActivity courseTeacherListActivity3 = CourseTeacherListActivity.this;
                            swipeRightMenu.m154641a(courseTeacherListActivity3.m49433t5(courseTeacherListActivity3.getString(C8207R.string.delete_resource), CourseTeacherListActivity.this.getResources().getColor(C8207R.color.common_delete)));
                            return;
                        }
                    }
                    if (CourseTeacherListActivity.this.f43750g.role == 2) {
                        if (courseTeacher.getRole() == 3) {
                            CourseTeacherListActivity courseTeacherListActivity4 = CourseTeacherListActivity.this;
                            swipeRightMenu.m154641a(courseTeacherListActivity4.m49433t5(courseTeacherListActivity4.getString(C8207R.string.common_setting), CourseTeacherListActivity.this.getResources().getColor(C8207R.color.common_stick)));
                            CourseTeacherListActivity courseTeacherListActivity5 = CourseTeacherListActivity.this;
                            swipeRightMenu.m154641a(courseTeacherListActivity5.m49433t5(courseTeacherListActivity5.getString(C8207R.string.delete_resource), CourseTeacherListActivity.this.getResources().getColor(C8207R.color.common_delete)));
                            return;
                        }
                        if (courseTeacher.getRole() != 1 || Objects.equals(AccountManager.m97946E().m97969F().getPuid(), courseTeacher.getUserId())) {
                            return;
                        }
                        CourseTeacherListActivity courseTeacherListActivity6 = CourseTeacherListActivity.this;
                        swipeRightMenu.m154641a(courseTeacherListActivity6.m49433t5(courseTeacherListActivity6.getString(C8207R.string.common_setting), CourseTeacherListActivity.this.getResources().getColor(C8207R.color.common_stick)));
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$f */
    public class C12764f implements InterfaceC37621c {
        public C12764f() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            if (!CommonUtils.isFastClick()) {
                CourseManageItem courseManageItem = (CourseManageItem) CourseTeacherListActivity.this.f43748e.get(position);
                if (courseManageItem.getType() == 17925) {
                    CourseTeacherListActivity.this.m49443y5(courseManageItem);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$g */
    public class C12765g implements InterfaceC37623e {
        public C12765g() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            if (CommonUtils.isFastClick()) {
                return;
            }
            int iM154651c = menuBridge.m154651c();
            menuBridge.m154649a();
            CourseTeacherListActivity.this.m49435A5(iM154651c, CourseTeacherListActivity.this.f43747d.m49347o(position));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$h */
    public class DialogInterfaceOnClickListenerC12766h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseManageItem f43765a;

        public DialogInterfaceOnClickListenerC12766h(final CourseManageItem val$item) {
            this.f43765a = val$item;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            CourseTeacherListActivity.this.m49439s5(this.f43765a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$i */
    public class DialogInterfaceOnClickListenerC12767i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12767i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$j */
    public class C12768j implements Observer<CourseBaseResponse> {
        public C12768j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseBaseResponse apiResponse) {
            CourseTeacherListActivity.this.f43746c.setVisibility(8);
            if (apiResponse.isStatus()) {
                CourseTeacherListActivity.this.m49441v5();
            } else {
                C6518a.m23606k(CourseTeacherListActivity.this, apiResponse.getMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$k */
    public class C12769k implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ CourseManageItem f43769a;

        public C12769k(final CourseManageItem val$item) {
            this.f43769a = val$item;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseTeacherListActivity.this.m49439s5(this.f43769a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$l */
    public class C12770l implements Observer<CourseAuthority> {
        public C12770l() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CourseAuthority courseAuthority) {
            CourseTeacherListActivity.this.m49442w5(courseAuthority);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CourseTeacherListActivity$m */
    public class C12771m implements InterfaceC22118e {
        public C12771m() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            CourseTeacherListActivity.this.initData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        this.f43746c.setVisibility(0);
        this.f43749f.m51101c(this.f43750g.f23564id, this, new C12771m()).observe(this, new C12770l());
        m49441v5();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f43744a = cToolbar;
        cToolbar.getTitleView().setText(getResources().getString(C8207R.string.course_teachers_team_manage));
        this.f43744a.setOnActionClickListener(this.f43757n);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_teachers);
        this.f43745b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        CourseManageAdapter courseManageAdapter = new CourseManageAdapter(this.f43748e, this);
        this.f43747d = courseManageAdapter;
        courseManageAdapter.m49346A(this.f43756m);
        this.f43747d.m49349q(this.f43750g);
        this.f43747d.m49358z(true);
        this.f43745b.setSwipeMenuCreator(this.f43752i);
        this.f43745b.setOnItemClickListener(this.f43754k);
        this.f43745b.setOnItemMenuClickListener(this.f43755l);
        this.f43745b.setAdapter(this.f43747d);
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f43746c = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public C37627i m49433t5(String menu, int backgroundColor) {
        this.f43753j.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f43753j.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: x5 */
    public static void m49434x5(Activity activity, Course course) {
        Intent intent = new Intent(activity, (Class<?>) CourseTeacherListActivity.class);
        C12265d.m47318b().m47322e("course", course);
        activity.startActivity(intent);
    }

    /* renamed from: C5 */
    public final void m49436C5(final CourseManageItem item) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(item.getCourseTeacher().getRole() == 1 ? getResources().getString(C8207R.string.delete_course_teacehr) : getResources().getString(C8207R.string.delete_course_assistant));
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC12766h(item));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC12767i());
        customerDialog.show();
    }

    /* renamed from: n5 */
    public final void m49437n5(CourseManageItem item) {
        Bundle bundle = new Bundle();
        bundle.putString("courseId", this.f43750g.f23564id);
        bundle.putString("classId", "");
        if (item.getType() == 17922) {
            bundle.putInt("memberType", 1);
        } else if (item.getType() == 17923) {
            bundle.putInt("memberType", 2);
        }
        bundle.putBoolean("needVerification", false);
        bundle.putString("title", getResources().getString(C8207R.string.pcenter_notes_group_new_member));
        Intent intent = new Intent(this, (Class<?>) AddStudentActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 8345);
    }

    /* renamed from: s5 */
    public final void m49439s5(CourseManageItem item) {
        this.f43746c.setVisibility(0);
        this.f43749f.m51099a(this.f43750g.f23564id, item.getCourseTeacher().getId(), this, new C12769k(item)).observe(this, new C12768j());
    }

    /* renamed from: u5 */
    public final ArrayList<CommonReceiver> m49440u5(CourseManageItem courseManageItem) {
        ArrayList<CommonReceiver> arrayList = new ArrayList<>();
        if (this.f43748e != null) {
            if (courseManageItem.getType() != 17922) {
                courseManageItem.getType();
            }
            for (CourseManageItem courseManageItem2 : this.f43748e) {
                if (courseManageItem2 != null && courseManageItem2.getCourseTeacher() != null) {
                    C6335d.m22919d().m23008u().mo22935D("getSelectTeach = " + courseManageItem2.getCourseTeacher().getUserId());
                    CommonReceiver commonReceiver = new CommonReceiver();
                    commonReceiver.setId(courseManageItem2.getCourseTeacher().getUserId());
                    arrayList.add(commonReceiver);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: v5 */
    public final void m49441v5() {
        this.f43749f.m51100b(this.f43750g.f23564id, this, new C12760b()).observe(this, new C12759a());
    }

    /* renamed from: w5 */
    public final void m49442w5(CourseAuthority courseAuthority) {
        this.f43751h = courseAuthority;
        this.f43747d.m49351s(courseAuthority);
        this.f43747d.notifyDataSetChanged();
    }

    /* renamed from: A5 */
    public final void m49435A5(int menuPosition, CourseManageItem item) {
        CourseTeacher courseTeacher = item.getCourseTeacher();
        int i11 = this.f43750g.role;
        if (i11 == 1) {
            if (courseTeacher.getRole() == 0) {
                m49444z5(item);
                return;
            } else if (menuPosition == 0) {
                m49444z5(item);
                return;
            } else {
                m49436C5(item);
                return;
            }
        }
        if (i11 == 2) {
            if (courseTeacher.getRole() == 3) {
                if (menuPosition == 0) {
                    m49444z5(item);
                    return;
                } else {
                    m49436C5(item);
                    return;
                }
            }
            if (courseTeacher.getRole() == 1 && !Objects.equals(AccountManager.m97946E().m97969F().getPuid(), courseTeacher.getUserId())) {
                m49444z5(item);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 8345 && resultCode == -1) {
            m49441v5();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_course_teacher_list);
        this.f43750g = (Course) C12265d.m47318b().m47320c("course");
        this.f43749f = (CourseTeacherListModel) new ViewModelProvider(this).get(CourseTeacherListModel.class);
        initView();
        initData();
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

    /* renamed from: q5 */
    public final void m49438q5(CourseManageItem item) {
        C6335d.m22919d().m23008u().mo22935D("addTeacherCommon....");
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        intent.putExtra("onlyChoicePerson", true);
        try {
            jSONObject.put("showContact", 1);
            jSONObject.put("showStructures", 1);
            jSONObject.put("choosePerson", 1);
            jSONObject.put("multiple", 1);
            jSONObject.put("fid", AccountManager.m97946E().m97969F().getFid());
            jSONObject.put("courseId", this.f43750g.f23564id);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22935D("-addTeacherCommon-e" + e11);
        }
        if (item.getType() == 17922) {
            intent.putExtra("memberType", 1);
        } else if (item.getType() == 17923) {
            intent.putExtra("memberType", 2);
        }
        intent.putExtra("jsonValue", jSONObject.toString());
        intent.putExtra("fromCourseAddMember", true);
        intent.putExtra("fid_mu", AccountManager.m97946E().m97969F().getFid());
        SelReceiverModuleActivity.m76960U5(this, intent.getExtras(), 8345);
    }

    /* renamed from: y5 */
    public final void m49443y5(CourseManageItem item) {
        C37762k.m155294d(this, item.getCourseTeacher().getUserId());
    }

    /* renamed from: z5 */
    public final void m49444z5(CourseManageItem item) {
        CourseTeacher courseTeacher = item.getCourseTeacher();
        Course course = this.f43750g;
        if (course.isMirror == 1) {
            String strM164698P2 = C40492a.m164698P2(course.f23564id, courseTeacher.getPersonId());
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(strM164698P2);
            webViewerParams.setUseClientTool(1);
            webViewerParams.setToolbarType(2);
            Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivity(intent);
            return;
        }
        String strM164763e3 = C40492a.m164763e3(this.f43750g.f23564id, courseTeacher.getPersonId(), C37768e.m155323q(this).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f43750g.f23564id));
        WebViewerParams webViewerParams2 = new WebViewerParams();
        webViewerParams2.setUrl(strM164763e3);
        webViewerParams2.setUseClientTool(1);
        webViewerParams2.setToolbarType(2);
        Intent intent2 = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent2.putExtra("webViewerParams", webViewerParams2);
        startActivity(intent2);
    }
}
