package com.chaoxing.mobile.study.home.education;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.education.SelectEducationStageActivity;
import com.chaoxing.mobile.study.home.education.adapter.EducationStageAdapter;
import com.chaoxing.mobile.study.home.education.bean.Education;
import com.chaoxing.mobile.study.home.education.bean.EducationStage;
import com.chaoxing.mobile.study.home.education.viewmodel.EducationManager;
import com.chaoxing.mobile.study.home.education.viewmodel.EducationStageViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.List;
import m30.InterfaceC37621c;
import p1119yd.C41628a;
import p584ft.C33149i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SelectEducationStageActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f81599a;

    /* renamed from: b */
    public View f81600b;

    /* renamed from: c */
    public SwipeRecyclerView f81601c;

    /* renamed from: d */
    public EducationStageAdapter f81602d;

    /* renamed from: e */
    public EducationStageViewModel f81603e;

    /* renamed from: f */
    public Observer<List<Object>> f81604f = new C22126a();

    /* renamed from: g */
    public CToolbar.InterfaceC8173c f81605g = new CToolbar.InterfaceC8173c() { // from class: pm.b
        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public final void onActionClick(CToolbar cToolbar, View view) {
            SelectEducationStageActivity.m88124U4(this.f142238a, cToolbar, view);
        }
    };

    /* renamed from: h */
    public InterfaceC37621c f81606h = new C22127b();

    /* renamed from: i */
    public GridLayoutManager.SpanSizeLookup f81607i = new C22128c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.education.SelectEducationStageActivity$a */
    public class C22126a implements Observer<List<Object>> {
        public C22126a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> dataList) {
            SelectEducationStageActivity.this.m88129f5();
            SelectEducationStageActivity.this.f81603e.m88164h(EducationManager.m88146f().m88149g());
            SelectEducationStageActivity.this.f81602d.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.education.SelectEducationStageActivity$b */
    public class C22127b implements InterfaceC37621c {
        public C22127b() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int adapterPosition) {
            SelectEducationStageActivity.this.f81599a.getRightAction().setVisibility(0);
            List<Object> listM88159c = SelectEducationStageActivity.this.f81603e.m88159c();
            int i11 = 0;
            while (i11 < listM88159c.size()) {
                Object obj = listM88159c.get(i11);
                if (obj instanceof Education) {
                    ((Education) obj).setSelected(i11 == adapterPosition);
                }
                i11++;
            }
            SelectEducationStageActivity.this.f81602d.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.education.SelectEducationStageActivity$c */
    public class C22128c extends GridLayoutManager.SpanSizeLookup {
        public C22128c() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            return SelectEducationStageActivity.this.f81603e.m88162f(position) instanceof EducationStage ? 3 : 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m88129f5() {
        this.f81600b.setVisibility(8);
    }

    /* renamed from: g5 */
    private void m88130g5() {
        this.f81599a.setOnActionClickListener(this.f81605g);
    }

    /* renamed from: h5 */
    private void m88131h5() {
        this.f81600b.setVisibility(0);
    }

    /* renamed from: i5 */
    public static void m88132i5(Context context) {
        context.startActivity(new Intent(context, (Class<?>) SelectEducationStageActivity.class));
    }

    private void init() {
        this.f81603e = (EducationStageViewModel) new ViewModelProvider(this).get(EducationStageViewModel.class);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f81599a = cToolbar;
        cToolbar.setTitle("选择学段");
        this.f81599a.getRightAction().setText(C7649b.f24733I);
        this.f81599a.getRightAction().setVisibility(8);
        this.f81600b = findViewById(C8207R.id.view_loading);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_education_stage);
        this.f81601c = swipeRecyclerView;
        swipeRecyclerView.m131410c(m88135e5());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        gridLayoutManager.setSpanSizeLookup(this.f81607i);
        this.f81601c.setLayoutManager(gridLayoutManager);
        this.f81601c.addItemDecoration(new EducationItemDecoration(3, (int) C6514d.m23592a(this, 15.0f), (int) C6514d.m23592a(this, 15.0f)));
        this.f81601c.setOnItemClickListener(this.f81606h);
        EducationStageAdapter educationStageAdapter = new EducationStageAdapter(this, this.f81603e.m88159c());
        this.f81602d = educationStageAdapter;
        this.f81601c.setAdapter(educationStageAdapter);
    }

    /* renamed from: j5 */
    private void m88133j5() {
        this.f81603e.m88160d().observe(this, this.f81604f);
    }

    /* renamed from: c5 */
    public final void m88134c5() {
        final Education educationM88163g = this.f81603e.m88163g();
        if (educationM88163g == null) {
            return;
        }
        this.f81603e.m88158b(educationM88163g.getEducationId()).observe(this, new Observer() { // from class: pm.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelectEducationStageActivity.m88123T4(this.f142236a, educationM88163g, (C32518b) obj);
            }
        });
    }

    /* renamed from: e5 */
    public final View m88135e5() {
        TextView textView = new TextView(this);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(2, 13.0f);
        textView.setTextColor(Color.parseColor("#999999"));
        int iM134608b = C33149i.m134608b(this, 15);
        textView.setPadding(iM134608b, iM134608b, iM134608b, C33149i.m134608b(this, 8));
        textView.setText("选择学段后可以为您展示更精准的内容");
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T4 */
    public static /* synthetic */ void m88123T4(SelectEducationStageActivity selectEducationStageActivity, Education education, C32518b c32518b) {
        T t11;
        selectEducationStageActivity.getClass();
        if (c32518b.m132375f()) {
            selectEducationStageActivity.m88131h5();
            return;
        }
        selectEducationStageActivity.m88129f5();
        if (c32518b.m132373d()) {
            C6518a.m23606k(selectEducationStageActivity, C41628a.m168537a(c32518b.f125856d)).m23623s();
            return;
        }
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0) {
            if (((DataModel) t11).getResult() == 1) {
                if (((DataModel) c32518b.f125855c).getData() != null) {
                    education = (Education) ((DataModel) c32518b.f125855c).getData();
                }
                EducationManager.m88146f().m88154l(education);
                selectEducationStageActivity.onBackPressed();
                return;
            }
            C6518a.m23606k(selectEducationStageActivity, ((DataModel) c32518b.f125855c).getMsg()).m23623s();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m88124U4(SelectEducationStageActivity selectEducationStageActivity, CToolbar cToolbar, View view) {
        selectEducationStageActivity.getClass();
        if (view == cToolbar.getLeftAction()) {
            selectEducationStageActivity.onBackPressed();
        } else if (view == cToolbar.getRightAction()) {
            selectEducationStageActivity.m88134c5();
        }
    }

    private void initData() {
        m88131h5();
        this.f81603e.m88161e();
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
        setContentView(C8207R.layout.activity_main_education_stage);
        init();
        initView();
        m88133j5();
        m88130g5();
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
