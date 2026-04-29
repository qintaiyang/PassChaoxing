package com.chaoxing.mobile.chat.p217ui.search;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum ChatSearchModelActionType {
    CHAT_SEARCH_MODEL_TYPE_CHAT(0),
    CHAT_SEARCH_MODEL_TYPE_GROUP_CHAT(1),
    CHAT_SEARCH_MODEL_TYPE_USER(2),
    CHAT_SEARCH_MODEL_TYPE_RECORD_CHAT(3),
    CHAT_SEARCH_MODEL_TYPE_RECORD_GROUP_CHAT(4),
    CHAT_SEARCH_MODEL_TYPE_RECORD_CHAT_MULTIPLE(5),
    CHAT_SEARCH_MODEL_TYPE_RECORD_GROUP_CHAT_MULTIPLE(6);

    private int type;

    public int getType() {
        return this.type;
    }

    ChatSearchModelActionType(int type) {
        this.type = type;
    }
}
