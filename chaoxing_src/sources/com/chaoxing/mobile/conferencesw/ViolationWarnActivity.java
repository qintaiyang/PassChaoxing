package com.chaoxing.mobile.conferencesw;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.C23366y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViolationWarnActivity extends BaseActivity implements InterfaceC2930m, View.OnClickListener {

    /* renamed from: h */
    public static final String f38022h = "ViolationWarnActivity";

    /* renamed from: a */
    public ImageView f38023a;

    /* renamed from: b */
    public Button f38024b;

    /* renamed from: c */
    public TextView f38025c;

    /* renamed from: d */
    public View f38026d;

    /* renamed from: f */
    public String f38028f;

    /* renamed from: e */
    public boolean f38027e = true;

    /* renamed from: g */
    public final CountDownTimer f38029g = new CountDownTimerC11219a(5500, 1000);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.ViolationWarnActivity$a */
    public class CountDownTimerC11219a extends CountDownTimer {
        public CountDownTimerC11219a(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            ViolationWarnActivity.this.onBackPressed();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            long j11 = millisUntilFinished / 1000;
            if (j11 > 0) {
                ViolationWarnActivity.this.f38024b.setText(ViolationWarnActivity.this.getString(C8207R.string.violation_know_text, Long.valueOf(j11)));
            } else {
                ViolationWarnActivity.this.f38024b.setText(ViolationWarnActivity.this.getString(C8207R.string.violation_know_text));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.ViolationWarnActivity$b */
    public class C11220b implements Observer<InterfaceC2930m.a> {
        public C11220b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            ViolationWarnActivity.this.f38026d.setPadding(ViolationWarnActivity.this.f38026d.getPaddingLeft(), ViolationWarnActivity.this.f38026d.getPaddingTop() + insets.f2962a.top, ViolationWarnActivity.this.f38026d.getPaddingRight(), ViolationWarnActivity.this.f38026d.getPaddingBottom());
        }
    }

    private void initView() {
        this.f38023a = (ImageView) findViewById(C8207R.id.iv_back);
        this.f38024b = (Button) findViewById(C8207R.id.btn_violation_know);
        this.f38025c = (TextView) findViewById(C8207R.id.tv_appeal);
        this.f38026d = findViewById(C8207R.id.rl_top);
        this.f38024b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f38535a.onClick(view);
            }
        });
        this.f38025c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f38535a.onClick(view);
            }
        });
    }

    private void setSystemUI() {
        mo4116Z1(getWindow().getDecorView());
        mo4115L0().observe(this, new C11220b());
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 != C8207R.id.iv_back && id2 != C8207R.id.btn_violation_know) {
            if (id2 == C8207R.id.tv_appeal) {
                C6335d.m22919d().mo22909i(f38022h, "onClick tv appeal");
                if (!TextUtils.isEmpty(this.f38028f)) {
                    C23366y.m93668b(this, this.f38028f);
                }
            }
        } else {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_violation_warn_layout);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        getWindow().setStatusBarColor(0);
        this.f38028f = getIntent().getStringExtra("violationUrl");
        initView();
        setSystemUI();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.f38029g;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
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
        if (this.f38027e) {
            this.f38029g.start();
            this.f38027e = false;
        }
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
