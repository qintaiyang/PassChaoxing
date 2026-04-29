package com.chaoxing.reminder.activity;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Date;
import mr.C37805b;
import nr.C37996a;
import nr.C38002g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RemindDetailByNetActivity extends AppCompatActivity implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f90243a;

    /* renamed from: b */
    public ImageView f90244b;

    /* renamed from: c */
    public TextView f90245c;

    /* renamed from: d */
    public TextView f90246d;

    /* renamed from: e */
    public TextView f90247e;

    /* renamed from: f */
    public EditText f90248f;

    /* renamed from: g */
    public Button f90249g;

    /* renamed from: h */
    public String f90250h;

    /* renamed from: i */
    public Long f90251i;

    /* renamed from: j */
    public Long f90252j;

    public void initView() {
        this.f90243a = (ImageView) findViewById(C23932R.id.actionbar_iv_left);
        this.f90244b = (ImageView) findViewById(C23932R.id.actionbar_iv_add);
        this.f90246d = (TextView) findViewById(C23932R.id.actionbar_tv_right);
        this.f90245c = (TextView) findViewById(C23932R.id.actionbar_tv_mid);
        this.f90247e = (TextView) findViewById(C23932R.id.detail_time_happen);
        this.f90248f = (EditText) findViewById(C23932R.id.detail_remind_content);
        this.f90249g = (Button) findViewById(C23932R.id.join_reminder);
        this.f90246d.setVisibility(4);
        this.f90244b.setImageResource(C23932R.mipmap.reminder_share_img);
        this.f90245c.setText("提醒详情");
        this.f90243a.setOnClickListener(this);
        this.f90244b.setOnClickListener(this);
        this.f90249g.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C23932R.id.actionbar_iv_left) {
            finish();
        } else if (id2 == C23932R.id.join_reminder) {
            if (this.f90251i.longValue() < System.currentTimeMillis()) {
                C6518a.m23606k(this, "提醒时间已过").m23623s();
            } else {
                new C38002g(this).m156529m(new RemindBean(0, this.f90252j, this.f90251i, 0L, this.f90250h, 0));
                C6518a.m23606k(this, "已保存至您的提醒列表").m23623s();
                finish();
            }
        } else if (id2 == C23932R.id.actionbar_iv_add) {
            C37805b.m155475a().m155480f(this, new RemindBean(0, this.f90252j, this.f90251i, 0L, this.f90250h, 0));
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        setContentView(C23932R.layout.activity_remind_detail_by_net);
        initView();
        this.f90250h = getIntent().getStringExtra("remindeContent");
        this.f90251i = Long.valueOf(getIntent().getLongExtra("happenTime", 0L));
        this.f90252j = Long.valueOf(getIntent().getLongExtra("creatTime", 0L));
        TextView textView = this.f90247e;
        if (0 != this.f90251i.longValue()) {
            str = C37996a.f140406a.format(new Date(this.f90251i.longValue()));
        } else {
            str = "未知";
        }
        textView.setText(str);
        this.f90248f.setText(this.f90250h);
        this.f90248f.setFocusable(false);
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

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
