package com.chaoxing.video.database;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SSVideoCategoryBean implements Serializable {
    private String strCateId;
    private String strCateName;

    public String getStrCateId() {
        return this.strCateId;
    }

    public String getStrCateName() {
        return this.strCateName;
    }

    public void setStrCateId(String strCateId) {
        this.strCateId = strCateId;
    }

    public void setStrCateName(String strCateName) {
        this.strCateName = strCateName;
    }
}
