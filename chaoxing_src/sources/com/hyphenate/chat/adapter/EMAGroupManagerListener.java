package com.hyphenate.chat.adapter;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMAGroupManagerListener extends EMABase implements EMAGroupManagerListenerInterface {
    public native void nativeFinalize();

    public native void nativeInit();

    public EMAGroupManagerListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void onReceiveAcceptionFromGroup(EMAGroup eMAGroup) {
    }

    public void onUpdateMyGroupList(List<EMAGroup> list) {
    }

    public void onUpdateSpecificationFromGroup(EMAGroup eMAGroup) {
    }

    public void onAddAdminFromGroup(EMAGroup eMAGroup, String str) {
    }

    public void onAllMemberMuteStateChanged(EMAGroup eMAGroup, boolean z11) {
    }

    public void onAnnouncementChanged(EMAGroup eMAGroup, String str) {
    }

    public void onDeleteShareFileFromGroup(EMAGroup eMAGroup, String str) {
    }

    public void onLeaveGroup(EMAGroup eMAGroup, int i11) {
    }

    public void onMemberExited(EMAGroup eMAGroup, String str) {
    }

    public void onMemberJoined(EMAGroup eMAGroup, String str) {
    }

    public void onReceiveInviteAcceptionFromGroup(EMAGroup eMAGroup, String str) {
    }

    public void onRemoveAdminFromGroup(EMAGroup eMAGroup, String str) {
    }

    public void onRemoveMutesFromGroup(EMAGroup eMAGroup, List<String> list) {
    }

    public void onStateChangedFromGroup(EMAGroup eMAGroup, boolean z11) {
    }

    public void onUploadShareFileFromGroup(EMAGroup eMAGroup, EMAMucShareFile eMAMucShareFile) {
    }

    public void onWhiteListAdded(EMAGroup eMAGroup, List<String> list) {
    }

    public void onWhiteListRemoved(EMAGroup eMAGroup, List<String> list) {
    }

    public void onAddMutesFromGroup(EMAGroup eMAGroup, List<String> list, long j11) {
    }

    public void onAssignOwnerFromGroup(EMAGroup eMAGroup, String str, String str2) {
    }

    public void onAutoAcceptInvitationFromGroup(EMAGroup eMAGroup, String str, String str2) {
    }

    public void onReceiveInviteDeclineFromGroup(EMAGroup eMAGroup, String str, String str2) {
    }

    public void onReceiveJoinGroupApplication(EMAGroup eMAGroup, String str, String str2) {
    }

    public void onGroupMemberAttributeChanged(String str, String str2, Map<String, String> map, String str3) {
    }

    public void onReceiveInviteFromGroup(String str, String str2, String str3, String str4) {
    }

    public void onReceiveRejectionFromGroup(String str, String str2, String str3, String str4) {
    }
}
