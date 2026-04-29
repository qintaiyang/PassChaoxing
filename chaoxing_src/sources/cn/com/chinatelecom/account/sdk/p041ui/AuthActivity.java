package cn.com.chinatelecom.account.sdk.p041ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.p038d.C2736d;
import cn.com.chinatelecom.account.api.p038d.C2738f;
import cn.com.chinatelecom.account.api.p038d.C2739g;
import cn.com.chinatelecom.account.api.p038d.C2742j;
import cn.com.chinatelecom.account.sdk.p039a.C2751a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.security.NoSuchAlgorithmException;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AuthActivity extends AbstractActivityC2768a {

    /* renamed from: s */
    private static final String f2822s = "AuthActivity";

    /* renamed from: t */
    private static AuthActivity f2823t;

    /* renamed from: u */
    private C2761a f2824u = null;

    /* renamed from: v */
    private String f2825v = null;

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.AuthActivity$a */
    public class C2761a extends BroadcastReceiver {
        private C2761a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AuthActivity.this.m2843g();
        }
    }

    /* renamed from: a */
    public static synchronized AuthActivity m2815a() {
        return f2823t;
    }

    /* renamed from: l */
    private void m2817l() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("cn.com.chinatelecom.account.sdk.preAuth.Action");
            C2761a c2761a = new C2761a();
            this.f2824u = c2761a;
            registerReceiver(c2761a, intentFilter, null, null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: m */
    private void m2818m() {
        try {
            C2761a c2761a = this.f2824u;
            if (c2761a != null) {
                unregisterReceiver(c2761a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p041ui.AbstractActivityC2768a
    /* renamed from: b */
    public String mo2819b() {
        if (this.f2825v == null) {
            this.f2825v = C2736d.m2496a();
        }
        return this.f2825v;
    }

    @Override // cn.com.chinatelecom.account.sdk.p041ui.AbstractActivityC2768a, cn.com.chinatelecom.account.sdk.p041ui.InterfaceC2770c
    /* renamed from: c */
    public void mo2820c() {
        C2738f.m2530a(this.f2825v).m2521b(C2739g.m2550f(this)).m2525c(0L);
        C2751a.m2753a().m2761a(C2742j.m2575f());
    }

    /* renamed from: d */
    public void m2821d() {
        C2712a.m2381a(f2822s, "finishActivity");
        synchronized (AuthActivity.class) {
            try {
                AuthActivity authActivity = f2823t;
                if (authActivity != null && !authActivity.isFinishing()) {
                    f2823t.finish();
                    f2823t = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: k */
    private void m2816k() throws NoSuchAlgorithmException {
        C2738f.m2530a(mo2819b()).m2517a(C2736d.m2497a(this)).m2523c("Login").m2521b(C2739g.m2550f(this)).m2528f(C2739g.m2553i(this));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        mo2820c();
    }

    @Override // cn.com.chinatelecom.account.sdk.p041ui.AbstractActivityC2768a, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        synchronized (AuthActivity.class) {
            try {
                f2823t = this;
            } catch (Throwable th) {
                NBSAppInstrumentation.activityCreateEndIns();
                throw th;
            }
        }
        m2817l();
        m2816k();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2846j();
        m2818m();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i9);
        return super.onKeyDown(i9, keyEvent);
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
