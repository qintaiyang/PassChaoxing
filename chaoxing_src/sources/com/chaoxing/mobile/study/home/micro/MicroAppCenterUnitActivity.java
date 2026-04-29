package com.chaoxing.mobile.study.home.micro;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import bo.C3006e;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper;
import com.chaoxing.mobile.study.home.invitecode.p251ui.InviteCodeRestoreActivity;
import com.chaoxing.mobile.study.home.invitecode.search.InviteCodeSearchActivity;
import com.chaoxing.mobile.study.home.invitecode.search.InviteHeader;
import com.chaoxing.mobile.study.home.micro.MicroAppCenterUnitActivity;
import com.chaoxing.mobile.study.home.micro.adapter.MicroAppCenterUnitAdapter;
import com.chaoxing.mobile.study.home.micro.viewmodel.MicroAppCenterViewModel;
import com.google.android.material.appbar.AppBarLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroAppCenterUnitActivity extends BaseActivity implements MicroAppCenterUnitAdapter.InterfaceC22596a, CToolbar.InterfaceC8173c, View.OnClickListener {

    /* renamed from: i */
    public static final int f83440i = 256;

    /* renamed from: j */
    public static final int f83441j = 257;

    /* renamed from: a */
    public AppBarLayout f83442a;

    /* renamed from: b */
    public CToolbar f83443b;

    /* renamed from: c */
    public SwipeRecyclerView f83444c;

    /* renamed from: d */
    public InviteHeader f83445d;

    /* renamed from: e */
    public View f83446e;

    /* renamed from: f */
    public LinearLayoutManager f83447f;

    /* renamed from: g */
    public MicroAppCenterUnitAdapter f83448g;

    /* renamed from: h */
    public MicroAppCenterViewModel f83449h;

    /* renamed from: c5 */
    private void m90347c5() {
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) this.f83442a.getLayoutParams()).getBehavior();
        if (behavior instanceof AppBarLayout.Behavior) {
            AppBarLayout.Behavior behavior2 = (AppBarLayout.Behavior) behavior;
            if (behavior2.getTopAndBottomOffset() != 0) {
                behavior2.setTopAndBottomOffset(0);
            }
        }
    }

    private void init() {
        String stringExtra;
        InviteCode inviteCode;
        this.f83443b.setTitle("切换单位");
        if (getIntent() != null) {
            stringExtra = getIntent().getStringExtra("app_url");
            inviteCode = (InviteCode) getIntent().getParcelableExtra("selected_code");
        } else {
            stringExtra = "";
            inviteCode = null;
        }
        this.f83449h.m90396m(stringExtra);
        m90349a5(inviteCode);
    }

    private void initView() {
        this.f83443b = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f83444c = (SwipeRecyclerView) findViewById(C8207R.id.rv_unit);
        this.f83445d = (InviteHeader) findViewById(C8207R.id.view_invite_header);
        this.f83442a = (AppBarLayout) findViewById(C8207R.id.ab_invite_code);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f83447f = linearLayoutManager;
        this.f83444c.setLayoutManager(linearLayoutManager);
        MicroAppCenterUnitAdapter microAppCenterUnitAdapter = new MicroAppCenterUnitAdapter();
        this.f83448g = microAppCenterUnitAdapter;
        this.f83444c.setAdapter(microAppCenterUnitAdapter);
        this.f83443b.setOnActionClickListener(this);
        this.f83448g.m90379s(this);
        this.f83445d.setOnClickListener(this);
    }

    /* renamed from: X4 */
    public final void m90348X4() {
        if (this.f83446e == null) {
            View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.footer_invite_code_delete_list, (ViewGroup) null);
            this.f83446e = viewInflate;
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            this.f83446e.setOnClickListener(new View.OnClickListener() { // from class: bo.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MicroAppCenterUnitActivity.m90344T4(this.f3236a, view);
                }
            });
            this.f83444c.m131409b(this.f83446e);
        }
    }

    /* renamed from: a5 */
    public final void m90349a5(final InviteCode selectedCode) {
        this.f83449h.m90391h().observe(this, new Observer() { // from class: bo.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MicroAppCenterUnitActivity.m90345U4(this.f3234a, selectedCode, (InviteCodeData) obj);
            }
        });
    }

    /* renamed from: b5 */
    public final void m90350b5() {
        View view = this.f83446e;
        if (view != null) {
            this.f83444c.m131418p(view);
            this.f83446e = null;
        }
    }

    /* renamed from: e5 */
    public final void m90351e5(InviteCode selectedCode) {
        C3006e.m4542c(C3006e.f3238a, this.f83448g.m90376p());
        Intent intent = new Intent();
        if (selectedCode != null) {
            intent.putExtra("selected_code", selectedCode);
        }
        intent.putExtra("data_key", C3006e.f3238a);
        setResult(-1, intent);
    }

    @Override // com.chaoxing.mobile.study.home.micro.adapter.MicroAppCenterUnitAdapter.InterfaceC22596a
    /* renamed from: f0 */
    public void mo90352f0(InviteCode code, int position) {
        this.f83448g.m90380t(position);
        this.f83448g.notifyDataSetChanged();
        if (code != null && !TextUtils.equals(code.getDwcode(), MicroAppCenterViewModel.f83480e)) {
            InviteCodeHelper.m88200v(code);
        }
        m90351e5(code);
        finish();
    }

    /* renamed from: f5 */
    public final void m90353f5() {
        int itemCount = this.f83444c.getAdapter().getItemCount() - 1;
        int iFindLastVisibleItemPosition = this.f83447f.findLastVisibleItemPosition() - this.f83447f.findFirstVisibleItemPosition();
        if (iFindLastVisibleItemPosition <= 0 || itemCount <= iFindLastVisibleItemPosition) {
            this.f83445d.setVisibility(8);
        } else {
            this.f83445d.setVisibility(0);
        }
    }

    /* renamed from: g5 */
    public final void m90354g5() {
        startActivityForResult(new Intent(this, (Class<?>) InviteCodeRestoreActivity.class), 257);
    }

    /* renamed from: h5 */
    public final void m90355h5() {
        C3006e.m4542c(C3006e.f3239b, this.f83448g.m90376p());
        Intent intent = new Intent(this, (Class<?>) InviteCodeSearchActivity.class);
        intent.putExtra("from", 1);
        startActivityForResult(intent, 256);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m90351e5(this.f83449h.m90393j());
        super.onBackPressed();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m90344T4(MicroAppCenterUnitActivity microAppCenterUnitActivity, View view) {
        microAppCenterUnitActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        microAppCenterUnitActivity.m90354g5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m90345U4(final MicroAppCenterUnitActivity microAppCenterUnitActivity, InviteCode inviteCode, InviteCodeData inviteCodeData) {
        microAppCenterUnitActivity.getClass();
        if (inviteCodeData.getHasDelete() == 1) {
            microAppCenterUnitActivity.m90348X4();
        } else {
            microAppCenterUnitActivity.m90350b5();
        }
        microAppCenterUnitActivity.f83449h.m90395l(microAppCenterUnitActivity.f83449h.m90389f(inviteCode));
        microAppCenterUnitActivity.f83448g.m90380t(Math.max(microAppCenterUnitActivity.f83449h.m90394k(), 0));
        microAppCenterUnitActivity.f83448g.m90378r(inviteCodeData.getList());
        microAppCenterUnitActivity.f83444c.post(new Runnable() { // from class: bo.d
            @Override // java.lang.Runnable
            public final void run() {
                MicroAppCenterUnitActivity.m90346W4(this.f3237a);
            }
        });
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m90346W4(MicroAppCenterUnitActivity microAppCenterUnitActivity) {
        microAppCenterUnitActivity.m90353f5();
        microAppCenterUnitActivity.f83444c.scrollToPosition(0);
        microAppCenterUnitActivity.m90347c5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View actionView) {
        if (actionView == toolbar.getLeftAction()) {
            onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        InviteCode inviteCode;
        InviteCode inviteCode2;
        int iM90377q;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 256 && resultCode == -1) {
            if (data != null && (iM90377q = this.f83448g.m90377q((inviteCode2 = (InviteCode) data.getParcelableExtra("invite_code")))) >= 0) {
                mo90352f0(inviteCode2, iM90377q);
                return;
            }
            return;
        }
        if (requestCode == 257 && resultCode == -1 && data != null && (inviteCode = (InviteCode) data.getParcelableExtra("restore_code")) != null) {
            m90349a5(inviteCode);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f83445d) {
            m90355h5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_micro_app_center_unit);
        this.f83449h = (MicroAppCenterViewModel) new ViewModelProvider(this).get(MicroAppCenterViewModel.class);
        initView();
        init();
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
