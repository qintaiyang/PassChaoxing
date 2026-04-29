package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class EMAChatRoomManagerListener extends EMABase implements EMAChatRoomManagerListenerInterface {
    public static final int BE_KICKED = 0;
    public static final int BE_KICKED_FOR_OFFLINE = 2;
    public static final int DESTROYED = 1;

    public native void nativeFinalize();

    public native void nativeInit();

    public EMAChatRoomManagerListener() {
        nativeInit();
    }

    public void finalize() throws Throwable {
        nativeFinalize();
        super.finalize();
    }

    public void onUpdateSpecificationFromChatroom(EMAChatRoom eMAChatRoom) {
    }

    public void onAddAdmin(EMAChatRoom eMAChatRoom, String str) {
    }

    public void onAllMemberMuteStateChanged(EMAChatRoom eMAChatRoom, boolean z11) {
    }

    public void onAnnouncementChanged(EMAChatRoom eMAChatRoom, String str) {
    }

    public void onLeaveChatRoom(EMAChatRoom eMAChatRoom, int i11) {
    }

    public void onMemberLeftChatRoom(EMAChatRoom eMAChatRoom, String str) {
    }

    public void onRemoveAdmin(EMAChatRoom eMAChatRoom, String str) {
    }

    public void onRemoveMutes(EMAChatRoom eMAChatRoom, List<String> list) {
    }

    public void onWhiteListAdded(EMAChatRoom eMAChatRoom, List<String> list) {
    }

    public void onWhiteListRemoved(EMAChatRoom eMAChatRoom, List<String> list) {
    }

    public void onAddMuteList(EMAChatRoom eMAChatRoom, List<String> list, long j11) {
    }

    public void onAttributesRemoved(String str, String str2, String str3) {
    }

    public void onAttributesUpdate(String str, String str2, String str3) {
    }

    public void onMemberJoinedChatRoom(EMAChatRoom eMAChatRoom, String str, String str2) {
    }

    public void onOwnerChanged(EMAChatRoom eMAChatRoom, String str, String str2) {
    }
}
