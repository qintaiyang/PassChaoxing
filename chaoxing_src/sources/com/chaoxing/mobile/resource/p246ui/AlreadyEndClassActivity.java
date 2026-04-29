package com.chaoxing.mobile.resource.p246ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.viewmodel.EndCourseListViewModel;
import com.chaoxing.mobile.fanya.p229ui.CourseChapterSelectorActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AlreadyEndClassActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: r */
    public static final int f78244r = 22403;

    /* renamed from: s */
    public static final String f78245s = "params";

    /* renamed from: a */
    public CToolbar f78246a;

    /* renamed from: b */
    public TextView f78247b;

    /* renamed from: c */
    public SwipeRecyclerView f78248c;

    /* renamed from: d */
    public View f78249d;

    /* renamed from: e */
    public View f78250e;

    /* renamed from: f */
    public EndClassAdapter f78251f;

    /* renamed from: g */
    public EndCourseListViewModel f78252g;

    /* renamed from: h */
    public ListFooter f78253h;

    /* renamed from: i */
    public Observer<Boolean> f78254i = new C21286f();

    /* renamed from: j */
    public Observer<Result> f78255j = new C21287g();

    /* renamed from: k */
    public Observer<List<Resource>> f78256k = new C21288h();

    /* renamed from: l */
    public Observer<Result> f78257l = new C21289i();

    /* renamed from: m */
    public CToolbar.InterfaceC8173c f78258m = new C21290j();

    /* renamed from: n */
    public InterfaceC37623e f78259n = new C21291k();

    /* renamed from: o */
    public InterfaceC37626h f78260o = new C21292l();

    /* renamed from: p */
    public Paint f78261p = new Paint();

    /* renamed from: q */
    public InterfaceC37621c f78262q = new C21293m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C21280a();
        private int currentShowMode;
        private int mode;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$Params$a */
        public class C21280a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.mode = in2.readInt();
            this.currentShowMode = in2.readInt();
        }

        public int getCurrentShowMode() {
            return this.currentShowMode;
        }

        public int getMode() {
            return this.mode;
        }

        public Params setCurrentShowMode(int currentShowMode) {
            this.currentShowMode = currentShowMode;
            return this;
        }

        public Params setMode(int mode) {
            this.mode = mode;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mode);
            dest.writeInt(this.currentShowMode);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$a */
    public class DialogInterfaceOnClickListenerC21281a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21281a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$b */
    public class DialogInterfaceOnClickListenerC21282b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78264a;

        /* renamed from: b */
        public final /* synthetic */ Course f78265b;

        public DialogInterfaceOnClickListenerC21282b(final Resource val$resource, final Course val$course) {
            this.f78264a = val$resource;
            this.f78265b = val$course;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            AlreadyEndClassActivity.this.m84061q5(this.f78264a, this.f78265b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$c */
    public class DialogInterfaceOnClickListenerC21283c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21283c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$d */
    public class DialogInterfaceOnClickListenerC21284d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78268a;

        /* renamed from: b */
        public final /* synthetic */ Course f78269b;

        public DialogInterfaceOnClickListenerC21284d(final Resource val$resource, final Course val$course) {
            this.f78268a = val$resource;
            this.f78269b = val$course;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            AlreadyEndClassActivity.this.m84063y5(this.f78268a, this.f78269b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$e */
    public class C21285e extends RecyclerView.OnScrollListener {
        public C21285e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            AlreadyEndClassActivity.this.m84057x5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$f */
    public class C21286f implements Observer<Boolean> {
        public C21286f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            AlreadyEndClassActivity.this.m84058z5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$g */
    public class C21287g implements Observer<Result> {
        public C21287g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            AlreadyEndClassActivity.this.f78249d.setVisibility(8);
            AlreadyEndClassActivity.this.m84054t5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$h */
    public class C21288h implements Observer<List<Resource>> {
        public C21288h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Resource> list) {
            if (list != null) {
                AlreadyEndClassActivity.this.m84062u5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$i */
    public class C21289i implements Observer<Result> {
        public C21289i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            AlreadyEndClassActivity.this.f78252g.m46076m(true);
            AlreadyEndClassActivity.this.f78249d.setVisibility(8);
            if (AlreadyEndClassActivity.this.f78252g.m46071h().getValue().getStatus() == 1) {
                AlreadyEndClassActivity.this.f78250e.setVisibility(8);
            } else {
                AlreadyEndClassActivity.this.f78250e.setVisibility(0);
                C6518a.m23606k(AlreadyEndClassActivity.this, result.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$j */
    public class C21290j implements CToolbar.InterfaceC8173c {
        public C21290j() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == AlreadyEndClassActivity.this.f78246a.getLeftAction()) {
                AlreadyEndClassActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$k */
    public class C21291k implements InterfaceC37623e {
        public C21291k() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            Resource resourceM84379p = AlreadyEndClassActivity.this.f78251f.m84379p(position);
            Object objM82675A = ResourceClassBridge.m82675A(resourceM84379p);
            menuBridge.m154649a();
            if (objM82675A instanceof Course) {
                Course course = (Course) objM82675A;
                if (menuBridge.m154651c() == 0) {
                    AlreadyEndClassActivity.this.m84060E5(resourceM84379p, course);
                } else if (menuBridge.m154651c() == 1) {
                    AlreadyEndClassActivity.this.m84059C5(resourceM84379p, course);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$l */
    public class C21292l implements InterfaceC37626h {
        public C21292l() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            Object objM82675A = ResourceClassBridge.m82675A(AlreadyEndClassActivity.this.f78251f.m84379p(position));
            if ((objM82675A instanceof Course) && ((Course) objM82675A).roletype == 1) {
                AlreadyEndClassActivity alreadyEndClassActivity = AlreadyEndClassActivity.this;
                rightMenu.m154641a(alreadyEndClassActivity.m84053s5(alreadyEndClassActivity.getString(C8207R.string.common_recovery), ContextCompat.getColor(AlreadyEndClassActivity.this, C8207R.color.public_swipe_menu_blue)));
                AlreadyEndClassActivity alreadyEndClassActivity2 = AlreadyEndClassActivity.this;
                rightMenu.m154641a(alreadyEndClassActivity2.m84053s5(alreadyEndClassActivity2.getString(C25727R.string.common_delete), ContextCompat.getColor(AlreadyEndClassActivity.this, C8207R.color.public_swipe_menu_red)));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyEndClassActivity$m */
    public class C21293m implements InterfaceC37621c {
        public C21293m() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            Resource resourceM84379p;
            Object contents;
            Course course;
            if (CommonUtils.isFastClick() || (resourceM84379p = AlreadyEndClassActivity.this.f78251f.m84379p(position)) == null || (contents = resourceM84379p.getContents()) == null) {
                return;
            }
            if (AlreadyEndClassActivity.this.f78252g.m46073j()) {
                if (contents instanceof Course) {
                    course = (Course) contents;
                } else if (contents instanceof Clazz) {
                    course = ((Clazz) contents).course;
                } else {
                    course = null;
                }
                CourseChapterSelectorActivity.m49262j5(AlreadyEndClassActivity.this, course, AlreadyEndClassActivity.f78244r);
                return;
            }
            C21234p c21234p = new C21234p();
            AlreadyEndClassActivity alreadyEndClassActivity = AlreadyEndClassActivity.this;
            c21234p.m83857i(alreadyEndClassActivity, alreadyEndClassActivity, resourceM84379p);
        }
    }

    /* renamed from: A5 */
    private void m84036A5() {
        EndClassAdapter endClassAdapter = new EndClassAdapter(this);
        this.f78251f = endClassAdapter;
        this.f78248c.setAdapter(endClassAdapter);
    }

    /* renamed from: F5 */
    private void m84037F5() {
        this.f78252g.m46069f().observe(this, this.f78256k);
        this.f78252g.m46070g().observe(this, this.f78255j);
        this.f78252g.m46071h().observe(this, this.f78257l);
        this.f78252g.m46067d().observe(this, this.f78254i);
    }

    private void init() {
        this.f78246a.setTitle(this.f78252g.m46072i());
        m84055v5();
        m84036A5();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f78246a = cToolbar;
        cToolbar.setOnActionClickListener(this.f78258m);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f78249d = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView = (TextView) findViewById(C8207R.id.tv_prompt_message);
        this.f78247b = textView;
        textView.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.reload);
        this.f78250e = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f78250e.setOnClickListener(this);
        this.f78248c = (SwipeRecyclerView) findViewById(C8207R.id.lv_end_class);
    }

    /* renamed from: n5 */
    private void m84052n5() {
        ListFooter listFooter = new ListFooter(this);
        this.f78253h = listFooter;
        listFooter.setLoadEnable(false);
        this.f78253h.m107019e();
        this.f78248c.m131409b(this.f78253h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public C37627i m84053s5(String menu, int backgroundColor) {
        this.f78261p.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f78261p.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m84054t5() {
        this.f78252g.m46079p();
    }

    /* renamed from: v5 */
    private void m84055v5() {
        this.f78248c.setLayoutManager(new LinearLayoutManager(this));
        m84052n5();
        this.f78248c.setOnItemClickListener(this.f78262q);
        this.f78248c.setSwipeMenuCreator(this.f78260o);
        this.f78248c.setOnItemMenuClickListener(this.f78259n);
        this.f78248c.addOnScrollListener(new C21285e());
    }

    /* renamed from: w5 */
    public static void m84056w5(Fragment fragment, int mode, int currentShowMode, int requestCode) {
        Params currentShowMode2 = new Params().setMode(mode).setCurrentShowMode(currentShowMode);
        Intent intent = new Intent(fragment.getActivity(), (Class<?>) AlreadyEndClassActivity.class);
        intent.putExtra("params", currentShowMode2);
        if (requestCode != -1) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            fragment.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m84057x5() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f78248c.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f78248c.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition <= 1) {
            this.f78253h.m107015a();
        } else {
            this.f78253h.m107023i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m84058z5() {
        if (this.f78252g.m46067d().getValue().booleanValue()) {
            this.f78247b.setVisibility(0);
        } else {
            this.f78247b.setVisibility(8);
        }
    }

    /* renamed from: C5 */
    public final void m84059C5(final Resource resource, final Course course) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.unrecoverable_after_deletion);
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC21281a());
        customerDialog.m24869N(getResources().getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC21282b(resource, course));
        customerDialog.show();
    }

    /* renamed from: E5 */
    public final void m84060E5(final Resource resource, final Course course) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.course_resume);
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC21283c());
        customerDialog.m24869N(getResources().getString(C8207R.string.common_recovery), new DialogInterfaceOnClickListenerC21284d(resource, course));
        customerDialog.show();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f78252g.m46075l();
        super.onBackPressed();
    }

    /* renamed from: q5 */
    public final void m84061q5(Resource resource, Course course) {
        this.f78252g.m46077n(resource);
        this.f78252g.m46074k(0, course.f23564id, 1, resource.getCfid());
        this.f78249d.setVisibility(0);
    }

    /* renamed from: u5 */
    public final void m84062u5() {
        this.f78249d.setVisibility(8);
        this.f78251f.m84378n(this.f78252g.m46069f().getValue());
    }

    /* renamed from: y5 */
    public final void m84063y5(Resource resource, Course course) {
        this.f78252g.m46077n(resource);
        this.f78252g.m46074k(0, course.f23564id, 0, resource.getCfid());
        this.f78249d.setVisibility(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 22403 && resultCode == -1) {
            setResult(-1, data);
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.reload) {
            this.f78252g.m46068e();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Params params;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_already_end_class);
        this.f78252g = (EndCourseListViewModel) new ViewModelProvider(this).get(EndCourseListViewModel.class);
        if (getIntent() != null) {
            params = (Params) getIntent().getParcelableExtra("params");
        } else {
            params = null;
        }
        this.f78252g.m46078o(params);
        initView();
        init();
        this.f78252g.m46068e();
        m84037F5();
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
