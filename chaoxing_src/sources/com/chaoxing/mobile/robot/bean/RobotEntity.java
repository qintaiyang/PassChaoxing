package com.chaoxing.mobile.robot.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotEntity implements Parcelable {
    public static final Parcelable.Creator<RobotEntity> CREATOR = new C21796a();
    private ResultEntity result;
    private String skillType;
    private boolean status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.bean.RobotEntity$a */
    public class C21796a implements Parcelable.Creator<RobotEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RobotEntity createFromParcel(Parcel source) {
            return new RobotEntity(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RobotEntity[] newArray(int size) {
            return new RobotEntity[size];
        }
    }

    public RobotEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RobotEntity(Parcel in2) {
        this.result = (ResultEntity) in2.readParcelable(Thread.currentThread().getContextClassLoader());
        this.skillType = in2.readString();
        this.status = in2.readByte() != 0;
    }

    public ResultEntity getResult() {
        return this.result;
    }

    public String getSkillType() {
        return this.skillType;
    }

    public boolean isStatus() {
        return this.status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.result, i11);
        parcel.writeString(this.skillType);
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
    }
}
