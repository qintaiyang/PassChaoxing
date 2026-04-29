package cn.com.chinatelecom.account.sdk.p073b;

import android.app.Activity;
import android.view.View;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.inter.UiHandler;
import cn.com.chinatelecom.account.sdk.p074ui.InterfaceC3283c;

/* renamed from: cn.com.chinatelecom.account.sdk.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C3272d implements UiHandler {

    /* renamed from: a */
    private Activity f4519a;

    /* renamed from: b */
    private AuthViewConfig f4520b;

    /* renamed from: c */
    private AuthPageConfig f4521c;

    /* renamed from: d */
    private InterfaceC3283c f4522d;

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void closeActivity() {
        this.f4522d.mo6111c();
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void continueExecution() {
        if (this.f4520b.f4340aA == this.f4521c.m5887e()) {
            this.f4522d.mo6132e();
        } else if (this.f4520b.f4340aA == this.f4521c.m5890h()) {
            this.f4522d.mo6133f();
        } else if (this.f4520b.f4340aA == this.f4521c.m5884b()) {
            this.f4522d.mo6111c();
        }
        if (this.f4520b.f4342aC != null) {
            for (int i11 = 0; i11 < this.f4520b.f4342aC.size(); i11++) {
                if (this.f4520b.f4342aC.get(i11).intValue() == this.f4521c.m5887e()) {
                    this.f4522d.mo6132e();
                } else if (this.f4520b.f4342aC.get(i11).intValue() == this.f4521c.m5890h()) {
                    this.f4522d.mo6133f();
                } else if (this.f4520b.f4342aC.get(i11).intValue() == this.f4521c.m5884b()) {
                    this.f4522d.mo6111c();
                }
            }
        }
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void execOtherLoginWayAction() {
        this.f4522d.mo6133f();
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public void executeLogin() {
        this.f4522d.mo6132e();
    }

    @Override // cn.com.chinatelecom.account.sdk.inter.UiHandler
    public View findViewById(int i11) {
        Activity activity = this.f4519a;
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        return this.f4519a.findViewById(i11);
    }

    public C3272d(Activity activity, AuthViewConfig authViewConfig, AuthPageConfig authPageConfig, InterfaceC3283c interfaceC3283c) {
        this.f4519a = activity;
        this.f4520b = authViewConfig;
        this.f4521c = authPageConfig;
        this.f4522d = interfaceC3283c;
    }
}
