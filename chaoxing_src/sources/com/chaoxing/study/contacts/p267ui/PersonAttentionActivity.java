package com.chaoxing.study.contacts.p267ui;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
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
public class PersonAttentionActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: g */
    public static final int f92385g = 1;

    /* renamed from: h */
    public static final int f92386h = 2;

    /* renamed from: a */
    public Button f92387a;

    /* renamed from: b */
    public TextView f92388b;

    /* renamed from: c */
    public FragmentManager f92389c;

    /* renamed from: d */
    public boolean f92390d = false;

    /* renamed from: e */
    public Account f92391e;

    /* renamed from: f */
    public int f92392f;

    private void initData() {
        String str;
        if (this.f92390d) {
            str = this.f92392f == 1 ? "我关注的人" : "关注我的人";
        } else {
            int sex = this.f92391e.getSex();
            str = this.f92392f == 1 ? sex == 1 ? "他关注的人" : sex == 0 ? "她关注的人" : "ta关注的人" : sex == 1 ? "关注他的人" : sex == 0 ? "关注她的人" : "关注ta的人";
        }
        this.f92388b.setText(str);
        this.f92389c.beginTransaction().replace(C24133R.id.fl_frame_context, m99756T4(this.f92392f)).commit();
    }

    private void initView() {
        this.f92388b = (TextView) findViewById(C24133R.id.tvTitle);
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f92387a = button;
        button.setOnClickListener(this);
        this.f92389c = getSupportFragmentManager();
    }

    /* renamed from: T4 */
    public Fragment m99756T4(int index) {
        Fragment attentionMemberForOtherFragment;
        Bundle bundle;
        Fragment attentionMemberForOtherFragment2;
        Bundle bundle2;
        if (index == 1) {
            if (this.f92390d) {
                attentionMemberForOtherFragment = new AttentionMemberFragment();
                bundle = new Bundle();
                bundle.putInt("isfollower", 1);
                bundle.putInt("ui_flag", 11);
            } else {
                attentionMemberForOtherFragment = new AttentionMemberForOtherFragment();
                Bundle bundle3 = new Bundle();
                bundle3.putInt("isfollower", 1);
                bundle3.putInt("ui_flag", 11);
                bundle3.putParcelable("user", this.f92391e);
                bundle = bundle3;
            }
            attentionMemberForOtherFragment.setArguments(bundle);
            return attentionMemberForOtherFragment;
        }
        if (index != 2) {
            return null;
        }
        if (this.f92390d) {
            attentionMemberForOtherFragment2 = new AttentionMemberFragment();
            bundle2 = new Bundle();
            bundle2.putInt("isfollower", 0);
            bundle2.putInt("ui_flag", 11);
        } else {
            attentionMemberForOtherFragment2 = new AttentionMemberForOtherFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putInt("isfollower", 0);
            bundle4.putInt("ui_flag", 11);
            bundle4.putParcelable("user", this.f92391e);
            bundle2 = bundle4;
        }
        attentionMemberForOtherFragment2.setArguments(bundle2);
        return attentionMemberForOtherFragment2;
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
        setContentView(C24133R.layout.activity_personattention);
        Bundle extras = getIntent().getExtras();
        this.f92390d = extras.getBoolean("isCurrentUser", false);
        this.f92391e = (Account) extras.getParcelable("user");
        this.f92392f = extras.getInt("attentionType");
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
