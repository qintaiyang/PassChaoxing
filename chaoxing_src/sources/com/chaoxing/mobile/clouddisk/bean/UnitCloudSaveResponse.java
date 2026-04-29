package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UnitCloudSaveResponse extends CloudBaseResponse {
    public static final Parcelable.Creator<UnitCloudSaveResponse> CREATOR = new C10345a();
    private boolean audit;
    private List<SaveFailedResponse> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.UnitCloudSaveResponse$a */
    public class C10345a implements Parcelable.Creator<UnitCloudSaveResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitCloudSaveResponse createFromParcel(Parcel source) {
            return new UnitCloudSaveResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitCloudSaveResponse[] newArray(int size) {
            return new UnitCloudSaveResponse[size];
        }
    }

    public UnitCloudSaveResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnitCloudSaveResponse(Parcel in2) {
        super(in2);
        this.data = in2.createTypedArrayList(SaveFailedResponse.CREATOR);
        this.audit = in2.readByte() != 0;
    }

    public List<SaveFailedResponse> getData() {
        return this.data;
    }

    public boolean isAudit() {
        return this.audit;
    }

    public void setAudit(boolean audit) {
        this.audit = audit;
    }

    public void setData(List<SaveFailedResponse> data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeTypedList(this.data);
        parcel.writeByte(this.audit ? (byte) 1 : (byte) 0);
    }
}
