package com.chaoxing.mobile.group;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupCate implements Serializable {
    private String cateName;
    private int ispublic;
    private String logoPath;

    public String getCateName() {
        return this.cateName;
    }

    public int getIspublic() {
        return this.ispublic;
    }

    public String getLogoPath() {
        return this.logoPath;
    }

    public void setCateName(String cateName) {
        this.cateName = cateName;
    }

    public void setIspublic(int ispublic) {
        this.ispublic = ispublic;
    }

    public void setLogoPath(String logoPath) {
        this.logoPath = logoPath;
    }
}
