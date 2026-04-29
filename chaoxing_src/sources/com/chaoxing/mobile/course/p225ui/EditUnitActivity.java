package com.chaoxing.mobile.course.p225ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.p225ui.adapter.UnitEditAdapter;
import com.chaoxing.mobile.course.viewmodel.EditUnitViewModel;
import com.chaoxing.mobile.study.model.Data;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditUnitActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f40150a;

    /* renamed from: b */
    public View f40151b;

    /* renamed from: c */
    public SwipeRecyclerView f40152c;

    /* renamed from: d */
    public EditUnitViewModel f40153d;

    /* renamed from: e */
    public UnitEditAdapter f40154e;

    /* renamed from: f */
    public List<CourseUnit> f40155f = new ArrayList();

    /* renamed from: g */
    public UnitEditAdapter.InterfaceC11921g f40156g = new C11696a();

    /* renamed from: h */
    public CToolbar.InterfaceC8173c f40157h = new C11698c();

    /* renamed from: i */
    public Observer<Data> f40158i = new C11699d();

    /* renamed from: j */
    public Observer<Data> f40159j = new C11700e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.EditUnitActivity$a */
    public class C11696a implements UnitEditAdapter.InterfaceC11921g {
        public C11696a() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.UnitEditAdapter.InterfaceC11921g
        /* renamed from: b */
        public void mo45172b(CourseUnit item) {
            EditUnitActivity.this.m45169h5(item);
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.UnitEditAdapter.InterfaceC11921g
        /* renamed from: a */
        public void mo45171a(String newName, CourseUnit item) {
            if (!C26117w.m106852d(item.getUnitName(), newName)) {
                item.setUnitName(newName);
                if (EditUnitActivity.this.f40155f.contains(item)) {
                    EditUnitActivity.this.f40155f.remove(item);
                }
                EditUnitActivity.this.f40155f.add(item);
                EditUnitActivity.this.f40153d.m46056m(EditUnitActivity.this.f40155f);
                EditUnitActivity.this.m45168g5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.EditUnitActivity$b */
    public class DialogInterfaceOnClickListenerC11697b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CourseUnit f40161a;

        public DialogInterfaceOnClickListenerC11697b(final CourseUnit val$item) {
            this.f40161a = val$item;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            EditUnitActivity.this.f40151b.setVisibility(0);
            EditUnitActivity.this.f40153d.m46048e(EditUnitActivity.this, this.f40161a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.EditUnitActivity$c */
    public class C11698c implements CToolbar.InterfaceC8173c {
        public C11698c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == EditUnitActivity.this.f40150a.getLeftAction()) {
                EditUnitActivity.this.onBackPressed();
            } else if (view == EditUnitActivity.this.f40150a.getRightAction()) {
                EditUnitActivity.this.m45170i5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.EditUnitActivity$d */
    public class C11699d implements Observer<Data> {
        public C11699d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Data data) {
            if (data != null) {
                if (data.getResult() != 1) {
                    C6518a.m23606k(EditUnitActivity.this, data.getErrorMsg()).m23623s();
                    return;
                }
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("list", (ArrayList) EditUnitActivity.this.f40153d.m46054k());
                EditUnitActivity.this.setResult(-1, intent);
                EditUnitActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.EditUnitActivity$e */
    public class C11700e implements Observer<Data> {
        public C11700e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Data data) {
            EditUnitActivity.this.f40151b.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                return;
            }
            EditUnitActivity.this.f40154e.notifyDataSetChanged();
        }
    }

    /* renamed from: f5 */
    private void m45166f5() {
        this.f40150a.setOnActionClickListener(this.f40157h);
        this.f40154e.m45859q(this.f40156g);
    }

    private void init() {
        this.f40153d = (EditUnitViewModel) new ViewModelProvider(this).get(EditUnitViewModel.class);
        Course course = (Course) getIntent().getParcelableExtra("course");
        CourseUnit courseUnit = (CourseUnit) getIntent().getParcelableExtra("unit");
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("list");
        this.f40153d.m46057n(course);
        this.f40153d.m46058o(courseUnit);
        this.f40153d.m46059p(parcelableArrayListExtra);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f40150a = cToolbar;
        cToolbar.setOnActionClickListener(this.f40157h);
        this.f40150a.getTitleView().setText(getResources().getString(C8207R.string.edit));
        this.f40150a.getRightAction().setText(C8207R.string.positive);
        this.f40150a.getRightAction().setTextColor(ContextCompat.getColor(this, C25727R.color.color_999999));
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f40151b = viewFindViewById;
        viewFindViewById.setVisibility(8);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_unit);
        this.f40152c = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        UnitEditAdapter unitEditAdapter = new UnitEditAdapter(this, this.f40153d.m46054k());
        this.f40154e = unitEditAdapter;
        this.f40152c.setAdapter(unitEditAdapter);
    }

    /* renamed from: j5 */
    private void m45167j5() {
        this.f40153d.m46051h().observe(this, this.f40159j);
        this.f40153d.m46053j().observe(this, this.f40158i);
    }

    /* renamed from: g5 */
    public final void m45168g5() {
        if (this.f40155f.isEmpty()) {
            return;
        }
        this.f40150a.getRightAction().setVisibility(0);
        this.f40150a.getRightAction().setTextColor(ContextCompat.getColor(this, C8207R.color.chaoxing_blue));
    }

    /* renamed from: h5 */
    public final void m45169h5(CourseUnit item) {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B(getResources().getString(C8207R.string.delete_unit_tips));
        dialogC8106g.m31023H(getResources().getString(C8207R.string.cancel), null);
        dialogC8106g.m31028M(getResources().getString(C25727R.string.delete), new DialogInterfaceOnClickListenerC11697b(item));
        dialogC8106g.show();
    }

    /* renamed from: i5 */
    public final void m45170i5() {
        if (this.f40155f.isEmpty()) {
            return;
        }
        this.f40153d.m46049f(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("list", (ArrayList) this.f40153d.m46054k());
        setResult(0, intent);
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onSwipeToCloseBefore() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("list", (ArrayList) this.f40153d.m46054k());
        setResult(0, intent);
        super.onSwipeToCloseBefore();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_edit_unit);
        init();
        initView();
        m45166f5();
        m45167j5();
        NBSAppInstrumentation.activityCreateEndIns();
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
