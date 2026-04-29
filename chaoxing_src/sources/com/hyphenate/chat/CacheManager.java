package com.hyphenate.chat;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class CacheManager {
    private Set<Integer> mIdCache = new HashSet();
    private TranslationCache mTranslationCache;

    public void add(EMTranslationResult eMTranslationResult) {
        synchronized (CacheManager.class) {
            String strMsgId = eMTranslationResult.msgId();
            this.mTranslationCache.put(strMsgId, eMTranslationResult);
            this.mIdCache.add(Integer.valueOf(id2Value(strMsgId)));
        }
    }

    public boolean check(String str) {
        boolean zContains;
        synchronized (CacheManager.class) {
            zContains = this.mIdCache.contains(Integer.valueOf(id2Value(str)));
        }
        return zContains;
    }

    public void clear() {
        synchronized (CacheManager.class) {
            this.mTranslationCache.clear();
            this.mIdCache.clear();
        }
    }

    public EMTranslationResult get(String str) {
        EMTranslationResult eMTranslationResult;
        synchronized (CacheManager.class) {
            eMTranslationResult = this.mTranslationCache.get(str);
        }
        return eMTranslationResult;
    }

    public void removeByConversationId(String str) {
        this.mTranslationCache.removeByConversationId(str);
    }

    public void removeByMsgIds(List<String> list) {
        synchronized (CacheManager.class) {
            try {
                for (String str : list) {
                    this.mTranslationCache.remove(str);
                    this.mIdCache.remove(Integer.valueOf(id2Value(str)));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public CacheManager(int i11) {
        this.mTranslationCache = new TranslationCache(i11);
    }

    private int id2Value(String str) {
        return (int) (Long.parseLong(str) >> 22);
    }
}
