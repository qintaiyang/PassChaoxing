package com.ndk.cxim.group;

import com.ndk.cxim.CXIMClient;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CXIMGroupManager implements Serializable {
    private long groupManagerObj;

    private native long CreateGroupManagerObj(CXIMClient client);

    private native boolean addUsersToGroupJni(long obj, String groupId, String[] members);

    private native boolean changeGroupDescJni(long obj, String groupId, String newDesc);

    private native boolean changeGroupSubjectJni(long obj, String groupId, String newSubject);

    private native String createGroupJni(long obj, String groupName, String groupDesc, String[] members, CXIMGroupSetting setting);

    private native boolean exitAndDeleteGroupJni(long obj, String groupId);

    private native boolean exitFromGroupJni(long obj, String groupId);

    private native CXIMGroup getGroupByGroupIdJni(long obj, String groupId);

    private native boolean refreshGroupsFromServerJni(long obj, String[] groups);

    private native boolean removeUsersFromGroupJni(long obj, String groupId, String[] members);

    public boolean addUsersToGroup(String groupId, String[] members) {
        return true;
    }

    public boolean changeGroupDesc(String groupId, String newDesc) {
        return true;
    }

    public boolean changeGroupSubject(String groupId, String newSubject) {
        return true;
    }

    public boolean exitAndDeleteGroup(String groupId) {
        return true;
    }

    public boolean exitFromGroup(String groupId) {
        return true;
    }

    public boolean ignoreGroupPushNotification(String groupId, boolean isIgnore) {
        return false;
    }

    public boolean refreshGroupsFromServer(String[] groups) {
        return true;
    }

    public boolean removeUsersFromGroup(String groupId, String[] members) {
        return true;
    }

    public String createGroup(String groupName, String groupDesc, String[] members, CXIMGroupSetting setting) {
        String strCreateGroupJni = createGroupJni(this.groupManagerObj, groupName, groupDesc, members, setting);
        return strCreateGroupJni == null ? "" : strCreateGroupJni;
    }

    public CXIMGroup getGroupByGroupId(String groupId) {
        return getGroupByGroupIdJni(this.groupManagerObj, groupId);
    }

    public CXIMGroupManager(CXIMClient client) {
        this.groupManagerObj = CreateGroupManagerObj(client);
    }
}
