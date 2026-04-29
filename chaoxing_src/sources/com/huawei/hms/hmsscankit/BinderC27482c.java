package com.huawei.hms.hmsscankit;

import android.os.RemoteException;
import android.util.Log;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hmsscankit.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class BinderC27482c extends IOnErrorCallback.Stub {

    /* renamed from: a */
    private final OnErrorCallback f103427a;

    @Override // com.huawei.hms.hmsscankit.api.IOnErrorCallback
    public void onError(int i11) throws RemoteException {
        if (this.f103427a != null) {
            Log.i("OnErrorCallbackDelegate", "onError: ErrorCode：" + i11);
            this.f103427a.onError(i11);
        }
    }

    public BinderC27482c(OnErrorCallback onErrorCallback) {
        this.f103427a = onErrorCallback;
    }
}
