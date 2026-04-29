package cn.com.chinatelecom.account.sdk.p041ui;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.p038d.C2736d;
import cn.com.chinatelecom.account.api.p038d.C2738f;
import cn.com.chinatelecom.account.api.p038d.C2739g;
import cn.com.chinatelecom.account.api.p038d.C2742j;
import cn.com.chinatelecom.account.sdk.p039a.C2751a;
import java.security.NoSuchAlgorithmException;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MiniAuthActivity extends AbstractActivityC2768a {

    /* renamed from: s */
    private static final String f2827s = "MiniAuthActivity";

    /* renamed from: t */
    private static MiniAuthActivity f2828t;

    /* renamed from: u */
    private C2763a f2829u = null;

    /* renamed from: v */
    private String f2830v = null;

    /* renamed from: cn.com.chinatelecom.account.sdk.ui.MiniAuthActivity$a */
    public class C2763a extends BroadcastReceiver {
        private C2763a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MiniAuthActivity.this.m2843g();
        }
    }

    /* renamed from: a */
    public static synchronized MiniAuthActivity m2822a() {
        return f2828t;
    }

    /* renamed from: a */
    private void m2823a(int i9, int i10, int i11) {
        try {
            Point pointM2755a = this.f2860q.m2755a((Activity) this);
            if (i9 == 0) {
                i9 = (int) (pointM2755a.x * 0.8d);
            }
            if (i10 == 0) {
                i10 = (int) (pointM2755a.x * 0.8d);
            }
            if (i11 == 0) {
                i11 = 17;
            }
            Window window = getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = i9;
                attributes.height = i10;
                window.setAttributes(attributes);
                window.setGravity(i11);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: l */
    private void m2825l() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("cn.com.chinatelecom.account.sdk.preAuth.Action");
            C2763a c2763a = new C2763a();
            this.f2829u = c2763a;
            registerReceiver(c2763a, intentFilter);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: m */
    private void m2826m() {
        try {
            C2763a c2763a = this.f2829u;
            if (c2763a != null) {
                unregisterReceiver(c2763a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.p041ui.AbstractActivityC2768a
    /* renamed from: b */
    public String mo2819b() {
        if (this.f2830v == null) {
            this.f2830v = C2736d.m2496a();
        }
        return this.f2830v;
    }

    @Override // cn.com.chinatelecom.account.sdk.p041ui.AbstractActivityC2768a, cn.com.chinatelecom.account.sdk.p041ui.InterfaceC2770c
    /* renamed from: c */
    public void mo2820c() {
        C2738f.m2530a(this.f2830v).m2521b(C2739g.m2550f(this)).m2525c(0L);
        C2751a.m2753a().m2761a(C2742j.m2575f());
    }

    /* renamed from: d */
    public void m2827d() {
        C2712a.m2381a(f2827s, "finishActivity");
        synchronized (MiniAuthActivity.class) {
            try {
                MiniAuthActivity miniAuthActivity = f2828t;
                if (miniAuthActivity != null && !miniAuthActivity.isFinishing()) {
                    f2828t.finish();
                    f2828t = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: k */
    private void m2824k() throws NoSuchAlgorithmException {
        C2738f.m2530a(mo2819b()).m2517a(C2736d.m2497a(this)).m2523c("MiniLogin").m2521b(C2739g.m2550f(this)).m2528f(C2739g.m2553i(this));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        mo2820c();
    }

    @Override // cn.com.chinatelecom.account.sdk.p041ui.AbstractActivityC2768a, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        super.onCreate(bundle);
        synchronized (MiniAuthActivity.class) {
            f2828t = this;
        }
        m2825l();
        m2823a(this.f2858o.m2589I(), this.f2858o.m2590J(), this.f2858o.m2591K());
        m2824k();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2846j();
        m2826m();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
