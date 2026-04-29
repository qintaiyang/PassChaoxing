package com.hyphenate.chat;

import com.hyphenate.chat.adapter.EMADeviceInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMDeviceInfo extends EMBase<EMADeviceInfo> {
    EMADeviceInfo emaObject;

    public String getDeviceName() {
        return this.emaObject.getDeviceName();
    }

    public String getDeviceUUID() {
        return this.emaObject.getDeviceUUID();
    }

    public String getResource() {
        return this.emaObject.getResource();
    }

    public EMDeviceInfo(EMADeviceInfo eMADeviceInfo) {
        this.emaObject = eMADeviceInfo;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }
}
