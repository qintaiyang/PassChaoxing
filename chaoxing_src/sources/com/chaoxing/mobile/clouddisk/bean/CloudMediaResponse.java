package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudMediaResponse implements Parcelable {
    public static final Parcelable.Creator<CloudMediaResponse> CREATOR = new C10316a();
    private int code;
    private CloudVideoObject data;
    private String msg;
    private boolean result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse$a */
    public class C10316a implements Parcelable.Creator<CloudMediaResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse createFromParcel(Parcel source) {
            return new CloudMediaResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse[] newArray(int size) {
            return new CloudMediaResponse[size];
        }
    }

    public CloudMediaResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudMediaResponse(Parcel in2) {
        this.msg = in2.readString();
        this.code = in2.readInt();
        this.result = in2.readByte() != 0;
        this.data = (CloudVideoObject) in2.readParcelable(CloudVideoObject.class.getClassLoader());
    }

    public int getCode() {
        return this.code;
    }

    public CloudVideoObject getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean getResult() {
        return this.result;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setData(CloudVideoObject data) {
        this.data = data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.msg);
        parcel.writeInt(this.code);
        parcel.writeByte(this.result ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.data, i11);
    }
}
