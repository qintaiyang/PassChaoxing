package com.chaoxing.mobile.study.app;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33961g;
import java.util.concurrent.TimeUnit;
import p887qj.C39292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AntiAddictionWarningActivity extends BaseActivity {

    /* renamed from: a */
    public TextView f81564a;

    /* renamed from: b */
    public TextView f81565b;

    /* renamed from: c */
    public TextView f81566c;

    /* renamed from: d */
    public View.OnClickListener f81567d = new ViewOnClickListenerC22109a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.app.AntiAddictionWarningActivity$a */
    public class ViewOnClickListenerC22109a implements View.OnClickListener {
        public ViewOnClickListenerC22109a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.tv_stop) {
                AntiAddictionWarningActivity.this.moveTaskToBack(true);
                AntiAddictionWarningActivity.this.finish();
            } else if (id2 == C8207R.id.tv_continue) {
                AntiAddictionWarningActivity.this.finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return 0;
    }

    /* renamed from: T4 */
    public final void m88074T4(long time) {
        String str = " " + TimeUnit.MILLISECONDS.toMinutes(time) + " ";
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan(C33961g.m137151i(this, 18.0f)), 0, str.length(), 33);
        spannableString.setSpan(new StyleSpan(1), 0, str.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "你已连续学习").append((CharSequence) spannableString).append((CharSequence) "分钟，请注意用眼健康，适当休息，合理安排学习时间");
        this.f81564a.setText(spannableStringBuilder);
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
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(1280);
        }
        C8121c.m31110c(this).m31129n(false);
        setContentView(C8207R.layout.activity_anti_addiction_warning);
        this.f81564a = (TextView) findViewById(C8207R.id.tv_tips);
        TextView textView = (TextView) findViewById(C8207R.id.tv_stop);
        this.f81565b = textView;
        textView.setOnClickListener(this.f81567d);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_continue);
        this.f81566c = textView2;
        textView2.setOnClickListener(this.f81567d);
        if (!C39292a.m159901a().m159902b(this)) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        long jM159903c = C39292a.m159901a().m159903c(this);
        if (jM159903c <= 0) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m88074T4(jM159903c);
            NBSAppInstrumentation.activityCreateEndIns();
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
