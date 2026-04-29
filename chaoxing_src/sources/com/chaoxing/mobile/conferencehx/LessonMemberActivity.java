package com.chaoxing.mobile.conferencehx;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.Nullable;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.ChatRoomFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LessonMemberActivity extends BaseActivity implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* renamed from: a */
    public ImageView f36932a;

    /* renamed from: b */
    public RadioGroup f36933b;

    /* renamed from: c */
    public LessonMemberFragment f36934c;

    /* renamed from: d */
    public ChatRoomFragment f36935d;

    /* renamed from: e */
    public RadioButton f36936e;

    /* renamed from: f */
    public RadioButton f36937f;

    /* renamed from: g */
    public String f36938g;

    private void initView() {
        this.f36932a = (ImageView) findViewById(C8207R.id.iv_back);
        this.f36933b = (RadioGroup) findViewById(C8207R.id.rg_head);
        this.f36936e = (RadioButton) findViewById(C8207R.id.rb_members);
        this.f36937f = (RadioButton) findViewById(C8207R.id.rb_chat);
        this.f36932a.setOnClickListener(this);
        this.f36933b.setOnCheckedChangeListener(this);
        this.f36933b.check(C8207R.id.rb_members);
    }

    /* renamed from: T4 */
    public final void m41533T4() {
        if (this.f36934c != null) {
            getSupportFragmentManager().beginTransaction().hide(this.f36934c).commitAllowingStateLoss();
        }
        if (this.f36935d == null) {
            this.f36935d = ChatRoomFragment.m34838Ya(this.f36938g, null);
            getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f36935d).commitAllowingStateLoss();
        } else {
            getSupportFragmentManager().beginTransaction().show(this.f36935d).commitAllowingStateLoss();
        }
        this.f36936e.setTextColor(getResources().getColor(C8207R.color.gray_999999));
        this.f36936e.setTextSize(17.0f);
        this.f36937f.setTextColor(getResources().getColor(C8207R.color.normal_black));
        this.f36937f.setTextSize(18.0f);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if (checkedId != C8207R.id.rb_members) {
            if (checkedId != C8207R.id.rb_chat || C26117w.m106867s(this.f36938g)) {
                return;
            }
            m41533T4();
            return;
        }
        this.f36936e.setTextColor(getResources().getColor(C8207R.color.normal_black));
        this.f36936e.setTextSize(18.0f);
        this.f36937f.setTextColor(getResources().getColor(C8207R.color.gray_999999));
        this.f36937f.setTextSize(17.0f);
        if (this.f36935d != null) {
            getSupportFragmentManager().beginTransaction().hide(this.f36935d).commitAllowingStateLoss();
        }
        if (this.f36934c != null) {
            getSupportFragmentManager().beginTransaction().show(this.f36934c).commitAllowingStateLoss();
            return;
        }
        LessonMemberFragment lessonMemberFragment = new LessonMemberFragment();
        this.f36934c = lessonMemberFragment;
        lessonMemberFragment.setArguments(getIntent().getExtras());
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_container, this.f36934c).commitAllowingStateLoss();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f36932a) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_lesson_member);
        this.f36938g = getIntent().getStringExtra("chatRoomId");
        initView();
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
