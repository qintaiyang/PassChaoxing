package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PacketReceiveInfo implements Parcelable {
    public static final Parcelable.Creator<PacketReceiveInfo> CREATOR = new C8555a();
    private String createId;
    private String packetId;
    private String receiveId;
    private String receiveName;
    private int receiveOver;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.PacketReceiveInfo$a */
    public class C8555a implements Parcelable.Creator<PacketReceiveInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PacketReceiveInfo createFromParcel(Parcel source) {
            return new PacketReceiveInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PacketReceiveInfo[] newArray(int size) {
            return new PacketReceiveInfo[size];
        }
    }

    public PacketReceiveInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PacketReceiveInfo(Parcel in2) {
        this.packetId = in2.readString();
        this.createId = in2.readString();
        this.receiveId = in2.readString();
        this.receiveName = in2.readString();
        this.receiveOver = in2.readInt();
    }

    public String getCreateId() {
        return this.createId;
    }

    public String getPacketId() {
        return this.packetId;
    }

    public String getReceiveId() {
        return this.receiveId;
    }

    public String getReceiveName() {
        return this.receiveName;
    }

    public int getReceiveOver() {
        return this.receiveOver;
    }

    public void setCreateId(String createId) {
        this.createId = createId;
    }

    public void setPacketId(String packetId) {
        this.packetId = packetId;
    }

    public void setReceiveId(String receiveId) {
        this.receiveId = receiveId;
    }

    public void setReceiveName(String receiveName) {
        this.receiveName = receiveName;
    }

    public void setReceiveOver(int receiveOver) {
        this.receiveOver = receiveOver;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.packetId);
        dest.writeString(this.createId);
        dest.writeString(this.receiveId);
        dest.writeString(this.receiveName);
        dest.writeInt(this.receiveOver);
    }
}
