package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hmsscankit.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class BinderC27483d extends IOnLightCallback.Stub {

    /* renamed from: a */
    private final OnLightVisibleCallBack f103428a;

    @Override // com.huawei.hms.hmsscankit.api.IOnLightCallback
    public void onVisibleChanged(boolean z11) throws RemoteException {
        this.f103428a.onVisibleChanged(z11);
    }

    public BinderC27483d(OnLightVisibleCallBack onLightVisibleCallBack) {
        this.f103428a = onLightVisibleCallBack;
    }
}
