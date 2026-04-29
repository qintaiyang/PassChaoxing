package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.model.AttRedPacket;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RedPacketForOpen extends AttRedPacket {
    public static final Parcelable.Creator<RedPacketForOpen> CREATOR = new C8556a();
    private String content;
    private String name;
    private int packetType;
    private String picture;
    private String puid;
    private int status;
    private int statustag;
    private int total_fee;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.RedPacketForOpen$a */
    public class C8556a implements Parcelable.Creator<RedPacketForOpen> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RedPacketForOpen createFromParcel(Parcel source) {
            return new RedPacketForOpen(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RedPacketForOpen[] newArray(int size) {
            return new RedPacketForOpen[size];
        }
    }

    public RedPacketForOpen() {
    }

    @Override // com.chaoxing.mobile.attachment.model.AttRedPacket, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RedPacketForOpen(Parcel in2) {
        super(in2);
        this.content = in2.readString();
        this.uid = in2.readString();
        this.puid = in2.readString();
        this.packetType = in2.readInt();
        this.picture = in2.readString();
        this.name = in2.readString();
        this.status = in2.readInt();
        this.statustag = in2.readInt();
        this.total_fee = in2.readInt();
    }

    public String getContent() {
        return this.content;
    }

    public String getName() {
        return this.name;
    }

    public int getPacketType() {
        return this.packetType;
    }

    public String getPicture() {
        return this.picture;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getStatus() {
        return this.status;
    }

    public int getStatustag() {
        return this.statustag;
    }

    public int getTotal_fee() {
        return this.total_fee;
    }

    public String getUid() {
        return this.uid;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPacketType(int packetType) {
        this.packetType = packetType;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setStatustag(int statustag) {
        this.statustag = statustag;
    }

    public void setTotal_fee(int total_fee) {
        this.total_fee = total_fee;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // com.chaoxing.mobile.attachment.model.AttRedPacket, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.content);
        dest.writeString(this.uid);
        dest.writeString(this.puid);
        dest.writeInt(this.packetType);
        dest.writeString(this.picture);
        dest.writeString(this.name);
        dest.writeInt(this.status);
        dest.writeInt(this.statustag);
        dest.writeInt(this.total_fee);
    }
}
