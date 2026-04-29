package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.EMMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EmMessage implements Parcelable {
    public static final Parcelable.Creator<EmMessage> CREATOR = new C8580a();
    private EMMessage.ChatType chatType;
    private EMMessage.Direct direct;
    private EMMessage emMessage;
    private String from;
    private String msgId;
    private long msgTime;

    /* renamed from: to */
    private String f28158to;
    private EMMessage.Type type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.EmMessage$a */
    public class C8580a implements Parcelable.Creator<EmMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EmMessage createFromParcel(Parcel source) {
            return new EmMessage(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EmMessage[] newArray(int size) {
            return new EmMessage[size];
        }
    }

    public EmMessage(EMMessage emMessage) {
        this.emMessage = emMessage;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EMMessage.Direct direct() {
        if (this.direct == null) {
            this.direct = this.emMessage.direct();
        }
        return this.direct;
    }

    public EMMessage.ChatType getChatType() {
        if (this.chatType == null) {
            this.chatType = this.emMessage.getChatType();
        }
        return this.chatType;
    }

    public EMMessage getEMMessage() {
        return this.emMessage;
    }

    public String getFrom() {
        if (this.from == null) {
            this.from = this.emMessage.getFrom();
        }
        return this.from;
    }

    public String getMsgId() {
        if (this.msgId == null) {
            this.msgId = this.emMessage.getMsgId();
        }
        return this.msgId;
    }

    public long getMsgTime() {
        if (this.msgTime == 0) {
            this.msgTime = this.emMessage.getMsgTime();
        }
        return this.msgTime;
    }

    public String getTo() {
        if (this.f28158to == null) {
            this.f28158to = this.emMessage.getTo();
        }
        return this.f28158to;
    }

    public EMMessage.Type getType() {
        if (this.type == null) {
            this.type = this.emMessage.getType();
        }
        return this.type;
    }

    public boolean isAcked() {
        return this.emMessage.isAcked();
    }

    public void setAcked(boolean acked) {
        this.emMessage.setAcked(acked);
    }

    public void setMsgTime(long msgTime) {
        this.msgTime = msgTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.emMessage, flags);
    }

    public EmMessage(Parcel in2) {
        this.emMessage = (EMMessage) in2.readParcelable(EMMessage.class.getClassLoader());
    }
}
