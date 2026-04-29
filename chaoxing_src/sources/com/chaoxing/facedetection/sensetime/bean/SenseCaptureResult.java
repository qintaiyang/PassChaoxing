package com.chaoxing.facedetection.sensetime.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseCaptureResult implements Parcelable {
    public static final Parcelable.Creator<SenseCaptureResult> CREATOR = new C6901a();
    private String errMsg;
    private boolean isLive;
    private String path;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.sensetime.bean.SenseCaptureResult$a */
    public class C6901a implements Parcelable.Creator<SenseCaptureResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SenseCaptureResult createFromParcel(Parcel parcel) {
            return new SenseCaptureResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SenseCaptureResult[] newArray(int i11) {
            return new SenseCaptureResult[i11];
        }
    }

    public SenseCaptureResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SenseCaptureResult(Parcel parcel) {
        this.isLive = parcel.readByte() != 0;
        this.path = parcel.readString();
        this.errMsg = parcel.readString();
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public String getPath() {
        return this.path;
    }

    public boolean isLive() {
        return this.isLive;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setLive(boolean z11) {
        this.isLive = z11;
    }

    public void setPath(String str) {
        this.path = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeByte(this.isLive ? (byte) 1 : (byte) 0);
        parcel.writeString(this.path);
        parcel.writeString(this.errMsg);
    }
}
