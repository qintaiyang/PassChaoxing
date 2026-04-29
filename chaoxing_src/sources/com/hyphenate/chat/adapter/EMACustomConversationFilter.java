package com.hyphenate.chat.adapter;

import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMCustomConversationFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMACustomConversationFilter {
    private EMCustomConversationFilter owner;

    public boolean filter(EMAConversation eMAConversation) {
        EMCustomConversationFilter eMCustomConversationFilter = this.owner;
        if (eMCustomConversationFilter != null) {
            return eMCustomConversationFilter.filter(new EMConversation(eMAConversation));
        }
        return true;
    }

    public EMACustomConversationFilter(EMCustomConversationFilter eMCustomConversationFilter) {
        this.owner = eMCustomConversationFilter;
    }
}
