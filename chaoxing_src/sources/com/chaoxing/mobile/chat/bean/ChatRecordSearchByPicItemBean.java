package com.chaoxing.mobile.chat.bean;

import androidx.annotation.NonNull;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.TopicImage;
import com.hyphenate.chat.EMMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchByPicItemBean implements Comparable<ChatRecordSearchByPicItemBean> {

    /* renamed from: a */
    public EMMessage f28145a;

    /* renamed from: b */
    public TopicImage f28146b;

    /* renamed from: c */
    public Attachment f28147c;

    /* renamed from: d */
    public String f28148d;

    /* renamed from: e */
    public long f28149e;

    /* renamed from: f */
    public ItemType f28150f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TYPE_LABEL,
        TYPE_PIC
    }

    /* renamed from: b */
    public EMMessage m32375b() {
        return this.f28145a;
    }

    /* renamed from: c */
    public TopicImage m32376c() {
        return this.f28146b;
    }

    /* renamed from: d */
    public ItemType m32377d() {
        return this.f28150f;
    }

    /* renamed from: e */
    public String m32378e() {
        return this.f28148d;
    }

    /* renamed from: h */
    public long m32379h() {
        return this.f28149e;
    }

    /* renamed from: i */
    public Attachment m32380i() {
        return this.f28147c;
    }

    /* renamed from: j */
    public void m32381j(EMMessage emMessage) {
        this.f28145a = emMessage;
    }

    /* renamed from: k */
    public void m32382k(TopicImage image) {
        this.f28146b = image;
    }

    /* renamed from: m */
    public void m32383m(ItemType itemType) {
        this.f28150f = itemType;
    }

    /* renamed from: n */
    public void m32384n(String label) {
        this.f28148d = label;
    }

    /* renamed from: o */
    public void m32385o(long msgTime) {
        this.f28149e = msgTime;
    }

    /* renamed from: p */
    public void m32386p(Attachment videoAttachment) {
        this.f28147c = videoAttachment;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull ChatRecordSearchByPicItemBean o11) {
        if (o11.m32379h() == m32379h()) {
            return 0;
        }
        if (m32379h() > o11.m32379h()) {
            return -1;
        }
        return 1;
    }
}
