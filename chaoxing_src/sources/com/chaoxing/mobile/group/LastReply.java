package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LastReply implements Parcelable {
    public static final Parcelable.Creator<LastReply> CREATOR = new C13544a();
    private String content;
    private String name;
    private String nick;
    private int puid;
    private int replyAllCount;
    private int replyCurNum;
    private long replyId;
    private long time;
    private int uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.LastReply$a */
    public class C13544a implements Parcelable.Creator<LastReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LastReply createFromParcel(Parcel source) {
            return new LastReply(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LastReply[] newArray(int size) {
            return new LastReply[size];
        }
    }

    public LastReply() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LastReply(Parcel source) {
        this.replyId = source.readLong();
        this.content = source.readString();
        this.name = source.readString();
        this.nick = source.readString();
        this.time = source.readLong();
        this.uid = source.readInt();
        this.puid = source.readInt();
        this.replyAllCount = source.readInt();
        this.replyCurNum = source.readInt();
    }

    public String getContent() {
        return this.content;
    }

    public String getName() {
        return this.name;
    }

    public String getNick() {
        return this.nick;
    }

    public int getPuid() {
        return this.puid;
    }

    public int getReplyAllCount() {
        return this.replyAllCount;
    }

    public int getReplyCurNum() {
        return this.replyCurNum;
    }

    public long getReplyId() {
        return this.replyId;
    }

    public long getTime() {
        return this.time;
    }

    public int getUid() {
        return this.uid;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setPuid(int puid) {
        this.puid = puid;
    }

    public void setReplyAllCount(int replyAllCount) {
        this.replyAllCount = replyAllCount;
    }

    public void setReplyCurNum(int replyCurNum) {
        this.replyCurNum = replyCurNum;
    }

    public void setReplyId(long replyId) {
        this.replyId = replyId;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.replyId);
        dest.writeString(this.content);
        dest.writeString(this.name);
        dest.writeString(this.nick);
        dest.writeLong(this.time);
        dest.writeInt(this.uid);
        dest.writeInt(this.puid);
        dest.writeInt(this.replyAllCount);
        dest.writeInt(this.replyCurNum);
    }
}
