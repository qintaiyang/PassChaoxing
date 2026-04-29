package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.clouddisk.CloudObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileCrcResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<FileCrcResponse> CREATOR = new C10328a();
    private CloudObject data;
    private boolean exist;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.FileCrcResponse$a */
    public class C10328a implements Parcelable.Creator<FileCrcResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FileCrcResponse createFromParcel(Parcel source) {
            return new FileCrcResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FileCrcResponse[] newArray(int size) {
            return new FileCrcResponse[size];
        }
    }

    public FileCrcResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FileCrcResponse(Parcel in2) {
        super(in2);
        this.exist = in2.readByte() != 0;
        this.data = (CloudObject) in2.readParcelable(CloudObject.class.getClassLoader());
    }

    public CloudObject getData() {
        return this.data;
    }

    public boolean isExist() {
        return this.exist;
    }

    public void setData(CloudObject data) {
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
