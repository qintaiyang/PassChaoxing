package com.chaoxing.mobile.webapp.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CollectData implements Parcelable {
    public static final Parcelable.Creator<CollectData> CREATOR = new C22881a();
    private int captureType;
    private int collectStatus;
    private transient int collectStatusCode;
    private long completeTime;
    private String funconfig;
    private String localPath;
    private String objectId;
    private long picCollectTime;
    private int recognizeStatus;
    private int similarity;
    private transient int uploadFailCount;
    private int uploadStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CaptureType {
        SCREEN_SHOT,
        FRONT_CAMERA,
        BACK_CAMERA
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.bean.CollectData$a */
    public class C22881a implements Parcelable.Creator<CollectData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CollectData createFromParcel(Parcel in2) {
            return new CollectData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CollectData[] newArray(int size) {
            return new CollectData[size];
        }
    }

    public CollectData() {
        this.similarity = -1;
        this.collectStatusCode = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCaptureType() {
        return this.captureType;
    }

    public int getCollectStatus() {
        return this.collectStatus;
    }

    public int getCollectStatusCode() {
        return this.collectStatusCode;
    }

    public long getCompleteTime() {
        return this.completeTime;
    }

    public String getFunconfig() {
        return this.funconfig;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public String getObjectId() {
        return TextUtils.isEmpty(this.objectId) ? "" : this.objectId;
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

    public int getUploadFailCount() {
        return this.uploadFailCount;
    }

    public int getUploadStatus() {
        return this.uploadStatus;
    }

    public void setCaptureType(int captureType) {
        this.captureType = captureType;
    }

    public void setCollectStatus(int collectStatus) {
        this.collectStatus = collectStatus;
    }

    public void setCollectStatusCode(int collectStatusCode) {
        this.collectStatusCode = collectStatusCode;
    }

    public void setCompleteTime(long completeTime) {
        this.completeTime = completeTime;
    }

    public void setFunconfig(String funconfig) {
        this.funconfig = funconfig;
    }

    public void setLocalPath(String localPath) {
        this.localPath = localPath;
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

    public void setUploadFailCount(int uploadFailCount) {
        this.uploadFailCount = uploadFailCount;
    }

    public void setUploadStatus(int uploadStatus) {
        this.uploadStatus = uploadStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.captureType);
        dest.writeString(this.localPath);
        dest.writeInt(this.uploadStatus);
        dest.writeInt(this.collectStatus);
        dest.writeString(this.objectId);
        dest.writeLong(this.picCollectTime);
        dest.writeLong(this.completeTime);
        dest.writeInt(this.recognizeStatus);
        dest.writeInt(this.similarity);
        dest.writeString(this.funconfig);
        dest.writeInt(this.uploadFailCount);
        dest.writeInt(this.collectStatusCode);
    }

    public CollectData(Parcel in2) {
        this.similarity = -1;
        this.collectStatusCode = 1;
        this.captureType = in2.readInt();
        this.localPath = in2.readString();
        this.uploadStatus = in2.readInt();
        this.collectStatus = in2.readInt();
        this.objectId = in2.readString();
        this.picCollectTime = in2.readLong();
        this.completeTime = in2.readLong();
        this.recognizeStatus = in2.readInt();
        this.similarity = in2.readInt();
        this.funconfig = in2.readString();
        this.uploadFailCount = in2.readInt();
        this.collectStatusCode = in2.readInt();
    }
}
