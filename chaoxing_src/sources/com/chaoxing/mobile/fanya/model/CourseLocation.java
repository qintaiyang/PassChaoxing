package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseLocation implements Parcelable {
    public static final Parcelable.Creator<CourseLocation> CREATOR = new C12284a();
    private String location;
    private String meetCode;
    private String onlineLocation;
    private String onlineLocationNoteCid;
    private int updateLocationType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.CourseLocation$a */
    public class C12284a implements Parcelable.Creator<CourseLocation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseLocation createFromParcel(Parcel in2) {
            return new CourseLocation(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseLocation[] newArray(int size) {
            return new CourseLocation[size];
        }
    }

    public CourseLocation() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseLocation(Parcel in2) {
        this.location = in2.readString();
        this.onlineLocation = in2.readString();
        this.onlineLocationNoteCid = in2.readString();
        this.meetCode = in2.readString();
        this.updateLocationType = in2.readInt();
    }

    public String getLocation() {
        return this.location;
    }

    public String getMeetCode() {
        return this.meetCode;
    }

    public String getOnlineLocation() {
        return this.onlineLocation;
    }

    public String getOnlineLocationNoteCid() {
        return this.onlineLocationNoteCid;
    }

    public int getUpdateLocationType() {
        return this.updateLocationType;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setMeetCode(String meetCode) {
        this.meetCode = meetCode;
    }

    public void setOnlineLocation(String onlineLocation) {
        this.onlineLocation = onlineLocation;
    }

    public void setOnlineLocationNoteCid(String onlineLocationNoteCid) {
        this.onlineLocationNoteCid = onlineLocationNoteCid;
    }

    public void setUpdateLocationType(int updateLocationType) {
        this.updateLocationType = updateLocationType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.location);
        dest.writeString(this.onlineLocation);
        dest.writeString(this.onlineLocationNoteCid);
        dest.writeString(this.meetCode);
        dest.writeInt(this.updateLocationType);
    }
}
