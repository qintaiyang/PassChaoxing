package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DeptStructureEntity implements Parcelable {
    public static final Parcelable.Creator<DeptStructureEntity> CREATOR = new C19947a();
    private Integer serviceId;
    private String serviceName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.DeptStructureEntity$a */
    public class C19947a implements Parcelable.Creator<DeptStructureEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeptStructureEntity createFromParcel(Parcel in2) {
            return new DeptStructureEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeptStructureEntity[] newArray(int size) {
            return new DeptStructureEntity[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Integer getServiceId() {
        return this.serviceId;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public void setServiceId(Integer serviceId) {
        this.serviceId = serviceId;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.serviceName);
        if (this.serviceId == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(this.serviceId.intValue());
        }
    }

    public DeptStructureEntity(Parcel in2) {
        this.serviceName = in2.readString();
        if (in2.readByte() == 0) {
            this.serviceId = null;
        } else {
            this.serviceId = Integer.valueOf(in2.readInt());
        }
    }
}
