package com.chaoxing.document;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Classify implements Serializable {
    public static final int TYPE_CUSTOM = 0;
    public static final int TYPE_DEFAULT = 1;
    private static final long serialVersionUID = -272515768853287885L;
    private String fatherID;
    public String name;
    private String subcategory;
    public String uuid;
    public int isDefault = 0;
    private boolean isChanged = false;

    public Classify() {
    }

    public void setDefault(boolean isdefault) {
        this.isDefault = !isdefault ? 0 : 1;
    }

    public String detailInfo() {
        return "Classify:[uuid:" + this.uuid + ", name:" + this.name + ", isDefault:" + this.isDefault + ", fatherID:" + this.fatherID + ", subcategory:" + this.subcategory + ", isChanged:" + this.isChanged + "]";
    }

    public boolean getChanged() {
        return this.isChanged;
    }

    public boolean getDefault() {
        return this.isDefault == 1;
    }

    public String getFatherID() {
        return this.fatherID;
    }

    public String getName() {
        return this.name;
    }

    public String getSubcategory() {
        return this.subcategory;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setChanged(boolean change) {
        this.isChanged = change;
    }

    public void setFatherID(String fatherID) {
        this.fatherID = fatherID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSubcategory(String subcategory) {
        this.subcategory = subcategory;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String toString() {
        return this.name;
    }

    public Classify(String uuid, String name) {
        this.uuid = uuid;
        this.name = name;
    }
}
