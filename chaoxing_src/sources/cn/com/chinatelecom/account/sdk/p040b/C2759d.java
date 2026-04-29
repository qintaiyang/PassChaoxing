package cn.com.chinatelecom.account.sdk.p040b;

import android.app.Activity;
import android.view.View;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.inter.UiHandler;
import cn.com.chinatelecom.account.sdk.p041ui.InterfaceC2770c;

/* renamed from: cn.com.chinatelecom.account.sdk.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2759d implements UiHandler {

    /* renamed from: a */
    private Activity f2818a;

    /* renamed from: b */
    private AuthViewConfig f2819b;

    /* renamed from: c */
    private AuthPageConfig f2820c;

    /* renamed from: d */
    private InterfaceC2770c f2821d;

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void closeActivity() {
        this.f2821d.mo2820c();
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void continueExecution() {
        if (this.f2819b.f2639aA == this.f2820c.m2596e()) {
            this.f2821d.mo2841e();
        } else if (this.f2819b.f2639aA == this.f2820c.m2599h()) {
            this.f2821d.mo2842f();
        } else if (this.f2819b.f2639aA == this.f2820c.m2593b()) {
            this.f2821d.mo2820c();
        }
        if (this.f2819b.f2641aC != null) {
            for (int i9 = 0; i9 < this.f2819b.f2641aC.size(); i9++) {
                if (this.f2819b.f2641aC.get(i9).intValue() == this.f2820c.m2596e()) {
                    this.f2821d.mo2841e();
                } else if (this.f2819b.f2641aC.get(i9).intValue() == this.f2820c.m2599h()) {
                    this.f2821d.mo2842f();
                } else if (this.f2819b.f2641aC.get(i9).intValue() == this.f2820c.m2593b()) {
                    this.f2821d.mo2820c();
                }
            }
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void execOtherLoginWayAction() {
        this.f2821d.mo2842f();
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void executeLogin() {
        this.f2821d.mo2841e();
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public View findViewById(int i9) {
        Activity activity = this.f2818a;
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        return this.f2818a.findViewById(i9);
    }

    public C2759d(Activity activity, AuthViewConfig authViewConfig, AuthPageConfig authPageConfig, InterfaceC2770c interfaceC2770c) {
        this.f2818a = activity;
        this.f2819b = authViewConfig;
        this.f2820c = authPageConfig;
        this.f2821d = interfaceC2770c;
    }
}
