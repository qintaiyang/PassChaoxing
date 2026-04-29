package com.chaoxing.mobile.exam.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FaceData implements Parcelable {
    public static final Parcelable.Creator<FaceData> CREATOR = new C12155a();
    private String http;
    private String objectid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.bean.FaceData$a */
    public class C12155a implements Parcelable.Creator<FaceData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FaceData createFromParcel(Parcel in2) {
            return new FaceData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FaceData[] newArray(int size) {
            return new FaceData[size];
        }
    }

    public FaceData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FaceData(Parcel in2) {
        this.http = in2.readString();
        this.objectid = in2.readString();
    }

    public String getHttp() {
        return this.http;
    }

    public String getObjectId() {
        return this.objectid;
    }

    public void setHttp(String http) {
        this.http = http;
    }

    public void setObjectId(String objectId) {
        this.objectid = objectId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.http);
        dest.writeString(this.objectid);
    }
}
