package com.chaoxing.mobile.rklive;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkCourseInfoEntity implements Parcelable {
    public static final Parcelable.Creator<RkCourseInfoEntity> CREATOR = new C21627a();
    private int chapterCount;
    private String classify;
    private String courseName;
    private String coverImg;
    private String expiryTime;

    /* renamed from: id */
    private int f79837id;
    private String puid;
    private String remainingTime;
    private String share;
    private String timeStamp;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkCourseInfoEntity$a */
    public class C21627a implements Parcelable.Creator<RkCourseInfoEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RkCourseInfoEntity createFromParcel(Parcel in2) {
            return new RkCourseInfoEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RkCourseInfoEntity[] newArray(int size) {
            return new RkCourseInfoEntity[size];
        }
    }

    public RkCourseInfoEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            RkCourseInfoEntity rkCourseInfoEntity = (RkCourseInfoEntity) o11;
            if (this.f79837id == rkCourseInfoEntity.f79837id && this.puid.equals(rkCourseInfoEntity.puid)) {
                return true;
            }
        }
        return false;
    }

    public RkCourseInfoEntity(Parcel in2) {
        this.f79837id = in2.readInt();
        this.classify = in2.readString();
        this.courseName = in2.readString();
        this.coverImg = in2.readString();
        this.expiryTime = in2.readString();
        this.chapterCount = in2.readInt();
        this.timeStamp = in2.readString();
        this.remainingTime = in2.readString();
        this.share = in2.readString();
        this.puid = in2.readString();
    }

    public int getChapterCount() {
        return this.chapterCount;
    }

    public String getClassify() {
        return this.classify;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCoverImg() {
        return this.coverImg;
    }

    public String getExpiryTime() {
        return this.expiryTime;
    }

    public int getId() {
        return this.f79837id;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getRemainingTime() {
        return this.remainingTime;
    }

    public String getShare() {
        return this.share;
    }

    public String getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f79837id), this.puid);
    }

    public void setChapterCount(int chapterCount) {
        this.chapterCount = chapterCount;
    }

    public void setClassify(String classify) {
        this.classify = classify;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCoverImg(String coverImg) {
        this.coverImg = coverImg;
    }

    public void setExpiryTime(String expiryTime) {
        this.expiryTime = expiryTime;
    }

    public void setId(int id2) {
        this.f79837id = id2;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRemainingTime(String remainingTime) {
        this.remainingTime = remainingTime;
    }

    public void setShare(String share) {
        this.share = share;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f79837id);
        dest.writeString(this.classify);
        dest.writeString(this.courseName);
        dest.writeString(this.coverImg);
        dest.writeString(this.expiryTime);
        dest.writeInt(this.chapterCount);
        dest.writeString(this.timeStamp);
        dest.writeString(this.remainingTime);
        dest.writeString(this.share);
        dest.writeString(this.puid);
    }
}
