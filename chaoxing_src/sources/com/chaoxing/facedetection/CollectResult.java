package com.chaoxing.facedetection;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.facedetection.bean.SenseDetectResult;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CollectResult implements Parcelable {
    public static final Parcelable.Creator<CollectResult> CREATOR = new C6862a();
    public static final int LIVE_STATUS_BACK = -3;
    public static final int LIVE_STATUS_FAIL = 0;
    public static final int LIVE_STATUS_SKIP = -1;
    public static final int LIVE_STATUS_SUCCESS = 1;
    public static final int LIVE_STATUS_UNKNOWN = -2;
    private int collectType;
    private FaceLog faceLog;
    private String imagePath;
    private int liveDetectionStatus;
    private RectF rect;
    private int result;
    private SenseDetectResult senseDetectResult;
    private UploadResult uploadResult;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.CollectResult$a */
    public class C6862a implements Parcelable.Creator<CollectResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CollectResult createFromParcel(Parcel parcel) {
            return new CollectResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CollectResult[] newArray(int i11) {
            return new CollectResult[i11];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.facedetection.CollectResult$b */
    public @interface InterfaceC6863b {
    }

    public CollectResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CollectResult(Parcel parcel) {
        this.result = parcel.readInt();
        this.collectType = parcel.readInt();
        this.liveDetectionStatus = parcel.readInt();
        this.imagePath = parcel.readString();
        this.rect = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
        this.uploadResult = (UploadResult) parcel.readParcelable(UploadResult.class.getClassLoader());
        this.senseDetectResult = (SenseDetectResult) parcel.readParcelable(SenseDetectResult.class.getClassLoader());
        this.faceLog = (FaceLog) parcel.readParcelable(FaceLog.class.getClassLoader());
    }

    public int getCollectType() {
        return this.collectType;
    }

    public FaceLog getFaceLog() {
        return this.faceLog;
    }

    public String getImagePath() {
        return this.imagePath;
    }

    public int getLiveDetectionStatus() {
        return this.liveDetectionStatus;
    }

    public RectF getRect() {
        return this.rect;
    }

    public int getResult() {
        return this.result;
    }

    public SenseDetectResult getSenseDetectResult() {
        return this.senseDetectResult;
    }

    public UploadResult getUploadResult() {
        return this.uploadResult;
    }

    public void setCollectType(int i11) {
        this.collectType = i11;
    }

    public void setFaceLog(FaceLog faceLog) {
        this.faceLog = faceLog;
    }

    public void setImagePath(String str) {
        this.imagePath = str;
    }

    public void setLiveDetectionStatus(int i11) {
        this.liveDetectionStatus = i11;
    }

    public void setRect(RectF rectF) {
        this.rect = rectF;
    }

    public void setResult(int i11) {
        this.result = i11;
    }

    public void setSenseDetectResult(SenseDetectResult senseDetectResult) {
        this.senseDetectResult = senseDetectResult;
    }

    public void setUploadResult(UploadResult uploadResult) {
        this.uploadResult = uploadResult;
    }

    public String toString() {
        return "CollectResult{result=" + this.result + ",liveDetectionStatus=" + this.liveDetectionStatus + ", imagePath='" + this.imagePath + "', rect=" + this.rect + ", uploadResult=" + this.uploadResult + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.result);
        parcel.writeInt(this.collectType);
        parcel.writeInt(this.liveDetectionStatus);
        parcel.writeString(this.imagePath);
        parcel.writeParcelable(this.rect, i11);
        parcel.writeParcelable(this.uploadResult, i11);
        parcel.writeParcelable(this.senseDetectResult, i11);
        parcel.writeParcelable(this.faceLog, i11);
    }
}
