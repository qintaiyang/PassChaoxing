package com.chaoxing.mobile.player.course.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseDotRes implements Parcelable {
    public static final Parcelable.Creator<CourseDotRes> CREATOR = new C20562a();
    String errorMsg;
    String reportUrl;
    int result;
    int rollbackPoint;
    boolean rollbackStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.CourseDotRes$a */
    public class C20562a implements Parcelable.Creator<CourseDotRes> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseDotRes createFromParcel(Parcel in2) {
            return new CourseDotRes(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseDotRes[] newArray(int size) {
            return new CourseDotRes[size];
        }
    }

    public CourseDotRes() {
        this.rollbackPoint = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getReportUrl() {
        return this.reportUrl;
    }

    public int getResult() {
        return this.result;
    }

    public int getRollbackPoint() {
        return this.rollbackPoint;
    }

    public boolean isRollbackStatus() {
        return this.rollbackStatus;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setReportUrl(String reportUrl) {
        this.reportUrl = reportUrl;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setRollbackPoint(int rollbackPoint) {
        this.rollbackPoint = rollbackPoint;
    }

    public void setRollbackStatus(boolean rollbackStatus) {
        this.rollbackStatus = rollbackStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.result);
        parcel.writeInt(this.rollbackPoint);
        parcel.writeByte(this.rollbackStatus ? (byte) 1 : (byte) 0);
        parcel.writeString(this.errorMsg);
        parcel.writeString(this.reportUrl);
    }

    public CourseDotRes(Parcel in2) {
        this.rollbackPoint = -1;
        this.result = in2.readInt();
        this.rollbackPoint = in2.readInt();
        this.rollbackStatus = in2.readByte() != 0;
        this.errorMsg = in2.readString();
        this.reportUrl = in2.readString();
    }
}
