package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MoocFileCrcResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<MoocFileCrcResponse> CREATOR = new C10333a();
    private CloudDiskFile1 data;
    private boolean exist;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.MoocFileCrcResponse$a */
    public class C10333a implements Parcelable.Creator<MoocFileCrcResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoocFileCrcResponse createFromParcel(Parcel source) {
            return new MoocFileCrcResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MoocFileCrcResponse[] newArray(int size) {
            return new MoocFileCrcResponse[size];
        }
    }

    public MoocFileCrcResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MoocFileCrcResponse(Parcel in2) {
        super(in2);
        this.exist = in2.readByte() != 0;
        this.data = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
    }

    public CloudDiskFile1 getData() {
        return this.data;
    }

    public boolean isExist() {
        return this.exist;
    }

    public void setData(CloudDiskFile1 data) {
        this.data = data;
    }

    public void setExist(boolean exist) {
        this.exist = exist;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeByte(this.exist ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.data, i11);
    }
}
