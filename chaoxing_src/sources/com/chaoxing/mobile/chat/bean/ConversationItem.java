package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationItem implements Parcelable {
    public static final Parcelable.Creator<ConversationItem> CREATOR = new C8575a();
    private String folderId;

    /* renamed from: id */
    private String f28153id;
    private long insertTime;
    private int isDelConversation;
    private String msgId;
    private int status;
    private int type;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ConversationItem$a */
    public class C8575a implements Parcelable.Creator<ConversationItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConversationItem createFromParcel(Parcel source) {
            return new ConversationItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ConversationItem[] newArray(int size) {
            return new ConversationItem[size];
        }
    }

    public ConversationItem() {
        this.status = 1;
    }

    public static int getTypeFromConversionType(int type) {
        if (type == 2 || type == 11) {
            return 1002;
        }
        return type == 1 ? 1001 : 1003;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            ConversationItem conversationItem = (ConversationItem) o11;
            if (this.type != conversationItem.type) {
                return false;
            }
            if (getId() != null) {
                return getId().equals(conversationItem.getId());
            }
            if (conversationItem.getId() == null) {
                return true;
            }
        }
        return false;
    }

    public String getFolderId() {
        return this.folderId;
    }

    public String getId() {
        return !TextUtils.isEmpty(this.msgId) ? this.msgId : this.f28153id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getIsDelConversation() {
        return this.isDelConversation;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        String str = this.f28153id;
        return ((str != null ? str.hashCode() : 0) * 31) + this.type;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
    }

    public void setId(String id2) {
        this.f28153id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setIsDelConversation(int isDelConversation) {
        this.isDelConversation = isDelConversation;
    }

    public void setMsgId(String msgId) {
        this.msgId = msgId;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f28153id);
        dest.writeString(this.msgId);
        dest.writeInt(this.type);
        dest.writeLong(this.updateTime);
        dest.writeLong(this.insertTime);
        dest.writeString(this.folderId);
        dest.writeInt(this.status);
        dest.writeInt(this.isDelConversation);
    }

    public ConversationItem(Parcel in2) {
        this.status = 1;
        this.f28153id = in2.readString();
        this.msgId = in2.readString();
        this.type = in2.readInt();
        this.updateTime = in2.readLong();
        this.insertTime = in2.readLong();
        this.folderId = in2.readString();
        this.status = in2.readInt();
        this.isDelConversation = in2.readInt();
    }
}
