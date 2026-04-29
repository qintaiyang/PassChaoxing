package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeReplyModeActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f70915a;

    /* renamed from: b */
    public ImageView f70916b;

    /* renamed from: c */
    public String f70917c = "0";

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvBack);
        TextView textView2 = (TextView) findViewById(C8207R.id.tvFinish);
        View viewFindViewById = findViewById(C8207R.id.rl_reply);
        View viewFindViewById2 = findViewById(C8207R.id.rl_comment);
        this.f70915a = (ImageView) findViewById(C8207R.id.iv_reply);
        this.f70916b = (ImageView) findViewById(C8207R.id.iv_comment);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        viewFindViewById.setOnClickListener(this);
        viewFindViewById2.setOnClickListener(this);
        textView2.setVisibility(8);
    }

    /* renamed from: T4 */
    public final void m76338T4(boolean isReply) {
        this.f70915a.setImageResource(isReply ? C8207R.drawable.ic_notice_reply_mode : 0);
        this.f70916b.setImageResource(isReply ? 0 : C8207R.drawable.ic_notice_reply_mode);
        this.f70917c = isReply ? "1" : "0";
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("replyMode", this.f70917c);
        setResult(-1, intent);
        super.finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.rl_reply) {
            if ("0".equals(this.f70917c)) {
                m76338T4(true);
                C6518a.m23605j(this, C8207R.string.notice_letter_mode_success).m23623s();
            }
        } else if (v11.getId() == C8207R.id.rl_comment) {
            if ("1".equals(this.f70917c)) {
                m76338T4(false);
                C6518a.m23605j(this, C8207R.string.notice_letter_mode_success).m23623s();
            }
        } else if (v11.getId() == C8207R.id.tvBack || v11.getId() == C8207R.id.tvFinish) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
        setContentView(C8207R.layout.activity_notice_reply_mode);
        initView();
        String stringExtra = getIntent().getStringExtra("replyMode");
        this.f70917c = stringExtra;
        m76338T4("1".equals(stringExtra));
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
