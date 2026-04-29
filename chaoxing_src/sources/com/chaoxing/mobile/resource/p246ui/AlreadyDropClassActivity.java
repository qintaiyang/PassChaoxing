package com.chaoxing.mobile.resource.p246ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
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
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.viewmodel.DropCourseListViewModel;
import com.chaoxing.mobile.resource.Resource;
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
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AlreadyDropClassActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: q */
    public static final String f78216q = "params";

    /* renamed from: a */
    public DropCourseListViewModel f78217a;

    /* renamed from: b */
    public CToolbar f78218b;

    /* renamed from: c */
    public TextView f78219c;

    /* renamed from: d */
    public SwipeRecyclerView f78220d;

    /* renamed from: e */
    public View f78221e;

    /* renamed from: f */
    public View f78222f;

    /* renamed from: g */
    public DropClassAdapter f78223g;

    /* renamed from: l */
    public ListFooter f78228l;

    /* renamed from: h */
    public Observer<Boolean> f78224h = new C21271b();

    /* renamed from: i */
    public Observer<Result> f78225i = new C21272c();

    /* renamed from: j */
    public Observer<List<Resource>> f78226j = new C21273d();

    /* renamed from: k */
    public Observer<Result> f78227k = new C21274e();

    /* renamed from: m */
    public CToolbar.InterfaceC8173c f78229m = new C21276g();

    /* renamed from: n */
    public InterfaceC37626h f78230n = new C21277h();

    /* renamed from: o */
    public Paint f78231o = new Paint();

    /* renamed from: p */
    public InterfaceC37623e f78232p = new C21278i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C21269a();
        private int currentShowMode;
        private int mode;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$Params$a */
        public class C21269a implements Parcelable.Creator<Params> {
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
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$a */
    public class DialogInterfaceOnClickListenerC21270a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78233a;

        public DialogInterfaceOnClickListenerC21270a(final Resource val$dropCourse) {
            this.f78233a = val$dropCourse;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            AlreadyDropClassActivity.this.m84022v5(this.f78233a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$b */
    public class C21271b implements Observer<Boolean> {
        public C21271b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            AlreadyDropClassActivity.this.m84023w5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$c */
    public class C21272c implements Observer<Result> {
        public C21272c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            AlreadyDropClassActivity.this.f78221e.setVisibility(8);
            AlreadyDropClassActivity.this.m84025n5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$d */
    public class C21273d implements Observer<List<Resource>> {
        public C21273d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Resource> list) {
            if (list != null) {
                AlreadyDropClassActivity.this.m84026q5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$e */
    public class C21274e implements Observer<Result> {
        public C21274e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result result) {
            AlreadyDropClassActivity.this.f78217a.m46038l(true);
            AlreadyDropClassActivity.this.f78221e.setVisibility(8);
            if (AlreadyDropClassActivity.this.f78217a.m46034h().getValue().getStatus() == 1) {
                AlreadyDropClassActivity.this.f78222f.setVisibility(8);
                return;
            }
            AlreadyDropClassActivity.this.f78222f.setVisibility(0);
            if (result != null) {
                try {
                    if (TextUtils.isEmpty(result.getMessage())) {
                        return;
                    }
                    C6518a.m23606k(AlreadyDropClassActivity.this, result.getMessage()).m23623s();
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$f */
    public class C21275f extends RecyclerView.OnScrollListener {
        public C21275f() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            AlreadyDropClassActivity.this.m84021u5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$g */
    public class C21276g implements CToolbar.InterfaceC8173c {
        public C21276g() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == AlreadyDropClassActivity.this.f78218b.getLeftAction()) {
                AlreadyDropClassActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$h */
    public class C21277h implements InterfaceC37626h {
        public C21277h() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            AlreadyDropClassActivity alreadyDropClassActivity = AlreadyDropClassActivity.this;
            rightMenu.m154641a(alreadyDropClassActivity.m84019l5(alreadyDropClassActivity.getString(C8207R.string.rejoin_drop_courses), ContextCompat.getColor(AlreadyDropClassActivity.this, C8207R.color.public_swipe_menu_blue)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$i */
    public class C21278i implements InterfaceC37623e {
        public C21278i() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            Resource resourceM84332p = AlreadyDropClassActivity.this.f78223g.m84332p(position);
            menuBridge.m154649a();
            AlreadyDropClassActivity.this.m84029y5(resourceM84332p);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.AlreadyDropClassActivity$j */
    public class DialogInterfaceOnClickListenerC21279j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21279j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    private void init() {
        this.f78218b.setTitle(this.f78217a.m46035i());
        m84027s5();
        m84028x5();
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f78218b = cToolbar;
        cToolbar.setOnActionClickListener(this.f78229m);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f78221e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView = (TextView) findViewById(C8207R.id.tv_prompt_message);
        this.f78219c = textView;
        textView.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.reload);
        this.f78222f = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f78222f.setOnClickListener(this);
        this.f78220d = (SwipeRecyclerView) findViewById(C8207R.id.lv_end_class);
    }

    /* renamed from: j5 */
    private void m84018j5() {
        ListFooter listFooter = new ListFooter(this);
        this.f78228l = listFooter;
        listFooter.setLoadEnable(false);
        this.f78228l.m107019e();
        this.f78220d.m131409b(this.f78228l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public C37627i m84019l5(String menu, int backgroundColor) {
        this.f78231o.setTextSize(C6514d.m23595d(this, 16.0f));
        return new C37627i(this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f78231o.measureText(menu)) + C6514d.m23592a(this, 24.0f))).m154666o(-1);
    }

    /* renamed from: t5 */
    public static void m84020t5(Fragment fragment, int mode, int currentShowMode, int requestCode) {
        Params currentShowMode2 = new Params().setMode(mode).setCurrentShowMode(currentShowMode);
        Intent intent = new Intent(fragment.getActivity(), (Class<?>) AlreadyDropClassActivity.class);
        intent.putExtra("params", currentShowMode2);
        if (requestCode != -1) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            fragment.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u5 */
    public void m84021u5() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f78220d.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f78220d.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition <= 1) {
            this.f78228l.m107015a();
        } else {
            this.f78228l.m107023i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m84022v5(Resource dropCourse) {
        this.f78217a.m46039m(dropCourse);
        this.f78217a.m46036j(dropCourse);
        this.f78221e.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m84023w5() {
        if (this.f78217a.m46032f().getValue().booleanValue()) {
            this.f78219c.setVisibility(0);
        } else {
            this.f78219c.setVisibility(8);
        }
    }

    /* renamed from: z5 */
    private void m84024z5() {
        this.f78217a.m46030d().observe(this, this.f78226j);
        this.f78217a.m46033g().observe(this, this.f78225i);
        this.f78217a.m46034h().observe(this, this.f78227k);
        this.f78217a.m46032f().observe(this, this.f78224h);
    }

    /* renamed from: n5 */
    public final void m84025n5() {
        this.f78217a.m46041o();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        this.f78217a.m46037k();
        super.onBackPressed();
    }

    /* renamed from: q5 */
    public final void m84026q5() {
        this.f78221e.setVisibility(8);
        this.f78223g.m84331n(this.f78217a.m46030d().getValue());
    }

    /* renamed from: s5 */
    public final void m84027s5() {
        this.f78220d.setLayoutManager(new LinearLayoutManager(this));
        m84018j5();
        this.f78220d.setSwipeMenuCreator(this.f78230n);
        this.f78220d.setOnItemMenuClickListener(this.f78232p);
        this.f78220d.addOnScrollListener(new C21275f());
    }

    /* renamed from: x5 */
    public final void m84028x5() {
        DropClassAdapter dropClassAdapter = new DropClassAdapter(this);
        this.f78223g = dropClassAdapter;
        this.f78220d.setAdapter(dropClassAdapter);
    }

    /* renamed from: y5 */
    public final void m84029y5(Resource dropCourse) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.rejoin_drop_course_message);
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC21279j());
        customerDialog.m24867L(C8207R.string.rejoin_drop_courses_positive, new DialogInterfaceOnClickListenerC21270a(dropCourse));
        customerDialog.show();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.reload) {
            this.f78217a.m46031e();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Params params;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_already_end_class);
        this.f78217a = (DropCourseListViewModel) new ViewModelProvider(this).get(DropCourseListViewModel.class);
        if (getIntent() != null) {
            params = (Params) getIntent().getParcelableExtra("params");
        } else {
            params = null;
        }
        this.f78217a.m46040n(params);
        initView();
        init();
        this.f78217a.m46031e();
        m84024z5();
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
