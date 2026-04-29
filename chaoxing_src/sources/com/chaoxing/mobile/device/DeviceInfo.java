package com.chaoxing.mobile.device;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new C12037a();
    private String cid;

    /* renamed from: sc */
    private String f41404sc;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.device.DeviceInfo$a */
    public class C12037a implements Parcelable.Creator<DeviceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceInfo createFromParcel(Parcel in2) {
            return new DeviceInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeviceInfo[] newArray(int size) {
            return new DeviceInfo[size];
        }
    }

    public DeviceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeviceInfo(Parcel in2) {
        this.f41404sc = in2.readString();
        this.cid = in2.readString();
    }

    public String getCid() {
        return this.cid;
    }

    public String getSc() {
        return this.f41404sc;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setSc(String sc2) {
        this.f41404sc = sc2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f41404sc);
        dest.writeString(this.cid);
    }
}
