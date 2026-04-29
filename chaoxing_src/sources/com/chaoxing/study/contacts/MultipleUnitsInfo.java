package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MultipleUnitsInfo implements Parcelable {
    public static final Parcelable.Creator<MultipleUnitsInfo> CREATOR = new C24130a();
    private int addressbookDataType;
    private String fid;
    private String isOpenUnit;
    private String name;
    private String serviceId;
    private String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.MultipleUnitsInfo$a */
    public class C24130a implements Parcelable.Creator<MultipleUnitsInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MultipleUnitsInfo createFromParcel(Parcel source) {
            return new MultipleUnitsInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MultipleUnitsInfo[] newArray(int size) {
            return new MultipleUnitsInfo[size];
        }
    }

    public MultipleUnitsInfo() {
        this.isOpenUnit = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAddressbookDataType() {
        return this.addressbookDataType;
    }

    public String getFid() {
        return this.fid;
    }

    public String getIsOpenUnit() {
        return this.isOpenUnit;
    }

    public String getName() {
        return this.name;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getType() {
        return this.type;
    }

    public void setAddressbookDataType(int addressbookDataType) {
        this.addressbookDataType = addressbookDataType;
    }

    public void setFid(String pFid) {
        this.fid = pFid;
    }

    public void setIsOpenUnit(String isOpenUnit) {
        this.isOpenUnit = isOpenUnit;
    }

    public void setName(String pName) {
        this.name = pName;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.name);
        dest.writeString(this.isOpenUnit);
        dest.writeString(this.serviceId);
        dest.writeString(this.type);
        dest.writeInt(this.addressbookDataType);
    }

    public MultipleUnitsInfo(Parcel in2) {
        this.isOpenUnit = "";
        this.fid = in2.readString();
        this.name = in2.readString();
        this.isOpenUnit = in2.readString();
        this.serviceId = in2.readString();
        this.type = in2.readString();
        this.addressbookDataType = in2.readInt();
    }
}
