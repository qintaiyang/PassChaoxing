package com.hyphenate.chat.adapter;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface EMAGroupManagerListenerInterface {
    void onAddAdminFromGroup(EMAGroup eMAGroup, String str);

    void onAddMutesFromGroup(EMAGroup eMAGroup, List<String> list, long j11);

    void onAllMemberMuteStateChanged(EMAGroup eMAGroup, boolean z11);

    void onAnnouncementChanged(EMAGroup eMAGroup, String str);

    void onAssignOwnerFromGroup(EMAGroup eMAGroup, String str, String str2);

    void onAutoAcceptInvitationFromGroup(EMAGroup eMAGroup, String str, String str2);

    void onDeleteShareFileFromGroup(EMAGroup eMAGroup, String str);

    void onGroupMemberAttributeChanged(String str, String str2, Map<String, String> map, String str3);

    void onLeaveGroup(EMAGroup eMAGroup, int i11);

    void onMemberExited(EMAGroup eMAGroup, String str);

    void onMemberJoined(EMAGroup eMAGroup, String str);

    void onReceiveAcceptionFromGroup(EMAGroup eMAGroup);

    void onReceiveInviteAcceptionFromGroup(EMAGroup eMAGroup, String str);

    void onReceiveInviteDeclineFromGroup(EMAGroup eMAGroup, String str, String str2);

    void onReceiveInviteFromGroup(String str, String str2, String str3, String str4);

    void onReceiveJoinGroupApplication(EMAGroup eMAGroup, String str, String str2);

    void onReceiveRejectionFromGroup(String str, String str2, String str3, String str4);

    void onRemoveAdminFromGroup(EMAGroup eMAGroup, String str);

    void onRemoveMutesFromGroup(EMAGroup eMAGroup, List<String> list);

    void onStateChangedFromGroup(EMAGroup eMAGroup, boolean z11);

    void onUpdateMyGroupList(List<EMAGroup> list);

    void onUpdateSpecificationFromGroup(EMAGroup eMAGroup);

    void onUploadShareFileFromGroup(EMAGroup eMAGroup, EMAMucShareFile eMAMucShareFile);

    void onWhiteListAdded(EMAGroup eMAGroup, List<String> list);

    void onWhiteListRemoved(EMAGroup eMAGroup, List<String> list);
}
