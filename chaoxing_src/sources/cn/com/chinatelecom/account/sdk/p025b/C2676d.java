package cn.com.chinatelecom.account.sdk.p025b;

import android.app.Activity;
import android.view.View;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.inter.UiHandler;
import cn.com.chinatelecom.account.sdk.p026ui.InterfaceC2687c;

/* renamed from: cn.com.chinatelecom.account.sdk.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2676d implements UiHandler {

    /* renamed from: a */
    private Activity f2576a;

    /* renamed from: b */
    private AuthViewConfig f2577b;

    /* renamed from: c */
    private AuthPageConfig f2578c;

    /* renamed from: d */
    private InterfaceC2687c f2579d;

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void closeActivity() {
        this.f2579d.mo2515c();
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void continueExecution() {
        if (this.f2577b.f2397aA == this.f2578c.m2291e()) {
            this.f2579d.mo2536e();
        } else if (this.f2577b.f2397aA == this.f2578c.m2294h()) {
            this.f2579d.mo2537f();
        } else if (this.f2577b.f2397aA == this.f2578c.m2288b()) {
            this.f2579d.mo2515c();
        }
        if (this.f2577b.f2399aC != null) {
            for (int i2 = 0; i2 < this.f2577b.f2399aC.size(); i2++) {
                if (this.f2577b.f2399aC.get(i2).intValue() == this.f2578c.m2291e()) {
                    this.f2579d.mo2536e();
                } else if (this.f2577b.f2399aC.get(i2).intValue() == this.f2578c.m2294h()) {
                    this.f2579d.mo2537f();
                } else if (this.f2577b.f2399aC.get(i2).intValue() == this.f2578c.m2288b()) {
                    this.f2579d.mo2515c();
                }
            }
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void execOtherLoginWayAction() {
        this.f2579d.mo2537f();
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void executeLogin() {
        this.f2579d.mo2536e();
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public View findViewById(int i2) {
        Activity activity = this.f2576a;
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        return this.f2576a.findViewById(i2);
    }

    public C2676d(Activity activity, AuthViewConfig authViewConfig, AuthPageConfig authPageConfig, InterfaceC2687c interfaceC2687c) {
        this.f2576a = activity;
        this.f2577b = authViewConfig;
        this.f2578c = authPageConfig;
        this.f2579d = interfaceC2687c;
    }
}
