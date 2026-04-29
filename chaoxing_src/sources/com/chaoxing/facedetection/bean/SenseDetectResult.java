package com.chaoxing.facedetection.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseDetectResult implements Parcelable {
    public static final Parcelable.Creator<SenseDetectResult> CREATOR = new C6875a();
    private int errCode;
    private String errMsg;
    private int result;
    private String sessionId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.bean.SenseDetectResult$a */
    public class C6875a implements Parcelable.Creator<SenseDetectResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SenseDetectResult createFromParcel(Parcel parcel) {
            return new SenseDetectResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SenseDetectResult[] newArray(int i11) {
            return new SenseDetectResult[i11];
        }
    }

    public SenseDetectResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SenseDetectResult(Parcel parcel) {
        this.result = parcel.readInt();
        this.errCode = parcel.readInt();
        this.errMsg = parcel.readString();
        this.sessionId = parcel.readString();
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    public int getResult() {
        return this.result;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setErrCode(int i11) {
        this.errCode = i11;
    }

    public void setErrMsg(String str) {
        this.errMsg = str;
    }

    public void setResult(int i11) {
        this.result = i11;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.result);
        parcel.writeInt(this.errCode);
        parcel.writeString(this.errMsg);
        parcel.writeString(this.sessionId);
    }
}
