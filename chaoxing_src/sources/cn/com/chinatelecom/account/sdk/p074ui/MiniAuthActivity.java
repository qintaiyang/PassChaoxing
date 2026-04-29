package cn.com.chinatelecom.account.sdk.p074ui;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.p071d.C3249d;
import cn.com.chinatelecom.account.api.p071d.C3251f;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import cn.com.chinatelecom.account.api.p071d.C3255j;
import cn.com.chinatelecom.account.sdk.p072a.C3264a;
import java.security.NoSuchAlgorithmException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MiniAuthActivity extends AbstractActivityC3281a {

    /* renamed from: s */
    private static final String f4528s = "MiniAuthActivity";

    /* renamed from: t */
    private static MiniAuthActivity f4529t;

    /* renamed from: u */
    private C3276a f4530u = null;

    /* renamed from: v */
    private String f4531v = null;

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.MiniAuthActivity$a */
    public class C3276a extends BroadcastReceiver {
        private C3276a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MiniAuthActivity.this.m6134g();
        }
    }

    /* renamed from: a */
    public static synchronized MiniAuthActivity m6113a() {
        return f4529t;
    }

    /* renamed from: a */
    private void m6114a(int i11, int i12, int i13) {
        try {
            Point pointM6046a = this.f4561q.m6046a((Activity) this);
            if (i11 == 0) {
                i11 = (int) (pointM6046a.x * 0.8d);
            }
            if (i12 == 0) {
                i12 = (int) (pointM6046a.x * 0.8d);
            }
            if (i13 == 0) {
                i13 = 17;
            }
            Window window = getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = i11;
                attributes.height = i12;
                window.setAttributes(attributes);
                window.setGravity(i13);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: l */
    private void m6116l() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("cn.com.chinatelecom.account.sdk.preAuth.Action");
            C3276a c3276a = new C3276a();
            this.f4530u = c3276a;
            registerReceiver(c3276a, intentFilter);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: m */
    private void m6117m() {
        try {
            C3276a c3276a = this.f4530u;
            if (c3276a != null) {
                unregisterReceiver(c3276a);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p074ui.AbstractActivityC3281a
    /* renamed from: b */
    public String mo6110b() {
        if (this.f4531v == null) {
            this.f4531v = C3249d.m5787a();
        }
        return this.f4531v;
    }

    @Override // cn.com.chinatelecom.account.sdk.p074ui.AbstractActivityC3281a, cn.com.chinatelecom.account.sdk.p074ui.InterfaceC3283c
    /* renamed from: c */
    public void mo6111c() {
        C3251f.m5821a(this.f4531v).m5812b(C3252g.m5841f(this)).m5816c(0L);
        C3264a.m6044a().m6052a(C3255j.m5866f());
    }

    /* renamed from: d */
    public void m6118d() {
        C3225a.m5672a(f4528s, "finishActivity");
        synchronized (MiniAuthActivity.class) {
            try {
                MiniAuthActivity miniAuthActivity = f4529t;
                if (miniAuthActivity != null && !miniAuthActivity.isFinishing()) {
                    f4529t.finish();
                    f4529t = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    private void m6115k() throws NoSuchAlgorithmException {
        C3251f.m5821a(mo6110b()).m5808a(C3249d.m5788a(this)).m5814c("MiniLogin").m5812b(C3252g.m5841f(this)).m5819f(C3252g.m5844i(this));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        mo6111c();
    }

    @Override // cn.com.chinatelecom.account.sdk.p074ui.AbstractActivityC3281a, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        super.onCreate(bundle);
        synchronized (MiniAuthActivity.class) {
            f4529t = this;
        }
        m6116l();
        m6114a(this.f4559o.m5880I(), this.f4559o.m5881J(), this.f4559o.m5882K());
        m6115k();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m6137j();
        m6117m();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
