package com.chaoxing.mobile.chat.p217ui;

import com.hyphenate.EMChatRoomChangeListener;
import com.hyphenate.chat.EMChatRoom;
import java.util.List;
import java.util.Map;
import p638hy.C33717b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.w2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC9982w2 implements EMChatRoomChangeListener {
    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onMemberJoined(final String roomId, final String participant) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public /* synthetic */ void onMemberJoined(String str, String str2, String str3) {
        C33717b.m136560d(this, str, str2, str3);
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public /* synthetic */ void onAttributesRemoved(String str, List list, String str2) {
        C33717b.m136557a(this, str, list, str2);
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public /* synthetic */ void onAttributesUpdate(String str, Map map, String str2) {
        C33717b.m136558b(this, str, map, str2);
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public /* synthetic */ void onSpecificationChanged(EMChatRoom eMChatRoom) {
        C33717b.m136561e(this, eMChatRoom);
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onAdminAdded(final String chatRoomId, final String admin) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onAdminRemoved(final String chatRoomId, final String admin) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onAllMemberMuteStateChanged(String chatRoomId, boolean isMuted) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onAnnouncementChanged(final String chatroomId, final String announcement) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onChatRoomDestroyed(final String roomId, final String roomName) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onMuteListRemoved(final String chatRoomId, final List<String> mutes) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onWhiteListAdded(String chatRoomId, List<String> whitelist) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onWhiteListRemoved(String chatRoomId, List<String> whitelist) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onMemberExited(final String roomId, final String roomName, final String participant) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onMuteListAdded(final String chatRoomId, final List<String> mutes, final long expireTime) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onOwnerChanged(final String chatRoomId, final String newOwner, final String oldOwner) {
    }

    @Override // com.hyphenate.EMChatRoomChangeListener
    public void onRemovedFromChatRoom(final int reason, final String roomId, final String roomName, final String participant) {
    }
}
