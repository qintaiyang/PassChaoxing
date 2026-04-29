package com.chaoxing.mobile.course.p225ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.p225ui.adapter.CourseUnitListAdapter;
import com.chaoxing.mobile.resource.bean.CourseUnitDataList;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCourseUnitListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseUnitListActivity.kt\ncom/chaoxing/mobile/course/ui/CourseUnitListActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1878#2,3:97\n*S KotlinDebug\n*F\n+ 1 CourseUnitListActivity.kt\ncom/chaoxing/mobile/course/ui/CourseUnitListActivity\n*L\n59#1:97,3\n*E\n"})
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class CourseUnitListActivity extends BaseActivity {

    /* renamed from: f */
    @NotNull
    public static final C11694a f40143f = new C11694a(null);

    /* renamed from: a */
    @Nullable
    public CToolbar f40144a;

    /* renamed from: b */
    @Nullable
    public SwipeRecyclerView f40145b;

    /* renamed from: c */
    @Nullable
    public CourseUnitListAdapter f40146c;

    /* renamed from: d */
    @Nullable
    public List<? extends CourseUnitDataList.CourseUnit> f40147d;

    /* renamed from: e */
    @Nullable
    public CourseUnitDataList.CourseUnit f40148e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseUnitListActivity$a */
    public static final class C11694a {
        public /* synthetic */ C11694a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C11694a() {
        }

        @InterfaceC38930o
        /* renamed from: a */
        public final void m45156a(@NotNull ArrayList<CourseUnitDataList.CourseUnit> data, @NotNull AppCompatActivity context, int i11) {
            C35645f0.m144276p(data, "data");
            C35645f0.m144276p(context, "context");
            Intent intent = new Intent(context, (Class<?>) CourseUnitListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("unitDataList", data);
            intent.putExtras(bundle);
            context.startActivityForResult(intent, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.CourseUnitListActivity$b */
    public static final class C11695b implements CourseUnitListAdapter.InterfaceC11870a {
        public C11695b() {
        }

        @Override // com.chaoxing.mobile.course.p225ui.adapter.CourseUnitListAdapter.InterfaceC11870a
        /* renamed from: a */
        public void mo45157a(CourseUnitDataList.CourseUnit item) {
            ActionView rightAction;
            ActionView rightAction2;
            C35645f0.m144276p(item, "item");
            CourseUnitListActivity.this.f40148e = item;
            CToolbar cToolbar = CourseUnitListActivity.this.f40144a;
            if (cToolbar != null && (rightAction2 = cToolbar.getRightAction()) != null) {
                rightAction2.setText(CourseUnitListActivity.this.getResources().getString(C8207R.string.f26861ok));
            }
            CToolbar cToolbar2 = CourseUnitListActivity.this.f40144a;
            if (cToolbar2 == null || (rightAction = cToolbar2.getRightAction()) == null) {
                return;
            }
            rightAction.setVisibility(0);
        }
    }

    @InterfaceC38930o
    /* renamed from: a5 */
    public static final void m45154a5(@NotNull ArrayList<CourseUnitDataList.CourseUnit> arrayList, @NotNull AppCompatActivity appCompatActivity, int i11) {
        f40143f.m45156a(arrayList, appCompatActivity, i11);
    }

    private final void initView() {
        CourseUnitListAdapter courseUnitListAdapter;
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f40144a = cToolbar;
        if (cToolbar != null) {
            cToolbar.getRightAction().setVisibility(8);
            cToolbar.setTitle("选择单位");
            cToolbar.setOnActionClickListener(new CToolbar.InterfaceC8173c() { // from class: com.chaoxing.mobile.course.ui.b
                @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
                public final void onActionClick(CToolbar cToolbar2, View view) {
                    CourseUnitListActivity.m45153X4(this.f40922a, cToolbar2, view);
                }
            });
        }
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_list);
        this.f40145b = swipeRecyclerView;
        if (swipeRecyclerView != null) {
            swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        }
        List<? extends CourseUnitDataList.CourseUnit> list = this.f40147d;
        this.f40146c = list != null ? new CourseUnitListAdapter(list) : null;
        List<? extends CourseUnitDataList.CourseUnit> list2 = this.f40147d;
        if (list2 != null) {
            int i11 = 0;
            for (Object obj : list2) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    C35381h0.m142553b0();
                }
                if (((CourseUnitDataList.CourseUnit) obj).isSelected() == 1 && (courseUnitListAdapter = this.f40146c) != null) {
                    courseUnitListAdapter.m45755A(i11);
                }
                i11 = i12;
            }
        }
        SwipeRecyclerView swipeRecyclerView2 = this.f40145b;
        if (swipeRecyclerView2 != null) {
            swipeRecyclerView2.setAdapter(this.f40146c);
        }
        CourseUnitListAdapter courseUnitListAdapter2 = this.f40146c;
        if (courseUnitListAdapter2 != null) {
            courseUnitListAdapter2.m45763z(new C11695b());
        }
    }

    /* renamed from: b5 */
    public final void m45155b5() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("unitData", this.f40148e);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        setResult(-1, intent);
        onBackPressed();
    }

    /* renamed from: X4 */
    public static final void m45153X4(CourseUnitListActivity courseUnitListActivity, CToolbar cToolbar, View view) {
        if (C35645f0.m144267g(view, cToolbar.getLeftAction())) {
            courseUnitListActivity.onBackPressed();
        } else if (C35645f0.m144267g(view, cToolbar.getRightAction())) {
            courseUnitListActivity.m45155b5();
        }
    }

    private final void initData() {
        if (getIntent().getExtras() != null) {
            Bundle extras = getIntent().getExtras();
            C35645f0.m144273m(extras);
            this.f40147d = extras.getParcelableArrayList("unitDataList");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C8207R.layout.activity_course_unit_list);
        initData();
        initView();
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
