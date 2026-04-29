package com.chaoxing.mobile.chat.bean;

import androidx.annotation.NonNull;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.hyphenate.chat.EMMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchByAttachmentBean implements Comparable<ChatRecordSearchByAttachmentBean> {

    /* renamed from: a */
    public EMMessage f28138a;

    /* renamed from: b */
    public ContactPersonInfo f28139b;

    /* renamed from: c */
    public String f28140c;

    /* renamed from: d */
    public Attachment f28141d;

    /* renamed from: e */
    public String f28142e;

    /* renamed from: f */
    public long f28143f;

    /* renamed from: g */
    public ItemType f28144g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        TYPE_LABEL,
        TYPE_ATTACHMENT
    }

    /* renamed from: b */
    public Attachment m32360b() {
        return this.f28141d;
    }

    /* renamed from: c */
    public EMMessage m32361c() {
        return this.f28138a;
    }

    /* renamed from: d */
    public ItemType m32362d() {
        return this.f28144g;
    }

    /* renamed from: e */
    public String m32363e() {
        return this.f28142e;
    }

    /* renamed from: h */
    public long m32364h() {
        return this.f28143f;
    }

    /* renamed from: i */
    public ContactPersonInfo m32365i() {
        return this.f28139b;
    }

    /* renamed from: j */
    public String m32366j() {
        return this.f28140c;
    }

    /* renamed from: k */
    public void m32367k(Attachment attachment) {
        this.f28141d = attachment;
    }

    /* renamed from: m */
    public void m32368m(EMMessage emMessage) {
        this.f28138a = emMessage;
    }

    /* renamed from: n */
    public void m32369n(ItemType itemType) {
        this.f28144g = itemType;
    }

    /* renamed from: o */
    public void m32370o(String label) {
        this.f28142e = label;
    }

    /* renamed from: p */
    public void m32371p(long msgTime) {
        this.f28143f = msgTime;
    }

    /* renamed from: q */
    public void m32372q(ContactPersonInfo personInfo) {
        this.f28139b = personInfo;
    }

    /* renamed from: r */
    public void m32373r(String uid) {
        this.f28140c = uid;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull ChatRecordSearchByAttachmentBean o11) {
        if (o11.m32364h() == m32364h()) {
            return 0;
        }
        if (m32364h() > o11.m32364h()) {
            return -1;
        }
        return 1;
    }
}
