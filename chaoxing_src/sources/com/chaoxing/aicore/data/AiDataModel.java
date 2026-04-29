package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiDataModel implements Parcelable {
    public static final Parcelable.Creator<AiDataModel> CREATOR = new C5725a();
    private AiData data;
    private String msg;
    private int statusCode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiDataModel$a */
    public class C5725a implements Parcelable.Creator<AiDataModel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiDataModel createFromParcel(Parcel in2) {
            return new AiDataModel(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiDataModel[] newArray(int size) {
            return new AiDataModel[size];
        }
    }

    public AiDataModel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiDataModel(Parcel in2) {
        this.statusCode = in2.readInt();
        this.msg = in2.readString();
        this.data = (AiData) in2.readParcelable(AiData.class.getClassLoader());
    }

    public AiData getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public void setData(AiData data) {
        this.data = data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.statusCode);
        dest.writeString(this.msg);
        dest.writeParcelable(this.data, flags);
    }
}
