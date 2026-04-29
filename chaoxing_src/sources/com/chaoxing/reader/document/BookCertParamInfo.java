package com.chaoxing.reader.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookCertParamInfo {
    private int version = 1;
    private String userName = "";
    private int type = 0;
    private int unit = 0;

    public int getType() {
        return this.type;
    }

    public int getUnit() {
        return this.unit;
    }

    public String getUserName() {
        return this.userName;
    }

    public int getVersion() {
        return this.version;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUnit(int unit) {
        this.unit = unit;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setVersion(int version) {
        this.version = version;
    }
}
