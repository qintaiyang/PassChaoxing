package com.chaoxing.mobile.study.home.invitecode.p251ui;

import android.app.Activity;
import android.content.Context;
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
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.ValidateCodeParams;
import com.chaoxing.mobile.study.home.invitecode.C22169j;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeResult;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeResultData;
import com.chaoxing.mobile.study.home.invitecode.viewmodel.InviteCodeRestoreViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeRestoreActivity extends BaseActivity implements InterfaceC37623e, CToolbar.InterfaceC8173c {

    /* renamed from: a */
    public CToolbar f81736a;

    /* renamed from: b */
    public SwipeRecyclerView f81737b;

    /* renamed from: c */
    public View f81738c;

    /* renamed from: d */
    public View f81739d;

    /* renamed from: e */
    public InviteCodeRestoreViewModel f81740e;

    /* renamed from: f */
    public InviteCodeAdapter f81741f;

    /* renamed from: g */
    public boolean f81742g;

    /* renamed from: h */
    public InviteCode f81743h;

    /* renamed from: i */
    public Observer<List<InviteCode>> f81744i = new C22180c();

    /* renamed from: j */
    public InterfaceC37626h f81745j = new C22181d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.ui.InviteCodeRestoreActivity$a */
    public class C22178a implements Observer<C32518b<InviteCodeResult>> {

        /* renamed from: a */
        public final /* synthetic */ InviteCode f81746a;

        public C22178a(final InviteCode val$inviteCode) {
            this.f81746a = val$inviteCode;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<InviteCodeResult> response) {
            if (response.m132375f()) {
                InviteCodeRestoreActivity.this.m88321j5();
                return;
            }
            if (response.m132373d()) {
                InviteCodeRestoreActivity.this.m88318f5();
                C6518a.m23606k(InviteCodeRestoreActivity.this, C41628a.m168537a(response.f125856d)).m23623s();
            } else if (response.m132376g()) {
                InviteCodeRestoreActivity.this.m88318f5();
                InviteCodeRestoreActivity.this.m88324e5(response.f125855c, this.f81746a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.ui.InviteCodeRestoreActivity$b */
    public class C22179b implements C22169j.b {

        /* renamed from: a */
        public final /* synthetic */ C22169j f81748a;

        /* renamed from: b */
        public final /* synthetic */ InviteCode f81749b;

        public C22179b(final C22169j val$resultHandler, final InviteCode val$code) {
            this.f81748a = val$resultHandler;
            this.f81749b = val$code;
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.C22169j.b
        /* renamed from: a */
        public void mo88260a(InviteCodeResultData data) {
            InviteCodeRestoreActivity.this.f81742g = true;
            InviteCodeRestoreActivity.this.f81743h = this.f81749b;
            InviteCodeRestoreActivity.this.f81741f.m88306v(this.f81749b.getDwcode());
            InviteCodeRestoreActivity.this.f81741f.notifyDataSetChanged();
            InviteCodeRestoreActivity.this.m88320i5();
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.C22169j.b
        /* renamed from: b */
        public void mo88261b(InviteCodeResultData data) {
            this.f81748a.m88257b(InviteCodeRestoreActivity.this, data);
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.C22169j.b
        /* renamed from: e */
        public void mo88264e(ValidateCodeParams params) {
            this.f81748a.m88258c(InviteCodeRestoreActivity.this, params);
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.C22169j.b
        /* renamed from: f */
        public void mo88265f(InviteCodeResultData data) {
            this.f81748a.m88256a(InviteCodeRestoreActivity.this, data, this.f81749b.getDwcode());
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.C22169j.b
        /* renamed from: d */
        public void mo88263d(InviteCodeResultData data) {
            InviteCodeManager.m88225n().m88237r(InviteCodeRestoreActivity.this, data);
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.C22169j.b
        /* renamed from: c */
        public void mo88262c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.ui.InviteCodeRestoreActivity$c */
    public class C22180c implements Observer<List<InviteCode>> {
        public C22180c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<InviteCode> inviteCodes) {
            InviteCodeRestoreActivity.this.m88318f5();
            InviteCodeRestoreActivity.this.f81741f.m88307w(inviteCodes);
            InviteCodeRestoreActivity.this.m88320i5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.ui.InviteCodeRestoreActivity$d */
    public class C22181d implements InterfaceC37626h {

        /* renamed from: a */
        public Paint f81752a = new Paint();

        public C22181d() {
        }

        /* renamed from: b */
        private C37627i m88328b(String menu, int backgroundColor) {
            this.f81752a.setTextSize(C6514d.m23595d(InviteCodeRestoreActivity.this, 14.0f));
            return new C37627i(InviteCodeRestoreActivity.this).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(14).m154677z((int) (((int) this.f81752a.measureText(menu)) + C6514d.m23592a(InviteCodeRestoreActivity.this, 24.0f))).m154666o(-1);
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            if (InviteCodeRestoreActivity.this.f81741f == null || InviteCodeRestoreActivity.this.f81741f.m88302r(position).getCanDel() != 1) {
                return;
            }
            rightMenu.m154641a(m88328b("恢复", InviteCodeRestoreActivity.this.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m88318f5() {
        this.f81739d.setVisibility(8);
    }

    /* renamed from: g5 */
    private void m88319g5() {
        this.f81736a.setOnActionClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i5 */
    public void m88320i5() {
        this.f81738c.setVisibility(this.f81741f.m88301q().isEmpty() ? 0 : 8);
    }

    private void init() {
        this.f81740e = (InviteCodeRestoreViewModel) new ViewModelProvider(this).get(InviteCodeRestoreViewModel.class);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f81736a = cToolbar;
        cToolbar.setTitle(C8207R.string.string_home_invite_record_delete);
        this.f81738c = findViewById(C8207R.id.view_empty);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f81739d = viewFindViewById;
        viewFindViewById.setVisibility(8);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_invite_code_restore);
        this.f81737b = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f81737b.setSwipeMenuCreator(this.f81745j);
        this.f81737b.setOnItemMenuClickListener(this);
        InviteCodeAdapter inviteCodeAdapter = new InviteCodeAdapter(true);
        this.f81741f = inviteCodeAdapter;
        this.f81737b.setAdapter(inviteCodeAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m88321j5() {
        this.f81739d.setVisibility(0);
    }

    /* renamed from: l5 */
    public static void m88322l5(Context context) {
        Intent intent = new Intent(context, (Class<?>) InviteCodeRestoreActivity.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: n5 */
    private void m88323n5() {
        this.f81740e.m88331c().observe(this, this.f81744i);
    }

    /* renamed from: e5 */
    public final void m88324e5(InviteCodeResult data, InviteCode code) {
        C22169j c22169j = new C22169j();
        c22169j.m88259d(data, new C22179b(c22169j, code));
    }

    /* renamed from: h5 */
    public final void m88325h5(InviteCode inviteCode) {
        this.f81740e.m88332d(inviteCode).observe(this, new C22178a(inviteCode));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f81742g) {
            InviteCodeManager.m88225n().m88238s(this);
        }
        Intent intent = new Intent();
        intent.putExtra("restore_code", this.f81743h);
        setResult(-1, intent);
        super.onBackPressed();
    }

    private void initData() {
        m88321j5();
        this.f81740e.m88330b();
    }

    @Override // m30.InterfaceC37623e
    /* renamed from: a7 */
    public void mo23861a7(C37625g menuBridge, int position) {
        if (CommonUtils.isFastClick()) {
            return;
        }
        InviteCode inviteCodeM88302r = this.f81741f.m88302r(position);
        if (inviteCodeM88302r != null) {
            m88325h5(inviteCodeM88302r);
        }
        menuBridge.m154649a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar cToolbar, View view) {
        if (cToolbar.getLeftAction() == view) {
            onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_invite_code_restore);
        init();
        initView();
        m88323n5();
        m88319g5();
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
