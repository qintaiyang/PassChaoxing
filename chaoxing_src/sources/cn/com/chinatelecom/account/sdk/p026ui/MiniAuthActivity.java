package cn.com.chinatelecom.account.sdk.p026ui;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.p023d.C2653d;
import cn.com.chinatelecom.account.api.p023d.C2655f;
import cn.com.chinatelecom.account.api.p023d.C2656g;
import cn.com.chinatelecom.account.api.p023d.C2659j;
import cn.com.chinatelecom.account.sdk.p024a.C2668a;
import java.security.NoSuchAlgorithmException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MiniAuthActivity extends AbstractActivityC2685a {

    /* renamed from: s */
    private static final String f2585s = "MiniAuthActivity";

    /* renamed from: t */
    private static MiniAuthActivity f2586t;

    /* renamed from: u */
    private C2680a f2587u = null;

    /* renamed from: v */
    private String f2588v = null;

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.MiniAuthActivity$a */
    public class C2680a extends BroadcastReceiver {
        private C2680a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MiniAuthActivity.this.m2538g();
        }
    }

    /* renamed from: a */
    public static synchronized MiniAuthActivity m2517a() {
        return f2586t;
    }

    /* renamed from: a */
    private void m2518a(int i2, int i3, int i4) {
        try {
            Point pointM2450a = this.f2618q.m2450a((Activity) this);
            if (i2 == 0) {
                i2 = (int) (pointM2450a.x * 0.8d);
            }
            if (i3 == 0) {
                i3 = (int) (pointM2450a.x * 0.8d);
            }
            if (i4 == 0) {
                i4 = 17;
            }
            Window window = getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = i2;
                attributes.height = i3;
                window.setAttributes(attributes);
                window.setGravity(i4);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: l */
    private void m2520l() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("cn.com.chinatelecom.account.sdk.preAuth.Action");
            C2680a c2680a = new C2680a();
            this.f2587u = c2680a;
            registerReceiver(c2680a, intentFilter);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: m */
    private void m2521m() {
        try {
            C2680a c2680a = this.f2587u;
            if (c2680a != null) {
                unregisterReceiver(c2680a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p026ui.AbstractActivityC2685a
    /* renamed from: b */
    public String mo2514b() {
        if (this.f2588v == null) {
            this.f2588v = C2653d.m2191a();
        }
        return this.f2588v;
    }

    @Override // cn.com.chinatelecom.account.sdk.p026ui.AbstractActivityC2685a, cn.com.chinatelecom.account.sdk.p026ui.InterfaceC2687c
    /* renamed from: c */
    public void mo2515c() {
        C2655f.m2225a(this.f2588v).m2216b(C2656g.m2245f(this)).m2220c(0L);
        C2668a.m2448a().m2456a(C2659j.m2270f());
    }

    /* renamed from: d */
    public void m2522d() {
        C2629a.m2076a(f2585s, "finishActivity");
        synchronized (MiniAuthActivity.class) {
            try {
                MiniAuthActivity miniAuthActivity = f2586t;
                if (miniAuthActivity != null && !miniAuthActivity.isFinishing()) {
                    f2586t.finish();
                    f2586t = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: k */
    private void m2519k() throws NoSuchAlgorithmException {
        C2655f.m2225a(mo2514b()).m2212a(C2653d.m2192a(this)).m2218c("MiniLogin").m2216b(C2656g.m2245f(this)).m2223f(C2656g.m2248i(this));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        mo2515c();
    }

    @Override // cn.com.chinatelecom.account.sdk.p026ui.AbstractActivityC2685a, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        super.onCreate(bundle);
        synchronized (MiniAuthActivity.class) {
            f2586t = this;
        }
        m2520l();
        m2518a(this.f2616o.m2284I(), this.f2616o.m2285J(), this.f2616o.m2286K());
        m2519k();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2541j();
        m2521m();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
