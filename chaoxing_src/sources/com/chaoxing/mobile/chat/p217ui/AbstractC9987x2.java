package com.chaoxing.mobile.chat.p217ui;

import com.hyphenate.EMGroupChangeListener;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMucSharedFile;
import java.util.List;
import java.util.Map;
import p638hy.C33719d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.x2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC9987x2 implements EMGroupChangeListener {
    @Override // com.hyphenate.EMGroupChangeListener
    public void onRequestToJoinDeclined(String groupId, String groupName, String decliner, String reason) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public /* synthetic */ void onRequestToJoinDeclined(String str, String str2, String str3, String str4, String str5) {
        C33719d.m136570b(this, str, str2, str3, str4, str5);
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public /* synthetic */ void onGroupMemberAttributeChanged(String str, String str2, Map map, String str3) {
        C33719d.m136569a(this, str, str2, map, str3);
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public /* synthetic */ void onSpecificationChanged(EMGroup eMGroup) {
        C33719d.m136571c(this, eMGroup);
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public /* synthetic */ void onStateChanged(EMGroup eMGroup, boolean z11) {
        C33719d.m136572d(this, eMGroup, z11);
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onAdminAdded(String groupId, String administrator) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onAdminRemoved(String groupId, String administrator) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onAllMemberMuteStateChanged(String groupId, boolean isMuted) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onAnnouncementChanged(final String groupId, final String announcement) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onMemberExited(final String groupId, final String member) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onMemberJoined(final String groupId, final String member) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onMuteListRemoved(String groupId, final List<String> mutes) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onSharedFileAdded(final String groupId, final EMMucSharedFile shareFile) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onSharedFileDeleted(final String groupId, final String fileId) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onWhiteListAdded(String groupId, List<String> whitelist) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onWhiteListRemoved(String groupId, List<String> whitelist) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onAutoAcceptInvitationFromGroup(String groupId, String inviter, String inviteMessage) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onInvitationAccepted(String groupId, String inviter, String reason) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onInvitationDeclined(String groupId, String invitee, String reason) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onMuteListAdded(String groupId, final List<String> mutes, final long muteExpire) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onOwnerChanged(String groupId, String newOwner, String oldOwner) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onRequestToJoinAccepted(String groupId, String groupName, String accepter) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onInvitationReceived(String groupId, String groupName, String inviter, String reason) {
    }

    @Override // com.hyphenate.EMGroupChangeListener
    public void onRequestToJoinReceived(String groupId, String groupName, String applyer, String reason) {
    }
}
