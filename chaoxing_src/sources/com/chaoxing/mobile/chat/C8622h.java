package com.chaoxing.mobile.chat;

import com.chaoxing.mobile.notify.NoticeInfo;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8622h implements Comparable<C8622h> {

    /* renamed from: a */
    public EMConversation f28198a;

    /* renamed from: b */
    public NoticeInfo f28199b;

    public C8622h(EMConversation emConversation) {
        this.f28198a = emConversation;
    }

    /* renamed from: b */
    public long m32541b() {
        EMConversation eMConversation = this.f28198a;
        if (eMConversation != null) {
            EMMessage lastMessage = eMConversation.getLastMessage();
            if (lastMessage != null) {
                return lastMessage.getMsgTime();
            }
            return 0L;
        }
        NoticeInfo noticeInfo = this.f28199b;
        if (noticeInfo != null) {
            return noticeInfo.getInsertTime();
        }
        return 0L;
    }

    public C8622h(NoticeInfo noticeInfo) {
        this.f28199b = noticeInfo;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C8622h another) {
        if (m32541b() == another.m32541b()) {
            return 0;
        }
        if (m32541b() > another.m32541b()) {
            return -1;
        }
        return 1;
    }
}
