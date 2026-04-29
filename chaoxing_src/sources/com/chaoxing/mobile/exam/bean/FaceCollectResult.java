package com.chaoxing.mobile.exam.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FaceCollectResult implements Parcelable {
    public static final Parcelable.Creator<FaceCollectResult> CREATOR = new C12154a();
    private String backObjectId;
    private long completeTime;
    private String funconfig;
    private String objectId;
    private long picCollectTime;
    private int recognizeStatus;
    private int similarity;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.bean.FaceCollectResult$a */
    public class C12154a implements Parcelable.Creator<FaceCollectResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FaceCollectResult createFromParcel(Parcel in2) {
            return new FaceCollectResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FaceCollectResult[] newArray(int size) {
            return new FaceCollectResult[size];
        }
    }

    public FaceCollectResult() {
        this.similarity = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBackObjectId() {
        return this.backObjectId;
    }

    public long getCompleteTime() {
        return this.completeTime;
    }

    public String getFunConfig() {
        return this.funconfig;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public long getPicCollectTime() {
        return this.picCollectTime;
    }

    public int getRecognizeStatus() {
        return this.recognizeStatus;
    }

    public int getSimilarity() {
        return this.similarity;
    }

    public void setBackObjectId(String backObjectId) {
        this.backObjectId = backObjectId;
    }

    public void setCompleteTime(long completeTime) {
        this.completeTime = completeTime;
    }

    public void setFunConfig(String funConfig) {
        this.funconfig = funConfig;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setPicCollectTime(long picCollectTime) {
        this.picCollectTime = picCollectTime;
    }

    public void setRecognizeStatus(int recognizeStatus) {
        this.recognizeStatus = recognizeStatus;
    }

    public void setSimilarity(int similarity) {
        this.similarity = similarity;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.picCollectTime);
        dest.writeLong(this.completeTime);
        dest.writeInt(this.recognizeStatus);
        dest.writeString(this.objectId);
        dest.writeString(this.backObjectId);
        dest.writeInt(this.similarity);
        dest.writeString(this.funconfig);
    }

    public FaceCollectResult(Parcel in2) {
        this.similarity = -1;
        this.picCollectTime = in2.readLong();
        this.completeTime = in2.readLong();
        this.recognizeStatus = in2.readInt();
        this.objectId = in2.readString();
        this.backObjectId = in2.readString();
        this.similarity = in2.readInt();
        this.funconfig = in2.readString();
    }
}
