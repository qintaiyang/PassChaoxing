package com.chaoxing.study.mine;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CourseUserRoles implements Parcelable {
    public static final Parcelable.Creator<CourseUserRoles> CREATOR = new C24569a();
    private boolean curUid;
    private String msg;
    private boolean status;
    private boolean targetUid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.CourseUserRoles$a */
    public class C24569a implements Parcelable.Creator<CourseUserRoles> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseUserRoles createFromParcel(Parcel in2) {
            return new CourseUserRoles(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseUserRoles[] newArray(int size) {
            return new CourseUserRoles[size];
        }
    }

    public CourseUserRoles() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseUserRoles(Parcel in2) {
        this.status = in2.readByte() != 0;
        this.msg = in2.readString();
        this.curUid = in2.readByte() != 0;
        this.targetUid = in2.readByte() != 0;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean isCurUid() {
        return this.curUid;
    }

    public boolean isStatus() {
        return this.status;
    }

    public boolean isTargetUid() {
        return this.targetUid;
    }

    public void setCurUid(boolean curUid) {
        this.curUid = curUid;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setTargetUid(boolean targetUid) {
        this.targetUid = targetUid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
        parcel.writeString(this.msg);
        parcel.writeByte(this.curUid ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.targetUid ? (byte) 1 : (byte) 0);
    }
}
