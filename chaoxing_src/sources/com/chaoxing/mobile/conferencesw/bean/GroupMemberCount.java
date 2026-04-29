package com.chaoxing.mobile.conferencesw.bean;

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMemberCount implements Serializable {
    public String channelCode;
    public int memberCount;
    public ArrayList<String> puids;

    public String toString() {
        return "GroupMemberCount{memberCount=" + this.memberCount + ", channelCode='" + this.channelCode + "'}";
    }
}
