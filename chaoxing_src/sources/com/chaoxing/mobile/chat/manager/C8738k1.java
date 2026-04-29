package com.chaoxing.mobile.chat.manager;

import android.text.TextUtils;
import com.chaoxing.mobile.chat.ConversationInfo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8738k1 {

    /* renamed from: b */
    public static C8738k1 f28914b;

    /* renamed from: a */
    public Map<String, ConversationInfo> f28915a = new ConcurrentHashMap();

    /* renamed from: d */
    public static C8738k1 m33490d() {
        if (f28914b == null) {
            f28914b = new C8738k1();
        }
        return f28914b;
    }

    /* renamed from: a */
    public void m33491a(ConversationInfo conversationInfo) {
        if (this.f28915a == null || conversationInfo == null || TextUtils.isEmpty(conversationInfo.getId())) {
            return;
        }
        this.f28915a.put(conversationInfo.getId(), conversationInfo);
    }

    /* renamed from: b */
    public void m33492b() {
        Map<String, ConversationInfo> map = this.f28915a;
        if (map != null) {
            map.clear();
        }
    }

    /* renamed from: c */
    public ConversationInfo m33493c(String id2, boolean init) {
        Map<String, ConversationInfo> map;
        if (TextUtils.isEmpty(id2) || (map = this.f28915a) == null) {
            return null;
        }
        ConversationInfo conversationInfo = map.get(id2);
        if (conversationInfo != null && init) {
            conversationInfo.setAtMe(false);
            conversationInfo.setReplyMe(false);
            conversationInfo.setNoDisturbing(false);
            conversationInfo.setMyGroup(false);
            conversationInfo.setTag(null);
            conversationInfo.setTagObj(null);
            conversationInfo.setTagObj2(null);
            conversationInfo.setUnReadCount(0);
            conversationInfo.setShowNum(1);
            conversationInfo.setMyCareMessage(false);
            conversationInfo.setShake(false);
            conversationInfo.setDraft(false);
        }
        return conversationInfo;
    }

    /* renamed from: e */
    public void m33494e(String id2) {
        Map<String, ConversationInfo> map;
        if (!TextUtils.isEmpty(id2) && (map = this.f28915a) != null) {
            map.remove(id2);
        }
    }
}
