package com.chaoxing.study.contacts.p267ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24133R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyFollowToFansActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public FragmentManager f92368a;

    /* renamed from: b */
    public RadioGroup f92369b;

    /* renamed from: c */
    public RadioButton f92370c;

    /* renamed from: d */
    public RadioButton f92371d;

    /* renamed from: e */
    public Button f92372e;

    /* renamed from: f */
    public boolean f92373f = false;

    /* renamed from: g */
    public Account f92374g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyFollowToFansActivity$a */
    public class C24403a implements RadioGroup.OnCheckedChangeListener {
        public C24403a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            FragmentTransaction fragmentTransactionBeginTransaction = MyFollowToFansActivity.this.f92368a.beginTransaction();
            fragmentTransactionBeginTransaction.replace(C24133R.id.fl_frame_context, MyFollowToFansActivity.this.m99753U4(checkedId));
            fragmentTransactionBeginTransaction.commit();
        }
    }

    private void initData() {
        String str;
        String str2;
        this.f92370c = (RadioButton) findViewById(C24133R.id.rb_myradio);
        RadioButton radioButton = (RadioButton) findViewById(C24133R.id.rb_myradiome);
        this.f92371d = radioButton;
        radioButton.setChecked(true);
        if (this.f92373f) {
            return;
        }
        int sex = this.f92374g.getSex();
        if (sex == 1) {
            str = "他关注的";
            str2 = "关注他的";
        } else if (sex == 0) {
            str = "她关注的";
            str2 = "关注她的";
        } else {
            str = "ta关注的";
            str2 = "关注ta的";
        }
        this.f92370c.setText("" + str);
        this.f92371d.setText("" + str2);
    }

    private void initView() {
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f92372e = button;
        button.setOnClickListener(this);
        this.f92368a = getSupportFragmentManager();
        RadioGroup radioGroup = (RadioGroup) findViewById(C24133R.id.rg_tab);
        this.f92369b = radioGroup;
        radioGroup.setOnCheckedChangeListener(new C24403a());
    }

    /* renamed from: U4 */
    public Fragment m99753U4(int index) {
        Fragment attentionMemberForOtherFragment;
        Bundle bundle;
        Fragment attentionMemberForOtherFragment2;
        Bundle bundle2;
        if (index == C24133R.id.rb_myradio) {
            if (this.f92373f) {
                attentionMemberForOtherFragment2 = new AttentionMemberFragment();
                bundle2 = new Bundle();
                bundle2.putInt("isfollower", 1);
                bundle2.putInt("ui_flag", 11);
            } else {
                attentionMemberForOtherFragment2 = new AttentionMemberForOtherFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putInt("isfollower", 1);
                bundle3.putInt("ui_flag", 11);
                bundle3.putParcelable("user", this.f92374g);
                bundle2 = bundle3;
            }
            attentionMemberForOtherFragment2.setArguments(bundle2);
            return attentionMemberForOtherFragment2;
        }
        if (index != C24133R.id.rb_myradiome) {
            return null;
        }
        if (this.f92373f) {
            attentionMemberForOtherFragment = new AttentionMemberFragment();
            bundle = new Bundle();
            bundle.putInt("isfollower", 0);
            bundle.putInt("ui_flag", 11);
        } else {
            attentionMemberForOtherFragment = new AttentionMemberForOtherFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putInt("isfollower", 0);
            bundle4.putInt("ui_flag", 11);
            bundle4.putParcelable("user", this.f92374g);
            bundle = bundle4;
        }
        attentionMemberForOtherFragment.setArguments(bundle);
        return attentionMemberForOtherFragment;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view.getId() == C24133R.id.btnLeft) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24133R.layout.activity_myfollowtofans);
        this.f92373f = getIntent().getBooleanExtra("isCurrentUser", false);
        this.f92374g = (Account) getIntent().getParcelableExtra("user");
        initView();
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
