package com.chaoxing.library.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.activity.result.ActivityResultCaller;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.helper.C8163b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FragmentContainerActivity extends BaseActivity {

    /* renamed from: b */
    public static final String f26332b = "fragment";

    /* renamed from: c */
    public static final String f26333c = "extras";

    /* renamed from: d */
    public static final String f26334d = "swipeBackEnable";

    /* renamed from: a */
    public Fragment f26335a;

    /* renamed from: T4 */
    public final Fragment m30962T4(Class<? extends Fragment> fragmentClazz, Bundle args) throws IllegalAccessException, InstantiationException {
        Fragment fragmentNewInstance;
        Fragment fragment = null;
        if (fragmentClazz != null) {
            try {
                fragmentNewInstance = fragmentClazz.newInstance();
            } catch (IllegalAccessException e11) {
                e = e11;
            } catch (InstantiationException e12) {
                e = e12;
            }
            try {
                fragmentNewInstance.setArguments(args);
                return fragmentNewInstance;
            } catch (IllegalAccessException e13) {
                e = e13;
                fragment = fragmentNewInstance;
                e.printStackTrace();
                return fragment;
            } catch (InstantiationException e14) {
                e = e14;
                fragment = fragmentNewInstance;
                e.printStackTrace();
                return fragment;
            }
        }
        return fragment;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragment = this.f26335a;
        if (fragment != null && fragment.isAdded()) {
            ActivityResultCaller activityResultCaller = this.f26335a;
            if (activityResultCaller instanceof InterfaceC8112m) {
                InterfaceC8112m interfaceC8112m = (InterfaceC8112m) activityResultCaller;
                if (interfaceC8112m.m31065a() && interfaceC8112m.onBackPressed()) {
                    return;
                }
            } else if (activityResultCaller instanceof InterfaceC32467c) {
                InterfaceC32467c interfaceC32467c = (InterfaceC32467c) activityResultCaller;
                if (interfaceC32467c.hasPrevious() && interfaceC32467c.onBackPressed()) {
                    return;
                }
            }
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws IllegalAccessException, InstantiationException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        C8163b.m31312e(this);
        super.onCreate(savedInstanceState);
        setContentView(C8096R.layout.cl_activity_fragment_container);
        Intent intent = getIntent();
        if (!intent.getBooleanExtra(f26334d, false)) {
            C8121c.m31110c(this).m31129n(false);
            C8121c.m31110c(this).m31126k(false);
        }
        Fragment fragmentM30962T4 = m30962T4((Class) intent.getSerializableExtra(f26332b), getIntent().getBundleExtra("extras"));
        this.f26335a = fragmentM30962T4;
        if (fragmentM30962T4 != null) {
            getSupportFragmentManager().beginTransaction().add(C8096R.id.fragment_container, this.f26335a).commit();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            finish();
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
}
