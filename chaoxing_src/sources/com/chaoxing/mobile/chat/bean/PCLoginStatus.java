package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PCLoginStatus implements Parcelable {
    public static final Parcelable.Creator<PCLoginStatus> CREATOR = new C8602a();
    public String appName;
    public boolean autoLoginStatus;
    public String deviceId;
    public String deviceName;
    public boolean nextLoginNoConfirm;

    /* renamed from: os */
    public String f28166os;
    public int status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.PCLoginStatus$a */
    public class C8602a implements Parcelable.Creator<PCLoginStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PCLoginStatus createFromParcel(Parcel in2) {
            return new PCLoginStatus(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PCLoginStatus[] newArray(int size) {
            return new PCLoginStatus[size];
        }
    }

    public PCLoginStatus() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PCLoginStatus(Parcel in2) {
        this.status = in2.readInt();
        this.deviceId = in2.readString();
        this.appName = in2.readString();
        this.deviceName = in2.readString();
        this.autoLoginStatus = in2.readByte() != 0;
        this.nextLoginNoConfirm = in2.readByte() != 0;
        this.f28166os = in2.readString();
    }

    public String toString() {
        return "PCLoginStatus{status=" + this.status + ", deviceId='" + this.deviceId + "', appName='" + this.appName + "', deviceName='" + this.deviceName + "', autoLoginStatus=" + this.autoLoginStatus + ", nextLoginNoConfirm=" + this.nextLoginNoConfirm + ", os='" + this.f28166os + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.status);
        parcel.writeString(this.deviceId);
        parcel.writeString(this.appName);
        parcel.writeString(this.deviceName);
        parcel.writeByte(this.autoLoginStatus ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.nextLoginNoConfirm ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f28166os);
    }
}
