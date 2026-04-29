package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SubscribeStatus implements Parcelable {
    public static final Parcelable.Creator<SubscribeStatus> CREATOR = new C10343a();
    private String cataId;
    private String resourceId;
    private boolean status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.SubscribeStatus$a */
    public class C10343a implements Parcelable.Creator<SubscribeStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubscribeStatus createFromParcel(Parcel in2) {
            return new SubscribeStatus(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubscribeStatus[] newArray(int size) {
            return new SubscribeStatus[size];
        }
    }

    public SubscribeStatus(Parcel in2) {
        this.resourceId = in2.readString();
        this.cataId = in2.readString();
        this.status = in2.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCataId() {
        return this.cataId;
    }

    public String getResourceId() {
        return this.resourceId;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setCataId(String cataId) {
        this.cataId = cataId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.resourceId);
        parcel.writeString(this.cataId);
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
    }

    public SubscribeStatus() {
    }
}
