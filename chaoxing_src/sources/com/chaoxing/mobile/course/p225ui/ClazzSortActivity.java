package com.chaoxing.mobile.course.p225ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.p225ui.adapter.ClazzSortAdapter;
import com.chaoxing.mobile.course.p225ui.adapter.ItemTouchHelperCallback;
import com.chaoxing.mobile.course.viewmodel.ClazzSortViewModel;
import com.chaoxing.mobile.resource.C21097f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.List;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzSortActivity extends BaseActivity implements CToolbar.InterfaceC8173c, ClazzSortAdapter.InterfaceC11859a {

    /* renamed from: l */
    public static final int f39966l = 1;

    /* renamed from: a */
    public CToolbar f39967a;

    /* renamed from: b */
    public View f39968b;

    /* renamed from: c */
    public RecyclerView f39969c;

    /* renamed from: d */
    public LinearLayoutManager f39970d;

    /* renamed from: e */
    public ClazzSortAdapter f39971e;

    /* renamed from: f */
    public ItemTouchHelper f39972f;

    /* renamed from: g */
    public ClazzSortViewModel f39973g;

    /* renamed from: h */
    public String f39974h;

    /* renamed from: i */
    public int f39975i;

    /* renamed from: j */
    public Observer<List<Clazz>> f39976j = new C11643a();

    /* renamed from: k */
    public Observer<C32518b<DataModel>> f39977k = new C11644b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ClazzSortActivity$a */
    public class C11643a implements Observer<List<Clazz>> {
        public C11643a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Clazz> clazzList) {
            ClazzSortActivity.this.f39968b.setVisibility(8);
            if (clazzList != null) {
                ClazzSortActivity.this.f39971e.notifyDataSetChanged();
            } else {
                C6518a.m23606k(ClazzSortActivity.this, "获取班级列表失败!").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.ClazzSortActivity$b */
    public class C11644b implements Observer<C32518b<DataModel>> {
        public C11644b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel> response) {
            if (response.m132375f()) {
                ClazzSortActivity.this.f39968b.setVisibility(0);
                return;
            }
            ClazzSortActivity.this.f39968b.setVisibility(8);
            if (response.m132376g()) {
                if (response.f125855c.getResult() == 1) {
                    ClazzSortActivity.this.setResult(-1);
                    C21097f.m83252H().m83271K(C8104e.m30969l().m30979m(), ClazzSortActivity.this);
                    ClazzSortActivity.this.finish();
                    return;
                }
                C6518a.m23606k(ClazzSortActivity.this, response.f125855c.getMsg()).m23623s();
                return;
            }
            if (response.m132373d()) {
                C6518a.m23606k(ClazzSortActivity.this, C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* renamed from: W4 */
    private void m44954W4() {
        this.f39967a.setOnActionClickListener(this);
        this.f39971e.m45728s(this);
    }

    /* renamed from: a5 */
    private void m44955a5() {
        this.f39973g.m45935f().observe(this, this.f39976j);
    }

    private void init() {
        this.f39973g = (ClazzSortViewModel) new ViewModelProvider(this).get(ClazzSortViewModel.class);
        this.f39974h = getIntent().getStringExtra("courseid");
        this.f39975i = getIntent().getIntExtra("from", 0);
    }

    private void initData() {
        this.f39968b.setVisibility(0);
        this.f39973g.m45934e(this.f39974h, this);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f39967a = cToolbar;
        cToolbar.setTitle(getResources().getString(C8207R.string.clazz_option_sort));
        this.f39967a.getRightAction().setVisibility(8);
        this.f39968b = findViewById(C8207R.id.pbWait);
        this.f39969c = (RecyclerView) findViewById(C8207R.id.rv_common_record_sort);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f39970d = linearLayoutManager;
        this.f39969c.setLayoutManager(linearLayoutManager);
        ClazzSortAdapter clazzSortAdapter = new ClazzSortAdapter(this, this.f39973g.m45933d(), this.f39975i);
        this.f39971e = clazzSortAdapter;
        this.f39969c.setAdapter(clazzSortAdapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelperCallback(this.f39971e));
        this.f39972f = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.f39969c);
        findViewById(C8207R.id.tv_del).setVisibility(8);
    }

    @Override // com.chaoxing.mobile.course.p225ui.adapter.ClazzSortAdapter.InterfaceC11859a
    /* renamed from: A3 */
    public void mo44956A3(ClazzSortAdapter.ClazzViewHolder holder) {
        this.f39972f.startDrag(holder);
    }

    /* renamed from: X4 */
    public final void m44957X4() {
        this.f39973g.m45936g(this.f39974h).observe(this, this.f39977k);
    }

    @Override // com.chaoxing.mobile.course.p225ui.adapter.ClazzSortAdapter.InterfaceC11859a
    /* renamed from: i */
    public void mo44958i() {
        this.f39967a.getRightAction().setVisibility(0);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View view) {
        if (view == this.f39967a.getLeftAction()) {
            onBackPressed();
        } else if (view == this.f39967a.getRightAction()) {
            m44957X4();
        }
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
        setContentView(C8207R.layout.activity_common_sort);
        init();
        initView();
        m44955a5();
        m44954W4();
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
