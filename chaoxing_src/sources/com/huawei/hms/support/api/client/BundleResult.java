package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BundleResult {

    /* renamed from: a */
    private int f105018a;

    /* renamed from: b */
    private Bundle f105019b;

    public int getResultCode() {
        return this.f105018a;
    }

    public Bundle getRspBody() {
        return this.f105019b;
    }

    public void setResultCode(int i11) {
        this.f105018a = i11;
    }

    public void setRspBody(Bundle bundle) {
        this.f105019b = bundle;
    }

    public BundleResult(int i11, Bundle bundle) {
        this.f105018a = i11;
        this.f105019b = bundle;
    }
}
