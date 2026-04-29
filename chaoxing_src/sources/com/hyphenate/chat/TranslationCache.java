package com.hyphenate.chat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class TranslationCache extends LRUCache<String, EMTranslationResult> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private HashMap<String, List<String>> mConversationMap;

    @Override // com.hyphenate.chat.LRUCache
    public void put(String str, EMTranslationResult eMTranslationResult) {
        super.put((TranslationCache) str, (String) eMTranslationResult);
        if (this.mConversationMap.get(eMTranslationResult.conversationId()) == null) {
            this.mConversationMap.put(eMTranslationResult.conversationId(), new ArrayList());
        }
        this.mConversationMap.get(eMTranslationResult.conversationId()).add(str);
    }

    @Override // com.hyphenate.chat.LRUCache
    public void remove(String str) {
        List<String> list = this.mConversationMap.get(get(str).conversationId());
        if (list != null) {
            list.remove(str);
        }
        super.remove((TranslationCache) str);
    }

    public void removeByConversationId(String str) {
        List<String> list = this.mConversationMap.get(str);
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                super.remove((TranslationCache) it.next());
            }
        }
    }

    public TranslationCache(int i11) {
        super(i11);
        this.mConversationMap = new HashMap<>();
    }

    @Override // com.hyphenate.chat.LRUCache
    public void clear() {
        super.clear();
        this.mConversationMap.clear();
    }
}
