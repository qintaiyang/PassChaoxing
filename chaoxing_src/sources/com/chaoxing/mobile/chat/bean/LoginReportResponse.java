package com.chaoxing.mobile.chat.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LoginReportResponse implements Serializable {
    public int code;
    public DeviceInfo data;
    public String message;
    public boolean status;

    public boolean isSuccess() {
        return this.status && this.code == 200;
    }
}
