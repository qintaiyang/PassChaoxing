package com.chaoxing.study.account;

import android.content.Context;
import ge.InterfaceC33345h;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24058a0 implements InterfaceC33345h<RequestCodeResult> {

    /* renamed from: a */
    public Context f90631a;

    /* renamed from: b */
    public C24114z f90632b;

    @Override // ge.InterfaceC33345h
    public void onFailure(Throwable th2) {
        this.f90632b.onError(C41628a.m168537a(th2));
    }

    public C24058a0(Context context, C24114z c24114z) {
        this.f90631a = context.getApplicationContext();
        this.f90632b = c24114z;
    }

    @Override // ge.InterfaceC33345h
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onResponse(RequestCodeResult requestCodeResult) {
        if (requestCodeResult.isStatus()) {
            this.f90632b.onSuccess(requestCodeResult.getMes());
        } else {
            this.f90632b.onError(requestCodeResult.getMes());
        }
    }
}
