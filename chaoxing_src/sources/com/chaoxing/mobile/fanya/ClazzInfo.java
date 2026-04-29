package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClazzInfo implements Parcelable {
    public static final Parcelable.Creator<ClazzInfo> CREATOR = new C12233a();
    private String clazzBBSid;
    private String clazzID;
    private String clazzName;
    private String clazzWebUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ClazzInfo$a */
    public class C12233a implements Parcelable.Creator<ClazzInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClazzInfo createFromParcel(Parcel in2) {
            return new ClazzInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClazzInfo[] newArray(int size) {
            return new ClazzInfo[size];
        }
    }

    public ClazzInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClazzInfo(Parcel in2) {
        this.clazzName = in2.readString();
        this.clazzID = in2.readString();
        this.clazzBBSid = in2.readString();
        this.clazzWebUrl = in2.readString();
    }

    public String getClazzBBSid() {
        return this.clazzBBSid;
    }

    public String getClazzID() {
        return this.clazzID;
    }

    public String getClazzName() {
        return this.clazzName;
    }

    public String getClazzWebUrl() {
        return this.clazzWebUrl;
    }

    public void setClazzBBSid(String clazzBBSid) {
        this.clazzBBSid = clazzBBSid;
    }

    public void setClazzID(String clazzID) {
        this.clazzID = clazzID;
    }

    public void setClazzName(String clazzName) {
        this.clazzName = clazzName;
    }

    public void setClazzWebUrl(String clazzWebUrl) {
        this.clazzWebUrl = clazzWebUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.clazzName);
        dest.writeString(this.clazzID);
        dest.writeString(this.clazzBBSid);
        dest.writeString(this.clazzWebUrl);
    }
}
