package com.hyphenate;

import com.hyphenate.chat.EMChatRoom;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface EMChatRoomChangeListener {
    public static final int BE_KICKED = 0;
    public static final int BE_KICKED_FOR_OFFLINE = 2;

    void onAdminAdded(String str, String str2);

    void onAdminRemoved(String str, String str2);

    void onAllMemberMuteStateChanged(String str, boolean z11);

    void onAnnouncementChanged(String str, String str2);

    void onAttributesRemoved(String str, List<String> list, String str2);

    void onAttributesUpdate(String str, Map<String, String> map, String str2);

    void onChatRoomDestroyed(String str, String str2);

    void onMemberExited(String str, String str2, String str3);

    @Deprecated
    void onMemberJoined(String str, String str2);

    void onMemberJoined(String str, String str2, String str3);

    void onMuteListAdded(String str, List<String> list, long j11);

    void onMuteListRemoved(String str, List<String> list);

    void onOwnerChanged(String str, String str2, String str3);

    void onRemovedFromChatRoom(int i11, String str, String str2, String str3);

    void onSpecificationChanged(EMChatRoom eMChatRoom);

    void onWhiteListAdded(String str, List<String> list);

    void onWhiteListRemoved(String str, List<String> list);
}
