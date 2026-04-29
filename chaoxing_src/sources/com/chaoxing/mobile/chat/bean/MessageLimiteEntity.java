package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "MessageLimiteEntity")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageLimiteEntity implements Parcelable {
    public static final Parcelable.Creator<MessageLimiteEntity> CREATOR = new C8594a();
    private String conversationId;

    /* renamed from: id */
    @PrimaryKey(autoGenerate = true)
    private long f28162id;
    private long sendTime;
    private int type;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MessageLimiteEntity$a */
    public class C8594a implements Parcelable.Creator<MessageLimiteEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MessageLimiteEntity createFromParcel(Parcel in2) {
            return new MessageLimiteEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageLimiteEntity[] newArray(int size) {
            return new MessageLimiteEntity[size];
        }
    }

    public MessageLimiteEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MessageLimiteEntity(Parcel in2) {
        this.f28162id = in2.readLong();
        this.uid = in2.readString();
        this.conversationId = in2.readString();
        this.sendTime = in2.readLong();
        this.type = in2.readInt();
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public long getId() {
        return this.f28162id;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public void setId(long id2) {
        this.f28162id = id2;
    }

    public void setSendTime(long sendTime) {
        this.sendTime = sendTime;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f28162id);
        dest.writeString(this.uid);
        dest.writeString(this.conversationId);
        dest.writeLong(this.sendTime);
        dest.writeInt(this.type);
    }
}
