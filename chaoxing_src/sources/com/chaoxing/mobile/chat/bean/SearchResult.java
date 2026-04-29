package com.chaoxing.mobile.chat.bean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SearchResult {

    /* renamed from: a */
    public ItemType f28168a;

    /* renamed from: b */
    public Object f28169b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TYPE_CONVERSATION,
        TYPE_CONTACT_PERSON,
        TYPE_ALL_NET,
        TYPE_COMMON_SEPARATOR,
        TYPE_MORE_SEPARATOR
    }

    /* renamed from: a */
    public Object m32453a() {
        return this.f28169b;
    }

    /* renamed from: b */
    public ItemType m32454b() {
        return this.f28168a;
    }

    /* renamed from: c */
    public void m32455c(Object result) {
        this.f28169b = result;
    }

    /* renamed from: d */
    public void m32456d(ItemType type) {
        this.f28168a = type;
    }
}
