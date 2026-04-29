package com.chaoxing.mobile.study.account;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.account.StudyCertificationActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.securitylib.napi.CxDevice;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24064d0;
import mm.C37784b;
import p1156zg.C41932a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.account.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22104j extends C24064d0 {
    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: d */
    public boolean mo88059d() {
        return false;
    }

    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: f */
    public boolean mo88061f() {
        return false;
    }

    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: j */
    public void mo88063j(String title, String url) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUrl(url);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this.f90639a, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n == null || activityM30980n.isFinishing()) {
            intent.addFlags(268435456);
            this.f90639a.startActivity(intent);
        } else {
            activityM30980n.startActivity(intent);
            int i11 = C6447R.anim.cx_empty;
            activityM30980n.overridePendingTransition(i11, i11);
        }
    }

    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: k */
    public Class mo88064k() {
        return StudyCertificationActivity.class;
    }

    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: m */
    public Intent mo88065m() {
        return new Intent(this.f90639a, (Class<?>) LoginActivity.class);
    }

    public C22104j(Application application) {
        super(application);
    }

    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: b */
    public String mo88057b() {
        return C37784b.m155438d();
    }

    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: c */
    public void mo88058c() {
        Intent intentMo88065m = mo88065m();
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null) {
            activityM30980n.startActivity(intentMo88065m);
        } else {
            intentMo88065m.addFlags(268435456);
            this.f90639a.startActivity(intentMo88065m);
        }
    }

    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: e */
    public boolean mo88060e(String message, boolean prompt) {
        C6335d.m22919d().mo22952m("onCertificationFailure: " + message);
        C6518a.m23606k(this.f90639a, message).m23623s();
        AccountManager.m97946E().m98044x0();
        return true;
    }

    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: g */
    public boolean mo88062g(String message, boolean prompt) {
        C6335d.m22919d().mo22952m("onCertificationError: " + message);
        if (prompt) {
            C6518a.m23606k(this.f90639a, message).m23623s();
        }
        C41932a.m169674g();
        return true;
    }

    @Override // com.chaoxing.study.account.C24064d0, com.chaoxing.study.account.InterfaceC24059b
    public String getDeviceInfo() {
        return CxDevice.m97944a(this.f90639a, C37784b.m155438d());
    }
}
