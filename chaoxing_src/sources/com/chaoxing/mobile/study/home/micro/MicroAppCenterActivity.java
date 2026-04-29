package com.chaoxing.mobile.study.home.micro;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bo.C3006e;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper;
import com.chaoxing.mobile.study.home.micro.MicroAppCenterIndicator;
import com.chaoxing.mobile.study.home.micro.viewmodel.MicroAppCenterViewModel;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroAppCenterActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f83421a;

    /* renamed from: b */
    public MicroAppCenterIndicator f83422b;

    /* renamed from: c */
    public MicroAppCenterViewModel f83423c;

    /* renamed from: d */
    public WebAppViewerFragment f83424d;

    /* renamed from: e */
    public final CToolbar.InterfaceC8173c f83425e = new C22587b();

    /* renamed from: f */
    public final MicroAppCenterIndicator.InterfaceC22590b f83426f = new C22588c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.MicroAppCenterActivity$a */
    public class C22586a implements Observer<InviteCodeData> {
        public C22586a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(InviteCodeData inviteCodeData) {
            MicroAppCenterActivity.this.f83422b.setData(inviteCodeData.getList());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.MicroAppCenterActivity$b */
    public class C22587b implements CToolbar.InterfaceC8173c {
        public C22587b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == toolbar.getLeftAction()) {
                MicroAppCenterActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.MicroAppCenterActivity$c */
    public class C22588c implements MicroAppCenterIndicator.InterfaceC22590b {
        public C22588c() {
        }

        @Override // com.chaoxing.mobile.study.home.micro.MicroAppCenterIndicator.InterfaceC22590b
        /* renamed from: E */
        public void mo90337E(View view) {
            MicroAppCenterActivity.this.m90334c5();
        }

        @Override // com.chaoxing.mobile.study.home.micro.MicroAppCenterIndicator.InterfaceC22590b
        /* renamed from: a */
        public void mo90338a(InviteCode inviteCode) {
            MicroAppCenterActivity.this.m90333a5(inviteCode);
        }
    }

    /* renamed from: b5 */
    public static void m90331b5(Context context, String appCenterUrl) {
        Intent intent = new Intent(context, (Class<?>) MicroAppCenterActivity.class);
        intent.putExtra("url", appCenterUrl);
        context.startActivity(intent);
    }

    private void init() {
        this.f83421a.setTitle("应用中心");
        if (getIntent() != null) {
            this.f83423c.m90396m(getIntent().getStringExtra("url"));
        }
        List<InviteCode> list = this.f83423c.m90390g().getList();
        this.f83422b.setData(list);
        if (!list.isEmpty()) {
            m90333a5(list.get(0));
        }
        m90332X4();
    }

    private void initView() {
        this.f83421a = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f83422b = (MicroAppCenterIndicator) findViewById(C8207R.id.indicator);
        this.f83421a.setOnActionClickListener(this.f83425e);
        this.f83422b.setOnIndicatorCallback(this.f83426f);
    }

    /* renamed from: X4 */
    public final void m90332X4() {
        this.f83423c.m90391h().observe(this, new C22586a());
    }

    /* renamed from: a5 */
    public final void m90333a5(InviteCode code) {
        if (this.f83423c.m90395l(code)) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(code.getWeburl());
            webViewerParams.setUseClientTool(0);
            webViewerParams.setCanPull(true);
            WebAppViewerFragment webAppViewerFragment = this.f83424d;
            if (webAppViewerFragment == null || !webAppViewerFragment.isAdded()) {
                this.f83424d = WebAppViewerFragment.m93488qa(webViewerParams);
                getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_container, this.f83424d).commitAllowingStateLoss();
            } else {
                this.f83424d.m93570oa(webViewerParams);
            }
            this.f83422b.setData(this.f83423c.m90390g().getList());
            int iM90394k = this.f83423c.m90394k();
            if (iM90394k >= 0) {
                this.f83422b.setCurrentItem(iM90394k);
            }
            if (TextUtils.equals(code.getDwcode(), MicroAppCenterViewModel.f83480e)) {
                return;
            }
            InviteCodeHelper.m88200v(code);
        }
    }

    /* renamed from: c5 */
    public final void m90334c5() {
        Intent intent = new Intent(this, (Class<?>) MicroAppCenterUnitActivity.class);
        intent.putExtra("selected_code", this.f83423c.m90393j());
        intent.putExtra("app_url", this.f83423c.m90388e());
        startActivityForResult(intent, 100);
    }

    /* renamed from: e5 */
    public final void m90335e5(Intent data) {
        List<InviteCode> listM4541b;
        if (data == null) {
            return;
        }
        InviteCode inviteCodeM90393j = this.f83423c.m90393j();
        String stringExtra = data.getStringExtra("data_key");
        if (!TextUtils.isEmpty(stringExtra) && (listM4541b = C3006e.m4541b(stringExtra)) != null) {
            InviteCodeData inviteCodeDataM90390g = this.f83423c.m90390g();
            inviteCodeDataM90390g.getList().clear();
            inviteCodeDataM90390g.getList().addAll(listM4541b);
            this.f83422b.setData(inviteCodeDataM90390g.getList());
        }
        InviteCode inviteCode = (InviteCode) data.getParcelableExtra("selected_code");
        if (inviteCodeM90393j == null || inviteCode == null || TextUtils.equals(inviteCodeM90393j.getDwcode(), inviteCode.getDwcode())) {
            this.f83423c.m90395l(this.f83423c.m90389f(inviteCodeM90393j));
            this.f83422b.setCurrentItem(Math.max(this.f83423c.m90394k(), 0));
        } else {
            InviteCode inviteCodeM90389f = this.f83423c.m90389f(inviteCode);
            if (inviteCodeM90389f != null) {
                m90333a5(inviteCodeM90389f);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == -1) {
            m90335e5(data);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_micro_app_center);
        this.f83423c = (MicroAppCenterViewModel) new ViewModelProvider(this).get(MicroAppCenterViewModel.class);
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
