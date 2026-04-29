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
import com.chaoxing.study.contacts.event.CurrentUserEvent;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyFollowToFollowMeActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public FragmentManager f92376a;

    /* renamed from: b */
    public RadioGroup f92377b;

    /* renamed from: c */
    public RadioButton f92378c;

    /* renamed from: d */
    public RadioButton f92379d;

    /* renamed from: e */
    public Button f92380e;

    /* renamed from: f */
    public boolean f92381f = false;

    /* renamed from: g */
    public Account f92382g;

    /* renamed from: h */
    public int f92383h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyFollowToFollowMeActivity$a */
    public class C24404a implements RadioGroup.OnCheckedChangeListener {
        public C24404a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            FragmentTransaction fragmentTransactionBeginTransaction = MyFollowToFollowMeActivity.this.f92376a.beginTransaction();
            fragmentTransactionBeginTransaction.replace(C24133R.id.fl_frame_context, MyFollowToFollowMeActivity.this.m99755U4(checkedId));
            fragmentTransactionBeginTransaction.commit();
        }
    }

    private void initData() {
        String str;
        String str2;
        this.f92378c = (RadioButton) findViewById(C24133R.id.rb_myradio);
        RadioButton radioButton = (RadioButton) findViewById(C24133R.id.rb_myradiome);
        this.f92379d = radioButton;
        if (this.f92383h == 1) {
            radioButton.setChecked(true);
        } else {
            this.f92378c.setChecked(true);
        }
        if (this.f92381f) {
            return;
        }
        int sex = this.f92382g.getSex();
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
        this.f92378c.setText("" + str);
        this.f92379d.setText("" + str2);
    }

    private void initView() {
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f92380e = button;
        button.setOnClickListener(this);
        this.f92376a = getSupportFragmentManager();
        RadioGroup radioGroup = (RadioGroup) findViewById(C24133R.id.rg_tab);
        this.f92377b = radioGroup;
        radioGroup.setOnCheckedChangeListener(new C24404a());
    }

    /* renamed from: U4 */
    public Fragment m99755U4(int index) {
        AttentionMemberForOtherFragment attentionMemberForOtherFragment;
        Fragment attentionMemberForOtherFragment2;
        Bundle bundle;
        Bundle bundle2;
        if (index == C24133R.id.rb_myradio) {
            if (this.f92381f) {
                attentionMemberForOtherFragment = new AttentionMemberForOtherFragment();
                bundle2 = new Bundle();
                bundle2.putInt("isfollower", 1);
                bundle2.putInt("ui_flag", 11);
                bundle2.putInt("default_state", 2);
                bundle2.putParcelable("user", this.f92382g);
            } else {
                attentionMemberForOtherFragment = new AttentionMemberForOtherFragment();
                bundle2 = new Bundle();
                bundle2.putInt("isfollower", 1);
                bundle2.putInt("ui_flag", 11);
                bundle2.putParcelable("user", this.f92382g);
            }
            attentionMemberForOtherFragment.setArguments(bundle2);
        } else {
            attentionMemberForOtherFragment = null;
        }
        if (index != C24133R.id.rb_myradiome) {
            return attentionMemberForOtherFragment;
        }
        if (this.f92381f) {
            attentionMemberForOtherFragment2 = new AttentionMemberFragment();
            bundle = new Bundle();
            bundle.putInt("isfollower", 0);
            bundle.putInt("ui_flag", 11);
        } else {
            attentionMemberForOtherFragment2 = new AttentionMemberForOtherFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putInt("isfollower", 0);
            bundle3.putInt("ui_flag", 11);
            bundle3.putParcelable("user", this.f92382g);
            bundle = bundle3;
        }
        attentionMemberForOtherFragment2.setArguments(bundle);
        return attentionMemberForOtherFragment2;
    }

    @Subscribe
    public void refreshTitle(CurrentUserEvent event) {
        String str;
        String str2;
        if (this.f92381f) {
            return;
        }
        int sex = event.getSex();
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
        this.f92378c.setText("" + str);
        this.f92379d.setText("" + str2);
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
        EventBus.getDefault().register(this);
        setContentView(C24133R.layout.activity_myfollowtofollowme);
        this.f92381f = getIntent().getBooleanExtra("isCurrentUser", false);
        this.f92382g = (Account) getIntent().getParcelableExtra("user");
        this.f92383h = getIntent().getIntExtra("displayChild", 0);
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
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
