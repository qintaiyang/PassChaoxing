package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FriendStatusInfo implements Parcelable {
    public static final Parcelable.Creator<FriendStatusInfo> CREATOR = new C24127a();
    private boolean isCare;
    private boolean isFriend;
    private String message;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.FriendStatusInfo$a */
    public class C24127a implements Parcelable.Creator<FriendStatusInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FriendStatusInfo createFromParcel(Parcel in2) {
            return new FriendStatusInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FriendStatusInfo[] newArray(int size) {
            return new FriendStatusInfo[size];
        }
    }

    public FriendStatusInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FriendStatusInfo(Parcel in2) {
        this.result = in2.readInt();
        this.isFriend = in2.readByte() != 0;
        this.isCare = in2.readByte() != 0;
        this.message = in2.readString();
    }

    public String getMessage() {
        return this.message;
    }

    public int getResult() {
        return this.result;
    }

    public boolean isCare() {
        return this.isCare;
    }

    public boolean isFriend() {
        return this.isFriend;
    }

    public void setIsCare(boolean isCare) {
        this.isCare = isCare;
    }

    public void setIsFriend(boolean isFriend) {
        this.isFriend = isFriend;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.result);
        parcel.writeByte(this.isFriend ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCare ? (byte) 1 : (byte) 0);
        parcel.writeString(this.message);
    }
}
