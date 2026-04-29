package com.chaoxing.mobile.course.p225ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.p225ui.adapter.ClazzAssignSelectAdapter;
import com.chaoxing.mobile.course.viewmodel.ClazzAssignSelectViewModel;
import com.chaoxing.mobile.fanya.CourseManageItem;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzAssignSelectActivity extends BaseActivity implements CToolbar.InterfaceC8173c, ClazzAssignSelectAdapter.InterfaceC11856c {

    /* renamed from: a */
    public CToolbar f39954a;

    /* renamed from: b */
    public View f39955b;

    /* renamed from: c */
    public RecyclerView f39956c;

    /* renamed from: d */
    public ClazzAssignSelectAdapter f39957d;

    /* renamed from: e */
    public ClazzAssignSelectViewModel f39958e;

    /* renamed from: f */
    public String f39959f;

    /* renamed from: g */
    public String f39960g;

    /* renamed from: h */
    public ArrayList<String> f39961h;

    /* renamed from: i */
    public Observer<List<CourseManageItem>> f39962i = new C11642c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ClazzAssignSelectActivity$a */
    public class C11640a implements InterfaceC22118e {
        public C11640a() {
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            ClazzAssignSelectActivity.this.initData();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ClazzAssignSelectActivity$b */
    public class C11641b implements Observer<C32518b<Result>> {
        public C11641b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                ClazzAssignSelectActivity.this.f39955b.setVisibility(0);
                return;
            }
            ClazzAssignSelectActivity.this.f39955b.setVisibility(8);
            Result result = response.f125855c;
            if (result != null && result.getStatus() == 1) {
                C6518a.m23606k(ClazzAssignSelectActivity.this, "分配成功").m23623s();
                ClazzAssignSelectActivity.this.setResult(-1);
                ClazzAssignSelectActivity.this.finish();
                return;
            }
            C6518a.m23606k(ClazzAssignSelectActivity.this, "分配失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ClazzAssignSelectActivity$c */
    public class C11642c implements Observer<List<CourseManageItem>> {
        public C11642c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<CourseManageItem> courseManageItems) {
            ClazzAssignSelectActivity.this.f39955b.setVisibility(8);
            if (courseManageItems != null) {
                ClazzAssignSelectActivity.this.f39958e.m45926l(ClazzAssignSelectActivity.this.f39961h);
                ClazzAssignSelectActivity.this.m44949g5();
            } else {
                C6518a.m23606k(ClazzAssignSelectActivity.this, "获取教师失败！").m23623s();
            }
            ClazzAssignSelectActivity.this.f39957d.notifyDataSetChanged();
        }
    }

    /* renamed from: c5 */
    private void m44944c5() {
        this.f39954a.setOnActionClickListener(this);
        this.f39957d.m45722s(this);
    }

    /* renamed from: h5 */
    private void m44945h5() {
        this.f39958e.m45925k().observe(this, this.f39962i);
    }

    private void init() {
        this.f39958e = (ClazzAssignSelectViewModel) new ViewModelProvider(this).get(ClazzAssignSelectViewModel.class);
        this.f39959f = getIntent().getStringExtra("courseid");
        this.f39960g = getIntent().getStringExtra("clazzid");
        this.f39961h = getIntent().getStringArrayListExtra("selectids");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        this.f39955b.setVisibility(0);
        this.f39958e.m45921g(this.f39959f, this, new C11640a());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f39954a = cToolbar;
        cToolbar.setTitle(getResources().getString(C8207R.string.clazz_allocation));
        this.f39954a.getLeftAction2().setClickable(true);
        this.f39954a.getLeftAction2().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        this.f39954a.getRightAction().setClickable(true);
        this.f39954a.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        this.f39955b = findViewById(C8207R.id.pbWait);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_clazz_assign);
        this.f39956c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ClazzAssignSelectAdapter clazzAssignSelectAdapter = new ClazzAssignSelectAdapter(this, this.f39958e.m45924j(), this.f39958e.m45923i());
        this.f39957d = clazzAssignSelectAdapter;
        this.f39956c.setAdapter(clazzAssignSelectAdapter);
    }

    /* renamed from: e5 */
    public final void m44947e5() {
        this.f39955b.setVisibility(0);
        this.f39958e.m45920f(this.f39960g).observe(this, new C11641b());
    }

    /* renamed from: f5 */
    public final void m44948f5() {
        this.f39958e.m45927m();
        m44949g5();
        this.f39957d.notifyDataSetChanged();
    }

    /* renamed from: g5 */
    public final void m44949g5() {
        this.f39954a.getLeftAction2().setVisibility(0);
        if (this.f39958e.m45928n()) {
            this.f39954a.getLeftAction2().setText(C8207R.string.grouplist_CancelAll);
        } else {
            this.f39954a.getLeftAction2().setText(C8207R.string.grouplist_SelectAll);
        }
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (view == this.f39954a.getLeftAction()) {
            onBackPressed();
        } else if (view == this.f39954a.getRightAction()) {
            m44947e5();
        } else if (view == this.f39954a.getLeftAction2()) {
            m44948f5();
        }
    }

    @Override // com.chaoxing.mobile.course.p225ui.adapter.ClazzAssignSelectAdapter.InterfaceC11856c
    /* renamed from: a */
    public void mo44946a(View view, int position) {
        m44949g5();
        this.f39957d.notifyDataSetChanged();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_clazz_assign_select);
        init();
        initView();
        m44944c5();
        m44945h5();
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
}
