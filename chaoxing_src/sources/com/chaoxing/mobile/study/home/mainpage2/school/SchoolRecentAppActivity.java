package com.chaoxing.mobile.study.home.mainpage2.school;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.school.C22479a;
import com.chaoxing.mobile.study.home.mainpage2.school.SchoolRecentAppActivity;
import com.chaoxing.mobile.study.home.mainpage2.school.adapter.SchoolRecentAppAdapter;
import com.chaoxing.mobile.study.home.mainpage2.school.viewmodel.SchoolRecentAppViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolRecentAppActivity extends BaseActivity implements C22479a.a, View.OnClickListener {

    /* renamed from: a */
    public CToolbar f82918a;

    /* renamed from: b */
    public SwipeRecyclerView f82919b;

    /* renamed from: c */
    public TextView f82920c;

    /* renamed from: d */
    public TextView f82921d;

    /* renamed from: e */
    public SchoolRecentAppAdapter f82922e;

    /* renamed from: f */
    public SchoolRecentAppViewModel f82923f;

    private void init() {
        m89717h5(false);
        m89718i5();
        m89709a5();
        initData();
    }

    /* renamed from: a5 */
    private void m89709a5() {
        this.f82923f.m89778b().observe(this, new Observer() { // from class: nn.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f140353a.m89714c5((List) obj);
            }
        });
    }

    /* renamed from: g5 */
    private void m89710g5(boolean isDeleteMode) {
        this.f82923f.m89780d().clear();
        this.f82922e.m89762r(isDeleteMode);
        m89717h5(isDeleteMode);
        m89716f5();
    }

    private void initData() {
        this.f82923f.m89779c();
    }

    private void initView() {
        this.f82918a = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f82919b = (SwipeRecyclerView) findViewById(C8207R.id.rv_recent_app);
        this.f82920c = (TextView) findViewById(C8207R.id.tv_recent_app_empty);
        this.f82921d = (TextView) findViewById(C8207R.id.tv_delete);
        this.f82918a.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: nn.f
            @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
            public final void onActionClick(CToolbar cToolbar, View view) {
                this.f140354a.m89715e5(cToolbar, view);
            }
        });
        this.f82919b.setOnItemClickListener(new InterfaceC37621c() { // from class: nn.g
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view, int i11) {
                this.f140355a.m89713b5(view, i11);
            }
        });
        this.f82921d.setOnClickListener(this);
        C22479a.m89746h().m89747d(this);
    }

    /* renamed from: l5 */
    public static void m89711l5(Context context) {
        context.startActivity(new Intent(context, (Class<?>) SchoolRecentAppActivity.class));
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.school.C22479a.a
    /* renamed from: C7 */
    public void mo89712C7() {
        this.f82923f.m89779c();
    }

    /* renamed from: b5 */
    public final void m89713b5(View view, int adapterPosition) {
        Resource resourceM89758n = this.f82922e.m89758n(adapterPosition);
        if (resourceM89758n == null) {
            return;
        }
        if (!this.f82922e.m89760p()) {
            new C21234p().m83857i(this, this, resourceM89758n);
            C22479a.m89746h().m89748e(resourceM89758n);
        } else {
            this.f82923f.m89781e(resourceM89758n);
            this.f82922e.notifyDataSetChanged();
            m89717h5(true);
            m89716f5();
        }
    }

    /* renamed from: c5 */
    public final void m89714c5(List<Resource> resourceList) {
        this.f82922e.m89761q(resourceList);
        this.f82920c.setVisibility((resourceList == null || resourceList.isEmpty()) ? 0 : 8);
        m89710g5(false);
    }

    /* renamed from: f5 */
    public final void m89716f5() {
        boolean zIsEmpty = this.f82923f.m89780d().isEmpty();
        this.f82921d.setEnabled(!zIsEmpty);
        this.f82921d.setBackgroundColor(!zIsEmpty ? -50384 : -25706);
        this.f82921d.setVisibility(this.f82922e.m89760p() ? 0 : 8);
    }

    /* renamed from: h5 */
    public final void m89717h5(boolean isDeleteMode) {
        this.f82918a.setTitle("我的应用");
        if (isDeleteMode) {
            this.f82918a.getRightAction().setActionText(String.format("确定(%d)", Integer.valueOf(this.f82923f.m89780d().size())));
            this.f82918a.getRightAction().setTextColor(-16737793);
            this.f82918a.getRightAction().setEnabled(false);
        } else {
            this.f82918a.getRightAction().setActionText("编辑");
            this.f82918a.getRightAction().setTextColor(-16737793);
            ActionView rightAction = this.f82918a.getRightAction();
            SchoolRecentAppAdapter schoolRecentAppAdapter = this.f82922e;
            rightAction.setEnabled(schoolRecentAppAdapter != null && schoolRecentAppAdapter.getItemCount() > 0);
        }
    }

    /* renamed from: i5 */
    public final void m89718i5() {
        this.f82919b.setLayoutManager(new GridLayoutManager(this, 4));
        SchoolRecentAppAdapter schoolRecentAppAdapter = new SchoolRecentAppAdapter(this.f82923f.m89780d());
        this.f82922e = schoolRecentAppAdapter;
        this.f82919b.setAdapter(schoolRecentAppAdapter);
    }

    /* renamed from: j5 */
    public final void m89719j5() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31017B("确认删除吗？");
        dialogC8106g.m31023H(EditorForHtmlFragment.f41743O1, null);
        dialogC8106g.m31028M("删除", new DialogInterface.OnClickListener() { // from class: nn.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                SchoolRecentAppActivity.m89708X4(this.f140352a, dialogInterface, i11);
            }
        });
        dialogC8106g.show();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f82922e.m89760p()) {
            m89710g5(false);
        } else {
            super.onBackPressed();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m89708X4(SchoolRecentAppActivity schoolRecentAppActivity, DialogInterface dialogInterface, int i11) {
        schoolRecentAppActivity.getClass();
        C22479a.m89746h().m89750g(new ArrayList(schoolRecentAppActivity.f82923f.m89780d()));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m89715e5(CToolbar cToolbar, View view) {
        if (view == cToolbar.getLeftAction()) {
            onBackPressed();
        } else if (view == cToolbar.getRightAction()) {
            m89710g5(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f82921d) {
            m89719j5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_school_supply_station_recent_app);
        this.f82923f = (SchoolRecentAppViewModel) new ViewModelProvider(this).get(SchoolRecentAppViewModel.class);
        initView();
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C22479a.m89746h().m89752j(this);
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
