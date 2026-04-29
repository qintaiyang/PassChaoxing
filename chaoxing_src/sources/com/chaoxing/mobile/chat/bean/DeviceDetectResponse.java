package com.chaoxing.mobile.chat.bean;

import java.io.Serializable;
import java.util.List;
import p1101xw.InterfaceC41491c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DeviceDetectResponse implements Serializable {

    @InterfaceC41491c("code")
    public int code;

    @InterfaceC41491c("data")
    public List<DeviceInfo> data;

    @InterfaceC41491c("message")
    public String message;

    @InterfaceC41491c("status")
    public boolean status;

    public boolean isSuccess() {
        return this.status && this.code == 200;
    }
}
