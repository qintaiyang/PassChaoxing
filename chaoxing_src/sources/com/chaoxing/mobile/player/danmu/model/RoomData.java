package com.chaoxing.mobile.player.danmu.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RoomData implements Parcelable {
    public static final Parcelable.Creator<RoomData> CREATOR = new C20631a();
    private boolean result;
    private String roomid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.model.RoomData$a */
    public class C20631a implements Parcelable.Creator<RoomData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RoomData createFromParcel(Parcel in2) {
            return new RoomData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RoomData[] newArray(int size) {
            return new RoomData[size];
        }
    }

    public RoomData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RoomData(Parcel in2) {
        this.result = in2.readByte() != 0;
        this.roomid = in2.readString();
    }

    public String getRoomid() {
        return this.roomid;
    }

    public boolean isResult() {
        return this.result;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

    public void setRoomid(String roomid) {
        this.roomid = roomid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.result ? (byte) 1 : (byte) 0);
        parcel.writeString(this.roomid);
    }
}
