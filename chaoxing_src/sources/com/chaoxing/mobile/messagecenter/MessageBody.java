package com.chaoxing.mobile.messagecenter;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MessageBody implements Serializable {
    private static final long serialVersionUID = 1;
    private String body;
    private int cateId;
    private String msgId;
    private int typeId;

    public String getBody() {
        return this.body;
    }

    public int getCateId() {
        return this.cateId;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public int getTypeId() {
        return this.typeId;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void setCateId(int cateId) {
        this.cateId = cateId;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public void setTypeId(int typeId) {
        this.typeId = typeId;
    }

    public String toString() {
        return "MessageBody [cateId=" + this.cateId + ", msgId=" + this.msgId + ", typeId=" + this.typeId + ", body=" + this.body + "]";
    }
}
