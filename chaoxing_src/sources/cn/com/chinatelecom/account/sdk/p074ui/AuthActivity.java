package cn.com.chinatelecom.account.sdk.p074ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.p071d.C3249d;
import cn.com.chinatelecom.account.api.p071d.C3251f;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import cn.com.chinatelecom.account.api.p071d.C3255j;
import cn.com.chinatelecom.account.sdk.p072a.C3264a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.security.NoSuchAlgorithmException;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AuthActivity extends AbstractActivityC3281a {

    /* renamed from: s */
    private static final String f4523s = "AuthActivity";

    /* renamed from: t */
    private static AuthActivity f4524t;

    /* renamed from: u */
    private C3274a f4525u = null;

    /* renamed from: v */
    private String f4526v = null;

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.AuthActivity$a */
    public class C3274a extends BroadcastReceiver {
        private C3274a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AuthActivity.this.m6134g();
        }
    }

    /* renamed from: a */
    public static synchronized AuthActivity m6106a() {
        return f4524t;
    }

    /* renamed from: l */
    private void m6108l() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("cn.com.chinatelecom.account.sdk.preAuth.Action");
            C3274a c3274a = new C3274a();
            this.f4525u = c3274a;
            registerReceiver(c3274a, intentFilter, null, null);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: m */
    private void m6109m() {
        try {
            C3274a c3274a = this.f4525u;
            if (c3274a != null) {
                unregisterReceiver(c3274a);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p074ui.AbstractActivityC3281a
    /* renamed from: b */
    public String mo6110b() {
        if (this.f4526v == null) {
            this.f4526v = C3249d.m5787a();
        }
        return this.f4526v;
    }

    @Override // cn.com.chinatelecom.account.sdk.p074ui.AbstractActivityC3281a, cn.com.chinatelecom.account.sdk.p074ui.InterfaceC3283c
    /* renamed from: c */
    public void mo6111c() {
        C3251f.m5821a(this.f4526v).m5812b(C3252g.m5841f(this)).m5816c(0L);
        C3264a.m6044a().m6052a(C3255j.m5866f());
    }

    /* renamed from: d */
    public void m6112d() {
        C3225a.m5672a(f4523s, "finishActivity");
        synchronized (AuthActivity.class) {
            try {
                AuthActivity authActivity = f4524t;
                if (authActivity != null && !authActivity.isFinishing()) {
                    f4524t.finish();
                    f4524t = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    private void m6107k() throws NoSuchAlgorithmException {
        C3251f.m5821a(mo6110b()).m5808a(C3249d.m5788a(this)).m5814c("Login").m5812b(C3252g.m5841f(this)).m5819f(C3252g.m5844i(this));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        mo6111c();
    }

    @Override // cn.com.chinatelecom.account.sdk.p074ui.AbstractActivityC3281a, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        synchronized (AuthActivity.class) {
            try {
                f4524t = this;
            } catch (Throwable th2) {
                NBSAppInstrumentation.activityCreateEndIns();
                throw th2;
            }
        }
        m6108l();
        m6107k();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m6137j();
        m6109m();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
