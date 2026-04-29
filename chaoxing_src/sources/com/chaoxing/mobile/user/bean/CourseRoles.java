package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CourseRoles implements Parcelable {
    public static final Parcelable.Creator<CourseRoles> CREATOR = new C22724a();
    private boolean curUid;
    private String msg;
    private boolean status;
    private boolean targetUid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.CourseRoles$a */
    public class C22724a implements Parcelable.Creator<CourseRoles> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseRoles createFromParcel(Parcel parcel) {
            return new CourseRoles(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseRoles[] newArray(int i11) {
            return new CourseRoles[i11];
        }
    }

    public CourseRoles() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseRoles(Parcel parcel) {
        this.status = parcel.readByte() != 0;
        this.msg = parcel.readString();
        this.curUid = parcel.readByte() != 0;
        this.targetUid = parcel.readByte() != 0;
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

    public void setCurUid(boolean z11) {
        this.curUid = z11;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setStatus(boolean z11) {
        this.status = z11;
    }

    public void setTargetUid(boolean z11) {
        this.targetUid = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
        parcel.writeString(this.msg);
        parcel.writeByte(this.curUid ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.targetUid ? (byte) 1 : (byte) 0);
    }
}
