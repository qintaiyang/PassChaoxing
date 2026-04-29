package com.chaoxing.mobile.group;

import android.util.SparseIntArray;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AtToInfo implements Serializable {
    private String name;
    private String puid;
    private transient SparseIntArray startAndEndPosition;
    private String uid;

    public String getDisplayName() {
        return "@" + this.name + " ";
    }

    public String[] getDisplayNames() {
        return new String[]{"@" + this.name, "@" + this.name + " ", "@" + this.name + ",", "@" + this.name + "，"};
    }

    public String getName() {
        return this.name;
    }

    public String getPuid() {
        return this.puid;
    }

    public SparseIntArray getStartAndEndPosition() {
        return this.startAndEndPosition;
    }

    public String getUid() {
        return this.uid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setStartAndEndPosition(SparseIntArray startAndEndPosition) {
        this.startAndEndPosition = startAndEndPosition;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public AtToInfo(String uid, String name, String puid) {
        this.uid = uid;
        this.name = name;
        this.puid = puid;
    }
}
