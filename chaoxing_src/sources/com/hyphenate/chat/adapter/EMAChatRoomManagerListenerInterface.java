package com.hyphenate.chat.adapter;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface EMAChatRoomManagerListenerInterface {
    void onAddAdmin(EMAChatRoom eMAChatRoom, String str);

    void onAddMuteList(EMAChatRoom eMAChatRoom, List<String> list, long j11);

    void onAllMemberMuteStateChanged(EMAChatRoom eMAChatRoom, boolean z11);

    void onAnnouncementChanged(EMAChatRoom eMAChatRoom, String str);

    void onAttributesRemoved(String str, String str2, String str3);

    void onAttributesUpdate(String str, String str2, String str3);

    void onLeaveChatRoom(EMAChatRoom eMAChatRoom, int i11);

    void onMemberJoinedChatRoom(EMAChatRoom eMAChatRoom, String str, String str2);

    void onMemberLeftChatRoom(EMAChatRoom eMAChatRoom, String str);

    void onOwnerChanged(EMAChatRoom eMAChatRoom, String str, String str2);

    void onRemoveAdmin(EMAChatRoom eMAChatRoom, String str);

    void onRemoveMutes(EMAChatRoom eMAChatRoom, List<String> list);

    void onUpdateSpecificationFromChatroom(EMAChatRoom eMAChatRoom);

    void onWhiteListAdded(EMAChatRoom eMAChatRoom, List<String> list);

    void onWhiteListRemoved(EMAChatRoom eMAChatRoom, List<String> list);
}
