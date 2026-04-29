package com.chaoxing.mobile.chat.p217ui.search;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public enum ClientSearchType {
    CLIENT_SEARCH_TYPE_CONTACT_SINGLE_CHAT(0),
    CLIENT_SEARCH_TYPE_GROUP_CHAT(1),
    CLIENT_SEARCH_TYPE_MESSAGE_RECORD(2),
    CLIENT_SEARCH_TYPE_NOTICE(3),
    CLIENT_SEARCH_TYPE_NOTE(4);

    private int type;

    public int getType() {
        return this.type;
    }

    ClientSearchType(int type) {
        this.type = type;
    }
}
