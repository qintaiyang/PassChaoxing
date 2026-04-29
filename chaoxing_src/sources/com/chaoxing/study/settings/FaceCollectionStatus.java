package com.chaoxing.study.settings;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FaceCollectionStatus implements Parcelable {
    public static final Parcelable.Creator<FaceCollectionStatus> CREATOR = new C24819a();
    private int result;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.FaceCollectionStatus$a */
    public class C24819a implements Parcelable.Creator<FaceCollectionStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FaceCollectionStatus createFromParcel(Parcel in2) {
            return new FaceCollectionStatus(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FaceCollectionStatus[] newArray(int size) {
            return new FaceCollectionStatus[size];
        }
    }

    public FaceCollectionStatus() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FaceCollectionStatus(Parcel in2) {
        this.result = in2.readInt();
        this.url = in2.readString();
    }

    public int getResult() {
        return this.result;
    }

    public String getUrl() {
        return this.url;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeString(this.url);
    }
}
