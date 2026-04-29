package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.scankit.p319p.C27718o4;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hmsscankit.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class BinderC27484e extends IOnResultCallback.Stub {

    /* renamed from: a */
    private final OnResultCallback f103429a;

    /* renamed from: b */
    private String f103430b;

    /* renamed from: c */
    private boolean f103431c;

    @Override // com.huawei.hms.hmsscankit.api.IOnResultCallback
    public void onResult(HmsScan[] hmsScanArr) throws RemoteException {
        HmsScan hmsScan;
        C27718o4.m111794d("OnResultCallbackDelegat", "result callback sdk continueScan" + this.f103431c);
        if (this.f103431c) {
            this.f103429a.onResult(hmsScanArr);
            return;
        }
        if (hmsScanArr == null || hmsScanArr.length <= 0 || (hmsScan = hmsScanArr[0]) == null || TextUtils.equals(this.f103430b, hmsScan.getOriginalValue())) {
            return;
        }
        this.f103430b = hmsScanArr[0].getOriginalValue();
        C27718o4.m111794d("OnResultCallbackDelegat", "result callback sdk continueScan" + this.f103431c);
        this.f103429a.onResult(hmsScanArr);
    }

    public BinderC27484e(OnResultCallback onResultCallback, boolean z11) {
        this.f103429a = onResultCallback;
        this.f103431c = z11;
    }
}
