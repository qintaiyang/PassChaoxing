package com.ndk.cxim.group;

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMGroup implements Serializable {
    private long groupObj;

    private native ArrayList<String> GetGroupAdminIdListJni(long obj);

    private native String GetGroupDescriptionJni(long obj);

    private native String GetGroupIdJni(long obj);

    private native ArrayList<String> GetGroupMemberIdListJni(long obj);

    private native int GetGroupOccupantsCountJni(long obj);

    private native String GetGroupOwnerJni(long obj);

    private native String GetGroupSubjectJni(long obj);

    public ArrayList<String> getGroupAdminIdList() {
        return GetGroupAdminIdListJni(this.groupObj);
    }

    public String getGroupDescription() {
        return GetGroupDescriptionJni(this.groupObj);
    }

    public String getGroupId() {
        return GetGroupIdJni(this.groupObj);
    }

    public ArrayList<String> getGroupMemberIdList() {
        return GetGroupMemberIdListJni(this.groupObj);
    }

    public int getGroupOccupantsCount() {
        return GetGroupOccupantsCountJni(this.groupObj);
    }

    public String getGroupOwner() {
        return GetGroupOwnerJni(this.groupObj);
    }

    public String getGroupSubject() {
        return GetGroupSubjectJni(this.groupObj);
    }
}
