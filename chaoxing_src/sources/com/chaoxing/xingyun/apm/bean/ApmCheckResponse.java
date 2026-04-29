package com.chaoxing.xingyun.apm.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ApmCheckResponse implements Parcelable {
    public static final Parcelable.Creator<ApmCheckResponse> CREATOR = new C25183a();
    public int data;
    public String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.bean.ApmCheckResponse$a */
    public class C25183a implements Parcelable.Creator<ApmCheckResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApmCheckResponse createFromParcel(Parcel in2) {
            return new ApmCheckResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApmCheckResponse[] newArray(int size) {
            return new ApmCheckResponse[size];
        }
    }

    public ApmCheckResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ApmCheckResponse(Parcel in2) {
        this.type = in2.readString();
        this.data = in2.readInt();
    }

    public int getData() {
        return this.data;
    }

    public String getType() {
        return this.type;
    }

    public void setData(int data) {
        this.data = data;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.type);
        dest.writeInt(this.data);
    }
}
