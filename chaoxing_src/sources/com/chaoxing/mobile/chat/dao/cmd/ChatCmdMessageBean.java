package com.chaoxing.mobile.chat.dao.cmd;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {"messageId"}, tableName = "chat_cmd_message_info")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatCmdMessageBean implements Parcelable {
    public static final Parcelable.Creator<ChatCmdMessageBean> CREATOR = new C8617a();
    public static final String TABLE_NAME = "chat_cmd_message";
    private String action;
    private int chatType;
    private String conversationId;
    private String extStr;
    private String from;

    @NonNull
    private String messageId;
    private long timestamp;

    /* renamed from: to */
    private String f28186to;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.dao.cmd.ChatCmdMessageBean$a */
    public class C8617a implements Parcelable.Creator<ChatCmdMessageBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatCmdMessageBean createFromParcel(Parcel in2) {
            return new ChatCmdMessageBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatCmdMessageBean[] newArray(int size) {
            return new ChatCmdMessageBean[size];
        }
    }

    public ChatCmdMessageBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatCmdMessageBean(Parcel in2) {
        this.messageId = in2.readString();
        this.conversationId = in2.readString();
        this.chatType = in2.readInt();
        this.from = in2.readString();
        this.f28186to = in2.readString();
        this.action = in2.readString();
        this.extStr = in2.readString();
        this.timestamp = in2.readLong();
    }

    public String getAction() {
        return this.action;
    }

    public int getChatType() {
        return this.chatType;
    }

    @NonNull
    public String getConversationId() {
        return this.conversationId;
    }

    public String getExtStr() {
        return this.extStr;
    }

    @NonNull
    public String getFrom() {
        return this.from;
    }

    @NonNull
    public String getMessageId() {
        return this.messageId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getTo() {
        return this.f28186to;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setChatType(int chatType) {
        this.chatType = chatType;
    }

    public void setConversationId(@NonNull String conversationId) {
        this.conversationId = conversationId;
    }

    public void setExtStr(String extStr) {
        this.extStr = extStr;
    }

    public void setFrom(@NonNull String from) {
        this.from = from;
    }

    public void setMessageId(@NonNull String messageId) {
        this.messageId = messageId;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public void setTo(String to2) {
        this.f28186to = to2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.messageId);
        dest.writeString(this.conversationId);
        dest.writeInt(this.chatType);
        dest.writeString(this.from);
        dest.writeString(this.f28186to);
        dest.writeString(this.action);
        dest.writeString(this.extStr);
        dest.writeLong(this.timestamp);
    }
}
