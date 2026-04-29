package com.hyphenate;

import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMucSharedFile;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface EMGroupChangeListener {
    void onAdminAdded(String str, String str2);

    void onAdminRemoved(String str, String str2);

    void onAllMemberMuteStateChanged(String str, boolean z11);

    void onAnnouncementChanged(String str, String str2);

    void onAutoAcceptInvitationFromGroup(String str, String str2, String str3);

    void onGroupDestroyed(String str, String str2);

    void onGroupMemberAttributeChanged(String str, String str2, Map<String, String> map, String str3);

    void onInvitationAccepted(String str, String str2, String str3);

    void onInvitationDeclined(String str, String str2, String str3);

    void onInvitationReceived(String str, String str2, String str3, String str4);

    void onMemberExited(String str, String str2);

    void onMemberJoined(String str, String str2);

    void onMuteListAdded(String str, List<String> list, long j11);

    void onMuteListRemoved(String str, List<String> list);

    void onOwnerChanged(String str, String str2, String str3);

    void onRequestToJoinAccepted(String str, String str2, String str3);

    void onRequestToJoinDeclined(String str, String str2, String str3, String str4);

    void onRequestToJoinDeclined(String str, String str2, String str3, String str4, String str5);

    void onRequestToJoinReceived(String str, String str2, String str3, String str4);

    void onSharedFileAdded(String str, EMMucSharedFile eMMucSharedFile);

    void onSharedFileDeleted(String str, String str2);

    void onSpecificationChanged(EMGroup eMGroup);

    void onStateChanged(EMGroup eMGroup, boolean z11);

    void onUserRemoved(String str, String str2);

    void onWhiteListAdded(String str, List<String> list);

    void onWhiteListRemoved(String str, List<String> list);
}
