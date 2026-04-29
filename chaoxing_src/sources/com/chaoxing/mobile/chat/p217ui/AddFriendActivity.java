package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.mine.QrcodeDialogFragment;
import com.chaoxing.study.scan.JumpToScanActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AddFriendActivity extends BaseActivity implements View.OnClickListener, CToolbar.InterfaceC8173c {

    /* renamed from: a */
    public TextView f29649a;

    /* renamed from: b */
    public CToolbar f29650b;

    /* renamed from: c */
    public SearchBar f29651c;

    /* renamed from: d */
    public UserProfile f29652d;

    /* renamed from: e */
    public boolean f29653e;

    /* renamed from: f */
    public AddFriendViewModel f29654f;

    /* renamed from: g */
    public Observer<UserProfile> f29655g = new C8821a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.AddFriendActivity$a */
    public class C8821a implements Observer<UserProfile> {
        public C8821a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserProfile userProfile) {
            C6335d.m22919d().m23008u().mo22935D("onChanged..");
            AddFriendActivity.this.f29652d = userProfile;
            AddFriendActivity.this.m34426c5();
            AddFriendActivity.this.m34427e5();
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m34420T4(AddFriendActivity addFriendActivity) {
        UserProfile userProfile = addFriendActivity.f29652d;
        if (userProfile == null) {
            addFriendActivity.f29654f.m34447d();
            return;
        }
        QrcodeDialogFragment qrcodeDialogFragmentM100970r9 = QrcodeDialogFragment.m100970r9(QrcodeDialogFragment.Params.crate(userProfile));
        qrcodeDialogFragmentM100970r9.setCancelable(true);
        qrcodeDialogFragmentM100970r9.show(addFriendActivity.getSupportFragmentManager(), QrcodeDialogFragment.class.getName());
        addFriendActivity.f29653e = false;
    }

    /* renamed from: a5 */
    private void m34424a5() {
        this.f29654f.m34446c().observe(this, this.f29655g);
        C6784m.m24774j(this.f29649a, this);
        C6784m.m24774j(findViewById(C8207R.id.ll_to_scan), this);
        C6784m.m24774j(findViewById(C8207R.id.ll_face_to_face), this);
        this.f29651c.setOnClickListener(this);
        this.f29650b.setOnActionClickListener(this);
        this.f29650b.getLeftAction().setContentDescription("返回按钮");
    }

    private void initData() {
        this.f29651c.setSearchText(getString(C8207R.string.chat_add_friend_num_study_code));
        this.f29651c.setContentDescription("搜索栏");
        this.f29650b.setTitle(getString(C8207R.string.pcenter_message_add_friends));
        C6784m.m24779o(findViewById(C8207R.id.ll_face_to_face), C39327a.f143047y);
        this.f29654f.m34447d();
    }

    private void initView() {
        this.f29650b = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f29651c = (SearchBar) findViewById(C8207R.id.search_bar);
        this.f29649a = (TextView) findViewById(C8207R.id.tv_my_code);
    }

    /* renamed from: b5 */
    public void m34425b5() {
        C6335d.m22919d().m23008u().mo22935D("scan..");
        startActivity(JumpToScanActivity.m101082W4(this, new ScanOptions.C6453b().m23463c(true).m23462b(true).m23461a()));
    }

    /* renamed from: c5 */
    public final void m34426c5() {
        C6335d.m22919d().m23008u().mo22935D("setMyCode..");
        this.f29649a.setContentDescription("我的学习通号：");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m34427e5() {
        C6335d.m22919d().m23008u().mo22935D("onShowQrCode = " + this.f29653e);
        if (!this.f29653e) {
            return;
        }
        AccountManager.m97946E().m98008Y0(this, new InterfaceC24110v() { // from class: com.chaoxing.mobile.chat.ui.a
            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public final void mo30046a() {
                AddFriendActivity.m34420T4(this.f32957a);
            }
        });
    }

    /* renamed from: f5 */
    public final void m34428f5() {
        C6335d.m22919d().m23008u().mo22935D("toFaceToFace..");
        FaceToFaceCreateGroupActivity.m37146x5(this, -1);
    }

    /* renamed from: g5 */
    public void m34429g5() {
        C6335d.m22919d().m23008u().mo22935D("toSearch..");
        startActivity(new Intent(this, (Class<?>) AddFriendSearchActivity.class));
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View view) {
        if (view == toolbar.getLeftAction()) {
            onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(500L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.ll_to_scan) {
            m34425b5();
        } else if (id2 == C8207R.id.ll_face_to_face) {
            m34428f5();
        } else if (id2 != C8207R.id.tv_my_code && id2 != C8207R.id.iv_qr_code) {
            if (id2 == C8207R.id.search_bar) {
                m34429g5();
            }
        } else {
            this.f29653e = true;
            m34427e5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_add_friend_layout);
        this.f29654f = (AddFriendViewModel) new ViewModelProvider(this).get(AddFriendViewModel.class);
        initView();
        m34424a5();
        initData();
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
