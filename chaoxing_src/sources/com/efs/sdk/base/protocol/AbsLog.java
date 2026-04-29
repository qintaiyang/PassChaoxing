package com.efs.sdk.base.protocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbsLog implements ILogProtocol {

    /* renamed from: cp */
    private String f97284cp = "none";

    /* renamed from: de */
    private byte f97285de = 1;
    private String logType;

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public String getLogType() {
        return this.logType;
    }

    public boolean isCp() {
        return !this.f97284cp.equals("none");
    }

    public boolean isDe() {
        return this.f97285de != 1;
    }

    public void setCp(String str) {
        this.f97284cp = str;
    }

    public void setDe(byte b11) {
        this.f97285de = b11;
    }

    public AbsLog(String str) {
        this.logType = str;
    }
}
