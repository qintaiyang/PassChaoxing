package com.hyphenate.chat;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMGroupInfo implements Serializable {
    private static final long serialVersionUID = -2004486389398310700L;
    private String groupId;
    private String groupName;

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public String toString() {
        return this.groupName;
    }

    public EMGroupInfo(String str, String str2) {
        this.groupId = str;
        this.groupName = str2;
    }
}
