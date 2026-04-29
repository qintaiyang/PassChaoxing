package cn.com.chinatelecom.account.sdk.p026ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.p023d.C2653d;
import cn.com.chinatelecom.account.api.p023d.C2655f;
import cn.com.chinatelecom.account.api.p023d.C2656g;
import cn.com.chinatelecom.account.api.p023d.C2659j;
import cn.com.chinatelecom.account.sdk.p024a.C2668a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.security.NoSuchAlgorithmException;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AuthActivity extends AbstractActivityC2685a {

    /* renamed from: s */
    private static final String f2580s = "AuthActivity";

    /* renamed from: t */
    private static AuthActivity f2581t;

    /* renamed from: u */
    private C2678a f2582u = null;

    /* renamed from: v */
    private String f2583v = null;

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.AuthActivity$a */
    public class C2678a extends BroadcastReceiver {
        private C2678a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AuthActivity.this.m2538g();
        }
    }

    /* renamed from: a */
    public static synchronized AuthActivity m2510a() {
        return f2581t;
    }

    /* renamed from: l */
    private void m2512l() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("cn.com.chinatelecom.account.sdk.preAuth.Action");
            C2678a c2678a = new C2678a();
            this.f2582u = c2678a;
            registerReceiver(c2678a, intentFilter, null, null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: m */
    private void m2513m() {
        try {
            C2678a c2678a = this.f2582u;
            if (c2678a != null) {
                unregisterReceiver(c2678a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p026ui.AbstractActivityC2685a
    /* renamed from: b */
    public String mo2514b() {
        if (this.f2583v == null) {
            this.f2583v = C2653d.m2191a();
        }
        return this.f2583v;
    }

    @Override // cn.com.chinatelecom.account.sdk.p026ui.AbstractActivityC2685a, cn.com.chinatelecom.account.sdk.p026ui.InterfaceC2687c
    /* renamed from: c */
    public void mo2515c() {
        C2655f.m2225a(this.f2583v).m2216b(C2656g.m2245f(this)).m2220c(0L);
        C2668a.m2448a().m2456a(C2659j.m2270f());
    }

    /* renamed from: d */
    public void m2516d() {
        C2629a.m2076a(f2580s, "finishActivity");
        synchronized (AuthActivity.class) {
            try {
                AuthActivity authActivity = f2581t;
                if (authActivity != null && !authActivity.isFinishing()) {
                    f2581t.finish();
                    f2581t = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: k */
    private void m2511k() throws NoSuchAlgorithmException {
        C2655f.m2225a(mo2514b()).m2212a(C2653d.m2192a(this)).m2218c("Login").m2216b(C2656g.m2245f(this)).m2223f(C2656g.m2248i(this));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        mo2515c();
    }

    @Override // cn.com.chinatelecom.account.sdk.p026ui.AbstractActivityC2685a, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        synchronized (AuthActivity.class) {
            try {
                f2581t = this;
            } catch (Throwable th) {
                NBSAppInstrumentation.activityCreateEndIns();
                throw th;
            }
        }
        m2512l();
        m2511k();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2541j();
        m2513m();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i2);
        return super.onKeyDown(i2, keyEvent);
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
