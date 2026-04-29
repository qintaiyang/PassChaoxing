package com.chaoxing.mobile.main.branch;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.branch.DialogC16947k;
import com.chaoxing.mobile.main.branch.viewmodel.EyesViewModel;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import mm.C37783a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class EyesProtectActivity extends BaseActivity {

    /* renamed from: a */
    public CToolbar f60115a;

    /* renamed from: b */
    public View f60116b;

    /* renamed from: c */
    public TextView f60117c;

    /* renamed from: d */
    public TextView f60118d;

    /* renamed from: e */
    public DialogC16947k f60119e;

    /* renamed from: f */
    public EyesViewModel f60120f;

    /* renamed from: g */
    public CToolbar.InterfaceC8173c f60121g = new C16896c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.EyesProtectActivity$a */
    public class ViewOnClickListenerC16894a implements View.OnClickListener {
        public ViewOnClickListenerC16894a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            EyesProtectActivity.this.m65444c5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.EyesProtectActivity$b */
    public class ViewOnClickListenerC16895b implements View.OnClickListener {
        public ViewOnClickListenerC16895b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (EyesProtectActivity.this.f60120f.m65669a(EyesProtectActivity.this.getApplicationContext())) {
                EyesProtectActivity.this.f60117c.setText(C8207R.string.setting_close_eye_protect);
                C6518a.m23605j(EyesProtectActivity.this, C8207R.string.setting_open_eye_protect_tip).m23623s();
            } else {
                EyesProtectActivity.this.f60117c.setText(C8207R.string.setting_open_eye_protect);
                C6518a.m23605j(EyesProtectActivity.this, C8207R.string.setting_close_eye_protect_tip).m23623s();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.EyesProtectActivity$c */
    public class C16896c implements CToolbar.InterfaceC8173c {
        public C16896c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == EyesProtectActivity.this.f60115a.getLeftAction()) {
                EyesProtectActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.EyesProtectActivity$d */
    public class ViewOnClickListenerC16897d implements View.OnClickListener {
        public ViewOnClickListenerC16897d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int iM65613c = EyesProtectActivity.this.f60119e.m65613c();
            EyesProtectActivity.this.f60120f.m65675g(EyesProtectActivity.this.getApplicationContext(), iM65613c);
            EyesProtectActivity.this.f60118d.setText(((iM65613c + 4) * 10) + EyesProtectActivity.this.getString(C8207R.string.minute));
            if (EyesProtectActivity.this.f60120f.m65673e(EyesProtectActivity.this.getApplicationContext())) {
                C37783a.m155428b().m155432f();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f60115a = cToolbar;
        cToolbar.setTitle(C8207R.string.setting_youngster_model);
        this.f60115a.setOnActionClickListener(this.f60121g);
        this.f60116b = findViewById(C8207R.id.rlSetTime);
        this.f60117c = (TextView) findViewById(C8207R.id.tvOpen);
        this.f60118d = (TextView) findViewById(C8207R.id.tvArrow);
        this.f60116b.setOnClickListener(new ViewOnClickListenerC16894a());
        if (this.f60120f.m65673e(getApplicationContext())) {
            this.f60117c.setText(C8207R.string.setting_close_eye_protect);
        } else {
            this.f60117c.setText(C8207R.string.setting_open_eye_protect);
        }
        this.f60117c.setOnClickListener(new ViewOnClickListenerC16895b());
        int iM65670b = this.f60120f.m65670b(getApplicationContext());
        if (iM65670b != 0) {
            this.f60118d.setText(iM65670b + getString(C8207R.string.minute));
        }
    }

    /* renamed from: c5 */
    public final void m65444c5() {
        List<String> listM65672d = this.f60120f.m65672d();
        int iM65671c = this.f60120f.m65671c(getApplicationContext());
        DialogC16947k dialogC16947k = this.f60119e;
        if (dialogC16947k == null) {
            this.f60119e = new DialogC16947k.b(this).m65624h(getString(C8207R.string.setting_time_set)).m65625i(listM65672d).m65623g(iM65671c).m65627k(new ViewOnClickListenerC16897d()).m65622f();
        } else {
            dialogC16947k.m65615e(iM65671c);
        }
        this.f60119e.show();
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
        setContentView(C8207R.layout.layout_eyes_protect_model);
        this.f60120f = (EyesViewModel) new ViewModelProvider(this).get(EyesViewModel.class);
        initView();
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
