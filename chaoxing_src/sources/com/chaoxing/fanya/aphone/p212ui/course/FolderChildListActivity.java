package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.aphone.C6930c;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import okhttp3.ResponseBody;
import p1063wv.C41243d;
import p584ft.C33154n;
import p684jg.InterfaceC35144c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FolderChildListActivity extends BaseActivity {

    /* renamed from: B */
    public static final int f22484B = 34406;

    /* renamed from: a */
    public CourseArgs f22486a;

    /* renamed from: c */
    public String f22488c;

    /* renamed from: d */
    public String f22489d;

    /* renamed from: e */
    public int f22490e;

    /* renamed from: g */
    public String f22492g;

    /* renamed from: h */
    public String f22493h;

    /* renamed from: i */
    public String f22494i;

    /* renamed from: j */
    public boolean f22495j;

    /* renamed from: k */
    public int f22496k;

    /* renamed from: l */
    public boolean f22497l;

    /* renamed from: o */
    public String f22500o;

    /* renamed from: p */
    public TextView f22501p;

    /* renamed from: q */
    public View f22502q;

    /* renamed from: r */
    public CToolbar f22503r;

    /* renamed from: u */
    public CourseListAdapter f22506u;

    /* renamed from: w */
    public int f22508w;

    /* renamed from: x */
    public String f22509x;

    /* renamed from: b */
    public String f22487b = "";

    /* renamed from: f */
    public String f22491f = "";

    /* renamed from: m */
    public int f22498m = 1;

    /* renamed from: n */
    public int f22499n = 36864;

    /* renamed from: s */
    public List<Resource> f22504s = new ArrayList();

    /* renamed from: t */
    public List<Course> f22505t = new ArrayList();

    /* renamed from: v */
    public boolean f22507v = false;

    /* renamed from: y */
    public CToolbar.InterfaceC8173c f22510y = new C7100a();

    /* renamed from: z */
    public View.OnClickListener f22511z = new ViewOnClickListenerC7101b();

    /* renamed from: A */
    public C21097f.g0 f22485A = new C7103d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.FolderChildListActivity$a */
    public class C7100a implements CToolbar.InterfaceC8173c {
        public C7100a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == toolbar.getLeftAction()) {
                FolderChildListActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.FolderChildListActivity$b */
    public class ViewOnClickListenerC7101b implements View.OnClickListener {
        public ViewOnClickListenerC7101b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.btn_quote) {
                FolderChildListActivity.this.m26275i5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.FolderChildListActivity$c */
    public class C7102c implements C6930c.a {
        public C7102c() {
        }

        @Override // com.chaoxing.fanya.aphone.C6930c.a
        /* renamed from: a */
        public void mo25616a(List<Resource> chooseList) {
            FolderChildListActivity.this.f22504s.clear();
            FolderChildListActivity.this.f22504s.addAll(chooseList);
            FolderChildListActivity.this.m26271n5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.FolderChildListActivity$d */
    public class C7103d implements C21097f.g0 {
        public C7103d() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        /* renamed from: a */
        public void mo26204a(List<Resource> courseList) {
            FolderChildListActivity.this.f22505t.clear();
            Iterator<Resource> it = C21097f.m83252H().m83264C().iterator();
            while (it.hasNext()) {
                Object objM82675A = ResourceClassBridge.m82675A(it.next());
                if (objM82675A instanceof Course) {
                    FolderChildListActivity.this.f22505t.add((Course) objM82675A);
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.g0
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.FolderChildListActivity$e */
    public class ViewOnClickListenerC7104e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f22516a;

        public ViewOnClickListenerC7104e(final CustomerDialog val$dialog) {
            this.f22516a = val$dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws NoSuchAlgorithmException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FolderChildListActivity.this.m26274h5();
            this.f22516a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.FolderChildListActivity$f */
    public class ViewOnClickListenerC7105f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f22518a;

        public ViewOnClickListenerC7105f(final CustomerDialog val$dialog) {
            this.f22518a = val$dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6930c.m25609d();
            FolderChildListActivity.this.f22504s.clear();
            this.f22518a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.FolderChildListActivity$g */
    public class C7106g implements InterfaceC37621c {
        public C7106g() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            ((CheckBox) itemView.findViewById(C8207R.id.cb_selector)).setChecked(!r1.isChecked());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.FolderChildListActivity$h */
    public class C7107h implements Observer<C32518b<CourseBaseResponse>> {
        public C7107h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                FolderChildListActivity.this.f22502q.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                FolderChildListActivity.this.f22502q.setVisibility(8);
                if (apiResponse.f125855c.isStatus()) {
                    if (apiResponse.f125855c != null) {
                        C6518a.m23606k(FolderChildListActivity.this, "引用成功！\n可至引用课程的资料模块查看").m23623s();
                        return;
                    }
                    return;
                }
                C6518a.m23606k(FolderChildListActivity.this, apiResponse.f125855c.getMsg()).m23623s();
                return;
            }
            if (apiResponse.m132373d()) {
                FolderChildListActivity.this.f22502q.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.FolderChildListActivity$i */
    public class C7108i extends AbstractC33340c<CourseBaseResponse> {
        public C7108i() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CourseBaseResponse.class);
        }
    }

    /* renamed from: e5 */
    private String m26269e5() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < this.f22504s.size(); i11++) {
            if (i11 == this.f22504s.size() - 1) {
                stringBuffer.append(this.f22504s.get(i11).getDataId() + "");
            } else {
                stringBuffer.append(this.f22504s.get(i11).getDataId() + ",");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: f5 */
    private void m26270f5(View view, CustomerDialog dialog) {
        this.f22503r.getTitleView().setText("选择课程");
        Button button = (Button) view.findViewById(C8207R.id.btnOk);
        button.setText(C7649b.f24733I);
        button.setOnClickListener(new ViewOnClickListenerC7104e(dialog));
        Button button2 = (Button) view.findViewById(C8207R.id.btnCancel);
        button2.setText(EditorForHtmlFragment.f41743O1);
        button2.setOnClickListener(new ViewOnClickListenerC7105f(dialog));
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C8207R.id.rv_course);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f22506u = new CourseListAdapter(this, this.f22505t);
        swipeRecyclerView.setOnItemClickListener(new C7106g());
        swipeRecyclerView.setAdapter(this.f22506u);
    }

    private void initView() {
        this.f22503r = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f22501p = (TextView) findViewById(C8207R.id.btn_quote);
        this.f22502q = findViewById(C8207R.id.loading_view);
        CourseArgs courseArgs = (CourseArgs) getIntent().getParcelableExtra("courseArgs");
        this.f22486a = courseArgs;
        if (courseArgs == null) {
            finish();
            return;
        }
        this.f22488c = courseArgs.getCourseId();
        this.f22489d = this.f22486a.getClazzId();
        this.f22490e = this.f22486a.getClazzState();
        this.f22491f = this.f22486a.getMicroTopicId();
        this.f22493h = this.f22486a.getRootId();
        this.f22492g = this.f22486a.getPersonId();
        this.f22494i = this.f22486a.getTitle();
        this.f22495j = this.f22486a.isTeacher();
        this.f22498m = this.f22486a.getJustShow();
        this.f22499n = this.f22486a.getSelectMode();
        this.f22507v = this.f22486a.isShowQuoteButton();
        this.f22496k = this.f22486a.getIsMirror();
        this.f22497l = this.f22486a.isBusiness();
        this.f22508w = this.f22486a.getMappingCourse();
        this.f22509x = this.f22486a.getUnitId();
        if (this.f22507v) {
            this.f22501p.setVisibility(0);
            this.f22501p.setOnClickListener(this.f22511z);
        } else {
            this.f22501p.setVisibility(8);
        }
        if (this.f22495j) {
            this.f22500o = this.f22486a.getCourseName();
            this.f22503r.setVisibility(8);
        } else {
            this.f22503r.getTitleView().setText(this.f22494i);
        }
        this.f22503r.getLeftAction().setContentDescription(getString(C8207R.string.accessibility_back_content_description));
        this.f22503r.setOnActionClickListener(this.f22510y);
        m26272c5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m26271n5() {
        if (this.f22505t.isEmpty()) {
            m26276j5();
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.dialog_select_course_content_view, (ViewGroup) null, false);
        m26270f5(viewInflate, customerDialog);
        customerDialog.setContentView(viewInflate);
        customerDialog.show();
    }

    /* renamed from: c5 */
    public final void m26272c5() {
        TeacherCourseDataFragment teacherCourseDataFragmentM26952La;
        if (!this.f22495j) {
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.frameLayout, StudentCourseDataFragment.m26537R9(this.f22488c, this.f22489d, this.f22493h, this.f22487b, 1, this.f22492g, this.f22490e, this.f22491f)).commit();
            return;
        }
        boolean z11 = true;
        if (this.f22498m == 1) {
            this.f22486a.setRootId(this.f22493h);
            this.f22486a.setSearchKey("");
            this.f22486a.setmNextPage(1);
            this.f22486a.setShowQuoteButton(this.f22507v);
            teacherCourseDataFragmentM26952La = TeacherCourseDataFragment.m26952La(this.f22486a);
            teacherCourseDataFragmentM26952La.m27040jb(this.f22499n);
            teacherCourseDataFragmentM26952La.m27037gb(this.f22498m);
        } else {
            this.f22486a.setRootId(this.f22493h);
            this.f22486a.setSearchKey("");
            this.f22486a.setmNextPage(1);
            this.f22486a.setUnitId(this.f22509x);
            this.f22486a.setIsMirror(this.f22496k);
            CourseArgs courseArgs = this.f22486a;
            if (!this.f22497l && this.f22496k != 1) {
                z11 = false;
            }
            courseArgs.setBusiness(z11);
            teacherCourseDataFragmentM26952La = TeacherCourseDataFragment.m26952La(this.f22486a);
            teacherCourseDataFragmentM26952La.m27040jb(this.f22499n);
        }
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.frameLayout, teacherCourseDataFragmentM26952La).commit();
    }

    /* renamed from: h5 */
    public final void m26274h5() throws NoSuchAlgorithmException {
        Course courseM26108o = this.f22506u.m26108o();
        if (courseM26108o == null) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132429a().m135176k(new C7108i()).m135168c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154178r1(courseM26108o.f23564id, AccountManager.m97946E().m97969F().getPuid(), m26269e5(), C33154n.m134641f(courseM26108o.f23564id + "&" + AccountManager.m97946E().m97969F().getPuid() + InterfaceC35144c.f132714f), "copyData").observe(this, new C7107h());
    }

    /* renamed from: i5 */
    public final void m26275i5() {
        C6930c.m25607b(this, this.f22493h, this.f22488c, this.f22500o, true, "资料", 1, 36865, false, this.f22496k, new C7102c());
    }

    /* renamed from: j5 */
    public final void m26276j5() {
        if (this.f22505t.isEmpty()) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24879v("未检测到引用课程，请至首页课程模块新建课程");
            customerDialog.m24869N(C7649b.f24733I, null);
            customerDialog.show();
        }
    }

    /* renamed from: l5 */
    public void m26277l5(boolean enable) {
        if (enable) {
            this.f22501p.setTextColor(getResources().getColor(C8207R.color.white));
            this.f22501p.setBackgroundColor(getResources().getColor(C8207R.color.chaoxing_blue));
            this.f22501p.setOnClickListener(this.f22511z);
        } else {
            this.f22501p.setTextColor(getResources().getColor(C25727R.color.gray_b2b2b2));
            this.f22501p.setBackgroundColor(getResources().getColor(C25727R.color.bg_color_f5f6f8));
            this.f22501p.setOnClickListener(null);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g5 */
    public final void m26273g5() {
        C21097f.m83252H().m83269I(this);
        C21097f.m83252H().m83283W(this.f22485A);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 34406 && resultCode == -1 && this.f22499n == 36865 && this.f22498m != 0) {
            setResult(-1);
            finish();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_folder_child_layout);
        initView();
        m26273g5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C21097f.m83252H().m83276P(this.f22485A);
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
}
