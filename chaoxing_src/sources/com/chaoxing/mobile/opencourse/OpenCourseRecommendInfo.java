package com.chaoxing.mobile.opencourse;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OpenCourseRecommendInfo implements Parcelable {
    public static final Parcelable.Creator<OpenCourseRecommendInfo> CREATOR = new C20252a();
    private String college;
    private String instructors;
    private String keyword;
    private String lecturer;
    private String lecturerCover;
    private int period;
    private String position;
    private String searchTag;
    private String sort;
    private String source;
    private String summary;
    private String videoBigCover;
    private String videoCover;
    private int videoId;
    private String videoName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.OpenCourseRecommendInfo$a */
    public class C20252a implements Parcelable.Creator<OpenCourseRecommendInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OpenCourseRecommendInfo createFromParcel(Parcel source) {
            return new OpenCourseRecommendInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OpenCourseRecommendInfo[] newArray(int size) {
            return new OpenCourseRecommendInfo[size];
        }
    }

    public OpenCourseRecommendInfo(Parcel source) {
        this.college = source.readString();
        this.keyword = source.readString();
        this.lecturer = source.readString();
        this.lecturerCover = source.readString();
        this.period = source.readInt();
        this.position = source.readString();
        this.searchTag = source.readString();
        this.sort = source.readString();
        this.source = source.readString();
        this.summary = source.readString();
        this.videoBigCover = source.readString();
        this.videoCover = source.readString();
        this.videoId = source.readInt();
        this.videoName = source.readString();
        this.instructors = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCataName() {
        return this.college;
    }

    public String getCollege() {
        return this.college;
    }

    public String getInstructors() {
        return this.instructors;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getLecturer() {
        return this.lecturer;
    }

    public String getLecturerCover() {
        return this.lecturerCover;
    }

    public int getPeriod() {
        return this.period;
    }

    public String getPosition() {
        return this.position;
    }

    public String getSearchtag() {
        return this.searchTag;
    }

    public String getSort() {
        return this.sort;
    }

    public String getSource() {
        return this.source;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getVideobigcover() {
        return this.videoBigCover;
    }

    public String getVideocover() {
        return this.videoCover;
    }

    public int getVideoid() {
        return this.videoId;
    }

    public String getVideoname() {
        return this.videoName;
    }

    public void setCataName(String cataName) {
        this.college = cataName;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public void setInstructors(String instructors) {
        this.instructors = instructors;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public void setLecturer(String lecturer) {
        this.lecturer = lecturer;
    }

    public void setLecturerCover(String lecturerCover) {
        this.lecturerCover = lecturerCover;
    }

    public void setPeriod(int period) {
        this.period = period;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setSearchtag(String searchtag) {
        this.searchTag = searchtag;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setVideobigcover(String videobigcover) {
        this.videoBigCover = videobigcover;
    }

    public void setVideocover(String videocover) {
        this.videoCover = videocover;
    }

    public void setVideoid(int videoid) {
        this.videoId = videoid;
    }

    public void setVideoname(String videoname) {
        this.videoName = videoname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.college);
        dest.writeString(this.keyword);
        dest.writeString(this.lecturer);
        dest.writeString(this.lecturerCover);
        dest.writeInt(this.period);
        dest.writeString(this.position);
        dest.writeString(this.searchTag);
        dest.writeString(this.sort);
        dest.writeString(this.source);
        dest.writeString(this.summary);
        dest.writeString(this.videoBigCover);
        dest.writeString(this.videoCover);
        dest.writeInt(this.videoId);
        dest.writeString(this.videoName);
        dest.writeString(this.instructors);
    }

    public OpenCourseRecommendInfo() {
    }
}
