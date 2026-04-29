package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ClockUser implements Parcelable {
    public static final Parcelable.Creator<ClockUser> CREATOR = new C19938a();
    private int punchResult;
    private String uid;
    private String uname;
    private float workingHours;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.ClockUser$a */
    public class C19938a implements Parcelable.Creator<ClockUser> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClockUser createFromParcel(Parcel in2) {
            return new ClockUser(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClockUser[] newArray(int size) {
            return new ClockUser[size];
        }
    }

    public ClockUser() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClockUser(String uid, String uname) {
        this.uid = uid;
        this.uname = uname;
    }

    public int getPunchResult() {
        return this.punchResult;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public float getWorkingHours() {
        return this.workingHours;
    }

    public void setPunchResult(int punchResult) {
        this.punchResult = punchResult;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public void setWorkingHours(float workingHours) {
        this.workingHours = workingHours;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeString(this.uname);
        dest.writeFloat(this.workingHours);
        dest.writeInt(this.punchResult);
    }

    public ClockUser(Parcel in2) {
        this.uid = in2.readString();
        this.uid = in2.readString();
        this.workingHours = in2.readFloat();
        this.punchResult = in2.readInt();
    }
}
