package com.hyphenate.chat.adapter;

import com.hyphenate.EMCallBack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMACallback extends EMABase {
    private EMCallBack owner;

    public native void nativeFinalize();

    public native void nativeInit();

    public void onError(int i11, String str) {
        EMCallBack eMCallBack = this.owner;
        if (eMCallBack != null) {
            eMCallBack.onError(i11, str);
            this.owner = null;
        }
    }

    public void onProgress(int i11, String str) {
        EMCallBack eMCallBack = this.owner;
        if (eMCallBack != null) {
            eMCallBack.onProgress(i11, str);
        }
    }

    public void onSuccess() {
        EMCallBack eMCallBack = this.owner;
        if (eMCallBack != null) {
            eMCallBack.onSuccess();
            this.owner = null;
        }
    }

    public void setOwner(EMCallBack eMCallBack) {
        this.owner = eMCallBack;
    }

    public EMACallback(EMCallBack eMCallBack) {
        this.owner = eMCallBack;
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }
}
