package com.chaoxing.mobile.rklive;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkCourseEntity implements Parcelable {
    public static final Parcelable.Creator<RkCourseEntity> CREATOR = new C21626a();
    private int chapterCount;
    private List<RkChapterEntity> chapterList;
    private String classify;
    private String courseName;
    private String coverImg;
    private String expiryTime;

    /* renamed from: id */
    private int f79836id;
    private String timeStamp;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkCourseEntity$a */
    public class C21626a implements Parcelable.Creator<RkCourseEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RkCourseEntity createFromParcel(Parcel in2) {
            return new RkCourseEntity(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RkCourseEntity[] newArray(int size) {
            return new RkCourseEntity[size];
        }
    }

    public RkCourseEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RkCourseEntity(Parcel in2) {
        this.f79836id = in2.readInt();
        this.classify = in2.readString();
        this.courseName = in2.readString();
        this.coverImg = in2.readString();
        this.expiryTime = in2.readString();
        this.chapterCount = in2.readInt();
        this.timeStamp = in2.readString();
        ArrayList arrayList = new ArrayList();
        this.chapterList = arrayList;
        in2.readList(arrayList, RkChapterEntity.class.getClassLoader());
    }

    public int getChapterCount() {
        return this.chapterCount;
    }

    public List<RkChapterEntity> getChapterList() {
        return this.chapterList;
    }

    public String getClassify() {
        return this.classify;
    }

    public RkCourseInfoEntity getCourseInfoEntity() {
        RkCourseInfoEntity rkCourseInfoEntity = new RkCourseInfoEntity();
        rkCourseInfoEntity.setId(this.f79836id);
        rkCourseInfoEntity.setClassify(this.classify);
        rkCourseInfoEntity.setCourseName(this.courseName);
        rkCourseInfoEntity.setCoverImg(this.coverImg);
        rkCourseInfoEntity.setExpiryTime(this.expiryTime);
        rkCourseInfoEntity.setChapterCount(this.chapterCount);
        rkCourseInfoEntity.setTimeStamp(this.timeStamp);
        return rkCourseInfoEntity;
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
        return this.f79836id;
    }

    public String getTimeStamp() {
        return this.timeStamp;
    }

    public void setChapterCount(int chapterCount) {
        this.chapterCount = chapterCount;
    }

    public void setChapterList(List<RkChapterEntity> chapterList) {
        this.chapterList = chapterList;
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
        this.f79836id = id2;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f79836id);
        dest.writeString(this.classify);
        dest.writeString(this.courseName);
        dest.writeString(this.coverImg);
        dest.writeString(this.expiryTime);
        dest.writeInt(this.chapterCount);
        dest.writeString(this.timeStamp);
        dest.writeList(this.chapterList);
    }
}
