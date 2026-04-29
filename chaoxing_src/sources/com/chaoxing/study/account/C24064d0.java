package com.chaoxing.study.account;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.study.account.sample.SampleLoginActivity;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24064d0 implements InterfaceC24059b {

    /* renamed from: a */
    public Application f90639a;

    @Override // com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: d */
    public boolean mo88059d() {
        return false;
    }

    @Override // com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: f */
    public boolean mo88061f() {
        return false;
    }

    @Override // com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: g */
    public boolean mo88062g(String str, boolean z11) {
        return false;
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b
    public String getDeviceInfo() {
        return null;
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: k */
    public Class mo88064k() {
        return null;
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: b */
    public String mo88057b() {
        return "";
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: m */
    public Intent mo88065m() {
        Intent intent = new Intent(this.f90639a, (Class<?>) SampleLoginActivity.class);
        intent.addFlags(268435456);
        return intent;
    }

    public C24064d0(Application application) {
        this.f90639a = application;
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b, com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: a */
    public void mo98067a(String str) {
        C6518a.m23606k(C8104e.m30969l().m30979m(), str).m23623s();
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: c */
    public void mo88058c() {
        Intent intentMo88065m = mo88065m();
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && !activityM30980n.isFinishing()) {
            activityM30980n.startActivity(intentMo88065m);
            activityM30980n.overridePendingTransition(0, 0);
        } else {
            intentMo88065m.addFlags(268435456);
            this.f90639a.startActivity(intentMo88065m);
        }
    }

    @Override // com.chaoxing.study.account.InterfaceC24075l
    /* renamed from: e */
    public boolean mo88060e(String str, boolean z11) {
        AccountManager.m97946E().m98044x0();
        return true;
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: h */
    public void mo98068h(String str, int i11) {
        if (C33960f.m137137m(str)) {
            Class<SimpleCertificationActivity> clsMo88064k = mo88064k();
            if (clsMo88064k == null) {
                clsMo88064k = SimpleCertificationActivity.class;
            }
            Intent intent = new Intent(this.f90639a, clsMo88064k);
            intent.putExtra(SimpleCertificationActivity.f90627a, str);
            intent.putExtra(SimpleCertificationActivity.f90628b, i11);
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (activityM30980n != null && !activityM30980n.isFinishing()) {
                activityM30980n.startActivity(intent);
                activityM30980n.overridePendingTransition(0, 0);
            } else {
                intent.addFlags(268435456);
                this.f90639a.startActivity(intent);
            }
        }
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: i */
    public void mo98069i(String str) {
        if (C33960f.m137137m(str)) {
            Class<SimpleCertificationActivity> clsMo88064k = mo88064k();
            if (clsMo88064k == null) {
                clsMo88064k = SimpleCertificationActivity.class;
            }
            Intent intent = new Intent(this.f90639a, clsMo88064k);
            intent.putExtra(SimpleCertificationActivity.f90627a, str);
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (activityM30980n != null && !activityM30980n.isFinishing()) {
                activityM30980n.startActivity(intent);
                activityM30980n.overridePendingTransition(0, 0);
            } else {
                intent.addFlags(268435456);
                this.f90639a.startActivity(intent);
            }
        }
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: l */
    public void mo98070l() {
        if (AccountManager.m97946E().m98012c0()) {
            mo88058c();
            return;
        }
        Class<SimpleCertificationActivity> clsMo88064k = mo88064k();
        if (clsMo88064k == null) {
            clsMo88064k = SimpleCertificationActivity.class;
        }
        Intent intent = new Intent(this.f90639a, clsMo88064k);
        Activity activityM30980n = C8104e.m30969l().m30980n();
        if (activityM30980n != null && !activityM30980n.isFinishing()) {
            activityM30980n.startActivity(intent);
            activityM30980n.overridePendingTransition(0, 0);
        } else {
            intent.addFlags(268435456);
            this.f90639a.startActivity(intent);
        }
    }

    @Override // com.chaoxing.study.account.InterfaceC24059b
    /* renamed from: j */
    public void mo88063j(String str, String str2) {
    }
}
