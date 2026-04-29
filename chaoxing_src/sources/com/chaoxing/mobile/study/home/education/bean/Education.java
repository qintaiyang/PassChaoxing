package com.chaoxing.mobile.study.home.education.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Education implements Parcelable {
    public static final Parcelable.Creator<Education> CREATOR = new C22131a();
    private String educationId;
    private String educationName;

    /* renamed from: id */
    private String f81615id;
    private transient boolean isSelected;
    private String puid;
    private String updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.education.bean.Education$a */
    public class C22131a implements Parcelable.Creator<Education> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Education createFromParcel(Parcel in2) {
            return new Education(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Education[] newArray(int size) {
            return new Education[size];
        }
    }

    public Education() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Education(Parcel in2) {
        this.educationId = in2.readString();
        this.educationName = in2.readString();
        this.f81615id = in2.readString();
        this.puid = in2.readString();
        this.updateTime = in2.readString();
    }

    public String getEducationId() {
        return this.educationId;
    }

    public String getEducationName() {
        return this.educationName;
    }

    public String getId() {
        return this.f81615id;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setEducationId(String educationId) {
        this.educationId = educationId;
    }

    public void setEducationName(String educationName) {
        this.educationName = educationName;
    }

    public void setId(String id2) {
        this.f81615id = id2;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.educationId);
        dest.writeString(this.educationName);
        dest.writeString(this.f81615id);
        dest.writeString(this.puid);
        dest.writeString(this.updateTime);
    }
}
