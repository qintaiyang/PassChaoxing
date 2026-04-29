package com.chaoxing.facedetection.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.facedetection.FaceLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CollectFile implements Parcelable {
    public static final Parcelable.Creator<CollectFile> CREATOR = new C6873a();
    private int collectState;
    private transient FaceLog faceLog;
    private String path;
    private SenseDetectResult senseDetectResult;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.bean.CollectFile$a */
    public class C6873a implements Parcelable.Creator<CollectFile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CollectFile createFromParcel(Parcel parcel) {
            return new CollectFile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CollectFile[] newArray(int i11) {
            return new CollectFile[i11];
        }
    }

    public CollectFile() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CollectFile(Parcel parcel) {
        this.collectState = parcel.readInt();
        this.path = parcel.readString();
        this.senseDetectResult = (SenseDetectResult) parcel.readParcelable(SenseDetectResult.class.getClassLoader());
    }

    public int getCollectState() {
        return this.collectState;
    }

    public FaceLog getFaceLog() {
        return this.faceLog;
    }

    public String getPath() {
        return this.path;
    }

    public SenseDetectResult getSenseDetectResult() {
        return this.senseDetectResult;
    }

    public boolean isUploadFaceLog() {
        FaceLog faceLog = this.faceLog;
        if (faceLog != null) {
            return (TextUtils.isEmpty(faceLog.getS_img()) && TextUtils.isEmpty(this.faceLog.getA_img())) ? false : true;
        }
        return false;
    }

    public void setCollectState(int i11) {
        this.collectState = i11;
    }

    public void setFaceLog(FaceLog faceLog) {
        this.faceLog = faceLog;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setSenseDetectResult(SenseDetectResult senseDetectResult) {
        this.senseDetectResult = senseDetectResult;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.collectState);
        parcel.writeString(this.path);
        parcel.writeParcelable(this.senseDetectResult, i11);
    }
}
