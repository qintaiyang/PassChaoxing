package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatMsgReply implements Parcelable {
    public static final Parcelable.Creator<ChatMsgReply> CREATOR = new C8571a();
    private ChatMsgBody body;
    private boolean isGroup;
    private String jump_flag;
    private String messageFrom;
    private String messageGroupId;
    private String messageId;
    private String messageTo;
    private String name;
    private long timestamp;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ChatMsgReply$a */
    public class C8571a implements Parcelable.Creator<ChatMsgReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatMsgReply createFromParcel(Parcel source) {
            return new ChatMsgReply(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatMsgReply[] newArray(int size) {
            return new ChatMsgReply[size];
        }
    }

    public ChatMsgReply() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatMsgReply(Parcel in2) {
        this.uid = in2.readString();
        this.name = in2.readString();
        this.timestamp = in2.readLong();
        this.body = (ChatMsgBody) in2.readParcelable(ChatMsgBody.class.getClassLoader());
        this.messageId = in2.readString();
        this.messageFrom = in2.readString();
        this.messageTo = in2.readString();
        this.messageGroupId = in2.readString();
        this.jump_flag = in2.readString();
        this.isGroup = in2.readByte() != 0;
    }

    public ChatMsgBody getBody() {
        return this.body;
    }

    public String getJump_flag() {
        return this.jump_flag;
    }

    public String getMessageFrom() {
        return this.messageFrom;
    }

    public String getMessageGroupId() {
        return this.messageGroupId;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getMessageTo() {
        return this.messageTo;
    }

    public String getName() {
        return this.name;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getUid() {
        return this.uid;
    }

    public boolean isGroup() {
        return this.isGroup;
    }

    public void setBody(ChatMsgBody body) {
        this.body = body;
    }

    public void setGroup(boolean group) {
        this.isGroup = group;
    }

    public void setJump_flag(String jump_flag) {
        this.jump_flag = jump_flag;
    }

    public void setMessageFrom(String messageFrom) {
        this.messageFrom = messageFrom;
    }

    public void setMessageGroupId(String messageGroupId) {
        this.messageGroupId = messageGroupId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setMessageTo(String messageTo) {
        this.messageTo = messageTo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.uid);
        parcel.writeString(this.name);
        parcel.writeLong(this.timestamp);
        parcel.writeParcelable(this.body, i11);
        parcel.writeString(this.messageId);
        parcel.writeString(this.messageFrom);
        parcel.writeString(this.messageTo);
        parcel.writeString(this.messageGroupId);
        parcel.writeString(this.jump_flag);
        parcel.writeByte(this.isGroup ? (byte) 1 : (byte) 0);
    }

    public void readFromParcel(Parcel source) {
        boolean z11;
        this.uid = source.readString();
        this.name = source.readString();
        this.timestamp = source.readLong();
        this.body = (ChatMsgBody) source.readParcelable(ChatMsgBody.class.getClassLoader());
        this.messageId = source.readString();
        this.messageFrom = source.readString();
        this.messageTo = source.readString();
        this.messageGroupId = source.readString();
        this.jump_flag = source.readString();
        if (source.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isGroup = z11;
    }
}
