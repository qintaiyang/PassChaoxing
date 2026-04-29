package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecord implements Parcelable {
    public static final Parcelable.Creator<ChatRecord> CREATOR = new C8572a();
    private String chatManId;
    private String content;
    private String ext;
    private String hxMsgId;
    private String icon;

    /* renamed from: id */
    private int f28137id;
    private String imgUrl;
    private int isDel;
    private int isWithdraw;
    private int msgStatus;
    private long msgTime;
    private int msgType;
    private String name;
    private int terminal_type;
    private long tuid;
    private String voiceUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ChatRecord$a */
    public class C8572a implements Parcelable.Creator<ChatRecord> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatRecord createFromParcel(Parcel source) {
            return new ChatRecord(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatRecord[] newArray(int size) {
            return new ChatRecord[size];
        }
    }

    public ChatRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatRecord(Parcel in2) {
        this.f28137id = in2.readInt();
        this.chatManId = in2.readString();
        this.hxMsgId = in2.readString();
        this.msgType = in2.readInt();
        this.icon = in2.readString();
        this.content = in2.readString();
        this.isDel = in2.readInt();
        this.isWithdraw = in2.readInt();
        this.msgStatus = in2.readInt();
        this.msgTime = in2.readLong();
        this.name = in2.readString();
        this.terminal_type = in2.readInt();
        this.tuid = in2.readLong();
        this.imgUrl = in2.readString();
        this.voiceUrl = in2.readString();
        this.ext = in2.readString();
    }

    public String getChatManId() {
        return this.chatManId;
    }

    public String getContent() {
        return this.content;
    }

    public String getExt() {
        return this.ext;
    }

    public String getHxMsgId() {
        return this.hxMsgId;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f28137id;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getIsDel() {
        return this.isDel;
    }

    public int getIsWithdraw() {
        return this.isWithdraw;
    }

    public int getMsgStatus() {
        return this.msgStatus;
    }

    public long getMsgTime() {
        return this.msgTime;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public String getName() {
        return this.name;
    }

    public int getTerminal_type() {
        return this.terminal_type;
    }

    public long getTuid() {
        return this.tuid;
    }

    public String getVoiceUrl() {
        return this.voiceUrl;
    }

    public void setChatManId(String chatManId) {
        this.chatManId = chatManId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public void setHxMsgId(String hxMsgId) {
        this.hxMsgId = hxMsgId;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setId(int id2) {
        this.f28137id = id2;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setIsDel(int isDel) {
        this.isDel = isDel;
    }

    public void setIsWithdraw(int isWithdraw) {
        this.isWithdraw = isWithdraw;
    }

    public void setMsgStatus(int msgStatus) {
        this.msgStatus = msgStatus;
    }

    public void setMsgTime(long msgTime) {
        this.msgTime = msgTime;
    }

    public void setMsgType(int msgType) {
        this.msgType = msgType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTerminal_type(int terminal_type) {
        this.terminal_type = terminal_type;
    }

    public void setTuid(long tuid) {
        this.tuid = tuid;
    }

    public void setVoiceUrl(String voiceUrl) {
        this.voiceUrl = voiceUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f28137id);
        dest.writeString(this.chatManId);
        dest.writeString(this.hxMsgId);
        dest.writeInt(this.msgType);
        dest.writeString(this.icon);
        dest.writeString(this.content);
        dest.writeInt(this.isDel);
        dest.writeInt(this.isWithdraw);
        dest.writeInt(this.msgStatus);
        dest.writeLong(this.msgTime);
        dest.writeString(this.name);
        dest.writeInt(this.terminal_type);
        dest.writeLong(this.tuid);
        dest.writeString(this.imgUrl);
        dest.writeString(this.voiceUrl);
        dest.writeString(this.ext);
    }
}
