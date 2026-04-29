package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserGroupConfigEntity implements Parcelable {
    public static final Parcelable.Creator<UserGroupConfigEntity> CREATOR = new C19978a();
    private int detectCheatOpen;
    private int faceMatchActionNum;
    private int faceMatchType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.UserGroupConfigEntity$a */
    public class C19978a implements Parcelable.Creator<UserGroupConfigEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserGroupConfigEntity createFromParcel(Parcel in2) {
            return new UserGroupConfigEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserGroupConfigEntity[] newArray(int size) {
            return new UserGroupConfigEntity[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDetectCheatOpen() {
        return this.detectCheatOpen;
    }

    public int getFaceMatchActionNum() {
        return this.faceMatchActionNum;
    }

    public int getFaceMatchType() {
        return this.faceMatchType;
    }

    public void setDetectCheatOpen(int detectCheatOpen) {
        this.detectCheatOpen = detectCheatOpen;
    }

    public void setFaceMatchActionNum(int faceMatchActionNum) {
        this.faceMatchActionNum = faceMatchActionNum;
    }

    public void setFaceMatchType(int faceMatchType) {
        this.faceMatchType = faceMatchType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.faceMatchType);
        dest.writeInt(this.faceMatchActionNum);
        dest.writeInt(this.detectCheatOpen);
    }

    public UserGroupConfigEntity(Parcel in2) {
        this.faceMatchType = in2.readInt();
        this.faceMatchActionNum = in2.readInt();
        this.detectCheatOpen = in2.readInt();
    }
}
