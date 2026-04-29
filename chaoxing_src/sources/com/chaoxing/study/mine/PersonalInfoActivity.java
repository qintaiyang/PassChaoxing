package com.chaoxing.study.mine;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.Objects;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonalInfoActivity extends BaseActivity implements InterfaceC2930m {

    /* renamed from: a */
    public String f93762a;

    /* renamed from: b */
    public String f93763b;

    /* renamed from: c */
    public PersonalInfoFragment f93764c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.PersonalInfoActivity$a */
    public class RunnableC24625a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24625a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (PersonalInfoActivity.this.f93764c != null && PersonalInfoActivity.this.f93764c.isAdded()) {
                PersonalInfoActivity.this.f93764c.m100829Ma();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private void setSystemUI() {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.getDecorView().setSystemUiVisibility(1808);
        mo4116Z1(window.getDecorView());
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
        if (getSupportFragmentManager().getBackStackEntryCount() > 1 && getSupportFragmentManager().popBackStackImmediate()) {
            if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
                C8121c.m31110c(this).m31129n(true);
                if (Build.VERSION.SDK_INT <= 28) {
                    getWeakHandler().post(new RunnableC24625a());
                    return;
                }
                return;
            }
            return;
        }
        PersonalInfoFragment personalInfoFragment = this.f93764c;
        if (personalInfoFragment != null) {
            String strM100834ba = personalInfoFragment.m100834ba();
            Intent intent = new Intent();
            intent.putExtra("name", strM100834ba);
            setResult(this.f93764c.m100835ca(), intent);
        }
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_fragment);
        setSystemUI();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f93762a = extras.getString("puid");
            this.f93763b = extras.getString("uid");
        }
        if (C33960f.m137127c(this.f93762a) && C33960f.m137127c(this.f93763b)) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            PersonalInfoFragment personalInfoFragmentM100804ga = PersonalInfoFragment.m100804ga(extras);
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.fragment_container, personalInfoFragmentM100804ga).addToBackStack(PersonalInfoFragment.class.getName()).commit();
            this.f93764c = personalInfoFragmentM100804ga;
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        String string;
        String string2;
        super.onNewIntent(intent);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            string = extras.getString("puid");
            string2 = extras.getString("uid");
        } else {
            string = null;
            string2 = null;
        }
        if (C33960f.m137127c(string) && C33960f.m137127c(string2)) {
            finish();
        } else if (!Objects.equals(string, this.f93762a) && !Objects.equals(string2, this.f93763b)) {
            intent.addFlags(268435456);
            startActivity(intent);
        }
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

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
    }
}
