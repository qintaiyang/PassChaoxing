package com.chaoxing.mobile.note.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteSaveResult implements Serializable {
    boolean isSaveSuccess = true;
    String newCid = "";

    public String getNewCid() {
        return this.newCid;
    }

    public boolean isSaveSuccess() {
        return this.isSaveSuccess;
    }

    public void setNewCid(String newCid) {
        this.newCid = newCid;
    }

    public void setSaveSuccess(boolean saveSuccess) {
        this.isSaveSuccess = saveSuccess;
    }
}
